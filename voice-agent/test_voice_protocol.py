import json
import unittest
from voice_protocol import VoiceBinding
from voice_config import VoiceModelConfig


class VoiceProtocolTest(unittest.TestCase):
    def setUp(self):
        self.row = {"accountId": "owner", "conversationId": "room", "sessionId": "persistent",
                    "callId": "call", "voiceSessionId": "00000000-0000-0000-0000-000000000001",
                    "channelEpoch": "00000000-0000-0000-0000-000000000002",
                    "admissionNonce": "n" * 43, "mobileIdentity": "mobile-00000000-0000-0000",
                    "agentIdentity": "dominion-voice"}
        self.binding = VoiceBinding.parse(json.dumps(self.row))

    def test_persistent_room_is_distinct_from_media_session(self):
        self.assertEqual("persistent", self.binding.conversation_session)
        self.assertNotEqual(self.binding.conversation_session, self.binding.voice_session)
        payload = json.loads(self.binding.authorize_payload("PA_mobile", "PA_agent"))
        self.assertEqual("PA_mobile", payload["participant_sid"])
        self.assertEqual("PA_agent", payload["agent_sid"])
        self.assertEqual(self.binding.voice_session, payload["session_id"])
        self.assertNotIn(self.binding.nonce, repr(self.binding))

    def test_all_bindings_are_required(self):
        for key in self.row:
            row = {k: v for k, v in self.row.items() if k != key}
            with self.assertRaises(ValueError, msg=key):
                VoiceBinding.parse(json.dumps(row))

    def test_response_and_packets_reject_old_epoch_or_session(self):
        response = {"state": "admitted", "session_id": self.binding.voice_session,
                    "channel_epoch": self.binding.channel_epoch}
        self.assertTrue(self.binding.admitted_response(json.dumps(response)))
        self.assertFalse(self.binding.admitted_response(json.dumps({**response, "channel_epoch": "old"})))
        self.assertFalse(self.binding.admitted_response("[]"))
        packet = self.binding.envelope({"type": "context_request"})
        self.assertTrue(self.binding.accepts(packet))
        self.assertFalse(self.binding.accepts({**packet, "voice_session_id": "old"}))
        self.assertFalse(self.binding.accepts({"type": "context_request"}))


class VoiceConfigTest(unittest.TestCase):
    def setUp(self):
        self.env = {"DOMINION_VOICE_FREE_SPEECH_CONFIRMED": "1",
                    "DOMINION_VOICE_MODEL_KEY": "operator-credential", "DOMINION_VOICE_TTS_VOICE": "korean-preset"}

    def test_reuses_operator_free_llm_and_separate_hosted_speech(self):
        config = VoiceModelConfig.from_env(self.env)
        self.assertEqual("dominion/free-auto", config.model)
        self.assertEqual("deepgram/nova-3", config.stt_model)
        self.assertEqual("cartesia/sonic-3", config.tts_model)
        self.assertNotIn(self.env["DOMINION_VOICE_MODEL_KEY"], repr(config))

    def test_missing_setup_never_selects_paid_openai_defaults(self):
        for key in self.env:
            with self.assertRaises(ValueError, msg=key):
                VoiceModelConfig.from_env({k: v for k, v in self.env.items() if k != key})
        for overrides in [{"DOMINION_VOICE_MODEL": "gpt-4o-mini"},
                          {"DOMINION_VOICE_MODEL_URL": "https://api.openai.com/v1"},
                          {"DOMINION_VOICE_STT_MODEL": "whisper-1"},
                          {"DOMINION_VOICE_TTS_MODEL": "tts-1"}]:
            with self.assertRaises(ValueError):
                VoiceModelConfig.from_env({**self.env, **overrides})


if __name__ == "__main__":
    unittest.main()
