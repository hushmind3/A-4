import test from 'node:test';
import assert from 'node:assert/strict';
import {DatabaseSync} from 'node:sqlite';
import {readFileSync} from 'node:fs';
import {dictationRoute,dictationEvents} from './dictation.js';
import {serviceConnectionRoute} from './service_connections.js';
import {nativeUiRoute} from './native_ui_screens.js';

function fixture(t){
  const sqlite=new DatabaseSync(':memory:');t.after(()=>sqlite.close());
  sqlite.exec("CREATE TABLE accounts(id TEXT PRIMARY KEY);CREATE TABLE app_sessions(id TEXT PRIMARY KEY,account_id TEXT,app_name TEXT,capability TEXT,status TEXT,expires_at INTEGER);CREATE TABLE free_quota(account_day TEXT PRIMARY KEY,used INTEGER NOT NULL);");
  for(const migration of ['0013_dictation_sessions.sql','0014_service_connections.sql'])
    sqlite.exec(readFileSync(new URL('./migrations/'+migration,import.meta.url),'utf8'));
  const expires=Math.floor(Date.now()/1000)+3600;
  for(const owner of ['alice','bob']){
    sqlite.prepare('INSERT INTO accounts VALUES(?)').run(owner);
    sqlite.prepare('INSERT INTO app_sessions VALUES(?,?,?,?,?,?)').run(owner+'-session',owner,'DOMINION Mobile','inference','approved',expires);
  }
  const DB={prepare(sql){
    const statement=sqlite.prepare(sql);let args=[];
    const result={bind(...values){args=values;return result},async first(){return statement.get(...args)||null},
      async all(){return {results:statement.all(...args)}},async run(){return statement.run(...args)}};
    return result;
  },async batch(statements){sqlite.exec('BEGIN');try{const result=[];for(const statement of statements)result.push(await statement.run());sqlite.exec('COMMIT');return result}catch(error){sqlite.exec('ROLLBACK');throw error}}};
  const env={DB,GOOGLE_CLIENT_ID:'123-app.apps.googleusercontent.com',GOOGLE_CLIENT_SECRET:'server-secret',
    AGENT_ENCRYPTION_KEY:btoa('k'.repeat(32))};
  const user=owner=>({id:owner,scope:'app',capability:'inference',app_session_id:owner+'-session'});
  const request=(path,body,method='POST')=>new Request('https://app.example'+path,{method,body:body==null?undefined:JSON.stringify(body)});
  return {sqlite,env,user,request};
}
test('dictation grant and end report stay bound to one mobile account',async t=>{
  const {sqlite,env,user,request}=fixture(t),path='/v1/voice/dictation/sessions';
  const response=await dictationRoute(request(path,{language_hint:'ko',native_available:true}),env,user('alice'),path);
  assert.equal(response.status,201);const grant=await response.json();
  assert.equal(grant.provider,'native');assert.equal(grant.connection,null);assert.equal(grant.max_seconds,20);
  const stored=sqlite.prepare('SELECT * FROM dictation_sessions').get();
  assert.notEqual(stored.token_hash,grant.session_token);assert.equal(stored.account_id,'alice');
  const end=path+'/'+grant.session_id,body={session_token:grant.session_token,stream_seconds:2,outcome:'completed'};
  assert.equal((await dictationRoute(request(end,body,'PUT'),env,user('bob'),end)).status,403);
  assert.equal((await dictationRoute(request(end,body,'PUT'),env,user('alice'),end)).status,200);
  await dictationRoute(request(end,{...body,outcome:'failed'},'PUT'),env,user('alice'),end);
  assert.equal(sqlite.prepare('SELECT outcome FROM dictation_sessions').get().outcome,'completed');
});
test('provider transcript normalization keeps Korean token boundaries and rejects errors',()=>{
  const rows=dictationEvents('soniox',{tokens:[{text:'안',is_final:true},{text:'녕',is_final:true},{text:'하세요',is_final:false}],
    final_audio_proc_ms:400,total_audio_proc_ms:800});
  assert.equal(rows[0].text,'안녕');assert.equal(rows[0].is_final,true);assert.equal(rows[0].end_seconds,0.4);
  assert.equal(rows[1].text,'하세요');assert.equal(rows[1].is_final,false);
  assert.deepEqual(dictationEvents('livekit',{type:'error',code:503}),[{type:'error',retryable:true}]);
  assert.deepEqual(dictationEvents('deepgram',{type:'Results',start:1,duration:2,is_final:true,channel:{alternatives:[{transcript:'실제 결과'}]}}),
    [{type:'transcript',text:'실제 결과',is_final:true,end_seconds:3}]);
});
test('connection code cannot be redeemed by a different app account and credentials remain sealed',async t=>{
  const {sqlite,env,user,request}=fixture(t),start='/v1/connections/google/requests';
  const grant=await (await serviceConnectionRoute(request(start,{service:'gmail'}),env,user('alice'),start)).json();
  const path=start+'/'+grant.id,previous=globalThis.fetch;let exchanges=0;
  globalThis.fetch=async()=>{exchanges++;return Response.json({id_token:'signed-id',access_token:'private-access',refresh_token:'private-refresh',expires_in:3600,scope:'openid email https://www.googleapis.com/auth/gmail.readonly'})};
  t.after(()=>{globalThis.fetch=previous});
  const verify=async token=>{assert.equal(token,'signed-id');return {sub:'google-subject',email:'owner@example.test'}};
  assert.equal((await serviceConnectionRoute(request(path,{code:'single-use-code'}),env,user('bob'),path,verify)).status,409);
  assert.equal(exchanges,0);
  assert.equal((await serviceConnectionRoute(request(path,{code:'single-use-code'}),env,user('alice'),path,verify)).status,200);
  assert.equal(exchanges,1);
  const record=sqlite.prepare('SELECT * FROM service_connections').get();
  assert.equal(record.credential_enc.includes('private-access'),false);assert.equal(record.credential_enc.includes('private-refresh'),false);
  const list=await serviceConnectionRoute(request('/v1/connections',null,'GET'),env,user('alice'),'/v1/connections');
  const visible=await list.text();assert.equal(visible.includes('private-'),false);assert.equal(visible.includes('credential_enc'),false);
  const again=await (await serviceConnectionRoute(request(start,{service:'gmail'}),env,user('alice'),start)).json();
  assert.equal(again.status,'connected');assert.equal(exchanges,1);
});
test('logout during code exchange cannot save a new connection',async t=>{
  const {sqlite,env,user,request}=fixture(t),start='/v1/connections/google/requests';
  const grant=await (await serviceConnectionRoute(request(start,{service:'google_drive'}),env,user('alice'),start)).json();
  const previous=globalThis.fetch;globalThis.fetch=async()=>Response.json({id_token:'signed',access_token:'access',refresh_token:'refresh',expires_in:3600,scope:'https://www.googleapis.com/auth/drive.metadata.readonly'});
  t.after(()=>{globalThis.fetch=previous});
  const verify=async()=>{sqlite.prepare("UPDATE app_sessions SET status='revoked' WHERE account_id='alice'").run();return {sub:'subject'}};
  const path=start+'/'+grant.id;
  assert.equal((await serviceConnectionRoute(request(path,{code:'single-use-code'}),env,user('alice'),path,verify)).status,502);
  assert.equal(sqlite.prepare('SELECT COUNT(*) AS n FROM service_connections').get().n,0);
});
test('prototype names cannot select a service adapter',async t=>{
  const {env,user,request}=fixture(t);
  for(const path of ['/v1/connections/google/requests','/v1/connections/read'])
    assert.equal((await serviceConnectionRoute(request(path,{service:'__proto__',query:''}),env,user('alice'),path)).status,400);
});
test('both shared screen definitions use content ETags and conditional retrieval',async()=>{
  for(const path of ['settings/autonomy','settings/service-account']){
    const url='https://app.example/v1/ui/screens/'+path;
    const first=await nativeUiRoute(new Request(url),{id:'owner'});
    assert.equal(first.status,200);const tag=first.headers.get('etag');assert.match(tag,/^"a4-ui-[a-f0-9]{64}"$/);
    const body=await first.json();assert.equal(body.route,path);
    assert.equal((await nativeUiRoute(new Request(url,{headers:{'if-none-match':tag}}),{id:'owner'})).status,304);
  }
});
