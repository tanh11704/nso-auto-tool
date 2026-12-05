'use strict';
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
const elements=new Map(),requests=[];
const document={getElementById(id){if(!elements.has(id))elements.set(id,{textContent:'',value:'',addEventListener(){}});return elements.get(id);},addEventListener(){}};
const context=vm.createContext({document,assert,requests,Headers,fetch:async(url,options)=>{
 new Headers(options.headers);requests.push({url,options});return {ok:true,json:async()=>({ready:true})};
}});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
(async()=>{
 await vm.runInContext(`(async()=>{
  for(const bad of ['mật khẩu','cat /private/tmp/nso-farm-demo/token','“'+'a'.repeat(64)+'”','a'.repeat(32)+'\\n'+'a'.repeat(32),'a'.repeat(63),'a'.repeat(64)+'\\u200b','']){
   token=bad;await assert.rejects(api('info'),{message:'INVALID_ACCESS_TOKEN'});
  }
  assert.equal(requests.length,0);
  report(Error('INVALID_ACCESS_TOKEN'));assert.match($('error').textContent,/64 ký tự/);
  token='a'.repeat(64);assert.equal((await api('info')).ready,true);
  assert.equal(requests.length,1);assert.equal(requests[0].options.headers.Authorization,'Bearer '+'a'.repeat(64));
 })()`,context);
 console.log('PASS invalid Unicode, pasted commands, control characters and malformed tokens are rejected before fetch with a clear message');
 console.log('PASS the exact valid token is sent unchanged in an accepted Authorization header');
})().catch(error=>{console.error(error);process.exitCode=1;});
