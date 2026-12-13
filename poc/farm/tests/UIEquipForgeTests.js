'use strict';
// Smart equip scoring UI + Auto đập đồ tab + backward-compatible "Mở Đập đồ trong app" button (no DOM, no daemon).
const fs=require('node:fs'),path=require('node:path'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){
  this.tag=tag;this.children=[];this.dataset={};this.attributes={};this.textContent='';this.value='';this.hidden=false;this.open=false;this.style={};
  const set=new Set();
  this.classList={add(...c){c.forEach(x=>set.add(x));},remove(...c){c.forEach(x=>set.delete(x));},toggle(c,on){if(on===undefined?!set.has(c):on)set.add(c);else set.delete(c);},contains(c){return set.has(c);}};
 }
 append(...nodes){for(const n of nodes)if(n&&typeof n==='object')n.parentElement=this;this.children.push(...nodes);}
 prepend(...nodes){this.children.unshift(...nodes);}
 appendChild(n){this.append(n);return n;}
 replaceChildren(...nodes){this.children=nodes;}
 setAttribute(k,v){this.attributes[k]=v;}
 removeAttribute(k){delete this.attributes[k];}
 addEventListener(){}
 closest(){return this;}
 focus(){}
}
const elements=new Map(),body=new Element('body');
const document={body,getElementById(id){if(!elements.has(id))elements.set(id,new Element('div'));return elements.get(id);},createElement:t=>new Element(t),querySelector:()=>null,addEventListener(){}};
const all=(node,pred,out=[])=>{if(node&&typeof node==='object'){if(pred(node))out.push(node);for(const c of node.children||[])all(c,pred,out);}return out;};
const text=node=>{const out=[];const walk=n=>{if(typeof n==='string'){out.push(n);return;}if(n&&typeof n==='object'){out.push(n.textContent);for(const c of n.children||[])walk(c);}};walk(node);return out.join(' ');};
const calls=[];
const fetch=async(url,init={})=>{
 calls.push([url,init.method||'GET',init.body?JSON.parse(init.body):null]);
 if(url.endsWith('/profile'))return {ok:true,json:async()=>JSON.parse(init.body||'{}')};
 if(url.endsWith('/forge'))return {ok:true,json:async()=>({running:true,phase:'OPENING',attempts:0,successes:0,failures:0})};
 if(url==='/api/slots')return {ok:true,json:async()=>[]};
 return {ok:true,json:async()=>({})};
};
const context=vm.createContext({document,assert,console,all,text,fetch,calls,setTimeout:()=>0,setInterval:()=>0,clearInterval(){}});
vm.runInContext(fs.readFileSync(path.join(__dirname,'../resources/farm/app.js'),'utf8'),context);

(async()=>{
 // 1. Smart equip UI in Lên cấp tab
 vm.runInContext(`
  token='a'.repeat(64);unsupported=new Set();grinderRequired=new Set();slots=[];gameData.Bokken=null;
  current={slot:'01',role:'GRINDER',account:{server:'Bokken'},progression:{enabled:false,bands:[],checkEverySeconds:60},support:{deathLimitPerHour:0,onDeathLimit:'NOTIFY'},points:{autoPotential:false,autoSkill:false,potentialPlan:{str:0,agi:0,vit:0,chakra:0}},combat:{skillBar:[],autoLearn:false},equip:{autoEquip:true,rule:'SUSTAIN_MP_HP',allowUpgradeLoss:false,keepHpMp:true,mpWeight:3,hpWeight:2,atkWeight:2,defWeight:1,minScoreGain:1},newCharacter:{enabled:false,untilLevel:20,school:3}};
  tab='Lên cấp';featureFields();
  const input=p=>all($('featureFields'),n=>n.dataset?.path===p)[0];
  assert.equal(input('equip.rule').value,'SUSTAIN_MP_HP');
  assert.ok(input('equip.keepHpMp'),'keepHpMp toggle visible under SUSTAIN_MP_HP');
  assert.equal(Number(input('equip.mpWeight').value),3);
  input('equip.mpWeight').value='5';input('equip.mpWeight').onchange();
  assert.equal(current.equip.mpWeight,5);
  input('equip.rule').value='LEVEL_HIGHER';input('equip.rule').onchange();
  assert.equal(current.equip.rule,'LEVEL_HIGHER');
  assert.equal(input('equip.keepHpMp'),undefined,'weights hidden when LEVEL_HIGHER is selected');
  console.log('PASS equip UI edits SUSTAIN_MP_HP, keepHpMp, weights and hides weights on LEVEL_HIGHER');
 `,context);

 // 2. Đập đồ tab: keeps "Mở Đập đồ trong app" first AND exposes Auto Đập đồ settings & manual start
 await vm.runInContext(`(async()=>{
  let opened='';showApp=entry=>{opened=entry;};
  slots=[{id:'01',role:'GRINDER',server:'Bokken',state:'RUNNING',desired:true,appControl:false,snapshot:{forge:{running:false,phase:'IDLE',attempts:2,successes:1,failures:1,lastReason:'FORGE_DONE'}}}];
  tab='Đập đồ';featureFields();
  const buttons=all($('featureFields'),n=>n.tag==='button');
  assert.equal(buttons[0].textContent,'Mở Đập đồ trong app','first button must remain manual app shortcut for UIAppTests compatibility');
  buttons[0].onclick();assert.equal(opened,'upgrade');

  const input=p=>all($('featureFields'),n=>n.dataset?.path===p)[0];
  input('forge.enabled').checked=true;input('forge.enabled').onchange();
  input('forge.runAtVillage').checked=true;input('forge.runAtVillage').onchange();
  input('forge.targetLevel').value='6';input('forge.targetLevel').onchange();
  input('forge.minSuccessPercent').value='85';input('forge.minSuccessPercent').onchange();
  const kindArmor=all($('featureFields'),n=>n.dataset?.forgeKind==='2')[0];
  kindArmor.checked=true;kindArmor.onchange();
  assert.equal(current.forge.enabled,true);
  assert.equal(current.forge.runAtVillage,true);
  assert.equal(current.forge.targetLevel,6);
  assert.equal(current.forge.minSuccessPercent,85);
  assert.deepEqual(current.forge.itemKinds,[1,2]);
  assert.match(text($('featureFields')),/đã thử 2 lần/);

  const startForgeBtn=buttons.find(b=>b.textContent==='Chạy auto đập đồ ngay');
  assert.ok(startForgeBtn,'manual forge start button shown on running non-viewer slot');
  await startForgeBtn.onclick();
  assert.ok(calls.some(([u,m,b])=>u==='/api/slots/01/forge'&&m==='POST'&&b.action==='start'),'posts start to /api/slots/01/forge');

  setViewer(true);featureFields();
  assert.ok(!all($('featureFields'),n=>n.tag==='button').some(b=>b.textContent==='Chạy auto đập đồ ngay'),'viewer cannot trigger forge');
  console.log('PASS Đập đồ tab preserves manual app button, edits forge settings, starts forge and respects viewer mode');
 })()`,context);
})().catch(e=>{console.error(e);process.exit(1);});
