'use strict';
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){this.tag=tag;this.children=[];this.dataset={};this.textContent='';this.value='';this.classList={add(){},remove(){},toggle(){}};}
 append(...nodes){this.children.push(...nodes);}
 replaceChildren(...nodes){this.children=nodes;}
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
`,context);
