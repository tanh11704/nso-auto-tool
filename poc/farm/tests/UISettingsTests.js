'use strict';
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){this.tag=tag;this.children=[];this.dataset={};this.textContent='';this.value='';this.classList={add(){},remove(){},toggle(){}};}
 append(...nodes){this.children.push(...nodes);}
 replaceChildren(...nodes){this.children=nodes;}
 setAttribute(name,value){this[name]=value;}
 addEventListener(){}
 closest(){return this;}
}
const elements=new Map();
const document={getElementById(id){if(!elements.has(id))elements.set(id,new Element('div'));return elements.get(id);},createElement(tag){return new Element(tag);},querySelector(){return null;},addEventListener(){}};
const context=vm.createContext({document,assert,console});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
vm.runInContext(`
unsupported=new Set(['support.autoBuyFood','support.suicideWhenOutOfMp','loot.filter']);
grinderRequired=new Set(['combat.normal','combat.elite','support.autoHp.enabled']);
slots=[];
current={slot:'01',role:'GRINDER',account:{server:'Bokken'},support:{autoBuyFood:true,suicideWhenOutOfMp:false,autoHp:{enabled:true}},combat:{normal:false,elite:true},loot:{filter:[]},points:{},buff:{}};
const p=el('div'),box=(title,path)=>field(p,title,path,'checkbox');
assert.equal(box('Tự mua thức ăn','support.autoBuyFood').disabled,false,'a stored unsupported value must stay editable so it can be switched off');
assert.equal(box('Tự sát hết MP · P7','support.suicideWhenOutOfMp').disabled,true,'an unsupported setting cannot be switched on');
assert.equal(box('Quái thường','combat.normal').disabled,false,'a missing required setting must stay editable so it can be switched on');
assert.equal(box('Tinh anh','combat.elite').disabled,true,'a required setting cannot be switched off');
assert.equal(field(p,'ID item lọc','loot.filter').disabled,true,'empty unsupported text field is locked');
console.log('PASS unsupported settings can only be switched off and grinder-required ones only on');
assert.deepEqual([...blockedSettings()],['tắt “Tự mua thức ăn”','bật “Quái thường”']);
report(Error('UNSUPPORTED_SETTING'),'panelError');
assert.equal($('panelError').textContent,'Chưa chạy thật được, hãy tắt “Tự mua thức ăn”, bật “Quái thường” rồi Lưu.');
report(Error('UNSUPPORTED_FAR_BUFF'),'panelError');
assert.match($('panelError').textContent,/buff xa/,'other errors keep their own message');
current.role='BUFFER';
assert.deepEqual([...blockedSettings()],['tắt “Tự mua thức ăn”'],'Fans have no mob/recovery requirement');
assert.equal(!!box('Quái thường','combat.normal').disabled,false,'Fan mob filters are not locked');
current=null;report(Error('UNSUPPORTED_SETTING'),'error');
assert.match($('error').textContent,/chưa hỗ trợ/,'card/global error falls back to the generic message');
console.log('PASS start errors name exactly which settings to change');
current={slot:'02',role:'BUFFER',account:{server:'Bokken'},support:{useSupportSkill:false},combat:{},loot:{filter:[]},points:{},buff:{}};
const fanBox=box('Dùng skill hỗ trợ','support.useSupportSkill');assert.equal(fanBox.disabled,true,'a Fan cannot switch on game support skills');
assert.match(p.children[p.children.length-1].title,/lịch buff riêng/,'the lock explains why');assert.ok(JSON.stringify(p.children[p.children.length-1].children[1].children.map(c=>c.textContent)).includes('chỉ ô Đánh quái'),'role tag shown');
current.support.useSupportSkill=true;assert.equal(!!box('Dùng skill hỗ trợ','support.useSupportSkill').disabled,false,'a stored ON value on a Fan stays switchable off');
current.role='GRINDER';current.support.useSupportSkill=false;assert.equal(!!box('Dùng skill hỗ trợ','support.useSupportSkill').disabled,false,'a grinder can switch it on');
console.log('PASS support skills: grinder may switch on, Fan only off with a role tag');

const grinderSlot={slot:'03',role:'GRINDER',account:{server:'Bokken'},support:{useSupportSkill:true,remap:true,autoHp:{enabled:true,belowPercent:60},autoMp:{enabled:true,belowPercent:30},autoFood:{enabled:true,foodLevel:30},autoBuyPotion:true,onPotionLow:'STOP_GRIND',onDeathLimit:'LOWER_MAP',deathLimitPerHour:10,bagFullBelow:2,onBagFull:'NOTIFY',foodPurchase:{enabled:true}},combat:{normal:true,elite:true,leader:true,huntTatl:true,attackRange:200,skillBar:'AUTO',autoLearn:true},points:{autoPotential:true,autoSkill:true,potentialPlan:{}},progression:{enabled:true,bands:[]},newCharacter:{enabled:true,untilLevel:20,school:0},daily:{schedule:true,time:'06:15',returnMap:-1},taThu:{schedule:true,time:'07:00',returnMap:-1},forge:{runAtVillage:true},equip:{autoEquip:true},party:{autoParty:true,role:'REQUEST',leaderSlot:'',leaderName:'Lead',members:[]},buff:{reviveSelf:true,buff:true,revive:true,farBuff:true,farRevive:false,returnAfterBuff:true,followTarget:false,targetSlot:'',targetSlots:['01'],skills:'ALL_BUFF',anchorMode:'ZONE_POLE',followMap:1,mpReserve:20},loot:{range:100,filter:[]}};
current=JSON.parse(JSON.stringify(grinderSlot));
assert.ok(roleConflicts(current).some(s=>s.includes('Nhóm / Buff → Quạt tự hồi sinh')),'grinder with reviveSelf reports exact location');
report(Error('SELF_REVIVE_BUFFER_ONLY'),'panelError');
assert.match($('panelError').textContent,/Nhóm \\/ Buff → Quạt tự hồi sinh/,'panelError tells user exact Tab -> Field');
assert.equal($('panelErrorFix').hidden,false,'1-click fix container becomes visible');
$('panelErrorFix').children[0].onclick();
assert.equal(current.buff.reviveSelf,false,'1-click fix disables buff.reviveSelf for grinder');
assert.equal(current.buff.buff,false,'1-click fix disables buff.buff for grinder');
assert.equal(current.buff.targetSlots.length,0,'1-click fix clears targetSlots for grinder');
assert.equal($('panelErrorFix').hidden,true,'1-click fix hides container after fixing');

tab='Lên cấp';
current=JSON.parse(JSON.stringify(grinderSlot));
current.role='BUFFER';
sanitizeForRole(current);
assert.equal(current.support.remap,false,'sanitizeForRole disables remap for buffer');
assert.equal(current.progression.enabled,false,'sanitizeForRole disables progression for buffer');
assert.equal(current.daily.schedule,false,'sanitizeForRole disables daily for buffer');
assert.equal(current.taThu.schedule,false,'sanitizeForRole disables taThu for buffer');
assert.equal(current.forge.runAtVillage,false,'sanitizeForRole disables forge.runAtVillage for buffer');
assert.equal(current.combat.normal,false,'sanitizeForRole disables combat.normal for buffer');
assert.equal(current.combat.skillBar.length,0,'sanitizeForRole clears combat.skillBar for buffer');
featureTabs();
assert.equal(tab,'Tính năng','switching to BUFFER moves off disabled grinder-only tab');
const tabButtons=$('features').children;
const tabDisabled=title=>tabButtons.find(b=>b.textContent===title)?.disabled;
assert.equal(tabDisabled('Lên cấp'),true,'Lên cấp tab disabled for BUFFER');
assert.equal(tabDisabled('NV hằng ngày'),true,'NV hằng ngày tab disabled for BUFFER');
assert.equal(tabDisabled('Tà Thú'),true,'Tà Thú tab disabled for BUFFER');
assert.equal(tabDisabled('Tàn sát'),true,'Tàn sát tab disabled for BUFFER');
assert.equal(!!tabDisabled('Nhóm / Buff'),false,'Nhóm / Buff tab enabled for BUFFER');

const findInputs=node=>{const list=[];const walk=n=>{if(n.tag==='input'||n.tag==='select')list.push(n);for(const c of n.children||[])walk(c);};walk(node);return list;};
tab='Tính năng';featureFields();
assert.equal(findInputs($('featureFields')).find(i=>i.dataset.path==='combat.attackRange').disabled,true,'attackRange disabled for BUFFER');
tab='Tàn sát';featureFields();
assert.equal(findInputs($('featureFields')).filter(i=>i.dataset.path?.startsWith('combat.')).every(i=>i.disabled),true,'Tàn sát checkboxes disabled when opened for BUFFER');

current=JSON.parse(JSON.stringify(grinderSlot));
sanitizeForRole(current);
tab='Nhóm / Buff';featureFields();
const nbInputs=findInputs($('featureFields'));
assert.equal(!!nbInputs.find(i=>i.dataset.path==='party.autoParty').disabled,false,'Auto nhóm stays enabled for GRINDER');
assert.equal(nbInputs.find(i=>i.dataset.path==='buff.buff').disabled,true,'Auto buff locked for GRINDER');
assert.equal(nbInputs.find(i=>i.dataset.path==='buff.returnAfterBuff').disabled,true,'Buff xa locked for GRINDER');
assert.equal(nbInputs.find(i=>i.dataset.path==='buff.followTarget').disabled,true,'Legacy followTarget locked for GRINDER');

tab='Tính năng';
report(Error('LEADER_REQUIRED'),'panelError');
assert.match($('panelError').textContent,/Nhóm \\/ Buff/);
assert.equal($('panelErrorFix').hidden,false,'LEADER_REQUIRED shows jump button');
assert.match($('panelErrorFix').children[0].textContent,/Đi tới mục cần sửa/);
$('panelErrorFix').children[0].onclick();
assert.equal(tab,'Nhóm / Buff','jump button switches to Nhóm / Buff tab');

report(Error('USERNAME_REQUIRED'),'panelError');
assert.match($('panelError').textContent,/Tài khoản & mạng → Tài khoản/);
assert.equal($('panelErrorFix').hidden,false,'USERNAME_REQUIRED shows jump button');
assert.equal($('panelErrorFix').children[0].dataset.jumpError,'USERNAME_REQUIRED');
console.log('PASS role locking, conflict guidance, 1-click fix, and error jump buttons');
unsupported.clear();grinderRequired.clear();
current=JSON.parse(JSON.stringify(grinderSlot));
current.inventory={action:'NONE',whenFreeBelow:3,village:22,keep:[],sellIds:[],storeIds:[],dropIds:[]};
current.loot={filter:[],yen:true,stones:false,range:150};
gameData.Bokken={items:[{id:7,name:'Đá thử'}]};
tab='Nhặt / Lọc';featureFields();
const pickup=findInputs($('featureFields'));
const stone=pickup.find(i=>i.dataset.path==='loot.stones');
stone.checked=true;stone.onchange();
assert.equal(current.loot.yen,true);
assert.equal(current.inventory.action,'NONE');
const element=pickup.find(i=>i.dataset.path==='inventory.keepElement');
element.value='WIND';element.onchange();
assert.equal(current.inventory.keepElement,'WIND');
assert.equal(current.inventory.action,'NONE');
assert.equal(current.loot.stones,true);
tab='Tàn sát';featureFields();
const combatInputs=findInputs($('featureFields'));
for(const key of ['normal','elite','leader','huntTatl','followParty','usePill','useClone','dodgePk','autoHsl','onPk'])
 assert.equal(!!combatInputs.find(i=>i.dataset.path==='combat.'+key).disabled,false,key);
console.log('PASS Plan C pickup, cleaning and combat are independently configurable');
`,context);
