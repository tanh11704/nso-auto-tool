'use strict';
// Light UI theme, F2P class presets, school labels, summary/table/search, clone slot, collapsible unsupported box and event logs (no DOM, no daemon).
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

const defaultProfile=id=>({
 schemaVersion:1,slot:id,role:'GRINDER',
 account:{server:'Bokken',username:'',characterName:'',passwordRef:'keychain:nso/slot-'+id},
 network:{group:'shared'},
 support:{autoHp:{enabled:true,belowPercent:50},autoMp:{enabled:true,belowPercent:20},autoFood:{enabled:false,foodLevel:50},useSupportSkill:false,autoReconnect:true,onBagFull:'NOTIFY',bagFullBelow:1,reviveWaitSeconds:60,deathLimitPerHour:0,onDeathLimit:'NOTIFY',changeMapWhenNoBoss:false,remap:false,suicideWhenOutOfMp:false,autoBuyFood:false,autoBuyPotion:false,onPotionLow:'NOTIFY',potion:{monitor:false,lowBelow:0,buyBelow:5,buyTo:50,hpItem:-1,mpItem:-1,maxUnitPrice:0,reserveYen:0},foodPurchase:{enabled:false,item:-1,buyBelow:1,buyTo:5,maxUnitPrice:0,reserveYen:0},antiPkAtMapEntry:false},
 combat:{skillBar:[],autoLearn:false,books:[],autoSkillOrder:'LEVEL',normal:true,elite:true,leader:true,huntTatl:false,followParty:false,dodgePk:false,usePill:false,useClone:false,autoHsl:false,attackRange:0},
 loot:{range:150,filter:[]},
 party:{autoParty:false,role:'REQUEST',leaderName:'',leaderSlot:'',members:[]},
 buff:{buff:true,revive:true,reviveSelf:false,reviveSelfWaitSeconds:30,target:'BY_NAME',targetName:'',skills:'ALL_BUFF',farBuff:false,farRevive:false,mpReserve:30,targetSlot:'',targetSlots:[],returnAfterBuff:false,anchorMode:'ZONE_POLE',followTarget:false,followZoneCount:30,followMap:-1},
 progression:{enabled:false,bands:[],checkEverySeconds:60},
 newCharacter:{enabled:false,untilLevel:20,school:0},
 equip:{autoEquip:false,rule:'LEVEL_HIGHER',allowUpgradeLoss:false},
 points:{autoPotential:false,autoSkill:false,potentialPlan:{str:0,agi:0,vit:0,chakra:0}},
 daily:{schedule:false,time:'',returnMap:-1},
 taThu:{schedule:false,time:'',returnMap:-1},
 display:{screen:'176x220',hideHud:false}
});
const sampleEvents=[
 {at:1700000000000,code:'IN_GAME',detail:{}},
 {at:1700000060000,code:'LEVEL_UP',detail:{level:35}},
 {at:1700000120000,code:'BAG_FULL',detail:{bagFree:1,bagSize:30}},
 {at:1700000180000,code:'DAILY_FINISHED',detail:{result:'DONE'}}
];
const fetch=async url=>{
 if(url.endsWith('/events'))return {ok:true,json:async()=>sampleEvents};
 const m=url.match(/\/api\/slots\/(\d+)\/profile/);
 if(m)return {ok:true,json:async()=>defaultProfile(m[1])};
 if(url.startsWith('/api/catalog/'))return {ok:false,status:404,json:async()=>({error:'CATALOG_NOT_AVAILABLE'})};
 return {ok:true,json:async()=>({})};
};
const store=new Map();
const localStorage={getItem:k=>store.get(k)??null,setItem:(k,v)=>store.set(k,String(v)),removeItem:k=>store.delete(k)};
const context=vm.createContext({document,assert,console,all,text,fetch,localStorage,setTimeout:()=>0,setInterval:()=>0,clearInterval(){},defaultProfile});
vm.runInContext(fs.readFileSync(path.join(__dirname,'../resources/farm/app.js'),'utf8'),context);

// 1. Light theme CSS & viewer rules
const css=fs.readFileSync(path.join(__dirname,'../resources/farm/style.css'),'utf8');
assert.match(css,/color-scheme:\s*light/,'style.css uses light color-scheme');
assert.ok(!css.includes('#0b1019'),'dark background #0b1019 removed');
for(const sel of ['#bulkStart','#bulkStop','#cloneSlot','#presetBox'])assert.ok(css.includes('body.viewer '+sel),'viewer hides '+sel);
console.log('PASS bright light theme CSS and viewer controls hiding');

