import test from 'node:test';
import assert from 'node:assert/strict';
import {browserDecision,runBrowserPlan,approvedBrowserSites,redactBrowserSnapshot,browserAuthenticationChallenge} from './browser_session.js';

const url='https://example.com/settings';
const snap={url,title:'Settings',text:'Subscription: Cancelled',elements:[{ref:'e0',kind:'button:submit',label:'Cancel plan'}]};
test('browser rejects unsupported refs, secret fields and invented evidence',()=>{
  assert.equal(browserDecision('{"actions":[{"action":"click","ref":"e9"}]}',snap),null);
  assert.equal(browserDecision('{"final":"done","evidence":"Not present"}',snap),null);
  assert.equal(browserDecision('{"actions":[{"action":"click","ref":"e0"}]}',snap,true),null);
  assert.equal(browserDecision('{"actions":[{"action":"fill","ref":"e0","value":"secret"}]}',{...snap,elements:[{ref:'e0',kind:'input:password',label:'Password'}]}),null);
});
function fixture({freshText=snap.text,active=()=>true}={}){
  let gets=0,shots=0,closed=0,actions=0;
  const logs=[];
  const page={
    evaluate:async()=>({...snap,text:gets?freshText:snap.text}),
    goto:async()=>{gets++},
    screenshot:async()=>{shots++;return new Uint8Array([1,2,3])}
  };
  const options={owns:async()=>active(),emit:async(...args)=>logs.push(args),
    capture:async()=>true,open:async()=>({page,target:new URL(url),browser:{close:async()=>{closed++}}}),
    close:async()=>{},settle:async()=>{},act:async()=>{actions++;return 'ok'}};
  return {options,logs,counts:()=>({gets,shots,closed,actions})};
}
const final=async()=>JSON.stringify({final:'갱신 취소 상태',evidence:snap.text});
test('final requires a fresh GET and captures actual screenshot bytes',async()=>{
  const f=fixture();
  const result=await runBrowserPlan({},'a',url,'상태 확인',final,f.options);
  assert.equal(result.kind,'done');
  assert.match(result.text,/Subscription: Cancelled/);
  assert.equal(f.counts().gets,1);
  assert.equal(f.counts().shots,1);
  assert.equal(f.counts().closed,1);
});
test('vanished evidence cannot be marked done',async()=>{
  const f=fixture({freshText:'Subscription: Active'});
  const result=await runBrowserPlan({},'a',url,'상태 확인',final,f.options);
  assert.equal(result.kind,'waiting');
  assert.equal(f.counts().shots,0);
});
test('submission permits only read-only verification afterwards',async()=>{
  const f=fixture();let turns=0;
  const result=await runBrowserPlan({},'a',url,'업무',async()=>++turns===1?
    '{"actions":[{"action":"submit","ref":"e0"}]}':'{"actions":[{"action":"click","ref":"e0"}]}',f.options);
  assert.equal(result.kind,'waiting');
  assert.equal(f.counts().actions,1);
  assert.ok(f.logs.some(x=>x[1].startsWith('브라우저 조작 시도')));
});
test('resumed mutation is read-only; cancelled lease cannot act',async()=>{
  const f=fixture();
  const answer=async()=>'{"actions":[{"action":"click","ref":"e0"}]}';
  assert.equal((await runBrowserPlan({},'a',url,'업무',answer,{...f.options,priorMutation:true})).kind,'waiting');
  assert.equal(f.counts().actions,0);
  let active=true;const g=fixture({active:()=>active});
  await runBrowserPlan({},'a',url,'업무',async()=>{active=false;return answer()},g.options);
  assert.equal(g.counts().actions,0);
});

test('multi-site scope admits exact approved entry points only',()=>{
  assert.deepEqual(approvedBrowserSites(url,'https://example.org/start'),[url,'https://example.org/start']);
  assert.throws(()=>approvedBrowserSites(url,'https://example.com/elsewhere'));
  assert.throws(()=>approvedBrowserSites(url,'http://example.org'));
  const raw=JSON.stringify({switch:'https://example.org/start',evidence:snap.text});
  assert.equal(browserDecision(raw,snap,false,[]),null);
  assert.equal(browserDecision(raw,snap,false,['https://example.org/start']).kind,'switch');
});
test('verified stage switches into a separate approved session and verifies final',async()=>{
  const other='https://example.org/start';
  let opens=[],closed=[],turn=0,gets=0;
  const make=entry=>({
    target:new URL(entry),page:{evaluate:async()=>({...snap,url:entry}),goto:async()=>{gets++},screenshot:async()=>new Uint8Array([1])},
    browser:{close:async()=>closed.push(entry)}
  });
  const result=await runBrowserPlan({},'a',url,'두 사이트 업무',async()=>{
    if(++turn===1)return JSON.stringify({switch:other,evidence:snap.text});
    return JSON.stringify({final:'두 단계 확인',evidence:snap.text});
  },{sites:other,open:async(_env,_account,entry)=>{opens.push(entry);return make(entry)},close:async()=>{},settle:async()=>{}});
  assert.equal(result.kind,'done');assert.deepEqual(opens,[url,other]);assert.deepEqual(closed,[url,other]);
  assert.equal(gets,2);assert.match(result.text,/example.com/);
});
test('multi-site work cannot finish without visiting remaining approved site',async()=>{
  const f=fixture();
  const result=await runBrowserPlan({},'a',url,'두 사이트 업무',final,{...f.options,sites:'https://example.org/start'});
  assert.equal(result.kind,'waiting');assert.equal(f.counts().shots,0);
});

