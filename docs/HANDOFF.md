# A-4 현재 상태와 다음 작업

> 2026-12-02 KST. 최신 진입점만 유지한다. 과거 실패/실험/검증은 WORKLOG, 요구는 PRODUCT-REQUIREMENTS, 계약은 ARCHITECTURE, 출처는 RESEARCH.

## 사용자 확정과 작업 범위

- **원본 기준 대체**: 같은 기능은 유지, 다른 활성 경로는 확인된 원본 구성으로 대체. 미확보 서버 내부는 자체 Cloudflare. 파일 수/72·65·145 수치/새 이름을 완료 기준으로 삼지 않는다. 비공개 서버 prompt/알고리즘 확보나 전체 대체 완료를 주장하지 않는다. 원본 기준 ai-1 branch18 `612016b75f6dcb963d05a5db2f86bf3b6723d5bc`.
- 같은 비서·같은 영속 방에서 문자/음성/기억/업무를 연결. 실제 양방향 원격 audio, 마이크 음소거와 스피커 출력 분리, 목소리와 말투 분리. 기존 prompt/실행 경로 재사용. 중간 자율성은 인증·결제·애매한 판단만 질문하고 기존 계정 grant를 재사용한다.
- 구현 묶음을 먼저 마친 뒤 통합 검증했다. 작은 빌드/설치 반복을 기본 개발 방식으로 되돌리지 않는다. 통합 검증에서 발견한 실제 결함은 수정·관련 재검증한다.
- 기존 A-4 mobile 키/LiveKit Cloud Build를 사용. 계정/키 부재를 영구 기능 축소 근거로 삼지 않는다. **최신 사용자 정정: 이미 한 등록을 다시 하지 말 것. 신규 키 추가를 중단하고 기존 등록/연결을 우선 확인한다.**
- 독립 Kotlin/Compose 앱, PC pairing/RPC/WebSocket 재도입 금지. dominion-cloud 모바일 전용, 별도 웹/PC 제품 변경 금지. LLM은 기존 Gateway의 외부 무료 공급자만, 유료/Workers AI fallback·자동 결제 금지. 사용자 DB/대화/기억/키 보존.

## 현재 소스와 실제 배포

- 서버: Worker `2518e43a-eec9-423f-898b-541b9186ad62` 100%. 처음 대체 배포0677de4b에서 기존16모듈 중3개 수정+8개 추가/나머지13개 byte 보존. 받아쓰기 후속은 dictation.js만, 그다음 free_provider_router.js만, 마지막 realtime.js만 교체했다. 기존22설정/secret과 공급자 flags·QA 한도 보존, speech free 확인flag만 추가하여23바인딩. 이전0677/90bd4e54 및 후속버전으로 복구 가능.
- D1:0013 dictation_sessions,0014 service_connections/service_connection_requests와 index를 CREATE IF NOT EXISTS로 실제 적용. 기존 계정/대화/암호화/저장값 초기화 없음. 마이그레이션 파일 추가와 원격 적용을 구별한다.
- 음성 agent: 기존 `CA_8MCgsUzzd8qg` / dominion-voice / ap-south / **iMQNZd5URtQr Running**. 이전 dbMDgFJWLcbo/UEETpX86QS4w 복구 가능. 기존 secrets metadata 보존, Dockerfile/requirements/agent/voice_protocol/voice_config 5파일만 메모리 tar로 업로드. CLI 자동 ~/.livekit 생성은 사용하지 않았다.
- Agents/plugin1.9.0/OpenAI SDK3.28.0. LLM은 기존 free-auto와 통화 한정 grant, 관리형 STT nova-3/ko, TTS sonic-3/ko, record=False. Build 무료 hard cap 조건을 유지하며 무제한 서비스로 간주하지 않는다.
- Android:214/214+assembleDebug 성공, Galaxy S25 `R3CY304V3BF`에 -r 설치 성공(기존 로그인/대화 보존). 실화면에서 발견한 ICU template regex 오류를 수정한 후 같은214/214+빌드/재설치 완료. 자율성/계정 화면 실기기 검증 완료, 전체 통화 인수는 별도다.

## 실제 연결한 대체 경로

