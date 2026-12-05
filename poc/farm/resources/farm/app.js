'use strict';
let token='',slots=[],servers=[],proxies={},current=null,tab='Tính năng',group='shared',streamController=null,frameTimer=null,frameUrl=null,loadingFrame=false;
const $=id=>document.getElementById(id),el=(tag,text,cls)=>{const n=document.createElement(tag);if(text!==undefined)n.textContent=text;if(cls)n.className=cls;return n;};
const get=(o,path)=>path.split('.').reduce((v,k)=>v[k],o),set=(o,path,v)=>{const p=path.split('.');let obj=o;for(const k of p.slice(0,-1))obj=obj[k];obj[p.at(-1)]=v;};
function authHeader(){
 if(!/^[0-9a-f]{64}$/i.test(token))throw Error('INVALID_ACCESS_TOKEN');
 return 'Bearer '+token;
}
async function api(path,method='GET',body){const r=await fetch('/api/'+path,{method,headers:{Authorization:authHeader(),...(body===undefined?{}:{'Content-Type':'application/json'})},body:body===undefined?undefined:JSON.stringify(body)});if(!r.ok){let e;try{e=await r.json();}catch{e={error:'HTTP '+r.status};}throw Error(e.error);}return r.json();}
const errorMessages={INVALID_ACCESS_TOKEN:'Token không hợp lệ. Hãy dán đúng chuỗi 64 ký tự 0–9/a–f từ file token, không dán lệnh hoặc đường dẫn.',UNSUPPORTED_FAR_BUFF:'Bật chế độ tới buff rồi quay về trong Nhóm / Buff để dùng buff xa.',P5_WINDOW_EXPIRED:'Lượt thử P5 đã hết thời gian.',PINNED_SERVER_CHANGED:'Server đã chọn nằm ngoài lượt P5 đang mở.',PROXY_GCF_NOT_READY:'IP riêng (proxy) chưa hỗ trợ chạy thật; chuyển ô sang Chung IP.',SERVER_DNS_FAILED:'Không phân giải được địa chỉ server; kiểm tra mạng rồi thử lại.',SERVER_NOT_IN_CATALOG:'Server không có trong danh sách đã ghim.',CREDENTIALS_REQUIRED:'Chưa lưu mật khẩu cho ô này.',NETWORK_GATE_P5:'Daemon đang chạy offline; khởi động lại với --mode live để chạy thật.'};
function report(e,target='error'){$(target).textContent=errorMessages[e.message]||e.message;}
function clearError(){ $('error').textContent='';$('panelError').textContent=''; }
const labels={CONFIGURED:'Đã cấu hình',STARTING:'Đang khởi động',LOGGING_IN:'Đang đăng nhập',IN_GAME:'Trong game',RUNNING:'Đang chạy',RECONNECTING:'Đang kết nối lại',STOPPING:'Đang dừng',ERROR:'Lỗi'};
Object.assign(errorMessages,{BUFF_TARGET_SLOT_NOT_FOUND:'Ô mục tiêu không còn tồn tại.',BUFF_TARGET_SERVER_MISMATCH:'Các ô mục tiêu phải cùng server với Quạt.',BUFF_SELF_TARGET:'Quạt không thể chọn chính ô của mình.',BUFF_TARGET_SLOT_LIST_INVALID:'Danh sách mục tiêu không hợp lệ hoặc có ô bị lặp.',BUFF_TARGET_SLOT_IN_USE:'Bỏ tick ô này trong cấu hình các Quạt trước khi xoá.'});
const activityLabels={ZONE_REJECTED:'Khu không vào được; tạm bỏ chuyến và chờ thử lại',BUFF_STATION:'Buff theo điểm chờ',WAITING_ACTIVATION:'Đang bật auto buff',BUFF_HOME:'Đã về điểm chờ',BUFF_WAITING_READY:'Chờ skill / hồi MP tại điểm chờ',BUFF_RETURNING:'Đang quay về điểm chờ',BUFF_OUTBOUND:'Đang tới buff',WAITING_ZONE_POLE:'Chưa tìm thấy cột khu; hãy chọn vị trí lúc bắt đầu nếu map không có cột',WAITING_SHARED_TARGET:'Chờ vị trí mục tiêu; không dò khu',FOLLOW_SHARED_ZONE:'Đang tới đúng khu được chia sẻ',FOLLOW_MAP_COOLDOWN:'Đang chờ lượt đổi map',GRINDING:'Đang đánh quái',BUFFING:'Đang buff',WAITING_TARGET:'Đang chờ mục tiêu',RECOVERING_MP:'Đang hồi MP',FOLLOW_TARGET_MAP:'Đang tới map của mục tiêu',FOLLOW_SEARCHING_ZONE:'Đang tìm khu của mục tiêu',FOLLOW_WAITING_ZONE_ACK:'Đang chờ đổi khu',FOLLOW_TRAVELLING:'Đang di chuyển tới mục tiêu',FOLLOW_APPROACHING:'Đang tiến vào tầm buff',FOLLOW_WAITING_VISIBILITY:'Đang tìm lại mục tiêu',FOLLOW_ZONE_COOLDOWN:'Đang chờ lượt đổi khu',FOLLOW_MOVE_COOLDOWN:'Đang tiếp cận mục tiêu',FOLLOW_PATH_BLOCKED:'Chưa đi được tới mục tiêu; sẽ thử lại',FOLLOW_IN_RANGE:'Mục tiêu đã trong tầm buff',WAITING_SUPPORT_SKILL:'Chưa có skill hỗ trợ phù hợp',FAN_CLASS_REQUIRED:'Nhân vật cần thuộc phái Quạt',BUFF_WATCHDOG_DISABLED:'Auto buff đã dừng do xung đột chế độ; hãy Dừng rồi Bắt đầu lại'};
function activity(s){if(s.error)return errorMessages[s.error]||s.error;if(['RECOVERING_MP','BUFF_WATCHDOG_DISABLED'].includes(s.reason))return activityLabels[s.reason]||s.reason;const follow=s.snapshot.followReason;if(s.state==='RUNNING'&&s.role==='BUFFER'&&follow&&follow!=='DISABLED')return activityLabels[follow]||activityLabels[s.reason]||s.reason;return activityLabels[s.reason]||s.reason;}
const networkLabel=n=>n==='shared'?'Chung IP':n==='auto'?'Tự gán proxy':n;
const uptime=sec=>{const m=Math.floor((sec||0)/60);return m<60?m+' phút':Math.floor(m/60)+' giờ '+(m%60)+' phút';};
function slotCard(s){
 const snap=s.snapshot||{},card=el('article',undefined,'card'),top=el('div',undefined,'card-top'+(s.role==='BUFFER'?' buffer':'')),row=el('div',undefined,'row');
 row.append(el('span','Ô '+s.id,'muted'),el('span',labels[s.state]||s.state,'badge'+(s.state==='RUNNING'?' running':s.state==='ERROR'?' error':'')));
 const name=el('strong',snap.characterName||'Ô '+s.id);name.title=name.textContent;top.append(row,name);
 const body=el('div',undefined,'card-body'),meta=el('div',undefined,'card-meta');
 for(const t of [s.role==='BUFFER'?'Quạt buff':'Đánh quái',s.server,networkLabel(s.network)])meta.append(el('span',t,'chip'));
 const m=el('div',undefined,'metrics');
 for(const [k,v] of [['Cấp',snap.level??'—'],['Map / khu',snap.map===undefined?'—':snap.map+' / '+snap.zone],['Thời gian treo',uptime(s.uptimeSeconds)],['HP / MP',snap.hp===undefined?'—':snap.hp+' / '+snap.mp],['Yên',snap.yen??'—'],['Kinh nghiệm',snap.exp??'—']]){const cell=el('div');cell.append(el('span',k),el('b',String(v)));m.append(cell);}
 const note=el('p',activity(s)||(s.desired?'Đang chờ trạng thái…':'Chưa chạy · mở Cài đặt rồi bấm Bắt đầu'),'status-note'+(s.error?' error':''));note.title=note.textContent;
 const line=(...parts)=>{const p=el('p');p.append(...parts);p.title=p.textContent;return p;},box=el('div',undefined,'info-box'+(s.role==='BUFFER'?' buffer':''));
 const party=line('Nhóm: '+((snap.partyMembers||[]).join(', ')||'chưa có'));
 if(s.role==='BUFFER'){
  const target=snap.sharedTargetSlot?line('Đang tới ',el('b','Ô '+snap.sharedTargetSlot),' · Map '+(snap.sharedTargetMap??'—')+' · Khu '+(snap.sharedTargetZone??'—')):line('Đang chờ mục tiêu cần buff');
  box.append(target,line('Còn ',el('b',String(snap.remainingTargets??0)),' mục tiêu · Buff: '+(snap.buffCastsSent??0)+' · Hồi sinh: '+(snap.reviveCastsSent??0)),party);
 }else{
  const fans=slots.filter(b=>b.role==='BUFFER'&&(b.snapshot?.sharedTargets||[]).some(t=>t.sourceSlot===s.id));
  box.append(fans.length?line('Quạt phục vụ: ',el('b',fans.map(b=>'Ô '+b.id+(b.snapshot.characterName?' · '+b.snapshot.characterName:'')).join(', '))):line('Chưa có Quạt phục vụ'),party,
   line('Toạ độ: '+(snap.selfX===undefined?'—':snap.selfX+', '+snap.selfY)));
 }
 body.append(meta,m,note,box);
 const actions=el('div',undefined,'card-actions');
 for(const [label,game] of [['Cài đặt',false],['Xem game',true]]){const key=s.id+':'+game,b=el('button',label,'secondary');b.disabled=!!opening;if(opening===key){b.classList.add('busy');b.setAttribute('aria-busy','true');b.textContent='Đang mở…';}b.onclick=()=>openFrom(b,'Đang mở…',key,()=>openSlot(s.id,game));actions.append(b);}
 body.append(actions);card.append(top,body);return card;
}
function render(){
 const cards=$('cards');cards.replaceChildren();
 const shown=slots.filter(s=>group==='shared'?s.network==='shared':s.network!=='shared');
 for(const s of shown)cards.append(slotCard(s));
 if(!shown.length)cards.append(el('p','Chưa có ô trong nhóm này. Chọn “+ Thêm ô” để cấu hình.','empty'));
 $('proxySummary').textContent=group==='shared'?'':Object.entries(proxies).map(([id,p])=>id+': '+slots.filter(s=>s.network===id).length+'/'+p.maxSlots+' ô · chưa kiểm tra mạng').join(' | ');
 if(current&&!panelBusy){const s=slots.find(s=>s.id===current.slot);$('start').disabled=!!s?.desired;$('stop').disabled=!s?.desired;}
}
let panelBusy=false;
/* One in-flight request per button; the label shows progress and every button in `lock` stays disabled until it settles. */
async function busy(button,label,fn,lock=[button]){
 if(!button||button.dataset.busy)return;
 const text=button.textContent,before=lock.map(b=>[b,b.disabled]);
 button.dataset.busy='1';button.classList.add('busy');button.setAttribute('aria-busy','true');button.textContent=label;for(const b of lock)b.disabled=true;
 try{return await fn();}finally{delete button.dataset.busy;button.classList.remove('busy');button.removeAttribute('aria-busy');button.textContent=text;for(const [b,d] of before)b.disabled=d;}
}
/* Cards are rebuilt on every status event, so the "opening" lock lives here instead of on the button; render() re-applies it. */
let opening=null;
function openFrom(button,label,key,fn){
 if(opening||panelBusy)return;opening=key;render();
 busy(button,label,()=>fn().catch(report)).finally(()=>{opening=null;render();});
}
/* While a panel request is in flight the form is inert, so edits cannot be made and then lost when save() replaces `current`. */
async function panelAction(button,label,fn){
 if(panelBusy)return;panelBusy=true;clearError();$('settings').inert=true;
 try{await busy(button,label,fn,['save','start','stop','delete','prepareP5','close'].map($));}catch(e){report(e,'panelError');}finally{panelBusy=false;$('settings').inert=false;render();}
}
$('login').onsubmit=e=>{e.preventDefault();clearError();busy(e.submitter||$('login').querySelector('button'),'Đang kết nối…',async()=>{token=$('token').value.trim();try{const info=await api('info');[servers,proxies,slots]=await Promise.all([api('servers'),api('proxies'),api('slots')]);$('token').value='';$('auth').hidden=true;$('workspace').hidden=false;$('prepareP5').hidden=info.mode==='live'||info.mode==='p5'&&!info.profileApprovalRequired;$('p5Review').hidden=$('prepareP5').hidden;$('prepareP5').parentElement.hidden=$('prepareP5').hidden;$('banner').textContent=(info.mode==='fake'?'MÔ PHỎNG OFFLINE · ':info.mode==='live'?'CHẠY THẬT · ':info.mode==='p5'?'P5 · ':'OFFLINE · ')+info.message+' Cài đặt chưa map đầy đủ sẽ không được áp dụng vào game thật.';render();events();}catch(err){report(err);token='';}});};
async function events(){streamController?.abort();streamController=new AbortController();while(!streamController.signal.aborted){try{const r=await fetch('/api/events',{headers:{Authorization:authHeader()},signal:streamController.signal});if(!r.ok)throw Error('SSE '+r.status);$('connection').textContent='Daemon đã kết nối';const reader=r.body.getReader(),decoder=new TextDecoder();let text='';while(true){const chunk=await reader.read();if(chunk.done)throw Error('Daemon offline');text+=decoder.decode(chunk.value,{stream:true});let end;while((end=text.indexOf('\n\n'))>=0){const event=text.slice(0,end);text=text.slice(end+2);const data=event.split('\n').find(l=>l.startsWith('data: '));if(data){slots=JSON.parse(data.slice(6));render();}}}}catch(e){$('connection').textContent='Mất kết nối · đang thử lại';if(streamController.signal.aborted)return;await new Promise(r=>setTimeout(r,2000));}}}
$('shared').onclick=()=>{group='shared';$('shared').classList.add('selected');$('private').classList.remove('selected');render();};$('private').onclick=()=>{group='private';$('private').classList.add('selected');$('shared').classList.remove('selected');render();};
$('add').onclick=()=>openFrom($('add'),'Đang tạo…','add',()=>{let n=1;while(slots.some(s=>s.id===String(n).padStart(2,'0')))n++;return openSlot(String(n).padStart(2,'0'));});
function field(parent,title,path,type='text',options){
 const label=el('label'),value=get(current,path);let input;
 if(options){input=el('select');for(const option of options){const [v,t]=Array.isArray(option)?option:[option,option],o=el('option',t);o.value=v;input.append(o);}input.value=value;}
 else{input=el('input');input.type=type;if(type==='checkbox'){label.classList.add('check');input.checked=value;}else input.value=Array.isArray(value)?value.join(', '):value;}
 if(type==='checkbox'){const phase=title.match(/^(.*) · (P\d+)$/),text=el('span',phase?phase[1]:title);if(phase)text.append(el('span',phase[2],'tag'));label.append(input,text);}
 else label.append(title,input);
 input.dataset.path=path;input.onchange=()=>{let v=type==='checkbox'?input.checked:type==='number'?Number(input.value):input.value;if(Array.isArray(value))v=input.value.split(',').map(s=>s.trim()).filter(Boolean);set(current,path,v);if(['account.server','role'].includes(path))featureFields();if(['buff.farBuff','buff.farRevive'].includes(path)&&v){current.buff.returnAfterBuff=true;featureFields();}if(path==='buff.returnAfterBuff'&&!v){current.buff.farBuff=false;current.buff.farRevive=false;featureFields();}};
 parent.append(label);return input;}
