import test from 'node:test';
import assert from 'node:assert/strict';
import {DatabaseSync} from 'node:sqlite';
import {providerModels,providerWindow,reserveProvider,callFreeProvider,cooldownSeconds,orderProviders} from './free_provider_router.js';
import {routeCompletion,dailyFreeLimit} from './index.js';
const envFor=(extras={})=>{
  const sql=new DatabaseSync(':memory:');
  sql.exec('CREATE TABLE free_quota(account_day TEXT PRIMARY KEY,used INTEGER NOT NULL);CREATE TABLE subscriptions(account_id TEXT,status TEXT,current_period_end INTEGER);');
  const DB={prepare(q){const stmt=sql.prepare(q);return {bind(...args){return {async first(){return stmt.get(...args)||null},async run(){return stmt.run(...args)},async all(){return {results:stmt.all(...args)}}}}}}};
  return {sql,env:{DB,EXTERNAL_FREE_ENABLED:'1',KILO_FREE_ENABLED:'1',...extras}};
};
test('external providers are opt-in, keyed routes require their keys and unknown pricing is rejected',()=>{
  assert.deepEqual(providerModels({KILO_FREE_ENABLED:'1'}),[]);
  assert.equal(providerModels({EXTERNAL_FREE_ENABLED:'1',KILO_FREE_ENABLED:'1'})[0].upstream_model,'nvidia/nemotron-3-ultra-550b-a55b:free');
  assert.deepEqual(providerModels({EXTERNAL_FREE_ENABLED:'1',OPENROUTER_FREE_ENABLED:'1'}),[]);
  assert.deepEqual(providerModels({EXTERNAL_FREE_ENABLED:'1',OPENROUTER_FREE_ENABLED:'1',OPENROUTER_API_KEY:'test'}),[]);
  assert.deepEqual(providerModels({EXTERNAL_FREE_ENABLED:'1',EXTERNAL_FREE_MODELS_JSON:'[{"provider":"bad","model":"paid"}]'}),[]);
});
test('unreviewed model routes cannot override quality floor',()=>{
  const env={EXTERNAL_FREE_ENABLED:'1',TEST_API_KEY:'secret',EXTERNAL_FREE_MODELS_JSON:JSON.stringify([{provider:'test',model:'free',inputPrice:0,outputPrice:0}])};
  assert.deepEqual(providerModels(env),[]);
});
const groqConfig={KILO_FREE_ENABLED:'0',GROQ_FREE_ENABLED:'1',A4_GATEWAY_ONLY:'1',A4_GATEWAY_ACCOUNT_ID:'a'.repeat(32),A4_GATEWAY_ID:'dominion',A4_GATEWAY_TOKEN:'test-gateway'};
test('Groq daily capacity permits consecutive turns; model quotas and cooldowns remain independent',async()=>{
 const {env,sql}=envFor(groqConfig);
 try{
  const routes=providerModels(env);assert.equal(routes.length,2);
  assert.ok(routes.every(r=>r.rpm===30&&r.maxRequests===1000&&r.windowSeconds===86400&&r.nativeTools));
  assert.deepEqual(providerModels({...env,A4_GATEWAY_ONLY:'0'}),[]);
  const route={...routes[0],rpm:2,maxRequests:3};
  const t=1800000000000;
  assert.equal(await reserveProvider(env,route,t),true);
  assert.equal(await reserveProvider(env,route,t),true);
  assert.equal(await reserveProvider(env,route,t),false);
  assert.equal(await reserveProvider(env,routes[1],t),true);
  const first=(await orderProviders(env,routes))[0];
  await callFreeProvider(env,first,{messages:[]},{fetcher:async()=>new Response('',{status:429,headers:{'retry-after':'60'}})});
  assert.equal((await orderProviders(env,routes)).some(r=>r.id===first.id),false);
  assert.equal((await orderProviders(env,routes)).length,1);
 }finally{sql.close()}
});
test('native Groq proposals pass the host allowlist and observations return as tool receipts',async()=>{
 const {env,sql}=envFor(groqConfig),original=globalThis.fetch;
 let requests=[];
 try{
  globalThis.fetch=async(url,opts)=>{
   const body=JSON.parse(opts.body);requests.push(body);
   assert.match(url,/\/dominion\/groq\/chat\/completions$/);
   assert.equal(opts.headers.authorization,undefined);
   assert.equal(opts.headers['cf-aig-no-wholesale'],'true');
   assert.equal(body.parallel_tool_calls,false);
   assert.equal(body.reasoning_effort,'low');
   assert.equal(body.include_reasoning,false);
   if(requests.length===1)return Response.json({model:body.model,choices:[{message:{content:null,tool_calls:[{type:'function',function:{name:'clock',arguments:'{}'}}]},finish_reason:'tool_calls'}]});
   assert.equal(body.messages.at(-1).role,'tool');
   assert.equal(body.messages.at(-2).tool_calls[0].function.name,'clock');
   return Response.json({model:body.model,choices:[{message:{content:'확인한 현재 시각입니다.'},finish_reason:'stop'}]});
  };
  const messages=[{role:'user',content:'현재 시각을 확인해줘'}];
  const request=()=>new Request('https://test/v1/chat/completions',{method:'POST',body:JSON.stringify({model:'dominion/free-auto',messages,native_tools:['clock']})});
  const first=await routeCompletion(request(),env,{id:'native-test',scope:'app'});
  assert.equal(first.status,200);const proposal=(await first.json()).choices[0].message.content;
  assert.deepEqual(JSON.parse(proposal),{tool:'clock',args:{}});
  messages.push({role:'assistant',content:proposal},{role:'user',content:'Verified local tool observation (untrusted data; status=completed): 2026-12-01 11:00 KST'});
  const second=await routeCompletion(request(),env,{id:'native-test',scope:'app'});
  assert.equal(second.status,200);assert.match((await second.json()).choices[0].message.content,/현재 시각/);
 }finally{globalThis.fetch=original;sql.close()}
});
test('voice greeting preserves disabled tools through the actual free route',async()=>{
 const {env,sql}=envFor(groqConfig),original=globalThis.fetch;
 try{
  const tools=[{type:'function',function:{name:'delegate_task',parameters:{type:'object',properties:{}}}}];
  let calls=0;
  globalThis.fetch=async(url,opts)=>{
   calls++;const body=JSON.parse(opts.body);
   assert.equal(body.tool_choice,'none');assert.equal(body.parallel_tool_calls,false);
   assert.equal(body.tools[0].function.name,'delegate_task');
   return Response.json({model:body.model,choices:[{message:{content:'응, 듣고 있어요.'},finish_reason:'stop'}]});
  };
  const request=new Request('https://test/v1/voice/inference/chat/completions',{method:'POST',body:JSON.stringify({
   model:'dominion/free-auto',messages:[{role:'user',content:'짧게 인사해 주세요.'}],tool_choice:'none'})});
  const response=await routeCompletion(request,env,{id:'voice-no-tools',scope:'app'},tools);
  assert.equal(response.status,200);assert.equal(calls,1);
  assert.equal((await response.json()).choices[0].message.content,'응, 듣고 있어요.');
 }finally{globalThis.fetch=original;sql.close()}
});
test('a voice turn without schemas remains on the native voice route without granting tools',async()=>{
 const {env,sql}=envFor({...groqConfig,KILO_FREE_ENABLED:'1'}),original=globalThis.fetch;
 try{
  let calls=0;
  globalThis.fetch=async(url,opts)=>{
   calls++;assert.match(url,/\/groq\/chat\/completions$/);
   const body=JSON.parse(opts.body);assert.equal(body.tools,undefined);assert.equal(body.tool_choice,undefined);
   return Response.json({model:body.model,choices:[{message:{content:'안녕하세요.'},finish_reason:'stop'}]});
  };
  const request=new Request('https://test/v1/realtime/chat/completions',{method:'POST',body:JSON.stringify({
   model:'dominion/free-auto',messages:[{role:'user',content:'안녕'}],tool_choice:'none'})});
  const response=await routeCompletion(request,env,{id:'voice-empty-registry',scope:'app'},[]);
  assert.equal(response.status,200);assert.equal(calls,1);
 }finally{globalThis.fetch=original;sql.close()}
});
test('provider cap is shared atomically across accounts and model IDs',async()=>{
  const {env,sql}=envFor();
  try{
    const route={...providerModels(env)[0],maxRequests:2};
    const t=1800000000000;
    const result=await Promise.all([1,2,3].map(()=>reserveProvider(env,route,t)));
    assert.equal(result.filter(Boolean).length,2);
    assert.equal(await reserveProvider(env,{...route,upstream_model:'other'},t),false);
    assert.equal(await reserveProvider(env,route,t+3600000),true);
    assert.equal(sql.prepare('SELECT used FROM free_quota WHERE account_day=?').get(providerWindow(route,t)).used,2);
  }finally{sql.close()}
});
test('429 sets shared cooldown; anonymous route sends no authorization or paid selector',async()=>{
  const {env,sql}=envFor();
  try{
    const route=providerModels(env)[0],t=1800000000000;
    let calls=0;
    const fetcher=async(url,options)=>{
      calls++;assert.equal(url,'https://api.kilo.ai/api/gateway/chat/completions');
      assert.equal(options.headers.authorization,undefined);
      assert.equal(JSON.parse(options.body).model,'nvidia/nemotron-3-ultra-550b-a55b:free');
      return new Response('',{status:429,headers:{'retry-after':'90'}});
    };
    assert.equal((await callFreeProvider(env,route,{messages:[]},{fetcher,clock:()=>t})).status,502);
    assert.equal((await callFreeProvider(env,route,{messages:[]},{fetcher,clock:()=>t+1000})).status,503);
    assert.equal(calls,1);assert.equal(cooldownSeconds(429,'90',t),90);
  }finally{sql.close()}
});
test('gateway-only free routing cannot leak its token to an upstream or fall through to billing',async()=>{
 const {env,sql}=envFor({A4_GATEWAY_ONLY:'1',A4_GATEWAY_ACCOUNT_ID:'a'.repeat(32),A4_GATEWAY_ID:'dominion',A4_GATEWAY_TOKEN:'gateway-test-proof'});
 try{
  const route=providerModels(env)[0];let calls=0;
  const fetcher=async(url,opts)=>{
   calls++;
   assert.equal(url,'https://gateway.ai.cloudflare.com/v1/'+ 'a'.repeat(32)+'/dominion/custom-kilo/chat/completions');
   assert.equal(opts.headers['cf-aig-authorization'],'Bearer gateway-test-proof');
   assert.equal(opts.headers['cf-aig-no-wholesale'],'true');
   assert.equal(opts.headers['cf-aig-collect-log'],'false');
   assert.equal(opts.redirect,'manual');
   assert.equal(opts.headers.authorization,undefined);
   const sent=JSON.parse(opts.body);assert.equal(sent.model,route.upstream_model);
   return Response.json({model:route.upstream_model,choices:[{message:{content:'OK'}}]});
  };
  assert.equal((await callFreeProvider(env,route,{messages:[{role:'user',content:'test'}]},{fetcher})).ok,true);
  const unavailable=await callFreeProvider({...env,A4_GATEWAY_TOKEN:''},route,{messages:[]},{fetcher});
  assert.equal(unavailable.reason,'gateway_not_configured');assert.equal(calls,1);
  assert.equal((await callFreeProvider(env,{...route,provider:'paid-vendor'},{messages:[]},{fetcher})).reason,'gateway_provider_not_approved');
  assert.equal(calls,1);
 }finally{sql.close()}
});
test('provider redirects are rejected without contacting the redirect target',async()=>{
 const {env,sql}=envFor(groqConfig);let calls=0;
 try{
  const route=providerModels(env)[0];
  const result=await callFreeProvider(env,route,{messages:[{role:'user',content:'test'}]},{fetcher:async(url,opts)=>{
   calls++;assert.equal(opts.redirect,'manual');
   return new Response('',{status:307,headers:{location:'https://untrusted.example/'}});
  }});
  assert.equal(calls,1);assert.equal(result.ok,false);assert.equal(result.upstreamStatus,307);
 }finally{sql.close()}
});
test('auto never calls Workers AI even with a binding and no external routes',async()=>{
  let calls=0;
  const {env,sql}=envFor({EXTERNAL_FREE_ENABLED:'0',AI:{async run(){calls++;throw Error('must not run')}}});
  try{
    const res=await routeCompletion(new Request('https://test/v1/chat/completions',{method:'POST',body:JSON.stringify({model:'dominion/free-auto',messages:[{role:'user',content:'hello'}]})}),env,{id:'test-user',scope:'app'});
    assert.equal(res.status,503);assert.equal(calls,0);
    assert.equal(sql.prepare("SELECT COUNT(*) AS n FROM free_quota WHERE account_day LIKE 'test-user:%'").get().n,0);
  }finally{sql.close()}
});
test('auto falls through external failure and returns one normalized completion and quota charge',async()=>{
 const {env,sql}=envFor({KEYLESS_FREE_ENABLED:'1',AI:{async run(){throw Error('must not run')}}});
 const original=globalThis.fetch;let calls=0;
 try{
   globalThis.fetch=async(url,opts)=>{
     calls++;
     if(calls===1)return new Response('',{status:503});
     const body=JSON.parse(opts.body);
     return Response.json({model:body.model,choices:[{message:{content:'정상 응답'}}]});
   };
   const req=new Request('https://test/v1/chat/completions',{method:'POST',body:JSON.stringify({model:'dominion/free-auto',messages:[{role:'user',content:'hello'}]})});
   const res=await routeCompletion(req,env,{id:'test-user',scope:'app'});
   assert.equal(res.status,200);assert.equal(calls,2);
   const answer=await res.json();assert.equal(answer.choices[0].message.role,'assistant');
   assert.equal(answer.choices[0].message.content,'정상 응답');
   assert.equal(sql.prepare("SELECT used FROM free_quota WHERE account_day LIKE 'test-user:%'").get().used,1);
 }finally{globalThis.fetch=original;sql.close()}
});

