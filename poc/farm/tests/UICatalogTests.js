'use strict';
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){this.tag=tag;this.children=[];this.dataset={};this.attributes={};this.textContent='';this.value='';this.classList={add(){},remove(){},toggle(){}};}
 append(...nodes){for(const n of nodes)if(n&&typeof n==='object')n.parentElement=this;this.children.push(...nodes);}
 appendChild(n){this.append(n);return n;}
 replaceChildren(...nodes){this.children=nodes;}
 setAttribute(k,v){this.attributes[k]=v;}
 addEventListener(){}
 closest(){return this;}
 focus(){}
}
const elements=new Map();
const document={getElementById(id){if(!elements.has(id))elements.set(id,new Element('div'));return elements.get(id);},createElement(tag){return new Element(tag);},querySelector(){return null;},addEventListener(){}};
const all=(node,pred,out=[])=>{if(node&&typeof node==='object'){if(pred(node))out.push(node);for(const c of node.children||[])all(c,pred,out);}return out;};
const text=node=>all(node,()=>true).map(n=>n.textContent).join(' ');
const calls=[];
const context=vm.createContext({document,assert,console,all,text,calls,fetch:async(url)=>{calls.push(url);return {ok:false,status:404,json:async()=>({error:'CATALOG_NOT_AVAILABLE'})};}});
vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
vm.runInContext(`
token='a'.repeat(64);
gameData.Bisento={schemaVersion:1,server:'Bisento',mapVersion:8,itemVersion:39,
 maps:[{id:0,name:'Nhà thi đấu Haruna'},{id:1,name:'Trường Hirosaki'},{id:2,name:'Rừng Aokigahara'}],
 items:[{id:0,name:'Đá cấp 1',type:26,gender:2,level:1},{id:1,name:'Bình HP cực tiểu',type:16,gender:2,level:1}],
 mobs:[{id:0,name:'Ốc sên',type:1,hp:300}],npcs:[{id:0,name:'Kanata'}]};
assert.equal(mapLabel('Bisento',2),'Rừng Aokigahara (2)','known map shows its name and ID');
assert.equal(mapLabel('Bisento',9),'9','unknown map ID stays a number');
assert.equal(mapLabel('Bokken',2),'2','a server without data never borrows another server\\'s names');
console.log('PASS map names come from the matching server only, with the ID kept visible');
unsupported=new Set();grinderRequired=new Set();slots=[];
tab='Nhặt / Lọc';current={slot:'01',role:'BUFFER',account:{server:'Bisento'},buff:{followMap:2},loot:{filter:[1],range:100},points:{}};
const p=el('div');const select=mapField(p,'Map điểm chờ','buff.followMap');
assert.equal(select.tag,'select','map is picked from a list when data exists');
assert.equal(JSON.stringify(select.children.slice(0,2).map(o=>[o.value,o.textContent])),JSON.stringify([[-1,'Map hiện tại'],[0,'Nhà thi đấu Haruna (0)']]));
select.value='1';select.onchange();assert.equal(current.buff.followMap,1,'selected map is stored as a number');
current.account.server='Bokken';const plain=mapField(el('div'),'Map điểm chờ','buff.followMap');
assert.equal(plain.tag,'input','without server data the number field remains');assert.equal(plain.type,'number');
console.log('PASS waiting-point map is chosen by name, falling back to a number field');
current.account.server='Bisento';
const f=el('div');itemPicker(f,'loot.filter','Item lọc');
assert.match(text(f),/Bình HP cực tiểu · ID 1/,'stored item IDs are shown with names');
const input=all(f,n=>n.tag==='input')[0];
input.value='Đá cấp 1 · ID 0';input.onchange();assert.equal(JSON.stringify(current.loot.filter),'[1,0]','suggestion adds its ID');
current.loot.filter=[];const f2=el('div');itemPicker(f2,'loot.filter','Item lọc');const input2=all(f2,n=>n.tag==='input')[0];
input2.value='bình hp cực tiểu';input2.onchange();assert.equal(JSON.stringify(current.loot.filter),'[1]','exact name (any case) adds its ID');
const f3=el('div');itemPicker(f3,'loot.filter','Item lọc');const input3=all(f3,n=>n.tag==='input')[0];
input3.value='không có item này';input3.onchange();assert.equal(JSON.stringify(current.loot.filter),'[1]','unknown name adds nothing');
assert.match($('panelError').textContent,/Không tìm thấy item/);
unsupported=new Set(['loot.filter']);const locked=el('div');itemPicker(locked,'loot.filter','Item lọc');
assert.equal(all(locked,n=>n.tag==='input').length,0,'unsupported filter cannot gain items');
assert.match(text(locked),/Bình HP cực tiểu/,'but stored items stay visible and removable');
console.log('PASS loot filter items are chosen by name; an unsupported filter only allows removal');
$('lookupServer').value='Bisento';$('lookupKind').value='maps';$('lookupQuery').value='aokigahara';lookupRows();
assert.equal($('lookupRows').children.length,1);assert.match(text($('lookupRows')),/Rừng Aokigahara/);
$('lookupQuery').value='rung';lookupRows();assert.equal($('lookupRows').children.length,1,'search ignores Vietnamese accents');
$('lookupQuery').value='1';$('lookupKind').value='items';lookupRows();assert.match(text($('lookupRows')),/Bình HP cực tiểu/,'search by exact ID');
gameData.Bokken=null;$('lookupServer').value='Bokken';lookupRows();assert.match($('lookupStatus').textContent,/Chưa có dữ liệu cho server Bokken/);
console.log('PASS ID lookup searches names without accents or by ID, per server');
gameData.Bisento.items.push({id:26,name:'Sashimi',type:18,gender:2,level:30},{id:249,name:'Sashimi cao cấp',type:18,gender:2,level:30},{id:410,name:'Tôm hùm',type:18,gender:2,level:70});
assert.equal(foodLabel('Bisento',30),'Cấp 30 · Sashimi / Sashimi cao cấp','food level shows the dishes of that server');
assert.equal(foodLabel('Bisento',70),'Cấp 70 · Tôm hùm · tự mua qua cửa hàng đã ghi nhận','levels above 50 require an observed shop for auto-buy');
assert.equal(foodLabel('Bokken',10),'Cấp 10','no server data: level only');
console.log('PASS food levels are named from the item data of the matching server; above 50 is marked eat-only');
`,context);
(async()=>{
 await new Promise(r=>setTimeout(r,0));
 vm.runInContext(`
 wantGameData('Kunai',false);
 `,context);
 await new Promise(r=>setTimeout(r,10));
 vm.runInContext(`
 assert.equal(gameData.Kunai,null,'missing catalog is remembered as absent');
 const before=calls.length;wantGameData('Kunai',false);render();
 assert.equal(calls.length,before,'absent catalog is not refetched without a slot in game');
 `,context);
 assert.ok(calls.some(u=>u==='/api/catalog/Kunai'),'catalog fetched from the authenticated API');
 console.log('PASS absent server data is fetched once and retried only while a slot is in game');
})().catch(e=>{console.error(e);process.exit(1);});
