import test from 'node:test';
import assert from 'node:assert/strict';
import {voiceRoute,voiceInternals} from './voice.js';
const env={AI:{},DB:{}};
const signed={id:'google:alpha',scope:'app',capability:'inference'};
function wav(seconds=1){
 const count=16000*seconds*2;
 const raw=new Uint8Array(44+count);
 const view=new DataView(raw.buffer);
 const part=(start,t)=>{for(let i=0;i<t.length;i++)raw[start+i]=t.charCodeAt(i)};
 part(0,'RIFF');view.setUint32(4,raw.length-8,true);part(8,'WAVE');
 part(12,'fmt ');view.setUint32(16,16,true);view.setUint16(20,1,true);
 view.setUint16(22,1,true);view.setUint32(24,16000,true);
 view.setUint32(28,32000,true);view.setUint16(32,2,true);
 view.setUint16(34,16,true);part(36,'data');view.setUint32(40,count,true);
 return raw;
}
test('rejects unsigned and non-inference app accounts',async()=>{
 for(const user of [null,{id:'a',scope:'app',capability:'unsupported'}]){
  const res=await voiceRoute(new Request('https://app/v1/voice/capabilities'),env,user,'/v1/voice/capabilities');
  assert.equal(res.status,403);
 }
});
test('capabilities never pretend Korean voice is available without TTS credentials',async()=>{
 const r=await voiceRoute(new Request('https://app/v1/voice/capabilities'),env,signed,'/v1/voice/capabilities');
 const body=await r.json();
 assert.equal(body.stt,false);assert.equal(body.tts_en,false);assert.equal(body.tts_ko,false);
});
test('WAV input bound to mono PCM, 16 kHz and 20 s',()=>{
 assert.equal(voiceInternals.validWave(wav(1)),true);
 assert.equal(voiceInternals.validWave(wav(20)),true);
 assert.equal(voiceInternals.validWave(wav(21)),false);
 const invalid=wav(1);new DataView(invalid.buffer).setUint32(24,44100,true);
 assert.equal(voiceInternals.validWave(invalid),false);
});
test('invalid voice request never charges inference quota',async()=>{
 const r=await voiceRoute(new Request('https://app/v1/voice/transcriptions',{
   method:'POST',headers:{'content-type':'audio/wav'},body:new Uint8Array(10)}),env,signed,'/v1/voice/transcriptions');
 assert.equal(r.status,400);
 const speech=await voiceRoute(new Request('https://app/v1/voice/speech',{
   method:'POST',headers:{'content-type':'application/json'},
   body:JSON.stringify({text:'안녕하세요',language:'ko'})}),env,signed,'/v1/voice/speech');
 assert.equal(speech.status,503);
});

const gatewayVoice={GROQ_VOICE_FREE_ENABLED:'1',GROQ_FREE_ENABLED:'1',A4_GATEWAY_ONLY:'1',A4_GATEWAY_TOKEN:'test-only',A4_GATEWAY_ACCOUNT_ID:'a'.repeat(32),A4_GATEWAY_ID:'dominion'};
test('speech is enabled only for explicitly configured free Gateway BYOK',()=>{
 assert.equal(voiceInternals.voiceCap(gatewayVoice).stt,true);
 for(const flag of ['GROQ_VOICE_FREE_ENABLED','GROQ_FREE_ENABLED','A4_GATEWAY_ONLY','A4_GATEWAY_TOKEN'])
  assert.equal(voiceInternals.voiceCap({...gatewayVoice,[flag]:''}).stt,false);
});
test('speech uses authenticated no-wholesale Gateway only; audio is not stored',async()=>{
 const original=global.fetch;let requests=0,reserves=0;
 const DB={prepare:()=>({bind:()=>({first:async()=>{reserves++;return {used:1}},run:async()=>({success:true})})})};
 global.fetch=async(url,options)=>{
  requests++;
  assert.equal(url,'https://gateway.ai.cloudflare.com/v1/'+ 'a'.repeat(32)+'/dominion/groq/audio/transcriptions');
  assert.equal(options.headers['cf-aig-no-wholesale'],'true');
  assert.equal(options.headers['cf-aig-collect-log'],'false');
  assert.equal(options.headers['cf-aig-byok-alias'],'default');
  assert.equal(options.headers.authorization,undefined);assert.equal(options.redirect,'manual');
  assert.equal(options.body.get('model'),'whisper-large-v3-turbo');
  assert.equal(options.body.get('language'),'ko');
  return Response.json({text:'안녕하세요'});
 };
 try{
  const response=await voiceRoute(new Request('https://app/v1/voice/transcriptions',{method:'POST',headers:{'content-type':'audio/wav','x-dominion-language':'ko'},body:wav()}),{...gatewayVoice,DB},signed,'/v1/voice/transcriptions');
  assert.equal(response.status,200);assert.equal((await response.json()).text,'안녕하세요');assert.equal(requests,1);assert.equal(reserves,5);
 }finally{global.fetch=original}
});
test('speech quota rejects before fetching and never falls back to paid speech',async()=>{
 const original=global.fetch;let requests=0;
 global.fetch=async()=>{requests++;throw Error('must not fetch')};
 try{
  const DB={prepare:()=>({bind:()=>({first:async()=>null})})};
  const response=await voiceRoute(new Request('https://app/v1/voice/transcriptions',{method:'POST',headers:{'content-type':'audio/wav'},body:wav()}),{...gatewayVoice,DB},signed,'/v1/voice/transcriptions');
  assert.equal(response.status,429);assert.equal(requests,0);
 }finally{global.fetch=original}
});
