import test from 'node:test';
import assert from 'node:assert/strict';
import worker,{AssistantSocket} from './index.js';

test('real Worker entry point parses and serves public health',async()=>{
 const res=await worker.fetch(new Request('https://dominion.invalid/health'),
   {GOOGLE_CLIENT_ID:'public-id',AI:{}},{waitUntil(){}});
 assert.equal(res.status,200);
 const body=await res.json();
 assert.equal(body.service,'DOMINION Cloud');
});
test('real Worker entry point denies untrusted browser origins',async()=>{
 const res=await worker.fetch(new Request('https://dominion.invalid/v1/agent/jobs',{
   method:'GET',headers:{Origin:'https://hostile.example'}
 }),{DB:{},ALLOWED_ORIGIN:'https://dominion.example'},{waitUntil(){}});
 assert.equal(res.status,403);
});
test('missing D1 binding fails closed before agent/voice handling',async()=>{
 const res=await worker.fetch(new Request('https://dominion.invalid/v1/agent/jobs',{
   method:'GET'
 }),{ALLOWED_ORIGIN:'https://dominion.example'},{waitUntil(){}});
 assert.equal(res.status,503);
});

test('minute recovery trigger does not run older message retention or model maintenance',async()=>{
 const queries=[];
 const env={AGENT_ENCRYPTION_KEY:'configured',DB:{prepare(sql){queries.push(sql);return{
   bind(){return this},
   async all(){return {results:[]}},
   async run(){return {}}
 };}}};
 const pending=[];
 await worker.scheduled({cron:'* * * * *'},env,{waitUntil:p=>pending.push(p)});
 await Promise.all(pending);
 // Two agent-job queries and three work-session queries are intentional.
 // Validate the actual maintenance scope, not a stale aggregate count.
 const normalized=queries.map(sql=>sql.replace(/\s+/g,' ').trim());
 const expected=[
   /^SELECT id FROM cloud_agent_jobs WHERE .*next_run.*lease_until/,
   /^DELETE FROM cloud_agent_jobs WHERE status IN .*updated_at<\?/,
   /^UPDATE cloud_work_sessions SET status=CASE WHEN deadline>0 .*RETURNING id,account_id,status$/,
   /^UPDATE cloud_work_sessions SET status='queued',attempts=attempts\+1,.*lease_until<\?.*kind NOT IN/,
   /^SELECT id FROM cloud_work_sessions WHERE status='queued' AND next_run<=\? ORDER BY next_run LIMIT 5$/
 ];
 assert.equal(normalized.length,expected.length);
 for(const pattern of expected){
   assert.equal(normalized.filter(sql=>pattern.test(sql)).length,1, String(pattern));
 }
});

test('standalone mobile worker has no former remote-device routes',async()=>{
 const env={DB:{},ALLOWED_ORIGIN:'https://dominion.invalid'};
 for(const [path,method] of [['/connect','GET'],['/v1/apps/start','POST'],['/v1/apps/status','GET'],['/v1/apps/google/approve','POST'],['/v1/assistant/devices','GET']]){
  const res=await worker.fetch(new Request('https://dominion.invalid'+path,{method}),env,{waitUntil(){}});
  assert.equal(res.status,404,path);
 }
 const config=await (await worker.fetch(new Request('https://dominion.invalid/v1/public-config'),{GOOGLE_CLIENT_ID:'test'},{})).json();
 assert.equal(config.mobile_session_api,1);
 assert.equal('assistant_link' in config,false);
 assert.equal('google_desktop_client_id' in config,false);
});

test('retired storage class cannot accept requests or upgrade a socket',async()=>{
 const result=await new AssistantSocket().fetch(new Request('https://test/',{headers:{upgrade:'websocket'}}));
 assert.equal(result.status,410);
 assert.equal(result.webSocket,undefined);
});
