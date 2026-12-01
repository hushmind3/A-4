# DOMINION Cloud — standalone A-4 mobile Worker

**Current source (2026-12-01):** Mobile sign-in is exclusively `/v1/auth/mobile/start`, `/v1/auth/mobile/google`, `/v1/auth/mobile/status`, `/v1/auth/mobile/renew`, `/v1/auth/mobile/logout`, and the explicit browser alternative `/mobile/sign-in`. Remote device relay, WebSocket RPC, desktop pairing endpoints, and Expo delivery have been deleted. Native FCM and account-scoped agent jobs, work, messenger, browser, and phone/voice routes remain. Google account IDs and existing mobile tokens remain compatible; idle session lifetime is 30 days, renewal within 7 days of expiry, maximum 180 days.

**Production (2026-12-01):** The user designated `dominion-cloud` as mobile-only. Version `2c451602-d6ca-48dc-903b-c7a68de1c80b` is deployed at 100%; the separate website remains. PC routes return 404 and PC/Workers AI bindings are removed. Existing D1, encryption/authentication secrets, KV, browser, LiveKit and cron remain. A provisioned SQLite namespace has an unbound 410-only exported class solely to avoid deleting its stored data. `wrangler.jsonc` records the deployment resources; preserve remote secrets on every upload. Google is configured; Kakao/Naver/Apple still need operator registrations and credentials. Google browser consent automatically verifies and returns to the app without a separate completion button. Never replay old migrations or clear account data during deployment.

## Server contracts — initial production version activated 2026-11-27

| API | Method | Requirement |
|---|---|---|
| /v1/voice/capabilities | GET | Approved mobile app session |
| /v1/voice/transcriptions | POST | Account session, mono 16kHz PCM WAV, up to 20s; per-user STT allowance |
| /v1/voice/speech | POST | Account session, bounded text, per-user TTS allowance; Korean requires Google Cloud TTS key |
| /v1/agent/jobs | POST/GET | Account session, idempotent client UUID, 3 active jobs and 20 submissions per UTC day |
| /v1/agent/jobs/{id} | GET | Same account may inspect its own state/result only |
| /v1/agent/jobs/{id}/cancel | POST | Same account may cancel queued/running tasks |

The hosted job loop currently offers **read-only** clock and allowlisted HTTPS lookup tools, at most 5 model steps. The next source revision adds public Korean/English Wikipedia and GitHub repository discovery, bounded streamed reads and checkpoint context preservation; this revision requires separate deployment and live verification. It is not a general web search engine or browser automation. D1 prompt, checkpoint, and result fields are encrypted with an operator-managed AES-GCM key. This is not end-to-end encryption or an attested credential enclave.

## Deployment and verification checklist

1. Compare/merge this overlay into the **actual deployed** Worker source; never remove existing auth, D1 or account routes.
2. Apply the schema in migrations/0004_agent_jobs.sql on the correct D1 database, after backup and schema review.
3. Configure AGENT_ENCRYPTION_KEY as a 32-byte random secret in base64 and verify secret rotation/recovery strategy.
4. Configure an every-minute Cron trigger to resume queued work; verify requests that completed while the phone was closed.
5. Confirm Workers AI bindings, speech model availability and limits. Korean Cloud TTS requires a separate GOOGLE_CLOUD_TTS_API_KEY secret; do not put this secret into the Android app.
6. Run node tests, actual signed-account isolation tests, source/production route comparison and an Android login -> voice -> job -> app restart -> receipt end-to-end test.

No automatic operator credentials, unrestricted external browser automation or implicit payment/email calls are part of this overlay.

## Deployment record (2026-11-27)

Initial production version 103902fa-a889-4985-bdb9-ffcd308dd4ec was uploaded from commit 683056836bbfa34d241cad96b85a5d8749fb8c7b; existing Worker modules and bindings were compared before deployment. D1 migration 0004, operator-held encryption secret, and one-minute trigger were applied. The prior Worker version 166fa1d1-44c7-4123-b1d3-653678bfd04e remains the rollback target. Do not reset the encryption secret during future uploads. Korean TTS provider is still not configured. Actual signed-account Android/voice/job roundtrip has not been verified; public HTTP access from the development environment was unavailable. The minute trigger is reserved for agent-job recovery, not legacy assistant message retention.

