export default {
  "schema": "a4-screen/v1",
  "route": "settings/autonomy",
  "revision": "autonomy/1",
  "title": {"ko": "권한 설정", "en": "Autonomy and permissions"},
  "runtime": ["autonomy", "language"],
  "locals": {
    "level": {"type": "number", "initial": {"expr": "runtime.autonomy"}},
    "saving": {"type": "bool", "initial": false},
    "error": {"type": "string", "initial": ""}
  },
  "body": {
    "id": "permissions", "atom": "screen", "style": {"padding": 16, "gap": 20},
    "children": [
      {
        "id": "level_card", "atom": "stack", "props": {"axis": "v", "spacing": 16},
        "style": {"padding": 20, "radius": 24, "fill": "raised", "full_width": true},
        "children": [
          {"id": "level_slider", "atom": "slider", "props": {
            "value": "local.level", "value_local": "level", "min": 0, "max": 2, "stops": [0, 1, 2], "disabled": "local.saving"
          }},
          {
            "id": "level_choices", "atom": "stack", "props": {"axis": "h", "spacing": 16}, "style": {"full_width": true},
            "children": [
              {"id": "minimum", "atom": "text", "props": {"content": {"ko": "최소", "en": "Minimum"}}, "style": {"font": "label", "weight": 1, "tone": "local.level == 0 ? 'accent' : 'tertiary'"}, "events": {"tap": [{"action": "set_local", "name": "level", "value": 0, "when": "!local.saving"}]}},
              {"id": "middle", "atom": "text", "props": {"content": {"ko": "중간", "en": "Middle"}}, "style": {"font": "label", "weight": 1, "tone": "local.level == 1 ? 'accent' : 'tertiary'"}, "events": {"tap": [{"action": "set_local", "name": "level", "value": 1, "when": "!local.saving"}]}},
              {"id": "maximum", "atom": "text", "props": {"content": {"ko": "자율", "en": "Autonomous"}}, "style": {"font": "label", "weight": 1, "tone": "local.level == 2 ? 'accent' : 'tertiary'"}, "events": {"tap": [{"action": "set_local", "name": "level", "value": 2, "when": "!local.saving"}]}}
            ]
          },
          {"id": "minimum_title", "atom": "text", "when": "local.level == 0", "props": {"content": {"ko": "작업 전에 확인받기", "en": "Confirm before starting"}}, "style": {"font": "title"}},
          {"id": "middle_title", "atom": "text", "when": "local.level == 1", "props": {"content": {"ko": "필요한 것만 확인하기", "en": "Ask only when needed"}}, "style": {"font": "title"}},
          {"id": "maximum_title", "atom": "text", "when": "local.level == 2", "props": {"content": {"ko": "스스로 판단하며 진행하기", "en": "Work proactively"}}, "style": {"font": "title"}},
          {"id": "minimum_detail", "atom": "text", "when": "local.level == 0", "props": {"content": {"ko": "부탁한 작업을 시작하기 전에 먼저 물어봐요.", "en": "Ask before starting a requested task."}}, "style": {"tone": "secondary"}},
          {"id": "middle_detail", "atom": "text", "when": "local.level == 1", "props": {"content": {"ko": "요청한 일은 알아서 진행해요. 계정 인증, 결제, 뜻이 애매한 부분만 물어봐요.", "en": "Handle requested work. Ask for authentication, payments, or unclear decisions."}}, "style": {"tone": "secondary"}},
          {"id": "maximum_detail", "atom": "text", "when": "local.level == 2", "props": {"content": {"ko": "목표에 필요한 자료와 방법을 스스로 찾아 진행해요. 필요한 인증과 결정만 확인해요.", "en": "Investigate what the goal needs and proceed. Ask only for required authentication and decisions."}}, "style": {"tone": "secondary"}},
          {
            "id": "apply", "atom": "button", "when": "local.level != runtime.autonomy",
            "props": {"disabled": "local.saving"},
            "children": [{"id": "apply_label", "atom": "text", "props": {"content": {"ko": "도미니온에 적용하기", "en": "Apply to Dominion"}}}],
            "events": {"tap": [{"action": "system_action", "kind": "a4.autonomy.set", "params": {"level": {"expr": "local.level"}}, "busy_local": "saving", "error_local": "error"}]}
          },
          {"id": "applied", "atom": "text", "when": "local.level == runtime.autonomy && !local.saving", "props": {"content": {"ko": "적용됨", "en": "Applied"}}, "style": {"font": "label", "tone": "accent"}},
          {"id": "saving_indicator", "atom": "progress_spinner", "when": "local.saving"},
          {"id": "save_error", "atom": "text", "when": "local.error != ''", "props": {"content": {"ko": "설정을 저장하지 못했어요. 다시 시도해 주세요.", "en": "Could not save the setting. Please try again."}}, "style": {"tone": "danger"}}
        ]
      },
      {"id": "applies_next", "atom": "text", "props": {"content": {"ko": "새 요청부터 적용돼요. 언제든 바꿀 수 있어요.", "en": "Applies to new requests. You can change this anytime."}}, "style": {"tone": "tertiary"}},
      {
        "id": "connections", "atom": "stack", "props": {"axis": "v", "spacing": 8},
        "style": {"padding": 20, "radius": 20, "fill": "raised", "full_width": true},
        "events": {"tap": [{"action": "push_screen", "params": {"route": "connections"}}]},
        "children": [
          {"id": "connections_title", "atom": "text", "props": {"content": {"ko": "연결된 앱 및 서비스", "en": "Connected apps and services"}}, "style": {"font": "title"}},
          {"id": "connections_detail", "atom": "text", "props": {"content": {"ko": "한 번 연결한 계정은 계속 사용해요.", "en": "Reuse accounts you have already connected."}}, "style": {"tone": "secondary"}}
        ]
      }
    ]
  }
};
