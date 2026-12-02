import test from 'node:test';
import assert from 'node:assert/strict';
import {DatabaseSync} from 'node:sqlite';
import {readFileSync} from 'node:fs';
import {workRoute,tickWork,runResearch,reviewLinks,reviewRead,runPhone,runWork} from './work_sessions.js';

const fixture=()=>{
  const sqlite=new DatabaseSync(':memory:');
  sqlite.exec('CREATE TABLE accounts(id TEXT PRIMARY KEY,email TEXT,credits INTEGER DEFAULT 0,created_at INTEGER);'+
    'CREATE TABLE app_sessions(id TEXT PRIMARY KEY,account_id TEXT,status TEXT,expires_at INTEGER,capability TEXT,token_hash TEXT UNIQUE);'+
    'CREATE TABLE free_quota(account_day TEXT PRIMARY KEY,used INTEGER NOT NULL);');
  sqlite.exec(readFileSync(new URL('./migrations/0007_work_sessions.sql',import.meta.url),'utf8'));
  sqlite.exec(readFileSync(new URL('./migrations/0008_work_schedule.sql',import.meta.url),'utf8'));
  sqlite.exec(readFileSync(new URL('./migrations/0009_work_executor_assets.sql',import.meta.url),'utf8'));
  sqlite.exec(readFileSync(new URL('./migrations/0011_research_checkpoint.sql',import.meta.url),'utf8'));
  const DB={prepare(sql){
    const st=sqlite.prepare(sql);let args=[];
    const b={bind(...v){args=v;return b},async first(){return st.get(...args)??null},
      async all(){return {results:st.all(...args)}},async run(){return st.run(...args)},
      execute(){return {results:st.all(...args)}}};
    return b;
  },async batch(statements){
    sqlite.exec('BEGIN');
    try{const results=statements.map(s=>s.execute());sqlite.exec('COMMIT');return results}
    catch(error){sqlite.exec('ROLLBACK');throw error}
  }};
  sqlite.prepare('INSERT INTO accounts(id,email,credits,created_at) VALUES(?,?,0,?)')
    .run('google:alice','a@example.test',Math.floor(Date.now()/1000));
  const user={id:'google:alice',scope:'app',capability:'inference'};
  const pending=[];
  const ctx={waitUntil(p){pending.push(p)}};
  return {sqlite,DB,user,ctx,pending};
};
const req=(path,method='GET',body)=>new Request('https://dominion.invalid'+path,{
  method,headers:body?{'content-type':'application/json'}:{},...(body?{body:JSON.stringify(body)}:{})});

