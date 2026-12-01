import asyncio
import os
import tempfile
import unittest
import journal
from inquiry import run_claimed
from phone_engine import DEFAULT_BACKEND, PhoneControls


class FakeSession:
    def __init__(self, consent=True, answered=True):
        self.consent = consent
        self.answered = answered
        self.calls = []
        self.report = None

    async def connect(self):
        self.calls.append("connect")

    async def dial(self, number, on_end):
        self.calls.append("dial")
        return self.answered

    async def start(self, instructions, on_ai, on_callee, on_end):
        self.calls.append("start")
        self.initial = instructions
        self.heard = on_callee
        self.end = on_end

    async def say(self, text):
        if self.consent:
            self.heard("동의합니다")
        else:
            self.end()

    def set_inquiry(self, instructions, report):
        self.calls.append("inquiry")
        self.report = report

    async def reply(self, instructions):
        self.heard("오후 여섯 시까지 영업합니다")
        assert await self.report("오후 여섯 시까지 영업", "없는 답변") != "Report saved."
        assert await self.report("오후 여섯 시까지 영업", "오후 여섯 시까지 영업합니다") == "Report saved."

    async def close(self):
        self.calls.append("close")

    async def hangup(self):
        self.calls.append("hangup")


class PhoneEngineTest(unittest.IsolatedAsyncioTestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.addCleanup(self.temp.cleanup)
        journal.PATH = os.path.join(self.temp.name, "calls.sqlite3")
        self.id = "11111111-1111-4111-8111-111111111111"

    def claim(self):
        self.assertTrue(journal.create(self.id, "+82212345678", "영업시간 문의"))
        self.assertTrue(journal.claim(self.id))
        return journal.get(self.id)

    async def test_replacement_session_keeps_consent_and_evidence(self):
        row = self.claim()
        session = FakeSession()
        await run_claimed(self.id, row, session)
        self.assertNotIn(row["goal"], session.initial)
        result = journal.get(self.id)
        self.assertEqual(result["status"], "reported")
        self.assertEqual(result["consent"], 1)
        self.assertEqual(result["evidence"], "오후 여섯 시까지 영업합니다")
        self.assertEqual(session.calls, ["connect","dial","start","inquiry","close","hangup"])

    async def test_no_consent_never_starts_inquiry(self):
        row = self.claim()
        session = FakeSession(consent=False)
        await run_claimed(self.id, row, session)
        self.assertNotIn("inquiry", session.calls)
        self.assertEqual(journal.get(self.id)["status"], "ended")

    async def test_unanswered_never_starts_speech(self):
        row = self.claim()
        session = FakeSession(answered=False)
        await run_claimed(self.id, row, session)
        self.assertNotIn("start", session.calls)
        self.assertEqual(journal.get(self.id)["answered"], 0)

    async def test_provider_identity_survives_duplicate_and_blocks_wrong_worker(self):
        self.assertTrue(journal.create(self.id, "+82212345678", "문의", "replacement"))
        self.assertFalse(journal.create(self.id, "+82212345678", "문의", DEFAULT_BACKEND))
        self.assertEqual(journal.get(self.id)["backend_id"], "replacement")
        self.assertFalse(journal.claim(self.id, DEFAULT_BACKEND))
        self.assertTrue(journal.claim(self.id, "replacement"))
        self.assertFalse(journal.claim(self.id, "replacement"))

    async def test_legacy_row_and_missing_provider(self):
        self.assertTrue(journal.create(self.id, "+82212345678", "문의"))
        with journal.connection() as db:
            db.execute("DELETE FROM call_backends WHERE call_id=?", (self.id,))
        self.assertEqual(journal.get(self.id)["backend_id"], DEFAULT_BACKEND)
        self.assertTrue(journal.claim(self.id))
        original = object()
        controls = PhoneControls(DEFAULT_BACKEND, {DEFAULT_BACKEND: original})
        self.assertIs(controls.resolve(DEFAULT_BACKEND), original)
        with self.assertRaises(ValueError):
            controls.resolve("removed")