function section(parent,title,hint){const g=el('section',undefined,'group'),head=el('div',undefined,'group-head');head.append(el('h3',title));if(hint)head.append(el('p',hint,'hint'));g.append(head);parent.append(g);return g;}
const grid=(g,cls='fields')=>{const d=el('div',undefined,cls);g.append(d);return d;};
const wide=input=>{input.closest('label').classList.add('wide');return input;};
async function openSlot(id,game=false){clearError();$('p5Review').textContent='';current=await api('slots/'+id+'/profile');$('panelTitle').textContent='Ô '+id;$('panel').hidden=false;$('shade').hidden=false;
 const a=$('account');a.replaceChildren();const g=grid(section(a,'Tài khoản & mạng'));
 field(g,'Vai trò','role','text',[['GRINDER','Đánh quái'],['BUFFER','Quạt buff']]);field(g,'Server','account.server','text',servers.map(s=>[s.name,s.name+(s.verified?'':' · chưa xác minh')]));
 field(g,'Tài khoản','account.username');field(g,'Tên nhân vật','account.characterName').placeholder='Bắt buộc nếu tài khoản có nhiều nhân vật';
 const label=el('label','Mật khẩu'),password=el('input');password.id='password';password.type='password';password.autocomplete='new-password';password.placeholder='Để trống để giữ nguyên';label.append(password);g.append(label);
 field(g,'Nhóm mạng','network.group','text',[['shared','Chung IP'],['auto','Tự gán proxy còn chỗ'],...Object.keys(proxies)]);
 featureTabs();featureFields();showGame(game);render();}
