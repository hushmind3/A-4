# A-4 기술 구조 및 연결 계약

> 2026-12-01. 실제 구현 경로와 목표 계약을 구분한다. 기능 상태/배포/검증은 HANDOFF.md. 요구사항은 PRODUCT-REQUIREMENTS.md.

## 현재 구성

- Android Kotlin/Jetpack Compose, JDK 17, SDK 35, minSdk 32. 패키지 com.dominion.mobile. 소스 기준은 HANDOFF.md. PC 서버는 필수·선택 실행 모드 모두 소비자 경로에서 제외한다.
- Android 계정별 repository와 Room/SQLite, Android Keystore 기반 레코드 및 파일 암호화. Cloudflare Worker dominion-cloud + D1, 계정/모델 allowance, inference, 업무 및 메신저 경로. 브라우저·AI binding 등 운영 설정은 기존 것을 사용한다.
- AppContainer.kt → AppViewModel.sendMessage → RemoteBackedRepository → MobileHarness → CloudAccountRepository/CloudInference → Worker. 음성 STT 결과도 sendMessage로 들어간다.
- 실제 서비스 프로비저닝·환경 변수·마이그레이션 상세는 [Worker 운영 README](../cloud-relay/README.md), [전화 브리지](../phone-bridge/README.md), [음성 에이전트](../voice-agent/README.md). 이 운영 README는 설치/실행 명세이지 최신 기능 완료 장부가 아니다.

## 하네스와 모델

- MobileHarness.kt, MobileTurnPolicy.kt, InlineToolCallParser.kt: 읽기 6, repair 2, 모델 호출 9, 90초 turn 예산 정책. 도구 읽기/승인 쓰기/실제 영수증을 구분. 실제 시간 제한은 전체 준비/IO를 포함하는지 계속 확인한다.
- Worker index.js/nativeFunctionTools/nativeFunctionHistory/nativeFunctionReply: 모델의 표준 tool_calls를 기존 호스트 envelope로 연결. 27개 스키마는 검증된 27개 기능을 뜻하지 않는다. 외부 모델 호환 경로는 텍스트 호출. provider call ID와 검증된 tool response의 완전한 구조적 연계는 후속 과제.
- 모델 자동 선택은 무료 후보 우선, allowlist/쿨다운/공유 quota/상한을 적용. 402 응답에 결제하거나 임의 유료 fallback 금지. 공급자 정책과 라이브 성공은 RESEARCH.md 및 HANDOFF.md에서 확인.
- 공개 검색: PublicWebSearch.kt (DuckDuckGo Lite/Google News RSS), KoreanPublicTools.kt (k-skill public proxy 및 Danawa). 공개 검색어만 허용. WebPageReader는 공개 HTTPS/공개 DNS/응답 크기 제한. 검색 결과/본문/모델의 주장 구분.
- 실행 도구는 실제 호출과 결과를 저장, 승인과 취소를 검증한다. 동일/불확실한 부작용을 자동 재실행하지 않는다.

## 계정·기억·첨부

- Google Credential Manager, nonce 기반 로그인, 계정별 앱 토큰. AppContainer의 mobileScope는 SHA-256 계정 해시 기반. 실제 OAuth 서명 패키지 등록·갱신/재로그인 및 계정 격리 테스트 필요.
- LocalStore의 저장 메시지/기억/작업과 DeviceAttachmentStore의 계정·방 범위 암호화 원본 사용. 전체 SQLite/WAL/백업이 암호화된다고 주장하지 않는다.
- AttachmentTurnContext.kt: 해당 방의 이전 사용자 첨부를 명시적 파일명/지시어로 최대 3개 선택, SHA-256 및 원본 부분 발췌. 256KiB 스캔, 입력 파일 총 8.5KB 한도, 원본 미확보/미지원 표시. Message.attachments에 개별 이름/MIME/크기. 파일 버전 명시 선택·줄 범위·색인·장문 기억은 후속 과제.
- 현재 기억 검색은 MobileCore의 문자/Korean bigram 기반 관련도이며 전체 기억이나 파일을 매번 보내지 않는다. 데이터 삭제·정정·계정 경계와 원본의 정확한 참조가 요구된다.

## 음성·전화·업무

- MobileVoiceConversationDialog.kt, DeviceRecognition.kt, DeviceSpeech.kt: Android on-device STT 가능 시 우선, Cloud WAV STT 대체, 동일 대화/하네스, hosted TTS 또는 기기 TTS. 순차형이며 완전 양방향은 아님. 기존 barge-in은 기기 AEC 및 서버 STT 조건; 실제 동작 검증 필요.
- cloud-relay/realtime.js, voice-agent/에는 LiveKit 토큰/agent 경로 소스가 존재한다. 음성 서버는 LiveKit Agents 1.9.0의 Silero JobProcess 사전 로드 및 CPU `v1-mini` 발화 종료 모델, SDK 선행 생성·오인 중단 복구를 명시한다. 기존 STT/TTS/LLM 공급자 계약 및 Android 순차 경로는 변경하지 않는다. AI 참가자·한국어 미디어 서비스 운영 및 검증 전 실시간 음성 성공으로 표기하지 않는다. provider/비용 선정은 미정.
- cloud-relay/agent_jobs.js, work_sessions.js: 영속 업무·읽기 조사/브라우저/전화/행정 work의 실행 상태/이벤트/중간 질문/재개 설계. 실제 배포·마이그레이션·외부 업무 성공은 별도 확인.
- 전화 bridge는 SIP/번호/음성 및 모델 설정이 필요하며 승인 후 실제 발신하는 경로. 연결 없는 전화는 실패로 처리한다.
- WorkManager는 60초 요청 간격(최대 20회) 빠른 조회 및 15분 폴링 fallback이 있고 OS가 지연 가능. FCM은 설정/실측 필요. 작업이 접수된 상태를 완료로 간주하지 않는다.

