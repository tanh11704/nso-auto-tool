'use strict';
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){this.tag=tag;this.children=[];this.dataset={};this.value='';this.textContent='';this.classList={add(){},remove(){},toggle(){}};}
 append(...children){this.children.push(...children);}
 replaceChildren(...children){this.children=children;}
 setAttribute(){} removeAttribute(){} addEventListener(){}
 showModal(){this.open=true;} close(){this.open=false;}
 querySelectorAll(tag){return this.children.flatMap(c=>[...(c.tag===tag?[c]:[]),...(c.querySelectorAll?.(tag)||[])]);}
}
const elements=new Map();const document={getElementById(id){if(!elements.has(id))elements.set(id,new Element('div'));return elements.get(id);},createElement:t=>new Element(t),addEventListener(){}};
const posts=[];let saved={enabled:false,kind:'telegram',chatId:'',events:['ERROR','BAG_FULL'],includeCharacterName:false,secretStored:false,sent:0,coalesced:0};
const fetch=async(url,init)=>{const body=init.body?JSON.parse(init.body):null;posts.push({url,method:init.method,body});if(url==='/api/notify'&&body)saved={...saved,...body};if(url.endsWith('/credentials'))saved.secretStored=true;return {ok:true,json:async()=>saved};};
const context=vm.createContext({document,fetch,assert,console});vm.runInContext(fs.readFileSync(require('node:path').join(__dirname,'../resources/farm/app.js'),'utf8'),context);
(async()=>{
 await vm.runInContext("token='a'.repeat(64);openNotify()",context);
 assert.equal(elements.get('notify').open,true);assert.equal(elements.get('notifyEnabled').checked,false);assert.equal(elements.get('notifySecret').value,'');
 assert.equal(elements.get('notifyEvents').querySelectorAll('input').length,11);
 elements.get('notifyEnabled').checked=true;elements.get('notifyChat').value='123';elements.get('notifySecret').value='123456:ui-only-canary';
 await elements.get('notifyForm').onsubmit({preventDefault(){}});
 assert.deepEqual(posts.slice(-3).map(p=>[p.url,p.body.enabled]),[['/api/notify',false],['/api/notify/credentials',undefined],['/api/notify',true]]);
 assert.equal(posts.at(-2).body.secret,'123456:ui-only-canary');assert.equal(elements.get('notifySecret').value,'');assert.equal(JSON.stringify(saved).includes('ui-only-canary'),false);
 await elements.get('notifyTest').onclick();assert.equal(posts.at(-1).url,'/api/notify/test');assert.match(elements.get('notifyStatus').textContent,/xếp hàng/);
 vm.runInContext('setViewer(true)',context);const count=posts.length;await assert.rejects(vm.runInContext('openNotify()',context),{message:'VIEWER_READ_ONLY'});assert.equal(posts.length,count);assert.equal(elements.get('notifyOpen').hidden,true);
 console.log('PASS notifications default off, save secret separately, queue a test, and reject viewer access');
})().catch(e=>{console.error(e);process.exit(1);});
