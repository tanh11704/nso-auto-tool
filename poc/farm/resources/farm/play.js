'use strict';
const PLAY_FPS_OPTIONS = [5, 10, 15, 20];
const PLAY_FPS_KEY = 'nso.farm.playFps';
const TOKEN_KEY = 'nso.farm.token';

const STATE_LABELS = {
 CONFIGURED: 'Đã cấu hình', STARTING: 'Đang khởi động', LOGGING_IN: 'Đang đăng nhập',
 IN_GAME: 'Trong game', RUNNING: 'Đang chạy', RECONNECTING: 'Đang kết nối lại',
 STOPPING: 'Đang dừng', ERROR: 'Lỗi'
};

function parseSlotHash(hash) {
 const m = /^#slot=([0-9]{2,3})$/.exec(String(hash || '').trim());
 return m ? m[1] : '';
}

function loadPlayFps(storage = globalThis.localStorage) {
 try {
  const v = Number(storage?.getItem(PLAY_FPS_KEY));
  return PLAY_FPS_OPTIONS.includes(v) ? v : 15;
 } catch {
  return 15;
 }
}

function savePlayFps(value, storage = globalThis.localStorage) {
 const v = Number(value);
 if (!PLAY_FPS_OPTIONS.includes(v)) return false;
 try { storage?.setItem(PLAY_FPS_KEY, String(v)); } catch {}
 return true;
}

function mapKeyboardEvent(e) {
 if (!e) return null;
 const k = e.key;
 if (k === 'ArrowUp') return 'UP';
 if (k === 'ArrowDown') return 'DOWN';
 if (k === 'ArrowLeft') return 'LEFT';
 if (k === 'ArrowRight') return 'RIGHT';
 if (k === 'Enter' || k === ' ' || k === 'Spacebar') return 'FIRE';
 if (k === 'F1' || k === 'q' || k === 'Q') return 'SOFT1';
 if (k === 'F2' || k === 'e' || k === 'E') return 'SOFT2';
 if (k === '*') return 'STAR';
 if (k === '#') return 'POUND';
 if (typeof k === 'string' && /^[0-9]$/.test(k)) return k;
 const code = e.code;
 if (code === 'Space') return 'FIRE';
 if (code === 'NumpadMultiply') return 'STAR';
 const np = typeof code === 'string' ? /^Numpad([0-9])$/.exec(code) : null;
 if (np) return np[1];
 return null;
}

function canvasPoint(clientX, clientY, rect, frameWidth, frameHeight) {
 if (!rect || !rect.width || !rect.height || !frameWidth || !frameHeight) return null;
 const x = Math.max(0, Math.min(frameWidth - 1, Math.floor((clientX - rect.left) * frameWidth / rect.width)));
 const y = Math.max(0, Math.min(frameHeight - 1, Math.floor((clientY - rect.top) * frameHeight / rect.height)));
 return { x, y };
}

function createStreamParser(onFrame) {
 let buf = new Uint8Array(0);
 return {
  push(chunk) {
   if (!chunk || !chunk.length) return;
   const next = new Uint8Array(buf.length + chunk.length);
   next.set(buf, 0);
   next.set(chunk, buf.length);
   buf = next;
   while (buf.length >= 4) {
    const len = ((buf[0] << 24) >>> 0) + (buf[1] << 16) + (buf[2] << 8) + buf[3];
    if (len === 0) {
     buf = buf.slice(4);
     continue;
    }
    if (len > 8 * 1024 * 1024) throw Error('FRAME_TOO_LARGE');
    if (buf.length < 4 + len) break;
    const frame = buf.slice(4, 4 + len);
    buf = buf.slice(4 + len);
    onFrame(frame);
   }
  }
 };
}

function releaseAllKeys(heldKeys, sendRelease) {
 const hadKeys = heldKeys && heldKeys.size > 0;
 if (heldKeys) heldKeys.clear();
 if (typeof sendRelease === 'function') sendRelease(hadKeys);
 return hadKeys;
}

