'use strict';
// Automatic sign-in: the daemon's #token= link, the remembered token, and forgetting it on 401 (no DOM, no daemon).
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
const elements=new Map();
const document={getElementById(id){if(!elements.has(id))elements.set(id,{textContent:'',value:'',hidden:false,addEventListener(){}});return elements.get(id);},addEventListener(){}};
const store=new Map(),replaced=[];
const localStorage={getItem:k=>store.has(k)?store.get(k):null,setItem:(k,v)=>store.set(k,String(v)),removeItem:k=>store.delete(k)};
const location={hash:'',pathname:'/',search:''};
const history={replaceState:(s,t,url)=>{replaced.push(url);location.hash='';}};
let status=200;
const fetch=async()=>({ok:status===200,status,json:async()=>status===200?{}:{error:'UNAUTHORIZED'}});
const context=vm.createContext({document,assert,fetch,localStorage,location,history,console});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
assert.match(vm.runInContext("activity({reason:'WAITING_MAINTENANCE',error:'MAINTENANCE'})",context),/Server bảo trì.*5 phút/);
assert.match(vm.runInContext("errorMessages.MAINTENANCE_TOO_LONG",context),/8 giờ/);
assert.match(vm.runInContext("retryLine({state:'RECONNECTING',nextRetry:300000})",context),/Thử lại lúc/);
// The daemon sends the remaining time (no browser/VPS clock skew); every SSE tick redraws it as a countdown.
assert.match(vm.runInContext("retryLine({state:'RECONNECTING',nextRetry:300000,retryInMs:272400})",context),/^Thử lại sau 4:33 \(lúc /);
assert.match(vm.runInContext("retryLine({state:'RECONNECTING',nextRetry:300000,retryInMs:3723000})",context),/Thử lại sau 1:02:03/);
assert.match(vm.runInContext("retryLine({state:'RECONNECTING',nextRetry:300000,retryInMs:0})",context),/Thử lại sau 0:00/);
assert.equal(vm.runInContext("retryLine({state:'RUNNING',nextRetry:0,retryInMs:0})",context),'');
assert.match(vm.runInContext("activity({reason:'WAITING_SERVER',error:'CONNECT_FAILED',loginMessage:'Máy chủ đang quá tải',snapshot:{}})",context),/Không kết nối được server.*8 giờ.*lỗi gần nhất.*Game báo: “Máy chủ đang quá tải”/);
assert.match(vm.runInContext("errorMessages.SERVER_UNREACHABLE_TOO_LONG",context),/8 giờ/);
assert.match(vm.runInContext("activity({state:'ERROR',reason:'',error:'BAD_PASSWORD',snapshot:{}})",context),/BAD_PASSWORD|mật khẩu/);
const good='ab'.repeat(32),other='cd'.repeat(32);
(async()=>{
 // The page loaded with no link and nothing remembered: the form stays, nothing is sent.
 assert.equal(vm.runInContext('autoSignIn()',context),null);
 // Replace the real sign-in (it builds the whole workspace) with a recorder.
 vm.runInContext('globalThis.calls=[];signIn=async(v,silent)=>{calls.push([v,silent]);return true;};',context);
 location.hash='#token='+good;vm.runInContext('autoSignIn()',context);
 assert.deepEqual(JSON.parse(JSON.stringify(context.calls)),[[good,false]],'link token signs in and reports a stale link');
 assert.deepEqual(replaced,['/'],'token removed from the address bar');assert.equal(location.hash,'');
 store.set('nso.farm.token',other);vm.runInContext('calls.length=0;autoSignIn()',context);
 assert.deepEqual(JSON.parse(JSON.stringify(context.calls)),[[other,true]],'remembered token signs in quietly');
 for(const bad of ['#token=xyz','#token='+good+'&x=1','#foo='+good]){location.hash=bad;store.clear();vm.runInContext('calls.length=0;autoSignIn()',context);assert.equal(context.calls.length,0,'ignored '+bad);}
 console.log('PASS the daemon link signs in and leaves the address bar; a remembered token signs in quietly; malformed links are ignored');
 location.hash='';store.set('nso.farm.token','cookie');
 vm.runInContext('calls.length=0;autoSignIn()',context);
 assert.deepEqual(JSON.parse(JSON.stringify(context.calls)),[['cookie',true]]);
 assert.equal(vm.runInContext("token='cookie';authHeader()",context),'Session');
 console.log('PASS browser auto-login uses a marker, not a bearer credential');
 // rememberToken / 401: a daemon restart makes the stored token useless, so it is forgotten.
 vm.runInContext(`rememberToken('${good}')`,context);assert.equal(store.get('nso.farm.token'),good);
 vm.runInContext(`token='${good}'`,context);status=401;
 await assert.rejects(vm.runInContext("api('slots')",context),{message:'UNAUTHORIZED'});
 assert.equal(store.has('nso.farm.token'),false,'stale token kept after 401');
 vm.runInContext("report(Error('UNAUTHORIZED'))",context);assert.match(elements.get('error').textContent,/hết hạn/);
 console.log('PASS a 401 forgets the remembered token and explains that the daemon restarted');
})().catch(e=>{console.error(e);process.exit(1);});