- **공통 화면**: NativeUiCompiler/Runtime/Content/Route→MobileUiActionHost, 자체 a4-screen/v1. 자율성 설정과 Google 서비스 연결 두 화면이 같은 서버 JSON/캐시/APK seed/실행기 사용. content hash ETag, 편집 뒤 refresh 덮어쓰기 방지, 취소/busy/cue/sequence/abort/detach. 원본 모든 화면/atom/native/system을 대체한 상태는 아니다.
- **채팅 받아쓰기**: ChatRoomScreen의 batch WAV 분기 제거→SessionDictationInput→계정/app session-bound grant→Google/OS native 또는 CloudStreamingDictation→확정 입력/종료 보고.16k PCM/20초/90초 grant, 메모리 상한·coverage 이후 replay·0.5/1/2/4/8초 복구·최대6회, provisional 성공 승격 금지. 기존 on-device 전용 계약은 별개 보존. 기본 cloud는 기존 LiveKit 관리형 nova-3, direct Soniox/Deepgram은 별도 무료 확인/키 전 비활성.
- **음성/대화**: CallForegroundService가 단일 media 소유. 구 MobileVoiceConversationDialog/voiceRoom과 QuickAssistantScreen 잔여 참조 제거. AssistantCallSurface, session-bound 종료/mute/speaker/minimize. SID/nonce/epoch admission→mic, 재연결 재인가 유지. 발화 ID/원문을 전사·업무 접수에 공유, 같은 방의 문자/업무 맥락 갱신. 저장 실패/프로세스 종료 복구까지 원자적이라는 뜻은 아니다.
- **목소리/기억**: Character.voicePreset stable ID와 말투 VoiceTone 분리, trusted binding→agent TTS 선택/같은 cloud preview. 예지/태현/유나. typed와 같은 character별 허용 기억 ranker, per-turn 상위4×420자/전체14KB. 기억을 장기 복제 context에 누적하지 않음. 한국어 자연스러움/사용자 인수는 별도다.
- **검색**: PublicWebModule 공통 조립, 음성 search_web/read_web_page→인가 data→기존 harness 실제 조회/영수증→음성 결과.6조회/발화·중복 nonce·시간/크기/계정 경계. DDG HTML snippet 우선/Lite fallback, CAPTCHA/403/429 우회 재시도 금지. DDG 품질·뉴스 redirect/실기기 검색 인수 남음.
- **서비스 연결**: Google AuthorizationClient22.0.0 native code→서버 검증/암호화 credential/refresh 재사용. 서비스 연결 JSON은 native SDK bridge와 분리. Gmail 목록/Calendar 일정/Drive metadata 읽기와 실제 receipt, auth_required는 연결 화면으로 안내. 모델에 code/access/refresh token 안 보냄. OAuth 후 원래 업무 자동 재개는 미구현.

## 검증 사실과 실패

- Node127/127, Python5/5+AST, Android214/214/assembleDebug. compile Lang import와 QuickAssistantScreen 구 dialog 참조 오류를 수정한 뒤 통과. 새 소스 전의210/120 결과와 구별한다.
- 실제 관리형 sonic-3/ko: 세 목소리 모두 PCM 반환, fallback 없음. nova-3/ko: 고정 합성 문장 “안녕하세요 오늘 날씨를 알려주세요.” 확정 전사. 마이크 실음성/휴대폰 output/원본과의 품질 비교를 대신하지 않는다.
- 실제 STT 첫 실패: linear16이 Gateway에서2004 거절→pcm_s16le 수정. finalize 뒤 소켓이 닫히지 않아 검증 timeout→SDK와 같은 확정 전사3초 inactivity로 종료. 후속 dictation.js 배포/관련 Node6개 재통과.
- 실제 자율성 화면은 JVM 통과와 달리 ICU PatternSyntaxException으로 열리지 않았음. template 닫는 중괄호 escape 수정, 새 APK 설치. 수정 뒤 S25에서 최소/중간/자율 설명·버튼·저장·연결 화면을 확인. 자율 저장 후 원래 중간으로 복원하고 뒤로가기/재진입 보존 확인. Gmail 공통 JSON 화면도 정상 표시, 서비스 구성 대기 상태와 계정 동의 성공을 구별한다.
- Google 로그인 기존 Android/Web OAuth 등록은 유지. 서비스용 GOOGLE_CLIENT_SECRET는 운영에서 없음을 확인했으나 최신 사용자 정정에 따라 추가 등록을 중단. 기존 저장 위치/등록 재사용을 확인해야 한다. 기존 client에 추가했던 미사용 secret1개는 중복 지적 후 해당 신규 항목만 사용 중지됨을 실제 확인(기존11월19일 항목 유지). 신규secret을 서버/앱에 저장·사용하지 않았다. 원문/식별값은 문서에 기록하지 않는다. 민감 scope/API 활성화·public 승인·실제 연결 성공은 미검증.

