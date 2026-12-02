"""Operator assembly for the hosted pipeline. No paid/default LLM fallback."""
from dataclasses import dataclass, field


@dataclass(frozen=True)
class VoiceModelConfig:
    model_url: str
    model_key: str = field(repr=False)
    stt_model: str
    tts_model: str
    tts_voice: str
    model: str = "dominion/free-auto"

    @classmethod
    def from_env(cls, env, inference_key=None):
        # The existing project's Build plan/usage limits must be checked before
        # activation; a local env flag alone cannot impose a provider billing cap.
        if env.get("DOMINION_VOICE_FREE_SPEECH_CONFIRMED") != "1":
            raise ValueError("Confirm the hosted speech free plan and hard cap before activation")
        origin = env.get("DOMINION_CLOUD_ORIGIN", "https://dominion-cloud.dominion-hushmind.workers.dev")
        from urllib.parse import urlsplit
        url = urlsplit(origin)
        if url.scheme != "https" or not url.hostname or url.username or url.password or \
                url.query or url.fragment or url.path not in ("", "/"):
            raise ValueError("Invalid operator Cloud origin")
        expected_url = origin.rstrip("/") + "/v1/realtime"
        if env.get("DOMINION_VOICE_MODEL", "dominion/free-auto") != "dominion/free-auto" or \
                env.get("DOMINION_VOICE_MODEL_URL", expected_url) != expected_url:
            raise ValueError("Voice LLM must use the operator Cloud free route")
        key = inference_key or env.get("DOMINION_VOICE_MODEL_KEY", "")
        if not isinstance(key, str) or not key.strip():
            raise ValueError("Configure the operator Cloud credential")
        # Korean-capable models documented by LiveKit. A voice is a separate
        # provider preset, not the assistant's personality or Android TTS pitch.
        stt = env.get("DOMINION_VOICE_STT_MODEL", "deepgram/nova-3")
        tts = env.get("DOMINION_VOICE_TTS_MODEL", "cartesia/sonic-3")
        voice = env.get("DOMINION_VOICE_TTS_VOICE", "")
        if stt != "deepgram/nova-3" or tts != "cartesia/sonic-3" or \
                not isinstance(voice, str) or not voice.strip() or len(voice) > 160:
            raise ValueError("Configure an approved Korean speech model and voice preset")
        return cls(expected_url, key, stt, tts, voice)