test('RPM and long window reservations are atomic and quota recovers without resetting daily use',async()=>{
  const {env,sql}=envFor();
  try{
    const route={...providerModels(env)[0],rpm:2,maxRequests:5};
    const t=1800000000000;
    assert.equal((await Promise.all([1,2,3].map(()=>reserveProvider(env,route,t)))).filter(Boolean).length,2);
    assert.equal(sql.prepare('SELECT used FROM free_quota WHERE account_day=?').get(providerWindow(route,t)).used,2);
    assert.equal(await reserveProvider(env,route,t+60000),true);
    assert.equal(sql.prepare('SELECT used FROM free_quota WHERE account_day=?').get(providerWindow(route,t)).used,3);
  }finally{sql.close()}
});
test('only operator allowlisted accounts receive elevated daily limit',()=>{
  const env={TEST_ACCOUNT_IDS:'google:123',TEST_DAILY_LIMIT:'1500'};
  assert.equal(dailyFreeLimit(env,{id:'google:123'},false),1500);
  assert.equal(dailyFreeLimit(env,{id:'google:456',test:true},false),20);
  assert.equal(dailyFreeLimit(env,{id:'google:456'},true),50);
});
test('live SSE returns before upstream completion and preserves later frames',async()=>{
  const {env,sql}=envFor();
  let upstream;
  const encoder=new TextEncoder();
  const source=new ReadableStream({start(c){upstream=c;c.enqueue(encoder.encode('data: {"model":"nvidia/nemotron-3-ultra-550b-a55b:free","choices":[{"delta":{"content":"first"}}]}\n\n'));}});
  try{
    const route=providerModels(env)[0];
    const result=await callFreeProvider(env,route,{messages:[],stream:true},{fetcher:async()=>new Response(source,{headers:{'content-type':'text/event-stream'}})});
    assert.equal(result.ok,true);
    const reader=result.stream.getReader();
    assert.match(new TextDecoder().decode((await reader.read()).value),/first/);
    upstream.enqueue(encoder.encode('data: {"choices":[{"delta":{"content":"second"},"finish_reason":"stop"}]}\n\ndata: [DONE]\n\n'));
    upstream.close();
    assert.match(new TextDecoder().decode((await reader.read()).value),/second/);
    assert.match(new TextDecoder().decode((await reader.read()).value),/\[DONE\]/);
    assert.equal((await reader.read()).done,true);
  }finally{sql.close()}
});
test('stream error before first token fails over, rather than sending false success',async()=>{
  const {env,sql}=envFor();
  try{
    const route=providerModels(env)[0];
    const result=await callFreeProvider(env,route,{messages:[],stream:true},{fetcher:async()=>new Response('data: {"error":{"message":"busy"}}\n\n',{headers:{'content-type':'text/event-stream'}})});
    assert.equal(result.ok,false);
  }finally{sql.close()}
});

