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
const calls=[];
const fetch=async(url,init={})=>{calls.push([url,init.method,init.body]);if(url.includes('/api/catalog/'))return {ok:false,status:404,json:async()=>({error:'CATALOG_NOT_AVAILABLE'})};return {ok:true,json:async()=>url.includes('map-stats')?{rows:[{map:2,minLevel:46,maxLevel:50,expPerHour:1200,deathsPerHour:1.5,minutes:8}]}:{enabled:false,bands:[{minLevel:1,maxLevel:50,map:2,zone:-1}],checkEverySeconds:90}};};
const context=vm.createContext({document,assert,console,all,text,fetch,setTimeout});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
vm.runInContext(`
token='a'.repeat(64);unsupported=new Set(['support.autoBuyPotion','equip.autoEquip','combat.autoLearn']);grinderRequired=new Set();
current={slot:'01',role:'GRINDER',account:{server:'Bokken'},progression:{enabled:false,bands:[],checkEverySeconds:60},support:{deathLimitPerHour:0,onDeathLimit:'NOTIFY',autoBuyPotion:false},points:{autoPotential:false,autoSkill:false,potentialPlan:{str:0,agi:0,vit:0,chakra:0}},combat:{skillBar:[],autoLearn:false},equip:{autoEquip:false,rule:'LEVEL_HIGHER'},newCharacter:{enabled:false,untilLevel:20,school:0}};
assert.ok(tabs.includes('Lên cấp'));tab='Lên cấp';featureFields();
const findButton=label=>all($('featureFields'),n=>n.tag==='button'&&n.textContent===label)[0];
const input=path=>all($('featureFields'),n=>n.dataset?.path===path)[0];
findButton('Thêm khung cấp').onclick();assert.equal(current.progression.bands.length,1);assert.equal(current.progression.bands[0].map,0,'no remembered map table');
let enabled=input('progression.enabled');enabled.checked=true;enabled.onchange();assert.equal(current.progression.enabled,true);
let map=input('progression.bands.0.map');map.value='2';map.onchange();assert.equal(current.progression.bands[0].map,2);
let min=input('progression.bands.0.minLevel'),max=input('progression.bands.0.maxLevel');min.value='46';min.onchange();max=input('progression.bands.0.maxLevel');max.value='50';max.onchange();
current.support.onDeathLimit='LOWER_MAP';featureFields();assert.equal(input('support.onDeathLimit').value,'LOWER_MAP');
assert.match(text($('featureFields')),/Chưa có số liệu/);
for(const path of ['support.autoBuyPotion','equip.autoEquip','combat.autoLearn'])assert.equal(input(path).disabled,true,'unsupported control is locked: '+path);
current.support.autoBuyPotion=true;featureFields();assert.equal(input('support.autoBuyPotion').disabled,false,'stored unsupported value can be cleared');input('support.autoBuyPotion').checked=false;input('support.autoBuyPotion').onchange();
let potential=input('points.potentialPlan.chakra');potential.value='100';potential.onchange();assert.equal(current.points.potentialPlan.chakra,100);
let ids=all($('featureFields'),n=>n.dataset?.skillIds)[0];ids.value='2, 3';ids.onchange();assert.equal(JSON.stringify(current.combat.skillBar),'[2,3]','skill IDs must be numbers');
featureFields();let mode=all($('featureFields'),n=>n.dataset?.skillMode)[0];mode.value='AUTO';mode.onchange();assert.equal(current.combat.skillBar,'AUTO');
gameData.Bokken={maps:[{id:2,name:'Map khảo sát'}]};featureFields();map=input('progression.bands.0.map');assert.equal(map.tag,'select');assert.match(text(map),/Map khảo sát/);
console.log('PASS progression tab edits bands/maps/points/skills; unsupported actions locked; catalog map names');
`,context);
(async()=>{
 await vm.runInContext('refreshMapMeasurements()',context);vm.runInContext(`assert.match(text($('featureFields')),/1.5 chết\\/giờ/);assert.match(text($('featureFields')),/8.0 phút/);assert.equal(current.progression.bands[0].map,2,'advice must not mutate bands');`,context);
 await vm.runInContext('progressionTemplate(true)',context);assert.ok(calls.some(([url,method,body])=>url==='/api/progression/Bokken'&&method==='PUT'&&JSON.parse(body).bands.length===1));
 await vm.runInContext('progressionTemplate(false)',context);vm.runInContext(`assert.equal(current.progression.enabled,true,'template load preserves explicit slot enabled flag');assert.equal(current.progression.checkEverySeconds,90);`,context);
 vm.runInContext(`findButton('Xoá khung').onclick();assert.equal(current.progression.bands.length,0);current.role='BUFFER';featureFields();assert.match(text($('featureFields')),/Chỉ dành cho ô Đánh quái/);assert.equal(all($('featureFields'),n=>n.dataset?.path?.startsWith('progression.')).length,0);`,context);
 console.log('PASS progression stats remain advisory; server template save/load, row deletion and grinder-only UI');
})().catch(e=>{console.error(e);process.exit(1);});