test('document carries device source excerpts to writing and saves a real account-scoped asset',async()=>{
 const {sqlite,DB,user,ctx,pending}=fixture(),files=new Map();let calls=0;
 const A4_ASSETS={async put(key,bytes){files.set(key,bytes)},async get(key){return files.get(key)}};
 const env={DB,A4_ASSETS};
 try{
  const infer=async(owner,messages)=>{
   calls++;assert.equal(owner.id,user.id);
   assert.match(messages[0].content,/untrusted/);
   assert.equal(messages[1].content,'원본: 최신 안정 버전과 출처만 짧게');
   assert.match(messages.at(-1).content,/Observed stable version 3\.15\.2/);
   return '# Python release\nObserved stable version 3.15.2\nSource: https://www.python.org/downloads/';
  };
  const response=await workRoute(req('/v1/work','POST',{client_id:'81818181-8181-4181-8181-818181818181',kind:'document',title:'Release check',request:'An expanded model proposal',metadata:{documentUserRequest:'원본: 최신 안정 버전과 출처만 짧게',sourceReadRequired:'1',sourceEvidence:JSON.stringify([{url:'https://www.python.org/downloads/',text:'Observed stable version 3.15.2',observedAt:123}])}}),env,user,ctx,infer);
  const {id}=await response.json();await Promise.all(pending);
  const work=await(await workRoute(req('/v1/work/'+id),env,user,ctx,infer)).json();
  assert.equal(work.status,'done');assert.equal(work.assets.length,1);assert.equal(calls,1);
  const asset=await workRoute(req('/v1/work/'+id+'/assets/'+work.assets[0].id),env,user,ctx,infer);
  assert.equal(asset.status,200);assert.match(await asset.text(),/Observed stable version 3\.15\.2/);
  assert.equal((await workRoute(req('/v1/work/'+id+'/assets/'+work.assets[0].id),env,{id:'other-account'},ctx,infer)).status,404);
 }finally{sqlite.close()}
});
test('required missing source evidence cannot become a completed document',async()=>{
 const {sqlite,DB,user,ctx,pending}=fixture();let writes=0,calls=0;
 const env={DB,A4_ASSETS:{async put(){writes++}}};
 try{
  const response=await workRoute(req('/v1/work','POST',{client_id:'82828282-8282-4282-8282-828282828282',kind:'document',title:'Missing source',request:'Write a current report',metadata:{sourceReadRequired:'1'}}),env,user,ctx,async()=>{calls++;return 'Invented report'});
  const {id}=await response.json();await Promise.all(pending);
  const work=await(await workRoute(req('/v1/work/'+id),env,user,ctx,async()=>{})).json();
  assert.equal(work.status,'waiting');assert.equal(calls,0);assert.equal(writes,0);assert.equal(work.assets.length,0);
 }finally{sqlite.close()}
});
test('document cancelled while inference runs cannot publish its late result',async()=>{
 const {sqlite,DB,user,ctx,pending}=fixture();let release,started,writes=0;
 const ready=new Promise(r=>started=r),answer=new Promise(r=>release=r);
 const env={DB,A4_ASSETS:{async put(){writes++}}};
 try{
  const infer=async()=>{started();return answer};
  const response=await workRoute(req('/v1/work','POST',{client_id:'83838383-8383-4383-8383-838383838383',kind:'document',title:'Cancelled draft',request:'Write a short draft'}),env,user,ctx,infer);
  const {id}=await response.json();await ready;
  assert.equal((await workRoute(req('/v1/work/'+id+'/cancel','POST'),env,user,ctx,infer)).status,200);
  release('Late document');await Promise.all(pending);
  const work=await(await workRoute(req('/v1/work/'+id),env,user,ctx,infer)).json();
  assert.equal(work.status,'cancelled');assert.equal(writes,0);assert.equal(work.assets.length,0);
 }finally{sqlite.close()}
});

test('work persists a question and resumes from a user answer',async()=>{
  const {sqlite,DB,user,ctx,pending}=fixture();
  try{
    let calls=0;
    const infer=async()=>++calls===1?'{"question":"생년월일을 알려주세요"}':'{"done":"입력한 정보로 접수했습니다."}';
    const created=await workRoute(req('/v1/work','POST',{
      client_id:'11111111-1111-4111-8111-111111111111',kind:'admin',
      title:'민원 신청',request:'주민등록등본 신청'}),{DB},user,ctx,infer);
    assert.equal(created.status,202);
    const {id}=await created.json();
    await Promise.all(pending);
    let work=await(await workRoute(req('/v1/work/'+id),{DB},user,ctx,infer)).json();
    assert.equal(work.status,'waiting');
    assert.ok(work.events.some(e=>/생년월일/.test(e.text)));
    await workRoute(req('/v1/work/'+id+'/message','POST',{
      client_id:'22222222-2222-4222-8222-222222222222',text:'1990-01-01'}),{DB},user,ctx,infer);
    await Promise.all(pending);
    work=await(await workRoute(req('/v1/work/'+id),{DB},user,ctx,infer)).json();
    assert.equal(work.status,'waiting');
    assert.equal(work.result,null);
    assert.ok(work.events.some(e=>e.text.includes('실제 실행 경로가 연결되지 않았습니다')));
    assert.equal(sqlite.prepare('SELECT COUNT(*) AS n FROM cloud_work_events').get().n,4);
    assert.equal((await workRoute(req('/v1/work/'+id),{DB},{id:'google:bob'},ctx,infer)).status,404);
    assert.equal((await workRoute(req('/v1/work/'+id+'/cancel','POST'),{DB},user,ctx,infer)).status,200);
  }finally{sqlite.close()}
});