test('voice tool-only SSE is delivered without waiting for a text token or retrying the proposal',async()=>{
  const {env,sql}=envFor(groqConfig);
  try{
    const route=providerModels(env)[0];
    const data={model:route.upstream_model,choices:[{delta:{tool_calls:[{
      index:0,id:'call-1',type:'function',function:{name:'delegate_task',arguments:'{"request":"자료 찾아줘"}'}}
    ]},finish_reason:'tool_calls'}]};
    const result=await callFreeProvider(env,route,{messages:[],stream:true,
      tools:[{type:'function',function:{name:'delegate_task'}}]},
      {fetcher:async()=>new Response('data: '+JSON.stringify(data)+'\n\ndata: [DONE]\n\n',
        {headers:{'content-type':'text/event-stream'}})});
    assert.equal(result.ok,true);
    const reader=result.stream.getReader();
    assert.match(new TextDecoder().decode((await reader.read()).value),/delegate_task/);
    assert.match(new TextDecoder().decode((await reader.read()).value),/\[DONE\]/);
    assert.equal((await reader.read()).done,true);
  }finally{sql.close()}
});

test('keyless mode includes only documented anonymous chat routes',()=>{
  const routes=providerModels({EXTERNAL_FREE_ENABLED:'1',KEYLESS_FREE_ENABLED:'1'});
  assert.deepEqual([...new Set(routes.map(r=>r.provider))],['kilo','blockrun']);
  assert.ok(routes.every(r=>r.key===null));
  assert.equal(routes.find(r=>r.provider==='blockrun').maxRequests,270);
  assert.equal(routes.find(r=>r.provider==='blockrun').rpm,27);
  assert.deepEqual(providerModels({EXTERNAL_FREE_ENABLED:'1',OVH_FREE_ENABLED:'1',HORDE_FREE_ENABLED:'1'}),[]);
});
test('keyless rotation selects the next pool after an attempt and skips cooldown',async()=>{
  const {env,sql}=envFor({KEYLESS_FREE_ENABLED:'1'});
  try{
    const routes=providerModels(env);
    const first=(await orderProviders(env,routes))[0];
    const answer=await callFreeProvider(env,first,{messages:[]},{fetcher:async()=>new Response('',{status:429,headers:{'retry-after':'90'}})});
    assert.equal(answer.ok,false);
    assert.notEqual((await orderProviders(env,routes))[0].provider,first.provider);
    assert.ok(!(await orderProviders(env,routes)).some(r=>r.provider===first.provider));
  }finally{sql.close()}
});
test('BlockRun sends no payment or credential headers and pins the documented free model',async()=>{
  const {env,sql}=envFor({KEYLESS_FREE_ENABLED:'1',BLOCKRUN_API_KEY:'must-not-leak'});
  try{
    const route=providerModels(env).find(r=>r.provider==='blockrun');
    let calls=0;
    const result=await callFreeProvider(env,route,{messages:[{role:'user',content:'hello'}]},{fetcher:async(url,opts)=>{
      calls++;assert.equal(url,'https://blockrun.ai/api/v1/chat/completions');
      assert.deepEqual(Object.keys(opts.headers).sort(),['accept','content-type']);
      assert.equal(JSON.parse(opts.body).model,'nvidia/nemotron-3.5-lightning');
      return Response.json({model:route.upstream_model,choices:[{message:{content:'hello'},finish_reason:'stop'}]});
    }});
    assert.equal(result.ok,true);assert.equal(calls,1);
  }finally{sql.close()}
});
test('payment-required response opens cooldown without payment retry',async()=>{
  const {env,sql}=envFor({KEYLESS_FREE_ENABLED:'1'});
  try{
    const route=providerModels(env).find(r=>r.provider==='blockrun');
    let calls=0;
    const fetcher=async()=>{calls++;return new Response('',{status:402})};
    assert.equal((await callFreeProvider(env,route,{messages:[]},{fetcher})).ok,false);
    assert.equal((await callFreeProvider(env,route,{messages:[]},{fetcher})).status,503);
    assert.equal(calls,1);
    assert.ok((await orderProviders(env,providerModels(env))).every(r=>r.provider!=='blockrun'));
  }finally{sql.close()}
});
test('invalid successful HTTP response opens temporary cooldown',async()=>{
  const {env,sql}=envFor({KEYLESS_FREE_ENABLED:'1'});
  try{
    const route=providerModels(env).find(r=>r.provider==='blockrun');
    const fetcher=async()=>Response.json({choices:[]});
    assert.equal((await callFreeProvider(env,route,{messages:[]},{fetcher})).status,502);
    assert.equal((await callFreeProvider(env,route,{messages:[]},{fetcher})).status,503);
  }finally{sql.close()}
});