(async()=>{
 // 2. All 7 F2P class presets + smartFoodLevel + unsupported/role safety
 vm.runInContext(`
  token='a'.repeat(64);
  unsupported=new Set(['support.changeMapWhenNoBoss','support.suicideWhenOutOfMp','support.antiPkAtMapEntry','combat.huntTatl','combat.followParty','combat.dodgePk','combat.usePill','combat.useClone','combat.autoHsl','loot.filter']);
  grinderRequired=new Set(['combat.normal','combat.elite','combat.leader']);
  servers=[{name:'Bokken',verified:true},{name:'Bisento',verified:true}];
  proxies={'proxy-01':{host:'1.2.3.4',port:1080,maxSlots:4}};
  assert.equal(smartFoodLevel(15),10);
  assert.equal(smartFoodLevel(38),30);
  assert.equal(smartFoodLevel(75),50);
  assert.equal(smartFoodLevel(0),30);
  assert.equal(smartFoodLevel(10,40),40);
  assert.equal(schoolLabel(1),'1 · Kiếm (Hirosaki)');
  assert.equal(schoolLabel(2),'2 · Tiêu (Hirosaki)');
  assert.equal(schoolLabel(3),'3 · Kunai (Ookaza)');
  assert.equal(schoolLabel(4),'4 · Cung (Ookaza)');
  assert.equal(schoolLabel(5),'5 · Đao (Haruna)');
  assert.equal(schoolLabel(6),'6 · Quạt (Haruna)');
  assert.equal(CLASS_PRESETS.length,7);
  for(const preset of CLASS_PRESETS){
   const p=defaultProfile('05');
   p.account.server='Bisento';p.account.username='tester';p.account.characterName='char05';p.network.group='proxy-01';
   p.progression.bands=[{minLevel:1,maxLevel:30,map:15,zone:-1}];
   p.buff.targetSlots=['01'];
   applyClassPreset(p,preset.id,{level:38});
   assert.equal(p.slot,'05');
   assert.equal(p.account.server,'Bisento');
   assert.equal(p.account.username,'tester');
   assert.equal(p.account.characterName,'char05');
   assert.equal(p.network.group,'proxy-01');
   assert.equal(p.progression.bands.length,1,'existing bands preserved');
   current=p;
   assert.deepEqual(blockedSettings(),[],'preset '+preset.id+' has zero blocked settings');
   assert.equal(p.support.autoFood.enabled,true);
   assert.equal(p.support.autoFood.foodLevel,30);
   assert.equal(p.support.autoBuyFood,true);
   assert.equal(p.support.potion.monitor,true);
   if(preset.role==='GRINDER'){
    assert.equal(p.points.autoPotential,true);
    assert.equal(p.points.autoSkill,true);
    assert.equal(p.combat.skillBar,'AUTO');
    assert.equal(p.support.useSupportSkill,true);
    assert.equal(p.support.remap,true);
    assert.equal(p.daily.schedule,true);
    assert.equal(p.taThu.schedule,true);
    const sum=p.points.potentialPlan.str+p.points.potentialPlan.agi+p.points.potentialPlan.vit+p.points.potentialPlan.chakra;
    assert.equal(sum,100,'potential weights sum to 100 for '+preset.id);
    if([1,3,5].includes(preset.school)){
     assert.ok(p.points.potentialPlan.str>0&&p.points.potentialPlan.chakra===0,'physical class '+preset.id+' uses str');
    }else{
     assert.ok(p.points.potentialPlan.chakra>0&&p.points.potentialPlan.str===0,'magical class '+preset.id+' uses chakra');
    }
   }else{
    assert.equal(p.role,'BUFFER');
    assert.equal(p.support.useSupportSkill,false);
    assert.equal(p.support.remap,false);
    assert.equal(p.points.autoPotential,false);
    assert.equal(p.points.autoSkill,false);
    assert.equal(p.buff.buff,true);
    assert.equal(p.buff.revive,true);
    assert.equal(p.buff.reviveSelf,true);
    assert.equal(p.buff.returnAfterBuff,true);
    assert.equal(p.buff.skills,'ALL_BUFF');
    assert.equal(p.buff.targetSlots[0],'01','targetSlots preserved for buffer');
   }
  }
  const sw=defaultProfile('06');
  applyClassPreset(sw,'quat_buff',{level:38});
  assert.equal(sw.buff.reviveSelf,true);
  applyClassPreset(sw,'quat_farm',{level:38});
  assert.equal(sw.role,'GRINDER');
  assert.equal(sw.buff.reviveSelf,false,'switching from quat_buff to GRINDER preset clears reviveSelf');
  console.log('PASS all 7 F2P class presets configure optimal settings without blocked flags or data loss');
 `,context);

 // 3. New slot auto-applies Kunai F2P preset; existing slot preserves stored profile
 await vm.runInContext(`(async()=>{
  slots=[{id:'01',role:'GRINDER',server:'Bokken',network:'shared',state:'RUNNING',desired:true,rates:{expPerHour:12000,yenPerHour:5000},snapshot:{characterName:'cu_ti',school:5,level:42,hp:800,maxHp:1000,mp:300,maxMp:500,map:14,zone:3,bagFree:5,bagSize:30},daily:{phase:'IDLE'},taThu:{phase:'IDLE'}}];
  await openSlot('02',false);
  assert.equal(slotIsNew,true);
  assert.equal(current.points.autoPotential,true,'new slot gets F2P autoPotential');
  assert.equal(current.points.potentialPlan.str,70,'new slot defaults to Kunai F2P (Ngoại công)');
  assert.equal(current.points.potentialPlan.chakra,0,'Kunai does not add chakra');
  assert.equal(current.daily.schedule,true,'new slot enables daily schedule');
  const presetButtons=all($('presetBox'),n=>n.tag==='button'&&n.dataset?.preset);
  assert.equal(presetButtons.length,7,'preset picker shows 7 class presets');
  presetButtons.find(b=>b.dataset.preset==='dao').onclick();
  assert.equal(current.points.potentialPlan.str,65,'clicking preset card on new slot updates current immediately');
  assert.equal(current.newCharacter.school,5);

  await openSlot('01',false);
  assert.equal(slotIsNew,false);
  assert.equal(selectedPreset,'dao','existing slot infers Đao from snap.school=5');
  assert.equal(current.points.autoPotential,false,'opening existing slot does not overwrite saved profile');
  console.log('PASS new slot auto-applies F2P preset while existing slot remains non-destructive');
 })()`,context);

 // 4. Clone slot resets credentials/identity and preserves combat/support setup
 vm.runInContext(`
  current=defaultProfile('01');
  current.account.username='acc01';current.account.characterName='nhanvat01';
  applyClassPreset(current,'cung',{level:45});
  $('cloneSlot').onclick();
  assert.equal(current.slot,'02');
  assert.equal(current.account.username,'');
  assert.equal(current.account.characterName,'');
  assert.equal(current.account.passwordRef,'keychain:nso/slot-02');
  assert.equal(current.newCharacter.school,4);
  assert.equal(current.points.potentialPlan.chakra,70);
  assert.equal(current.points.potentialPlan.str,0);
  console.log('PASS clone slot clears account identity and assigns new slot passwordRef');
 `,context);

 // 5. Summary KPI, Table View, Search Filter, Collapsible Unsupported Box, and Event Log Tab
 await vm.runInContext(`(async()=>{
  slots=[
   {id:'01',role:'GRINDER',server:'Bokken',network:'shared',state:'RUNNING',desired:true,rates:{expPerHour:15000,yenPerHour:8000},snapshot:{characterName:'ninjaDao',school:5,level:42,hp:900,maxHp:1000,mp:400,maxMp:500,map:14,zone:2,bagFree:10,bagSize:30},daily:{phase:'IDLE'},taThu:{phase:'IDLE'}},
   {id:'02',role:'BUFFER',server:'Bokken',network:'shared',state:'ERROR',desired:false,error:'PROXY_DOWN',rates:{},snapshot:{characterName:'quatXinh',school:6,level:40,hp:500,maxHp:800,mp:600,maxMp:700,map:1,zone:0},daily:{phase:'IDLE'},taThu:{phase:'IDLE'}}
  ];
  render();
  assert.match(text($('summary')),/1 \\/ 2 ô/,'summary shows active count');
  assert.match(text($('summary')),/15\\.000/,'summary sums EXP/h');
  assert.match(text($('cards')),/Đao \\(Haruna\\)/,'card shows verified school chip');
  assert.ok(all($('cards'),n=>n.tag==='button').some(b=>b.textContent==='Dừng')&&all($('cards'),n=>n.tag==='button').some(b=>b.textContent==='Bắt đầu'),'admin cards have quick Start/Stop');

  $('viewTable').onclick();
  assert.equal($('tableWrap').hidden,false);
  assert.equal($('cards').hidden,true);
  assert.match(text($('tableWrap')),/ninjaDao/);
  assert.match(text($('tableWrap')),/quatXinh/);

  $('slotSearch').oninput({target:{value:'quatxinh'}});
  assert.ok(!text($('tableWrap')).includes('ninjaDao'),'search filters out non-matching slots');
  assert.match(text($('tableWrap')),/quatXinh/);
  $('slotSearch').oninput({target:{value:''}});
  $('viewCards').onclick();

  // Collapsible unsupported box: closed when all off, auto-opened if one is ON
  current=defaultProfile('01');tab='Tính năng';featureFields();
  let box=all($('featureFields'),n=>n.tag==='details')[0];
  assert.ok(box&&box.open===false,'unsupported details box collapsed by default');
  current.support.changeMapWhenNoBoss=true;featureFields();
  box=all($('featureFields'),n=>n.tag==='details')[0];
  assert.equal(box.open,true,'unsupported details box opens automatically when a stored unsupported flag is ON');

  // Event log tab
  await showLogs();
  assert.equal($('logs').hidden,false);
  assert.match(text($('logRows')),/Vào game thành công/);
  assert.match(text($('logRows')),/Lên cấp mới/);
  $('logFilter').onchange({target:{value:'ITEM'}});
  assert.match(text($('logRows')),/Hành trang đầy/);
  assert.ok(!text($('logRows')).includes('Lên cấp mới'),'filter hides non-ITEM events');
  console.log('PASS summary KPI, table view, search filter, collapsible unsupported box, and event logs');
 })()`,context);
})().catch(e=>{console.error(e);process.exit(1);});