## 메신저·외부 기능 계약

- D1 messenger.js 및 migration 0005: 계정·친구·그룹/직접 대화·메시지·read cursor·SSE. 계정 권한 검증, nonce 중복 방지, 실제 저장된 ID를 기준으로 성공을 판정한다. 실기기 다중 계정 검증 필요.
- 기기 작업은 사용자 승인·앱 권한 및 실제 결과 기반. 접근성 동작은 보이는 승인된 범위에서만, 공식 웹 로그인은 사용자가 직접 인증하며 최종 제출은 별도 확인한다. 화면/로그인/결제/문자 발송 등 미승인 부작용 금지.
- 기존 미니앱, AR·3D·OBJ/GLTF, 음성 정렬 viseme, 파일 뷰어, QR, 오프라인 보관함, 내보내기, 통화·음성 기록은 이전 기능 기록의 구체적 인터페이스를 참조한다. 현재 연결성은 소스와 실기기로 재검증한다.
- [과거 모바일 확장 API 제안](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/MOBILE_EXTENSION_V1.md)의 /v1/mobile/* 엔드포인트는 과거 PC 연동 계약이다. 현재 서버에 그대로 있다고 가정하거나 재도입하지 않는다. 보존할 원칙은 계정/방/파일 소유권, nonce 및 digest 검증, 재개·멱등성, 권한/영수증, 정확한 통화 참가자 및 음성 타임라인이다.
- [과거 아바타 리그 스키마](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/AVATAR_RIG_V1.md)는 원본 OBJ 해시·head/jaw pivot과 weight, viseme a/e/i/o/u/closed 등의 상세 기술 참고. 현행 GLTF 문제는 HANDOFF에서 관리.

## 보안 및 향후 위임 실행

- VaultRecordCipher.kt/Android Keystore의 로컬 자격증명 암호화와 서버 AGENT_ENCRYPTION_KEY를 구별한다. 서버 보유 키는 D1 덤프 보호에 도움이 되지만 종단간 암호화나 운영자 비가시성을 보장하지 않는다.
- 일반 Worker, 모델, 범용 브라우저 실행기에 재사용 가능한 비밀번호/카드/MFA 비밀이나 무제한 OAuth 키를 전달하지 않는다. 계정 데이터 내보내기·삭제·기기 토큰 폐기·로그인 상태를 서버 권한으로 검증한다.
- 향후 후보 설계: 기기 생성 master key와 래핑 키 분리, 용도별 키, 만료/취소 가능한 승인 grant(공급자·범위·host·목적·시간·실행 예산), 사용자 확인 가능한 감사 기록, 독립 검증 가능한 격리 실행. Pickle credential-enclave의 원칙 참고, 현재 enclave/원격 attestation 배포 없음. 별도 AWS 등 서비스는 연구 후보일 뿐 도입 확정 아님.
- OAuth/브라우저 credential을 노출하는 경우 enclave의 보호를 주장하지 않는다. 원본 [보안 설계](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/SECURE_CREDENTIAL_ARCHITECTURE.md), 연구 출처 RESEARCH.md.

## 검증 및 운영

- Android: client:assembleDebug, client:testDebugUnitTest, connectedDebugAndroidTest. 서버: npm --prefix cloud-relay test. 실제 사용자 계정, 기기, 도구의 완료 영수증까지 검증해야 실사용 완료다.
- 최신 실제 코드와 Worker 배포 번들이 다를 수 있다. 정확한 버전/커밋/테스트/실패는 HANDOFF 및 WORKLOG. 소스만 변경했다고 배포된 것은 아니다.
- 예전 PC 백엔드 연결 및 데모 규격은 ARCHIVE-INDEX에서 필요할 때만 확인한다.

- MemoryRetrieval(MobileCore/7): 계정별 상태에서 현재 페르소나의 로컬 검색 허용 기억 전체를 후보로 사용, NFC+trim 정확 중복은 검색 결과에서만 최신 레코드 선택. 한 번의 문서 빈도 집계와 기존 BM25 계열 점수. 상위 4개, 쿼리 300자, 기억 앞 4000자 검색 제한 유지. DB/원본 변경·평문 색인·외부 기억 전송 없음(선택된 기억을 기존 모델 문맥에 포함하는 계약 유지). 의미 검색 및 사실 유효시간은 후속 작업.

## 교체형 런타임 계약 (1차)

AppContainer의 `runtimeModules`를 계정별 RemoteBackedRepository와 MobileHarness에 전달한다. `MemoryRanker`는 허용된 기억에서 ID를 순위화하고 호스트가 원본과 결과 한도를 유지한다. `MobileInferenceModule`은 기존 CloudCompletionRequest/CloudCompletion 계약, `MobileReadModule`은 공개 조회 3종 계약을 따른다. 새 구현은 신뢰된 앱 코드에서만 조립하고 기본값은 기존 CloudAccountRepository 및 MemoryRetrieval이다. 모듈 실패를 숨기거나 자동으로 유료/외부 경로를 사용하지 않는다. 공급자 교체 전 기존 인증/비용/개인정보/실행 검증 필요. 기억 저장, 승인·영수증·작업 상태는 기존 호스트 소유. 음성·전화·영속 실행·하네스 자체는 아직 교체 계약 미분리. 기본값 복구는 조립 설정을 되돌린 후 새 repository/app 인스턴스를 만드는 방식이며 실행 중 교체하지 않는다.

- 순차 음성 조립: `AppContainer.voiceModules` / `hostedVoice` → `MobileVoiceConversationDialog`. 기기 STT `DeviceRecognitionModule`, 기기 TTS `DeviceSynthesisModule`/`VoicePlaybackSession`, hosted STT/TTS `HostedVoiceModule` 및 `CheckedHostedVoice`. 기본 Android/Cloud 구현 유지. 호스트는 승인된 대화·계정, WAV/언어/길이 한계, 출력/취소 및 기존 AEC/재생을 관리한다. 신규 기기 구현은 네트워크 전송 금지 계약을 준수해야 한다. 실시간 LiveKit과 SIP/백그라운드 실행은 아직 같은 교체 계약의 대상이 아니다. 변경은 앱 조립 시점, 별도 자동 설치·동적 전환 없음.

- 업무/실시간 방 발급: `AppContainer.executionModules` → `RemoteBackedRepository`/`MobileHarness`; WorkSessionModule과 RealtimeRoomModule. 계정/업무 ID/결과 제한은 호스트 검증. 업무 교체는 기존 계정별 ID·멱등 namespace 호환 또는 별도 검증된 마이그레이션 전제. 기존 작업을 새 공급자에 재제출하지 않는다. WorkManager는 repository를 통해 조회. 방 발급 결과는 기존 LiveKit 참가자·토큰 계약과 동일해야 한다. 미디어 SDK 및 SIP 전화 자체 교체는 아직 미구현.

- 전화: `PhoneTransportModules`(기본 http-v1 및 명시적 대체 provider ID) → `PhoneBridge` → `PhoneTransportModule`. 호스트가 계정/승인된 call/암호화 예약/발신 시도 플래그/receipt 검증을 보유. 신규 발신은 선택된 provider를 journal에 고정; status/cancel/instruction은 동일 ID/provider/config, 과거 provider가 없으면 중단한다. 이전 journal의 null provider는 http-v1, 이전 null dispatchStarted는 재발신 금지. 동적 교체/자동 failover 없음. 동일 provider ID의 구현을 교체할 때도 기존 ID namespace 호환 필수. SIP backend 및 media SDK 교체와는 별도.

- 실시간 미디어: AppContainer.mediaFactory → CallMediaSession/CallMediaEvent/CallMediaSnapshot → CallForegroundService. UI는 MediaVideoTrack/MediaRenderer와 peerCount만 소비하며 로컬 캡처도 트랙 계약을 사용한다. 기본 LiveKitMediaAdapter에 LiveKit/AudioSwitch/WebRTC 프레임 캡처 구현을 격리. 서비스가 참가자 인증 확인·마이크/카메라/화면 공유 권한·세션 상태와 종료를 관리. 대체 SDK는 동일 계약 및 서버 인증/방 발급 호환 검증 필요; 실행 중 교체 없음.

- SIP 서버: `gateway.py` → `PhoneControls`/`PhoneControl` → 기존 LiveKit dispatch/hangup, `worker.py` → `PhoneSession` → `inquiry.run_claimed` → LiveKit SIP/STT/TTS/LLM/VAD 구현. journal이 backend ID, atomic claim 및 업무 상태를 소유하고 새 provider는 기존 활성 업무를 넘겨받지 않는다. `call_backends` 없던 기록은 livekit-v1. 새 공급자 연결에는 동등한 실제 발신·제한·인증·동의/증거 및 종료 검증 필요. 조립 시점 선택, 자동 failover 없음.

- 하네스 판단 경계: `AppContainer.harnessStrategy` → `RemoteBackedRepository` → `MobileHarnessStrategyFactory.create()` (요청 단위) → `MobileHarness` 후보 처리. 전략은 초기 공개 검색/다음 후보/교정/읽기 복구를 선택하고 `SingleTurnInference`로 호스트 승인된 모델 입력에만 1회 접근한다. 원래 요청/도구 allowlist/동일 대상/기존 MobileCore.validate/승인/저장/영수증/취소/예산은 호스트가 계속 관리. 기본 구현으로 되돌리려면 조립 설정에서 DefaultMobileHarnessStrategyFactory를 선택한다. 동일한 호스트 계약으로 판단 알고리즘을 교체하는 범위이며 실행 host나 cloud-relay 자체의 임의 교체는 지원하지 않는다. 동적 설치 없음.

- 미디어 음성 캡처: MediaAudioTrack/MediaPcmSink 구독 계약 및 MediaPeerAudio, 실제 microphoneEnabled 상태 추가. 기존 RemoteSpeechCapture는 공급자 중립 PCM sink를 사용하고 LiveKitAudioTrack에서만 SDK sink 연결. 통화 보조 UI 세션/트랙 검증은 currentSnapshot으로 최신 상태 확인. 기존 사용자 동의 및 30초 캡처 제한 유지.

### 복수 사이트 웹 업무 (2026-12-01)
`browser.task`는 기존 title/url/request 필수, sites 선택 문자열(공백 구분 HTTPS 진입 URL 최대 3개). MobileHarness 검증·승인 기록에 포함하고 metadata로 전달. 서버 승인 목록의 정확한 URL만 switch 가능, 각 사이트 별도 openSession과 cookie scope, 이전 화면 근거 fresh GET 확인 후 이동. 원래 승인 범위 밖 이동 또는 미방문 사이트가 있는 완료 거부. 단일 사이트 기존 계약 유지. 자동 비밀 전달이나 로그인 UI는 구현하지 않음. 서버 브라우저 세션 분리만이며 장기 체크포인트 및 실제 통합 검증 미완료.

### 한국형 공개 서비스 탐색
기존 Android KoreanServices/KoreanWorkflows에서 추출한 cloud-relay/korean_catalog.js 미러에 21종 ID와 공식 출발점/스킬 참조를 구분해 저장. agent_jobs의 korea.portal은 발견 전용, safeSite는 미러의 공식 HTTPS 호스트만 추가하고 원래의 인증 없는 GET 및 동일 출처 렌더링 조건 유지. work_sessions research는 발견 도구 이후 실제 읽기 성공을 요구. Android 기존 로컬 korea.portal은 보조 공식 URL 반환, cloud native schema는 21종 ID 허용. 신규 공급자 등록·실제 로그인·제출 권한은 없음.

### 독립 모바일 실행 경계

- 2026-12-01 사용자 확정: A-4는 PC와 무관한 독립 소비자 앱. 모바일 저장소의 DominionApi endpoint 및 PC 분기 제거, PC 원격 계정/엔진 링크·주소/owner token·RPC transport·원격 job sync/reply·PC 음성 서비스와 해당 통화 보조 UI 삭제. 기존 Android 계정별 DB/기억/첨부/클라우드 업무와 네트워크 회복, LiveKit 실시간 통화·모바일 음성, 기기 실행 승인 유지. 구 버전 WorkManager PC worker 취소, 데이터 파일 삭제 없음. 모든 AI 통화 진입은 realtimeAgent. 구 engine-settings 경로 문자열만 소비자 계정 화면 리다이렉트 호환용. 외부 Google 로그인은 사용자 선택용 공식 인증이며 PC 주소 설정 아님. 일부 공유 DTO 및 과거 API/확장 UI의 미사용 선언은 남아 있으므로 전수 잔재 0이라고 기록하지 않음. 선택적 모바일 이미지 모델 주소/키 입력은 PC 연동과 별개인 기존 기능으로 유지, 소비자용 호스팅 연동으로 대체 필요. 사용자 로그인/동의는 직접 수행. 새 유료 서비스·운영 배포·데이터 삭제 없음. 소스 정리 후 Android 빌드/실기기 검증 미수행.

- 2026-12-01 사용자 확정: 소비자에게 모델·모델 공급자·주소·API 키 선택을 요구하지 않는다. A-4 모바일 하네스는 자동 추론 경로를 고정 사용하고 운영자가 AI Gateway/허용 공급자와 비용 정책을 관리한다. 기존 mobileModel 설정은 저장 호환만 유지하며 실행에 사용하지 않는다. 계정 로그인과 AI 장애는 별도 문제로 표시해야 한다. 운영 무료 한도 및 기존 비용 정책은 유지하며 신규 과금 모델을 자동 추가하지 않는다.

- 2026-12-01 추론 경로 수정: 운영 Cloudflare 조회에서 dominion Gateway 존재, 인증 활성, Workers AI postpaid, BYOK-only, 기존 AI binding 확인. 기존 chat freeProxy의 Workers AI 직접 호출을 공식 3번째 인수 gateway 지정으로 변경, 사용자 대화 캐시와 상세 Gateway 로그 수집 비활성. 외부 free provider의 비스트리밍 제한 4.5초→20초 및 전체 후보 시작 예산 45→65초. 외부 응답의 model/id/role/choices를 모바일 계약에 맞춰 정규화하고 유효하지 않은 결과의 quota 환급. 모바일 대화/복합 업무/재계획/CloudAccountRepository는 자동 경로 고정, 모델 선택 화면 및 버튼 삭제. 운영 Gateway 설정·결제방식·외부 provider·사용량 한도 변경 없음. 외부 keyless provider는 기존 승인된 직접 호출 유지(모든 공급자 Gateway 통합 완료 아님). 운영 실제 추론/배포 및 Android 빌드 미검증, 채팅 실패 확정 원인 미상. 공식 https://developers.cloudflare.com/ai-gateway/usage/worker-binding-methods/ 참조.

- 2026-12-01 사용자 확정: A-4의 LLM은 외부 무료 공급자만 사용. Cloudflare는 실행·저장·네트워크 인프라이며 Workers AI 자체 모델이나 자동 유료 fallback을 사용하지 않는다. 무료 공급자 수 확대보다 현재 기능 완성 및 실제 대화/업무 성공 우선. 신규 공급자는 시간에 관계없이 연속 대화가 가능한 충분한 일일/시간 할당량과 burst를 제공해야 하며 분당 1회 같은 공급자는 채택하지 않는다. 공급자 실제 한도/무료 조건은 검증 후 적용하고 자동 결제 금지.

- 외부 무료 전용 구현: 기존 Kilo/BlockRun만 사용, Workers AI 채팅/문서 fallback 제거, 이미지 무료 공급자 미구성은 대기 상태로 명시, Cloudflare STT/TTS 비활성(기기 인식/합성 및 별도 LiveKit 유지, 기존 명시 구성 Google 한국어 TTS 경로는 별개). 기존 도구 승인·검증을 유지하면서 외부 텍스트 모델에 JSON tool 규격 추가. 앱 추론 timeout 55초/서버 후보 예산 45초로 조정. provider 등록에 최소 처리량 및 RPM 기준 추가(현재 두 공급자 유지, 실제 연속 응답 및 약관·일일 할당 검증 필요). 소비자 일일 서비스 한도 기존 유지. 동일 Worker의 별도 owner 유료 API는 A-4 앱 인증으로 접근 불가하며 이번 범위 외. 실제 공급자 성공, 운영 배포 및 Android 빌드는 미검증.

- 2026-12-01 모바일 에이전트 실제 실행 우선: 기존 ReAct 방식의 호스트 판단→실행→관찰→재판단 루프를 유지하고 6,000자 prompt 절단을 UTF-8 12,000바이트 범위로 개선하여 후반부 도구·권한·회복 지침 손실 감소. 명확한 단일 기기 조회(시간/배터리/일정 목록/설치 앱)는 모델 없이 기존 실제 read/receipt 경로로 실행, 복합 요청/쓰기/첨부는 기존 모델 루프. 대화 요청이 전역 lock 경쟁으로 즉시 실패하지 않도록 대기 직렬화(병렬 추론 아님). 중단된 메시지 재시도는 기존 실행 기록과 겹치지 않는 다음 번호 사용, 과거 효과 자동 재실행 금지 경계 유지. context 압축 시 오래된 도구-관찰 쌍 동시 제거. 신규 JUnit 회귀 3개 작성. 실제 Android 컴파일/기기/공급자 검증 미실시, 사용자 요구 기능 완료 아님. 다음 우선순위: 실제 채팅 및 복합 조회 완주, 승인 후 업무 재개와 오류 확인.

- 2026-12-01 사용자 확정: 제품의 최우선은 실제 에이전트 업무 완수. 3D/AR/모델 가져오기·립싱크 기능 폐기, 기존 2D Compose 캐릭터·사진·성격·음성·기억 유지. 추가 장식용 SDK 도입 금지. PC 연결 잔재 제거, 전화/실시간 음성용 Python 서버 모듈은 별개로 유지.

- d173d79 재검증 Android build 성공, emulator 13/14: GLTF 픽셀 실패 반복. 사용자 방향 변경에 따라 3D 기능과 해당 전용 테스트를 폐기(이전 테스트 통과를 주장하지 않음). ARCore/Filament Gradle·Manifest 제거, 기존 2D Canvas와 사진 설정을 통화/프로필에 유지, 정지 아바타의 불필요한 animation clock 및 통화 파동 무한 애니메이션 제거(실측 음성 레벨 사용). 기존 로컬 모델 데이터 파일은 삭제하지 않음. PC 전용 tools/remote 소스와 테스트 제거, cloud CI를 실제 전화 bridge 단위 테스트와 Python 문법 검사로 전환. 전화·LiveKit·카메라·화면 공유·첨부·메신저·에이전트 기능 유지. Android/Cloud 재검증 미완료, 전체 잔재 및 운영 실기기 기능 미검증. 다음 작업은 모델 확보/UI 꾸미기보다 일반 채팅과 복합 에이전트 실행 완주.

- 2026-12-01 에이전트 실행 개선: cloud_agent_jobs의 공개 조사/워크플로 단계에서 실제 web.read/browser.read 영수증 없이 final을 완료로 저장하지 않음. 이미 관찰한 구조화 검색/공식 portal 후보에서 동일 허용 URL 읽기를 자동 연결, 후보 없거나 JSON 불량이면 기존 암호화 checkpoint에 교정 기록을 저장하고 다음 단계 재판단, 한도 소진 시 source_unverified 실패 처리. HTTP/브라우저 동일 URL 대체 읽기와 lease 확인 추가. 앱 복합 요청 전체 예산 90→240초(개별 추론 제한 및 9회 상한 유지), 계획 검증 실패 1회 교정, 채팅에서 복합 계획 검토 열면 자동 초안 생성(거래/발송 별도 승인 유지). SQL/Worker 회귀 테스트 2개 추가. 이전 7b25f46 Android build 및 cloud CI 성공, emulator는 폐기된 3D rig 전용 테스트 참조 때문에 컴파일 실패: 혼합 테스트 파일에서 3D 전용 테스트만 제거, 실제 암호화 journal 테스트 보존. 새 커밋 테스트/실기기/운영 배포 미검증, 외부 무료 공급자 신규 추가 없음.

- 2026-12-01 목표 중심 브라우저 실행 개선: 기존 승인 origin과 원래 목표를 유지하고 화면에 실제 존재하는 장애 근거를 인용하는 prerequisite 서비스 ID 결정 추가. 국내 공식 카탈로그의 고정 URL만 쿠키/개인 조회 인자 없이 공개 읽기, 실패 시 동일 URL Browser Run 읽기, 최대 3개 서비스. 공개 자료가 선행조건 자체의 충족이나 거래 승인으로 간주되지 않음. 기존 research_checkpoint 컬럼에 browser v2 진행 위치·검증한 사이트·공개 선행조건 관찰·시도 목록 저장(서버 전용, lease 검증); 사용자 질문/재개 시 이전 검증 사이트를 다시 실행하지 않고 현재 승인 사이트부터 시작. 완료 시 checkpoint 초기화, 불명확한 이전 외부 변경의 read-only 경계 유지. 잘못된 browser decision은 동일 10회 budget 내 재판단. 브라우저 테스트 3개 추가(고정 공개 조회, 중간 질문 재개, lease 실패 시 미실행). 새 라이브러리/모델/유료 서비스 없음. 일반화된 임의 외부 서비스 인증·선행 거래 실행과 실제 운영 배포 및 기기 검증은 남음. 이번 커밋 CI 미확인. 이전 730141c Cloud 91/91, 전화 bridge 7/7, Android build 성공, emulator 결과 별도 확인 필요.

- 2026-12-01 소비자 로그인 동선 정리: 기존 Android Credential Manager Google 버튼 및 nonce/서버 토큰 검증/계정 분리 계약 유지. 로그인 완료 후 status+me 검증으로 즉시 앱 계정 scope 진입, billing/models 조회는 로그인 필수에서 제외(계정 설정 조회에는 각각 5초 상한). 로그인 완료 후 중복 refresh 제거, 브라우저 대체는 기기 인증 실패 시 노출하고 직접 연 경우에만 polling. 로그인 화면 오류 시 Google 재시도 버튼 유지. 이미 인증된 사용자 프로필 온보딩에서 중복 로그인 및 미지원 소셜/전화 인증 화면 제거, 이름/생일/동의/비서 설정과 기존 데이터 유지. Android 공식 Credential Manager 버튼 가이드 https://developer.android.com/identity/sign-in/credential-manager-siwg 및 구현 가이드 확인. 운영 인증 API·무료 공급자·계정 데이터 변경 없음. 실제 기기 로그인 및 이번 CI 미검증. 직전 7180704 Cloud CI 성공, 이전 730141c Android build/emulator 성공.

- 2026-12-01 실제 응답 장애 우선: Kilo 공식 Gateway 주소 https://api.kilo.ai/api/gateway (https://kilo.ai/gateway)로 기존 등록 URL 교체, 기존 모델과 BlockRun 공급자 유지. HTTP 실패 상태/timeout/응답 규격 실패 유형을 비밀·본문 없이 로그 및 내부 결과로 구별. 신규 무료 공급자·유료 모델 없음. 별도 GitHub Actions 실제 무료 API 진단 추가: 합성 OK 요청만 전송, 공급자별 실제 응답 및 free-auto production router 결과 확인, 격리 SQLite 사용(운영 quota/계정 데이터 미접근). Kilo 무료 NVIDIA 모델은 시험용 및 개인정보 금지 조건이 공식 catalog에 명시되어 상용 개인비서 사용 조건 별도 해결 필요. 작업 환경 외부 DNS 불가로 직접 호출은 실패, 진단 CI 결과 및 Cloudflare 실제 운영 경로/실기기 미확인. 운영 Worker는 06:15 배포 이후 변경 없음. 소스/테스트 주소 변경은 실제 장애 원인 확정이나 운영 복구가 아님.

- 2026-12-01 모바일 실행 문맥 보존 (827dacf, 2aa5aa87): MobileCore.compact의 23,000 UTF-8 바이트/12 메시지 압축에서 최신 도구 호출·관찰 및 교정 쌍을 함께 보존한다. 한글/첨부 때문에 한도를 초과하면 이전 이력부터 제거하고 마지막 관찰만 UTF-8 경계에서 줄이며 축약 사실을 명시한다. 원본 사용자 요청/시스템 및 저장된 실제 영수증은 유지. 더 이상 압축 불가 시 기존 evidenceAnswer 경로로 확인된 결과를 전달하며 교정 한도 실패도 명시한다. 새 라이브러리/공급자/유료 인프라 없음. 독립 Kotlin JVM 재현(CloudChatMessage 최소 대역, 압축 함수 및 UTF-8 helper 복사)에서 긴 한글 관찰 22,998바이트, 최신 교정 쌍 보존 확인. Android JUnit 2개 작성, 실제 Android/전체 CI/실기기/운영 배포 미실행. 운영 로그인·검색 완료·음성 및 외부 모델 데이터 정책은 여전히 별도 확인 필요.

- 2026-12-01 사용자 지시: A-4 모바일 로그인에서 PC 연결 잔재 제거. 코드 기준 6f831cd: 앱의 /v1/apps/start/status/disconnect 호출을 /v1/auth/mobile/start/status/logout으로 전환, 전용 /mobile/sign-in 및 /v1/auth/mobile/browser/complete, /v1/auth/mobile/renew 추가. 신규 세션은 inference 고정, PC capability 요청/상태/갱신/로그아웃 및 모바일 브라우저 진입 차단. 기존 Google sub 계정 ID, D1 app_sessions 데이터, 암호화된 앱 토큰·전화/FCM/업무 계약 보존. 기존 /connect URL은 저장된 레코드 검증 호환에만 허용하며 신규 모바일 브라우저는 전용 URL 사용. 기존 engine-settings UI 라우트 제거. 네이티브 Credential Manager는 Activity context 명시. 모바일 승인 세션 30일, 만료 7일 전 자동 갱신(최초 승인 후 최대 180일), PC 세션 7일 유지. 앱 활성 상태 60초 간격 유지 확인, 일시적 네트워크 오류는 계정 삭제 없음, 서버의 명시 만료/철회 및 unknown 410에서만 재인증. 새 서버 API 미배포(404 등)와 세션 소멸 구별. 브라우저 대체는 동일 Google 로그인 및 명시적 기기 승인(동의 보호) 유지, PC 안내 삭제. 공용 Worker의 PC 제품용 API 및 저장 스키마는 타 제품 영향 방지 위해 보존; 전체 A-4 파일 PC 잔재 전수 제거 증명 아님. 검증: 실제 갱신 SQL을 격리 SQLite에 실행하여 활성/만료/철회/PC/최대기간/갱신 경계/조기 갱신 차단 7개 assertion 통과. Worker 회귀 테스트 2개 작성, 전체 CI·Android 빌드·실기기 OAuth 미실행. 운영 Worker d00afb46의 실제 배포 번들 GET에서 새 /v1/auth/mobile/start 및 renewMobileApp 부재 확인. 전체 공용 번들 임의 덮어쓰기 미실행. 새 APK는 모바일 API 배포 후 검증 필요; 실제 Google Console Android/Web OAuth SHA-1·APK 서명/실기기 로그 미접근, 최초 Google Credential Manager 오류 원인 별도 확정 필요. 신규 인프라/유료 서비스/계정 데이터 변경 없음.

- 2026-12-01 — PC 잔재 삭제 재지시. ba00cc8, eff9a1c, ea25561, 8752fad: 서버 PC 원격 RPC/WebSocket/기기 승인/PC inbox 및 Expo 발송 코드 삭제, Android 구형 PC HTTP·메신저 어댑터 및 SSE 연결 함수 삭제, 모바일 FCM/인증과 공유 DTO 유지. 이번 변경으로 PC 전용 테이블 생성 SQL 0002/0003도 활성 마이그레이션에서 제거하고 모바일 FCM 테이블만 만드는 0012_mobile_push.sql 추가. 이미 적용된 D1 테이블·계정·토큰·대화·기억 데이터 및 마이그레이션 이력은 삭제하지 않음. 기존 app_sessions의 capability 컬럼이 포함된 기본 계정 스키마 필요. 운영 공용 Worker 배포 교체와 실제 기기 로그인은 미실행; 전체 Android/Worker 테스트도 미실행. 새 독립 Worker를 배포할 때 다른 제품의 운영 경로를 덮어쓰지 않으며, Google Console 서명 및 모바일 API 실기기 검증 필요. 전체 PC 잔재 0 또는 로그인 성공을 주장하지 않음.

## 2026-12-01 네 공급자 모바일 로그인 계약

- 앱 조립: DominionAppRoot → CloudAccountScreen → CloudAccountRepository, Google 네이티브는 MobileGoogleSignIn. 기존 단일 MobileSessionProtocol이 난수 토큰·hash·허용 origin/ID/공급자 URL 검증을 담당한다. 기존 암호화 저장의 필드명과 namespace는 유지하므로 공급자 교체가 사용자 데이터 초기화를 요구하지 않는다.
- OAuth 조립: index.js의 oauthProviders/oauthConfig에서 Kakao/Naver/Apple 공식 endpoint를 선택한다. CLIENT_ID/CLIENT_SECRET은 서버 전용이며 public-config에는 준비 여부만 노출한다. 공급자별 account ID는 google:/kakao:/naver:/apple:로 분리하고 이메일만으로 병합하지 않는다.
- Apple: code+query, 개인정보 scope 없음. 10분 pending 모바일 challenge와 난수 state/cookie, nonce; 코드 교환 12초, JWKS 조회 12초; RS256/서명/iss/aud/nonce/iat/exp 검증 후 inference 고정 세션 승인. 사용자 취소·미설정·공급자 실패는 승인/계정 생성으로 취급하지 않는다. 교체 시 모바일 session ID·token·account namespace·30/180일 갱신 계약과 atomic 승인 조건을 보존한다.
- 검증 및 한계: mock HTTP+실제 RSA 검증/격리 SQLite와 Android 저장 payload 호환 검증. 실제 Apple/Kakao/Naver 계정 OAuth, 공급자 철회 알림·refresh-token 주기 검증 및 운영 등록은 미완료. 복구는 모바일 로컬 데이터를 지우지 않고 서버 배포 복구 또는 명시 재인증한다. Google/Apple JWT 검증 구현은 서버 모듈에 묶여 있고 별도 SDK 교체는 수행하지 않았다.

- 실제 모바일 전용 배포: dominion-cloud version 2c451602-d6ca-48dc-903b-c7a68de1c80b, Workers Script multipart upload. 기존 secret_text/secret_key는 keep_bindings로 유지하고 이름 집합 대조. Workers AI/PC enable flag/PC namespace binding 제거, 별도 dominion-website 유지. wrangler.jsonc에 동일 DB/KV/browser/cron과 기존 SQLite DO export 수명 선언 기록. 직접 Script Upload API로 배포했으며 새 Wrangler CLI로 해당 config를 실행 검증한 것은 아니다.
- Google 브라우저 동의 callback → 동일 origin browser/complete → 서명/nonce 검증·atomic 승인 → 앱 intent 복귀. 별도 완료 클릭 폐기. 앱은 복귀 링크를 계정 증명으로 사용하지 않고 서버 status/me를 조회한다. 성공 후 custom-scheme 이동이 브라우저에서 차단될 때만 앱 복귀 링크가 남는다.

- Native Google 운영 등록: Google Auth Platform 프로젝트 625778435134에 실제 패키지/SHA-1 Android client 생성 완료. Google Web client audience와 native nonce 검증은 유지. local debug와 CI debug는 같은 인증서를 사용하며 GitHub encrypted signing secret은 레포 밖에서만 전달한다. release/Play App Signing은 별도 인증서 등록 필요.
- 계정 scope 조립은 Room loadState를 포함하므로 로그인 화면은 Dispatchers.IO에서 AppContainer.switchCloudAccount를 호출한다. scope 변경은 이전 VM을 제거해 Activity 재생성, 동일 scope에서 sign-in gate는 onSignedIn 콜백으로 즉시 해제. 인증 정보의 암호화 저장 및 실제 me 검증은 기존 저장소가 담당한다.


## 현행 운영 추론 계약 — 2026-12-01 후속 정정

이 절이 위 과거 시점의 Workers AI/direct 익명 공급자 설명을 대체한다. Cloudflare는 인증·저장·네트워크 인프라이고 LLM은 외부 무료만 사용한다.

- 조립: providerModels(env) → Groq Free GPT-OSS 120B/20B allowlist → routeCompletion → freeProxy → callFreeProvider → /dominion/groq/chat/completions. EXTERNAL_FREE_ENABLED/GROQ_FREE_ENABLED/A4_GATEWAY_ONLY=1, KEYLESS/KILO/BLOCKRUN=0. A4_GATEWAY_TOKEN은 Worker secret, 공급자 키는 Gateway Secrets Store dominion_groq_default(ai_gateway scope). Native provider config groq/default. 클라이언트는 기존 dominion/free-auto 고정.
- 비용/데이터: byok_only 인증 Gateway와 cf-aig-no-wholesale=true, cf-aig-byok-alias=default, skip-cache/collect-log=false 유지. 설정/키 실패 시 direct·Workers AI·Unified Billing로 대체하지 않는다. Groq Free/ZDR를 실제 확인한 계정만 허용하며 플랜 변경은 운영자 재검증 대상. 8,000 TPM/200,000 TPD는 공급자 강제, 앱 서버는 공유 per-model 30 RPM/1,000 RPD 및 Retry-After 쿨다운 원자 예약. 기존 사용자별 일일 서비스 한도는 별도 유지.
- per-model quotaPool을 사용하는 공급자는 해당 pool로 회전/쿨다운/후보 중복을 묶고, 공급자 전체 한도인 기존 어댑터는 provider를 pool로 사용한다. 새 모델의 일일 총량을 의무 호출 간격으로 변환하지 않는다. 한도 우회·초기화 없음. 호출 시작 45초/최대4pool, 앱 55초 및 전체 turn budget 유지.
- Groq nativeTools 어댑터는 이미 검증된 function schema와 nativeFunctionHistory로 직전 제안/receipt 쌍만 복원. nativeFunctionReply가 1개 allowlist 제안을 기존 JSON 계약으로 정규화한다. 원본 사용자·기억·파일·작업 상태 형식은 공급자 형식으로 바꾸지 않는다. 실제 도구는 앱 MobileCore.validate/승인/실행 journal 소유. native 미지원 어댑터는 기존 text JSON 정책 유지. 대체 시 registry/조립만 바꾸고 기존 기기 데이터 보존.
- HTTP: Worker compatibility date 2026-11-18에서 redirect:error 지원이 없어 fetch 자체가 실패. redirect:manual + !response.ok 거절로 무리디렉트/비밀 보호를 유지한다. 응답 model은 정확한 allowlist 확인, provider error에는 응답본문/대화/키를 로깅하지 않고 분류명만 남긴다.
- clock 영수증은 사람이 구분 가능한 한국어 오전/오후와 24시간·시간대·ISO를 함께 반환한다. 과거 ISO 단독 receipt도 저장 보존. 데이터 마이그레이션 없음. 기본 복구는 운영 플래그/버전 복원이며 실패한 익명/유료 경로 자동 활성화는 금지한다. 교체 검증은 동일 native proposal/receipt 과제·실기기 읽기 업무로 수행한다.

- 채팅 IME: ChatRoomScreen의 동일 send 경로(전송 버튼/IME action 및 첨부)에 hide/clearFocus(force=true), ON_PAUSE/ON_RESUME에 동일 해제 적용. 초안·imePadding·adjustResize 유지. ON_STOP만으로는 빠른 복귀 때 보장되지 않아 사용하지 않음.


## 2026-12-01 무료 대형 모델 자동 순환 소스 계약

- `providerModels`는 운영 검토된 명시 모델과 `parametersB>=20` 메타데이터로만 라우트를 만들며 임의 모델 JSON/유료 fallback은 사용하지 않는다. 크기는 답변 품질 검증을 대체하지 않는다.
- `orderProviders`: 쿨다운·요청 할당량을 통과한 모델 가운데 **파라미터 수 내림차순**으로 선택한다. 속도/최근 사용/스티키 대화는 동일 크기에서만 타이브레이커.
- `routeCompletion`의 `dominion/free-auto`: 최대 8개 후보, 요청 전체 45초 예산, 공급자 오류/소진 시 다른 검증 무료 후보로 조용히 변경. 실제 사용자 한도 429는 전파; 모든 후보 실패 시 단일 오류; SSE 최초 토큰 이후 모델을 혼합하지 않음.
- Cloudflare AI Gateway: native Groq `default` 및 custom Kilo/OpenRouter `ai4` alias; `cf-aig-no-wholesale` 강제. OpenRouter 모델 ID는 `:free` 접미사를 강제한다. 후보 선정은 공급자 요금제·프로덕션 사용 조건·실제 API 호출 허용을 자동 승인하지 않는다.
- 변경은 우선 GitHub main 소스. Worker 배포 및 모바일 실기기 전환 실측은 별도 단계. 기본 복구는 Kilo/OpenRouter 운영 플래그 OFF, 기존 Groq ON.


- **운영 배포 2026-12-01:** Cloudflare Worker 버전 56 `3435c3b5-0f9b-4e41-9067-588381fd473f`의 100% rollout 재조회. 세 저장 키(native Groq `default`, Kilo/OpenRouter custom `ai4`) 및 Gateway `authentication=true`, `byok_only=true` 확인. 운영 플래그 `GROQ_FREE_ENABLED=1`, `KILO_FREE_ENABLED=1`, `OPENROUTER_FREE_ENABLED=1`, `BLOCKRUN_FREE_ENABLED=0`, `KEYLESS_FREE_ENABLED=0`. 기존 DB/KV/Google 로그인/음성 관련 바인딩 및 미연결 SQLite DO class export 보존. Kilo/OpenRouter 커스텀 공급자 키 검사 API는 `unsupported_provider`로 실 호출 성공을 입증하지 못함. 변경 이전 버전 55로 Worker deployments API에서 100% 되돌릴 수 있다.

## 운영자 QA 한도 설정 (2026-12-01)

- freeProxy/dailyFreeLimit: 무료 일반 계정 일일 20회(UTC), 운영자가 서버 환경 TEST_ACCOUNT_IDS에 특정 승인 계정을 지정한 경우만 TEST_DAILY_LIMIT=1000 적용. 사용자는 임의 요청 헤더로 예외 획득 불가.
- 계정 429는 무료 제공자 quota/cooldown과 독립이다. 공급자의 502/503 오류와 구별해야 하며 계정 한도 소진은 모델 순환으로 풀 수 없다.
- 버전 57 운영 100% 배포. 바인딩 계정 ID 원문은 코드나 저장소 문서에 남기지 않고 Cloudflare Worker 환경에서만 관리한다.
