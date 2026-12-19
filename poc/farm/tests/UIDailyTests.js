'use strict';
// Daily quests in the dashboard: settings tab, card status line and the start/stop button (no DOM, no daemon).
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){this.tag=tag;this.children=[];this.dataset={};this.attributes={};this.textContent='';this.value='';this.classList={add(){},remove(){},toggle(){}};}
 append(...nodes){for(const n of nodes)if(n&&typeof n==='object')n.parentElement=this;this.children.push(...nodes);}
 appendChild(n){this.append(n);return n;}
 replaceChildren(...nodes){this.children=nodes;}
 setAttribute(k,v){this.attributes[k]=v;}
 removeAttribute(k){delete this.attributes[k];}
 addEventListener(){}
 closest(){return this;}
 focus(){}
}
const elements=new Map();
const document={getElementById(id){if(!elements.has(id))elements.set(id,new Element('div'));return elements.get(id);},createElement(tag){return new Element(tag);},querySelector(){return null;},addEventListener(){}};
const all=(node,pred,out=[])=>{if(node&&typeof node==='object'){if(pred(node))out.push(node);for(const c of node.children||[])all(c,pred,out);}return out;};
// line() appends plain strings next to elements; the stand-in DOM keeps them as children, so read both.
const text=node=>{const out=[];const walk=n=>{if(typeof n==='string'){out.push(n);return;}if(n&&typeof n==='object'){out.push(n.textContent);for(const c of n.children||[])walk(c);}};walk(node);return out.join(' ');};
const posts=[];
const fetch=async(url,init={})=>{
 if(init.method==='POST'){posts.push([url,JSON.parse(init.body)]);return {ok:true,json:async()=>({phase:'STARTING'})};}
 if(url==='/api/slots')return {ok:true,json:async()=>[]};
 return {ok:false,status:404,json:async()=>({error:'CATALOG_NOT_AVAILABLE'})};
};
const context=vm.createContext({document,assert,console,all,text,fetch,setTimeout});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
vm.runInContext(`
daemonTime={timeZone:'Asia/Ho_Chi_Minh',serverTime:Date.parse('2026-12-08T23:00:00Z')};assert.ok(scheduleLabel().includes('Asia/Ho_Chi_Minh, hiện 06:00'));token='a'.repeat(64);unsupported=new Set();grinderRequired=new Set();slots=[];gameData.Bokken=null;
current={slot:'01',role:'GRINDER',account:{server:'Bokken'},daily:{schedule:false,time:'',returnMap:-1},buff:{},loot:{filter:[]},points:{}};
tab='NV hằng ngày';featureFields();
const f=$('featureFields'),inputs=all(f,n=>n.tag==='input');
const schedule=inputs.find(i=>i.dataset.path==='daily.schedule'),time=inputs.find(i=>i.dataset.path==='daily.time'),map=inputs.find(i=>i.dataset.path==='daily.returnMap');
assert.ok(schedule&&time&&map,'schedule, time and return map are editable');
assert.equal(time.type,'time','time uses the HH:MM picker');
schedule.checked=true;schedule.onchange();time.value='06:30';time.onchange();map.value='14';map.onchange();
assert.equal(JSON.stringify(current.daily),JSON.stringify({schedule:true,time:'06:30',returnMap:14}),'values stored in the profile');
assert.match(text(f),/tối đa 20 lượt/);
current.role='BUFFER';featureFields();
assert.equal(all($('featureFields'),n=>n.dataset?.path?.startsWith('daily.')).length,0,'a Fan cannot schedule daily quests');
assert.match(text($('featureFields')),/Chỉ dành cho ô Đánh quái/);
console.log('PASS daily tab edits schedule/time/return map for a grinder and explains why a Fan cannot use it');
const base={id:'01',role:'GRINDER',server:'Bokken',network:'shared',state:'RUNNING',desired:true,reason:'GRINDING',rates:{},snapshot:{characterName:'a',map:1,zone:0},
 daily:{phase:'IDLE',schedule:true,time:'06:30',lastDate:'2026-12-08',lastResult:'DONE'}};
let card=slotCard(base);assert.ok(all(slotCard({...base,grindStopped:true}),n=>n.tag==='button').some(b=>b.textContent==='Bắt đầu lại'),'manual restart after death limit');assert.match(text(slotCard({...base,bagFull:true,snapshot:{...base.snapshot,bagFree:1,bagSize:24}})),/Hành trang: 1\\/24 ô trống/);
assert.match(text(card),/NV hằng ngày: tự chạy lúc 06:30 · lần cuối 08\\/12: Hoàn thành/);
let button=all(card,n=>n.tag==='button').find(b=>b.textContent==='Làm NV ngày');assert.ok(button,'start button on a running grinder');
globalThis.startButton=button;
const running={...base,reason:'DAILY_QUESTING',snapshot:{...base.snapshot,daily:{running:true,count:7}},daily:{...base.daily,phase:'QUESTING'}};
card=slotCard(running);
assert.match(text(card),/NV hằng ngày: Đang làm nhiệm vụ hằng ngày · lượt 7\\/20/);
assert.ok(all(card,n=>n.tag==='button').some(b=>b.textContent==='Dừng NV ngày'),'stop button while questing');
assert.equal(activity({...base,reason:'DAILY_STALLED'}),'Nhiệm vụ hằng ngày: Dừng: 10 phút không tiến triển (đầy hành trang hoặc loại nhiệm vụ auto chưa làm được) · đang bật lại đánh quái');
assert.equal(dailyResult('REFUSED_NOT_IN_GAME'),'Game từ chối: Chờ nhân vật vào game.');
assert.equal(dailyResult('DONE_RETURN_FAILED'),'Hoàn thành · không về được map up');
assert.ok(!all(slotCard({...base,role:'BUFFER'}),n=>n.tag==='button').some(b=>/NV ngày/.test(b.textContent)),'no daily button on a Fan');
assert.ok(!all(slotCard({...base,state:'LOGGING_IN'}),n=>n.tag==='button').some(b=>/NV ngày/.test(b.textContent)),'no daily button before the slot runs');
console.log('PASS card shows schedule, last result and live quest count; start/stop only on a running grinder');
`,context);
(async()=>{
 vm.runInContext(`startButton.onclick();`,context);
 await new Promise(r=>setTimeout(r,20));
 assert.equal(JSON.stringify(posts),JSON.stringify([['/api/slots/01/daily',{action:'start'}]]),'button posts the start action');
 console.log('PASS “Làm NV ngày” posts {action:start} to the slot');
 await vm.runInContext("restartStoppedGrind('01')",context);assert.equal(JSON.stringify(posts.slice(-2)),JSON.stringify([['/api/slots/01/stop',{}],['/api/slots/01/start',{}]]),'manual restart stops before starting');
 console.log('PASS death-limit restart explicitly stops then starts the slot');
})().catch(e=>{console.error(e);process.exit(1);});
