require('./UIPlanE.js')(`
tab='Hang động';featureFields();
const input=path=>all($('featureFields')).find(n=>n.dataset?.path===path);
assert.equal(input('cave.useToken').checked,false);
input('cave.schedule').checked=true;input('cave.schedule').onchange();
assert.equal(current.cave.schedule,true);assert.equal(current.cave.useToken,false);
tab='Danh vọng';featureFields();assert.ok(input('reputation.schedule'));
assert.equal(current.reputation.schedule,false);
console.log('PASS Plan E cave scheduling independent of tokens and Ameji');
`);
