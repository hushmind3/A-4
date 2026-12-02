# A-4 모바일 Cloudflare Worker 운영

독립 Kotlin/Compose 앱의 계정·무료 추론·영속 업무·메신저·보호 브라우저·음성 API다. PC pairing/RPC/WebSocket/Expo 경로를 재도입하지 않는다. 별도 웹사이트는 변경하지 않는다. 최신 배포 ID/검증/미완료는 [HANDOFF](../docs/HANDOFF.md), 계약은 [ARCHITECTURE](../docs/ARCHITECTURE.md), 과거 실험은 [WORKLOG](../docs/WORKLOG.md) 참조.

## 보존해야 할 운영 설정

- 실제 Worker 이름 dominion-cloud. 기존 D1/KV/Browser Run/LiveKit/auth/encryption/FCM/cron 및 secrets를 보존한다. 배포 때 live bundle과 bindings를 먼저 읽고 바뀐 모듈만 대조/갱신한다. 단순 wrangler 기본값으로 덮어쓰지 않는다.
- 소비자 LLM은 인증된 Worker→dominion AI Gateway→운영자가 허용한 외부 무료 모델만. `dominion/free-auto`가 현재 허용 모델을 순환한다. byok_only/no-wholesale·로그/캐시 차단·공유 쿼터/쿨다운·정확한 응답 모델 검증 유지. 유료/Workers AI/direct fallback·자동 결제 금지.
- 공급자 원본 키는 Gateway Secrets Store, Worker는 계정 한정 A4_GATEWAY_TOKEN만 사용. 운영 flags/무료 조건과 실제 응답 성공은 별개다. Groq/Kilo/OpenRouter 현재flags 및 BlockRun/KEYLESS 비활성은 HANDOFF 참조. 신규 모델은 실제 무료 조건/충분한 burst와 할당 검증 후 명시 opt-in한다.
- 소비자 기본 일간20회, TEST_ACCOUNT_IDS에 기존 owner QA 예외1000회. provider 전체 공유 한도는 별도이며 예외 계정도 우회하지 못한다. 기존 카운터를 초기화하지 않는다.
- AGENT_ENCRYPTION_KEY는 기존 base64 32바이트 secret. 교체/유실 시 기존 저장 credential/업무 복호화에 영향을 주므로 새로 만들거나 덮어쓰지 않는다. 서버 보관 암호화이며 종단간/enclave 보장을 뜻하지 않는다.

## 계정과 서비스 연결

- 모바일 계정: `/v1/auth/mobile/{start,google,status,renew,logout}`. native Google Credential Manager/nonce/서명/audience 검증, 승인 세션30일·만료7일 전 갱신·최대180일. `/mobile/sign-in`은 명시적 브라우저 대체이며 중간 DOMINION 완료 버튼 없이 앱 복귀. 카카오/네이버/Apple은 실제 개발자 등록/인증 별도. 기존 Google Android/Web OAuth 등록을 재사용한다.
- Google 앱 로그인과 Gmail/Calendar/Drive 권한은 다르다. 서비스 API는 `/v1/connections` GET, `/v1/connections/google/requests` POST, `/v1/connections/google/requests/{id}` POST, `/v1/connections/{service}` DELETE, `/v1/connections/read` POST.
- native AuthorizationClient22.0.0은 기존 Web client의 offline code를 가져오고 서버가 교환/서명 검증/서비스 scope 확인한다. GOOGLE_CLIENT_ID/GOOGLE_CLIENT_SECRET는 운영자 서버 설정이며 앱/모델에 secret을 전달하지 않는다. 없을 때 기존 등록/자격 저장 위치를 먼저 확인하고 client/키를 중복 생성하지 않는다.
- code request는 원래 승인 app session/계정/서비스에 묶인 single-use5분. credential은 account/service/subject AAD의 AES-GCM으로 D1 저장. refresh 재사용, invalid_grant 재인증, transient 장애와 구별. disconnect는 사용자가 선택한 own 서비스 연결만 비활성화하며 Google 전체 grant를 임의 폐기하지 않는다.
- 현재 Gmail 읽기는 제목·발신자 목록(OTP 추정 제외), Calendar는 events.readonly, Drive는 metadata.readonly. 본문/파일 쓰기·제출 권한 또는 인증 뒤 업무 자동 재개 완료를 뜻하지 않는다. scope/API 활성화·public OAuth 검증은 운영 확인 필요.

## 화면·받아쓰기·실시간 음성

