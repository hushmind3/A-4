"""LiveKit worker entry point; call policy is independent of the media SDK."""
import os
import uuid
from livekit import agents
import journal
from inquiry import run_claimed
from livekit_phone import AGENT, LiveKitPhoneSession
from phone_engine import DEFAULT_BACKEND

server = agents.AgentServer()
ALLOWED = {s.strip() for s in os.environ["DOMINION_PHONE_ALLOWED_NUMBERS"].split(",") if s.strip()}
# Keep existing fail-fast environment configuration before registering the worker.
for key in ("DOMINION_SIP_TRUNK", "DOMINION_PHONE_MODEL", "DOMINION_PHONE_MODEL_URL",
            "DOMINION_PHONE_MODEL_KEY", "DOMINION_PHONE_STT", "DOMINION_PHONE_TTS"):
    os.environ[key]


@server.rtc_session(agent_name=AGENT)
async def run(ctx: agents.JobContext):
    try:
        call_id = str(uuid.UUID(ctx.job.metadata))
    except (ValueError, TypeError):
        ctx.shutdown()
        return
    row = journal.get(call_id)
    if (not row or ctx.room.name != journal.room(call_id) or row["number"] not in ALLOWED or
            row["backend_id"] != DEFAULT_BACKEND or not journal.claim(call_id, DEFAULT_BACKEND)):
        ctx.shutdown()
        return
    try:
        await run_claimed(call_id, row, LiveKitPhoneSession(ctx))
    finally:
        ctx.shutdown()


if __name__ == "__main__":
    agents.cli.run_app(server)
