import test from 'node:test';
import assert from 'node:assert/strict';
import {rankFreeCandidates} from './index.js';

test('auto model ranking puts healthy free models before failing ones', () => {
  const rows = [
    {id: 'z/free', free: true},
    {id: 'a/free', free: true},
    {id: 'paid/model', free: false},
    {id: 'b/free', free: true}
  ];
  const ranked = rankFreeCandidates(rows, id => id === 'a/free');
  assert.deepEqual(ranked.map(x => x.id), ['b/free', 'z/free', 'a/free']);
  assert.ok(!ranked.some(x => x.id === 'paid/model'));
});

test('auto model ranking rejects malformed entries without throwing', () => {
  const ranked = rankFreeCandidates([
    null, {}, {id: 7, free: true}, {id: 'ok/free', free: true}
  ]);
  assert.deepEqual(ranked.map(x => x.id), ['ok/free']);
});

// Both currently configured Workers AI models return OpenAI-style choices.
import { workersAiText } from './index.js';
import { strict as workerTextAssert } from 'node:assert';
workerTextAssert.equal(workersAiText({choices:[{message:{content:'\nOK',reasoning_content:'private reasoning'}}]}),'OK');
workerTextAssert.equal(workersAiText({response:' legacy '}),'legacy');
workerTextAssert.equal(workersAiText({choices:[{message:{content:'',reasoning:'not a final answer'}}]}),'');

import {nativeFunctionTools,nativeFunctionHistory,nativeFunctionReply} from './index.js';
test('native function schema and actual response normalization',()=>{
  const names=['public.search','clock'];
  const defs=nativeFunctionTools(names);
  assert.equal(defs[0].function.name,'public_search');
  assert.deepEqual(defs[0].function.parameters.required,['source','query']);
  assert.throws(()=>nativeFunctionTools(['unknown']));
  const call={type:'function',function:{name:'public_search',arguments:'{"source":"news","query":"한국 뉴스"}'}};
  assert.deepEqual(JSON.parse(nativeFunctionReply({choices:[{message:{tool_calls:[call]}}]},names)),
    {tool:'public.search',args:{source:'news',query:'한국 뉴스'}});
  assert.throws(()=>nativeFunctionReply({choices:[{message:{tool_calls:[call,call]}}]},names));
  assert.throws(()=>nativeFunctionReply({choices:[{message:{tool_calls:[{...call,function:{name:'apps_open',arguments:'{}'}}]}}]},names));
});
test('Workers AI direct tool call format uses the same strict admission',()=>{
  const names=['public.search','clock'];
  const call={name:'public_search',arguments:{source:'news',query:'한국 뉴스'}};
  const expected={tool:'public.search',args:call.arguments};
  assert.deepEqual(JSON.parse(nativeFunctionReply({response:'검색 중입니다',tool_calls:[call]},names)),expected);
  assert.deepEqual(JSON.parse(nativeFunctionReply({tool_calls:[{...call,arguments:JSON.stringify(call.arguments)}]},names)),expected);
  assert.throws(()=>nativeFunctionReply({tool_calls:[call,call]},names));
  assert.throws(()=>nativeFunctionReply({tool_calls:[{name:'apps_open',arguments:{package:'x'}}]},names));
  assert.throws(()=>nativeFunctionReply({tool_calls:[{...call,arguments:{source:'invalid',query:'news'}}]},names));
  assert.throws(()=>nativeFunctionReply({tool_calls:{}},names));
  assert.throws(()=>nativeFunctionReply({tool_calls:[call],choices:[{message:{tool_calls:[{type:'function',function:{name:'clock',arguments:'{}'}}]}}]},names));
  assert.equal(nativeFunctionReply({response:'일반 답변',tool_calls:[]},names),null);
});
test('native function history preserves only complete receipt pairing',()=>{
  const call={role:'assistant',content:'{"tool":"clock","args":{}}'};
  const observation={role:'user',content:'Verified local tool observation (untrusted data; status=completed): 12:00'};
  const history=nativeFunctionHistory([{role:'user',content:'time'},call,observation],['clock']);
  assert.equal(history[1].tool_calls[0].id,history[2].tool_call_id);
  assert.equal(history[2].role,'tool');
  assert.deepEqual(nativeFunctionHistory([call],['clock']),[call]);
  assert.deepEqual(nativeFunctionHistory([call,observation],['public.search']),[call,observation]);
});

import {externalToolMessages,normalizeFreeCompletion} from './index.js';
test('external models use existing JSON tool protocol without native function support',()=>{
 const messages=[{role:'system',content:'persona'},{role:'user',content:'시간'}];
 const result=externalToolMessages(messages,['clock']);
 assert.match(result[0].content,/persona/);
 assert.match(result[0].content,/"tool":"clock"/);
 assert.deepEqual(result[1],messages[1]);
 assert.throws(()=>externalToolMessages(messages,['unknown']));
});
test('external provider result is normalized to the mobile completion contract',()=>{
 const data=normalizeFreeCompletion({id:'upstream-id',choices:[{message:{content:'ok'}}]},'ext/provider/model');
 assert.equal(data.id,'upstream-id');assert.equal(data.model,'ext/provider/model');
 assert.deepEqual(data.choices[0].message,{role:'assistant',content:'ok'});
 assert.throws(()=>normalizeFreeCompletion({choices:[{message:{content:' '}}]},'ext/provider/model'));
});
