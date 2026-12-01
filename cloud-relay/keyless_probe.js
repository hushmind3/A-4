// Explicit opt-in live smoke test. Synthetic prompts only; one completion
// per reviewed model; no API keys, redirects, proxies, or retries.
import {providerModels,callFreeProvider} from './free_provider_router.js';
import {DatabaseSync} from 'node:sqlite';
const sql=new DatabaseSync(':memory:');
sql.exec('CREATE TABLE free_quota(account_day TEXT PRIMARY KEY,used INTEGER NOT NULL)');
const DB={prepare(q){const stmt=sql.prepare(q);return {bind(...args){return {async first(){return stmt.get(...args)||null},async run(){return stmt.run(...args)},async all(){return {results:stmt.all(...args)}}}}}}};
const env={DB,EXTERNAL_FREE_ENABLED:'1',KEYLESS_FREE_ENABLED:'1'};
const routes=providerModels(env);
const results=[];
for(const route of routes){
  let status=null,error=null;const start=Date.now();
  const fetcher=async(url,options)=>{try{const response=await fetch(url,options);status=response.status;return response}catch(e){error=e.cause?.code||e.name;throw e}};
  const result=await callFreeProvider(env,route,{messages:[{role:'user',content:'Reply with the word OK.'}],max_tokens:128},{fetcher,firstTimeout:20000});
  const content=result.data?.choices?.[0]?.message?.content;
  const row={provider:route.provider,http:status,ms:Date.now()-start,ok:!!result.ok,model:result.data?.model||route.upstream_model,content:typeof content==='string'?content.slice(0,80):null,error};
  results.push(row);console.log(JSON.stringify(row));
}
sql.close();
if(!results.length||results.some(r=>!r.ok))process.exitCode=1;