The final active version is **61dbc468-2b36-4d9a-bb3e-cd4370160bf6** (source commit ef1c2a5fc3f315bf1e4057d991ef666e6c8af221, deployment 8a988fa5-078f-476d-8610-7be17e514814, 100% traffic). It preserves the encryption secret, isolates minute recovery from legacy cleanup and enforces the active-job cap atomically. Cloud contract tests for this source passed. Control-plane deployment verification does not establish live client roundtrip success.

## Follow-up source revision — execution and evidence

The Cron runner may continue up to three checkpointed rounds per invocation, with a 45-second start budget and a longer lease for scheduled execution. HTTP submission still starts one step only. A final-step instruction and terminal step-limit status avoid futile retries. Per-tool receipts (including failed observations) are encrypted inside the existing checkpoint and returned only by the account-scoped job detail endpoint. Android exposes those records for completed outputs; old jobs may have no receipts. Observations show actual tool responses, not proof that all model claims are correct. No new database migration, binding or deployment is required to prepare this source revision; deployment remains separate. See Cloudflare Workers duration limits: https://developers.cloudflare.com/workers/platform/limits/.

## Browser Run integration (source revision)

`GET /v1/agent/jobs/capabilities` exposes the actual configured tools to authenticated mobile inference accounts. A Worker Browser Run binding named `BROWSER` enables `browser.read`: a fresh public-page Markdown render using the official `quickAction` API, limited to the existing HTTPS allowlist and same-origin requests. The model cannot provide credentials, cookies, scripts, form submissions or arbitrary browser commands. Tool responses flow through the encrypted job checkpoint and existing Android receipts. Without the binding, the original read/search tools remain available. This is rendered public research, not authenticated interactive browser automation. Before rollout, add the binding through the actual Worker configuration, preserve existing secrets, test a real dynamic page and check request filtering and costs. No production binding or deployment was changed by this revision. Reference: https://developers.cloudflare.com/browser-run/quick-actions/markdown-endpoint/.

Android cloud voice dialog now supports explicit continuous turn-taking after successful playback and manual interruption of the response before recording a new turn. It stops on failed work, permission/session change, missing synthesis, or silence. This uses the existing WAV/MP3 cloud endpoints and remains turn-based, not full-duplex or a background microphone service. Physical-device audio and session checks are required before claiming end-to-end voice success.

## Pickle-style mobile research path

Foreground chat and voice-transcribed messages can now invoke the same account-scoped public search/rendered browsing tools as cloud background jobs. The app discovers `direct_tools` capability before advertising them; older production Worker versions continue to use existing device tools. `browser.links` discovers visible links and constrains them to the current allowed origin. Direct tools have a separate 40/day account quota, count attempted calls, and return explicit failed observations. No user cookies or credentials are passed to the browser. Reference product: https://www.pickle.com/ko (feature behavior, not source code); Browser Run API: https://developers.cloudflare.com/browser-run/quick-actions/links-endpoint/. This is public navigation, not stateful form automation or phone calls. Deployment remains separate.

Chat-to-background delegation: the mobile harness can propose `task.delegate` for explicitly requested background public research. Approval creates one deterministic local task with the exact persisted request before any network submission; the existing cloud queue and recovery mechanism submit/reconcile it. The original chat records local acceptance only, and the task detail shows server acceptance and execution evidence. This is not permission to perform bookings or payments.

## Free-model auto assignment source revision

`dominion/free-auto` ranks configured free models with recently failing models last and may try up to 12 candidates before returning a temporary-unavailable error. A daily or monthly 429 remains authoritative and is returned immediately; quota is refunded for provider/model failures inside `freeProxy`. The Android model picker keeps auto selection visible instead of substituting the first catalog entry. Node contract tests cover ranking only; this source revision has not been deployed to the production Worker and does not prove live model availability.

## Core feature source revision (2026-11-27)

Added but **not deployed** by this revision:

| Area | Source | Required operator configuration |
|---|---|---|
| Messenger | `migrations/0005_messenger.sql`, `messenger.js` | Apply migration 0005; no new binding |
| Realtime voice | `realtime.js`, `../voice-agent/` | `LIVEKIT_URL` (`wss://`), `LIVEKIT_API_KEY`, `LIVEKIT_API_SECRET`, `LIVEKIT_AGENT_NAME` (default `dominion-voice`), optional `LIVEKIT_AUTO_DISPATCH=1`, `LIVEKIT_VIDEO=1`; deploy the voice worker separately |
| FCM job push | `mobile_push.js` (`pushConfig`, `registerAppPush`), `agent_jobs.js` (`notifyJob`) | `ASSISTANT_PUSH_ENABLED=1`, existing `ASSISTANT_FCM_PROJECT_ID/SERVICE_EMAIL/PRIVATE_KEY`, plus public `ASSISTANT_ANDROID_APP_ID`, `ASSISTANT_ANDROID_API_KEY`, `ASSISTANT_FCM_SENDER_ID` |