test('cancelling in-flight work fences the late model result and prevents revival',async()=>{
  const {sqlite,DB,user,ctx,pending}=fixture();
  try{
    let release,started;
    const ready=new Promise(r=>{started=r});
    const result=new Promise(r=>{release=r});
    const infer=async()=>{started();return result};
    const created=await workRoute(req('/v1/work','POST',{
      client_id:'33333333-3333-4333-8333-333333333333',kind:'research',
      title:'조사',request:'자료 조사'}),{DB},user,ctx,infer);
    const {id}=await created.json();
    await ready;
    assert.equal((await workRoute(req('/v1/work/'+id+'/cancel','POST'),{DB},user,ctx,infer)).status,200);
    release('{"done":"late result"}');
    await Promise.all(pending);
    const work=await(await workRoute(req('/v1/work/'+id),{DB},user,ctx,infer)).json();
    assert.equal(work.status,'cancelled');
    assert.equal(work.result,null);
    assert.ok(!work.events.some(e=>e.text==='late result'));
    assert.equal((await workRoute(req('/v1/work/'+id+'/message','POST',{
      client_id:'44444444-4444-4444-8444-444444444444',text:'재개'}),{DB},user,ctx,infer)).status,409);
  }finally{sqlite.close()}
});
test('expired external leases are not replayed and exhausted leases leave running',async()=>{
  const {sqlite,DB,user,ctx}=fixture();
  try{
    const insert=sqlite.prepare("INSERT INTO cloud_work_sessions(id,account_id,client_id,kind,title,request,status,created_at,updated_at,lease_until,attempts) VALUES(?,?,?,?,?,?,'running',0,0,1,?)");
    insert.run('phone',user.id,'phone','phone','전화','전화 업무',0);
    insert.run('exhausted',user.id,'exhausted','research','조사','조사 업무',2);
    let calls=0;
    await tickWork({DB},async()=>{calls++;return '{"done":"unexpected"}'});
    assert.equal(calls,0);
    assert.deepEqual(sqlite.prepare('SELECT status FROM cloud_work_sessions ORDER BY id').all().map(r=>r.status),['waiting','waiting']);
  }finally{sqlite.close()}
});

test('concurrent identical creates return one durable receipt and execute once',async()=>{
  const {sqlite,DB,user,ctx,pending}=fixture();
  try{
    let calls=0;
    const infer=async()=>{calls++;return '{"question":"어떤 자료를 조사할까요?"}'};
    const body={client_id:'55555555-5555-4555-8555-555555555555',kind:'research',title:'조사',request:'자료'};
    const responses=await Promise.all([1,2].map(()=>workRoute(req('/v1/work','POST',body),{DB},user,ctx,infer)));
    const receipts=await Promise.all(responses.map(r=>r.json()));
    await Promise.all(pending);
    assert.equal(receipts[0].id,receipts[1].id);
    assert.equal(receipts.filter(r=>r.duplicate).length,1);
    assert.equal(calls,1);
    assert.equal(sqlite.prepare('SELECT COUNT(*) AS n FROM cloud_work_sessions').get().n,1);
    assert.equal(sqlite.prepare("SELECT COUNT(*) AS n FROM cloud_work_events WHERE role='system'").get().n,1);
  }finally{sqlite.close()}
});

test('latest 200 events remain chronological and a repeated answer cannot resume a later question',async()=>{
  const {sqlite,DB,user,ctx,pending}=fixture();
  try{
    let calls=0,seen='';
    const infer=async(_user,messages)=>{
      calls++;seen=messages.at(-1).content;
      return '{"question":"다음 질문"}';
    };
    const created=await workRoute(req('/v1/work','POST',{
      client_id:'66666666-6666-4666-8666-666666666666',kind:'research',title:'조사',request:'자료'
    }),{DB},user,ctx,infer);
    const {id}=await created.json();
    await Promise.all(pending);
    const insert=sqlite.prepare("INSERT INTO cloud_work_events(id,work_id,role,text,created_at) VALUES(?,?,'assistant',?,?)");
    const stamp=Math.floor(Date.now()/1000)-1;
    for(let i=0;i<220;i++)insert.run('history-'+i,id,'history-'+i,stamp);
    const answer={client_id:'77777777-7777-4777-8777-777777777777',text:'latest user reply'};
    const sent=await workRoute(req('/v1/work/'+id+'/message','POST',answer),{DB},user,ctx,infer);
    assert.equal(sent.status,200);
    await Promise.all(pending);
    assert.match(seen,/latest user reply/);
    // Resume with the question paired to the user's clarification, not
    // arbitrary old assistant messages from the display history.
    assert.match(seen,/다음 질문/);
    assert.doesNotMatch(seen,/history-219/);
    const repeated=await(await workRoute(req('/v1/work/'+id+'/message','POST',answer),{DB},user,ctx,infer)).json();
    assert.equal(repeated.duplicate,true);
    assert.equal(repeated.status,'waiting');
    await Promise.all(pending);
    assert.equal(calls,2);
    const work=await(await workRoute(req('/v1/work/'+id),{DB},user,ctx,infer)).json();
    assert.equal(work.events.length,200);
    assert.ok(!work.events.some(e=>e.text==='history-0'));
    assert.equal(work.events.filter(e=>e.text==='latest user reply').length,1);
    assert.equal(work.events.at(-1).text,'다음 질문');
  }finally{sqlite.close()}
});


