# A-4 hosted voice agent

Android LiveKitMediaAdapter와 같은 영속 대화/비서에 연결되는 양방향 음성 워커다. LiveKit Cloud의 기존 dominion-voice agent를 사용하며 소비자 PC/로컬 서버가 필요하지 않다. 현재 배포 ID와 인수 상태는 [HANDOFF](../docs/HANDOFF.md), 교체 계약은 [ARCHITECTURE](../docs/ARCHITECTURE.md) 참조.

## 실행과 설정

- Python3.12, LiveKit Agents/plugin1.9.0, openai3.28.0 호환 SDK. Dockerfile의5파일 빌드 context와 requirements 고정 사용. 유료 OpenAI 공급자 기본값 없음.
- 기존 `LIVEKIT_URL`, `LIVEKIT_API_KEY`, `LIVEKIT_API_SECRET`는 hosted project secrets다. 모바일 앱/대화/모델에 전달하지 않는다. key/account를 매 통화 재등록하지 않는다.
- `DOMINION_VOICE_MODEL_URL`은 A-4 Worker `/v1/voice/inference` 호환 base, model은 `dominion/free-auto`. dispatch의 짧은 inferenceGrant로 원래 앱 세션/계정 한도·철회를 검증한다. 모델 소비자 설정·Workers AI·유료 fallback 없음. `voice_config.py`가 조립/지원/오류 경계를 검사한다.
- STT `deepgram/nova-3`, TTS `cartesia/sonic-3`, 한국어. 기존 LiveKit Build 관리형 inference 무료 hard cap 조건을 운영자가 확인한다. 별도 direct Deepgram/Cartesia/OpenAI 키를 기본 요구하지 않음. 공급자/모델 변경은 비용/능력 검증 후 조립에서 선택한다.
- 서버의 stable voice preset/공개 UUID 매핑을 trusted dispatch binding으로 전달하고 Character.voicePreset을 매 turn 해석한다. 말투와 화자는 별도다. 기본 fallback도 trusted mapping만 사용, TTS system default fallback 금지. 앱 preview와 같은 음색/모델을 사용한다.

## 세션·대화·도구

- 영속 room/session와 일시 media voiceSession/call을 분리한다. 서버 metadata와 휴대폰 참가자의 immutable binding이 일치해야 참여한다. `dominion.authorize` RPC에서 양측 SID/nonce/epoch를 검사한 뒤 마이크/제어 packet을 허용하고 재연결 때 다시 인가한다.
- 같은 방의 최근 문자/업무 맥락과 character별 관련 기억을 native context_request로 조회. 확정 발화 ID를 전사와 업무 receipt에 공유한다. 기억은 per-turn 임시 문맥에만 추가, 자격 보관함은 모델 context에 전달하지 않는다. 연결 시 기존 짧은 인사만 하고 예전 질문/실패 답변을 자동 재생성하지 않는다.
- search_web/read_web_page는 동일 휴대폰 MobileHarness의 실제 공개 조회와 receipt를 사용한다. delegate_task/work_status/external_call 지시도 원래 대화와 승인 정책을 유지한다. 허용 도구5개는 서버 schema가 선택하며 모델은 실행을 제안할 뿐이다.
- SDK가 생성한 `tool_choice=none`은 Gateway까지 보존해야 한다. 초기 인사에서 이를 auto로 덮어쓰면 SDK가 도구 제안을 무시하여 무응답이 될 수 있다. route 회귀 검증 포함.
- Silero VAD 사전 로드, v1-mini turn detector, preemptive generation과 false-interruption resume은 SDK turn handling을 사용한다. 실제 끼어들기·한국어 품질·스피커/mute 인수는 따로 필요하다.
- `record=False`로 기본 세션 녹음·전사/trace 수집을 비활성화한다. 확정 대화는 인가된 data channel로 기존 계정 저장소에 귀속한다. 음성 raw 파일을 이 저장소에 남기지 않는다.

## 배포·복구

기존 LiveKit Cloud agent만 갱신하고 기존 secrets/지역/무료 플랜을 보존한다. 새로운 agent/project/key를 만들지 않는다. 기존 `livekit.toml`의 agent ID를 사용하고, 이전 배포 version으로 복구할 수 있다.

로컬 CLI가 승인되지 않은 ~/.livekit 디렉터리를 만들 수 있으므로 사용자 폴더 지침을 먼저 확인한다. 현재 세션은 기존 승인 credential을 메모리에서만 읽어 공식 CloudAgent DeployAgentV2→presigned upload→build API를 사용했다. 새 로컬 dependency/env/cache/출력 디렉터리를 임의 생성하지 않는다.

검증은 `python3 -B -m unittest discover -s voice-agent -p 'test_*.py'` 및 AST/클라우드 빌드, 실제 job/휴대폰 대화로 구분한다. WS 연결/room join/합성 TTS 또는 전사 성공만으로 전체 음성 UX를 완료로 표시하지 않는다. 외부 PSTN 발신은 별도 phone-bridge와 실제 회선/승인이 필요하다.
