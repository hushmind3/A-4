# 과거 문서 색인

- 2026-12-02 순차 TTS 통화 표면 폐기(후속 소스 미검증): `client/src/main/java/com/dominion/mobile/ui/components/MobileVoiceConversationDialog.kt`와 병렬 voiceRoom UI 상태. [정리 전 고정 기준 9940e0b](https://github.com/hushmind3/A-4/blob/9940e0bca199ef64a2c3ad73a85f17c2dc3b3059/client/src/main/java/com/dominion/mobile/ui/components/MobileVoiceConversationDialog.kt). Kotlin 파일 단위의 당시 원문이며 이후 로컬 미커밋 수정까지 담긴 snapshot이라는 뜻은 아니다. 폐기 이유: 실제 양방향 통화 대신 microphone→chat→로컬 TTS를 기본 전화처럼 연결하던 경로. 대체: 기존 CallForegroundService/LiveKitMediaAdapter + hosted voice-agent, 참조 배치 UI는 AssistantCallSurface로 공유. dictation/음성 미리듣기/기억·기존 대화·전화 기록은 보존한다. 실패/검증 이력은 WORKLOG.

2026-12-01 정리 전 고정 커밋: [4a45845c74f194f40436d090e52853d1d9f6bceb](https://github.com/hushmind3/A-4/tree/4a45845c74f194f40436d090e52853d1d9f6bceb/docs). 현재 개발 문서 7개에 역할을 통합했다. **2026-12-01 최신 사용자 승인으로 main 과거 커밋 전체를 제거한다. 아래 hash/링크는 출처 식별용 과거 기록이며 원격 접근이나 복원을 보장하지 않는다. 과거 PC 소스를 현행 구현으로 다시 읽어 적용하지 않는다.** 별도 archive 폴더에 중복 복사하지 않는다. 현재 사실로 오래된 데모/PC 계약을 자동 적용하지 않는다. 원래 기능 목록 및 기술 세부가 필요하면 아래에서 확인한다.

| 제거된 기존 문서 원본 | 내용/보존 이유 | 현재 문서 |
|---|---|---|
| [AVATAR_RIG_V1.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/AVATAR_RIG_V1.md) | 과거 리그 세부 스키마 | [ARCHITECTURE.md](ARCHITECTURE.md) |
| [BACKEND.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/BACKEND.md) | 과거 PC 연결 API 및 연동 기록 | [ARCHITECTURE.md](ARCHITECTURE.md) |
| [CONSUMER_SURFACE.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/CONSUMER_SURFACE.md) | 소비자 화면 원칙 | [PRODUCT-REQUIREMENTS.md](PRODUCT-REQUIREMENTS.md) |
| [CORE_INTEGRATION.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/CORE_INTEGRATION.md) | 과거 PC/Cloud 통합 설계 | [ARCHITECTURE.md](ARCHITECTURE.md) |
| [FEATURES.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/FEATURES.md) | 이전 기능 전체 개발 기록(원래 기능 보존에 중요) | [PRODUCT-REQUIREMENTS.md](PRODUCT-REQUIREMENTS.md) |
| [GOOGLE_PC_LINK.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/GOOGLE_PC_LINK.md) | 폐기된 PC 로그인/연결 규격 | [ARCHITECTURE.md](ARCHITECTURE.md) |
| [MOBILE-CONSUMER-UX-CONTRACT.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/MOBILE-CONSUMER-UX-CONTRACT.md) | 41장 기반 UX 계약과 구현 기록 | [PRODUCT-REQUIREMENTS.md](PRODUCT-REQUIREMENTS.md) |
| [MOBILE_EXTENSION_V1.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/MOBILE_EXTENSION_V1.md) | 과거 모바일 확장 API 제안 | [ARCHITECTURE.md](ARCHITECTURE.md) |
| [MOBILE_FIRST.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/MOBILE_FIRST.md) | 과거 독립 실행 및 국내 도구 상태 | [ARCHITECTURE.md](ARCHITECTURE.md) |
| [ORIGINAL_BACKEND.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/ORIGINAL_BACKEND.md) | 초기 데모 서버 계약 | [ARCHITECTURE.md](ARCHITECTURE.md) |
| [ORIGINAL_FEATURES.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/ORIGINAL_FEATURES.md) | 초기 기능 전체 목록(요구 후보 보존에 중요) | [PRODUCT-REQUIREMENTS.md](PRODUCT-REQUIREMENTS.md) |
| [RESEARCH-REGISTER.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/RESEARCH-REGISTER.md) | 이전 연구 장부 | [RESEARCH.md](RESEARCH.md) |
| [SECURE_CREDENTIAL_ARCHITECTURE.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/SECURE_CREDENTIAL_ARCHITECTURE.md) | 향후 위임 실행/보안 설계 | [ARCHITECTURE.md](ARCHITECTURE.md) |
| [THIRD-PARTY-AGENT-COMPONENTS.md](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/THIRD-PARTY-AGENT-COMPONENTS.md) | Kai 원본 출처와 이식 기록 | [RESEARCH.md](RESEARCH.md) |

추가 원문: [이전 HANDOFF](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/docs/HANDOFF.md), [이전 README](https://github.com/hushmind3/A-4/blob/4a45845c74f194f40436d090e52853d1d9f6bceb/README.md), [정리 전 전체 docs](https://github.com/hushmind3/A-4/tree/4a45845c74f194f40436d090e52853d1d9f6bceb/docs). WORKLOG의 이전 사건 기록은 보존한다. 과거 커밋 객체 보존 요구는 이번 사용자의 이력 초기화 승인으로 대체됐다.

## 앞으로의 정리 규칙

- 최신 유효 요구/구조/상태만 활성 문서에 유지한다. 중복 및 폐기된 상세는 고정 Git 커밋·파일 경로·폐기 이유·대체 위치로 색인화한다.
- 사용자 요구, 미완료 기능, 실패 근거, 외부 코드 라이선스/고지는 오래되었다는 이유로 삭제하지 않는다. 원본 복원 및 링크 확인 후 정리한다.
- 불필요한 전문 복제, 새 문서 난립, 무조건 전체 재조회 금지. 별도 문서가 꼭 필요하면 기존 7개 역할 안에서 정리하거나 이유를 DESIGN-NOTES에 남긴다.

- 2026-12-01 PC 전용 소스 및 대응 테스트 폐기: [정리 전 고정 원문 646e30e](https://github.com/hushmind3/A-4/tree/646e30e52859520c810f46e28fc17704c0d72feb/client/src). `EngineConnection`, `EngineScopeRegistry`, `ApiFactory`, `NativeRelayTransport`, `EngineReadiness`, `CloudRemoteAccount`, `CloudEngineLinks`, `EngineSyncMonitor`, `BackgroundJobMonitor`, `NotificationReplyReceiver`, `AssistantVoiceService`, `CallAssistantDialog`, `CallResultSpeechDialog`, `RemoteSpeechDialog` 및 PC 전용 연결 테스트/공급자 등록 테스트. 폐기 이유: A-4 독립 앱 확정. 대체: AppContainer의 고정 CloudAccountRepository/모바일 하네스, CloudJobMonitor, NetworkRecoverySignals, LiveKit CallForegroundService. 공유 도구/실행 DTO 관련 테스트는 보존.

- 3D/AR 및 PC Python 폐기 원문: [d173d79](https://github.com/hushmind3/A-4/tree/d173d79c2c7b657c6b81b940939064bf4638a23a). `client/.../platform/avatar`, 3D mesh/rig/VRM asset parser 및 전용 테스트, `tools/remote`. 대체: 기존 `ui/components/Assistant.kt`, `CallScreen.kt`, 전화 및 음성 서버 유지. 과거 사용자 모델 파일 자동 삭제 없음.

- [삭제 전 PC 중계 마이그레이션](https://github.com/hushmind3/A-4/tree/13d3db0ee6a47b4a78fefcb063ddd92f689d0904/cloud-relay/migrations): `0002_assistant_socket.sql`, `0003_assistant_messages.sql`. 독립 A-4 설치 시 PC 테이블 생성 불필요. 대체: 기존 계정 스키마 + `0012_mobile_push.sql`. 운영 DB 삭제나 이미 적용된 마이그레이션 재실행 금지.

- 2026-12-02 cloud-relay/README.md의 누적 과거 실험/Workers AI·익명 fallback·순차 음성 운영 설명을 현행 모바일 전용 계약으로 정리. [정리 전 고정 원문](https://github.com/hushmind3/A-4/blob/9940e0bca199ef64a2c3ad73a85f17c2dc3b3059/cloud-relay/README.md). 대체: 현행 운영 README·ARCHITECTURE/HANDOFF, 사건/실패는 WORKLOG 보존. 과거 지침을 새 운영값으로 재사용하지 않는다.