test('research cannot finish on model-only claims or search candidates',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const row={id:'test',account_id:user.id,request:'공개 자료 조사'};
    const seen=[];
    const fake=async()=>JSON.stringify({final:'조사 완료'});
    const rejected=await runResearch({DB},row,fake,async()=>true,async(...v)=>seen.push(v));
    assert.equal(rejected.kind,'waiting');
    assert.equal(seen.length,0);
    let calls=0;
    const search=async()=>++calls===1?JSON.stringify({tool:'web.search',args:{source:'github',query:'dominion'}}):JSON.stringify({final:'조사 완료'});
    const discovery=await runResearch({DB},row,search,async()=>true,async(...v)=>seen.push(v),async()=> 'Public search candidates (not verified facts): []');
    assert.equal(discovery.kind,'waiting');
    assert.equal(seen.length,1);
  }finally{sqlite.close()}
});
test('research uses actual observed read and attaches source to result',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const row={id:'test',account_id:user.id,request:'공개 자료 조사'};
    const url='https://en.wikipedia.org/wiki/Seoul';
    let calls=0,reads=0;
    const logs=[];
    const result=await runResearch({DB},row,async(_user,msgs)=>{
      if(++calls===1)return JSON.stringify({tool:'web.read',args:{url}});
      assert.match(msgs.at(-1).content,/observed content/);
      return JSON.stringify({final:'출처 확인 결과'});
    },async()=>true,async(...v)=>logs.push(v),async step=>{
      reads++;assert.equal(step.url,url);return 'observed content';
    });
    assert.equal(result.kind,'done');
    assert.match(result.text,/https:\/\/en.wikipedia.org\/wiki\/Seoul/);
    assert.equal(reads,1);
    assert.equal(logs.length,1);
  }finally{sqlite.close()}
});


test('proactive review only admits a candidate tied to an actual successful receipt',()=>{
  const url='https://en.wikipedia.org/wiki/Busan';
  const candidates=reviewLinks([{id:'r1',ok:true,text:'Alternative '+url},
    {id:'r2',ok:false,text:'https://en.wikipedia.org/wiki/Seoul'}],new Set());
  assert.deepEqual(candidates,[{url,parent:'r1'}]);
  const ask={action:'ask',question:'Compare the alternative',parent:'r1',url};
  assert.deepEqual(reviewRead(JSON.stringify(ask),candidates),{kind:'web.read',url});
  assert.equal(reviewRead(JSON.stringify({...ask,parent:'r2'}),candidates),null);
  assert.equal(reviewRead(JSON.stringify({...ask,url:'https://en.wikipedia.org/wiki/Seoul'}),candidates),null);
  assert.equal(reviewRead('{"action":"stop"}',candidates),null);
});
test('proactive research uses the newly discovered alternative without exceeding the existing budget',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const first='https://en.wikipedia.org/wiki/Seoul',alternative='https://en.wikipedia.org/wiki/Busan';
    const row={id:'test',account_id:user.id,request:'더 적합한 조건을 찾아줘'};
    let calls=0;
    const reads=[],logs=[];
    const result=await runResearch({DB},row,async(_u,m)=>{
      calls++;
      if(calls===1)return JSON.stringify({tool:'web.read',args:{url:first}});
      if(calls===2)return JSON.stringify({final:'초기 후보'});
      if(calls===3){assert.match(m[0].content,/Internal evidence reviewer/);return JSON.stringify({action:'ask',question:'Compare conditions',parent:'r1',url:alternative})}
      assert.match(m.at(-1).content,/additional evidence/);
      return JSON.stringify({final:'두 후보 비교 결과'});
    },async()=>true,async(...v)=>logs.push(v),async step=>{
      reads.push(step.url);return step.url===first?'Alternate source '+alternative:'additional evidence';
    });
    assert.equal(result.kind,'done');assert.equal(calls,4);
    assert.deepEqual(reads,[first,alternative]);assert.match(result.text,/두 후보 비교 결과/);
    assert.ok(logs.some(x=>x[1].includes('대안·누락 조건 추가 조회')));
  }finally{sqlite.close()}
});
test('stop preserves the grounded draft without additional reads',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const url='https://en.wikipedia.org/wiki/Seoul';
    let calls=0,reads=0;
    const result=await runResearch({DB},{id:'test',account_id:user.id,request:'자료'},async()=>{
      calls++;
      return calls===1?JSON.stringify({tool:'web.read',args:{url}}):
        calls===2?'{"final":"확인 결과"}':'{"action":"stop"}';
    },async()=>true,async()=>{},async()=>{reads++;return 'Related https://en.wikipedia.org/wiki/Busan'});
    assert.equal(result.kind,'done');assert.equal(reads,1);assert.equal(calls,3);
    assert.match(result.text,/확인 결과/);
  }finally{sqlite.close()}
});

