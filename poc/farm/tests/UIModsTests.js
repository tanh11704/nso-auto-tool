'use strict';
// Dashboard Mod & Play, Game Accounts, Web Users, Role Visibility & Slot Play Link tests (no DOM, no daemon).
const fs = require('node:fs'), path = require('node:path'), vm = require('node:vm'), assert = require('node:assert/strict');

class Element {
 constructor(tag) {
  this.tag = tag; this.children = []; this.dataset = {}; this.attributes = {};
  this.textContent = ''; this.value = ''; this.hidden = false; this.disabled = false;
  this.parentElement = {}; this.classes = new Set();
  const self = this;
  this.classList = {
   add(c) { self.classes.add(c); }, remove(c) { self.classes.delete(c); },
   toggle(c, on) { if (on === undefined ? !self.classes.has(c) : on) self.classes.add(c); else self.classes.delete(c); },
   contains(c) { return self.classes.has(c); }
  };
 }
 append(...nodes) { for (const n of nodes) if (n && typeof n === 'object') n.parentElement = this; this.children.push(...nodes); }
 appendChild(n) { this.append(n); return n; }
 replaceChildren(...nodes) { this.children = []; this.append(...nodes); }
 setAttribute(k, v) { this.attributes[k] = v; }
 removeAttribute(k) { delete this.attributes[k]; }
 addEventListener() {}
 querySelector() { return new Element('button'); }
 closest() { return this; }
 focus() {}
}

const elements = new Map(), body = new Element('body');
const document = {
 body,
 getElementById(id) { if (!elements.has(id)) elements.set(id, new Element('div')); return elements.get(id); },
 createElement: tag => new Element(tag),
 querySelector: () => null,
 addEventListener: () => {}
};
const all = (node, pred, out = []) => {
 if (node && typeof node === 'object') {
  if (pred(node)) out.push(node);
  for (const c of node.children || []) all(c, pred, out);
 }
 return out;
};

let role = 'admin', username = 'admin1';
const requests = [];
const modSha = 'a'.repeat(64);
const accId = 'acc-12345678';
const sampleSlot = { id: '01', owner: 'player1', mod: modSha, accountRef: accId, state: 'RUNNING', desired: true, role: 'GRINDER', server: 'Bokken', network: 'shared', rates: {}, snapshot: { characterName: 'Kenji', level: 40 }, daily: { phase: 'IDLE' }, taThu: { phase: 'IDLE' } };
const fetch = async (url, init = {}) => {
 requests.push([url, init.method || 'GET', init.body]);
 const reply = (data, status = 200) => ({ ok: status < 400, status, json: async () => data });
 if (url === '/api/login') return reply({ token: 'b'.repeat(64), role: 'player', username: 'player1' });
 if (url === '/api/info') return reply({ role, username, mode: 'fake', message: 'Mô phỏng.', unsupported: [], grinderRequired: [], appEntries: [], liveEnabled: false });
 if (url === '/api/servers') return reply([{ name: 'Bokken', verified: true }]);
 if (url === '/api/proxies') return reply({});
 if (url === '/api/slots') return reply([sampleSlot]);
 if (url === '/api/mods') return reply([
  { id: '', name: 'game.jar (gốc)', sha256: '0'.repeat(64), size: 0, midletName: 'nsotien', builtin: true },
  { id: modSha, name: 'Mod Test', sha256: modSha, size: 2048000, midletName: 'nsomod', uploadedBy: 'admin1', uploadedAt: '2026-12-17T00:00:00Z', builtin: false }
 ]);
 if (url === '/api/accounts') return reply([{ id: accId, label: 'Acc Chính', server: 'Bokken', username: 'u1', characterName: 'Kenji', hasPassword: true }]);
 if (url === '/api/users') return reply([{ username: 'admin1', role: 'admin', createdAt: '2026-12-17' }]);
 if (url === '/api/play') return reply({ slot: '02' });
 return reply({ error: 'NOT_FOUND' }, 404);
};

const context = vm.createContext({ document, assert, console, fetch, Headers, setTimeout: () => 0, setInterval: () => 0, clearInterval() {}, URL, AbortController, confirm: () => true });
vm.runInContext(fs.readFileSync(path.join(__dirname, '../resources/farm/app.js'), 'utf8'), context);

