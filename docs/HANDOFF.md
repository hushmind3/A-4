# A-4 현재 상태와 다음 작업

> 2026-12-01 KST. 최신 상태만 기록. 과거 실패·실험은 WORKLOG, 요구는 PRODUCT-REQUIREMENTS, 계약은 ARCHITECTURE.

## 현재 운영 상태

- 독립 Kotlin/Compose 앱. PC 페어링·원격 엔진·PC RPC/WebSocket API 없음. Cloudflare dominion-cloud는 사용자 승인으로 모바일 전용, 별도 dominion-website/도메인은 유지했다. 기존 DB·계정·대화·암호화 키·전화/LiveKit·FCM 보존. 미연결 DO 데이터는 410 export만 두고 binding/실행 경로 제거.
- Google Android OAuth client를 실제 등록했고 native credential 반환/서버 승인 및 저장 계정의 메인 대화방 진입 확인. 승인 후 Room 전환은 IO, 로그인 gate callback 연결. release/Play 서명 등록은 별도 필요. 새로 로그아웃→로그인 전체 전환의 재검증은 남음.
- 첫 화면 카카오→네이버→Google→Apple. 카카오·네이버·Apple은 사용자 확인상 개발자 앱 미등록이며 실인증 미완료. Apple 서버 검증 소스/서명 회귀 테스트를 실계정 성공과 혼동하지 않는다.
- AI 경로: 앱 → 계정 인증된 Worker → dominion AI Gateway → Groq Free의 GPT-OSS 120B/20B만 운영 활성화. 공급자 키는 Gateway Secrets Store, Worker는 계정 한정 A4_GATEWAY_TOKEN만 보유. 소비자 키 입력/모델 선택 불필요. Workers AI 모델/유료/Unified Billing/direct fallback 금지.
- Gateway 인증·byok_only 및 매 요청 no-wholesale 유지. native provider_slug=groq, alias=default의 실제 BYOK 등록/응답 200 확인. 기존 카탈로그 Groq는 groq-direct placeholder이므로 native groq와 구별한다. Kilo/BlockRun은 운영 플래그 0, 익명 Gateway 호출은 인증 필요 2044였음.
- 실제 기존 Groq 계정 Free $0 확인, A-4 전용 키 발급. Inference APIs ZDR 활성화 확인, 기존 Batch/LoRA 설정 유지. 두 모델 각각 계정 화면 30 RPM/1,000 RPD/8,000 TPM/200,000 TPD. 전체 사용자 공유 한도이며 키 증식으로 늘어나지 않는다. 로컬 D1은 모델별 RPM/RPD/쿨다운 예약, token 한도는 공급자가 강제. 무료 플랜·허용 모델 변경 시 운영자 재검증 필요.
- 최신 Worker 배포 cddb5af7-9c43-4dd9-b4b8-b0d4f996472c 100%. DB/KV/Browser/LiveKit/기존 secret 보존. 최신 Android debug APK도 Galaxy S25에 설치했다. 잘못된 Google 계정·모델·무료 한도 통합 토스트는 제거, 실제 새 AI 장애 안내 화면 확인.

- 키패드 가림 수정 APK 설치 완료: 버튼/IME 공통 send 및 첨부 전송 후 숨김·강제 포커스 해제, ChatRoomScreen ON_PAUSE/ON_RESUME에도 해제. 전송 직후 mInputShown=false와 실제 화면, 입력란 재탭 true→Home→복귀 false/실제 대화 화면 재검증. 초안과 기존 IME inset 유지.

## 이번 실제 검증

- Gateway 합성 HTTP 200: GPT-OSS 120B/20B, native clock 제안→합성 receipt→한국어 최종 답변. 이는 실기기 실행 증거와 구분한다.
- 운영 502의 원인: compatibility date 2026-11-18에서 redirect:error가 fetch 이전 TypeError를 일으킴. redirect:manual로 바꾸고 모든 3xx 거절 유지. Node mock 성공만으로 Cloudflare 성공을 주장했던 차이를 실제 tail과 공식 Request 문서로 확인했다.
- 10:59 휴대폰 실제 한국어 일반 응답 복구. 11:00 battery.status와 clock 두 도구 실조회→영수증 저장→최종 응답, 작업 카드 완료 6초. 실제 receipt: 오전 11시 ISO +09:00, 배터리 96%/충전 중. 첫 답변의 오전/오후 오표현을 발견하여 clock 결과에 한국어 오전/오후·24시간·시간대·ISO를 함께 명시하는 코드와 회귀 추가, 새 APK 설치.
- 11:03 실제 https://www.python.org/downloads/ web.read→원문 receipt→출처 URL 포함 한국어 최종 답변, 완료 4초. 실기기 receipt와 공식 페이지의 안정 버전 표기를 대조했다. 검색·전체 브라우저 업무 모두 완료했다는 의미가 아니다.
- Worker 105/105, Android 198/198 및 assembleDebug 통과. APK 설치 성공. native tool 응답/이력 쌍/allowlist·모델별 쿼터·다른 모델 failover·비용 보호·redirect 유출 방지 회귀 포함.
- main은 사용자 승인대로 부모 없는 root 하나로 강제 푸시했고 이후 변경도 root amend로 유지한다. 이번 후속 변경의 원격 반영 여부는 종료 시 확인한다. GitHub 캐시·다른 clone·PR ref까지 삭제됐다는 주장은 하지 않는다.

