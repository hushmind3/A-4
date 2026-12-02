"""Own-server voice binding; no model/provider dependency or stored audio.

The recovered client separates persistent room, media session, call, participant
SID and authorization epoch. These are behavioral contracts, not copied server
code or an implementation of the original PKD1 encrypted packet format.
"""
from dataclasses import dataclass, field
import json
import re
import uuid


@dataclass(frozen=True)
class VoiceBinding:
    account_id: str
    conversation_id: str
    conversation_session: str
    call_id: str
    voice_session: str
    channel_epoch: str
    nonce: str = field(repr=False)
    mobile_identity: str
    agent_identity: str

    @classmethod
    def parse(cls, metadata: str):
        if not isinstance(metadata, str) or len(metadata) > 8192:
            raise ValueError("Invalid voice binding")
        row = json.loads(metadata)
        keys = ("accountId", "conversationId", "sessionId", "callId", "voiceSessionId",
                "channelEpoch", "admissionNonce", "mobileIdentity", "agentIdentity")
        if not isinstance(row, dict) or any(not isinstance(row.get(k), str) or
                                          not 1 <= len(row[k]) <= 160 for k in keys):
            raise ValueError("Invalid voice binding")
        if not all(re.fullmatch(r"[a-f0-9-]{36}", row[k]) for k in ("voiceSessionId", "channelEpoch")):
            raise ValueError("Invalid voice session")
        if not re.fullmatch(r"[A-Za-z0-9_-]{43}", row["admissionNonce"]):
            raise ValueError("Invalid voice challenge")
        if not re.fullmatch(r"mobile-[a-f0-9-]{18}", row["mobileIdentity"]):
            raise ValueError("Invalid mobile identity")
        return cls(*(row[k] for k in keys))

    def authorize_payload(self, participant_sid: str, agent_sid: str):
        if not participant_sid or not agent_sid:
            raise ValueError("Voice participant not connected")
        return json.dumps({"state": "admitted", "session_id": self.voice_session,
                           "participant_sid": participant_sid, "agent_sid": agent_sid,
                           "nonce": self.nonce, "channel_epoch": self.channel_epoch})

    def admitted_response(self, response: str):
        if not isinstance(response, str) or len(response) > 4096:
            return False
        try:
            row = json.loads(response)
            return isinstance(row, dict) and row.get("state") == "admitted" and \
                row.get("session_id") == self.voice_session and row.get("channel_epoch") == self.channel_epoch
        except (ValueError, TypeError):
            return False

    def accepts(self, row):
        return isinstance(row, dict) and row.get("voice_session_id") == self.voice_session and \
            row.get("channel_epoch") == self.channel_epoch

    def envelope(self, row):
        return {**row, "voice_session_id": self.voice_session, "channel_epoch": self.channel_epoch}

    def utterance_id(self, item_id: str):
        return str(uuid.uuid5(uuid.NAMESPACE_URL, self.voice_session + ":utterance:" + item_id))

    def task_id(self, item_id: str):
        return str(uuid.uuid5(uuid.NAMESPACE_URL, self.voice_session + ":task:" + item_id))