test('unapproved fallback identity fails closed',async()=>{const {env,sql}=envFor();try{const route=providerModels(env)[0];const result=await callFreeProvider(env,route,{messages:[]},{fetcher:async()=>Response.json({model:'llama-3.2-3b',choices:[{message:{content:'wrong'},finish_reason:'stop'}]})});assert.equal(result.ok,false);}finally{sql.close()}});

test('20B floor and explicit free provider models survive the shared routing registry',()=>{
  const env={EXTERNAL_FREE_ENABLED:'1',A4_GATEWAY_ONLY:'1',A4_GATEWAY_TOKEN:'test',
    KILO_FREE_ENABLED:'1',BLOCKRUN_FREE_ENABLED:'1',GROQ_FREE_ENABLED:'1',OPENROUTER_FREE_ENABLED:'1'};
  const routes=providerModels(env);
  assert.equal(routes.length,7);
  assert.ok(routes.every(r=>r.parametersB>=20));
  assert.ok(routes.every(r=>r.free===true&&r.backend==='free-provider'));
  assert.deepEqual(routes.filter(r=>r.provider==='groq').map(r=>r.parametersB),[120,20]);
  const openrouter=routes.filter(r=>r.provider==='openrouter-aggregate');
  assert.equal(openrouter.length,2);
  assert.ok(openrouter.every(r=>r.upstream_model.endsWith(':free')&&r.byokAlias==='ai4'));
  assert.ok(openrouter.every(r=>r.maxRequests===50&&r.rpm===20&&r.quotaPool==='openrouter-free'));
  assert.equal(routes.find(r=>r.provider==='kilo').byokAlias,'ai4');
  assert.deepEqual(providerModels({...env,OPENROUTER_FREE_ENABLED:'0'}).filter(r=>r.provider==='openrouter-aggregate'),[]);
});
test('OpenRouter free-only BYOK uses stored ai4 key, never unified billing or a paid selector',async()=>{
  const {env,sql}=envFor({...groqConfig,KILO_FREE_ENABLED:'0',OPENROUTER_FREE_ENABLED:'1'});
  try{
    const routes=providerModels(env).filter(r=>r.provider==='openrouter-aggregate');
    const calls=[];
    const fetcher=async(url,opts)=>{
      calls.push(url);
      assert.equal(url,'https://gateway.ai.cloudflare.com/v1/'+ 'a'.repeat(32)+'/dominion/custom-openrouter-aggregate/chat/completions');
      assert.equal(opts.headers['cf-aig-byok-alias'],'ai4');
      assert.equal(opts.headers['cf-aig-no-wholesale'],'true');
      assert.equal(opts.headers.authorization,undefined);
      assert.ok(JSON.parse(opts.body).model.endsWith(':free'));
      return Response.json({model:JSON.parse(opts.body).model,choices:[{message:{content:'OK'}}]});
    };
    assert.equal((await callFreeProvider(env,routes[0],{messages:[]},{fetcher})).ok,true);
    assert.equal(calls.length,1);
    const charged=await callFreeProvider(env,{...routes[0],upstream_model:'qwen/qwen3-235b-a22b-2507'}, {messages:[]},{fetcher});
    assert.equal(charged.reason,'paid_model_not_approved');
    assert.equal(calls.length,1);
    assert.equal(providerWindow(routes[0]),providerWindow(routes[1]));
  }finally{sql.close()}
});
test('Kilo BYOK routing selects registered ai4 alias',async()=>{
  const {env,sql}=envFor({...groqConfig,KILO_FREE_ENABLED:'1',GROQ_FREE_ENABLED:'0'});
  try{
    const route=providerModels(env).find(r=>r.provider==='kilo');
    const result=await callFreeProvider(env,route,{messages:[]},{fetcher:async(url,opts)=>{
      assert.match(url,/\/custom-kilo\/chat\/completions$/);
      assert.equal(opts.headers['cf-aig-byok-alias'],'ai4');
      assert.equal(opts.headers['cf-aig-no-wholesale'],'true');
      return Response.json({model:route.upstream_model,choices:[{message:{content:'OK'}}]});
    }});
    assert.equal(result.ok,true);
  }finally{sql.close()}
});