let slotId = '';
let playToken = '';
let playFps = loadPlayFps();
let frameWidth = 240;
let frameHeight = 320;
const heldKeys = new Set();
let pointerDown = false;
let lastPointerMoveAt = 0;
let streamAbort = null;
let renderingFrame = false;
let pendingFrameBytes = null;
let modsCache = [];
let accountsCache = [];

const $ = id => document.getElementById(id);

function getToken() {
 if (/^[0-9a-f]{64}$/i.test(playToken)) return playToken;
 try {
  const stored = globalThis.localStorage?.getItem(TOKEN_KEY) || '';
  if (/^[0-9a-f]{64}$/i.test(stored)) { playToken = stored; return playToken; }
 } catch {}
 return '';
}

function redirectHome() {
 try { globalThis.localStorage?.removeItem(TOKEN_KEY); } catch {}
 if (globalThis.location) globalThis.location.href = '/';
}

async function playApi(path, method = 'GET', body) {
 const t = getToken();
 if (!t) { redirectHome(); throw Error('UNAUTHORIZED'); }
 const r = await fetch('/api/' + path, {
  method,
  headers: { Authorization: 'Bearer ' + t, ...(body === undefined ? {} : { 'Content-Type': 'application/json' }) },
  body: body === undefined ? undefined : JSON.stringify(body)
 });
 if (r.status === 401) { redirectHome(); throw Error('UNAUTHORIZED'); }
 if (!r.ok) {
  let e;
  try { e = await r.json(); } catch { e = { error: 'HTTP ' + r.status }; }
  throw Error(e.error || ('HTTP ' + r.status));
 }
 return r.json();
}

function sendKey(key, action) {
 if (!slotId) return;
 playApi('slots/' + slotId + '/play-key', 'POST', { key, action }).catch(e => {
  if (e.message !== 'INPUT_RATE_LIMIT' && e.message !== 'SLOT_NOT_RUNNING' && $('playError')) {
   $('playError').textContent = e.message;
  }
 });
}

function sendPointer(action, x, y) {
 if (!slotId) return;
 playApi('slots/' + slotId + '/play-pointer', 'POST', { action, x, y }).catch(e => {
  if (e.message !== 'INPUT_RATE_LIMIT' && e.message !== 'SLOT_NOT_RUNNING' && $('playError')) {
   $('playError').textContent = e.message;
  }
 });
}

function triggerReleaseAll() {
 pointerDown = false;
 releaseAllKeys(heldKeys, () => {
  if (!slotId) return;
  playApi('slots/' + slotId + '/play-release', 'POST', {}).catch(() => {});
 });
}

async function renderFrameBytes(bytes) {
 if (renderingFrame) {
  pendingFrameBytes = bytes;
  return;
 }
 renderingFrame = true;
 try {
  let cur = bytes;
  while (cur) {
   const blob = new Blob([cur], { type: 'image/png' });
   const bmp = await createImageBitmap(blob);
   const canvas = $('playCanvas');
   if (canvas) {
    if (bmp.width && bmp.height && (canvas.width !== bmp.width || canvas.height !== bmp.height)) {
     canvas.width = bmp.width;
     canvas.height = bmp.height;
    }
    frameWidth = bmp.width || frameWidth;
    frameHeight = bmp.height || frameHeight;
    const ctx = canvas.getContext('2d');
    if (ctx) ctx.drawImage(bmp, 0, 0);
   }
   bmp.close?.();
   cur = pendingFrameBytes;
   pendingFrameBytes = null;
  }
 } catch {
  // Ignore invalid/cancelled decode frames.
 } finally {
  renderingFrame = false;
 }
}

