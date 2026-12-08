'use strict';
// "Xem game": FPS choice (remembered) drives the frame timer; zoom toggles a full-screen stage and Esc leaves it first.
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){this.tag=tag;this.children=[];this.dataset={};this.attributes={};this.textContent='';this.value='';this.hidden=false;
  const set=new Set();this.classList={add:c=>set.add(c),remove:c=>set.delete(c),toggle:(c,on)=>{(on??!set.has(c))?set.add(c):set.delete(c);},contains:c=>set.has(c)};}
 append(...n){this.children.push(...n);}replaceChildren(...n){this.children=n;}setAttribute(k,v){this.attributes[k]=v;}removeAttribute(k){delete this.attributes[k];}addEventListener(){}focus(){}
}
const elements=new Map(),listeners={};
const document={getElementById(id){if(!elements.has(id))elements.set(id,new Element('div'));return elements.get(id);},createElement:t=>new Element(t),querySelector:()=>null,
 addEventListener(type,fn){(listeners[type]||=[]).push(fn);},fullscreenElement:null};
const store=new Map([['nso.farm.fps','10']]);
const localStorage={getItem:k=>store.get(k)??null,setItem:(k,v)=>store.set(k,v)};
const timers=[];const setInterval=(fn,ms)=>{timers.push(ms);return timers.length;};const clearInterval=()=>{};
const fetch=async()=>({ok:false,status:404,json:async()=>({})});
const context=vm.createContext({document,localStorage,setInterval,clearInterval,setTimeout,fetch,console,URL});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
vm.runInContext(`current={slot:'01'};showGame(true);`,context);
const select=elements.get('fps');
assert.deepEqual(select.children.map(o=>o.value),['1','2','5','10','15'],'preset FPS options');
assert.equal(select.value,'10','remembered FPS restored');
assert.equal(timers.at(-1),100,'10 FPS polls every 100 ms');
assert.match(elements.get('fpsNote').textContent,/10 lần\/giây.*tốn CPU/);
select.value='1';select.onchange();
assert.equal(store.get('nso.farm.fps'),'1','choice stored');assert.equal(timers.at(-1),1000,'timer restarted at 1 FPS');
console.log('PASS FPS presets restore the saved choice and restart the frame timer');
const stage=document.getElementById('gameStage');
elements.get('zoom').onclick();assert.ok(stage.classList.contains('zoomed'),'zoom on');
for(const fn of listeners.keydown)fn({key:'Escape'});
assert.ok(!stage.classList.contains('zoomed'),'Esc leaves zoom');
assert.notEqual(document.getElementById('panel').hidden,true,'first Esc does not close the panel');
elements.get('gameFrame').ondblclick();assert.ok(stage.classList.contains('zoomed'),'double click zooms');
vm.runInContext(`showGame(false);`,context);assert.ok(!stage.classList.contains('zoomed'),'leaving the tab unzooms');
console.log('PASS zoom fills the screen; Esc and leaving the tab exit it before the panel closes');
vm.runInContext(`unsupported=new Set();grinderRequired=new Set();slots=[];current={slot:'01',role:'GRINDER',account:{server:'Bokken'},display:{screen:'176x220',hideHud:false},buff:{},loot:{filter:[]},points:{},daily:{}};tab='Màn hình';featureFields();`,context);
const walk=(n,out=[])=>{if(n&&typeof n==='object'){out.push(n);for(const c of n.children||[])walk(c,out);}return out;};
const nodes=walk(document.getElementById('featureFields'));
const size=nodes.find(n=>n.tag==='select'&&n.dataset.path==='display.screen'),hud=nodes.find(n=>n.tag==='input'&&n.dataset.path==='display.hideHud');
assert.ok(size&&hud,'screen size and hide-HUD controls');
assert.deepEqual(size.children.map(o=>o.value),['176x220','240x320','360x640','480x640','480x800','640x360','800x480','1280x720'],'same presets as the daemon');
size.value='800x480';size.onchange();hud.checked=true;hud.onchange();
assert.equal(JSON.stringify(vm.runInContext('current.display',context)),JSON.stringify({screen:'800x480',hideHud:true}),'stored in the profile');
console.log('PASS Màn hình tab edits the screen size preset and the hide-HUD option');
