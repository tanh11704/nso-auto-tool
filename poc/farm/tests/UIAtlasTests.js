'use strict';
require('./UIPlanE')(`
const catalog={mapVersion:7};
serverExtras.set('Bokken',{atlas:{version:7,maps:{5:{npcs:[13],mobs:{4:{min:30,max:35}}}}}});
const atlas=atlasData('Bokken',catalog);
assert.deepEqual([...atlas.npcs.get(13)],[5]);
assert.equal(atlas.mobs.get(4)[0].max,35);
assert.equal(atlasData('Kunai',catalog).mobs.size,0);
assert.equal(atlasData('Bokken',{mapVersion:8}).npcs.size,0);
const slot=slots[0];slot.server='Bokken';slot.snapshot={inGame:true,skills:[{id:1}]};
assert.equal(catalogRows('Kunai','skills',catalog,atlas).length,0);
assert.equal(catalogRows('Bokken','skills',catalog,atlas)[0].slot,'01');
const item={slot:2,type:1,id:9,options:[],count:1,level:2,upgrade:0};
renderInventory($('deskBody'),slot,{gearKnown:true,gear:[item],bag:[{...item,id:10}]});
assert.ok(all($('deskBody')).some(n=>n.textContent?.includes('Đang mặc cùng loại')));
assert.deepEqual(featureGroups.flatMap(g=>g[1]).sort(),[...tabs].sort());
console.log('PASS atlas isolation, catalog version, equipment and settings groups');
`);
