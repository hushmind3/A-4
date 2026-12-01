import test from 'node:test';
import assert from 'node:assert/strict';
import {DatabaseSync} from 'node:sqlite';
import {appAccount,startMobileSession,appStatus,renewMobileApp,disconnectApp} from './app_auth.js';
import worker,{mobileGoogleLogin} from './index.js';
import {hash} from './token_crypto.js';
import {runInNewContext} from 'node:vm';
const make=()=>{
 const db=new DatabaseSync(':memory:');
 db.exec("CREATE TABLE accounts(id TEXT PRIMARY KEY,email TEXT,credits INTEGER,created_at INTEGER);CREATE TABLE app_sessions(id TEXT PRIMARY KEY,token_hash TEXT UNIQUE,app_name TEXT,capability TEXT,ip_hash TEXT,status TEXT,created_at INTEGER,expires_at INTEGER,approved_at INTEGER,account_id TEXT);");
 const DB={prepare(q){const stmt=db.prepare(q);return {bind(...args){return {async first(){return stmt.get(...args)||null},async run(){return stmt.run(...args)}}}}}};
 return {db,env:{DB,GOOGLE_CLIENT_ID:'web-client'}};
};
const token='dapp_'+'a'.repeat(43);
async function start(env,capability='inference'){
 if(capability!=='inference'){
  const id='c'.repeat(43),issued=Math.floor(Date.now()/1000);
  await env.DB.prepare("INSERT INTO app_sessions(id,token_hash,app_name,capability,ip_hash,status,created_at,expires_at) VALUES(?,?,?,?,?,'pending',?,?)").bind(id,await hash(token),'old-device',capability,'fixture',issued,issued+600).run();
  return id;
 }
 const r=await startMobileSession(new Request('https://test/v1/auth/mobile/start',{method:'POST',body:JSON.stringify({token_hash:await hash(token)})}),env);
 assert.equal(r.status,200);return (await r.json()).id;
}
const req=(id,bearer=token)=>new Request('https://test/v1/auth/mobile/google',{method:'POST',headers:{authorization:'Bearer '+bearer},body:JSON.stringify({id,credential:'signed-test-fixture'})});
const verify=(id,overrides={})=>async()=>({aud:'web-client',nonce:id,sub:'test-google-sub',email:'test@example.invalid',email_verified:true,iat:Math.floor(Date.now()/1000),...overrides});
test('native mobile login provisions the same account and existing scoped app token; replay denied',async()=>{
 const {db,env}=make();try{
 const id=await start(env);
 assert.equal((await mobileGoogleLogin(req(id),env,verify(id))).status,200);
 const user=await appAccount(req(id),env);assert.equal(user.id,'google:test-google-sub');assert.equal(user.capability,'inference');
 assert.equal((await mobileGoogleLogin(req(id),env,verify(id))).status,409);
 assert.equal(db.prepare('SELECT count(*) n FROM accounts').get().n,1);
 }finally{db.close()}
});
test('wrong device proof, nonce and audience cannot create accounts',async()=>{
 const {db,env}=make();try{
 const id=await start(env);
 assert.equal((await mobileGoogleLogin(req(id,'dapp_'+'b'.repeat(43)),env,verify(id))).status,409);
 assert.equal((await mobileGoogleLogin(req(id),env,verify('wrong'))).status,403);
 assert.equal((await mobileGoogleLogin(req(id),env,verify(id,{aud:'wrong'}))).status,403);
 assert.equal(db.prepare('SELECT count(*) n FROM accounts').get().n,0);
 }finally{db.close()}
});
test('native login rejects unsupported capability',async()=>{
 const {db,env}=make();try{const id=await start(env,'unsupported');assert.equal((await mobileGoogleLogin(req(id),env,verify(id))).status,409)}finally{db.close()}
});

test('mobile Kakao and Naver OAuth reuse the scoped device grant, not an owner token',async t=>{
 for(const provider of ['kakao','naver']){
  const {db,env}=make();try{
   env.ALLOWED_ORIGIN='https://frontend.invalid';
   env[provider.toUpperCase()+'_CLIENT_ID']='test-client';
   env[provider.toUpperCase()+'_CLIENT_SECRET']='test-secret';
   const id=await start(env);
   const startRes=await worker.fetch(new Request('https://test/v1/auth/'+provider+'/start?app_code='+id),env,{});
   assert.equal(startRes.status,302);
   const redirect=new URL(startRes.headers.get('location'));
   const state=redirect.searchParams.get('state');
   const cookie=startRes.headers.get('set-cookie').split(';')[0];
   let calls=0;
   const mock=t.mock.method(globalThis,'fetch',async(url,opts)=>{
     calls++;
     if(calls===1){assert.match(String(url),/oauth.*token/);return Response.json({access_token:'test-access'})}
     assert.equal(opts.headers.authorization,'Bearer test-access');
     return Response.json(provider==='naver'?{response:{id:'provider-id'}}:{id:123});
   });
   try{
     const callback=state=>worker.fetch(new Request('https://test/v1/auth/'+provider+'/callback?code=test-code&state='+state,{headers:{cookie}}),env,{});
     assert.equal((await callback('b'.repeat(43))).status,403);
     assert.equal(calls,0);
     const done=await callback(state);
     assert.equal(done.status,200);assert.match(await done.text(),/로그인 완료/);
     assert.equal((await appAccount(req(id),env)).id,provider+':'+(provider==='kakao'?'123':'provider-id'));
     assert.equal((await callback(state)).status,404);
     assert.equal(calls,2);
   }finally{mock.mock.restore()}
  }finally{db.close()}
 }
});