(async () => {
 // 1. Admin sign-in renders mods table with builtin + uploaded mod, Play & Delete buttons
 await vm.runInContext(`signIn('${'c'.repeat(64)}', true)`, context);
 assert.equal(vm.runInContext('role', context), 'admin');
 assert.ok(!body.classList.contains('player'));
 const modRows = elements.get('modRows');
 assert.equal(modRows.children.length, 2, '2 mod rows');
 const row0Btns = all(modRows.children[0], n => n.tag === 'button').map(b => b.textContent);
 const row1Btns = all(modRows.children[1], n => n.tag === 'button').map(b => b.textContent);
 assert.deepEqual(row0Btns, ['Chơi']);
 assert.deepEqual(row1Btns, ['Chơi', 'Xoá']);
 console.log('PASS admin sees built-in + mod rows with Play and Delete buttons');

 // 2. Clicking Play posts /api/play and renders link to /play.html#slot=02
 const playBtn = all(modRows.children[1], n => n.tag === 'button' && bMatch(n, 'Chơi'))[0];
 function bMatch(n, t) { return n.textContent === t; }
 await playBtn.onclick();
 assert.ok(requests.some(([u, m]) => u === '/api/play' && m === 'POST'));
 const bannerLinks = all(elements.get('playLinkBanner'), n => n.tag === 'a');
 assert.equal(bannerLinks[0].href, '/play.html#slot=02');
 console.log('PASS Play button opens new slot and shows link to /play.html#slot=02');

 // 3. Card has "Chơi trên web" link for admin/player
 const adminCard = vm.runInContext(`slotCard(slots[0])`, context);
 const cardPlayLinks = all(adminCard, n => n.tag === 'a' && n.textContent === 'Chơi trên web');
 assert.equal(cardPlayLinks.length, 1);
 assert.equal(cardPlayLinks[0].href, '/play.html#slot=01');
 console.log('PASS slot card includes "Chơi trên web" link');

 // 4. accountFields locks account fields when accountRef is chosen and unlocks on manual
 vm.runInContext(`current = { slot:'01', owner:'player1', role:'GRINDER', game:{mod:''}, account:{accountRef:'${accId}', server:'Bokken', username:'u1', characterName:'Kenji', passwordRef:'keychain:nso/account-${accId}'}, network:{group:'shared'} }; accountFields();`, context);
 const accInputs = all(elements.get('account'), n => n.tag === 'input' || n.tag === 'select');
 const lockedUser = accInputs.find(n => n.dataset?.path === 'account.username');
 assert.equal(lockedUser.disabled, true, 'username locked when accountRef selected');
 console.log('PASS slot settings lock server/username/character/password when an account is linked');

 // 5. Player role hides admin controls in CSS and removes Delete mod button
 role = 'player'; username = 'player1';
 await vm.runInContext(`signIn('${'d'.repeat(64)}', true)`, context);
 assert.ok(body.classList.contains('player'));
 const playerRow1Btns = all(elements.get('modRows').children[1], n => n.tag === 'button').map(b => b.textContent);
 assert.deepEqual(playerRow1Btns, ['Chơi']);
 const css = fs.readFileSync(path.join(__dirname, '../resources/farm/style.css'), 'utf8');
 assert.ok(css.includes('body.player .admin-only'), 'style.css hides admin-only for player');
 console.log('PASS player role sets body.player and omits mod Delete button');

 // 6. User login form submits /api/login
 document.getElementById('loginUser').value = 'player1';
 document.getElementById('loginPass').value = 'playerpass1';
 await document.getElementById('userLogin').onsubmit({ preventDefault() {} });
 assert.ok(requests.some(([u, m]) => u === '/api/login' && m === 'POST'));
 console.log('PASS userLogin form authenticates against /api/login');

 // 7. Live mode with empty accounts prompts to add an account and avoids empty POST /api/play
 const playCallsBefore = requests.filter(([u]) => u === '/api/play').length;
 vm.runInContext(`daemonTime = { mode: 'live' }; accounts = []; renderMods();`, context);
 const liveRow0Sel = all(elements.get('modRows').children[0], n => n.tag === 'select')[0];
 assert.match(liveRow0Sel.children[0].textContent, /Chưa có tài khoản/);
 assert.equal(elements.get('modAction').hidden, false, 'modAction guide visible for player without accounts');
 assert.equal(all(elements.get('modAction'), n => n.tag === 'button' && n.dataset.openAddSlot === '1').length, 1, 'player gets add-slot quick action');
 const livePlayBtn = all(elements.get('modRows').children[0], n => n.tag === 'button' && n.textContent === 'Chơi')[0];
 livePlayBtn.onclick();
 assert.equal(requests.filter(([u]) => u === '/api/play').length, playCallsBefore, 'no /api/play sent without account in live mode');
 assert.match(elements.get('modError').textContent, /Tài khoản game/);

 vm.runInContext(`role = 'admin'; renderMods();`, context);
 assert.equal(all(elements.get('modAction'), n => n.tag === 'button' && n.dataset.openAccounts === '1').length, 1, 'admin gets accounts quick action');

 vm.runInContext(`accounts = [{ id: 'acc-nopw', label: 'Acc Chưa MK', server: 'Bokken', username: 'no1', hasPassword: false }]; renderMods();`, context);
 const noPwSel = all(elements.get('modRows').children[0], n => n.tag === 'select')[0];
 assert.ok(noPwSel.children.some(o => /chưa đặt mật khẩu/.test(o.textContent)), 'account without password is labeled clearly');
 const noPwPlayBtn = all(elements.get('modRows').children[0], n => n.tag === 'button' && n.textContent === 'Chơi')[0];
 noPwPlayBtn.onclick();
 assert.equal(requests.filter(([u]) => u === '/api/play').length, playCallsBefore, 'no /api/play sent when selected account has no password');
 assert.match(elements.get('modError').textContent, /mật khẩu/);
 assert.equal(elements.get('modAction').hidden, false);

 const html = fs.readFileSync(path.join(__dirname, '../resources/farm/index.html'), 'utf8');
 assert.match(html, /Tên hiển thị mod.*id="modName"[^>]*name="nso_mod_display_title"[^>]*readonly/);
 assert.match(html, /id="modAction"/);
 console.log('PASS live mode without accounts or password prompts clearly with quick actions and autofill guard');
})().catch(e => { console.error(e); process.exitCode = 1; });
