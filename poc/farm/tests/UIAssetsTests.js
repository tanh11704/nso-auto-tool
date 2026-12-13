'use strict';
// Dashboard visual assets integrity, CSP-safe /assets references, and UI image placement (no DOM, no daemon).
const fs=require('node:fs'),path=require('node:path'),vm=require('node:vm'),assert=require('node:assert/strict');
const farmDir=path.join(__dirname,'../resources/farm');
const assetsDir=path.join(farmDir,'assets');

const EXPECTED_ASSETS=[
 'brand-logo.png',
 'hero-login.png',
 'workspace-banner.png',
 'empty-slots.png',
 'forge-banner.png',
 'class-1-kiem.png',
 'class-2-tieu.png',
 'class-3-kunai.png',
 'class-4-cung.png',
 'class-5-dao.png',
 'class-6-quat.png',
 'class-6-quat-buff.png'
];

// 1. All 12 PNG files + PROMPTS.md exist and have valid PNG signatures
const PNG_MAGIC=Buffer.from([0x89,0x50,0x4e,0x47,0x0d,0x0a,0x1a,0x0a]);
for(const file of EXPECTED_ASSETS){
 const p=path.join(assetsDir,file);
 assert.ok(fs.existsSync(p),'missing asset '+file);
 const buf=fs.readFileSync(p);
 assert.ok(buf.length>1024,'asset too small: '+file);
 assert.ok(buf.subarray(0,8).equals(PNG_MAGIC),'invalid PNG header: '+file);
}
assert.ok(fs.existsSync(path.join(assetsDir,'PROMPTS.md')),'PROMPTS.md missing');

// 2. Every /assets/* reference in index.html, style.css, app.js exists on disk
for(const src of ['index.html','style.css','app.js']){
 const content=fs.readFileSync(path.join(farmDir,src),'utf8');
 for(const m of content.matchAll(/\/assets\/([a-z0-9._-]+\.(?:png|webp|jpg|jpeg|svg))/g)){
  assert.ok(fs.existsSync(path.join(assetsDir,m[1])),src+' references missing asset /assets/'+m[1]);
 }
}
const html=fs.readFileSync(path.join(farmDir,'index.html'),'utf8');
assert.ok(html.includes('/assets/brand-logo.png'),'index.html wires brand-logo');
assert.ok(html.includes('/assets/hero-login.png'),'index.html wires hero-login');
assert.ok(html.includes('/assets/workspace-banner.png'),'index.html wires workspace-banner');
console.log('PASS all 12 PNG assets + PROMPTS.md verified and referenced safely');

// 3. UI renderers emit expected <img> elements while keeping controls intact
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
const fetch=async()=>({ok:true,json:async()=>({})});
const context=vm.createContext({document,assert,console,all,fetch,setTimeout:()=>0,setInterval:()=>0,clearInterval(){}});
vm.runInContext(fs.readFileSync(path.join(farmDir,'app.js'),'utf8'),context);

vm.runInContext(`
 token='a'.repeat(64);unsupported=new Set();grinderRequired=new Set();
 const kunaiCard=slotCard({id:'01',role:'GRINDER',server:'Bokken',network:'shared',state:'RUNNING',desired:true,snapshot:{characterName:'Satoshi',school:3,level:45},daily:{phase:'IDLE'},taThu:{phase:'IDLE'}});
 const fanCard=slotCard({id:'02',role:'BUFFER',server:'Bokken',network:'shared',state:'RUNNING',desired:true,snapshot:{characterName:'Yumi',school:6,level:40},daily:{phase:'IDLE'},taThu:{phase:'IDLE'}});
 const kunaiImgs=all(kunaiCard,n=>n.tag==='img').map(i=>i.src);
 const fanImgs=all(fanCard,n=>n.tag==='img').map(i=>i.src);
 assert.equal(kunaiImgs.join(','),'/assets/class-3-kunai.png');
 assert.equal(fanImgs.join(','),'/assets/class-6-quat-buff.png');

 renderTable([]);
 const emptyImgs=all($('tableWrap'),n=>n.tag==='img').map(i=>i.src);
 assert.equal(emptyImgs.join(','),'/assets/empty-slots.png');

 current={slot:'01',role:'GRINDER',account:{server:'Bokken'},progression:{enabled:false,bands:[],checkEverySeconds:60},support:{deathLimitPerHour:0,onDeathLimit:'NOTIFY'},points:{autoPotential:false,autoSkill:false,potentialPlan:{str:70,agi:10,vit:20,chakra:0}},combat:{skillBar:[],autoLearn:false},equip:{autoEquip:true,rule:'SUSTAIN_MP_HP'},newCharacter:{enabled:false,untilLevel:20,school:3}};
 renderPresetBox();
 const presetImgs=all($('presetBox'),n=>n.tag==='img').map(i=>i.src);
 assert.equal(presetImgs.length,7);

 tab='Đập đồ';featureFields();
 const buttons=all($('featureFields'),n=>n.tag==='button');
 assert.equal(buttons[0].textContent,'Mở Đập đồ trong app');
 const forgeImgs=all($('featureFields'),n=>n.tag==='img').map(i=>i.src);
 assert.equal(forgeImgs.join(','),'/assets/forge-banner.png');

 renderGuide();
 const guideImgs=all($('guideBody'),n=>n.tag==='img').map(i=>i.src);
 assert.equal(guideImgs.length,6);
`,context);
console.log('PASS UI cards, table, empty state, presets, forge tab and guide wire all /assets images');