test('mobile-only sign in fixes scope, renews active sessions, preserves account and rejects revoked credentials',async()=>{
 const {db,env}=make();try{
  const startReq=body=>new Request('https://test/v1/auth/mobile/start',{method:'POST',body:JSON.stringify(body)});
  assert.equal((await startMobileSession(startReq({token_hash:await hash(token),capability:'unsupported'}),env)).status,400);
  const started=await startMobileSession(startReq({token_hash:await hash(token)}),env);
  assert.equal(started.status,200);
  const grant=await started.json(),id=grant.id;
  assert.equal(grant.verification_uri,'https://test/mobile/sign-in?code='+id);
  assert.equal((await mobileGoogleLogin(req(id),env,verify(id))).status,200);
  const t=Math.floor(Date.now()/1000),day=86400;
  let row=db.prepare('SELECT * FROM app_sessions WHERE id=?').get(id);
  assert.ok(row.expires_at>=t+30*day-2);
  db.prepare('UPDATE app_sessions SET expires_at=? WHERE id=?').run(t+day,id);
  const renewal=await renewMobileApp(req(id),env);
  assert.equal(renewal.status,200);
  assert.ok((await renewal.json()).expires_at>=t+30*day-2);
  assert.equal((await appAccount(req(id),env)).id,'google:test-google-sub');
  db.prepare('UPDATE app_sessions SET approved_at=?,expires_at=? WHERE id=?').run(t-179*day,t+day,id);
  await renewMobileApp(req(id),env);
  row=db.prepare('SELECT * FROM app_sessions WHERE id=?').get(id);
  assert.equal(row.expires_at,t+day);
  db.prepare('UPDATE app_sessions SET expires_at=? WHERE id=?').run(t-1,id);
  assert.equal((await renewMobileApp(req(id),env)).status,401);
  assert.equal((await (await appStatus(req(id),env,true)).json()).status,'expired');
  db.prepare('UPDATE app_sessions SET expires_at=? WHERE id=?').run(t+day,id);
  await disconnectApp(req(id),env,true);
  assert.equal((await renewMobileApp(req(id),env)).status,401);
  assert.equal(await appAccount(req(id),env),null);
 }finally{db.close()}
});
test('mobile status and logout cannot access or revoke another session',async()=>{
 const {db,env}=make();try{
  const id=await start(env,'unsupported');
  assert.equal((await appStatus(req(id),env,true)).status,410);
  assert.equal((await renewMobileApp(req(id),env)).status,401);
  assert.equal((await disconnectApp(req(id),env,true)).status,410);
  assert.equal(db.prepare('SELECT status FROM app_sessions WHERE id=?').get(id).status,'pending');
  env.ALLOWED_ORIGIN='https://frontend.invalid';
  const res=await worker.fetch(new Request('https://test/mobile/sign-in?code='+id),env,{});
  assert.doesNotMatch(await res.text(),/google\.accounts\.id\.initialize/);
 }finally{db.close()}
});

test('OAuth rejects missing state cookies and unconfigured providers without issuing grants',async()=>{
 const {db,env}=make();try{
  env.ALLOWED_ORIGIN='https://frontend.invalid';
  for(const provider of ['kakao','naver','apple']){
   const path='https://test/v1/auth/'+provider;
   assert.equal((await worker.fetch(new Request(path+'/start?app_code='+'x'.repeat(43)),env,{})).status,503);
   env[provider.toUpperCase()+'_CLIENT_ID']='test-client';
   env[provider.toUpperCase()+'_CLIENT_SECRET']='test-secret';
   assert.equal((await worker.fetch(new Request(path+'/callback?state='+'x'.repeat(43)+'&code=code'),env,{})).status,403);
  }
  assert.equal(db.prepare('SELECT count(*) n FROM accounts').get().n,0);
 }finally{db.close()}
});