async function startStream() {
 streamAbort?.abort();
 streamAbort = new AbortController();
 const signal = streamAbort.signal;
 while (!signal.aborted) {
  try {
   const t = getToken();
   if (!t) { redirectHome(); return; }
   const r = await fetch('/api/slots/' + slotId + '/stream?fps=' + playFps, {
    headers: { Authorization: 'Bearer ' + t },
    signal
   });
   if (r.status === 401) { redirectHome(); return; }
   if (!r.ok) {
    let e;
    try { e = await r.json(); } catch { e = { error: 'STREAM_' + r.status }; }
    throw Error(e.error || 'STREAM_FAILED');
   }
   if ($('playError')) $('playError').textContent = '';
   const reader = r.body.getReader();
   const parser = createStreamParser(frame => { renderFrameBytes(frame); });
   while (true) {
    const chunk = await reader.read();
    if (chunk.done) break;
    parser.push(chunk.value);
   }
   if (signal.aborted) return;
  } catch (e) {
   if (signal.aborted) return;
   if ($('playError') && e.message !== 'AbortError') {
    $('playError').textContent = 'Mất luồng hình (' + e.message + '), đang kết nối lại…';
   }
  }
  await new Promise(resolve => setTimeout(resolve, 1000));
 }
}

async function refreshStatus() {
 if (!slotId) return;
 try {
  const list = await playApi('slots');
  const slot = list.find(s => s.id === slotId);
  if (!slot) {
   $('playStatus').textContent = 'Không tìm thấy ô';
   $('playStatus').className = 'badge error';
   $('playMeta').textContent = 'Ô ' + slotId + ' không tồn tại hoặc bạn không có quyền xem.';
   return;
  }
  const mod = modsCache.find(m => m.id === (slot.mod || ''))?.name || (slot.mod ? slot.mod.slice(0, 12) + '…' : 'game.jar (gốc)');
  const acc = accountsCache.find(a => a.id === slot.accountRef)?.label || slot.snapshot?.characterName || 'Ô ' + slot.id;
  const stLabel = STATE_LABELS[slot.state] || slot.state;
  $('playTitle').textContent = 'Ô ' + slot.id + ' · ' + mod;
  $('playStatus').textContent = stLabel;
  $('playStatus').className = 'badge' + (slot.state === 'RUNNING' ? ' running' : slot.state === 'ERROR' ? ' error' : '');
  const parts = ['Ô ' + slot.id, 'Mod: ' + mod, 'Tài khoản: ' + acc, 'Server: ' + slot.server];
  if (slot.snapshot?.map !== undefined) parts.push('Map ' + slot.snapshot.map + ' / Khu ' + slot.snapshot.zone);
  if (slot.error) parts.push('Lỗi: ' + slot.error);
  else if (slot.reason) parts.push(slot.reason);
  $('playMeta').textContent = parts.join(' · ');
  $('playStart').disabled = !!slot.desired;
  $('playStop').disabled = !slot.desired;
 } catch (e) {
  if (e.message !== 'UNAUTHORIZED' && $('playError')) $('playError').textContent = e.message;
 }
}

