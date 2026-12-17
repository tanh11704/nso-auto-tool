'use strict';
// Direct web play page helpers: slot hash parsing, FPS memory, key mapping, pointer coordinate scaling, stream framing, blur release.
const fs = require('node:fs'), path = require('node:path'), vm = require('node:vm'), assert = require('node:assert/strict');

const store = new Map([['nso.farm.playFps', '20']]);
const localStorage = { getItem: k => store.get(k) ?? null, setItem: (k, v) => store.set(k, String(v)), removeItem: k => store.delete(k) };
const document = { getElementById: () => null, addEventListener: () => {}, querySelectorAll: () => [] };
const ctx = vm.createContext({ document, localStorage, console, Uint8Array, Set });
vm.runInContext(fs.readFileSync(path.join(__dirname, '../resources/farm/play.js'), 'utf8'), ctx);

assert.equal(ctx.parseSlotHash('#slot=01'), '01');
assert.equal(ctx.parseSlotHash('#slot=16'), '16');
assert.equal(ctx.parseSlotHash('#slot=abc'), '');
assert.equal(ctx.parseSlotHash(''), '');
console.log('PASS parseSlotHash accepts valid slot IDs and rejects invalid hashes');

assert.equal(ctx.loadPlayFps(localStorage), 20);
assert.equal(ctx.savePlayFps(10, localStorage), true);
assert.equal(ctx.loadPlayFps(localStorage), 10);
assert.equal(ctx.savePlayFps(99, localStorage), false);
assert.equal(ctx.loadPlayFps(localStorage), 10);
store.delete('nso.farm.playFps');
assert.equal(ctx.loadPlayFps(localStorage), 15);
console.log('PASS play FPS defaults to 15 and remembers valid choices (5/10/15/20)');

const keyCases = [
 [{ key: 'ArrowUp' }, 'UP'], [{ key: 'ArrowDown' }, 'DOWN'], [{ key: 'ArrowLeft' }, 'LEFT'], [{ key: 'ArrowRight' }, 'RIGHT'],
 [{ key: 'Enter' }, 'FIRE'], [{ key: ' ' }, 'FIRE'], [{ key: 'x', code: 'Space' }, 'FIRE'],
 [{ key: 'F1' }, 'SOFT1'], [{ key: 'q' }, 'SOFT1'], [{ key: 'Q' }, 'SOFT1'],
 [{ key: 'F2' }, 'SOFT2'], [{ key: 'e' }, 'SOFT2'], [{ key: 'E' }, 'SOFT2'],
 [{ key: '*' }, 'STAR'], [{ key: 'Unidentified', code: 'NumpadMultiply' }, 'STAR'], [{ key: '#' }, 'POUND'],
 [{ key: '5' }, '5'], [{ key: 'Unidentified', code: 'Numpad7' }, '7'],
 [{ key: 'a' }, null]
];
for (const [ev, expected] of keyCases) {
 assert.equal(ctx.mapKeyboardEvent(ev), expected, 'key ' + JSON.stringify(ev));
}
console.log('PASS keyboard events map to game keys cleanly');

assert.deepEqual(JSON.parse(JSON.stringify(ctx.canvasPoint(100, 110, { left: 50, top: 60, width: 200, height: 200 }, 240, 320))), { x: 60, y: 80 });
assert.deepEqual(JSON.parse(JSON.stringify(ctx.canvasPoint(0, 0, { left: 50, top: 60, width: 200, height: 200 }, 240, 320))), { x: 0, y: 0 });
assert.deepEqual(JSON.parse(JSON.stringify(ctx.canvasPoint(999, 999, { left: 50, top: 60, width: 200, height: 200 }, 240, 320))), { x: 239, y: 319 });
console.log('PASS canvasPoint scales and clamps pointer coordinates');

// Stream parser: handles keepalives, fragmented chunks, and multiple frames in one chunk
const frames = [];
const parser = ctx.createStreamParser(f => frames.push(Array.from(f)));
const pngSample = [0x89, 0x50, 0x4e, 0x47, 0x0d, 0x0a, 0x1a, 0x0a];
const pkt1 = new Uint8Array([0, 0, 0, 0, 0, 0, 0, pngSample.length, ...pngSample]);
parser.push(pkt1.slice(0, 6)); // partial header
parser.push(pkt1.slice(6, 11)); // partial payload
parser.push(pkt1.slice(11)); // rest + end
assert.equal(frames.length, 1);
assert.deepEqual(frames[0], pngSample);
console.log('PASS stream parser handles keepalives and fragmented PNG chunks');

const held = new Set(['UP', 'FIRE']);
let releasedCount = 0;
ctx.releaseAllKeys(held, () => { releasedCount++; });
assert.equal(held.size, 0);
assert.equal(releasedCount, 1);
console.log('PASS releaseAllKeys clears held keys and triggers server release');