- 실제 신규 통화 로그에서 greeting tool_choice=none을 router가 auto로 강제하여 도구 제안이 SDK에서 무시되는 결함 확인. none 전달을 보존하고 실제 route 회귀1개 추가,32/32 관련·127/127 전체 통과 후34651608 배포. 수정 뒤34초 통화에서 실제 assistant 전사 반환 확인. 다만 연결 시 과거 검색 불가 오답을 다시 장문으로 이어 말한 실패 관찰→history는 보존하고 연결 인사는 기존 짧은 인사 지시만 쓰도록 변경, 새 iMQNZd5URtQr 배포/Running 확인.5/5 재통과, 후속35초 실제 통화에서도 검색 불가 오답/장황한 반복이 남았음. 이를 해결 완료로 기록하지 않는다. 마지막 Worker2518e43a는 기존 typed harness의 현재 도구 안내를 trusted schema에서 만들어 이전 이력 뒤/최신 user 앞에 전달하고 음성 출력 상한을512→192token으로 줄였다.127/127 재통과, 마지막 수정 뒤 실제 음성/검색 인수는 남음.

## 바로 이어갈 작업

1. 연결된 S25에서 수정 자율성 JSON 렌더링/선택/저장/연결 화면, 같은 비서의 실통화/mute/끼어들기/실제 검색/동일 발화 기록을 한 흐름으로 확인. 스피커는 실제 OS route의 speaker/earpiece 전환 및 종료 후 clear를 관찰했고 청감과 구별한다. 사용자가 기기에서 진행 중인 통화/인증을 끊거나 대신 동의하지 않는다.
2. 기존 Google 서비스용 자격 저장/등록 확인 후 재사용. 소비자 계정 로그인과 서비스 권한·AI 장애를 분리. 카카오·네이버·Apple 개발자 앱 미등록/실인증 미완료, release/Play 서명 별도.
3. 지속 업무 OAuth 재개·복구, 원본 서버 mirror/ACK/seq·Bubbles 대응, 일반 서버 화면 대체, 실외부발신/SIP/FCM/보관함 파일 열기 인수는 남음. 기존 요구를 문서에서 지우거나 모의 성공으로 대체하지 않는다.
4. origin/main9940e0b의7커밋(문서4개)을 작업 파일에 병합 보존했다. origin/main9940e0b의 정상 ancestry 위에 코드/문서115파일을7f567ae6c1c1bd8a06348560f158bbff8c00f319로 커밋·정상 푸시 완료. 해당 서버 CI success, Android CI 진행 중(전체 emulator 대기로 개발 지연하지 않음). 이후 realtime capability/192token·문서 보충은 같은 ancestry의 후속 커밋으로 남긴다. root reset/강제 푸시 재실행 없음.

## 운영·작업 제약

- 기존 무료 Gateway BYOK/allowlist/no-wholesale/byok_only 유지. flags Groq/Kilo/OpenRouter=1, BlockRun/KEYLESS=0. Groq Free120B/20B 각30RPM/1000RPD 등은 공유 공급자 한도, 소비자20회와 owner QA1000 예외 유지. 실제 후순위 전환 검증 전 공급자 전부 정상이라 기록하지 않음.
- 권한 받은 빌드 쓰기는 `/Users/gim-yeonsu/A-4/client/build`, `.gradle`, `.kotlin` 내부. 전역 Gradle cache는 read-only 재사용. 새 디렉터리/clone/worktree/env/cache 생성 금지. `.android/debug.keystore` 기존 서명 유지.
- LiveKit 기존 credential 경로는 `/Users/gim-yeonsu/.config/livekit/a4-cli-config.yaml`. CLI는 ~/.livekit을 자동 생성하므로 승인 없이 실행 금지. HOME 변경 금지. secrets/개인 원본 Git/로그 저장 금지.
- 기존 디버그 APK/업무/모델/계정 데이터 삭제 금지. 과거 CLI 부수 설치 정리는 WORKLOG의 정확한44파일/28스킬 범위만 원복 완료, 추가 정리하지 않는다. CDP9227은 해당 기기용 포워드만 작업 종료 시 해제한다.
