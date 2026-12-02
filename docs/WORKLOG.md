# A-4 작업 일지

기록 규칙: [AGENTS.md](../AGENTS.md). 날짜는 KST. 아래 과거 작업은 2026-12-01에 기존 Git 커밋, 실제 API 결과, CI 기록, 대화에 남은 작업 결과를 토대로 복원한 것이다. 전수 과거 세션 로그가 아니며 검증 누락을 성공으로 추정하지 않는다. 이후 항목은 추가만 한다.

## 2026-11-27 — 독립 모바일 기능 확장 (과거 커밋에서 복원)

- a12203ba: 클라우드 메신저, LiveKit 음성/전화, 행정 웹 제출, FCM 소스.
- 1445669c: 영속 업무 세션, 통화 기록, 통합 통화 UI.
- 8fe4a32c: 예약/재시도/마감 관리; 당시 배포 기록.
- ae897f51 / eaea5fe5: 범용 브라우저 실행 및 피클 방식 탐색, 모델 계획/관찰 fallback.
- ec100e31 / 95d8ca77: 문서·이미지 보관함, 업무·일정·기억 화면.
- f50a9e54 / 75adf0c7: 중단 후 중복 부작용 방지 및 receipt 원자적 저장.
- 출처: Git history 및 README. 실제 외부 전화/계정/브라우저 업무 성공은 이 기록으로 보장하지 않음.

## 2026-11-30 ~ 12-01 — 무료 모델·계정·PC 경로 정리

- 08e86560 / 81b032e9 / 86aa7317: 외부 무료 공급자 라우팅, RPM, latency, readiness, stream.
- 1844461c / aee07ab9 / be6952c9: 익명 공급자 실험 후 Kilo/BlockRun 제한, 품질 하한 Gemma 4 26B, 응답 모델 ID 검증. 외부 3개 모델 라이브 성공 미확인. 이전 후보/단가를 현재 가용성으로 해석하지 말 것.
- 9ff7c705: Android Credential Manager Google 로그인 및 nonce 검증 앱 토큰; v42 생산 배포. 실제 Android OAuth 등록/로그인 미검증.
- 7770a59a: 시작 시 로그인 필수, PC 실행 비활성.
- 98f51814 / 58743797: PC 연결 설정과 관련 음성/모델/메신저 UI 제거. 전체 공용 프로토콜 제거 아님. 공유 StopOnBackground 누락으로 컴파일 실패 발생.
- 2d8d374c: Workers AI choices.message.content 형식 파싱, 외부 실패 대기 12→4.5초, 기본 thinking 비활성. Worker v43 배포. 실제 직접 API 짧은 한국어 응답 확인 (Gemma 4.10초/Qwen 0.57초).

## 2026-12-01 — 하네스, 피클 UX 및 검색

- bbbe2198: 명령어 노출 감지, 검색 receipt 없는 완료 거부, 145→55초 모델 제한. 브랜치2 결과 검증 구조 참고.
- b8c0383e: 사용자 제공 화면 41장 기반 전체/축소 음성 화면, 통화 제어 및 UX 계약 문서. 실시간 양방향 아님.
- c5ae7c9a: MobileTurnPolicy.kt 분리, 공개 검색, 검색 의도 선실행, read receipt, 90초 turn 정책, 모델 호출 최대 40초. 추가한 외부 검색 endpoint 실기기 미검증.
- c98583c0: 채팅 작업 카드, 실제 receipt 타임라인, 기존 승인/중단 연결. 전체 UI 재현 아님.
- b001969e: StopOnBackground 복구, Android on-device STT 부분 결과/서버 fallback. Android build 성공; emulator NativeMediaDeviceTest GLTF 실제 픽셀 실패 1건.
- 참조: [당시 UX 계약](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/MOBILE-CONSUMER-UX-CONTRACT.md), [현재 연구 장부](RESEARCH.md).

## 2026-12-01 — 공개 모듈 실제 이식 및 생산 배포