function initPlay() {
 slotId = parseSlotHash(globalThis.location?.hash);
 if (!slotId) {
  if ($('playError')) $('playError').textContent = 'Thiếu mã ô trên URL (ví dụ /play.html#slot=01).';
  return;
 }
 if (!getToken()) { redirectHome(); return; }

 const fpsSel = $('playFps');
 fpsSel.replaceChildren();
 for (const v of PLAY_FPS_OPTIONS) {
  const o = document.createElement('option');
  o.value = String(v);
  o.textContent = v + ' FPS' + (v === 15 ? ' (mặc định)' : '');
  fpsSel.append(o);
 }
 fpsSel.value = String(playFps);
 fpsSel.onchange = () => {
  playFps = Number(fpsSel.value);
  savePlayFps(playFps);
  startStream();
 };

 $('playStart').onclick = async () => {
  try { await playApi('slots/' + slotId + '/start', 'POST', {}); await refreshStatus(); } catch (e) { $('playError').textContent = e.message; }
 };
 $('playStop').onclick = async () => {
  triggerReleaseAll();
  try { await playApi('slots/' + slotId + '/stop', 'POST', {}); await refreshStatus(); } catch (e) { $('playError').textContent = e.message; }
 };

 const stage = $('playStage');
 const setFs = on => {
  stage.classList.toggle('zoomed', on);
  if (on) stage.requestFullscreen?.().catch(() => {});
  else if (document.fullscreenElement) document.exitFullscreen?.().catch(() => {});
 };
 $('playFullscreen').onclick = () => setFs(true);
 $('playExitFs').onclick = () => setFs(false);
 document.addEventListener('fullscreenchange', () => {
  if (!document.fullscreenElement && stage.classList.contains('zoomed')) stage.classList.remove('zoomed');
 });

 const canvas = $('playCanvas');
 canvas.addEventListener('pointerdown', e => {
  const pt = canvasPoint(e.clientX, e.clientY, canvas.getBoundingClientRect(), frameWidth, frameHeight);
  if (!pt) return;
  e.preventDefault();
  canvas.focus?.();
  canvas.setPointerCapture?.(e.pointerId);
  pointerDown = true;
  lastPointerMoveAt = Date.now();
  sendPointer('down', pt.x, pt.y);
 });
 canvas.addEventListener('pointermove', e => {
  if (!pointerDown) return;
  const now = Date.now();
  if (now - lastPointerMoveAt < 33) return;
  lastPointerMoveAt = now;
  const pt = canvasPoint(e.clientX, e.clientY, canvas.getBoundingClientRect(), frameWidth, frameHeight);
  if (pt) sendPointer('move', pt.x, pt.y);
 });
 const endPointer = e => {
  if (!pointerDown) return;
  pointerDown = false;
  const pt = canvasPoint(e.clientX, e.clientY, canvas.getBoundingClientRect(), frameWidth, frameHeight);
  if (pt) sendPointer('up', pt.x, pt.y);
 };
 canvas.addEventListener('pointerup', endPointer);
 canvas.addEventListener('pointercancel', endPointer);

 document.addEventListener('keydown', e => {
  if (e.key === 'Escape' && stage.classList.contains('zoomed')) { setFs(false); return; }
  if (e.target && ['INPUT', 'TEXTAREA', 'SELECT'].includes(e.target.tagName)) return;
  const key = mapKeyboardEvent(e);
  if (!key) return;
  e.preventDefault();
  if (e.repeat) return;
  if (!heldKeys.has(key)) {
   heldKeys.add(key);
   sendKey(key, 'down');
  }
 });
 document.addEventListener('keyup', e => {
  if (e.target && ['INPUT', 'TEXTAREA', 'SELECT'].includes(e.target.tagName)) return;
  const key = mapKeyboardEvent(e);
  if (!key) return;
  e.preventDefault();
  heldKeys.delete(key);
  sendKey(key, 'up');
 });

 for (const btn of document.querySelectorAll('#virtualPad button[data-key]')) {
  const key = btn.dataset.key;
  btn.addEventListener('pointerdown', e => {
   e.preventDefault();
   btn.setPointerCapture?.(e.pointerId);
   if (!heldKeys.has(key)) { heldKeys.add(key); sendKey(key, 'down'); }
  });
  const up = e => {
   e.preventDefault();
   if (heldKeys.has(key)) { heldKeys.delete(key); sendKey(key, 'up'); }
  };
  btn.addEventListener('pointerup', up);
  btn.addEventListener('pointercancel', up);
 }

 if (typeof window !== 'undefined' && window.addEventListener) window.addEventListener('blur', triggerReleaseAll);
 document.addEventListener('visibilitychange', () => { if (document.hidden) triggerReleaseAll(); });

 Promise.all([playApi('mods').catch(() => []), playApi('accounts').catch(() => [])]).then(([m, a]) => {
  modsCache = m;
  accountsCache = a;
  refreshStatus();
 });
 refreshStatus();
 setInterval(refreshStatus, 2000);
 startStream();
}

if (typeof document !== 'undefined' && document.getElementById('playCanvas')?.getContext) {
 initPlay();
}
