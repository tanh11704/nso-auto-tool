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
module.exports=source=>vm.runInContext(`function all(node){return [node,...(node.children||[]).flatMap(all)];}
current={role:'GRINDER',slot:'01',account:{server:'Bokken'},daily:{time:'06:00',schedule:true},taThu:{time:'06:00',schedule:true},cave:{schedule:false,time:'',useToken:false,returnMap:-1},reputation:{schedule:false,time:'',schoolMap:1,returnMap:-1}};
slots=[{id:'01',profile:current,role:'GRINDER',snapshot:{},state:'RUNNING'}];
`+source,context);
