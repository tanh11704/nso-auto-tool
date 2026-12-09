'use strict';
// Tà Thú in the dashboard: settings tab, card status line and the start/stop button (no DOM, no daemon).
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
current={slot:'01',role:'GRINDER',account:{server:'Bokken'},daily:{schedule:false,time:'',returnMap:-1},taThu:{schedule:false,time:'',returnMap:-1},buff:{},loot:{filter:[]},points:{}};
assert.ok(tabs.includes('Tà Thú'),'Tà Thú tab listed');
tab='Tà Thú';featureFields();
const f=$('featureFields'),inputs=all(f,n=>n.tag==='input');
const schedule=inputs.find(i=>i.dataset.path==='taThu.schedule'),time=inputs.find(i=>i.dataset.path==='taThu.time'),map=inputs.find(i=>i.dataset.path==='taThu.returnMap');
assert.ok(schedule&&time&&map,'schedule, time and return map are editable');
assert.equal(time.type,'time','time uses the HH:MM picker');
schedule.checked=true;schedule.onchange();time.value='07:00';time.onchange();map.value='14';map.onchange();
assert.equal(JSON.stringify(current.taThu),JSON.stringify({schedule:true,time:'07:00',returnMap:14}),'values stored in the profile');
assert.match(text(f),/hiệu trưởng/);
current.role='BUFFER';featureFields();
assert.equal(all($('featureFields'),n=>n.dataset?.path?.startsWith('taThu.')).length,0,'a Fan cannot schedule Tà Thú');
assert.match(text($('featureFields')),/Chỉ dành cho ô Đánh quái/);
console.log('PASS Tà Thú tab edits schedule/time/return map for a grinder and explains why a Fan cannot use it');
const base={id:'01',role:'GRINDER',server:'Bokken',network:'shared',state:'RUNNING',desired:true,reason:'GRINDING',rates:{},snapshot:{characterName:'a',map:1,zone:0,taThu:{running:false,remaining:2}},
 daily:{phase:'IDLE'},taThu:{phase:'IDLE',schedule:true,time:'07:00',lastDate:'2026-12-08',lastResult:'NO_QUEST'}};
let card=slotCard(base);
assert.match(text(card),/Tà Thú: tự chạy lúc 07:00 · còn 2 lượt · lần cuối 08\\/12: Không nhận được nhiệm vụ Tà Thú/);
let button=all(card,n=>n.tag==='button').find(b=>b.textContent==='Làm Tà Thú');assert.ok(button&&!button.disabled,'start button on a running grinder');
globalThis.startButton=button;
const running={...base,reason:'TA_THU_QUESTING',snapshot:{...base.snapshot,taThu:{running:true,remaining:1,hasQuest:true}},taThu:{...base.taThu,phase:'QUESTING',rounds:1}};
card=slotCard(running);
assert.match(text(card),/Tà Thú: Đang truy bắt Tà Thú · lần 1 · còn 1 lượt/);
assert.ok(all(card,n=>n.tag==='button').some(b=>b.textContent==='Dừng Tà Thú'),'stop button while hunting');
const busyDaily=slotCard({...base,daily:{phase:'QUESTING'}});
assert.ok(all(busyDaily,n=>n.tag==='button').find(b=>b.textContent==='Làm Tà Thú').disabled,'Tà Thú cannot start beside the daily quests');
assert.equal(activity({...base,reason:'TA_THU_NO_QUEST'}),'Tà Thú: Không nhận được nhiệm vụ Tà Thú (hết lượt hoặc chưa đủ điều kiện) · đang bật lại đánh quái');
assert.equal(taThuResult('REFUSED_TA_THU_NO_TURNS'),'Game từ chối: Hết lượt Truy bắt Tà Thú hôm nay.');
assert.equal(taThuResult('DONE_RETURN_FAILED'),'Hoàn thành (hết lượt hoặc đã đánh xong) · không về được map up');
assert.ok(!all(slotCard({...base,role:'BUFFER'}),n=>n.tag==='button').some(b=>/Tà Thú/.test(b.textContent)),'no Tà Thú button on a Fan');
console.log('PASS card shows schedule, turns left, last result and rounds; start/stop only on a running grinder, not beside daily quests');
`,context);
(async()=>{
 vm.runInContext(`startButton.onclick();`,context);
 await new Promise(r=>setTimeout(r,20));
 assert.equal(JSON.stringify(posts),JSON.stringify([['/api/slots/01/ta-thu',{action:'start'}]]),'button posts the start action');
 console.log('PASS “Làm Tà Thú” posts {action:start} to the slot');
})().catch(e=>{console.error(e);process.exit(1);});
