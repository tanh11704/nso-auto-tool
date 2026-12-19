'use strict';
// Read-only viewer (daemon --viewer): sign-in as viewer, cards without controls, panel forced to the game view (no DOM, no daemon).
const fs=require('node:fs'),path=require('node:path'),vm=require('node:vm'),assert=require('node:assert/strict');
class Element {
 constructor(tag){this.tag=tag;this.children=[];this.dataset={};this.attributes={};this.textContent='';this.value='';this.parentElement={};this.classes=new Set();
  const self=this;this.classList={add(c){self.classes.add(c);},remove(c){self.classes.delete(c);},toggle(c,on){if(on===undefined?!self.classes.has(c):on)self.classes.add(c);else self.classes.delete(c);},contains(c){return self.classes.has(c);}};}
 append(...nodes){for(const n of nodes)if(n&&typeof n==='object')n.parentElement=this;this.children.push(...nodes);}
 appendChild(n){this.append(n);return n;}
 replaceChildren(...nodes){this.children=nodes;}
 setAttribute(k,v){this.attributes[k]=v;}
 removeAttribute(k){delete this.attributes[k];}
 addEventListener(){}
 querySelector(){return new Element('button');}
 closest(){return this;}
 focus(){}
}
const elements=new Map(),body=new Element('body');
const document={body,getElementById(id){if(!elements.has(id))elements.set(id,new Element('div'));return elements.get(id);},createElement(tag){return new Element(tag);},querySelector(){return null;},addEventListener(){}};
const all=(node,pred,out=[])=>{if(node&&typeof node==='object'){if(pred(node))out.push(node);for(const c of node.children||[])all(c,pred,out);}return out;};
let role='viewer';const requests=[];
const running={id:'01',state:'RUNNING',desired:true,role:'GRINDER',server:'Bokken',network:'shared',rates:{},snapshot:{characterName:'ninja',level:40},daily:{phase:'IDLE'},taThu:{phase:'IDLE'}};
const fetch=async(url,init={})=>{
 requests.push([url,init.method||'GET']);
 const reply=data=>({ok:true,json:async()=>data});
 if(url==='/api/info')return reply({role,mode:'live',message:'Chạy thật.',unsupported:[],grinderRequired:[],appEntries:[],liveEnabled:true});
 if(url==='/api/servers')return reply([]);
 if(url==='/api/proxies')return reply({});
 if(url==='/api/slots')return reply([running]);
 if(url==='/api/slots/01/profile')return reply({slot:'01',role:'GRINDER',account:{server:'Bokken',username:'',characterName:''},network:{group:'shared'},buff:{},loot:{filter:[]},points:{},daily:{},support:{}});
 return {ok:false,status:404,json:async()=>({error:'NOT_FOUND'})};
};
const context=vm.createContext({document,assert,console,all,fetch,setTimeout:()=>0,setInterval:()=>0,clearInterval(){},URL,AbortController});
vm.runInContext(fs.readFileSync(path.join(__dirname,'../resources/farm/app.js'),'utf8'),context);
const labels=card=>all(card,n=>n.tag==='button').map(b=>b.textContent);
(async()=>{
 await vm.runInContext(`(async()=>{
  assert.equal(await signIn('a'.repeat(64),true),true);
  assert.equal(viewer,true);assert.equal($('notifyOpen').hidden,true);assert.ok(document.body.classList.contains('viewer'));
  assert.match($('banner').textContent,/^CHỈ XEM · /);
 })()`,context);
 console.log('PASS a viewer token signs in read-only: body.viewer set and the banner says CHỈ XEM');
 for(const id of ['dashboardActions','selectionTools','browserNotify','cloneSlot','profileTools','bulkStart','bulkStop'])
  assert.equal(document.getElementById(id).hidden,true,id);
 vm.runInContext('renderTable(slots)',context);
 assert.equal(all(document.getElementById('tableWrap'),n=>n.type==='checkbox').length,0);
 const viewerCard=vm.runInContext(`slotCard(slots[0])`,context);
 assert.deepEqual(labels(viewerCard),['Xem game']);
 console.log('PASS viewer cards keep progress but offer only “Xem game” (no settings, daily or Tà Thú controls)');
 let shown=null;context.showGame=game=>{shown=game;};context.featureTabs=()=>{};context.featureFields=()=>{};
 await vm.runInContext(`openSlot('01',false)`,context);
 assert.equal(shown,true);
 console.log('PASS opening a slot as viewer always shows the game view, never the settings form');
 vm.runInContext(`report(Error('VIEWER_READ_ONLY'))`,context);
 assert.match(document.getElementById('error').textContent,/chỉ xem/);
 console.log('PASS VIEWER_READ_ONLY from the daemon is explained in Vietnamese');
 role='admin';
 await vm.runInContext(`signIn('b'.repeat(64),true)`,context);
 assert.equal(vm.runInContext('viewer',context),false);assert.equal(document.getElementById('notifyOpen').hidden,false);assert.ok(!body.classList.contains('viewer'));
 const adminCard=vm.runInContext(`slotCard(slots[0])`,context);
 for(const l of ['Cài đặt','Xem game','Làm NV ngày','Làm Tà Thú'])assert.ok(labels(adminCard).includes(l),'admin card misses '+l);
 console.log('PASS the admin token keeps every control and clears viewer mode');
 const css=fs.readFileSync(path.join(__dirname,'../resources/farm/style.css'),'utf8');
 for(const sel of ['#add','#proxySettings','#resume','#settingsTab','#appTab','#settings','#app','.panel-foot'])assert.ok(css.includes('body.viewer '+sel),'css does not hide '+sel);
 console.log('PASS style.css hides add, proxy, resume, settings, app and save/start/stop/delete in viewer mode');
 assert.ok(!requests.some(([,m])=>m!=='GET'),'viewer flow sent a write request');
 console.log('PASS the viewer flow sends GET requests only');
})().catch(error=>{console.error(error);process.exitCode=1;});