const tabs=['Tính năng','Nhóm / Buff','Nhặt / Lọc','Tàn sát','PK âm','Đập đồ','Danh vọng','Hang động','Auto 20'],supportedTabs=new Set(tabs.slice(0,4));
function featureTabs(){const nav=$('features');nav.replaceChildren();for(const t of tabs){const b=el('button',t,(t===tab?'selected ':'')+(supportedTabs.has(t)?'':'soon'));b.type='button';if(!supportedTabs.has(t))b.title='Chưa hỗ trợ · cần mapping client';b.onclick=()=>{tab=t;featureTabs();featureFields();};nav.append(b);}}
function featureFields(){const f=$('featureFields');f.replaceChildren();const check=(p,label,path)=>field(p,label,path,'checkbox'),number=(p,label,path)=>field(p,label,path,'number');
 if(tab==='Tính năng'){
  const heal=grid(section(f,'Hồi phục','Bật tự hồi và đặt ngưỡng kích hoạt.'));
  for(const [n,k] of [['HP','autoHp'],['MP','autoMp']]){check(heal,'Tự hồi '+n,'support.'+k+'.enabled');number(heal,'Ngưỡng '+n+' (%)','support.'+k+'.belowPercent');}
  check(heal,'Tự ăn thức ăn','support.autoFood.enabled');number(heal,'Cấp thức ăn','support.autoFood.foodLevel');
  const auto=grid(section(f,'Tự động','Mục gắn nhãn P7 chưa áp dụng vào game thật.'),'checks');
  for(const [label,key] of [['Tự kết nối lại','autoReconnect'],['Dùng skill hỗ trợ','useSupportSkill'],['Tự mua thức ăn','autoBuyFood'],['Tránh PK ở cửa map','antiPkAtMapEntry'],['Đổi map khi hết boss · P7','changeMapWhenNoBoss'],['Remap · P7','remap'],['Tự sát hết MP · P7','suicideWhenOutOfMp']])check(auto,label,'support.'+key);
  number(grid(section(f,'Chiến đấu')),'Khoảng cách đánh','combat.attackRange');
 }
 else if(tab==='Nhóm / Buff'){
  const party=section(f,'Auto nhóm');check(grid(party,'checks'),'Tự lập / xin nhóm','party.autoParty');
  const pf=grid(party);field(pf,'Vai trò nhóm','party.role','text',[['REQUEST','Xin vào nhóm'],['INVITE','Mời vào nhóm']]);
  field(pf,'Ô trưởng nhóm (tuỳ chọn)','party.leaderSlot','text',[['','Không chọn'],...slots.filter(s=>s.id!==current.slot).map(s=>[s.id,'Ô '+s.id+(s.snapshot?.characterName?' · '+s.snapshot.characterName:'')])]);
  field(pf,'Tên trưởng nhóm','party.leaderName');field(pf,'Tên thành viên mời','party.members').placeholder='Cách nhau bởi dấu phẩy';
  if(current.role!=='BUFFER')f.append(el('p','Các mục buff bên dưới chỉ áp dụng khi vai trò là Quạt buff.','notice'));
  const buff=section(f,'Auto buff');const bc=grid(buff,'checks');for(const [label,key] of [['Buff','buff'],['Hồi sinh','revive'],['Tới buff xa','farBuff'],['Tới hồi sinh xa','farRevive']])check(bc,label,'buff.'+key);
  const bf=grid(buff);field(bf,'Mục tiêu','buff.target','text',[['BY_NAME','Theo tên'],['LEADER','Trưởng nhóm']]);field(bf,'Tên mục tiêu','buff.targetName');
  targetCheckboxes(f);
  const station=section(f,'Buff xa & điểm chờ','Quạt phục vụ các ô được tick. Ưu tiên hồi sinh, ô lâu chưa buff, rồi ô gần nhất; gộp các ô cùng map/khu. Lịch cần buff tạm tính theo lần gửi skill và thời gian hiệu lực, chưa xác nhận hiệu ứng thực nhận.');
  check(grid(station,'checks'),'Buff xa: tới buff rồi quay về điểm chờ','buff.returnAfterBuff');
  const sf=grid(station);field(sf,'Điểm chờ','buff.anchorMode','text',[['ZONE_POLE','Cột khu'],['START_POSITION','Vị trí lúc bắt đầu']]);number(sf,'Map điểm chờ (-1: map hiện tại)','buff.followMap');number(sf,'MP dự trữ (%)','buff.mpReserve');
  const legacy=section(f,'Tương thích profile cũ','Chỉ dùng khi chưa tick ô mục tiêu nào.');const lf=grid(legacy);check(lf,'Bám mục tiêu cũ khi chưa chọn ô','buff.followTarget');number(lf,'Số khu tối đa khi tìm mục tiêu','buff.followZoneCount');
  const skills=slots.find(s=>s.id===current.slot)?.snapshot.skills||[],sk=section(f,'Skill buff',skills.length?undefined:'Danh sách skill có khi nhân vật vào game.'),list=grid(sk,'checks');
  const all=el('label',undefined,'check'),input=el('input');input.type='checkbox';input.checked=current.buff.skills==='ALL_BUFF';input.onchange=()=>{current.buff.skills=input.checked?'ALL_BUFF':[];featureFields();};all.append(input,el('span','Toàn bộ skill buff đã học'));list.append(all);
  for(const skill of skills){const l=el('label',undefined,'check'),c=el('input');c.type='checkbox';c.checked=current.buff.skills==='ALL_BUFF'||current.buff.skills.includes(skill.id);c.onchange=()=>{if(current.buff.skills==='ALL_BUFF')current.buff.skills=skills.map(s=>s.id);current.buff.skills=c.checked?[...new Set([...current.buff.skills,skill.id])]:current.buff.skills.filter(id=>id!==skill.id);input.checked=false;};l.append(c,el('span',skill.name+' · ID '+skill.id));list.append(l);}
 }
 else if(tab==='Nhặt / Lọc'){const g=grid(section(f,'Nhặt đồ'));number(g,'Khoảng cách nhặt','loot.range');field(g,'ID item lọc','loot.filter').placeholder='Cách nhau bởi dấu phẩy';}
 else if(tab==='Tàn sát'){const g=grid(section(f,'Đánh quái','Tự tắt với vai trò Quạt buff.'),'checks');for(const [label,key] of [['Quái thường','normal'],['Tinh anh','elite'],['Thủ lĩnh','leader'],['Săn tinh anh / thủ lĩnh','huntTatl'],['Theo nhóm','followParty'],['Tránh PK','dodgePk'],['Dùng đan','usePill'],['Dùng phân thân','useClone'],['Hồi sinh lượng','autoHsl']])check(g,label,'combat.'+key);}
 else section(f,tab).append(el('p','Chưa hỗ trợ · cần mapping client.','empty'));
}
function targetCheckboxes(parent){
 const g=section(parent,'Các ô mục tiêu (cùng server)','Không tick ô nào: không tự chọn các ô cùng server. Nick ngoài hệ thống để giai đoạn sau.');
 const selected=current.buff.targetSlots||[],peers=slots.filter(s=>s.id!==current.slot&&s.server===current.account.server),list=el('div',undefined,'target-list');
 if(!peers.length)g.append(el('p','Chưa có ô khác cùng server. Tạo và lưu ô mục tiêu trước.','hint'));
 for(const peer of peers){
  const label=el('label',undefined,'check'),input=el('input');
  input.type='checkbox';input.checked=selected.includes(peer.id);input.dataset.targetSlot=peer.id;
  input.onchange=()=>{current.buff.targetSlots=input.checked?[...new Set([...current.buff.targetSlots,peer.id])]:current.buff.targetSlots.filter(id=>id!==peer.id);current.buff.targetSlot='';if(input.checked){current.buff.returnAfterBuff=true;const station=document.querySelector('[data-path="buff.returnAfterBuff"]');if(station)station.checked=true;}};
  label.append(input,el('span','Ô '+peer.id+' · '+(peer.snapshot.characterName||peer.id)));list.append(label);
 }
 if(peers.length)g.append(list);
 const invalid=selected.filter(id=>!peers.some(s=>s.id===id));
 if(invalid.length){const actions=el('div',undefined,'inline-actions');for(const id of invalid){const button=el('button','Bỏ Ô '+id+' (khác server / không còn tồn tại)','secondary');button.type='button';button.onclick=()=>{current.buff.targetSlots=current.buff.targetSlots.filter(slot=>slot!==id);featureFields();};actions.append(button);}g.append(actions);}
}
function closePanel(){if(panelBusy)return;$('panel').hidden=true;$('shade').hidden=true;clearInterval(frameTimer);frameTimer=null;if(frameUrl){URL.revokeObjectURL(frameUrl);frameUrl=null;}current=null;}
$('close').onclick=closePanel;$('shade').onclick=closePanel;document.addEventListener('keydown',e=>{if(e.key==='Escape')closePanel();});
async function save(){if(!current)return;const id=current.slot,currentProfile=current;const saved=await api('slots/'+id+'/profile','PUT',currentProfile);current=saved;const password=$('password').value;if(password){try{await api('slots/'+id+'/credentials','PUT',{password});}finally{$('password').value='';}}slots=await api('slots');render();}
$('prepareP5').onclick=()=>panelAction($('prepareP5'),'Đang kiểm tra…',async()=>{await save();const review=await api('slots/'+current.slot+'/prepare-p5','POST');$('p5Review').textContent=JSON.stringify(review,null,2);});
$('save').onclick=()=>panelAction($('save'),'Đang lưu…',save);
$('start').onclick=()=>panelAction($('start'),'Đang khởi động…',async()=>{await save();await api('slots/'+current.slot+'/start','POST');slots=await api('slots');});
$('stop').onclick=()=>panelAction($('stop'),'Đang dừng…',async()=>{await api('slots/'+current.slot+'/stop','POST');slots=await api('slots');});
$('delete').onclick=()=>{if(!current||panelBusy||!confirm('Xoá ô '+current.slot+'? Cấu hình của ô sẽ bị xoá.'))return;let deleted=false;panelAction($('delete'),'Đang xoá…',async()=>{await api('slots/'+current.slot,'DELETE');deleted=true;slots=await api('slots');}).then(()=>{if(deleted)closePanel();});};
function showGame(game){$('settings').hidden=game;$('game').hidden=!game;$('settingsTab').classList.toggle('selected',!game);$('gameTab').classList.toggle('selected',game);clearInterval(frameTimer);frameTimer=null;if(game){updateFrame();frameTimer=setInterval(updateFrame,500);}}
async function updateFrame(){if(loadingFrame||!current)return;loadingFrame=true;const id=current.slot;try{const r=await fetch('/api/slots/'+id+'/frame',{headers:{Authorization:authHeader()}});if(!r.ok)throw Error('Frame chưa có; hãy bắt đầu ô.');const blob=await r.blob();if(current?.slot!==id)return;const url=URL.createObjectURL(blob);$('gameFrame').src=url;if(frameUrl)URL.revokeObjectURL(frameUrl);frameUrl=url;}catch(e){$('gameFrame').alt=e.message;}finally{loadingFrame=false;}}
$('settingsTab').onclick=()=>showGame(false);$('gameTab').onclick=()=>showGame(true);
async function proxyRows(){proxies=await api('proxies');const rows=$('proxyRows');rows.replaceChildren();for(const [id,p] of Object.entries(proxies)){const row=el('div',undefined,'proxy-row');row.append(el('span',id+' · '+p.host+':'+p.port+' · tối đa '+p.maxSlots+' ô'));const b=el('button','Xoá','danger');if(deletingProxies.has(id)){b.disabled=true;b.classList.add('busy');b.textContent='Đang xoá…';}b.onclick=()=>{if(deletingProxies.has(id)||!confirm('Xoá proxy '+id+'?'))return;deletingProxies.add(id);proxyTask(b,'Đang xoá…',async()=>{try{await api('proxies/'+id,'DELETE');}catch(e){report(e,'proxyError');}finally{deletingProxies.delete(id);}try{await proxyRows();render();}catch(e){report(e,'proxyError');}});};row.append(b);rows.append(row);}}
/* The dialog stays open while a proxy request runs, so its result and errors are never shown into a closed dialog. */
let proxyBusy=0;const deletingProxies=new Set();
function proxyTask(button,label,fn){proxyBusy++;$('proxyClose').disabled=true;return busy(button,label,fn).finally(()=>{if(!--proxyBusy)$('proxyClose').disabled=false;});}
$('proxies').addEventListener('cancel',e=>{if(proxyBusy)e.preventDefault();});
$('proxySettings').onclick=()=>busy($('proxySettings'),'Đang tải…',async()=>{try{await proxyRows();$('proxies').showModal();}catch(e){report(e);}});$('proxyClose').onclick=()=>{if(!proxyBusy)$('proxies').close();};$('proxyForm').onsubmit=e=>{e.preventDefault();const form=e.target,p=new FormData(form),id=p.get('id');$('proxyError').textContent='';const submit=form.querySelector('button');proxyTask(submit,'Đang lưu…',async()=>{for(const input of form.elements)if(input!==submit)input.readOnly=true;try{await api('proxies/'+id,'PUT',{host:p.get('host'),port:Number(p.get('port')),username:p.get('username'),maxSlots:Number(p.get('maxSlots'))});if(p.get('password'))await api('proxies/'+id+'/credentials','PUT',{password:p.get('password')});form.elements.password.value='';await proxyRows();render();}catch(err){report(err,'proxyError');}finally{for(const input of form.elements)input.readOnly=false;}});};