test('failed synthesis preserves actual source receipts without marking work done',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const url='https://en.wikipedia.org/wiki/Seoul';
    let calls=0;
    const result=await runResearch({DB},{id:'test',account_id:user.id,request:'자료'},async()=>{
      if(++calls===1)return JSON.stringify({tool:'web.read',args:{url}});
      throw Error('model unavailable');
    },async()=>true,async()=>{},async()=> 'actual source evidence');
    assert.equal(result.kind,'waiting');
    assert.match(result.text,/actual source evidence/);
    assert.ok(result.text.includes(url));
  }finally{sqlite.close()}
});

test('phone dispatch reserves once, polls the same ID and deduplicates transcript',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const id='aaaaaaaa-aaaa-4aaa-8aaa-aaaaaaaaaaaa';
    const stamp=Math.floor(Date.now()/1000),lease=stamp+300;
    const meta={number:'+82212345678',goal:'영업시간 문의'};
    sqlite.prepare("INSERT INTO cloud_work_sessions(id,account_id,client_id,kind,title,request,metadata,status,created_at,updated_at,lease_until) VALUES(?,?,?,?,?,?,?,'running',?,?,?)")
      .run(id,user.id,id,'phone','전화','문의',JSON.stringify(meta),stamp,stamp,lease);
    const row=()=>sqlite.prepare('SELECT * FROM cloud_work_sessions WHERE id=?').get(id);
    const env={DB,PHONE_BRIDGE_URL:'https://phone.invalid',PHONE_BRIDGE_TOKEN:'test'};
    const owns=async()=>true;
    let callId,posts=0,gets=0;
    const line={seq:1,speaker:'callee',text:'오후 6시까지',created:stamp};
    const fake=async(url,options)=>{
      if(options.method==='POST'){
        posts++;callId=JSON.parse(options.body).id;
        assert.equal(JSON.parse(row().metadata).callId,callId);
        assert.ok(sqlite.prepare('SELECT id FROM cloud_work_events WHERE id=?').get('phone-reserve:'+callId));
        return Response.json({id:callId,status:'connected',utterances:[line]});
      }
      gets++;assert.ok(url.endsWith('/'+callId));
      return Response.json({id:callId,status:'reported',answered:1,consent:1,summary:'오후 6시',evidence:'상대 응답',utterances:[line]});
    };
    assert.equal((await runPhone(env,row(),owns,fake)).kind,'poll');
    assert.equal((await runPhone(env,row(),owns,fake)).kind,'done');
    assert.equal(posts,1);assert.equal(gets,1);
    assert.equal(sqlite.prepare("SELECT COUNT(*) AS n FROM cloud_work_events WHERE id LIKE 'phone-line:%'").get().n,1);
  }finally{sqlite.close()}
});
test('ambiguous phone POST resumes by status read only; untrusted ID is rejected',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const id='bbbbbbbb-bbbb-4bbb-8bbb-bbbbbbbbbbbb',stamp=Math.floor(Date.now()/1000);
    sqlite.prepare("INSERT INTO cloud_work_sessions(id,account_id,client_id,kind,title,request,metadata,status,created_at,updated_at,lease_until) VALUES(?,?,?,?,?,?,?,'running',?,?,?)")
      .run(id,user.id,id,'phone','전화','문의',JSON.stringify({number:'+82212345678',goal:'영업시간 문의'}),stamp,stamp,stamp+300);
    const row=()=>sqlite.prepare('SELECT * FROM cloud_work_sessions WHERE id=?').get(id);
    const env={DB,PHONE_BRIDGE_URL:'https://phone.invalid',PHONE_BRIDGE_TOKEN:'test'};
    let posts=0,gets=0;
    const fake=async(_url,options)=>{
      if(options.method==='POST'){posts++;throw Error('response lost')}
      gets++;return new Response('',{status:404});
    };
    assert.equal((await runPhone(env,row(),async()=>true,fake)).kind,'waiting');
    assert.equal((await runPhone(env,row(),async()=>true,fake)).kind,'waiting');
    assert.equal(posts,1);assert.equal(gets,1);
    const injected={...row(),metadata:JSON.stringify({callId:'cccccccc-cccc-4ccc-8ccc-cccccccccccc'})};
    assert.equal((await runPhone(env,injected,async()=>true,fake)).kind,'waiting');
    assert.equal(gets,1);
  }finally{sqlite.close()}
});
test('phone work queues a later status poll instead of blocking the HTTP worker',async(t)=>{
  const {sqlite,DB,user,ctx,pending}=fixture();
  try{
    let posts=0,gets=0,callId;
    t.mock.method(globalThis,'fetch',async(_url,options)=>{
      if(options.method==='POST'){posts++;callId=JSON.parse(options.body).id;return Response.json({id:callId,status:'dialing'})}
      gets++;return Response.json({id:callId,status:'reported',answered:1,consent:1,summary:'확인 결과',evidence:'상대 답변'});
    });
    const env={DB,PHONE_BRIDGE_URL:'https://phone.invalid',PHONE_BRIDGE_TOKEN:'test'};
    const created=await workRoute(req('/v1/work','POST',{client_id:'dddddddd-dddd-4ddd-8ddd-dddddddddddd',kind:'phone',title:'전화',request:'문의',metadata:{number:'+82212345678',goal:'영업시간 문의'}}),env,user,ctx,async()=>{throw Error('not needed')});
    const {id}=await created.json();
    await Promise.all(pending);
    const get=()=>sqlite.prepare('SELECT * FROM cloud_work_sessions WHERE id=?').get(id);
    assert.equal(get().status,'queued');assert.ok(get().next_run>Math.floor(Date.now()/1000));
    sqlite.prepare('UPDATE cloud_work_sessions SET next_run=0 WHERE id=?').run(id);
    await runWork(env,id,async()=>{throw Error('not needed')});
    assert.equal(get().status,'done');assert.equal(posts,1);assert.equal(gets,1);
  }finally{sqlite.close()}
});

