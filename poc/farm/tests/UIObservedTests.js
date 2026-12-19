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
const plan={str:10,agi:20,vit:30,chakra:40};
const bands=[{minLevel:46,maxLevel:50,map:2,zone:-1}];
const fetch=async(url,init={})=>{calls.push([url,init.method,init.body&&JSON.parse(init.body)]);let data={};
 if(url.includes('/point-templates/'))data=plan;
 else if(url.endsWith('/propose'))data={bands,reviewRequired:true};
 else if(url.endsWith('/profile'))data={account:{server:'Bokken'},progression:{bands}};
 else if(url.includes('/observed/'))data={shops:[{item:901,currency:'YEN',price:10}],books:[],equipment:[],blocked:[]};
 else if(url.endsWith('/app'))data={control:true,fields:[],actions:[],entries:[],observation:{enabled:true,status:'READY'}};
 return {ok:true,json:async()=>data};};
const context=vm.createContext({document,assert,console,all,text,fetch,setTimeout});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
vm.runInContext(`
token='a'.repeat(64);unsupported=new Set();grinderRequired=new Set();tab='Lên cấp';
current={slot:'01',role:'GRINDER',account:{server:'Bokken'},progression:{enabled:false,bands:[],checkEverySeconds:60},support:{deathLimitPerHour:0,onDeathLimit:'NOTIFY',autoBuyPotion:false},points:{autoPotential:false,autoSkill:false,potentialPlan:{str:0,agi:0,vit:0,chakra:0}},combat:{skillBar:[],autoLearn:false},equip:{autoEquip:false,rule:'LEVEL_HIGHER'},newCharacter:{enabled:false,untilLevel:20,school:6}};
slots=[{id:'02',role:'GRINDER',server:'Bokken'},{id:'03',role:'GRINDER',server:'Tessen'}];gameData.Bokken={maps:[{id:2,name:'Rừng fixture'}],items:[{id:0,name:'Cuốn sách fixture',description:'Mô tả do server gửi'}]};mapMeasurements.Bokken={rows:[{map:2,minLevel:46,maxLevel:50,fingerprint:'a'.repeat(64),configLabel:'Cùng trang bị, không Quạt',expPerHour:100,minutes:10,deathsPerHour:0}]};featureFields();
const button=label=>all($('featureFields'),n=>n.tag==='button'&&n.textContent===label)[0];
const input=path=>all($('featureFields'),n=>n.dataset?.path===path)[0];
assert.equal(current.support.potion.monitor,false);assert.equal(current.support.autoBuyPotion,false);assert.equal(current.equip.allowUpgradeLoss,false);
button('Thêm sách vào danh sách trắng').onclick();assert.equal(current.combat.books.length,1);assert.equal(current.combat.books[0].school,6);assert.match(text($('featureFields')),/Mô tả do server gửi/);
input('support.foodPurchase.maxUnitPrice').value='100';input('support.foodPurchase.maxUnitPrice').onchange();assert.equal(current.support.foodPurchase.maxUnitPrice,100);
input('combat.autoSkillOrder').value='AREA';input('combat.autoSkillOrder').onchange();assert.equal(current.combat.autoSkillOrder,'AREA');
assert.match(text($('featureFields')),/Chưa đủ dữ liệu sát thương/);
console.log('PASS observation UI: purchase/monitor opt-in, explicit caps, school-specific book whitelist, descriptions, area priority without fake DPS');
`,context);
(async()=>{
 await vm.runInContext("button('Đề xuất bảng từ số liệu').onclick()",context);vm.runInContext(`assert.equal(current.progression.bands.length,0,'proposal must remain a preview');assert.match(text($('featureFields')),/cần bạn duyệt/);button('Dùng bảng đề xuất').onclick();assert.equal(current.progression.bands[0].map,2);assert.equal(current.progression.enabled,false,'proposal must not enable farming');`,context);
 await vm.runInContext("button('Chép bảng từ ô khác').onclick()",context);assert.ok(calls.some(([url])=>url==='/api/slots/02/profile'));
 await vm.runInContext("button('Nạp mẫu tiềm năng').onclick()",context);vm.runInContext(`assert.equal(current.points.potentialPlan.chakra,40);`,context);
 await vm.runInContext("button('Lưu mẫu tiềm năng').onclick()",context);assert.ok(calls.some(([url,method,body])=>url==='/api/point-templates/Bokken/6'&&method==='PUT'&&body.chakra===40));
 await vm.runInContext("button('Xem dữ liệu ghi nhận').onclick()",context);vm.runInContext(`assert.match(text($('featureFields')),/YEN 10/);`,context);
 vm.runInContext(`renderApp({control:true,fields:[],actions:[],entries:[],observation:{enabled:false,status:'OFF'}});`,context);await elements.get('appRecord').onclick();assert.ok(calls.some(([url,method,body])=>url==='/api/slots/01/app'&&method==='POST'&&body.op==='record'&&body.enabled===true));assert.equal(elements.get('appRecord').textContent,'Dừng ghi nhận');
 console.log('PASS proposal review before apply/save, same-server copy, per-school point templates and explicit recording toggle');
})().catch(e=>{console.error(e);process.exit(1);});
