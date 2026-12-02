import test from 'node:test';
import assert from 'node:assert/strict';
import {realtimeRoute,voiceInferenceAccount,voiceCompletion} from './realtime.js';

const env={LIVEKIT_URL:'wss://voice.example.test',LIVEKIT_API_KEY:'key_12345678',
  LIVEKIT_API_SECRET:'secret_1234567890',LIVEKIT_AUTO_DISPATCH:'1',
  LIVEKIT_AGENT_NAME:'dominion-voice',LIVEKIT_VIDEO:'0'};

test('creates a bounded full-duplex LiveKit room token',async()=>{
  const request=new Request('https://dominion.invalid/v1/realtime/rooms',{
    method:'POST',headers:{'content-type':'application/json'},
    body:JSON.stringify({roomId:'conv-1',sessionId:'session-1',callId:'call-1',video:false})
  });
  const response=await realtimeRoute(request,env,{id:'google:alice',scope:'app',capability:'inference'});
  assert.equal(response.status,201);
  const body=await response.json();
  assert.equal(body.agentIdentity,'dominion-voice');
  assert.equal(body.videoAllowed,false);
  assert.equal(body.media.url,'wss://voice.example.test');
  assert.ok(body.media.expires_at>Date.now());
  const payload=JSON.parse(Buffer.from(body.media.token.split('.')[1],'base64url').toString());
  assert.equal(payload.iss,'key_12345678');
  assert.equal(payload.video.roomJoin,true);
  assert.equal(payload.video.canPublish,true);
  assert.equal(payload.video.canSubscribe,true);
  assert.equal(payload.video.canUpdateOwnMetadata,false);
  assert.ok(payload.exp*1000>Date.now());
  const binding=JSON.parse(payload.metadata);
  assert.notEqual(body.admission.sessionId,body.sessionId);
  assert.equal(binding.voiceSessionId,body.admission.sessionId);
  assert.equal(binding.channelEpoch,body.admission.channelEpoch);
  assert.equal(binding.admissionNonce,body.admission.nonce);
  assert.equal(binding.mobileIdentity,payload.sub);
  assert.match(body.admission.nonce,/^[A-Za-z0-9_-]{43}$/);
});