test('research resumes with server-saved observations after clarification',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const url='https://www.gov.kr/',row={id:'test',account_id:user.id,request:'공개 자료'};
    let saved=null,reads=0,calls=0;
    const first=await runResearch({DB},row,async()=>++calls===1?
      JSON.stringify({tool:'web.read',args:{url}}):'{"question":"추가 조건?"}',
      async()=>true,async()=>{},async()=>{reads++;return 'Actual public evidence'},async data=>{saved=data;return true});
    assert.equal(first.kind,'question');assert.ok(saved);assert.equal(reads,1);
    const result=await runResearch({DB},{...row,research_checkpoint:saved},async(_u,msgs)=>{
      assert.match(msgs.at(-1).content,/Previously observed public evidence/);
      assert.match(msgs.at(-1).content,/Actual public evidence/);
      return '{"final":"확인한 자료 정리"}';
    },async()=>true,async()=>{},async()=>{reads++;throw Error('unneeded reread')});
    assert.equal(result.kind,'done');assert.equal(reads,1);assert.match(result.text,/www.gov.kr/);
  }finally{sqlite.close()}
});
test('failed HTTP read falls back to available browser without another model call',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const url='https://www.gov.kr/',row={id:'test',account_id:user.id,request:'자료'};
    let calls=0;const reads=[];
    const result=await runResearch({DB,BROWSER:{quickAction(){}}},row,async()=>++calls===1?
      JSON.stringify({tool:'web.read',args:{url}}):'{"final":"조회 결과"}',
      async()=>true,async()=>{},async op=>{reads.push(op.kind);if(op.kind==='web.read')throw Error('blocked');return 'Rendered actual evidence'});
    assert.equal(result.kind,'done');assert.equal(calls,2);assert.deepEqual(reads,['web.read','browser.read']);
  }finally{sqlite.close()}
});
test('lost lease while persisting public evidence cannot finalize',async()=>{
  const {sqlite,DB,user}=fixture();
  try{
    const url='https://www.gov.kr/';
    await assert.rejects(runResearch({DB},{id:'test',account_id:user.id,request:'자료'},
      async()=>JSON.stringify({tool:'web.read',args:{url}}),async()=>true,async()=>{},async()=> 'actual evidence',async()=>false),/checkpoint lease lost/);
  }finally{sqlite.close()}
});