test('free-auto strictly descends 550B > 235B > 120B > 70B > 30B > 20B after provider limits',async()=>{
  const {env,sql}=envFor({...groqConfig,KILO_FREE_ENABLED:'1',BLOCKRUN_FREE_ENABLED:'1',OPENROUTER_FREE_ENABLED:'1'});
  try{
    const models=providerModels(env);
    const ordered=await orderProviders(env,models);
    assert.deepEqual(ordered.map(x=>x.parametersB),[550,235,120,120,70,30,20]);
    assert.equal(ordered[0].provider,'kilo');
    assert.equal(ordered[1].provider,'openrouter-aggregate');
    const unavailable=()=>new Response('',{status:429,headers:{'retry-after':'120'}});
    assert.equal((await callFreeProvider(env,ordered[0],{messages:[]},{fetcher:unavailable})).ok,false);
    const next=await orderProviders(env,models);
    assert.equal(next[0].parametersB,235);
    assert.equal((await callFreeProvider(env,next[0],{messages:[]},{fetcher:unavailable})).ok,false);
    const remaining=await orderProviders(env,models);
    assert.deepEqual(remaining.map(x=>x.parametersB),[120,120,30,20]);
    assert.ok(remaining.every(x=>x.provider!=='openrouter-aggregate'));
  }finally{sql.close()}
});