Messenger identity is always derived from the authenticated app session. Thread creation requires accepted friendships; message sends are idempotent per `(sender_id, client_id)`. The SSE endpoint tails D1 for 25 seconds per connection and the Android client reconnects; it is near-realtime, not a Durable Object push. FCM payloads intentionally omit task prompts, results and message text.

Realtime token issuance fails closed if LiveKit is not configured or explicit dispatch fails. The Android client verifies the exact `dominion-voice` participant before publishing the microphone. A room token alone is not evidence that STT/LLM/TTS or PSTN connectivity works.

## Work-session and browser source revision

Migration 0007 adds `cloud_work_sessions`/`cloud_work_events`. `work_sessions.js` implements durable research, browser, phone and admin work with user questions, answers, resume, parallel queues, events and generic push. The phone adapter uses operator `PHONE_BRIDGE_URL/TOKEN`; the Android app never receives those credentials. `browser_session.js` adds encrypted per-account official-site cookie sessions and Browser Rendering reads; migration 0006 is required. `LIVEKIT_*` and `PHONE_BRIDGE_*` remain operator configuration. This source revision is not deployed; no live Cloud work/browser/phone roundtrip is claimed.

## Production deployment (2026-11-27, A-4 main)

Deployed to the existing `dominion-cloud` Worker as version **77511c72-a446-419b-828d-5c28cd025c30** on 2026-11-27. The previous stable version/rollback target is **61dbc468-2b36-4d9a-bb3e-cd4370160bf6**.

Applied D1 migrations 0005 (messenger), 0006 (encrypted browser sessions), 0007 (work sessions), and 0008 (schedule/retry/deadline). Existing bindings were retained: D1 `DB`, Workers AI `AI`, `ASSISTANT_SOCKET` Durable Object and `ASSISTANT_LINK_ENABLED=1`. Existing secrets were preserved.

Live checks after deployment:

- `/health` returned online with login and models configured.
- A temporary signed app grant returned `/v1/me` identity, the free-model catalog, messenger profile creation, browser-session metadata and Cloud work creation.
- `/v1/phone/health` returned `Phone service not configured`; no phone bridge/SIP secret is present.
- `/v1/realtime/capabilities` returned `enabled:false`; no LiveKit URL/key is present.
- `/v1/push/config` returned `Push not configured`; no Firebase Android/FCM config is present.

The temporary test account and its work/messenger/browser rows were deleted. Live external phone, LiveKit voice, FCM delivery and Browser Rendering remain blocked until their operator credentials/bindings are configured and tested. Work scheduling fields (`scheduled_at`, `repeat`, `condition`, `deadline`, `attempts`, `next_run`) are deployed in the work-session API; document/image generation and arbitrary service adapters are not yet implemented.

### Browser Rendering activation and generic actions (2026-11-27)

The production Worker now has `env.BROWSER` Browser Rendering binding. Version **6bf07eda-f630-492c-9c4b-6ef04775a653** adds:

- `POST /v1/browser/act` with bounded `fill`, `select`, `click`, `submit` and `read` actions against a public HTTPS page.
- generic public-host validation instead of a government-only allowlist.
- per-account cookies restored before navigation and re-exported after actions.
- `POST /v1/browser/read` authenticated rendering.

Live checks: a temporary signed account saved a cookie, read `https://www.gov.kr/` (page title `메인 | 정부24`, actual rendered text returned), and executed the generic action endpoint. The temporary account and browser row were deleted. Some sites apply bot/access blocking; the response reflects the actual blocked page rather than claiming success. No payment/identity bypass is implemented.

This is a general browser executor, but a service-specific planner/verifier is still required to reliably complete every reservation/application.

### Natural-language browser work and latest deployment

Browser work (`kind: browser/admin` with `metadata.url`) now opens the authenticated page, snapshots interactive elements, asks the Cloud model for a bounded action plan, executes fill/select/click/submit actions in the same page, and returns the observed page. If model planning fails, it returns the actual observed page text as a partial result instead of inventing completion. Actions that require passwords/OTP/card/account credentials stop for the user.

