// Real external-provider diagnostic. Never read user data or credentials.
// Isolated quota DB; no production account, database or billing access.
import {DatabaseSync} from 'node:sqlite';
import {providerModels,callFreeProvider} from '../free_provider_router.js';
import {routeCompletion} from '../index.js';
const sql=new DatabaseSync(':memory:');
sql.exec('CREATE TABLE free_quota(account_day TEXT PRIMARY KEY,used INTEGER NOT NULL);CREATE TABLE subscriptions(account_id TEXT,status TEXT,current_period_end INTEGER);');
const DB={prepare(q){const stmt=sql.prepare(q);return {bind(...args){return {async first(){return stmt.get(...args)||null},async run(){return stmt.run(...args)},async all(){return {results:stmt.all(...args)}}}}}}};
const env={DB,EXTERNAL_FREE_ENABLED:'1',KEYLESS_FREE_ENABLED:'1'};
const messages=[{role:'user',content:'Reply with exactly the word OK. Do not use tools.'}];
const routes=providerModels(env);
let successes=0;
try{
 for(const route of routes){
   // Clear ONLY this synthetic, in-memory diagnostic's state. No retries to
   // evade upstream rate limits; at most one request per configured model.
   sql.exec('DELETE FROM free_quota');
   const start=Date.now();
   const result=await callFreeProvider(env,route,{messages,max_tokens:1024,stream:false},{firstTimeout:20000});
   const content=result.data?.choices?.[0]?.message?.content;
   const ok=result.ok&&typeof content==='string'&&content.trim().length>0;
   if(ok)successes++;
   console.log(JSON.stringify({provider:route.provider,model:route.upstream_model,ok,status:result.upstreamStatus||result.status||200,reason:result.reason||null,elapsedMs:Date.now()-start,reply:ok?content.slice(0,80):null}));
 }
 // Actual production router, same anonymous HTTP path and synthetic SQLite.
 // Avoid an extra call if all providers failed. No token or personal data.
 if(!successes)throw Error('No external free provider produced a usable answer');
 sql.exec('DELETE FROM free_quota');
 const response=await routeCompletion(new Request('https://diagnostic.invalid/v1/chat/completions',{method:'POST',headers:{'content-type':'application/json'},body:JSON.stringify({model:'dominion/free-auto',messages,max_tokens:1024})}),env,{id:'synthetic-probe',scope:'app'});
 const data=await response.json();
 const reply=data?.choices?.[0]?.message?.content;
 const ok=response.ok&&typeof reply==='string'&&reply.trim().length>0;
 console.log(JSON.stringify({route:'dominion/free-auto',ok,status:response.status,provider:response.headers.get('x-dominion-free-provider'),reply:ok?reply.slice(0,80):null}));
 if(!ok)throw Error('Actual free-auto route did not return a completion');
}finally{sql.close()}