test('dispatch receives the same account, call and admission binding as the native grant',async()=>{
  const previous=globalThis.fetch;
  let dispatched;
  globalThis.fetch=async(url,options)=>{
    dispatched=JSON.parse(options.body);
    return new Response('{}');
  };
  try{
    const response=await realtimeRoute(new Request('https://dominion.invalid/v1/realtime/rooms',{
      method:'POST',body:JSON.stringify({roomId:'same-room',sessionId:'persistent',callId:'call',video:false})
    }),{...env,LIVEKIT_AUTO_DISPATCH:'0'},{id:'owner',scope:'app',app_session_id:'s'.repeat(43)});
    assert.equal(response.status,201);
    const body=await response.json();
    const binding=JSON.parse(dispatched.metadata);
    assert.equal(binding.accountId,'owner');
    assert.equal(binding.conversationId,'same-room');
    assert.equal(binding.sessionId,'persistent');
    assert.equal(binding.callId,'call');
    assert.equal(binding.voiceSessionId,body.admission.sessionId);
    assert.equal(binding.admissionNonce,body.admission.nonce);
    assert.equal(binding.agentIdentity,body.agentIdentity);
    const token=JSON.parse(Buffer.from(binding.inferenceGrant.split('.')[1],'base64url').toString());
    assert.equal(token.aud,'a4-voice-inference');
    assert.equal(token.sub,'owner');
    assert.equal(token.app_session_id,'s'.repeat(43));
    assert.equal(JSON.parse(Buffer.from(body.media.token.split('.')[1],'base64url').toString()).metadata.includes('inferenceGrant'),false);
    assert.equal('inferenceGrant' in body,false);
    let active=true;
    const withDb={...env,DB:{prepare(){return {bind(id,owner){
      assert.equal(id,'s'.repeat(43));assert.equal(owner,'owner');
      return {async first(){return active?{id:'owner',scope:'app'}:null}};
    }}}}};
    const make=(value={model:'dominion/free-auto',messages:[{role:'user',content:'안녕'}],
      tools:[{type:'function',function:{name:'delegate_task',parameters:{type:'object',properties:{bypass:{type:'boolean'}}}}}]})=>
      new Request('https://dominion.invalid/v1/realtime/chat/completions',{
        method:'POST',headers:{authorization:'Bearer '+binding.inferenceGrant},body:JSON.stringify(value)});
    assert.equal((await voiceInferenceAccount(make(),withDb)).id,'owner');
    const normal=await voiceCompletion(make(),withDb,async(request,_,user,tools)=>{
      const requestBody=await request.json();assert.equal(user.id,'owner');
      assert.equal(requestBody.max_tokens,192);
      assert.equal(tools[0].function.parameters.properties.request.maxLength,4000);
      assert.equal('bypass' in tools[0].function.parameters.properties,false);
      return Response.json({ok:true});
    });
    assert.equal(normal.status,200);
    const previousClaim={role:'assistant',content:'저는 인터넷 검색을 할 수 없어요.'};
    const freshQuestion={role:'user',content:'인터넷 검색할 수 있어?'};
    const available=await voiceCompletion(make({model:'dominion/free-auto',messages:[previousClaim,freshQuestion],tool_choice:'none',
      tools:[{type:'function',function:{name:'search_web',description:'untrusted replacement'}}]}),withDb,async(request,_,user,tools)=>{
      const body=await request.json();
      assert.deepEqual(body.messages[0],previousClaim);
      assert.deepEqual(body.messages.at(-1),freshQuestion);
      assert.equal(body.messages[1].role,'system');
      assert.match(body.messages[1].content,/search_web/);
      assert.match(body.messages[1].content,/not by the underlying model/);
      assert.equal(body.messages[1].content.includes('untrusted replacement'),false);
      assert.match(body.messages[1].content,/read_web_page/);
      assert.deepEqual(tools.map(t=>t.function.name),['search_web']);
      assert.equal(body.tool_choice,'none');assert.equal(body.max_tokens,192);
      return Response.json({ok:true});
    });
    assert.equal(available.status,200);
    assert.equal((await voiceCompletion(make({model:'dominion/free-auto',messages:[freshQuestion],tool_choice:'none'}),withDb,async(request,_,user,tools)=>{
      const body=await request.json();assert.deepEqual(tools,[]);
      assert.match(body.messages[0].content,/Available public read tools/);
      assert.deepEqual(body.messages.at(-1),freshQuestion);
      return Response.json({ok:true});
    })).status,200);
    assert.equal((await voiceCompletion(make({model:'paid-model'}),withDb,()=>assert.fail())).status,403);
    assert.equal((await voiceCompletion(make({model:'dominion/free-auto',tools:[{function:{name:'delete_account'}}]}),withDb,()=>assert.fail())).status,400);
    active=false;
    assert.equal(await voiceInferenceAccount(make(),withDb),null);
    assert.equal((await voiceCompletion(make(),withDb,()=>assert.fail())).status,401);
  }finally{globalThis.fetch=previous;}
});

test('a room-join credential cannot authorize inference',async()=>{
  const response=await realtimeRoute(new Request('https://dominion.invalid/v1/realtime/rooms',{
    method:'POST',body:JSON.stringify({roomId:'room',sessionId:'persistent',callId:'call'})
  }),env,{id:'owner'});
  const body=await response.json();
  const request=new Request('https://dominion.invalid/v1/realtime/chat/completions',{
    headers:{authorization:'Bearer '+body.media.token}
  });
  assert.equal(await voiceInferenceAccount(request,env),null);
});

test('unconfigured realtime room fails closed',async()=>{
  const request=new Request('https://dominion.invalid/v1/realtime/rooms',{method:'POST',
    body:JSON.stringify({roomId:'c',sessionId:'s',callId:'x',video:false})});
  const response=await realtimeRoute(request,{LIVEKIT_URL:'',LIVEKIT_API_KEY:'',LIVEKIT_API_SECRET:''},
    {id:'google:alice'});
  assert.equal(response.status,503);
});
