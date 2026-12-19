require('./UIPlanE.js')(`
tab='Hang động';featureFields();
const input=path=>all($('featureFields')).find(n=>n.dataset?.path===path);
assert.equal(input('cave.useToken').checked,false);
input('cave.schedule').checked=true;input('cave.schedule').onchange();
assert.equal(current.cave.schedule,true);assert.equal(current.cave.useToken,false);
tab='Danh vọng';featureFields();assert.ok(input('reputation.schedule'));
assert.equal(current.reputation.schedule,false);
assert.equal(input('reputation.skipBoss').checked,true);assert.equal(input('reputation.skipElite').checked,false);
input('reputation.noBuyFromLevel').value='40';input('reputation.noBuyFromLevel').onchange();
assert.equal(current.reputation.noBuyFromLevel,40);assert.equal(current.reputation.buyItems,false);
console.log('PASS Plan E cave scheduling independent of tokens and Ameji');
`);
