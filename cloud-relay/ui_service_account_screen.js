export default {
  "schema":"a4-screen/v1",
  "route":"settings/service-account",
  "revision":"service-account/1",
  "title":{"ko":"계정 연결","en":"Connect account"},
  "runtime":["language","connected","available","account","description","status"],
  "locals":{"busy":{"type":"bool","initial":false},"error":{"type":"string","initial":""}},
  "body":{"id":"account-screen","atom":"screen","children":[
    {"id":"account-content","atom":"stack","props":{"axis":"v"},"style":{"padding":16,"gap":12},"children":[
      {"id":"account-name","atom":"text","when":"runtime.connected","props":{"content":"{{runtime.account}}"},"style":{"font":"label"}},
      {"id":"account-description","atom":"text","props":{"content":"{{runtime.description}}"},"style":{"tone":"secondary"}},
      {"id":"account-status","atom":"text","when":"runtime.status != ''","props":{"content":"{{runtime.status}}"},"style":{"tone":"tertiary"}},
      {"id":"account-error","atom":"text","when":"local.error != ''","props":{"content":{"ko":"계정 연결을 처리하지 못했어요. 다시 시도해 주세요.","en":"Could not update this connection. Please try again."}},"style":{"tone":"danger"}},
      {"id":"account-connect","atom":"button","when":"!runtime.connected","props":{"disabled":"local.busy || !runtime.available"},"children":[
        {"id":"connect-label","atom":"text","props":{"content":{"ko":"계정 연결","en":"Connect account"}}}
      ],"events":{"tap":[{"action":"system_action","kind":"a4.connection.authorize","params":{},"busy_local":"busy","error_local":"error"}]}},
      {"id":"account-disconnect","atom":"button","when":"runtime.connected","props":{"disabled":"local.busy"},"children":[
        {"id":"disconnect-label","atom":"text","props":{"content":{"ko":"연결 해제","en":"Disconnect"}}}
      ],"events":{"tap":[{"action":"system_action","kind":"a4.connection.disconnect","params":{},"busy_local":"busy","error_local":"error"}]}},
      {"id":"account-progress","atom":"progress_spinner","when":"local.busy"},
      {"id":"account-refresh","atom":"button","props":{"disabled":"local.busy"},"children":[
        {"id":"refresh-label","atom":"text","props":{"content":{"ko":"연결 상태 새로고침","en":"Refresh connection"}}}
      ],"events":{"tap":[{"action":"system_action","kind":"a4.connection.refresh","params":{},"busy_local":"busy","error_local":"error"}]}}
    ]}
  ]}
};