Latest production version: **5be9dd08-7343-4fc6-b042-7ecefe592cac**. A temporary account exercised a browser work against `https://example.com/`; the job completed with the actual observed page text. The account and work rows were deleted. Government/bank pages may block datacenter browsers; the Worker returns the observed block page, not a success claim. A deterministic per-site action planner/verifier is still required for reliable reservation/submission completion.

### Work executor, assets and recovery (2026-11-28)

Latest production version: **798a782e-848c-4380-85fd-b857c105d750**.

- D1 migration 0009 rebuilt work sessions with `document`/`image` kinds and lease fields; migration 0010 fixed the asset foreign key.
- `A4_ASSETS` KV namespace is bound. Document work writes Markdown assets; image work uses Workers AI Flux and stores JPEG assets.
- `GET /v1/work/{id}/assets/{asset}` returns account-scoped assets.
- Work claims now carry a lease; cron requeues interrupted `running` work, increments attempts, and fails after three attempts.
- Browser work uses the model-planned action loop and returns observed page text when planning fails.
- Live checks: a temporary signed account created a document (Markdown asset downloadable), generated a 1024×1024 JPEG image, and downloaded it. Temporary account/work/asset rows were deleted.
- Android `syncWork` downloads assets, stores encrypted device attachments, adds them to the work conversation and auto-adds archive entries.

Still source-level/operator-dependent: LiveKit/SIP/FCM actual delivery, per-service deterministic action recipes, and full reservation/payment verification.

## Free-provider routing (source revision)

The existing Worker has a separate free-provider adapter registry in `free_provider_router.js`, inspired by MIT FreeLLMAPI's provider/fallback design (https://github.com/tashfeenahmed/freellmapi). No additional runtime/server is required. Enable `EXTERNAL_FREE_ENABLED=1` only for accounts/traffic authorized to use external models; free providers may retain or train on prompts. `KILO_FREE_ENABLED=1` enables the documented anonymous `kilo-auto/free` selector (local cap 180/hour); `OPENROUTER_FREE_ENABLED=1` plus the existing `OPENROUTER_API_KEY` secret enables `openrouter/free` (local cap 50/day). These are operator-side switches, off by default. Further providers require `EXTERNAL_FREE_MODELS_JSON` entries with provider, baseUrl, secret (binding name, never value), exact model, name, inputPrice=0, outputPrice=0, freeOnlyCredential=true, HTTPS evidence, verifiedUntil (Unix milliseconds, at most 31 days ahead), windowSeconds and maxRequests. A shared fixed-window D1 reservation and persisted Retry-After cooldown protect each configured pool; attempts are counted even on upstream failure. The existing account quota is refunded when inference fails. No schema change is needed; provider counters use a reserved prefix in free_quota. These counters are conservative fixed-window controls, not a guarantee of provider quota/price; external policies may change. The auto selector prioritizes external free routes, tries distinct providers up to four candidates, and falls back on 502/503, not account 429. External responses are buffered and validated before returning a compatible SSE envelope (not true token streaming). Existing local/Workers AI and paid routes remain independent. No provider credentials or custom provider registry entry alone establish zero-cost access. Deployment and live provider checks are separate; do not blindly upload this source overlay over the production Worker.

### Fast free routing and test accounts

OpenRouter's documented 20 RPM/50 RPD caps are now enforced together (https://openrouter.ai/collections/free-models/). Optional `rpm` on reviewed extra routes is independent of their longer window; Kilo retains its 180/hour local cap with no invented RPM restriction. D1 atomically checks all caps and cooldown before any attempt. A readiness pass avoids exhausted pools; in-memory EWMA latency, observed completion-token rate when reported, quota headroom and conversation affinity influence external-provider order. Metrics and affinity are isolate-local, not global. Auto tries up to four distinct external providers plus two local/legacy fallbacks within a 45-second start budget; external attempts use a bounded first-response timeout, with no retry after a visible token. For upstream SSE, validate first content and forward frames incrementally; mid-stream errors terminate instead of splicing models. JSON-only upstreams retain the compatibility envelope. Operator-only `TEST_ACCOUNT_IDS` (comma-separated authenticated account IDs) and `TEST_DAILY_LIMIT` (default 1000, cap 10000) raise the application daily allowance for listed accounts without relaxing provider caps or paid-model protections; leave unset for normal operation. No deployment or live provider test is implied by this revision.

### Anonymous provider rotation (no signup)