## 2026-12-01 추가 구현: 고성능 무료 모델 자동 순환 (소스만 반영)

- `cloud-relay/free_provider_router.js`: 운영자가 승인한 **20B 이상 외부 무료 모델만** 후보 등록. 우선순위는 550B Kilo → 235B OpenRouter → 120B Groq/BlockRun → 70B OpenRouter → 30B BlockRun → 20B Groq. 크기 우선 정렬 후 공급자 공유 쿼터·쿨다운을 적용한다. 순서는 모델 호출 성공이나 현재 무료 제공을 증명하지 않는다.
- `index.js`의 `dominion/free-auto`: 각 실패/429(공급자 한도)/502/503에 사용자는 중간 경고를 보지 않고 후순위 모델 시도. 단, 사용자 자신의 일간 한도 429, 전부 실패, 이미 보이는 SSE 출력 후 실패는 자동 복구 대상이 아니다. 최대 8개 후보, 공통 최대 45초 예산.
- Gateway BYOK 별칭: native Groq=`default`, custom Kilo/OpenRouter=`ai4`. OpenRouter에서는 명시한 `:free` 2개 모델만, `cf-aig-no-wholesale: true`, 유료 자동 전환 없음. `wrangler.jsonc`에 다음 배포 시 Kilo/OpenRouter opt-in, BlockRun 0. BlockRun은 검증 전 실행 차단.
- GitHub main 소스/회귀 테스트 추가와 제한된 JS 실행환경 모의 검증 완료. **2026-12-01 Cloudflare Worker 버전 56(`3435c3b5-0f9b-4e41-9067-588381fd473f`) 100% 배포 완료**. 이전 버전 55(`ac5c72ff-917c-4c25-93e2-6ce08693d78f`) 롤백 가능. 전체 Node 테스트·Kilo/OpenRouter Gateway 실제 모델 응답·모바일 실기기 자동 전환은 미검증. 현재 운영 설정은 Groq=1, Kilo=1, OpenRouter=1, BlockRun=0, KEYLESS=0. 기존 비밀 키/DB/KV/Google 인증 바인딩 20개 보존. Groq BYOK 자격증명 검사 HTTP 200, Kilo/OpenRouter는 검사 API가 맞춤형 공급자(unsupported_provider)를 지원하지 않아 실제 호출 검증 필요.

## 2026-12-01 운영 긴급 수정: QA 사용자 한도 도달

- 모바일 CloudInference.kt의 429 문구와 Worker freeProxy의 일반 무료 계정 일일 상한 20회를 대조했다. D1에서 2026-12-01 사용 계정 5개 중 3개가 20회 도달. 운영자 이메일과 일치하는 승인 앱 계정 1개도 정확히 20회를 사용했다.
- Worker 버전 57 d01c1c15-fd8b-4073-976d-d3390a45a85e 를 트래픽 100%에 배포했다. 테스트 계정 1개만 TEST_ACCOUNT_IDS 에 등록하고 TEST_DAILY_LIMIT=1000 을 부여했다. 일반 계정 기본 20회는 유지했다.
- 기존 Worker 16개 JS 모듈 및 20개 기존 바인딩을 모두 보존하고 새 설정 2개만 추가했다. 기존 Groq/Kilo/OpenRouter 무료 모델 순환 플래그도 유지. 배포 b6f20602-f9c4-4106-bd20-29cb8ec7a43c; 직전 버전 56 으로 롤백 가능.
- 저장 DB 카운터를 강제 리셋하지 않았고, 인증·대화 데이터·키를 변경하지 않았다. 실제 사용자 휴대폰의 다음 추론 호출 및 공급자별 라이브 전환은 미검증이다.

## 다음 작업과 남은 검증

1. 사용자 최신 우선순위는 공급자 가입 확대보다 실제 에이전트 업무. 추가 가입은 중단했다. 위 두 읽기 업무 성공을 일반 외부 제출/전화/전체 제품 완료로 확대하지 않는다. 승인 쓰기/재계획·검색 실패 복구·음성/LiveKit·SIP·FCM 실제 전달을 이어서 검증한다.
2. 수정 clock은 11:04 실기기 재조회·오전 11시 최종 답변과 4초 완료를 확인했다. 실제 로그아웃→native Google 로그인 자동 진입 재검증. 카카오·네이버·Apple 운영 등록 필요.
3. A-4 Gateway 토큰은 정상 Cloudflare UI에서 해당 계정 Run만 남기도록 축소 완료. 이후 Gateway 실제 HTTP200, 관리 GET403 대조. 공급자 키/관리 토큰 원문은 Git/로그/파일에 저장하지 않았고 임시 메모리 참조/브라우저 global을 해제했다.
4. 디버그/인증 작업은 기존 client/build, .gradle, .kotlin 안만 허용. 새 폴더/clone/설치 임의 생성 금지. 사용자 데이터/백업/세션 삭제 금지. 임시 tail은 생성 ID별 종료, 사용한 ADB forward tcp:9227만 제거한다.
