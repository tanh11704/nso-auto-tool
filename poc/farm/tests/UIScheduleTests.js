require('./UIPlanE.js')(`
tab='Lịch ngày';featureFields();
const find=label=>all($('featureFields')).find(n=>n.tag==='button'&&n.textContent===label);
assert.equal(dayRows().map(i=>i.kind).join(','),'DAILY,TA_THU');
find('↓').onclick();assert.equal(current.schedule.legacy,false);
assert.equal(dayRows()[0].kind,'TA_THU');
find('Thêm mục').onclick();assert.equal(dayRows()[2].kind,'REST');
find('Xóa').onclick();assert.equal(dayRows().length,2);
find('Dùng giờ trong từng tab').onclick();assert.equal(dayRows()[0].kind,'DAILY');
console.log('PASS Plan E schedule migration, order, rest, delete, restore');
`);