test('Apple code exchange verifies the real JWT signature, audience and nonce before mobile approval',async t=>{
 const {db,env}=make();try{
  Object.assign(env,{ALLOWED_ORIGIN:'https://frontend.invalid',APPLE_CLIENT_ID:'test.apple.service',APPLE_CLIENT_SECRET:'test-secret'});
  const id=await start(env);
  const base='https://test/v1/auth/apple';
  assert.equal((await worker.fetch(new Request(base+'/start'),env,{})).status,400);
  const started=await worker.fetch(new Request(base+'/start?app_code='+id),env,{});
  assert.equal(started.status,302);
  const redirect=new URL(started.headers.get('location')),state=redirect.searchParams.get('state');
  assert.equal(redirect.origin,'https://appleid.apple.com');
  assert.equal(redirect.searchParams.get('nonce'),state);
  assert.equal(redirect.searchParams.get('response_mode'),'query');
  assert.equal(redirect.searchParams.has('scope'),false);
  const cookie=started.headers.get('set-cookie').split(';')[0];
  const keys=await crypto.subtle.generateKey({name:'RSASSA-PKCS1-v1_5',modulusLength:2048,publicExponent:new Uint8Array([1,0,1]),hash:'SHA-256'},true,['sign','verify']);
  const jwk={...await crypto.subtle.exportKey('jwk',keys.publicKey),kid:'test-key',alg:'RS256',use:'sig'};
  const encode=o=>Buffer.from(JSON.stringify(o)).toString('base64url');
  async function jwt(overrides={}){
   const n=Math.floor(Date.now()/1000);
   const input=encode({alg:'RS256',kid:'test-key'})+'.'+encode({iss:'https://appleid.apple.com',aud:env.APPLE_CLIENT_ID,nonce:state,sub:'apple-user',iat:n,exp:n+300,...overrides});
   return input+'.'+Buffer.from(await crypto.subtle.sign('RSASSA-PKCS1-v1_5',keys.privateKey,new TextEncoder().encode(input))).toString('base64url');
  }
  let signed=await jwt({nonce:'wrong'}),calls=0;
  t.mock.method(globalThis,'fetch',async(url,opts)=>{
   calls++;
   if(String(url).endsWith('/auth/token')){
    assert.equal(opts.body.get('redirect_uri'),base+'/callback');
    assert.equal(opts.body.get('client_secret'),'test-secret');
    return Response.json({id_token:signed});
   }
   assert.equal(String(url),'https://appleid.apple.com/auth/keys');
   return Response.json({keys:[jwk]});
  });
  const callback=()=>worker.fetch(new Request(base+'/callback?code=auth-code&state='+state,{headers:{cookie}}),env,{});
  assert.equal((await callback()).status,401);
  assert.equal(db.prepare('SELECT count(*) n FROM accounts').get().n,0);
  signed=await jwt({aud:'wrong'});
  assert.equal((await callback()).status,401);
  signed=await jwt({exp:1});
  assert.equal((await callback()).status,401);
  signed=(await jwt()).slice(0,-8)+'AAAAAAAA';
  assert.equal((await callback()).status,401);
  signed=await jwt();
  const approved=await callback();
  assert.equal(approved.status,200);
  assert.match(await approved.text(),/로그인 완료/);
  assert.equal((await appAccount(req(id),env)).id,'apple:apple-user');
  const before=calls;
  assert.equal((await callback()).status,404);
  assert.equal(calls,before);
 }finally{db.close()}
});

test('Google selection completes once and returns to the app only after server approval',async()=>{
 const {db,env}=make();try{
  env.ALLOWED_ORIGIN='https://frontend.invalid';
  const id=await start(env);
  const page=await worker.fetch(new Request('https://test/mobile/sign-in?code='+id),env,{});
  const html=await page.text();
  assert.doesNotMatch(html,/DOMINION Cloud|id="approve"/);
  const script=[...html.matchAll(/<script\b[^>]*>([\s\S]*?)<\/script>/g)].map(x=>x[1]).find(Boolean);
  const elements=Object.fromEntries(['status','google','return'].map(x=>[x,{hidden:x==='return',textContent:''}]));
  let config,prompts=0,posts=0,fail=false;
  const returned=[];
  runInNewContext(script,{
   document:{getElementById:id=>elements[id]},
   location:{replace:url=>returned.push(url)},
   window:{google:true},
   google:{accounts:{id:{initialize:c=>{config=c},renderButton(){},prompt(){prompts++}}}},
   fetch:async(url,options)=>{
    assert.equal(url,'/v1/auth/mobile/browser/complete');
    assert.deepEqual(JSON.parse(options.body),{id,credential:'google-signed-token'});
    assert.equal(returned.length,0);posts++;return {ok:!fail};
   }
  });
  assert.equal(config.nonce,id);assert.equal(prompts,1);
  fail=true;await config.callback({credential:'google-signed-token'});
  assert.equal(returned.length,0);assert.equal(elements.google.hidden,false);
  fail=false;await config.callback({credential:'google-signed-token'});
  await config.callback({credential:'google-signed-token'});
  assert.equal(posts,2);
  assert.deepEqual(returned,['intent://auth/complete#Intent;scheme=dominion;package=com.dominion.mobile;end']);
  assert.equal(elements.return.hidden,false);
 }finally{db.close()}
});