- [4fd9cc2d](https://github.com/hushmind3/A-4/commit/4fd9cc2ddb823fc221bd028501fc750f17a7b519): Kai Apache-2.0 inline parser를 Gson/단일 호출/엄격 검증에 맞게 이식. Kai DuckDuckGo Lite 어댑터 참고 적용. Relay native function schema 27개, paired receipt history, model tool_calls → 호스트 검증 envelope. native 도구 요청은 Workers AI 우선. 외부 모델 텍스트 호환 경로 유지.
- 소스: InlineToolCallParser.kt, MobileHarness.kt, CloudInference.kt, CloudAccountRepository.kt, PublicWebSearch.kt, cloud-relay/index.js, 테스트와 라이선스/출처 문서.
- 배포: v44 4c22f5bf-1b23-4179-b246-0e9b6f0a0ed5 100%, 기존 11 bindings 보존. 기존 번들 overlay. 코드 전체 재빌드 아님.
- 검증: 2개 모델 public_search 표준 응답 확인; 27개 스키마 clock/실제 UTC observation/최종 답변 직접 API 왕복 Qwen 3.323초, Gemma 20.066초. 실제 앱/인증 API 통합 검증 아님.
- CI: Android build job 성공, emulator 확인 시 진행 중. 서버 63/64 통과, minute recovery trigger query count 4 vs 5 실패. 새 native schema/pairing 테스트 통과.
- 남은 일: 실기기, 외부 모델 검증, 검색 가용성, 진짜 실시간 음성, 전체 UX. Koog/OpenFuse/MobileRun 전체 미통합.

## 2026-12-01 — 세션 인수인계 체계 구축

- 사용자 지시: 모든 작업과 조사, 실패, 검증, 출처를 레포에 기록하여 새 세션이 이어받게 한다.
- AGENTS.md 시작/종료 의무, HANDOFF.md 현재 상태, WORKLOG.md 과거 복원 및 추가 기록, RESEARCH-REGISTER.md 출처/채택 여부 작성. README의 진입 링크와 상충하는 역사 문서 안내 추가.
- 기존 mobileScope 해시 방식 이전 소스와 동일 확인. 이 작업은 문서만 변경하며 앱/서버 설정은 변경하지 않는다. 이 문서 변경에 대한 별도 앱 빌드는 실시하지 않음.
- 후속 에이전트는 HANDOFF 우선순위 1부터 실제 작업하고 매 회 기록을 갱신한다.

## 2026-12-01 — 음성 우선순위 및 대화 중 맥락 기록

- 사용자와의 설계 논의: 피클 복제 여부, 음성 방식 중요성, GitHub 코드 변경과 무관하게 중요한 대화 맥락/소스 파일을 이어받는 문제.
- 결정 방향: 참고 제품의 장점을 활용하되 A-4 독자 UX. 중요한 개발 논의 역시 인수인계 대상으로 취급.
- 제품 설계 제안: 음성/문자/파일/업무가 공유하는 세션 문맥, 파일의 정확한 참조 및 재조회. 세부 음성 기술은 미결정.
- 변경: AGENTS.md, HANDOFF.md, UX 계약, 본 일지. 코드/서버/테스트 변경 없음.

## 2026-12-01 — 개발자 의견 누적 규칙 추가

- 사용자 요청: 개발자의 독립적인 의견도 GitHub에 남긴다.
- DESIGN-NOTES.md 신설: 음성/문자 공통 하네스, 분리형 음성 우선 검토, 기억과 파일 원본 분리, 기술 대안 및 검증 계획. 제안 상태로 기록.
- AGENTS.md 세션 시작 및 의견 누적 규칙, HANDOFF.md 링크 갱신. 문서만 수정. 신규 코드/배포/테스트 없음.

## 2026-12-01 — 원본 첨부 연속성 및 음성 공통 경로 개선

- 목표: 문자에서 첨부한 소스 파일을 다음 음성/문자 질문에서 다시 읽게 한다. 기존 소스 확인 후 새 음성 하네스는 만들지 않음.
- 변경: AttachmentTurnContext.kt 신규, MobileHarness.kt, AppViewModel.kt, DeviceAttachmentStore.kt, MobileVoiceConversationDialog.kt, AttachmentTurnContextTest.kt. 동일 대화 이전 파일 참조, 실제 원본 digest/발췌, 파일명·MIME 보존, 코드 확장자, UTF-8 byte budget, 음성 입력 시 초안 유지와 STT 조건/취소 개선.
- 외부 연구: 이 단계는 내부 실제 결함 수정이며 신규 외부 라이브러리/출처 없음. 기존 DESIGN-NOTES.md의 공통 경로·원본 참조 설계를 구현 시작. AGENTS.md 선택 조회 규칙 반영.
- 검증: 5개 단위 테스트 추가. 커밋 시 실행 전. 전체 CI 대기 없음. 앱/서버 실제 통화 및 파일 재조회는 미검증. Cloudflare·PC 브랜치 수정 없음.
- 다음 진입: 새 테스트/빌드 확인, 실기기 파일→음성 왕복과 장문 파일 부분 조회, 음성 전송 지연/실시간 구현 비교.

## 2026-12-01 — 문서 정돈 및 연구 장부 보완

- 사용자 요청: docs 7개, 한국어 기본, 현재와 무관한 오래된 설명 정리, 원래 제품 요구 보존. 공통 지침도 정리 규칙 강화.
- 기존 17개 중 HANDOFF/WORKLOG/DESIGN-NOTES 유지 및 정리, 14개 구형 파일 제거, PRODUCT-REQUIREMENTS/RESEARCH/ARCHITECTURE/ARCHIVE-INDEX 4개 신설. 이전 원문은 고정 커밋 4a45845c74f194f40436d090e52853d1d9f6bceb에서 모두 조회 가능. 기존 README와 AGENTS 링크 수정. 컴포넌트 README와 라이선스 원본 유지.
- RESEARCH: 과거 문서에서 LiveKit/ZXing/ARCore/Pickle 보안 및 Android/공급자 출처 복원. awesome-agent-frameworks 고정 리비전에서 25개 후보 추출. 과거 40개 전체 원목록 복원은 불가, 개별 후보 검토/이식 상태 구분. 신규 외부 모듈 이식 없음.
- 4a45845c Android CI 결과 확인: build 성공, emulator 기존 GLTF 녹색 픽셀 검증 실패 1건. 실제 기기 검증은 남음. 이번 변경은 문서 전용; 앱/Worker/PC용 브랜치 및 제품 데이터 변경 없음.
- 다음: HANDOFF 우선순위로 실제 개발 재개. 문서를 만들기 위한 문서 작업을 반복하지 않음.

## 2026-12-01 — 기능별 공개 모듈 재조사

LiveKit Agents, Pipecat, sherpa-onnx, Mem0, Graphiti, Koog, RikkaHub, Browser Use의 공개 검색/레포 메타데이터 및 Cloudflare Workflows 공식 문서 확인. RESEARCH.md에 별 수/라이선스/출처/검토 제약과 관련 기억 벤치마크 후보 기록. 소스 심층 검토·이식·실행은 미수행. 다음은 기존 음성 코드와 LiveKit Agents의 실제 모듈을 고정 리비전으로 비교하고 한국어/무료 실행 환경 검증. PC/서버/앱 실행 코드 변경 없음.

## 2026-12-01 — LiveKit 음성 서버 성숙 모듈 적용

`voice-agent/agent.py`, `requirements.txt`, 운영 README 변경. LiveKit 1.9.0 고정 소스에서 `AgentServer.setup_fnc`, `AgentSession.turn_handling`, `inference.TurnDetector(version="v1-mini")` 및 공식 예제의 interruption 옵션 확인. Silero VAD 사전 로드, 로컬 발화 종료 판정 명시, 기존 선행 생성 유지 및 오인 끼어들기 재개 설정. 기존 SDK도 자동 TurnDetector를 선택하므로 새 엔진을 처음 추가했다는 의미는 아니다. 고정 버전은 API 재현 목적이며 전체 전이 의존성 lock은 아니다. SDK 실제 설치/실행, 컨테이너 빌드, 실기기/지연 측정, 배포는 하지 않았다. 기존 STT/TTS 비용과 실시간 하네스 연결 문제는 남는다.

## 2026-12-01 — 기기 기억 검색 전체 후보 및 중복 제거

MobileHarness.kt의 MobileCore 검색을 MemoryRetrieval.kt에 분리·연결, 버전 7. 기존 128개 최신 기억만 후보로 제한한 문제 제거. 계정별 상태/페르소나/서버 제외/검색 허용 필터 유지, NFC+trim 정확 중복은 최신 기록만 검색하되 저장 원본 삭제 없음. 문서 빈도는 한 번의 후보 순회에서 집계, 기존 BM25 계열 이진 term score 유지. MobileCoreTest.kt에 오래된 기억, 중복/접근 경계, 서로 다른 사실 보존 3개 테스트 추가. 별도 kotlinc/JVM 실행에서 동일 신규 모듈과 현행 MemoryItem 필드 정의로 8개 check 통과(10,001개 합성 기록 68ms, 단일 측정). Android 앱 전체 컴파일·JUnit·실기기 미검증. DB 변경/외부 키/추론/배포 없음. 자동 모순 판정·사실 유효시간·의미 검색·4000자 이후 탐색은 후속 과제.

## 2026-12-01 — 교체형 런타임 모듈 1차

MobileRuntimeModules의 MemoryRanker / MobileInferenceModule / MobileReadModule 계약을 AppContainer에서 조립하여 RemoteBackedRepository와 MobileHarness의 실제 호출에 연결. 기존 기본 구현 그대로, 기억 원본·페르소나 필터·4개 한도는 호스트 소유, 모델 요청/응답 검증·클라우드 읽기 허용 목록 유지. 새 구현 실패 시 무단 fallback 없음. 신규 모듈을 kotlinc로 컴파일하고 의존성 대역을 사용한 독립 JVM 계약 검사 10개 통과. 실제 Android 전체 클래스·Gradle·기기·네트워크 미검증. MobileRuntimeModulesTest에 기억 교체/원본/권한 회귀 2개 추가. 음성·전체 하네스·업무 엔진 교체 계약은 남음. 구성 선택은 코드 조립 시점, 동적 설치/런타임 hot swap 및 UI 설정 없음. PC 브랜치/운영 서버 변경 없음.

## 2026-12-01 — 음성 공급자 교체 계약 연결

MobileVoiceModules/DeviceRecognitionModule/DeviceSynthesisModule/VoicePlaybackSession/HostedVoiceModule을 추가하고 AppContainer에서 실제 MobileVoiceConversationDialog에 연결. 기존 Android SpeechRecognizer/TextToSpeech와 CloudAccountRepository가 기본값. 사용자 승인·대화 전송·파일/기억/계정 저장·AEC/마이크·재생 방식 변경 없음. CheckedHostedVoice는 외부 대체 공급자도 요청·결과 크기 및 계정 변경 검증 적용. hosted STT/TTS는 한 공급자 계약이며 각각의 내부 공급자 구현으로 분리 가능; 실행 중 동적 교체 없음. 음성 availability에서 취소 예외 보존. 기존 DeviceSpeech/DeviceRecognition의 직접 사용 호환 유지. 계약 JUnit 3개 추가했으나 Android 빌드와 실행은 아직 하지 않음. 코드 교체 작업만 수행, 신규 외부 기술 도입/연구/배포 없음.

## 2026-12-01 — 업무·실시간 방 발급 교체 계약

MobileExecutionModules에서 WorkSessionModule 및 RealtimeRoomModule을 선택하여 기존 CloudAccountRepository 어댑터와 실제 호출 연결. 동일 업무 namespace/계정 및 durable ID 보존 조건, 무단 재실행/fallback 없음. CloudWork.checked에 서버 지원 document/image 추가, 중복 POST의 kind/title 생략 시 동일 ID GET 조회. 기존 work: 상태 polling 누락 및 취소 경로 보완. 새 업무 session/message 연결 기록, 조회 시 기존 work 기록 보완. 대체 모듈 JUnit 3개 추가(미실행). 실제 앱 전체 빌드/네트워크/배포 없음. 실시간 방 발급 교체가 전체 LiveKit 미디어 교체를 뜻하지 않음. SIP transport, 기존 work 영수증/상태 UI 정합성 후속. PC 브랜치 변경 없음.

## 2026-12-01 — 전화 공급자 경계 분리

PhoneBridge는 암호화 설정/업무 예약/발신 시도 기록 및 검증을 유지하고 HTTP 호출을 PhoneTransportModule/HttpPhoneTransport로 분리. PhoneTransportModules는 새 발신 기본 선택과 이전 provider ID 조회를 분리, 누락 공급자로 자동 재발신하지 않는다. 기존 HTTP 기록 호환, 직접 발신 UI 예약 통일, 계정 검증 및 결과 계약 추가. self-host gateway.py의 /v1/health와 기존 client의 /v1/phone/health 불일치 수정. 전화 전사 재생도 선택된 기기 TTS 사용. 신규 계약 JUnit 2개 추가(미실행), 앱 빌드/실전화/서버 배포 없음. 서버 내부 LiveKit SIP/trunk 및 실시간 미디어 SDK 교체는 아직 미구현.

## 2026-12-01 — 실시간 미디어 SDK 경계 분리

CallMediaFactory/CallMediaSession/CallMediaEvent/MediaVideoTrack/MediaRenderer 계약 신설. AppContainer 조립, 기존 LiveKit 2.30.0 어댑터 기본값. foreground 서비스가 기존 승인/참가자/세션/권한/상태를 유지하고 SDK 연결·트랙·렌더러·프레임 캡처를 어댑터로 이동. SDK 이벤트는 기존 EventListenable.events SharedFlow를 이용, 화면 캡처는 로컬 핸들에 한정. 기존 공식 SDK 태그와 문서 검토(Research), 신규 라이브러리/서버 배포 없음. 소스 반영과 실제 빌드·기기 검증 구분, Android 빌드와 테스트 미실행. 다른 미디어 전송 프로토콜의 서버 및 토큰 호환은 별도.

## 2026-12-01 — SIP 서버 제어·음성 세션 분리

phone_engine.py 계약, livekit_phone.py 어댑터, inquiry.py 업무/동의/발언 근거/취소 정책, gateway/worker 연결. SQLite 별도 call_backends 테이블로 기존 calls 스키마 유지, 레거시 기본 livekit-v1, claim은 저장 backend 일치 필수. 이전 backend의 활성 업무 유지 또는 종료 후 전환. 기존 SIP 35초 ringing/180초 call 제한 및 발신 허용 목록/일일 제한/동일 ID 재발신 금지 유지. 전화 업무 목표는 동의 이후 제공. SDK 의존성·배포 변경 없음. 새 테스트는 실제 전화가 아닌 대역 및 SQLite 검증; 실행 여부 별도 기록. PC 변경 없음.

- SIP 서버 계약 검증: 2026-12-01, inquiry.py/journal.py/phone_engine.py/test_phone_engine.py 로컬 복사본의 Git blob SHA 4개가 b9dcafdf 원본과 모두 일치. Python unittest `test_phone_engine` 5/5 통과(0.077초): 대체 세션의 동의/근거 확인, 미동의 및 미응답 문의 차단, 중복 요청의 공급자 ID 유지와 다른 공급자 claim 차단, 레거시 기록 호환/누락 공급자 거부. 실제 LiveKit SDK·SIP 회선·네트워크 테스트 및 배포 없음.

## 2026-12-01 — 하네스 판단 전략 교체

MobileHarnessStrategyFactory/Strategy, HarnessTurn/Failure, SingleTurnInference, MobileStrategyGuard를 실제 MobileHarness.deliver에 연결. AppContainer 조립에서 교체하며 기본 전략은 기존 초기 검색·모델 호출·교정·Naver/URL fallback 유지. host가 검증된 원래 요청과 tool 목록, 결과·예산을 제공. 전략 후보는 기존 parser/validate/승인/receipt 경로를 반드시 통과하며 자동 초기/복구는 읽기 및 동일 대상 한정. 호스트 mutable state/실제 도구/승인/저장 접근을 새 전략에 제공하지 않음. JUnit 4개 추가, 미실행. 전체 Android compile 및 실기기 미검증. 신뢰된 앱 코드 조립 계약이며 악성 네이티브 코드 sandbox가 아니다. 기존 실행 호스트 전체 교체와 서버 루프는 이번 범위 외. 신규 라이브러리/배포/PC 변경 없음.

- 2026-12-01 통합 점검 1차: HEAD fda48ff Android CI 46490656179 build 142102018253에서 실제 Kotlin 컴파일 실패 확인. CallAssistantDialog/CallResultSpeechDialog/RemoteSpeechDialog가 제거된 media.room 및 SDK track 타입을 참조. MediaAudioTrack/MediaPcmSink/MediaPeerAudio 계약으로 기존 PCM 캡처·끼어들기·상대 전사·실제 마이크 음소거 검증을 연결하고 3개 UI의 직접 SDK 참조 제거. 실제 캡처/재생 승인 확인은 Main에서 현재 세션 snapshot 재조회, UI 표시 snapshot만으로 권한 판정 금지. 신규 빌드 결과 미확인, 실기기 미검증. 기존 GLTF/D1 실패 별도. 전체 전수검토 완료 아님.

- 2026-12-01 통합 점검: worker_entry.test.js의 이전 4개 예상/실제 5개 D1 쿼리 실패 원인 확인. index.js minute cron은 tickJobs(조회 및 14일 종료 job 삭제 2개)와 tickWork(기한/lease 종료 및 재큐잉, 실행대상 조회 3개)만 호출한다. 기존 쿼리 총수 단언을 5개 실제 SQL 역할별 단언으로 교체하여 불필요한 메신저/모델 유지보수 쿼리 및 복구 누락을 검출하도록 수정. 서버 런타임 SQL은 변경 없음. 새 서버 테스트 실행 결과는 아직 미확인.

- 2026-12-01 GLTF 실제 렌더링 진단: f9e64f0 Android build/단위테스트 성공(142105929530), Cloud relay 계약 성공(142105929468), emulator 13/14(142105930108). 실제 artifact 15412668427의 실패별 logcat에서 Filament OpenGL/SwiftShader, model parsed renderables=1, viewport 296x331, sceneRenderables=1, 40 frame callbacks 확인. HWUI `Unable to draw content from GPU into the provided bitmap` 4회 확인. 장면 로드는 확인되나 실제 표시 자체 실패인지 readback 실패인지 미확정. 기존 no-skybox 렌더러에 공식 ClearOptions의 명시적 검정 clear 적용, 진행률 로그 추가. 테스트는 TextureView.getBitmap 대신 UiAutomation 실제 화면 캡처 후 해당 view 범위만 검사, 기존 glTF/실제 녹색 픽셀 임계값 및 45회 제한 유지. 신규 빌드/에뮬레이터 결과 아직 미확인. 테스트 면제나 성공으로 간주하지 않음.

- 2026-12-01 제품 인수검증/실제 미리보기: 이전 f9e64f0 Android build와 단위 테스트, Cloud relay 계약 테스트 성공. 기기 instrumentation은 13/14(개별 DB/첨부/키스토어/TTS/WAV/웹 폼/아바타 등, GLTF 실패); 로그인→대화→음성→실제 업무 및 두 계정 메신저 E2E를 증명하는 테스트는 아니다. 1813b544 GLTF 수정 CI 진행 상태 확인. 로컬 실행 환경에는 Android SDK/adb/emulator 없음. 기존 emulator CI에 `scripts/android-emulator-check.sh` 추가: 기존 instrumentation 결과를 유지하면서 같은 빌드 APK의 실제 MainActivity를 실행하고 미인증 시작 화면 PNG 및 UI hierarchy를 artifact에 저장한다. 가짜 인증/목업/제품 동작 성공 주장 금지. 첫 화면 캡처는 아직 결과 없음, 로그인 이후 화면 및 실제 외부 서비스 통합은 별도 실기기/인증 검증 필요.

## 2026-12-01 — 참고 앱 업무 흐름 재해석 및 제품 개발 전환

사용자가 a4비서.zip의 업무 수행 방식을 확인한 소감을 문서에 남기라고 요청. 마지막 7장 화면의 구독 해지 사례에서 접수, handoff·스킬 실행, 채팅 병행 안내, 실시간 업무 상세, 범위 내 선택, 새로고침 검증, 원래 채팅의 결과·증거 전달을 관찰. DESIGN-NOTES에 관찰과 개발자 판단을 구분해 기록하고 HANDOFF의 다음 작업을 제품 완성도 중심으로 명시. 기존 요구 문서의 참고 파일명을 실제 a4비서.zip으로 정정. 화면 원본/개인 식별 정보는 저장하지 않음. 이번 변경은 문서만, 신규 기능 구현/배포/실제 업무 검증 없음.

## 2026-12-01 — 5단계 제품 완성 계획 기록

사용자가 승인한 개발 계획을 HANDOFF.md에 명시하고 DESIGN-NOTES.md에서 참조하도록 했다. 앞선 코드 분석에서 확인한 업무 접수/완료 혼동과 원래 채팅 결과 누락을 첫 수정 대상으로 기록했다. 이번 커밋은 문서만 수정, 제품 코드 수정·테스트·배포 없음.

## 2026-12-01 — 제품 코드 1차: 원래 채팅으로 업무 상태와 결과 연결

MobileHarness의 접수 완료 오표시 제거, TaskDispatch/WorkChatProjection의 원래 세션·사용자 메시지·승인된 action/업무 ID 검증 및 idempotent 결과 반영, RemoteBackedRepository의 즉시/백그라운드 관찰 및 산출물 재시도, MobileTaskCard 실제 업무 상태·시간·이벤트·업무방/파일 진입, AppViewModel/ChatRoomScreen 원래 채팅에서도 polling. 새 필드는 nullable로 기존 저장 데이터 호환 고려. 서버 reported done은 외부 독립 검증이 아님. 기존 파일 저장 유지, 중복 파일 저장 없음. JUnit 4개 추가, 실행하지 않음. 실제 APK/UI/서버 E2E 미검증.

## 2026-12-01 — 서버 연구 업무 도구 실행 및 완료 조건

work_sessions research가 askModel의 모델 단독 done 대신 기존 agent_jobs의 검증된 공개 읽기 도구를 호출하도록 수정. 실제 source read와 출처 기록, 중복/상한/lease 확인. 조회만으로 모든 사실이 검증되었다는 의미는 아님. URL 없는 admin 등 외부 실행 경로 없는 업무의 모델 단독 완료 금지. 기존 테스트의 가짜 민원 완료 기대를 waiting으로 변경하고 조회 없는 완료/검색만 수행 차단 및 도구 관찰 전달 검사 추가. 신규 공급자/배포 없음, 테스트 실행은 별도 기록.

## 2026-12-01 — 브라우저 실제 조작·재조회·증거 화면

기존 Cloudflare Puppeteer 경로의 브라우저 계획을 현재 DOM 단일 조작, lease 확인, 실행 이벤트, 재조회 후 인용 근거 일치, 읽기 전용 최종 확인으로 변경. 제출/조작 이력 있는 재개에 추가 쓰기 금지, 기존 계정/업무 asset 경로에 PNG 캡처 연결. 캡처 제외 조건은 휴리스틱이며 완전한 개인정보 마스킹은 아님. 승인된 출처 내 탐색 제한으로 타 출처 로그인은 지원하지 못할 수 있음. 새 기술 비용/공급자 도입 없음. browser_work.test.js 5개 추가, 실제 SDK/인증 사이트/운영 환경 검증 및 배포 없음.

- browser_work 사전 계약 점검: JS 문법 파싱 성공, 실제 커밋 대상 함수와 test body 5개를 V8 대역(assert/test/URL/console) 기반으로 실행 5/5 통과. SNAPSHOT_JS whitespace 정규식 escape 수정. 정식 Node CI 및 실제 브라우저/서버 미실행.

## 2026-12-01 — 능동적 대안 제안 요구 반영

사용자 요청에 따라 PRODUCT-REQUIREMENTS, HANDOFF 4단계, DESIGN-NOTES에 목적 이해·근거 기반 대안 조사/비교·선제 추천·실패 후 경로 변경 및 인수 기준 추가. 기존 명시 조건/승인/비용 경계 보존. 이번 변경은 문서만이며 실제 하네스·UI 구현 및 테스트는 미완료.

## 2026-12-01 — 능동형 알고리즘 선정 및 실행 경로 적용

공개 소스와 논문을 조사하고 현재 호환성에 맞는 ProactiveInquirer prompted ASK/STOP 패턴을 기존 연구 업무 루프에 연결. 실제 관찰의 후보 링크·부모 receipt를 검증하며 기존 5회 모델 예산에서 한 번만 리뷰, 추가 실제 조회 후 결과 합성, 중단/오류면 기존 근거 초안 유지. 모바일 모델 호출에는 좁은 요청의 불필요한 확장을 피하고 실제 근거에 따른 대안 제안 지침 추가. 신규 Node 테스트 3개. PROPER logprob/embedding 랭커와 Q&D 학습 모델은 미도입, 운영 배포/전체 UI/실기기 검증 없음. 연구 우선 원칙과 후보별 선택 근거를 RESEARCH/HANDOFF에 기록.

## 2026-12-01 — 사용자 창업 비서 사례로 목표 중심 완주 기준 구체화

사용자 설명을 요구사항과 설계·인수 기준에 기록. 단일 요청을 넘어 실제 장애물에서 다음 선행조건 발견→서비스/조건 조사·비교→선택 및 승인→해결→원래 업무 재개→검증하는 범용 흐름. ProactiveInquirer need graph, ADaPT, AdaPlanBench 논문 후보 기록. 사례의 전화번호·비용 등은 사용자 설명으로만 기록. 이번 변경 문서만, 코드/배포/실기기 미실시. 직전 ccc983a의 신규 테스트 3개 body는 V8 대역 기반 3/3 통과(정식 Node CI와 운영 성능은 미검증).

- 2026-12-01 사용자 참고 비서 관찰 추가: 검색에 의한 지식 보완, 경쟁업체 조사와 단가 책정, 도메인 및 홈페이지 제작을 앱 하나로 연계하는 경험을 요구/설계/인수 기준에 기록. 문서만 변경. 참고 제품 내부 실행 방식, 실제 배포 여부 및 AI-4 해당 기능 완성 여부는 미확인.

- 2026-12-01 사용자 음성 경험 관찰: 전화형 지속 세션, 음소거, 통화 중 업무 병행, 다시 전화할 때 이전 채팅 주제로 먼저 말 거는 동작을 PRODUCT-REQUIREMENTS/DESIGN-NOTES/HANDOFF에 반영. 음성 입력의 기능 유무가 아니라 실제 지속형 대화 및 교차 채널 연속성 인수 기준. 문서만 변경, 실제 앱 구현/검증 미실시.

## 2026-12-01 — 실제 전화형 세션과 채팅 연속성 1차

기존 LiveKit 실시간 연결을 기본 음성 버튼에 연결, 대상 참가자 데이터 채널의 context/전사/task ACK, 원래 방/세션 확인, 작업 제출을 통화 scope와 분리, 1시간 worker timeout 제거. 통화 화면 연결 문구·음소거·백그라운드 업무 상태 개선. VoiceContinuityTest 2개 추가. 전체 Android/실제 LiveKit/운영 배포 미검증. 기존 외부 전화 지시 ACK와 실제 업무 결과의 음성 자동 안내, 장기 재연결/계정 모델 변경 검증 후속.

## 2026-12-01 — 반복 사용자 요구 통합 및 세션 인계

PRODUCT-REQUIREMENTS 상단에 사용자 확정 제품·개발 기준 통합, HANDOFF 시작부에 필수 확인 링크와 정확한 미연결 경로 기록. 능동적 비서/창업 사례/검색·추천·실행·홈페이지 산출물/전화 및 재통화 문맥/인라인 음성 텍스트 입력/한 손 제스처/공통 테마·비하드코딩/연구 우선·기존 기능 재사용을 보존. MainScreen 기존 drawer 확인 및 이전 일반화 정정. 음성 입력 메뉴 및 외부 recognizer, CallScreen 색상 직접 지정은 남은 수정 대상. 문서 변경만, 코드·CI·실기기 미검증.

## 2026-12-01 — 기존 모바일 기능의 UI 연결 및 공통화

DeviceRecognition.stopListening 경로 및 기존 호스팅 음성 모듈 재사용. 채팅 인라인 STT, 편집 후 전송, 통화 중 마이크 충돌 차단 및 화면 이탈 취소. 기존 drawer 호스트/내용/대화 삭제/새 탭 재사용 및 채팅 연결, 통화 화면 공통 팔레트 적용, GlyphButton 접근성 설명. 새 공급자 없음. 원터치 녹음과 전송은 별도 확인 동작으로 설계. Android 빌드/실기기/실제 SDK 미검증.

## 2026-12-01 — 사용자 전달 Codex 실기기 검증 및 후속 인계

실행 코드 205acdc 최신 main 일치 확인. 사용자 전달 보고: testDebugUnitTest/assembleDebug 성공, Android 201/201, 전화 브리지 7/7, Cloud 73/74(history-219 기대 불일치 추정, 원인 미확정), APK 설치 05:55:52, 치명 오류/ANR 없음, 공유 drawer 정상, verify 응답 수신. 뉴스는 진행 문구만 수신하고 최종 결과 미확인. LiveKit/네이티브 받아쓰기/SIP/FCM 미확인. 해당 보고의 로그/테스트를 이 세션에서 직접 재실행하지 않음. 전체 UI 디자인 개편/참고 이미지 실렌더 대조 미완료. AGENTS.md의 HANDOFF 진입 규칙을 확인하고 최신 우선순위에 반영. 문서만 갱신, 실행 코드는 그대로.

## 2026-12-01 — 사용자 실기기 실행 장애 확인 및 1차 수정

Cloudflare API GET settings/deployments로 운영 dominion-cloud v44(4c22f5bf...) 및 11개 바인딩 확인, LIVEKIT_URL/API_KEY/API_SECRET 없음. 실제 통화 불가의 확인된 운영 조건 누락. 사용자 보고 전화 연결/스크롤/도구 실행 실패. CallForegroundService 단계별 오류, CallScreen 표준 스크롤(종료 제어 고정), MobileCore의 짧은 진행 문구 repair 힌트 및 실제 관찰 fallback, 단위 테스트 1개 추가. 별도 유료 인프라/키/운영 배포 없음. 새 빌드·실기기 및 실제 검색/음성 복구 검증 미완료. 전체 해결로 기록하지 않는다.

## 2026-12-01 — 실제 도구 호출 및 연구 결과 복구

사용자가 LiveKit 설정을 직접 처리하기로 하여 음성 키/운영 설정 변경 제외. 공식 Workers AI 응답의 top-level tool_calls도 기존 canonicalNativeCall 검증 경로에 연결. 연구 재개 시 직전 질문과 답변을 짝지어 전달하고 전체 이벤트는 UI에서 보존. history-219 테스트의 문맥 기대를 이에 맞춰 수정, 실제 오래된 이벤트 제거/중복 방지 검증 유지. 모델 최종 응답 실패·예산 소진 때 실제 출처와 receipt/기존 초안의 부분 결과를 waiting으로 보존. 추가 조회 중 소유권 상실 검사. 신규 테스트 2개, 운영 배포 및 실제 APK 검증 미실시.

## 2026-12-01 전화 업무 발신 예약 및 상태 재개

- 2026-12-01 전화 업무 재개 개선: 기존 cloud work의 180초 폴링과 발신 후 ID 저장을 제거. 서버 소유 예약 이벤트와 발신 ID를 D1 batch로 먼저 기록, 응답 유실/재개는 기존 ID GET만 허용. 통화 중 상태는 기존 cron에 양보하고 실제 전사 seq를 중복 제거. 동의·응답·요약·근거가 모두 확인된 reported만 완료. 기존 예약 없는 레거시 ID 및 모호한 기존 발신은 자동 재발신 금지. 명시 반복 업무는 성공한 주기 이후 신규 예약. 취소의 실제 회선 종료 연동, 운영 배포/실발신 및 기존 예약 없는 전화 복구는 미완료. 신규 Node 계약 테스트 3개 작성, 정식 실행 미검증.

- 변경: cloud-relay/work_sessions.js, work_sessions.test.js. 기존 phone-bridge gateway.py/journal.py의 UUID 중복 방지 및 상태 API를 재사용; 새 인프라·키·비용 없음. 기존 60×3초 폴링은 HTTP waitUntil 30초와 충돌. 기존 cron 상태 재조회로 대체. 실제 회선 취소는 별도. 전체 CI 대기하지 않음.

## 2026-12-01 범용 웹 업무 복수 사이트 연결

- 2026-12-01 범용 웹 업무 연결 1차: 기존 browser.task에 추가 승인 대상 sites(최대 3개) 지원. 모바일 모델 schema/인수 검증/승인 안내/기존 work metadata→서버 브라우저 실행까지 연결. 현재 사이트의 실제 문구를 fresh GET으로 다시 확인한 뒤 명시 승인된 다음 사이트의 별도 세션을 열며 임의 사이트 이동 및 미방문 단계 완료 차단. 기존 단일 사이트 호환, 이미 중단된 조작은 read-only 유지. 키/비밀번호 자동 전달, OAuth 리디렉션, 브라우저 작업 영속 체크포인트, 실제 계정 연결 UI 및 장시간 실행은 아직 미완료. 실기기/운영 배포/실제 서비스 테스트 미실시. 새 유료 서비스 없음.

## 한국형 기존 서비스 실행 경로 연결

- 2026-12-01 한국형 연동 우선 (사용자 확정): 기존 KoreanServices 21종, KoreanErrands 10개 분류, KoreanWorkflows, 기기 도구와 k-skill 후보를 재사용. Android 기존 카탈로그·보조 공식 URL의 서버 미러(korean_catalog.js)를 생성하고 기존 cloud agent 및 research work의 korea.portal 발견→공식 URL 읽기 경로 연결. 모바일 native korea.portal 21개 ID 및 보조 URL 결과 연결. 원래 4개 공개 검색 어댑터와 기존 국내 앱 업무 유지. 배송 등 공식 대상 없는 스킬 참조는 참고 문서로 구별. 목록 조회만으로 연구 완료 처리하지 않음. 인증·실제 제출·개별 API 추가, 클라우드 실제 조회 및 Android 빌드는 미검증. 서버 카탈로그는 Kotlin 소스에서 추출한 미러이며 이후 동기화 필요. 기존 공개 읽기 제한, 승인 및 개인정보 경계 유지.

## 문자·음성 공통 캐릭터 프로필

- 2026-12-01 기존 페르소나 실행 연동: Character의 이름/bio/voice/relation을 AssistantPersona 공통 프로필로 구성. 기존 MobileHarness 문자 프롬프트와 VoiceContinuity의 인증된 원래 방/세션 문맥 패킷에서 재사용. voice-agent는 기존 context_request→context 경로에 선택 프로필을 수신해 세션 Agent instructions에 말투 데이터로 한정하여 반영. 새 SDK/서비스/비용 없음, privateRoom의 문맥 제외 유지. 실제 TTS 음색 매핑 및 운영 음성 worker 배포·실통화, Android 빌드 미검증. 성격은 스타일에만 적용하며 도구 승인 정책은 불변. 향후 기존 성격 설정 전체·관계·기억·추천/능동 수행의 채널 간 연동을 추적하고 공개 구현과 비교하여 실제 사용 경로 개선 우선.

## 공개 조사 중단 복구와 자동 경로 변경

- 2026-12-01 능동 조사 복구: 기존 work_sessions 연구 루프에 서버 전용 research_checkpoint(0011 마이그레이션)를 연결. 실제 성공한 공개 조회 결과 최대 8개를 lease 조건으로 매번 저장하고 중단/사용자 답변 후 복원, 이전 관찰 시각과 출처를 유지. 재개 시 이전 자료를 새 조회로 표현하지 않도록 표시. 성공 완료 시 checkpoint 제거(정기 실행은 새 조사). 동일 허용 URL HTTP 읽기 실패 시 가용 Browser Run으로, 브라우저 실패 시 HTTP 읽기로 1회 자동 대체하여 모델 추가 호출 없이 실제 근거 확보 시도. 기존 5회 모델 루프 및 ASK/STOP 검토 유지. 새 서버 인프라 없음. 마이그레이션 적용·실제 Worker/실기기 및 전체 CI 미실시. 체크포인트는 공개 조사 한정이며 다중 서비스 변경/거래 재개, 전체 목적 의존관계 그래프는 후속.

## 통합 실행 경로 개선

- 2026-12-01 통합 실행 개선: 기존 국내 복합업무 계획에 등록 서비스와 실제 설치 앱·선행조건/대안 탐색을 연결하고, 검색 후보만으로 후속 거래 단계가 열리지 않도록 실제 읽기 근거를 요구. 기존 cloud job의 korea.portal receipt 모바일 허용 추가. 브라우저 업무 재개 시 질문/답변 문맥을 전달하고 다중 사이트 전환의 관찰 문구를 후속 사이트에 전달. 공개 페이지 조회로 가짜 로그인 세션을 생성하지 않고 기존 등록 세션만 갱신, 인증 읽기에 동일 출처 제한 재사용. 실제 저장 웹 세션 조회를 연결 화면과 모바일 모델 tool로 노출(로그인 유효성 보장 아님). 음성 통화 중 같은 원래 대화의 업무 상태를 기존 refreshTask 경로로 조회하고 외부 전화 지시 수신 ACK 추가(다른 방/복수 통화 자동 선택 차단). 기존 SDK 및 비용 정책 유지. 전체 구현 완료 아님: 직접 OAuth/범용 로그인 UI, 인증된 계정 간 API 연결, 동적 선행 업무 실행 그래프, 통합 실기기, TTS 음색, 배포·DB 마이그레이션/CI 남음. 이 변경은 소스 단계이며 실제 Android 컴파일 및 음성 연결 미검증.

## PC 연결 잔재 제거 및 실기기 보고 기록

- 2026-12-01 사용자 확정: A-4는 PC와 무관한 독립 소비자 앱. 모바일 저장소의 DominionApi endpoint 및 PC 분기 제거, PC 원격 계정/엔진 링크·주소/owner token·RPC transport·원격 job sync/reply·PC 음성 서비스와 해당 통화 보조 UI 삭제. 기존 Android 계정별 DB/기억/첨부/클라우드 업무와 네트워크 회복, LiveKit 실시간 통화·모바일 음성, 기기 실행 승인 유지. 구 버전 WorkManager PC worker 취소, 데이터 파일 삭제 없음. 모든 AI 통화 진입은 realtimeAgent. 구 engine-settings 경로 문자열만 소비자 계정 화면 리다이렉트 호환용. 외부 Google 로그인은 사용자 선택용 공식 인증이며 PC 주소 설정 아님. 일부 공유 DTO 및 과거 API/확장 UI의 미사용 선언은 남아 있으므로 전수 잔재 0이라고 기록하지 않음. 선택적 모바일 이미지 모델 주소/키 입력은 PC 연동과 별개인 기존 기능으로 유지, 소비자용 호스팅 연동으로 대체 필요. 사용자 로그인/동의는 직접 수행. 새 유료 서비스·운영 배포·데이터 삭제 없음. 소스 정리 후 Android 빌드/실기기 검증 미수행.

- 사용자 제공 실기기 검증(기준 646e30e, 06:56:03 설치): assembleDebug 성공, Android 203/203, Cloud 86/86, 전화 브리지 7/7, 앱 실행/ANR 없음, Google 로그인/free/model 확인, 받아쓰기 듣는 중 확인. sayok 및 재시도 실패, 잔여량 17→9/20 보고. LiveKit 실제 통화·국내 업무·브라우저 세션 미검증. Firebase 자동 초기화 경고(google-services.json 없음) 보고. 기존 FirebasePush는 인증된 Cloud config로 런타임 초기화하므로 경고만으로 최종 푸시 실패 원인 확정 불가. 모바일 추론 실패 예외 유형/HTTP 상태와 FCM config/등록 성공·실패 안전 로그 추가(본문·키·토큰 미기록). 채팅 실패/푸시 미검증은 별도 남은 결함. 이 검증 결과는 사용자 보고이며 이번 변경의 빌드 결과가 아님.

- 2026-12-01 사용자 확정: 소비자에게 모델·모델 공급자·주소·API 키 선택을 요구하지 않는다. A-4 모바일 하네스는 자동 추론 경로를 고정 사용하고 운영자가 AI Gateway/허용 공급자와 비용 정책을 관리한다. 기존 mobileModel 설정은 저장 호환만 유지하며 실행에 사용하지 않는다. 계정 로그인과 AI 장애는 별도 문제로 표시해야 한다. 운영 무료 한도 및 기존 비용 정책은 유지하며 신규 과금 모델을 자동 추가하지 않는다.

- 2026-12-01 추론 경로 수정: 운영 Cloudflare 조회에서 dominion Gateway 존재, 인증 활성, Workers AI postpaid, BYOK-only, 기존 AI binding 확인. 기존 chat freeProxy의 Workers AI 직접 호출을 공식 3번째 인수 gateway 지정으로 변경, 사용자 대화 캐시와 상세 Gateway 로그 수집 비활성. 외부 free provider의 비스트리밍 제한 4.5초→20초 및 전체 후보 시작 예산 45→65초. 외부 응답의 model/id/role/choices를 모바일 계약에 맞춰 정규화하고 유효하지 않은 결과의 quota 환급. 모바일 대화/복합 업무/재계획/CloudAccountRepository는 자동 경로 고정, 모델 선택 화면 및 버튼 삭제. 운영 Gateway 설정·결제방식·외부 provider·사용량 한도 변경 없음. 외부 keyless provider는 기존 승인된 직접 호출 유지(모든 공급자 Gateway 통합 완료 아님). 운영 실제 추론/배포 및 Android 빌드 미검증, 채팅 실패 확정 원인 미상. 공식 https://developers.cloudflare.com/ai-gateway/usage/worker-binding-methods/ 참조.

- 2026-12-01 사용자 확정: A-4의 LLM은 외부 무료 공급자만 사용. Cloudflare는 실행·저장·네트워크 인프라이며 Workers AI 자체 모델이나 자동 유료 fallback을 사용하지 않는다. 무료 공급자 수 확대보다 현재 기능 완성 및 실제 대화/업무 성공 우선. 신규 공급자는 시간에 관계없이 연속 대화가 가능한 충분한 일일/시간 할당량과 burst를 제공해야 하며 분당 1회 같은 공급자는 채택하지 않는다. 공급자 실제 한도/무료 조건은 검증 후 적용하고 자동 결제 금지.

- 외부 무료 전용 구현: 기존 Kilo/BlockRun만 사용, Workers AI 채팅/문서 fallback 제거, 이미지 무료 공급자 미구성은 대기 상태로 명시, Cloudflare STT/TTS 비활성(기기 인식/합성 및 별도 LiveKit 유지, 기존 명시 구성 Google 한국어 TTS 경로는 별개). 기존 도구 승인·검증을 유지하면서 외부 텍스트 모델에 JSON tool 규격 추가. 앱 추론 timeout 55초/서버 후보 예산 45초로 조정. provider 등록에 최소 처리량 및 RPM 기준 추가(현재 두 공급자 유지, 실제 연속 응답 및 약관·일일 할당 검증 필요). 소비자 일일 서비스 한도 기존 유지. 동일 Worker의 별도 owner 유료 API는 A-4 앱 인증으로 접근 불가하며 이번 범위 외. 실제 공급자 성공, 운영 배포 및 Android 빌드는 미검증.

- 2026-12-01 모바일 에이전트 실제 실행 우선: 기존 ReAct 방식의 호스트 판단→실행→관찰→재판단 루프를 유지하고 6,000자 prompt 절단을 UTF-8 12,000바이트 범위로 개선하여 후반부 도구·권한·회복 지침 손실 감소. 명확한 단일 기기 조회(시간/배터리/일정 목록/설치 앱)는 모델 없이 기존 실제 read/receipt 경로로 실행, 복합 요청/쓰기/첨부는 기존 모델 루프. 대화 요청이 전역 lock 경쟁으로 즉시 실패하지 않도록 대기 직렬화(병렬 추론 아님). 중단된 메시지 재시도는 기존 실행 기록과 겹치지 않는 다음 번호 사용, 과거 효과 자동 재실행 금지 경계 유지. context 압축 시 오래된 도구-관찰 쌍 동시 제거. 신규 JUnit 회귀 3개 작성. 실제 Android 컴파일/기기/공급자 검증 미실시, 사용자 요구 기능 완료 아님. 다음 우선순위: 실제 채팅 및 복합 조회 완주, 승인 후 업무 재개와 오류 확인.

- CI 46529566928 / build 142239574459 (d5b1198): Kotlin 컴파일 실패 1건, AvatarSceneActivity.kt:73의 제거된 container.engine 참조. PC Piper 미리보기를 기기 한국어 TTS로 교체, 재생 종료·취소 시 TTS 해제 및 렌더러 복구. 실제 기기 음성 확인과 음소 동기화(현재 talk 표정만), 후속 CI 결과는 미확인. 기존 아바타 모델·AR 기능 유지.

- CI 전수 실패 추적 기준 d83d51a: Android run 46530071750 build 성공, instrumentation 14개 중 13개 성공·GLTF 실제 녹색 픽셀 검사 1개 실패(artifact 15432755013 XML 확인). 로그는 에뮬레이터 종료 후 수집되어 `waiting for device`만 남음. Filament 1.56.0 UiHelper.java TextureViewHandler의 이미 준비된 surface 처리에서 실제 크기 대신 desiredWidth/Height를 넘기는 경로를 확인. 실제 layout 크기를 ModelViewer 생성 전에 UiHelper에 지정하고 resize에도 갱신. 기존 픽셀 인수 테스트 유지, 에뮬레이터 종료 전 logcat 수집으로 수정. StandardAvatarActivity의 남은 PC 음성 호출도 기기 TTS로 교체(정확한 립싱크는 후속). Cloud run 46529065574 89개 중 84개 성공·5개 실패: cloud_jobs_sqlite fixture의 제거된 Workers AI mock을 기존 Kilo HTTP adapter 테스트 대역으로 교체, 실제 DB/권한/취소/step/evidence 검증 보존 및 Workers AI 호출 금지 assertion 추가. 전체 Android/Cloud 재실행 결과 미확인, 실제 무료 모델 호출 및 실기기 미검증. 실제 운영 배포 없음.

- 2026-12-01 사용자 확정: 제품의 최우선은 실제 에이전트 업무 완수. 3D/AR/모델 가져오기·립싱크 기능 폐기, 기존 2D Compose 캐릭터·사진·성격·음성·기억 유지. 추가 장식용 SDK 도입 금지. PC 연결 잔재 제거, 전화/실시간 음성용 Python 서버 모듈은 별개로 유지.

- d173d79 재검증 Android build 성공, emulator 13/14: GLTF 픽셀 실패 반복. 사용자 방향 변경에 따라 3D 기능과 해당 전용 테스트를 폐기(이전 테스트 통과를 주장하지 않음). ARCore/Filament Gradle·Manifest 제거, 기존 2D Canvas와 사진 설정을 통화/프로필에 유지, 정지 아바타의 불필요한 animation clock 및 통화 파동 무한 애니메이션 제거(실측 음성 레벨 사용). 기존 로컬 모델 데이터 파일은 삭제하지 않음. PC 전용 tools/remote 소스와 테스트 제거, cloud CI를 실제 전화 bridge 단위 테스트와 Python 문법 검사로 전환. 전화·LiveKit·카메라·화면 공유·첨부·메신저·에이전트 기능 유지. Android/Cloud 재검증 미완료, 전체 잔재 및 운영 실기기 기능 미검증. 다음 작업은 모델 확보/UI 꾸미기보다 일반 채팅과 복합 에이전트 실행 완주.

- 2026-12-01 에이전트 실행 개선: cloud_agent_jobs의 공개 조사/워크플로 단계에서 실제 web.read/browser.read 영수증 없이 final을 완료로 저장하지 않음. 이미 관찰한 구조화 검색/공식 portal 후보에서 동일 허용 URL 읽기를 자동 연결, 후보 없거나 JSON 불량이면 기존 암호화 checkpoint에 교정 기록을 저장하고 다음 단계 재판단, 한도 소진 시 source_unverified 실패 처리. HTTP/브라우저 동일 URL 대체 읽기와 lease 확인 추가. 앱 복합 요청 전체 예산 90→240초(개별 추론 제한 및 9회 상한 유지), 계획 검증 실패 1회 교정, 채팅에서 복합 계획 검토 열면 자동 초안 생성(거래/발송 별도 승인 유지). SQL/Worker 회귀 테스트 2개 추가. 이전 7b25f46 Android build 및 cloud CI 성공, emulator는 폐기된 3D rig 전용 테스트 참조 때문에 컴파일 실패: 혼합 테스트 파일에서 3D 전용 테스트만 제거, 실제 암호화 journal 테스트 보존. 새 커밋 테스트/실기기/운영 배포 미검증, 외부 무료 공급자 신규 추가 없음.

- 2026-12-01 목표 중심 브라우저 실행 개선: 기존 승인 origin과 원래 목표를 유지하고 화면에 실제 존재하는 장애 근거를 인용하는 prerequisite 서비스 ID 결정 추가. 국내 공식 카탈로그의 고정 URL만 쿠키/개인 조회 인자 없이 공개 읽기, 실패 시 동일 URL Browser Run 읽기, 최대 3개 서비스. 공개 자료가 선행조건 자체의 충족이나 거래 승인으로 간주되지 않음. 기존 research_checkpoint 컬럼에 browser v2 진행 위치·검증한 사이트·공개 선행조건 관찰·시도 목록 저장(서버 전용, lease 검증); 사용자 질문/재개 시 이전 검증 사이트를 다시 실행하지 않고 현재 승인 사이트부터 시작. 완료 시 checkpoint 초기화, 불명확한 이전 외부 변경의 read-only 경계 유지. 잘못된 browser decision은 동일 10회 budget 내 재판단. 브라우저 테스트 3개 추가(고정 공개 조회, 중간 질문 재개, lease 실패 시 미실행). 새 라이브러리/모델/유료 서비스 없음. 일반화된 임의 외부 서비스 인증·선행 거래 실행과 실제 운영 배포 및 기기 검증은 남음. 이번 커밋 CI 미확인. 이전 730141c Cloud 91/91, 전화 bridge 7/7, Android build 성공, emulator 결과 별도 확인 필요.

- 2026-12-01 소비자 로그인 동선 정리: 기존 Android Credential Manager Google 버튼 및 nonce/서버 토큰 검증/계정 분리 계약 유지. 로그인 완료 후 status+me 검증으로 즉시 앱 계정 scope 진입, billing/models 조회는 로그인 필수에서 제외(계정 설정 조회에는 각각 5초 상한). 로그인 완료 후 중복 refresh 제거, 브라우저 대체는 기기 인증 실패 시 노출하고 직접 연 경우에만 polling. 로그인 화면 오류 시 Google 재시도 버튼 유지. 이미 인증된 사용자 프로필 온보딩에서 중복 로그인 및 미지원 소셜/전화 인증 화면 제거, 이름/생일/동의/비서 설정과 기존 데이터 유지. Android 공식 Credential Manager 버튼 가이드 https://developer.android.com/identity/sign-in/credential-manager-siwg 및 구현 가이드 확인. 운영 인증 API·무료 공급자·계정 데이터 변경 없음. 실제 기기 로그인 및 이번 CI 미검증. 직전 7180704 Cloud CI 성공, 이전 730141c Android build/emulator 성공.

- 2026-12-01 실제 응답 장애 우선: Kilo 공식 Gateway 주소 https://api.kilo.ai/api/gateway (https://kilo.ai/gateway)로 기존 등록 URL 교체, 기존 모델과 BlockRun 공급자 유지. HTTP 실패 상태/timeout/응답 규격 실패 유형을 비밀·본문 없이 로그 및 내부 결과로 구별. 신규 무료 공급자·유료 모델 없음. 별도 GitHub Actions 실제 무료 API 진단 추가: 합성 OK 요청만 전송, 공급자별 실제 응답 및 free-auto production router 결과 확인, 격리 SQLite 사용(운영 quota/계정 데이터 미접근). Kilo 무료 NVIDIA 모델은 시험용 및 개인정보 금지 조건이 공식 catalog에 명시되어 상용 개인비서 사용 조건 별도 해결 필요. 작업 환경 외부 DNS 불가로 직접 호출은 실패, 진단 CI 결과 및 Cloudflare 실제 운영 경로/실기기 미확인. 운영 Worker는 06:15 배포 이후 변경 없음. 소스/테스트 주소 변경은 실제 장애 원인 확정이나 운영 복구가 아님.

- 2026-12-01 참고 ZIP 41장 재검토: 1000024124.jpg는 상단 통화 패널(캐릭터/시간/스피커/종료/음소거)과 하단 기존 채팅·메시지 입력이 공존하며, 1000024134.jpg 및 1000024154.jpg는 전체화면 통화. 사용자 확정: 기본 통화는 동일 채팅 화면에 표시, 별도 통화 화면은 명시적 확대 상태만. ChatRoomScreen 하단 입력 옆 전화 버튼으로 현재 방의 CallSession 시작(자동 화면 이동 없음), 기존 CallScreen을 embedded 모드로 재사용하여 권한/LiveKit 서비스/시간/음소거/스피커/종료 공유. 채팅·첨부·업무카드는 유지, 확대 후 축소는 통화 유지, 다른 화면의 통화 바는 원래 채팅 복귀. 영상/화면 공유는 확대 화면 기존 기능 유지. 실제 기기 화면·동시 채팅/통화 검증 및 운영 추론 복구 미완료. 41장 중 해당 동선 근거 확인, 전체 화면 픽셀 일치 주장 없음.

- 2026-12-01 실기기 b5bc779 사용자 보고: Android 191/191, Cloud 94/94, 전화 7/7, APK 설치 성공; Credential Manager framework 오류로 Google 로그인 화면에 정체, 채팅 미진입. 운영 Worker d00afb46 미배포 상태. Google 브라우저 경로를 기본 버튼으로 복원하고 기기 인증을 선택지로 유지, 취소/오류 후에도 브라우저 항상 접근 가능. 기존 Kakao/Naver OAuth callback에 모바일 inference pairing 연결(상태 쿠키, pending 검증, owner bearer 발급 없이 기존 기기 세션 승인), public-config 지원 및 실제 설정에 따라 버튼 활성화. 운영 설정 조회 Google만 등록, Kakao/Naver 키 없음; 이메일도 별도 연결 필요. 기존 Google 계정 데이터 보존, 소셜 계정은 별도 ID(자동 병합 금지). 공식 Android Credential Manager troubleshooting, Kakao REST API, Naver 로그인 개발 가이드 검토. 실제 외부 무료 진단 46539012662: Kilo HTTP200 OK 1326ms, free-auto HTTP200 OK; BlockRun Lightning HTTP429, Super 모델 식별 검증 실패. 운영 배포·실기기 인증/채팅은 미검증, 새 CI 미확인. 다른 PC/웹 인증 경로 유지.

- 2026-12-01 사용자 로그인 UI 수정 지시: 로그인 전 계정설정 화면 형태 폐기, 기존 OnboardingScreen의 LoginButton 재사용(실제 연결 여부 enabled 적용), 캐릭터·Dominion 타이틀·언어 전환·소셜 버튼으로 구성. Google 기본 버튼은 공식 Credential Manager 네이티브 경로로 복귀, 브라우저는 실패 시 사용자가 직접 선택하는 예외 경로. 카카오/네이버는 기존 모바일 OAuth 연결 및 서버 설정 여부에 따라 활성화(현재 운영 미등록), 미구현 Apple/LINE/전화 로그인은 가짜 동작으로 노출하지 않음. 계정 확인 timeout 12초, 인증 실패 메시지 표시. 참고 ZIP 41장 재열람: 로그인 첫 화면 원본은 포함되지 않아 과거 자체 온보딩 디자인을 재사용했으며 픽셀 일치 주장 없음. 운영 서버, 인증 키, 계정 데이터 변경 없음. 실기기 성공 주장 없음. 사용자 요청대로 전체 CI 대기하지 않음.

## 2026-12-01 — 모바일 도구 문맥 압축 복구

- 2026-12-01 모바일 실행 문맥 보존 (827dacf, 2aa5aa87): MobileCore.compact의 23,000 UTF-8 바이트/12 메시지 압축에서 최신 도구 호출·관찰 및 교정 쌍을 함께 보존한다. 한글/첨부 때문에 한도를 초과하면 이전 이력부터 제거하고 마지막 관찰만 UTF-8 경계에서 줄이며 축약 사실을 명시한다. 원본 사용자 요청/시스템 및 저장된 실제 영수증은 유지. 더 이상 압축 불가 시 기존 evidenceAnswer 경로로 확인된 결과를 전달하며 교정 한도 실패도 명시한다. 새 라이브러리/공급자/유료 인프라 없음. 독립 Kotlin JVM 재현(CloudChatMessage 최소 대역, 압축 함수 및 UTF-8 helper 복사)에서 긴 한글 관찰 22,998바이트, 최신 교정 쌍 보존 확인. Android JUnit 2개 작성, 실제 Android/전체 CI/실기기/운영 배포 미실행. 운영 로그인·검색 완료·음성 및 외부 모델 데이터 정책은 여전히 별도 확인 필요.

## 2026-12-01 — 로그인 경로 감사

2026-12-01 로그인 경로 감사(소스 기준 b8023df): MobileGoogleSignIn, CloudAccountScreen, CloudAccountRepository, DominionAppRoot, MainActivity, AppContainer, AndroidManifest, client/build.gradle.kts, cloud-relay/index.js/app_auth.js/connect_page.js/mobile_google_login.test.js 확인. 실제 운영 dominion-cloud 설정 GET: d00afb46-7f14-4524-82d4-82512a373a18 100%, GOOGLE_CLIENT_ID·DB·EXTERNAL_FREE_ENABLED·KEYLESS_FREE_ENABLED 및 LIVEKIT_URL/API_KEY/API_SECRET binding 존재, Kakao/Naver OAuth 미등록. 값/비밀 미조회. 네이티브 로그인은 Google 1회 선택 후 기기 nonce/서명/권한 검증; 브라우저 경로는 별도 승인 버튼 및 PC 안내 잔재. app_auth 승인 7일 고정/갱신 API 없음, 앱 루트는 로컬 verifiedAccountId만 확인, 서버 만료/취소 동기화 및 인증 장애 분리 개선 필요. Gradle 고정 서명 설정 없음; 실제 설치 APK SHA-1 및 Google Console Android/Web OAuth 등록값, 실기기 오류 세부 로그 미접근으로 원인 확정 불가. Google 검증 테스트는 주입 fixture이며 실 OAuth 검증 아님. 공개 config URL 조회 실패. 제안: nonce 및 inference 권한·기존 계정 ID 보존, 모바일 인증 상태/자동 갱신·철회·로그아웃 통합, 브라우저 대체 경로에 PC 승인 안내 제거(명시적 사용자 동의 및 기기 바인딩 유지), 고정 서명 등록 대조 후 실기기 확인. 코드/운영 설정/계정 데이터 변경 없음. 기존 PC 인증 계약 유지.

- 2026-12-01 사용자 지시: A-4 모바일 로그인에서 PC 연결 잔재 제거. 코드 기준 6f831cd: 앱의 /v1/apps/start/status/disconnect 호출을 /v1/auth/mobile/start/status/logout으로 전환, 전용 /mobile/sign-in 및 /v1/auth/mobile/browser/complete, /v1/auth/mobile/renew 추가. 신규 세션은 inference 고정, PC capability 요청/상태/갱신/로그아웃 및 모바일 브라우저 진입 차단. 기존 Google sub 계정 ID, D1 app_sessions 데이터, 암호화된 앱 토큰·전화/FCM/업무 계약 보존. 기존 /connect URL은 저장된 레코드 검증 호환에만 허용하며 신규 모바일 브라우저는 전용 URL 사용. 기존 engine-settings UI 라우트 제거. 네이티브 Credential Manager는 Activity context 명시. 모바일 승인 세션 30일, 만료 7일 전 자동 갱신(최초 승인 후 최대 180일), PC 세션 7일 유지. 앱 활성 상태 60초 간격 유지 확인, 일시적 네트워크 오류는 계정 삭제 없음, 서버의 명시 만료/철회 및 unknown 410에서만 재인증. 새 서버 API 미배포(404 등)와 세션 소멸 구별. 브라우저 대체는 동일 Google 로그인 및 명시적 기기 승인(동의 보호) 유지, PC 안내 삭제. 공용 Worker의 PC 제품용 API 및 저장 스키마는 타 제품 영향 방지 위해 보존; 전체 A-4 파일 PC 잔재 전수 제거 증명 아님. 검증: 실제 갱신 SQL을 격리 SQLite에 실행하여 활성/만료/철회/PC/최대기간/갱신 경계/조기 갱신 차단 7개 assertion 통과. Worker 회귀 테스트 2개 작성, 전체 CI·Android 빌드·실기기 OAuth 미실행. 운영 Worker d00afb46의 실제 배포 번들 GET에서 새 /v1/auth/mobile/start 및 renewMobileApp 부재 확인. 전체 공용 번들 임의 덮어쓰기 미실행. 새 APK는 모바일 API 배포 후 검증 필요; 실제 Google Console Android/Web OAuth SHA-1·APK 서명/실기기 로그 미접근, 최초 Google Credential Manager 오류 원인 별도 확정 필요. 신규 인프라/유료 서비스/계정 데이터 변경 없음.

## 2026-12-01 — PC 실행 경로 및 스키마 생성 잔재 제거

2026-12-01 — PC 잔재 삭제 재지시. ba00cc8, eff9a1c, ea25561, 8752fad: 서버 PC 원격 RPC/WebSocket/기기 승인/PC inbox 및 Expo 발송 코드 삭제, Android 구형 PC HTTP·메신저 어댑터 및 SSE 연결 함수 삭제, 모바일 FCM/인증과 공유 DTO 유지. 이번 변경으로 PC 전용 테이블 생성 SQL 0002/0003도 활성 마이그레이션에서 제거하고 모바일 FCM 테이블만 만드는 0012_mobile_push.sql 추가. 이미 적용된 D1 테이블·계정·토큰·대화·기억 데이터 및 마이그레이션 이력은 삭제하지 않음. 기존 app_sessions의 capability 컬럼이 포함된 기본 계정 스키마 필요. 운영 공용 Worker 배포 교체와 실제 기기 로그인은 미실행; 전체 Android/Worker 테스트도 미실행. 새 독립 Worker를 배포할 때 다른 제품의 운영 경로를 덮어쓰지 않으며, Google Console 서명 및 모바일 API 실기기 검증 필요. 전체 PC 잔재 0 또는 로그인 성공을 주장하지 않음.

## 2026-12-01 KST — 모바일 전용 서버 실배포·네 공급자 로그인·main 이력 재시작

- 사용자 직접 승인: 기존 client/build·.gradle·.kotlin 안 빌드 하위 폴더 사용, 과거 커밋 전체 제거와 main 강제 푸시. 후속 확정: Cloudflare는 모바일 전용, 도메인/웹은 유지. 과거 버전 혼용을 막기 위해 현재 소스를 부모 없는 새 이력으로 시작하며 개인 데이터는 보존한다.
- 진입 main/origin 5bf66596256f426b671a8dcfc1443b48425a32c5, 작업 트리 clean, GitHub HANDOFF SHA 대조. 원본 ZIP 41 JPG 목록과 1000024116.jpg 직접 확인. PIL 미설치 contact sheet 실패 후 단일 이미지 열람. 비공개 원본/스크린샷은 미추적 build 안에서만 확인.
- 카카오→네이버→Google→Apple 공통 로그인 버튼, 테마 브랜드 색상 공유, 미등록 공급자 실제 상태 재확인·오류, Google 네트워크 준비/검증 시간 상한 및 항상 접근 가능한 브라우저 대안. CloudPairing를 MobileSession으로 정리하되 암호화 namespace·Keystore·JSON·토큰·account ID 보존. 本체/PC 본체를 가정한 화면 문구 정리, 순수 작업 DTO 저장 필드는 유지.
- Apple 공식 code/query/no-scope, state cookie 및 서버 코드 교환, 실제 Web Crypto RSA 서명/JWKS·iss/aud/nonce/iat/exp 검증 후 기존 모바일 inference 승인. SQLite fixture로 wrong nonce/audience/만료/위조서명/replay/missing cookie 거절 검증. OAuth 성공으로 가장한 테스트 아님.
- 운영 Cloudflare 초기 OAuth 9109 만료→기존 refresh token 갱신으로 접근 복구. 처음 배포 시 기존 namespace exports 누락 100402 거절; 실제 use_sqlite=true 확인 후 AssistantSocket export 선언 보존. 410 응답만 하는 저장 namespace 수명 유지용 클래스이며 RPC/WebSocket/PC 라우트나 앱 binding 없음. 기존 namespace 데이터 미삭제.
- 실배포 9595a2a7-b8b2-4b82-b906-e423489bec64 후 사용자 UX 정정으로 2c451602-d6ca-48dc-903b-c7a68de1c80b 100% 배포. AI·ASSISTANT_LINK_ENABLED·ASSISTANT_SOCKET binding 제거. DB·KV·Browser·LiveKit와 secret 5개 이름 보존, minute cron 유지. 별도 dominion-website 수정 안 함. 운영 D1 schema read-only 확인, 기존 테이블/개인 데이터 삭제·마이그레이션 재실행 안 함. 합성 인증 smoke는 신규 pending 하나를 만들고 그 토큰만 revoke함.
- 실제 HTTP: public-config 200/mobile_session_api=1/Google=true, app_pairing·assistant_link 부재. start/status/logout 200, pending renew/위조 credential 401. /connect, /v1/apps/start, /v1/apps/status, /v1/assistant/devices, /v1/assistant/socket 모두 404. 기존 Kakao/Naver/Apple binding 없음.
- Android JDK 미지정 첫 Gradle 실패 후 설치된 openjdk@17 지정, offline testDebugUnitTest+assembleDebug 성공 196/196. Worker 최종 101/101. Galaxy S25 APK update 설치 성공, 실제 네 공급자 첫 화면 렌더링 확인. 기기 잠금은 사용자 해제 후 검사. Credential Manager는 GetCredentialCancellationException 지속; native 성공 아님.
- 사용자가 중간 DOMINION Cloud 화면을 거부: 해당 제목/인프라 카드/추가 완료 버튼 제거, Google 공식 prompt 및 credential callback에서 검증 후 앱 자동 복귀, 다른 소셜 callback 동일 처리. MainActivity 복귀 intent는 인증 증명이 아니며 status/me로 확인하고 채팅 공유 텍스트로 처리하지 않음. VM에서 자동 완료·HTTP 실패 시 복귀 금지·성공 시 1회 복귀·중복 callback 방지 검증. 실제 사용자 계정 선택/자동 복귀/대화 성공은 아직 인수 중이며 성공으로 기록하지 않는다.
- 남음: 실제 Google 인증·네이티브 SHA-1/Google Console 설정 문제, Kakao/Naver/Apple 서비스 등록 및 서버 전용 credential, 실제 채팅·검색 최종 결과·지속 음성·SIP/FCM. 새 유료 공급자/자동 결제 없음. 과거 커밋 강제 푸시 결과는 후속 실제 기록을 따른다. GitHub 캐시/PR refs/타인 clone 객체 완전 소거라고 주장하지 않는다.

### 실제 원인 확정 — Google Android OAuth 미등록 (10:04 KST)

- 브라우저 FedCM 계정 선택창이 실제로 나타났지만 사용자가 원한 네이티브 UX가 아니라는 지적을 받음. Google 기본 버튼은 기기 Credential Manager를 유지하며 브라우저는 오류 후 명시적으로만 선택하도록 정정. 일시적인 브라우저 기본 변경은 최종 채택하지 않음.
- GetGoogleIdOption(filterByAuthorizedAccounts=false, autoSelect=false) 비교 실행에서 NoCredentialException. 해당 시각 10:04:15의 Google Play services Auth/GetTokenResponseHandler 원본 로그에 Android application is not registered to use OAuth2.0 및 package name/SHA-1 확인 요구가 반복됨. 이로써 단순 기기 취소가 아닌 Android OAuth 등록 불일치를 확인. 비교 구현은 폐기하고 Google 공식 버튼용 GetSignInWithGoogleOption 유지.
- APK apksigner 실제 측정: 패키지 com.dominion.mobile, SHA-1 84:74:CF:2F:D2:72:F7:27:9B:38:0D:D8:2C:1E:D8:B2:11:76:FD:DA. Google Web client project number 625778435134. 등록 대조/수정이 필요하며 SDK 교체나 UI 변경만으로 해결됐다고 하지 않는다. 로컬 gcloud 인증 없음. Google 콘솔의 실제 프로젝트 접근 및 Android client 등록을 이어서 시도.
- main 부모 없는 새 커밋 생성, --force-with-lease로 원격 main 교체 성공. 원격 main commit count 1, 부모 없음 확인. 현재 후속 로그인 UX 정정과 원인 기록을 같은 root commit에 amend해 반영한다. 로컬 reflog/세션/백업은 삭제하지 않음.

### 10:07~10:10 KST 후속 실제 조치

- 로그인된 휴대폰 Google 콘솔에서 프로젝트 625778435134의 client 목록을 확인: 웹/데스크톱만 있고 Android 없음. 동일 프로젝트에 `A-4 Android local debug`, 패키지 com.dominion.mobile, 실제 APK SHA-1 84:74:CF:2F:D2:72:F7:27:9B:38:0D:D8:2C:1E:D8:B2:11:76:FD:DA로 Android OAuth client 생성 성공. 기존 웹/데스크톱 client는 삭제/수정하지 않음. Android client ID를 서버 audience로 바꾸지 않음.
- 동일 디버그 서명이 CI에도 필요하므로 기존 로컬 debug.keystore를 저장소 밖에서 읽어 GitHub Actions `A4_DEBUG_KEYSTORE_B64` 암호로 등록. private key/암호 원문은 Git·출력·문서에 기록하지 않음. workflow 두 job은 기존 RUNNER_TEMP 파일에 복원하고 A4_DEBUG_KEYSTORE_PATH를 Gradle에 전달, 없으면 임의 새 키 대신 실패. 로컬은 기존 키 유지. release/Play App Signing은 별도 등록 대상이다.
- Android 등록 후 native Credential Manager가 실제 계정 선택/reauth를 마치고 credential을 반환. 서버 승인까지 진행했으나 계정 설정 화면에 남는 오류 관찰. 로그인 후 계정 repository 전환이 UI thread에서 Room loadState를 호출하는 경로를 확인해 IO로 이동, 상태 parent에 인증 완료 callback 연결. 계정 scope 변경 시 이전 VM 제거/Activity 재생성을 우선하고 같은 scope의 인증 완료도 즉시 앱 gate를 닫는다. 후속 실제 메인 화면 확인은 아래 기록을 따른다.

### 10:11~10:16 KST 실제 앱 진입 및 AI 장애 구분

- 수정 APK에서 저장된 실제 Google 계정으로 메인 대화 목록/몽글 대화 진입 확인. 사용자 입력은 실제 전송 실패 상태였고 DominionInference 로그 HTTP502/503. 로그인 성공과 AI 응답 성공을 구별한다. 사용자 확인: Kakao/Naver/Apple에 등록한 개발자 앱 없음.
- AppViewModel의 모든 오류를 Google 계정 연결·모델 응답·무료 이용 한도와 묶던 안내를 삭제. HTTP401/403 재인증, 429 이용 한도, 502/503/504 AI 응답 서비스, IOException 네트워크로 분리. 계정 설정 부제의 Google/무료 모델 안내도 서비스 이용 정보로 정정.
- 사용자 최신 지시: 등록된 Cloudflare AI Gateway 사용. 현행 free_provider_router는 Kilo/BlockRun direct fetch이며 Gateway를 사용하지 않음을 확인. API 관리 토큰은 Gateway 조회에서 403/10000. 휴대폰 대시보드 session도 로그인 안 되어 조회 불가, 사용자 직접 관리자 로그인 요청. Gateway 실제 provider/default alias/무료 허용 모델을 확인하기 전 임의 유료 모델 또는 Unified Billing fallback 추가 금지. AI binding은 external BYOK Gateway에도 쓸 수 있으므로 Workers AI 모델과 구별해야 한다. 현재 배포본은 AI binding 제거 상태이며 Gateway 통합 완료 아님.
- 실제 Kilo 단일 합성 HTTP 호출은 host curl에서 200/OK. 이것은 Worker 실행/앱 긴 prompt 성공 증거가 아님. 운영 provider quota/cooldown 메타데이터만 조회, 한도 리셋 안 함. 임시 Worker tail 생성 후 websocket 접속 실패, 해당 tail만 종료/삭제. 사용자 요청·토큰·대화 원문 로그 미수집.

### 후속 Gateway 구성 및 외부 무료 가입 승인

- 사용자 Cloudflare 직접 로그인 후 session GET에서 실제 Gateway 및 provider_configs 0 확인. 활성 custom provider 0. Kilo custom URL /api/gateway/v1→/api/gateway 정정/활성, BlockRun 기존 검토 어댑터용 custom target 추가. 대시보드 API 직접 mutation은 HTML403으로 거절되어 정상 API 토큰 UI에서 해당 계정 Gateway Read/Run/Write만 가진 A-4 AI Gateway 토큰 생성, server secret에 전달. 비밀값은 브라우저/프로세스 메모리에서만 전달, 출력·Git 저장 없음. 실제 Gateway 합성 호출은 no-wholesale 및 기존 byok_only 비용 보호 때문에 2044 거절. 이 보호를 해제하지 않음.
- gateway-only free-provider passthrough 어댑터 및 token 미설정/direct fallback 금지/비밀 upstream 유출 방지/유료 공급자 거절 회귀 추가. Worker102/102. 아직 gateway-only 운영 활성화/실제 무료 응답 완료 아님. 현재 운영 모바일 소스 배포는 2c451602 및 후속 secret 변경 버전이며 나머지 소스는 root amend 진행.
- 사용자 승인 확장: 본인 계정으로 외부 무료 공급자 가입/키 발급 및 Gateway 등록, 무료 모델만 허용. 1RPM 등 연속 호출 불가 제외, 충분한 총량/burst·무료 조건·개인정보 정책 확인. 신규 결제/자동 충전 승인 없음. 실제 계정 생성/키 등록/호출 성공은 각각 구분해 후속 기록한다.


### 2026-12-01 KST — Gateway 실제 BYOK 연결과 에이전트 읽기 업무 복구

- 사용자 후속 확정: 모든 사용자의 앱은 운영자 중앙 Gateway 키를 공유하며 소비자 가입/키 요구 없음. 무료 총량은 공급자 계정별 공유이고 키를 여러 개 만들어 우회하지 않음. 이후 사용자가 공급자 추가 가입을 멈추고 에이전트 실행을 우선 지시하여 신규 공급자 확대 중단.
- 기존 Groq 계정의 Free $0 및 GPT-OSS 120B/20B 각각 30 RPM/1,000 RPD/8,000 TPM/200,000 TPD를 실제 콘솔에서 확인. 별도 A-4 mobile gateway 키 생성. 연결 과정에서 일회 표시 키를 메모리에 확보하지 못한 첫 신규 키는 해당 A-4 키만 revoke 후 재발급, 기존 사용자 키 3개 유지. 비밀값은 메모리에서만 전달. Inference APIs ZDR enabled를 재조회 확인, Global ZDR·Batch/LoRA 미변경. 결제/카드/업그레이드 없음.
- Gateway provider_configs가 store_id 누락으로 거절됨. 정상 UI가 default_secrets_store 생성·Gateway 연결. 기존 account catalog의 Groq는 groq-direct placeholder여서 잘못된 초기 키 항목 생성, 이후 native groq에 맞는 dominion_groq_default/ai_gateway scope secret과 alias=default/default_config=true를 구성. native 120B/20B 합성 실제 200 확인. runtime 토큰은 기존 A-4 전용 토큰만 회전 후 Worker secret에 즉시 갱신. 초기 Gateway token 원문 재조회 불가·Wrangler OAuth 만료를 각각 확인하고 정상 UI 회전/기존 OAuth refresh로 처리.
- free_provider_router에 검토된 Groq 모델 2개/Gateway-only BYOK/무료 플래그 추가. 일일 총량을 분당 평균으로 환산해 연속 호출 공급자를 잘못 제외하던 규칙 정정, 실제 RPM과 장기 총량 각각 보존. 모델별 실제 quotaPool/쿨다운/회전을 사용하며 기존 익명 공급자는 공유 pool 유지. 운영 Kilo/BlockRun/KEYLESS 플래그 0.
- GPT-OSS native function tools 및 nativeFunctionHistory를 실제 freeProxy에 연결. 제안은 nativeFunctionReply allowlist를 통과한 canonical JSON으로만 앱에 전달하고 실행·승인·영수증은 모바일 host가 계속 소유. 추론 reasoning 노출 비활성/effort low, 병렬 tool 제안 금지. 검증되지 않은 도구/복수 호출을 임의 실행하지 않음.
- Worker 첫 gateway-only b7c78e8a 배포 후 앱 502/503 지속. 진단 이름 추가 f60ab4d9 배포, 실제 tail에서 두 모델 transport_or_protocol 확인. 공식 Cloudflare Request 문서로 compatibility 2026-11-18의 redirect:error 지원 누락 확인. manual로 변경해 3xx를 성공으로 읽거나 redirect 목적지에 credential을 전달하지 않도록 유지. cddb5af7-9c43-4dd9-b4b8-b0d4f996472c 100% 배포 후 실제 요청 복구. 자동 DO/DB 삭제·quota reset 없음.
- 사용자가 갤러리의 Google 계정 통합 토스트를 다시 지적. 수정 APK 미설치를 인정하고 10:54 실기기 update 설치, 이후 사용자가 캡처한 새 AI 서비스 실패 안내로 Google 문구 제거 확인. 오류 안내 변경과 AI 복구를 구별.
- 실제 Galaxy S25 10:59 한국어 응답, 11:00 배터리·시각 읽기 2개 완료 카드 6초. 작업 상세에서 실제 clock ISO +09:00/배터리96% 충전 receipt 확인. 모델이 오전을 오후로 오표현한 실패 보존, clock에 한국어 오전/오후·24시간·시간대·ISO를 명시하는 formatter 및 오전/오후/자정 회귀 추가. Android 198/198+assembleDebug, 새 APK 설치 성공.
- 11:03 실제 python.org/downloads/ web.read receipt와 출처 URL 포함 한국어 최종 답변, 완료 4초. 별도 공식 페이지 조회와 버전 내용 대조. 전체 검색·로그인 브라우저/외부 제출/전화 완료가 아님. 읽기 agent 경로만 실제 확인.
- Worker 105/105. 일일 총량과 burst 분리·모델 쿨다운 분리·native proposal/실제 receipt history 쌍·no-wholesale/기본 BYOK·redirect 거절 테스트. 로컬 실제 Gateway 호출에 메모리 SQLite 합성 계정만 사용; 운영 계정 토큰 발급/인증 우회/실제 사용자 quota 리셋 안 함.
- Node tail 실험은 trace-v1 protocol 및 client mask 문제로 제한되어 Python 표준 TLS/WebSocket의 제한된 메타데이터 진단으로 전환. 해당 임시 tail ID만 종료/삭제; 대화/헤더/비밀 원문 수집 안 함. 후속 main root amend/원격 확인, CF token Run 권한 축소 및 clock 실기기 최종 문장 재검증을 마무리한다.

- 11:04 수정 APK의 clock native 호출 재검증: 실제 한국어 오전 11시04분57초 최종 답변/완료4초 확인. 첫 오후 오표현을 기존 사건에서 지우지 않고 후속 수정 결과로 남긴다.

- 11:07 A-4 AI Gateway 런타임 토큰을 기존 특정 계정의 AI Gateway Run만 남기도록 정상 UI 업데이트. 이후 실제 Gateway 200/OK와 관리 GET403을 대조해 권한 축소 확인. 키 원문 임시 프로세스 참조/브라우저 global 해제, 새 키 표시용 작업 탭만 닫고 휴대폰을 앱으로 복귀. ADB forward tcp:9227만 제거.

- 사용자 키패드 가림/문서 저장 여부 지적: 문서는 실제 로컬 갱신됐으나 아직 후속 원격 푸시 전이라고 답변. ChatRoomScreen 기존 send(버튼/IME 공용) 및 첨부 전송, lifecycle ON_STOP에 키보드 숨김·포커스 해제 추가. 기존 imePadding/adjustResize·초안·다시 탭해 입력하기 유지. 빌드/실기기 확인 후 후속 결과 기록.

- 키패드 첫 실기기 검증: 전송 전 mInputShown=true→버튼 전송 후 false/채팅 전체 영역 실제 확인. 빠른 Home→복귀에서는 ON_STOP 이전에 재개되어 키패드가 남음. ON_PAUSE/ON_RESUME에서 강제 포커스 해제로 보완, 다시 assembleDebug 성공. 합성 Reply OK 요청은 실제 OK 답변 확인. 복귀 보완은 최종 APK 설치 후 재검증한다.

- 최종 키패드 APK 설치/실기기 재검증 완료: 실제 UI label로 채팅→몽글→입력란 진입, mInputShown=true 확인 후 Home/복귀하여 false와 채팅 화면 직접 확인. 전송 후 숨김은 앞선 동일 send 경로에서 실제 확인했고 최종 보완은 pause/resume 강제 포커스 해제. 무관한 페이지에서 IME=false인 것을 성공 증거로 사용하지 않음. 최종 assembleDebug 성공, 서버105/Android198 테스트 결과 유지. 코드/관리 문서는 같은 부모 없는 main root amend로 반영한다.


## 2026-12-01 KST 후속 — 자료 확인→문서 생성→보관함 경로

- 사용자 “하던 것 이어서/무엇을 했는지” 요청. main root c4d9c1323864b847cdada3069f5d7a84552040a6 로컬/원격 일치·부모없음·작업트리clean 확인. GitHub API로 HANDOFF 키패드/실기기 실행 기록 실제 반영, 해당 HEAD Android CI success 확인.
- 다음 실제 기능으로 읽기→문서 생성→승인→보관함 저장 점검. 앱에 공개 Python 다운로드 페이지 기반 짧은 한국어 검증 문서 요청. 기존 native flow는 실제 web.read 없이 document.create 승인부터 요청함. 후속 실제 생성된 v1에는 근거 없는 예시 출시일(2026-11-15), 성능12%/기능/설치 안내 등 확장 내용 관찰. 사용자/테스트 생성 파일 및 대화는 삭제하지 않음.
- 같은 요청의 원문 읽기를 host가 강제하고 성공 receipt만 후속 문서로 전달하는 MobileCore helper/교정 guard 추가. 읽기 전 거절된 제안이 seen에 남아 읽기 후 같은 제안을 중복으로 막던 문제 정정. 원본 요청과 sourceEvidence를 승인된 작업 metadata에 전달, 최대3발췌/개별1800자/JSON6000자. worker는 original request 우선·근거 외 날짜/기능 추정 금지, source 누락은 waiting. metadata는 새 서버 조회를 주장하지 않는 비신뢰 기기 자료. 기존 증거 원문과 데이터 형식 보존.
- 문서 추론 도중 취소 후 늦게 도착한 결과가 파일을 생성하던 경로에 owns 재확인. 취소 중 put/commit 전체 원자성은 후속 과제, 완료로 과장하지 않음. 테스트는 source 전달/원래 지시 우선/실제 asset 바이트·계정 격리/자료 누락/추론 중 취소를 확인.
- Worker108/108, Android199/199 및 assembleDebug 성공. 기존 OAuth 만료 갱신 후 Worker 1a11ec22-5545-45b2-9737-d36d0254e30e 100% 배포, 기존 secret/DB/KV/LiveKit 보존. 새 APK Galaxy S25 update 설치 성공. 같은 공개 출처/짧은 문서 과제로 v2 실제 비교 인수를 이어감. 새 가입/과금/모델/디렉터리/마이그레이션 추가 없음.


### 2026-12-01 후속 사용자 피드백과 재연결

- 사용자는 중간 자율성도 일반 작업을 매번 묻지 말 것, 인증·결제·모호한 결정만 한국어로 물을 것, 이미 연결한 계정 재사용을 재확정. 원본 ZIP의 자율성 4174/4176/4178 및 통화 4134/4154를 직접 확인. macOS Vision accurate OCR로 후보를 찾았고 통화/권한 원본만 기존 client/build에 추출, Git 제외. 사용자 원본 이미지/전화번호는 문서에 복제하지 않음.
- 기존에 자율성 저장값/실행 정책이 없었음을 확인. 3단계 UI/적용, 이전 설정 호환, 기존 호스트 승인/실행 경로의 조건부 연결, 한국어 검토 문구를 추가. 원본 요구에 따라 새 화면을 연결했으며 외부 SDK나 새 하네스를 설치한 것이 아님. 정책 회귀 포함 Android202/202 및 assembleDebug 성공(후속 최종 빌드도 종료 전 확인).
- 문서 비교 v2는 실제 자료 read receipt→검토한 테스트 요청의 승인→완료/산출물1개/원래 대화 보고 확인. 내용은 버전/공식 URL만 보존됐으며 첫 v1의 근거 없는 예시 날짜/기능/설치법 문제를 성공으로 고치지 않음. 3:07 완료는 수동 승인 대기 포함이며 생성 지연 측정값 아님. v2 보관함 직접 열기/다운로드는 추가 확인 필요.
- 전화 검증 중 자동화가 검증 문서 업무방을 열어 사용자에게 파일 안내가 보이는 혼선을 만들었음. 이후 기존 몽글 DIRECT 대화로 돌아가 기본 채팅에서 TASK 기록 분리, 호출 진입/캐릭터 화면/단일 전역 음성 표면 연결. 사용자 데이터/업무 기록 삭제 없음.
- 기존 목소리 선택은 미리듣기에만 연결, 기본 전화 버튼은 작은 LiveKit 패널, 일반 음성 출력 버튼은 소리 끄기였음을 확인. 기존 모듈을 연결해 수화부/스피커 실제 전환과 마이크만 mute로 수정. 최초 새 큰 화면은 원본 참조 배치와 달랐고 원본 통화 이미지 확인 후 상단 비서/하단3버튼 배치 및 시스템 하단 inset으로 정정.
- 16:34 Galaxy S25 기존 몽글 대화에서 TTS 첫 인사 started/completed, 실제 speaker route/MODE_IN_COMMUNICATION 확인. 이후 사용자 음성 전사/모델 응답과 여러 재생 시작을 확인했으나 사용자는 장황한 파이썬 예시/불필요한 후속 질문을 지적. 이는 성공으로 간주하지 않는다. 새로운 장문 persona 규칙을 먼저 작성한 판단도 사용자에게 지적받아 제거. 기존 voice-agent/agent.py INSTRUCTIONS·연속 대화 정책을 찾아 native 음성 경로에 연결했으며 현재 실제 짧은 답변 재검증을 이어감.
- 기존 Groq Free/Gateway BYOK에 Whisper turbo STT를 연결하여 AEC 끼어들기 후 전사를 기존 hosted 계약으로 처리. 새 키/결제/WorkersAI 모델 없음. D1 운영 집계에서 실제3회/20audio seconds STT 예약 확인(개별 응답200/인식 정확도 증거와 구별). Worker113/113, 운영 ac5c72ff-917c-4c25-93e2-6ce08693d78f 100%, 기존 DB/KV/secret6개 보존 확인.
- 계정 연동 방식 조사: Composio의 채팅 Connect Link/서버 credential 주입, Browser Use secret isolation의 실제 한계, Google 재동의 없이 권한 재사용 확인. 기존 WebView 인증 snapshot이 value를 읽던 문제를 보완. 전체 OAuth 카드/실서비스 연동 완료로 기록하지 않는다.
- 조사/구현/운영/실기기/남은 검증을 분리한다. 기본 전화의 한국어 발화 품질·연속 복귀·끼어들기·mute 중 재생 유지, 외부 실제 SIP 통화, 모든 연결 서비스 완주는 계속 검증 대상이다.


## 2026-12-01 — 고성능 무료 모델 크기순 자동 전환

- 사용자 지시: 무료 제공자만 사용, 20B 미만 제외, 가장 큰 모델부터 시도하고 한도 초과 시 사용자 중간 경고 없이 순차 하향. 현재 모바일 실기기 검증 중인 서버는 그대로 유지.
- `free_provider_router.js`: 각 route에 수동 검토 `parametersB`를 요구하고 20B 미만 차단. Groq 120/20B, Kilo 550B, BlockRun 120/30B, OpenRouter free 235/70B 고정 후보. 큰 모델 우선 정렬, Kilo/OpenRouter 저장된 BYOK 별칭 `ai4` 명시, OpenRouter `:free` 모델만 허용하고 유료 모델 차단.
- `index.js`: 이전 공급자별 후보 중복 제거가 동일 업체의 대체 모델을 누락하는 문제를 수정. 전체 7개 승인 후보를 같은 공통 시한 내 순서대로 시도. 외부 429/502/503은 다음 후보로 넘어가고 사용자 한도 429는 종료.
- `wrangler.jsonc`: 다음 배포를 위한 Kilo/OpenRouter ON, BlockRun OFF. **현재 실서비스 Worker 설정은 이전 상태(Groq만 ON) 유지.**
- `free_provider_router.test.js`: 크기 하한, BYOK 별칭, 무료 모델 ID 거절, 고→저 정렬 및 쿨다운 회귀 추가. 제한된 JS 실행환경에서 7개 후보 구성 및 550B/235B 쿨다운 뒤 120/120/30/20B 순서 확인. Node 전체 단위 테스트·라이브 모델 호출·휴대폰 테스트는 이번 변경에 대해 미실행.
- 브랜치 기록: `2e833e8`, `134c71f`, `bad6135`, `6f5d5e8`, `4bd1629`, `58e2d6c`, `8c0262f` (main 소스 업데이트). 배포 완료·실제 모델 제공 여부 주장 금지.



- 2026-12-01 운영 배포: Cloudflare Workers versions API로 기존 운영 multipart의 JS 16개 모듈 중 `index.js`와 `free_provider_router.js`만 GitHub main 버전으로 교체해 버전 56 생성. 19개 기존 바인딩을 inherit로 보존하고 `OPENROUTER_FREE_ENABLED=1` 추가, `KILO_FREE_ENABLED=1` 변경, `GROQ_FREE_ENABLED=1`, `BLOCKRUN_FREE_ENABLED=0`, `KEYLESS_FREE_ENABLED=0` 유지. Worker `AssistantSocket` DO export, 호환일 2026-11-18, DB/KV/Browser/인증·LiveKit 비밀 키 보존 확인. 운영 deployment `74c0b919-495e-4f13-ac7e-68911209024e` 버전 56 `3435c3b5-0f9b-4e41-9067-588381fd473f` 트래픽 100%. 이전 버전 55 `ac5c72ff-917c-4c25-93e2-6ce08693d78f` 롤백 후보.
- BYOK 자격 증명 검사: Groq native `default`는 valid HTTP200. Kilo `ai4`/OpenRouter `ai4`는 Cloudflare 검사 API에서 `unsupported_provider` 반환(키 유효/무효 판정 아님). 실제 Gateway 모델 응답·휴대폰에서 429 후 다른 모델 전환·전체 Node 테스트는 아직 미검증. 카드/키/결제 설정 변경 없음. 앱 로그인/암호화 데이터 삭제 없음.

## 2026-12-01 — 운영 QA 한도 오류 원인 및 수정

- 사용자 보고: 모바일에 '서비스 이용 한도에 도달했습니다' 표시. Android CloudInference.kt 의 HTTP 429 표현이었으며, Worker 기본 FREE_DAILY_LIMIT 미지정 시 freeProxy의 하루 20회 한도 도달과 정확히 부합했다. 공급자 모델 한도는 이 429와 별개이다.
- Cloudflare D1 집계: 2026-12-01 계정 사용량 5행, 그중 3행이 20회; 승인 앱 세션과 운영자 이메일이 일치하는 단일 계정도 20회. 민감한 계정 식별자는 저장소에 기록하지 않았다.
- 기존 라이브 Worker 버전 56의 16개 모듈 그대로 버전 57 업로드. 기존 바인딩 20개 상속; 테스트 계정 1개만 TEST_ACCOUNT_IDS, TEST_DAILY_LIMIT=1000 추가. 일반 사용자 한도 20 및 무료 모델 라우팅 설정 변경 없음.
- 버전 57 d01c1c15-fd8b-4073-976d-d3390a45a85e 100% 배포 성공. 배포 ID b6f20602-f9c4-4106-bd20-29cb8ec7a43c. 버전 56은 롤백 가능.
- 실제 휴대폰 추론 요청 및 외부 429 발생 후 모델 로테이션 성공까지 검증했다는 주장은 하지 않는다.

## 2026-12-02 — 원본 구성 정합화 진행 상태 보존

- 사용자: 동일 기능 유지, 다른 구성은 원본 기준, 미확보 서버 내부는 자체 Cloudflare 사용. 기존 A-4 mobile 키와 LiveKit Cloud Build 사용. 키가 현재 없다는 이유로 기능을 축소하지 않는다. 후속 지시 이후 중간 빌드·설치·실통화 검증을 중단했다.
- 지시 전 배포: Worker90bd4e54-085b-4d31-b527-467edbb22deb 100%, 16개 중3모듈 교체·22바인딩 보존, 직전d01c1c15 복구 가능. LiveKit CA_8MCgsUzzd8qg / UEETpX86QS4w / ap-south Running. 세션/SID/nonce/epoch 인가·재연결 재인가, 통화 전용 추론 grant, 기존 무료 공급자 경로와 trusted voice tools 연결. record=False.
- 클라우드 빌드 실패2회: openai<3과 agents1.9의 >=3.19 충돌, 3.19 고정과 plugin-openai1.9의 >=3.28 충돌. 공식 메타데이터 확인 후3.28.0 고정으로 빌드 성공. Build 단일 agent 슬롯을 재사용했다. 유료 OpenAI 모델 기본값을 제거하고 기존 free-auto와 관리형 nova-3/sonic-3 ko를 사용한다. 한국어 음색 품질 인수는 별도다.
- 지시 전 검증: Android210/210+assembleDebug, Node120/120, Python 계약/설정5/5, APK 설치. 실제 agent job과 약40초 통화 기록 관찰. 음질·중단·speaker/mute 전체 인수 미완료이며 외부인에게 전화하지 않았다. 전사와 업무 요청의 별도 기록 문제를 관찰했다.
- 지시 후 소스만: NativeUiExpressions/Screen/Runtime, NativeUiContent, MobileUiActionHost, 계정 암호화 화면 캐시/ETag/seed, AppContainer 조립과 실제 자율성 설정 저장 연결. 서버 데이터 정의를 APK seed에도 사용한다. 10 atoms/최대17 실행 역할의 첫 어댑터로, 원본72/65/145 전체 구현이 아니다. 화면에 연결된 범위와 준비된 room handler를 구별한다.
- 지시 후 소스만: Google 우선 OS dictation과 명시적 on-device 계약 분리, 공유 인식 세션 정리. AssistantCallSurface로 참조 전화 UI 연결, 기존 통화 서비스로 단일화하며 병렬 MobileVoiceConversationDialog/voiceRoom 제거. Soniox/Deepgram dictation grant/streaming 미완료.
- 지시 후 소스만: 발화별 기존 방 맥락 갱신, stable utterance/task 식별자와 VoiceTaskOrigin 중복 제거. 원래 발화를 기존 하네스로 전달. 취소 경계와 turn_ctx 순서는 후속 확인 필요. 이 소스는 앞의 테스트/배포 수치에 포함되지 않는다.
- CLI 인증 중 선택 설치된44파일/28스킬 경로(351464바이트)와 추가 MCP 항목은 생성 시각·열린 핸들0 확인 후 신규 항목만 원복, 기존 설정 보존. 자동 생성된 인증 파일은 기존 ~/.config/livekit/a4-cli-config.yaml 및 a4-cli-banner.json으로 옮겨 보존하고 빈 신규 디렉터리만 제거. 사용자 계정/대화/DB/백업 삭제 없음.
- HEAD653c773, origin/main9940e0b의 문서4개와 기존 수정 병합 보존. 새 커밋/푸시 없음. 범용 액션 실행기와 AI 하네스 구분을 설명했으며 전체 이식 완료로 기록하지 않는다.

## 2026-12-02 — 검색 품질/음성 검색 연결 및 이식 범위 정정

- 사용자: 음성은 이전보다 나아졌으나 인터넷 검색 불가라고 답함, 전체 원본을 이식했는지 질문. 전체 이식 미완료를 명시하고 ARCHITECTURE에10영역의 현재 범위/남은 일을 기록했다. 사용자 체감을 측정된 품질 인수로 변경하지 않는다.
- 코드에서 확인한 원인: public.search의 web이 Lite 강제라 snippet 미수집. voice agent에는 직접 검색/읽기 도구가 없고 업무 위임만 가능. 캐주얼 chat 정책은 실제 검색 능력 정보가 부족했다. 최종 발화의 원인을 운영 로그로 재현한 것은 아니며 코드상 확인된 결함이다.
- 소스 수정: 공통 PublicWebModule, 음성 search_web/read_web_page와 trusted schema5개, 인가 data 경로→기존 하네스 public read 검증/저장된 영수증→음성 결과. 동일 발화 원문/nonce·소유권·6회/발화·시간/크기 한도·실패/취소 구별. 별도 가짜 업무나 새 비서를 생성하지 않는다.
- 소스 수정: HTML snippet 우선·Lite fallback, 광고 제외/차단과0건 구별/20초/실제 HTTP cancel, 공개 본문 main/article 우선·URL/조회 시각. DDG 의존과 뉴스 redirect 한계는 남는다. 공급자를 교체해 품질 향상을 입증한 상태가 아니다.
- SDK 소스 확인 후 맥락 보정: turn_ctx는 임시이므로 imported native rows를 agent context에도 저장. preemptive 경로가 message ID 대신 extra를 복사하는 점에 맞춰 확정 발화 ID를 전사에 유지. 업무 저장과 앱 소유 dispatcher 시작을 NonCancellable로 묶음. 프로세스 종료/저장 실패 복구 완료를 주장하지 않는다.
- 검색 후보는 SearXNG/Brave 공식 문서로 확인하고 RESEARCH에 기록. SearXNG 설치/새 공개 인스턴스 전송/Brave 결제·키 등록 없음. 이번은 소스 읽기/수정/문서 반영만 수행, 사용자 지시대로 빌드·테스트·설치·배포 없음. 커밋/푸시도 아직 없음. 후속 통합 검증에는 검색 snippet/CAPTCHA/429/취소, 음성 실제 결과·출처/receipt·동일 발화 중복, 계정 전환 및 같은 방 맥락 유지를 포함한다.

## 2026-12-02 — 사용자 정정: 이식이 아닌 대체

- 사용자는 원본 파일의 전체 이식이 아니라 원본 구성을 기준으로 다른 A-4 구현을 대체하는 작업이라고 명확히 정정했다. 직전 에이전트가 이를 전체 이식 요구로 표현한 것은 잘못된 해석이다. 앞선 사건 기록은 삭제하지 않고 이 정정으로 판단을 갱신한다.
- 같은 역할·동작을 하는 기존 기능은 유지하고 다른 실제 활성 경로는 원본 기준으로 교체한다. 미확보 서버 내부는 사용자 소유 서버로 구현한다. 병렬 구현/명칭 변경/파일 개수를 완료 기준으로 삼지 않는다. 기능·사용자 데이터 보존과 실제 연결·교체 검증을 기준으로 이어간다.
- PRODUCT-REQUIREMENTS/HANDOFF/ARCHITECTURE/DESIGN-NOTES의 현행 표현과 판단 기준을 바로잡았다. 이번 정정에서는 앱 소스·빌드·테스트·설치·배포·커밋·푸시 변경 없음. 기존 소스 수정과 마지막 운영 상태는 유지된다.

## 2026-12-02 — 대체 작업 계속: 받아쓰기·음색·화면 캐시·통화 제어

- 사용자 재촉/계속 지시에 따라 설명만 갱신하지 않고 실제 소스를 변경 중. ChatRoomScreen의 기존 batch recorder 분기를 SessionDictationInput/서버 grant/종료 report 경로로 교체. CloudStreamingDictation은16kHz PCM 메모리 캡처, 확정 coverage 이후 재전송, 부분/확정 텍스트·종료·취소를 분리한다. dictation.js와0013 migration은 계정/토큰 hash/세션 lease/업로드 예산을 보존하며 raw PCM/전사를 DB에 기록하지 않는다. LiveKit 관리형 nova-3 기본과 Soniox/Deepgram direct 어댑터 소스 추가, 직접 공급자 무료 정책 opt-in 유지.
- NativeScreenRepository cache/seed 우선·백그라운드 refresh, 편집 보존과 content hash, 자격 snapshot/network mutex 분리. Character.voicePreset과 VoiceTone 분리, 공식 한국어 voice ID의 자체 catalog·cloud WAV preview·실제 agent 선택에 연결. call session 별 UI 제어 보강.
- 초기 큰 apply_patch가 native_ui_screens의 예상 문자열 불일치로 실패하여 전체 미적용됐고, 실제 파일을 읽은 뒤 분리하여 적용했다. 이 실패를 빌드/테스트 실패로 기록하지 않는다.
- 현재까지 소스 읽기/수정만 했고 빌드·테스트·기기 설치·새 배포·migration 적용·새 커밋/푸시 없음. 새 음색은 공식 공개 library에서 ID/한국어 표기를 확인한 수준이며 LiveKit 수락/음질·원본과 동등한 동작은 검증 전이다.


## 2026-12-02 — 대체 묶음 구현·통합 검증·운영 반영

- 공통 NativeUiRoute로 자율성/서비스 계정 두 화면의 캐시/seed→refresh/입력보존/취소를 공유. Google AuthorizationClient22.0.0 어댑터와 원래 app session에 묶인 single-use code 교환, AES-GCM 저장/refresh 재사용, 서비스 읽기 receipt를 연결했다. Gmail/캘린더/Drive는 읽기 범위이며 원본 SecureProgram 전체/동의 뒤 업무 자동 재개 완료 아님. 계정·발화·기억 범위는 기존 호스트가 유지한다.
- typed chat와 같은 character별 허용 기억 ranker를 voice per-turn context에 연결(최대4건×420자, 전체14KB). 선택된 목소리는 trusted binding에서만 공급자 UUID로 해석하고 LLM 성격 prompt에서 제거. QuickAssistantScreen에 남은 삭제 dialog 참조도 단일 LiveKit 통화로 교체.
- 통합 검증: Node126/126, Python 계약5/5 및 모든 agent 소스 AST, Android214/214와 assembleDebug 성공. 첫 compile의 Lang import 누락, 다음 compile의 QuickAssistantScreen 구 dialog 참조 실패를 수정한 뒤 통과. 기존210/120 수치와 구별한다.
- Worker0677de4b-4a3e-47e5-91c6-f8ada27cb825 100% 배포: 기존16모듈 중3개 변경·13개 byte 보존+새8개. 기존22바인딩/값/secret과 무료 공급자/QA 한도 보존, LIVEKIT_SPEECH_FREE_CONFIRMED=1 하나 추가. D1 0013/0014 CREATE IF NOT EXISTS만 실제 적용, 기존 사용자 데이터 변경/삭제 없음. 만료된 Wrangler OAuth는 기존 refresh 자격으로 갱신했고 값을 기록하지 않음.
- LiveKit 기존 CA_8MCgsUzzd8qg의 새 dbMDgFJWLcbo 빌드/배포 성공, ap-south Running 재확인.5소스만 메모리 tar로 업로드하고 기존 secrets metadata 동일 확인. 로컬 CLI가 승인되지 않은 ~/.livekit을 생성하므로 공식 API를 사용했다. UEETpX86QS4w 복구 가능.
- 실제 관리형 TTS 호출: 예지93622/태현98082/유나118144 PCM bytes 수신, sonic-3/ko/fallback 차단. 청감/휴대폰 output 인수와 구분한다. STT 첫 실호출은 encoding linear16 validation2004 실패→SDK의 pcm_s16le로 수정. 확정 전사는 오지만 소켓 종료 이벤트가 오지 않아 검증 스크립트 timeout 발생→SDK와 같은 확정 전사 후3초 inactivity 경계 적용. 합성 한국어 음성→nova-3 최종 “안녕하세요 오늘 날씨를 알려주세요.” 수신/검증 통과. 고정된 테스트 문장만 사용, 오디오 원본 파일 저장 없음.
- dictation.js만 두 차례 후속 배포(bec14bdb 이후77033d77-a302-49a6-a773-9b2ce65e2e32 100%), 나머지23모듈/23바인딩 보존. 관련 Node6/6 재통과. 새source 전체 재배포나 키/한도 초기화 없음.
- USB 재연결 뒤 APK -r 설치 성공, 기존 로그인/대화 목록 유지 확인. 실제 자율성 화면에서 Android ICU PatternSyntaxException 발견(JVM 단위는 통과): template 닫는 중괄호를 명시 escape하여 수정. 디버그 진단은 예외 종류/앱 stack 위치만 기록하고 자격값/화면 원문은 로그하지 않음. 후속214/214+assembleDebug 성공, 새 APK 설치 중/실화면 재확인 필요.
- Google 서비스용 GOOGLE_CLIENT_SECRET가 운영에 없어 기존 웹 client에서 추가 secret 연결을 진행 중. 이전 secret·로그인 설정은 유지. 새 민감 scope의 API 활성화/동의/검증 및 실제 서비스 읽기는 아직 성공으로 기록하지 않는다.


## 2026-12-02 — 실기기 화면 후속·기존 등록 재사용 정정·음성 무응답 원인

- ICU regex 수정 APK 설치 후 자율성 JSON 화면 실제 표시/최소·중간·자율 설명·선택·저장 확인. 자율 적용 성공 후 사용자 원래 중간으로 복원, 연결 화면/뒤로가기 재진입 저장 보존. Gmail settings/service-account도 실제 렌더링, 서버 자격 미구성은 준비 상태로 표시. 이를 계정 동의/서비스 읽기 성공으로 기록하지 않음.
- 사용자 “저번에 했는데 또 하냐” 지적: 기존 Google 로그인/LiveKit 등록 유지, 신규 등록 중단. 기존 Google Web client에서 별도 secret 추가1개가 성공했지만 미사용 상태였다. 원래11월19일secret은 건드리지 않고 이번12월2일 신규 항목만 콘솔 사용 중지. 첫 요청 실패/재시도 뒤 상태 ‘사용 중지됨’ 실제 확인. 해당 secret을 Worker/앱에 저장하거나 사용하지 않았다. 진단 중 복사 버튼 aria-label에 신규secret 값이 포함되는 함정을 발견, 이후 모든 label/DOM를 마스킹했고 노출된 신규 자격은 위 사용 중지로 폐기했다. 원문/접미사는 Git/문서에 저장하지 않음.
- 새 통화19초/14초에서 STT 사용자 전사만 남고 답변이 없는 현상을 관찰. dbMDgFJWLcbo 실제 runtime 로그의 received-tool-with-tool_choice-none 오류와 interrupt timeout 확인. 코드에서 free_provider_router가 요청 none을 auto로 덮어씀을 확정. 초기 인사에서 실행 금지 설정을 보존하도록 수정. 실제 routeCompletion→freeProxy→provider 요청의 회귀1개 추가, 관련32/32 및 전체127/127 통과.
- Worker34651608-b7cd-4ef7-b44c-56fb0cad5800 100% 배포, free_provider_router.js만 교체하고 나머지23모듈/23바인딩/기존secret 보존. LiveKit 재가입/agent 재생성/키 발급 없음. 수정 후 같은 몽글 방의 실제 통화를 열어 확인 중. API 합성/단위 통과를 음성 출력 인수로 대신하지 않는다.

- tool_choice 수정 뒤 실제34초 통화에서 assistant 전사가 반환됐지만, 연결 인사의 “이전 주제 이어가기” 때문에 예전 검색 불가 오답을 장문으로 재생성했다. 대화/기억을 지우지 않고 연결 인사만 기존 짧은 인사 지시로 고정하여 과거 질문 자동 응답을 제거. 실제 사용자 발화는 같은 history를 계속 사용한다. Python5/5 재통과, 기존 agent를 iMQNZd5URtQr로 갱신/Running 확인, 직전dbMDgFJWLcbo 복구 가능. 실제 검색/청감 인수를 완료로 바꾸지 않는다.
- cloud-relay/voice-agent 운영 README의 과거 유료 OpenAI/alloy·Workers AI·순차 dialog·폐기된 설정을 현재 실제 조립/비용/인증/배포 계약으로 정정. 과거 원문은 ARCHIVE-INDEX의9940e0b 고정 참조에 보존. 원래 실패 사건은 WORKLOG에서 삭제하지 않았다.
- origin/main9940e0b의7문서 커밋을 보존한 정상 ancestry로 HEAD를 정렬하고, 기존 사용자 staged/unstaged·새 소스/관련 문서를 하나의 후속 커밋으로 준비. root reset/강제 푸시 재실행 없음. 빌드 산출물·운영 helper·비밀값은 추가하지 않음.


## 2026-12-02 — GitHub 저장 및 마지막 음성 반복 실패 보정

- 코드·문서115파일을7f567ae6c1c1bd8a06348560f158bbff8c00f319로 커밋, origin/main9940e0b→7f567ae 정상 푸시 완료. 기존 원격7문서 커밋 유지, 강제 푸시 없음. 해당 Cloud relay CI46824423930 success, Android CI46824423938은 확인 시 진행 중. 로컬 Android214/214·Node127/127·Python5/5와 구별한다.
- 마지막 iMQNZd5URtQr 실제35초 통화에서도 “검색 못 한다” 오답과 사용자의 “짧게/했던 말 또 하지 말라” 피드백이 대화에 남는 실패를 관찰. 인사 변경/도구 none 수정만으로 전체 대화 문제가 해결되지 않았다. 과거 이력 영향은 가설이며 단일 원인으로 단정하지 않는다.
- 기존 typed harness의 app/model 능력 구분 문구를 재사용, 서버 trusted VOICE_TOOLS의 이번 허용 search/read 설명만 과거 이력 뒤/최신 user 앞에 삽입. 요청자가 임의로 준 schema/description을 신뢰하지 않는다. 과거 대화는 삭제하지 않고 none도 보존, 음성 max_tokens512→192 상한. 실제 최신 질문 위치/이전 오답 보존/허위 도구 설명 제외/권한 목록/출력 상한 회귀를 기존 realtime 테스트에 보강, 전체127/127 재통과.
- Worker2518e43a-eec9-423f-898b-541b9186ad62 100%: realtime.js만 변경, 나머지23모듈/23바인딩/무료 공급자·기존 키·QA 한도 보존. APK/agent 재설치·새 계정·키 등록은 하지 않았다. 마지막 변경 뒤 한국어 음성 실제 검색 성공은 미검증이다.
- 합성 voice inference를 기존 프로젝트 관리 자격으로 제한 조회하려던 시도는401 Unauthorized, 모델 답변 검증까지 도달하지 않았다. 인증을 완화하거나 새 키/계정을 만들지 않음. 공식 권한으로 현재 LiveKit 방 수0을 확인하고 추가 통화/dispatch를 만들지 않았다. raw credential을 출력·기록하지 않았다.
- 실제 Android audio route 이벤트에서 A-4 uid의 speaker↔earpiece 변경, 통화 종료 뒤 clear를 확인했다. 마지막 조회 시 mode0로 복원. 이 기록은 청감·mic mute/끼어들기 전체 성공을 증명하지 않는다.
- 신규 미사용 Google secret은 사용자 중복 지적 뒤 사용 중지됨을 실제 확인, 기존 항목/서버 자격/계정 로그인 유지. 서비스 OAuth 자격 재사용과 인증 후 업무 자동 재개는 다음 실제 기능 과제다.


## 2026-12-02 — 기존 실제 dispatch로 합성 확인·빈 음성 도구 목록 라우팅 수정

- 실제 운영자의 새 통화 dispatch에서 기존 private inferenceGrant를 메모리 안에서만 재사용하여 합성 질문/이전 검색 불가 답변을 포함한 voice route를 조회. 새 계정/키/임의 grant 생성 없이 모델 GPT-OSS120B가 “네, 현재 검색 기능을 사용할 수 있어요.” 응답. 처음 즉시 조회는 방 생성 전이라 grant없음 종료, 다음 조회는 automatic dispatch의 빈 metadata를 JSON으로 읽어 스크립트 실패→빈 항목 skip 후 실제 own-account explicit dispatch만 사용. credential/개인 전사를 파일·로그로 전달하지 않았다. 합성 API 성공과 실제 STT 발화 인수를 구별한다.
- 직전 실제 전화에서는 짧은 인사 성공 뒤 사용자의 “아직도 인터넷 검색 안 되냐”에 또 부정 답변이 남았다. 합성 API에는 schema를 넣었을 때 성공했고, 코드상 voiceTools.length=0이면 일반 문자 경로와 구별되지 않아 text-only Kilo 후보가 다시 허용되는 결함을 발견했다. 이것이 해당 실제 발화의 유일 원인이라고 단정하지 않는다.
- routeCompletion/freeProxy의 null(문자)과 []를 포함한 array(음성)를 구분. 도구가 없는 인사/일시적 비활성 turn도 native-capable 무료 음성 후보를 유지, 요청하지 않은 도구 schema는 추가하지 않음. 현재 앱 검색 가능 안내는 이번 실행 허용 subset과 구분하여 trusted 전체 공개 capability에서 생성. 모델·SDK의 일시적 tool 부재를 제품의 영구 비지원으로 설명하지 않는다.
- 새 실제 route 회귀1개(큰 text-only 후보가 있어도 빈 음성 schema가 Groq로 가며 도구를 허용하지 않음), subset 실행 권한 유지/도구 없는 turn의 capability 안내 회귀 보강. 전체128/128 통과. Worker1aebf6e1-c3d7-4fc4-bc37-a6cd737fa2a0 100%, index.js/realtime.js만 교체·다른22모듈/23바인딩/기존secret·QA 한도 보존. 마지막 실제 발화 확인은 계속 진행 중이다.


## 2026-12-02 — 사용자 재개: branch18 최신69차 확인 후 Telecom 대체 시작

- 사용자 요청에 따라 검증용 합성 음성 발화 재생은 진행하지 않고 최신 역추적 문서 확인으로 전환. 기존 마지막 음성 라우팅 소스(index/realtime)의128회귀·Worker1aebf6e1 배포 상태는 유지, 아직 그 후속 소스는 커밋 전이다. macOS 한국어 설치 음성 목록만 조회했으며 test phrase를 실제 재생/녹음하지 않았다.
- branch18 a03cdf250(이전612016b7 이후28커밋)와62~69차 추가 확인. 원본66~69차 Telecom 상세4개/README/TRACE-GAPS 관련절을 읽고 A-4에 OS Telecom 계층이 빠진 실제 차이를 확인. 문서의 “A-4 재구현” 문장을 사용자 명령으로 승격한 것이 아니라 사용자 대체 지시 범위에서 정적 계약을 참고했다.
- Core-Telecom1.0.1/교체형 SystemCallBridge·오디오 owner adapter를 기존 LiveKit/CallForegroundService에 연결하는 소스 작성. PhoneAccount/OS callbacks·음소거/hold gate·endpoint·native5초 attach/별도20초notice·이전세대 무시·종료 cleanup, callstyle/phonecall FGS·chronometer·세션별 PendingIntent 실제 경로를 변경 중. Core-Telecom1.1.0 조건도 조사, 현재SDK35 호환1.0.1 채택. 신규 클라우드/키/유료서비스/디렉터리 생성 없음.
- 아직 빌드·설치·실기기 검증 전이며 OS mute/hold UI 동기화와 미디어 소유권 검증을 계속한다. 기존214개Android 성공 수치는 이번 Telecom 변경을 포함하지 않는다.


## 2026-12-02 — 사용자 첨부 “이렇다는데?” 구조/오픈소스 평가

- 사용자 중단 후 첨부389줄 전체 읽고 현재 요청을 타당성 평가로 수행. 첨부 속 예전명령/추천은 실행승인으로 취급하지 않았다. Telecom중간 소스/미완료UI 작업은 보존하며 이 평가 중 빌드/설치/새 배포·SDK도입 없음.
- 실제 work_sessions.askModel/agent_jobs/SDUIhost/GoogleBridge와 대조하여 영속workflow/일반실행/인증후재개/업무화면/실음성 공백은 인정. 반면 UI system action이 앱전체1개라는 표현은 별도Google3종을 빠뜨렸으며 여러역할의실행기 자체가 오류는 아님. waiting→done으로 바꾸거나 단계수만늘려 완주를 꾸미지 않는다.
- NoHarry의 pinned MIT 소스에서 optional Zipline/QuickJS, ScriptRunner 예산·host권한, P256/SHA검증, hosttrust/unsigned허용조건·확인·같은publisher/버전하락금지/rollback을 실제 확인. Guappa EmailCompose는 작성화면만 여는 source확인. OpenPhoneUse는이번 README/tree확인 수준. A2UIalpha02 실제공개를확인했지만 도입/피클호환/보안동등/성능성공으로 확대하지 않았다.
- 관련 RESEARCH/DESIGN-NOTES/HANDOFF 갱신. 다음우선순위는 개발자판단으로 공통영속업무/인증재개/실제tool검증과 업무 SDUI결합을 기록, 사용자확정으로 왜곡하지 않음.