test('prerequisite discovery performs only a fixed public read and returns to approved goal',async()=>{
 const f=fixture();let turns=0,saved=null,reads=0;
 const result=await runBrowserPlan({},'a',url,'상태 확인',async(_u,messages)=>{
   if(++turns===1)return JSON.stringify({prerequisite:'gov',evidence:snap.text});
   assert.match(messages[1].content,/Public prerequisite result/);
   assert.match(messages[1].content,/Approved goal: 상태 확인/);
   return JSON.stringify({final:'상태 확인',evidence:snap.text});
 },{...f.options,checkpoint:async raw=>{saved=JSON.parse(raw);return true},observe:async op=>{
   reads++;assert.equal(op.kind,'web.read');assert.equal(new URL(op.url).hostname,'www.gov.kr');
   assert.deepEqual(Object.keys(op).sort(),['kind','url']);return 'Public prerequisite result';
 }});
 assert.equal(result.kind,'done');assert.equal(reads,1);assert.equal(f.counts().actions,0);
 assert.equal(saved.prerequisites.length,1);
 assert.equal(browserDecision(JSON.stringify({prerequisite:'gov',evidence:'invented proof'}),snap),null);
 assert.equal(browserDecision(JSON.stringify({prerequisite:'unknown',evidence:snap.text}),snap),null);
});
test('verified earlier site and public prerequisites survive question and resume without reopening earlier site',async()=>{
 const other='https://example.org/start';let progress=null,opens=[],turns=0;
 const opts={sites:other,open:async(_e,_a,entry)=>{
   opens.push(entry);
   return {target:new URL(entry),page:{evaluate:async()=>({...snap,url:entry}),goto:async()=>{},screenshot:async()=>new Uint8Array([1])},browser:{close:async()=>{}}};
 },close:async()=>{},settle:async()=>{},checkpoint:async value=>{progress=value;return true}};
 const result=await runBrowserPlan({},'a',url,'두 사이트 업무',async()=>{
   if(++turns===1)return JSON.stringify({switch:other,evidence:snap.text});
   return JSON.stringify({question:'사용자 확인 필요'});
 },opts);
 assert.equal(result.kind,'question');assert.deepEqual(opens,[url,other]);
 const resumed=await runBrowserPlan({},'a',url,'두 사이트 업무',async(_u,messages)=>{
   assert.match(messages[1].content,/example.com/);
   return JSON.stringify({final:'두 단계 확인',evidence:snap.text});
 },{...opts,progress,priorMutation:true,clarifications:[{question:'사용자 확인 필요',answer:'확인'}]});
 assert.equal(resumed.kind,'done');assert.deepEqual(opens,[url,other,other]);
});
test('failed checkpoint cannot dispatch a public prerequisite read',async()=>{
 const f=fixture();let reads=0;
 const result=await runBrowserPlan({},'a',url,'업무',async()=>JSON.stringify({prerequisite:'gov',evidence:snap.text}),
  {...f.options,checkpoint:async()=>false,observe:async()=>{reads++;return 'unexpected'}});
 assert.equal(result.kind,'waiting');assert.equal(reads,0);
});

test('registered cookies and URL query are excluded from model input',async()=>{
  const secret='private-session-123';
  const redacted=redactBrowserSnapshot({...snap,text:'session '+secret,elements:[{ref:'e0',label:secret}]},'sid='+secret);
  assert.ok(!JSON.stringify(redacted).includes(secret));
  const f=fixture();let turns=0;
  const open=f.options.open;
  const options={...f.options,open:async(...args)=>({...await open(...args),cookieHeader:'sid='+secret})};
  const result=await runBrowserPlan({},'a',url,'상태 확인',async(_user,messages)=>{
    if(++turns===1)return JSON.stringify({question:'다시 로그인해 주세요'});
    return final();
  },options);
  assert.equal(result.kind,'done');assert.equal(turns,3);
  assert.equal(browserAuthenticationChallenge({...snap,elements:[{kind:'input:password',label:'비밀번호'}]}),true);
});
test('payment buttons require a Korean handoff and cannot be clicked by the model',async()=>{
  const f=fixture();
  const old=f.options.open;
  const result=await runBrowserPlan({},'a',url,'결제 준비',async()=>JSON.stringify({actions:[{action:'click',ref:'e0'}]}),{
    ...f.options,open:async(...args)=>{const session=await old(...args);session.page.evaluate=async()=>({...snap,elements:[{ref:'e0',kind:'button:submit',label:'결제하기'}]});return session;}
  });
  assert.equal(result.kind,'question');assert.match(result.text,/결제 확인/);assert.equal(f.counts().actions,0);
});