- 인증 GET `/v1/ui/screens/settings/{autonomy,service-account}`. 동일 data-only JS 정의를 APK seed에도 포함한다. a4-screen/v1/ETag/304·내용 hash·지원 명령 검사·계정별 암호화 캐시를 사용한다. 서버 JSON은 모델 권한/임의 네트워크 코드를 실행하지 않는다.
- `/v1/voice/dictation/sessions` POST→native 또는 cloud grant, `/{id}` PUT 종료 report, `/v1/voice/dictation/stream/{id}` WS. 계정/app session-bound 해시 token·90초 grant·20초16k mono PCM·최대4 동시 lease·6attempt·2배 replay 예산. raw PCM/전사는 D1에 저장하지 않는다.
- Google/OS native와 cloud streaming, LiveKit 실시간 통화를 구분. cloud 기본은 기존 LiveKit 관리형 Deepgram nova-3/ko. `LIVEKIT_SPEECH_FREE_CONFIRMED=1`은 운영 Build 무료 hard cap 확인값이며 실제 결제 상한 자체가 아니다. direct Soniox/Deepgram은 별도 무료 확인/키 opt-in 전 비활성.
- 관리형 STT WS encoding은 `pcm_s16le`, direct Deepgram은 `linear16`. managed finalize는 소켓 종료를 보장하지 않으므로 확정 전사 이후3초 inactivity로 끝내며 provisional을 성공으로 승격하지 않는다. 늦은 세션/계정 변경과 네트워크 취소를 검사한다.
- `/v1/voice/presets` GET, `/v1/voice/preview` POST: stable 한국어3preset/고정 문장/동일 관리형 TTS 모델·화자의 bounded WAV, 계정60preview/day. 소비자 공급자/키/주소 선택 없음, system default fallback 차단.
- `/v1/realtime/rooms`는 기존 hosted voice agent와 mobile 참가자 binding을 발급. voiceSession/SID/nonce/epoch 인가와 재연결 재인가, 원래 계정 철회/한도에 묶인 inferenceGrant는 private dispatch만 보유. `/v1/realtime/chat/completions`는 free-auto와 trusted 도구5개만 허용. `tool_choice=none`을 auto로 바꾸지 않는다. 현재 공개 도구의 trusted 안내는 이전 이력 뒤/최신 user 앞에 넣어 과거 능력 부정 답변과 구분하며 음성 max_tokens는192다. 실제 media/기억/업무 연결은 [voice-agent 운영](../voice-agent/README.md) 참조.
- 기존 `/v1/voice/transcriptions`, `/v1/voice/speech`, `/v1/voice/capabilities`는 호환 소비자용 별도 계약이다. 기본 통화는 Android TTS로 채팅을 읽는 순차 dialog가 아니며 LiveKit 원격 audio다. 이들 레거시 API가 전체 음성 인수 완료를 뜻하지 않는다.

## 업무·데이터·배포

- 계정 scoped `/v1/agent/jobs`, work sessions, messenger, 보호 브라우저와 SIP bridge 연결을 보존한다. 실제 요청→판단→도구→receipt→검증으로 성공을 판단한다. 배경 업무 접수나 HTTP200을 외부 업무 완료로 표시하지 않는다.
- 문서 생성은 원래 요청과 같은 방/session/message의 실제 읽기 sourceEvidence를 받는다. 근거가 없으면 waiting/파일 미생성, 취소 뒤 늦은 결과 차단. KV와 D1 전체 분산 원자성을 해결했다고 주장하지 않는다.
- 기존0004~0012 schema가 있는 운영 DB에는 새0013 dictation/0014 service connections의 CREATE IF NOT EXISTS만 적용했다. 기존 migration 재실행/DB 초기화/PC DO 저장 데이터 삭제 금지. unbound410-only SQLite DO export는 저장 데이터 보존용이며 실행 binding이 아니다.
- 원격 bundle/secrets/binding 값·무료flags·QA 예외를 배포 전후 대조한다. 이전 Worker/agent version 복구를 유지한다. 배포만으로 기기 login/통화/검색/서비스 연결·다계정 격리 성공이라 기록하지 않는다.
- 회귀: `node --test cloud-relay/*.test.js`(Node SQLite 지원 런타임). 실제 provider/Gateway/프록시 WS/기기 UX/한국어 음질/외부 발신은 별도. 개발 출력은 기존 승인된 client/build 범위만, 비밀값/개인 원본은 Git/로그에 저장하지 않는다.

과거 운영 README의 Workers AI/익명 fallback/구 순차 음성/폐기된 배포 설명은 현행 지침이 아니다. 고정 원문은 [ARCHIVE-INDEX](../docs/ARCHIVE-INDEX.md)를 사용한다.
