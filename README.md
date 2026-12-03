# A-4 — 독립 모바일 AI 비서

![A-4 · Android AI 비서 — 소스 구성도](docs/media/source-map.svg)

> **소스 구성도:** [확인한 원본 코드](https://github.com/hushmind3/A-4/blob/8e288230f73c11ab6464e6ecd657aa595e4295cf/client/src/main/java/com/dominion/mobile/MainActivity.kt)를 기반으로 작성했습니다. 실제 실행 화면이나 기능 동작을 검증한 스크린샷이 아닙니다.


Kotlin·Jetpack Compose 기반 Android 네이티브 개인 비서·메신저. Google 계정으로 Cloudflare 기반 서버를 이용한다. PC용 DOMINION은 참고·선별 이식 대상이며 실행 의존성이 아니다.

## 개발 문서

[AGENTS.md](AGENTS.md)와 [현재 인수인계](docs/HANDOFF.md)에서 시작한다.

- [제품 요구사항과 원래 기능](docs/PRODUCT-REQUIREMENTS.md)
- [현재 상태와 다음 작업](docs/HANDOFF.md)
- [작업 이력](docs/WORKLOG.md)
- [연구 및 검색 자료](docs/RESEARCH.md)
- [개발자 설계 의견](docs/DESIGN-NOTES.md)
- [기술 구조](docs/ARCHITECTURE.md)
- [과거 문서 색인](docs/ARCHIVE-INDEX.md)

## 실행 및 검증

Android JDK 17 / SDK 35: Gradle client:assembleDebug, client:testDebugUnitTest. 서버 계약 테스트: npm --prefix cloud-relay test. 운영 명세: [Cloud Worker](cloud-relay/README.md), [전화 브리지](phone-bridge/README.md), [음성 에이전트](voice-agent/README.md).

구현·빌드·실제 실행·배포·실기기 검증을 구별한다. 최신 결과는 HANDOFF.md에서 확인한다. 모든 기능의 상용 동작이 검증된 상태라는 뜻은 아니다.

과거 문서는 Git 고정 버전에서 확인할 수 있다. 원래 요구를 삭제하지 않고 현재 유효한 기술 구조만 유지한다.
