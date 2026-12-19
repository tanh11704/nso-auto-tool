'use strict';
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){this.tag=tag;this.children=[];this.dataset={};this.textContent='';this.value='';this.hidden=false;this.classList={add(){},remove(){},toggle(){}};}
 append(...nodes){this.children.push(...nodes);}prepend(...nodes){this.children.unshift(...nodes);}
 replaceChildren(...nodes){this.children=nodes;}addEventListener(){}setAttribute(){}removeAttribute(){}
}
const elements=new Map(),descendants=node=>[node,...(node.children||[]).flatMap(descendants)];
const document={getElementById(id){if(!elements.has(id))elements.set(id,new Element('div'));return elements.get(id);},createElement(tag){return new Element(tag);},querySelector(selector){const match=selector.match(/^\[data-app-(input|choice|select)="([^"]+)"\]$/);if(!match)return null;return descendants(this.getElementById('appView')).find(n=>n.dataset[match[1]==='input'?'appInput':match[1]==='select'?'appSelect':'appChoice']===match[2])||null;},addEventListener(){}};
const context=vm.createContext({document,assert,console});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
vm.runInContext(`
const view={control:true,revision:'v1',title:'Native form',entries:[{id:'menu',label:'Menu auto'}],fields:[
 {id:'one',type:'choice',label:'Vai trò',options:['Mời','Xin'],selected:[false,true],multiple:false},
 {id:'many',type:'choice',label:'Tùy chọn',options:['Buff','Hồi sinh'],selected:[true,false],multiple:true},
 {id:'name',type:'input',label:'Tên',value:'fixture',maxLength:32,readOnly:false},
 {id:'secret',type:'input',label:'Password',value:'',maxLength:32,password:true},
 {type:'text',label:'Ghi chú',text:'Nội dung từ app'}],actions:[{id:'save',label:'Lưu',commandType:4},{id:'cancel',label:'Thoát',commandType:7}]};
assert.equal(activity({appControl:true,state:'ERROR',error:'WORKER_EXITED'}),'Tiến trình game đã thoát.','native status must not hide worker failures');
assert.match(activity({appControl:true,state:'ERROR',error:'DISCONNECTED',loginMessage:'Bảo trì'}),/^Server ngắt kết nối.*Game báo: “Bảo trì”$/,'login failures are explained with the game message');
renderApp(view);
const all=(n)=>[n,...n.children.flatMap(all)];
assert.equal(all($('appView')).filter(n=>n.type==='radio').length,2);
assert.equal(all($('appView')).filter(n=>n.type==='checkbox').length,2);
assert.equal(JSON.stringify(appValues()),JSON.stringify({one:[false,true],many:[true,false],name:'fixture'}));
assert.equal($('appEnable').hidden,true);assert.equal($('appResume').hidden,false);
assert.equal($('appEntry').disabled,false);
assert.equal(document.querySelector('[data-app-input="secret"]').type,'password');
renderApp({control:false,entries:view.entries});assert.equal($('appView').children.length,0);assert.equal($('appEntry').disabled,true);
console.log('PASS native HTML renders radio/multiple choices, text and original commands; redacted passwords are not resubmitted; inactive mode hides commands');
const upgrade={...view,kind:'upgrade',quote:{equipment:'Fixture kiếm',level:0,nextLevel:1,yen:1000,xu:100,gold:10,stones:2,insurance:0,quoteAvailable:true,moneyCost:10,goldCost:7,successPercent:90,enoughMoney:true},fields:[
 {id:'upgrade-equipment',type:'choice',label:'Trang bị',options:['Chưa chọn','Kiếm'],selected:[false,true],multiple:false},
 {id:'upgrade-mode',type:'choice',label:'Phương pháp',options:['Thường','Cẩn thận'],selected:[true,false],multiple:false},
 {id:'upgrade-materials',type:'choice',label:'Đá',options:['Đá 1','Đá 2'],selected:[true,true],multiple:true}],actions:[{id:'send',label:'Nâng cấp',commandType:4,disabled:true}]};
renderApp(upgrade);
assert.equal(all($('appView')).filter(n=>n.tag==='select').length,2,'equipment/method must be dedicated HTML selects');
assert.equal(all($('appView')).filter(n=>n.type==='checkbox').length,2,'materials must use HTML checkboxes');
assert.equal(JSON.stringify(appValues()),JSON.stringify({'upgrade-equipment':[false,true],'upgrade-mode':[true,false],'upgrade-materials':[true,true]}));
assert.equal(all($('appView')).find(n=>n.tag==='button').disabled,true,'unavailable upgrade stays disabled');
const contents=n=>n.textContent+' '+n.children.map(contents).join(' ');
assert.match(contents($('appView')),/90%/);assert.match(contents($('appView')),/7 lượng/);
renderApp({...view,kind:'reputation',fields:[{id:'reputation-0',type:'input',label:'Danh vọng vũ khí',value:'777',readOnly:true,maxLength:11}],actions:[]});
assert.equal(document.querySelector('[data-app-input="reputation-0"]').readOnly,true);
assert.equal(JSON.stringify(appValues()),'{}','reputation values must not be posted as editable settings');
current={slot:'01'};let opened;showApp=entry=>{opened=entry;};
for(const [name,entry] of [['Đập đồ','upgrade'],['Danh vọng','reputation']]){tab=name;featureFields();all($('featureFields')).find(n=>n.tag==='button').onclick();assert.equal(opened,entry);}
console.log('PASS upgrade HTML uses equipment/method selects, material checkboxes, native cost/rate, disabled submit; reputation is read-only; both tabs open dedicated forms');

`,context);
(async()=>{
 await vm.runInContext(`(async()=>{
  current={slot:'01'};slots=[];render=()=>{};renderApp(view);let release,requests=0;
  api=async()=>{requests++;await new Promise(resolve=>{release=resolve;});throw Error('APP_VIEW_CHANGED');};
  const pending=appSubmit('action',view.actions[0]);
  assert.equal(appBusy,true);await appSubmit('action',view.actions[0]);assert.equal(requests,1);
  release();await pending;
  assert.equal(appBusy,false);assert.match($('appError').textContent,/Làm mới/);assert.equal(requests,1,'stale command must never retry itself');
  assert.equal($('close').disabled,false);
 })()`,context);
 console.log('PASS one native command at a time; stale commands report refresh without replaying or leaving buttons locked');
})().catch(error=>{console.error(error);process.exitCode=1;});
