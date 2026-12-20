'use strict';
require('./UIPlanE')(`
(async()=>{
 const dialog=$('deskDialog'),root=$('deskContent');
 dialog.showModal=()=>{dialog.open=true;};
 root.querySelectorAll=selector=>all(root).filter(d=>d.tag==='details'&&(selector==='details'||d.open));
 let queued,calls=0;
 globalThis.setTimeout=fn=>{queued=fn;return 1;};
 globalThis.clearTimeout=()=>{};
 const slot=slots[0];slot.server='Bisento';slot.snapshot.inGame=true;
 gameData.Bisento={items:[]};
 const fixture=(id,slot,element)=>({id,slot,type:0,count:1,level:59,element:calls>1?element:0,details:calls>1,options:calls>1?[{label:'HP',value:88,active:true}]:[]});
 api=async()=>{calls++;return {bag:[fixture(172,33,3)],gear:[fixture(168,0,2)],gearKnown:true};};
 await showInventory(slot);
 const row=root.querySelectorAll('details').at(-1);row.open=true;dialog.scrollTop=510;
 assert.ok(all(row).some(e=>e.textContent==='Đọc lại thuộc tính'));
 await queued();
 const updated=root.querySelectorAll('details').at(-1);
 assert.ok(updated.open);assert.equal(dialog.scrollTop,510);
 for(const label of ['Phong','Thủy','HP 88'])assert.ok(all(updated).some(e=>e.textContent===label),label);
 await queued();assert.equal(calls,3);
 dialog.open=false;await queued();assert.equal(calls,3);
 console.log('PASS inventory refresh: bag, gear, expanded row, scroll and close');
})()
`).catch(e=>{console.error(e);process.exitCode=1;});
