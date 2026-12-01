import {pendingApp} from './app_auth.js';
import {randomToken} from './token_crypto.js';

const appReturn='intent://auth/complete#Intent;scheme=dominion;package=com.dominion.mobile;end';
const returnLink='<a id="return" href="'+appReturn+'" hidden>앱으로 돌아가기</a>';
function page(nonce,content,script='',google=false,extraHeaders={}){
 const scriptSources=google?' https://accounts.google.com/gsi/client':'';
 const headers={'content-type':'text/html; charset=utf-8','cache-control':'no-store','referrer-policy':'no-referrer','x-content-type-options':'nosniff','cross-origin-opener-policy':'same-origin-allow-popups','content-security-policy':"default-src 'none'; base-uri 'none'; frame-ancestors 'none'; form-action 'none'; script-src 'nonce-"+nonce+"'"+scriptSources+"; style-src 'nonce-"+nonce+"' https://accounts.google.com/gsi/style; frame-src https://accounts.google.com/gsi/; connect-src 'self' https://accounts.google.com/gsi/",...extraHeaders};
 return new Response('<!doctype html><html lang="ko"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>A-4 로그인</title><style nonce="'+nonce+'">:root{color-scheme:light dark}body{font:16px system-ui;background:Canvas;color:CanvasText;margin:0;padding:24px}main{max-width:400px;margin:20vh auto;text-align:center}#google{display:flex;justify-content:center}p{line-height:1.6}a{display:inline-block;padding:16px}a[hidden]{display:none}</style><main>'+content+'</main>'+script+'</html>',{headers});
}

export function mobileSignInCompletePage(extraHeaders={}){
 const nonce=randomToken();
 return page(nonce,'<p role="status">로그인 완료</p>'+returnLink,
  '<script nonce="'+nonce+'">document.getElementById("return").hidden=false;location.replace('+JSON.stringify(appReturn)+');</script>',false,extraHeaders);
}

export async function mobileSignInPage(request,env){
 const id=new URL(request.url).searchParams.get('code');
 const pending=await pendingApp(env,id),nonce=randomToken();
 if(!pending||pending.app_name!=='DOMINION Mobile'||pending.capability!=='inference')
  return page(nonce,'<p>로그인 요청이 만료되었습니다. 앱에서 다시 시작하세요.</p>');
 if(!env.GOOGLE_CLIENT_ID)return page(nonce,'<p>지금은 Google 로그인에 연결할 수 없습니다. 앱에서 다시 시도하세요.</p>');
 const content='<div id="google"></div><p id="status" role="status">Google 계정을 선택하세요.</p>'+returnLink;
 const script='<script nonce="'+nonce+'" src="https://accounts.google.com/gsi/client"></script><script nonce="'+nonce+'">'+
  'const code='+JSON.stringify(id)+',client='+JSON.stringify(env.GOOGLE_CLIENT_ID).replace(/</g,'\\u003c')+',appReturn='+JSON.stringify(appReturn)+';'+
  'const status=document.getElementById("status"),button=document.getElementById("google"),back=document.getElementById("return");let completing=false;'+
  'async function complete(result){if(completing||!result.credential)return;completing=true;button.hidden=true;status.textContent="로그인 중";try{'+
  'const response=await fetch("/v1/auth/mobile/browser/complete",{method:"POST",headers:{"content-type":"application/json"},body:JSON.stringify({id:code,credential:result.credential})});'+
  'if(!response.ok)throw Error("로그인을 완료하지 못했습니다. 다시 시도하세요.");status.textContent="로그인 완료";back.hidden=false;location.replace(appReturn)'+
  '}catch(error){status.textContent=error.message;button.hidden=false;completing=false}}'+
  'if(window.google){google.accounts.id.initialize({client_id:client,nonce:code,callback:complete,use_fedcm_for_prompt:true});'+
  'google.accounts.id.renderButton(button,{theme:"outline",size:"large"});google.accounts.id.prompt()}'+
  'else{status.textContent="Google 로그인에 연결하지 못했습니다. 앱에서 다시 시도하세요."}</script>';
 return page(nonce,content,script,true);
}
