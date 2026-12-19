'use strict';
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){this.tag=tag;this.children=[];this.dataset={};this.textContent='';this.value='';this.classList={add(){},remove(){},toggle(){}};}
 append(...nodes){this.children.push(...nodes);}
 replaceChildren(...nodes){this.children=nodes;}
 addEventListener(){}
}
const elements=new Map();
const document={getElementById(id){if(!elements.has(id))elements.set(id,new Element('div'));return elements.get(id);},createElement(tag){return new Element(tag);},querySelector(){return null;},addEventListener(){}};
const context=vm.createContext({document,assert,console});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
vm.runInContext(`
current={slot:'01',role:'BUFFER',account:{server:'Bokken'},buff:{targetSlots:[],targetSlot:''}};
slots=[{id:'01',server:'Bokken',snapshot:{}},{id:'02',server:'Bokken',snapshot:{characterName:'fighter'}},{id:'03',server:'Bokken',snapshot:{}},{id:'04',server:'Tessen',snapshot:{}}];
const parent=el('div');targetCheckboxes(parent);
function descendants(node){return [node,...(node.children||[]).flatMap(descendants)];}
const checks=descendants(parent).filter(n=>n.type==='checkbox');
assert.equal(checks.length,2);assert.equal(checks.every(n=>!n.checked),true);
checks[0].checked=true;checks[0].onchange();checks[1].checked=true;checks[1].onchange();
assert.equal(current.buff.targetSlots.join(','),'02,03');assert.equal(current.buff.returnAfterBuff,true);
checks[0].checked=false;checks[0].onchange();assert.equal(current.buff.targetSlots.join(','),'03');
console.log('PASS UI offers only other same-server slots; selecting/unselecting checkboxes updates the explicit list');
const holder=el('div'),before=featureFields;let order;
featureFields=()=>{};
buffSkillList(holder,'Ô 03',[{id:10,name:'A'},{id:67,name:'B'}],[10,67],v=>order=v,false);
descendants(holder).find(n=>n.title==='Nâng ưu tiên ID 67').onclick();
featureFields=before;assert.equal(order.join(','),'67,10');
console.log('PASS Plan D per-target skill priority controls');
current=null;slots=[{id:'01',role:'BUFFER',server:'Bokken',network:'shared',state:'RUNNING',reason:'BUFF_STATION',uptimeSeconds:0,snapshot:{sharedTargetSlot:'03',sharedTargetMap:15,sharedTargetZone:7,remainingTargets:2}}];render();
function contents(node){return typeof node==='string'?node:node.textContent+' '+node.children.map(contents).join(' ');}
const text=contents($('cards')).replace(/\\s+/g,' ');assert.match(text,/Đang tới Ô 03/);assert.match(text,/Map 15/);assert.match(text,/Khu 7/);assert.match(text,/Còn 2 mục tiêu/);
console.log('PASS dashboard renders current target, map, zone and remaining target count');
`,context);
