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
const profile=fs.readFileSync(require('node:path').join(__dirname,'../src/nso/farm/Profiles.java'),'utf8').split('"""')[1].replaceAll('%s','01');
const result=vm.runInContext(`
const paths={};
function scan(node,section){
 const key=node.dataset?.path;
 if(key)paths[key]=section;
 for(const child of node.children||[])scan(child,section);
}
for(const kind of ['GRINDER','BUFFER']){
 current=${profile};current.role=kind;
 gameData.Bokken={maps:[],items:[],mobs:[],npcs:[]};
 accountFields();scan($('account'),'Tài khoản');renderLimits();scan($('limitFields'),'Giới hạn');
 current.equip.rule='SUSTAIN_MP_HP';
 for(tab of tabs){featureFields();scan($('featureFields'),tab);}
}
tab='Đập đồ';featureFields();
function input(key){return (function find(n){if(n.dataset?.path===key)return n;for(const c of n.children||[]){const v=find(c);if(v)return v;}})($('featureFields'));}
assert.equal(input('forge.useCareful').disabled,true);
const yen=input('forge.yenOnly');yen.checked=false;yen.onchange();
assert.equal(input('forge.useCareful').disabled,false);
current.forge.useCareful=true;const reset=input('forge.yenOnly');reset.checked=true;reset.onchange();
assert.equal(current.forge.useCareful,false);
assert.equal(current.forge.enabled,false);
paths
`,context);
assert.equal(result['loot.stones'],'Nhặt / Lọc');
assert.equal(result['reputation.skipBoss'],'Danh vọng');
console.log(process.argv.includes('--json')?JSON.stringify(result):'PASS rendered settings paths '+Object.keys(result).length);