Set `EXTERNAL_FREE_ENABLED=1` and `KEYLESS_FREE_ENABLED=1` to enable the restricted candidate pool: Kilo Auto Free and BlockRun Nemotron 3.5 Lightning only. Reviewed 2026-11-30: https://kilo.ai/docs/gateway/usage-and-billing and https://blockrun.ai/docs/api-reference/models and https://blockrun.ai/docs/api-reference/rate-limits. Provider published caps: Kilo 200/hour per IP; BlockRun 30/minute and 300/hour per IP. Local caps leave headroom (180/hour and 27/minute + 270/hour respectively). Shared upstream capacity can overlap. No payment, wallet, signature or authorization header is sent on these routes. No paid fallback. OVH, Horde, Pollinations, LLM7 and Free.ai excluded; previous OVH/Horde flags no longer activate them. Anonymous candidates rotate least-recently-attempted within an isolate; D1 checks shared quota and cooldown. Invalid 200 payloads, 404/410 and payment-required responses are treated as failures; 402 is never paid or retried. External providers can retain prompts; explicit opt-in is required. `npm run test:keyless` (Node 22.13+) runs regression tests; `npm run probe:keyless` sends one synthetic completion per candidate and reports HTTP status, time and nonempty content. A nonzero exit means at least one provider failed; the pool is provisional until both succeed from intended egress. Production flags and deployment remain separate. No live success or guaranteed capacity is implied.

### Quality floor (2026-11-30)
Explicit free allowlist: Kilo Nemotron 3 Ultra 550B; BlockRun Nemotron 3.5 Lightning and Super VL (provider compatibility ID nvidia/nemotron-3-super-120b); Workers AI Gemma 4 26B A4B and Qwen 3.8 27B. Legacy free discovery, arbitrary configured free models, Kilo/OpenRouter auto selectors and Llama 3B/8B are excluded. External JSON and SSE must declare an approved model identity before content is delivered; aliases are narrowly mapped. Unknown identity fails closed. This is a reviewed candidate quality floor, not a benchmark result. Upstream provider caps remain shared by model. Existing app request size/output caps are unchanged. OpenCode free models are separate and not used as server inference credentials.

### Native Android Google sign-in
A-4 uses Android Credential Manager with the public Web OAuth client ID from /v1/public-config. The server accepts POST /v1/auth/mobile/google only with the pending device bearer and Google-signed nonce, correct web audience, and inference-only DOMINION Mobile grant. Only the mobile challenge is accepted. Browser sign-in remains an explicit fallback. In Google Cloud Console register Android OAuth client(s) for com.dominion.mobile and the exact SHA-1 of each debug/release signing certificate in the same project as the Web client. No Android client secret belongs in the app. Verify actual installed APK sign-in; emulator needs Google Play services. See current session renewal policy above.


## Current mobile inference deployment (2026-12-01)

The production mobile path is authenticated Android → Worker → `dominion` AI Gateway → Groq Free GPT-OSS 120B/20B. Set `EXTERNAL_FREE_ENABLED=1`, `GROQ_FREE_ENABLED=1`, `A4_GATEWAY_ONLY=1` and the account/Gateway identifiers in `wrangler.jsonc`. Keep `KEYLESS_FREE_ENABLED`, `KILO_FREE_ENABLED` and `BLOCKRUN_FREE_ENABLED` disabled in production. Store only the account-scoped execution token as Worker secret `A4_GATEWAY_TOKEN`; store the Groq key in Gateway Secrets Store as `dominion_groq_default`, scope `ai_gateway`, provider `groq`, alias `default`. The pre-existing account catalog placeholder `groq-direct` is a different provider and must not be substituted for the native endpoint.

Preserve authenticated Gateway/BYOK-only, `cf-aig-no-wholesale`, disabled prompt/response logging and cache bypass. No Workers AI model, direct upstream, card, automatic recharge or paid fallback. Free-plan eligibility and data controls must be checked when the operator changes accounts/models. Current verified account caps per model are 30 RPM / 1,000 RPD and 8,000 TPM / 200,000 TPD; all users share these allowances. D1 enforces RPM/RPD/cooldown atomically; the provider additionally enforces token limits. Native tool proposals are normalized to the existing handset contract and never executed by inference middleware.

Use `redirect: 'manual'` and reject non-2xx responses. With the deployed 2026-11-18 compatibility date, `redirect: 'error'` fails before fetch without the newer compatibility flag. Successful Node mocks do not establish Worker compatibility. Latest verified deployment: `cddb5af7-9c43-4dd9-b4b8-b0d4f996472c`. Physical Galaxy S25 verified device reads and a public page receipt followed by final Korean answers. Other historical deployment/model-picker descriptions above are experiments; current status is maintained in `docs/HANDOFF.md`.
