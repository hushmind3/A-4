"""LiveKit implementation of the phone control and per-call speech contracts."""
import asyncio
import os
from google.protobuf.duration_pb2 import Duration
from livekit import api
from livekit.agents import Agent, AgentSession, RunContext, function_tool
from livekit.plugins import openai, silero
from phone_engine import DEFAULT_BACKEND

AGENT = "dominion-phone"


class LiveKitPhoneControl:
    async def dispatch(self, call_id, room):
        lk = api.LiveKitAPI()
        try:
            await asyncio.wait_for(lk.agent_dispatch.create_dispatch(api.CreateAgentDispatchRequest(
                agent_name=AGENT, room=room, metadata=call_id)), 15)
        finally:
            await lk.aclose()

    async def hangup(self, room):
        lk = api.LiveKitAPI()
        try:
            await asyncio.wait_for(lk.room.delete_room(api.DeleteRoomRequest(room=room)), 10)
        finally:
            await lk.aclose()


class LiveKitPhoneSession:
    def __init__(self, ctx):
        self.ctx = ctx
        self.session = None
        self.identity = "callee"

    async def connect(self):
        await self.ctx.connect()

    async def dial(self, number, on_end):
        # Listen before starting the outbound operation: a fast hangup must not be lost.
        @self.ctx.room.on("participant_disconnected")
        def disconnected(participant):
            if participant.identity == self.identity:
                on_end()
        await asyncio.wait_for(self.ctx.api.sip.create_sip_participant(api.CreateSIPParticipantRequest(
            sip_trunk_id=os.environ["DOMINION_SIP_TRUNK"], sip_call_to=number,
            room_name=self.ctx.room.name, participant_identity=self.identity, wait_until_answered=True,
            ringing_timeout=Duration(seconds=35), max_call_duration=Duration(seconds=180))), 45)
        participant = await asyncio.wait_for(self.ctx.wait_for_participant(identity=self.identity), 10)
        return (participant.identity == self.identity and
                participant.attributes.get("sip.callStatus") == "active")

    async def start(self, instructions, on_ai, on_callee, on_end):
        session = self.session = AgentSession(
            stt=os.environ["DOMINION_PHONE_STT"], tts=os.environ["DOMINION_PHONE_TTS"],
            llm=openai.LLM(model=os.environ["DOMINION_PHONE_MODEL"],
                           base_url=os.environ["DOMINION_PHONE_MODEL_URL"],
                           api_key=os.environ["DOMINION_PHONE_MODEL_KEY"]),
            vad=silero.VAD.load())

        @session.on("conversation_item_added")
        def conversation_item(ev):
            item = getattr(ev, "item", None)
            if getattr(item, "role", "") == "assistant":
                text = (getattr(item, "text_content", None) or "").strip()
                if text:
                    on_ai(text)

        @session.on("close")
        def closed(_):
            on_end()

        @session.on("user_input_transcribed")
        def heard(ev):
            if ev.is_final:
                on_callee(ev.transcript.strip())

        await session.start(room=self.ctx.room, agent=Agent(instructions=instructions))

    async def say(self, text):
        await self.session.say(text, allow_interruptions=False)

    def set_inquiry(self, instructions, report):
        class InquiryAgent(Agent):
            @function_tool
            async def report_result(self, context: RunContext, summary: str, evidence: str):
                """Report an actual spoken answer, quoting it exactly. Never invent a result."""
                outcome = await report(summary, evidence)
                if outcome == "Report saved.":
                    await context.wait_for_playout()
                return outcome
        self.session.update_agent(InquiryAgent(instructions=instructions))

    async def reply(self, instructions):
        await self.session.generate_reply(instructions=instructions)

    async def close(self):
        if self.session:
            await self.session.aclose()

    async def hangup(self):
        await self.ctx.api.room.delete_room(api.DeleteRoomRequest(room=self.ctx.room.name))
