'use strict';
let token='',viewer=false,role='admin',username='',slots=[],servers=[],proxies={},mods=[],accounts=[],usersList=[],current=null,tab='Tính năng',group='shared',streamController=null,frameTimer=null,frameUrl=null,loadingFrame=false;
let viewMode=(()=>{try{return globalThis.localStorage?.getItem('nso.farm.view')==='table'?'table':'cards';}catch{return 'cards';}})();
let searchQuery='',attentionOnly=false,selectedPreset='kunai',presetFoodOverride='AUTO',presetNotice='',slotIsNew=false,logFilter='ALL',logEvents=[];
const $=id=>document.getElementById(id),el=(tag,text,cls)=>{const n=document.createElement(tag);if(text!==undefined)n.textContent=text;if(cls)n.className=cls;return n;};
const get=(o,path)=>path.split('.').reduce((v,k)=>v[k],o),set=(o,path,v)=>{const p=path.split('.');let obj=o;for(const k of p.slice(0,-1))obj=obj[k];obj[p.at(-1)]=v;};
const stripText=t=>String(t||'').normalize('NFD').replace(/[\u0300-\u036f]/g,'').replace(/đ/g,'d').replace(/Đ/g,'d').toLowerCase();
function authHeader(){
 if(token==='cookie')return 'Session';
 if(!/^[0-9a-f]{64}$/i.test(token))throw Error('INVALID_ACCESS_TOKEN');
 return 'Bearer '+token;
}
async function api(path,method='GET',body){const r=await fetch('/api/'+path,{method,headers:{Authorization:authHeader(),...(body===undefined?{}:{'Content-Type':'application/json'})},body:body===undefined?undefined:JSON.stringify(body)});if(!r.ok){if(r.status===401)rememberToken('');let e;try{e=await r.json();}catch{e={error:'HTTP '+r.status};}throw Error(e.error);}return r.json();}
const errorMessages={ITEM_CHANGED:'Món đã thay đổi. Hãy đọc lại hành trang.',INVALID_ITEM:'Mã món không hợp lệ. Hãy mở lại hành trang.',SERVER_BUSY:'Máy chủ đang quá tải, chờ ít nhất 5 phút trước khi thử lại.',CAVE_WEAPON_REQUIRED:'Chưa đọc được vũ khí đang mặc hoặc cấp vũ khí thấp hơn mức yêu cầu.',INVALID_SESSION:'Phiên không còn hiệu lực. Vui lòng đăng nhập lại.',UNSUPPORTED_IDLE_GRIND:"Quạt chưa hỗ trợ đánh khi rảnh.",INVALID_SKILLS:"Chọn ít nhất một skill hợp lệ trong mỗi danh sách.",SKILL_NOT_LEARNED:"Quạt chưa học skill đã chọn. Kiểm tra cả danh sách riêng.",MOB_FILTER_EMPTY:'Chọn ít nhất một loại quái trong Tàn sát.',INVENTORY_LIST_REQUIRED:'Chọn thao tác và ID được phép dọn trong Nhặt / Lọc.',FARM_TRIP_ACTIVE:'Chờ kết thúc chuyến đi hoặc dừng farm trước khi điều khiển.',VIEWER_READ_ONLY:'Bạn đang dùng link chỉ xem: không thể thay đổi cài đặt hay điều khiển ô.',UNAUTHORIZED:'Token đã hết hạn (daemon vừa khởi động lại). Mở link “Mở dashboard (tự đăng nhập)” mà daemon in ra, hoặc dán token mới.',INVALID_ACCESS_TOKEN:'Token không hợp lệ. Hãy dán đúng chuỗi 64 ký tự 0–9/a–f từ file token, không dán lệnh hoặc đường dẫn.',UNSUPPORTED_FAR_BUFF:'Bật chế độ tới buff rồi quay về trong Nhóm / Buff để dùng buff xa.',P5_WINDOW_EXPIRED:'Lượt thử P5 đã hết thời gian.',PINNED_SERVER_CHANGED:'Server đã chọn nằm ngoài lượt P5 đang mở.',PROXY_GCF_NOT_READY:'Chế độ P5 cũ chỉ chạy Chung IP; dùng --mode live để chạy qua proxy.',PROXY_DOWN:'Proxy không kết nối được hoặc đã ngắt; ô đã dừng, không chuyển sang IP máy.',PROXY_AUTH_FAILED:'Proxy từ chối tài khoản/mật khẩu; ô đã dừng.',PROXY_CREDENTIALS_REQUIRED:'Chưa lưu mật khẩu proxy trong Quản lý proxy.',PROXY_DNS_FAILED:'Không phân giải được địa chỉ proxy.',PROXY_NOT_FOUND:'Proxy của ô không còn trong danh sách.',SERVER_DNS_FAILED:'Không phân giải được địa chỉ server; kiểm tra mạng rồi thử lại.',SERVER_NOT_IN_CATALOG:'Server không có trong danh sách đã ghim.',CREDENTIALS_REQUIRED:'Chưa lưu mật khẩu cho ô này. Nhập vào mục “Tài khoản & mạng → Mật khẩu” (hoặc lưu mật khẩu trong nút “Tài khoản game”) rồi bấm Lưu.',NETWORK_GATE_P5:'Daemon đang chạy offline; khởi động lại với --mode live để chạy thật.',UNSUPPORTED_SETTING:'Đang bật tính năng chưa hỗ trợ; mở Cài đặt và tắt các mục gắn nhãn “chưa hỗ trợ”.',UNSUPPORTED_FOOD_SETTING:'“Tự ăn thức ăn” chưa hỗ trợ; tắt trong Cài đặt.',UNSUPPORTED_COMBAT_SETTING:'Đang bật mục Tàn sát chưa hỗ trợ; mở Cài đặt → Tàn sát.',UNSUPPORTED_LOOT_FILTER:'Lọc item chưa hỗ trợ; xoá “ID item lọc” trong Nhặt / Lọc.',UNSUPPORTED_POINTS_SETTING:'Cấu hình cộng điểm chưa được client hỗ trợ.',UNSUPPORTED_MOB_FILTER:'Ô đánh quái phải bật đủ Quái thường, Tinh anh, Thủ lĩnh.',DAILY_GRINDER_ONLY:'“Tự chạy mỗi ngày” (tab NV hằng ngày) chỉ dành cho vai trò Đánh quái.',UNSUPPORTED_FOOD_LEVEL:'Cấp thức ăn phải là một trong 1, 10, 20, 30, 40, 50, 60, 70, 90 (như menu trong game).',SUPPORT_SKILL_GRINDER_ONLY:'“Dùng skill hỗ trợ” (tab Tính năng → Tự động) chỉ dành cho ô Đánh quái; Quạt buff dùng lịch buff riêng.',REMAP_GRINDER_ONLY:'“Chết thì về làng rồi quay lại map/khu up (Remap)” (tab Tính năng → Tự động) chỉ dành cho ô Đánh quái.',FOOD_LEVEL_NOT_BUYABLE:'Game chỉ tự mua thức ăn cấp 50 trở xuống; chọn cấp thấp hơn hoặc tắt Tự mua thức ăn.',DAILY_REQUIRES_RUNNING_SLOT:'Ô cần đang chạy và ở trong game để làm nhiệm vụ.',DAILY_TIME_REQUIRED:'Chọn “Giờ chạy” trong tab NV hằng ngày.',INVALID_DAILY_TIME:'“Giờ chạy” trong tab NV hằng ngày phải có dạng HH:MM (00:00–23:59).',TA_THU_GRINDER_ONLY:'“Tự chạy mỗi ngày” (tab Tà Thú) chỉ dành cho vai trò Đánh quái.',TA_THU_REQUIRES_RUNNING_SLOT:'Ô cần đang chạy và ở trong game để làm Tà Thú.',TA_THU_TIME_REQUIRED:'Chọn “Giờ chạy” trong tab Tà Thú.',INVALID_TA_THU_TIME:'“Giờ chạy” trong tab Tà Thú phải có dạng HH:MM (00:00–23:59).',TA_THU_NO_TURNS:'Hết lượt Truy bắt Tà Thú hôm nay.',QUEST_ALREADY_RUNNING:'Ô đang làm nhiệm vụ khác; chờ xong hoặc dừng nhiệm vụ đó trước.',UNSUPPORTED_TA_THU_ACTION:'Thao tác Tà Thú không được hỗ trợ.',};
Object.assign(errorMessages,{
 PROGRESSION_BAND_INVALID:'Bảng lên cấp cần tối đa 30 dòng: cấp 1–150, từ cấp ≤ tới cấp, map 0–255, khu -1 hoặc 0–29, map lùi 0–255 nếu có.',
 PROGRESSION_BAND_OVERLAP:'Các khung cấp trong bảng không được chồng lấn.',PROGRESSION_GRINDER_ONLY:'Bảng Lên cấp, Cộng điểm, Kỹ năng và Mua thức ăn/Mặc đồ (tab Lên cấp) chỉ dành cho ô Đánh quái.',
 PROGRESSION_REQUIRED:'Bật Lên cấp và cấu hình bảng trước khi chọn Lùi map.',PROGRESSION_FAILED:'Không tới được map lên cấp; đã quay về map cũ (khoá khung cấp 2 giờ) hoặc đánh tại chỗ.',
 POTENTIAL_PLAN_REQUIRED:'Nhập tỉ lệ cộng ít nhất một chỉ số (0–100) trong tab Lên cấp → Cộng điểm.',INVALID_SKILL_BAR:'Nhập tối đa 5 ID skill tấn công đã học, không trùng.',SKILL_BAR_REQUIRED:'Chọn AUTO hoặc nhập danh sách ID skill trong tab Lên cấp → Skill tấn công.',
 POTENTIAL_ACK_TIMEOUT:'Server chưa xác nhận cộng tiềm năng; tạm dừng tự cộng tiềm năng tới lần kết nối sau, vẫn đánh quái.',SKILL_ACK_TIMEOUT:'Server chưa xác nhận nâng skill; tạm dừng tự nâng skill tới lần kết nối sau, vẫn đánh quái.',
 UNSUPPORTED_AUTO_EQUIP:'Tự mặc đồ chưa hỗ trợ: chưa xác minh đầy đủ điều kiện phái và trang bị.',
 UNSUPPORTED_SKILL_LEARN:'Tự dùng sách học skill chưa hỗ trợ: chưa xác minh điều kiện sách/phái/cấp.',
 NEW_CHARACTER_REQUIRES_PROGRESSION:'“Nhân vật mới → Tự chạy nhiệm vụ đầu game” (tab Lên cấp) cần ô Đánh quái đã bật Lên cấp.',MAP_STATS_INVALID:'File số liệu map không hợp lệ.',
 PROGRESSION_TRAVELLING:'Đang chuyển tới map/khu của khung cấp.'});
Object.assign(errorMessages,{ITEM_ACTION_PENDING:'Đang chờ server xác nhận dùng hoặc mua vật phẩm; chờ xong rồi thao tác tiếp.',POTION_LOW:'Sắp hết bình HP/MP; kiểm tra hành trang và lần về làng mua bổ sung.',BUYING_SUPPLIES:'Đang mua bổ sung ở làng / trường',PURCHASE_CONFIG_REQUIRED:'Chọn bình/thức ăn và đặt trần giá bằng yên trước khi bật mua.',INVALID_BOOK_RULE:'Danh sách sách cần ID riêng biệt, cấp 1–150, phái 0–6 và giới tính 0–2.',OBSERVED_DATA_INVALID:'File dữ liệu ghi nhận không hợp lệ; kiểm tra trước khi bật tự động.',OBSERVATION_HOOK_REQUIRED:'Worker chưa có hook Ghi nhận được xác minh; cần dùng build mới.',OBSERVATION_READ_FAILED:'Đã dừng Ghi nhận do chưa đọc được model client.',OBSERVATION_AMBIGUOUS:'Các thao tác chồng nhau hoặc kết quả không rõ; không học dữ liệu này.',OBSERVATION_UNCONFIRMED:'Chưa thấy kết quả; không học quy tắc từ thao tác này.',SCHOOL_SELECTION_NOT_WAITING:'Ô không ở trạng thái chờ chọn phái.',INVALID_SCHOOL:'Chọn ID phái từ 1 tới 6.',WAITING_SCHOOL_SELECTION:'Cần chọn phái để tiếp tục nhiệm vụ đầu game.',MAP_CONTEXT_REQUIRED:'Chọn một nhóm cấu hình đã đo để so sánh map.',INVALID_MAP_PROPOSAL:'Ngưỡng gợi ý map không hợp lệ.',USERNAME_REQUIRED:'Thiếu tên đăng nhập game. Nhập vào mục “Tài khoản & mạng → Tài khoản” (hoặc chọn sẵn ở “Tài khoản game có sẵn”) rồi bấm Lưu.',LEADER_REQUIRED:'Nhập “Tên trưởng nhóm” hoặc chọn “Ô trưởng nhóm” trong tab Nhóm / Buff → Auto nhóm.',BUFF_TARGET_NAME_REQUIRED:'Tick ít nhất một “Ô mục tiêu” hoặc nhập “Tên mục tiêu” trong tab Nhóm / Buff → Auto buff.',PARTY_MEMBER_LIMIT:'Danh sách thành viên mời tối đa 5 người.',INVALID_PARTY_MEMBER:'Tên thành viên mời không được để trống.',PROXY_CAPACITY:'Proxy đã đầy số ô tối đa.',FORGE_VILLAGE_REQUIRED:'Nhân vật cần đứng ở làng hoặc trường để tự đập đồ.',FORGE_DONE:'Không còn trang bị nào dưới cấp mục tiêu cần đập.',FORGE_LOCK_CONFIRM_REQUIRED:'Gặp đồ chưa khoá; bật “Cho phép khoá đồ chưa khoá” để tự đập món này.',FORGE_EXCESS_STONES:'Lượng đá vượt ngưỡng 250%; bật “Cho phép đập khi dư đá” hoặc chọn cấp đá thấp hơn.',FORGE_STONES_INSUFFICIENT:'Không đủ đá trong giới hạn cấp đá đã chọn để đạt tỉ lệ tối thiểu.',FORGE_FUNDS_REQUIRED:'Không đủ yên/xu hoặc lượng sau khoản dự trữ để đập tiếp.',FORGE_INSURANCE_REQUIRED:'Thiếu bảo hiểm trong hành trang từ mốc cấp đã cấu hình.',FORGE_TABLE_UNAVAILABLE:'Client chưa có bảng phí/tỉ lệ đập đồ cho món này.',FORGE_NO_ACK:'Server không phản hồi kết quả đập đồ sau 30 giây.',FORGE_MAX_ATTEMPTS:'Đã đạt số lần thử tối đa trong lượt.',FORGE_FAIL_STREAK:'Dừng do trượt liên tiếp quá ngưỡng an toàn.',FORGE_UNEXPECTED_DIALOG:'Xuất hiện hộp thoại lạ từ server; đã dừng để an toàn.',FORGE_ITEM_KINDS_REQUIRED:'Tick ít nhất một loại trang bị trong tab Đập đồ → Loại trang bị tự đập.',FORGE_ITEM_KINDS_INVALID:'Danh sách loại trang bị đập đồ không hợp lệ.',FORGE_GRINDER_ONLY:'“Tự chạy mỗi lần về làng / trường” (tab Đập đồ) chỉ dành cho ô Đánh quái.',FORGE_ACTIVE:'Auto đập đồ đang chạy; dừng trước khi chuyển điều khiển.',FORGE_ALREADY_RUNNING:'Auto đập đồ đang chạy.',FORGE_REQUIRES_RUNNING_SLOT:'Ô cần đang chạy và ở trong game để chạy Auto đập đồ.',FORGE_CLIENT_BUSY:'Client đang có hộp thoại mở; đóng trước khi chạy Auto đập đồ.',UNSUPPORTED_FORGE_ACTION:'Thao tác đập đồ không được hỗ trợ.'});
const actionReasons={ITEM_LEVEL_REQUIRED:'Chưa đủ cấp hoặc giới tính không phù hợp để dùng món đã chọn',SHOP_NOT_OBSERVED:'Chưa ghi nhận cửa hàng bán item này tại map hiện tại',PURCHASE_PRICE_LIMIT:'Giá vượt trần đã đặt',PURCHASE_RESERVE:'Không đủ yên sau khoản dự trữ',NPC_NOT_VISIBLE:'NPC đã ghi nhận không hiện diện',SHOP_NOT_READY:'Chưa nhận đủ dữ liệu cửa hàng sau 30 giây',SHOP_CHANGED:'Hàng hoặc giá mới khác lần ghi nhận; đã khoá mua item',BUY_NO_ACK:'Chưa thấy đủ bình và yên trừ đúng; đã khoá mua item',BOOK_NO_ACK:'Chưa thấy skill mới sau khi dùng sách; đã khoá cuốn này',EQUIP_NO_ACK:'Trang bị chưa đổi sau khi dùng; đã khoá món này',WEAPON_NOT_OBSERVED:'Vũ khí này chưa được phái hiện tại mặc thành công trong Ghi nhận',EQUIP_CLIENT_REFUSED:'Client từ chối mặc đồ; đã khoá món này',BOOK_CLIENT_REFUSED:'Client từ chối dùng sách; đã khoá cuốn này',WAITING_SHOP:'Chờ dữ liệu mới của cửa hàng',WAITING_PURCHASE_ACK:'Chờ server xác nhận mua',WAITING_EQUIPMENT_DATA:'Chờ dữ liệu trang bị đầy đủ',WAITING_ITEM_DETAILS:'Chờ thông tin vật phẩm',WAITING_BOOK:'Chờ skill mới',WAITING_EQUIP:'Chờ trang bị đổi',IDLE:'Sẵn sàng'};
/* Verified NSO school IDs (legacy r.java): 1=Kiếm, 2=Tiêu, 3=Kunai, 4=Cung, 5=Đao, 6=Quạt. */
const NSO_SCHOOLS={0:'Chưa vào trường / theo client',1:'Kiếm (Hirosaki)',2:'Tiêu (Hirosaki)',3:'Kunai (Ookaza)',4:'Cung (Ookaza)',5:'Đao (Haruna)',6:'Quạt (Haruna)'};
const schoolName=id=>NSO_SCHOOLS[Number(id)]||'Phái '+id;
const schoolLabel=id=>Number(id)+' · '+schoolName(id);
const BUYABLE_FOOD_LEVELS=[1,10,20,30,40,50];
function smartFoodLevel(level,override){
 const ov=Number(override);
 if(BUYABLE_FOOD_LEVELS.includes(ov))return ov;
 const lv=Number(level)||0;
 if(lv>0){let best=1;for(const f of BUYABLE_FOOD_LEVELS)if(f<=lv)best=f;return best;}
 return 30;
}
const SCHOOL_ASSETS={1:'/assets/class-1-kiem.png',2:'/assets/class-2-tieu.png',3:'/assets/class-3-kunai.png',4:'/assets/class-4-cung.png',5:'/assets/class-5-dao.png',6:'/assets/class-6-quat.png'};
Object.assign(errorMessages,{
 BAD_PASSWORD:'Sai tài khoản hoặc mật khẩu.',ACCOUNT_LOCKED:'Tài khoản bị khóa.',CHARACTER_SELECTION_REQUIRED:'Điền tên nhân vật để chọn đúng nhân vật.',
 NO_CHARACTER:'Tài khoản chưa có nhân vật.',MANUAL_VERIFICATION_REQUIRED:'Cần xác minh thủ công trong game.',UNSUPPORTED_POTION_SETTING:'Chưa hỗ trợ cấu hình bình này.',
 CLIENT_VERSION_REJECTED:'Server yêu cầu bản game mới. Hệ thống chưa hỗ trợ bản này.',
 FAILOVER_REQUIRES_PROXY:'Chọn proxy hoặc Tự gán trước khi bật proxy dự phòng.',
 PROXY_FAILURE:'Lỗi kết nối qua proxy. Ô đã dừng.',PROXY_IN_USE:'Proxy này đang được gán cho ô.',PROXY_NOT_ASSIGNED:'Chưa gán proxy.',
 INVALID_PROXY_ADDRESS:'Địa chỉ proxy không hợp lệ.',INVALID_PROXY_HOST:'Tên máy chủ proxy không hợp lệ.',INVALID_PROXY_FIELDS:'Cần nhập đúng thông tin proxy.',
 INVALID_PROXY_ID:'Mã proxy không hợp lệ.',INVALID_PROXY_USERNAME:'Tên đăng nhập proxy không hợp lệ.',
 LIMIT_STATE_ERROR:'Không lưu được thời lượng treo. Hãy kiểm tra quyền ghi và dung lượng đĩa.',
 INVALID_REST_WINDOW:'Nhập hai giờ nghỉ khác nhau theo định dạng HH:MM, tối đa 24 khoảng.',
 BATCH_CANCELLED:'Đã hủy yêu cầu bắt đầu theo lô.',INVALID_BATCH:'Chọn từ 1 đến 16 ô khác nhau.',BATCH_BUSY:'Đang bắt đầu một nhóm ô. Vui lòng chờ.',
 INVALID_TEMPLATE_NAME:'Tên mẫu dài 1–40 ký tự, dùng chữ, số, khoảng trắng, dấu gạch ngang hoặc gạch dưới.',
 INVALID_METRICS_HOURS:'Chọn lịch sử 24 giờ hoặc 7 ngày.',INVALID_WORKER_HEAP:'Giới hạn bộ nhớ worker phải từ 64 đến 4096 MiB.',
 ACCOUNT_MISMATCH:'Tài khoản không khớp với cấu hình ô.',ACTIVITY_NOT_READY:'Hoạt động chưa sẵn sàng.',AMBIGUOUS_QUEST:'Có nhiều nhiệm vụ phù hợp, cần kiểm tra thủ công.',
 APP_ACTION_UNAVAILABLE:'Thao tác này chưa có trong app.',ARTIFACT_PIN_MISMATCH:'Tệp game không khớp bản đã kiểm tra.',
 BODY_TOO_LARGE:'Dữ liệu gửi lên quá lớn.',BUFFER_ROLE_REQUIRED:'Chọn vai trò Quạt buff.',BUFF_OR_REVIVE_REQUIRED:'Chọn buff hoặc hồi sinh.',
 BUFF_TARGET_NAME_MISMATCH:'Tên nhân vật buff không khớp.',BUFF_TARGET_SLOT_NOT_SELECTED:'Chưa chọn ô nhận buff.',
 CANNOT_DELETE_BUILTIN:'Không thể xóa bản game gốc.',CATALOG_NOT_AVAILABLE:'Chưa có dữ liệu game cho máy chủ này.',CATALOG_TOO_LARGE:'Danh mục game quá lớn.',
 CAVE_GRINDER_ONLY:'Hang động chỉ dành cho ô Đánh quái.',CAVE_LEVEL_REQUIRED:'Chưa đủ cấp vào hang.',CAVE_NO_TOKEN:'Không có vé hang động.',
 CAVE_NO_TURNS:'Đã hết lượt hang động.',CAVE_SOLO_ONLY:'Hãy rời nhóm trước khi đi hang một mình.',CAVE_TIME_REQUIRED:'Chọn giờ đi hang.',
 CONFIGURE_REQUIRED:'Lưu cấu hình ô trước khi chạy.',FAN_CLASS_REQUIRED:'Nhân vật cần thuộc phái Quạt.',FOOD_REQUIRED:'Chọn thức ăn trước khi chạy.',
 FORGE_DISCONNECTED:'Mất kết nối khi đập đồ. Kiểm tra vật liệu trước khi chạy lại.',FORGE_EXACT_TARGET_REQUIRED:'Chọn chính xác món cần đập.',
 FORGE_NPC_NOT_VISIBLE:'Không tìm thấy NPC nâng cấp.',FORGE_REMOVE_UNSAFE:'Chưa thể tháo đồ an toàn.',FORGE_TARGET_INELIGIBLE:'Món đã chọn không thể nâng cấp.',FORGE_YEN_ONLY:'Chỉ dùng yên để nâng cấp.',
 FRAME_UNAVAILABLE:'Chưa có hình ảnh game.',GRIND_ACTIVATION_REJECTED:'Game từ chối bật đánh quái.',
 INVALID_ACCOUNT_FIELDS:'Kiểm tra các trường tài khoản.',INVALID_ACCOUNT_ID:'Mã tài khoản không hợp lệ.',INVALID_ACCOUNT_LABEL:'Tên gợi nhớ không hợp lệ.',
 INVALID_ACTIVITY:'Hoạt động không hợp lệ.',INVALID_APP_ACTION:'Thao tác app không hợp lệ.',INVALID_APP_INPUT:'Dữ liệu nhập trong app không hợp lệ.',
 INVALID_APP_KEY:'Phím điều khiển app không hợp lệ.',INVALID_APP_OPERATION:'Lệnh app không hợp lệ.',INVALID_CHARACTER_NAME:'Tên nhân vật không hợp lệ.',
 INVALID_FPS:'Chọn tốc độ khung hình được hỗ trợ.',INVALID_HUNT:'Mục tiêu săn không hợp lệ.',INVALID_MOD_ID:'Mã bản mod không hợp lệ.',
 INVALID_OWNER:'Người sở hữu ô không hợp lệ.',INVALID_PASSWORD_REF:'Tham chiếu mật khẩu không hợp lệ.',INVALID_PLAY_ACTION:'Thao tác chơi không hợp lệ.',INVALID_PLAY_KEY:'Phím chơi không hợp lệ.',
 INVALID_RETURN_MAP:'Map quay về không hợp lệ.',INVALID_ROLE:'Vai trò không hợp lệ.',INVALID_SCHEDULE_ITEM:'Kiểm tra mục trong lịch.',INVALID_SECRET:'Mật khẩu không hợp lệ.',
 INVALID_SECRET_LENGTH:'Độ dài mật khẩu không hợp lệ.',INVALID_SERVER:'Server không hợp lệ.',INVALID_SERVERS:'Danh sách server không hợp lệ.',INVALID_SLOT:'Mã ô không hợp lệ.',
 INVALID_TARGET_MAP:'Map đích không hợp lệ.',INVALID_TARGET_ZONE:'Khu đích không hợp lệ.',INVALID_ZONE_COUNT:'Số khu không hợp lệ.',JSON_TOO_LARGE:'Tệp cấu hình quá lớn.',
 LEADER_CYCLE:'Các ô đang theo nhau thành vòng.',LEADER_SERVER_MISMATCH:'Chủ nhóm phải cùng server.',LEADER_SLOT_IN_USE:'Ô này đang làm chủ nhóm.',LEADER_SLOT_NOT_FOUND:'Không tìm thấy ô chủ nhóm.',
 LEGACY_FETCH_GUARD_REQUIRED:'Chưa có chặn mạng cho game.',LIVE_POLICY_NETWORK_MISMATCH:'Đường mạng khác cấu hình đã duyệt.',LOGIN_ALREADY_STARTED:'Đã bắt đầu đăng nhập.',
 NOT_CONNECTED:'Chưa kết nối.',NOT_IN_GAME:'Chờ nhân vật vào game.',OS_NETWORK_DENY_REQUIRED:'Không thể chạy khi chưa chặn mạng của worker.',
 P5_DIRECT_ONLY:'P5 chỉ hỗ trợ mạng chung.',P5_LITERAL_ENDPOINT_REQUIRED:'P5 yêu cầu địa chỉ IP cụ thể.',P5_NETWORK_APPROVAL_REQUIRED:'Chưa duyệt mạng P5.',
 P5_POLICY_REQUIRED:'Chưa có chính sách P5.',P5_PREFLIGHT_BLOCKED:'Kiểm tra P5 chưa đạt.',P5_PROFILE_CHANGED:'Cấu hình đã đổi sau khi duyệt P5.',
 P5_REVIEW_CANNOT_START_WORKER:'Không thể chạy game khi đang kiểm tra P5.',P5_SCOPE_ALREADY_APPROVED:'Phạm vi P5 đã được duyệt.',P5_SINGLE_SLOT_ONLY:'P5 chỉ chạy một ô.',
 READBACK_FAILED:'Không đọc lại được cài đặt.',RECONFIGURE_REQUIRED:'Dừng, lưu lại cấu hình và bắt đầu lại.',REPUTATION_NOT_READY:'Chưa thể làm Danh vọng.',REPUTATION_TIME_REQUIRED:'Chọn giờ làm Danh vọng.',
 ROLE_REQUIRED:'Chọn vai trò.',SCHEDULE_GRINDER_ONLY:'Lịch nhiệm vụ chỉ dành cho ô Đánh quái.',SCHOOL_REQUIRED:'Chọn phái nhân vật.',
 SECONDARY_ACCOUNT_CONFIRMATION_REQUIRED:'Cần xác nhận dùng tài khoản phụ.',SECRETS_NOT_ALLOWED_IN_PROFILE:'Không lưu mật khẩu trong cấu hình.',
 SERVER_OWNERSHIP_UNVERIFIED:'Chưa xác minh chủ sở hữu server.',SERVER_PIN_MISMATCH:'Máy chủ khác địa chỉ đã duyệt.',SERVER_REQUIRED:'Chọn server.',
 SLOT_LIMIT_16:'Tối đa 16 ô.',SLOT_MISMATCH:'Mã ô không khớp.',SLOT_NOT_FOUND:'Không tìm thấy ô.',STOP_BEFORE_P5_REVIEW:'Dừng ô trước khi kiểm tra P5.',
 STOP_FAILED:'Chưa dừng được ô.',STOP_GRIND_BEFORE_TRAVEL:'Dừng đánh quái trước khi di chuyển.',UNKNOWN_APP_ENTRY:'Không có mục này trong app.',UNKNOWN_SERVER:'Không tìm thấy server.',
 UNSUPPORTED_DAILY_ACTION:'Thao tác nhiệm vụ chưa được hỗ trợ.',UNSUPPORTED_GAME_HASH:'Chưa hỗ trợ bản game này.',USER_NOT_FOUND:'Không tìm thấy người dùng.',
 WORKER_EXITED:'Tiến trình game đã thoát.',WORKER_START_FAILED:'Không khởi động được game.',WORKER_START_TIMEOUT:'Quá thời gian khởi động game.',WORKER_STILL_ALIVE:'Tiến trình game vẫn đang chạy.'
});
for(const name of ['DISPLAY','NETWORK','PARTY','ROLE','OWNER','INVENTORY','EQUIP','FORGE','POINTS']){
 errorMessages['STOP_BEFORE_CHANGING_'+name]='Dừng ô trước khi thay đổi mục này. Lưu rồi bấm Bắt đầu để áp dụng.';
}
function slotAvatar(slot){if(slot?.role==='BUFFER')return '/assets/class-6-quat-buff.png';const sc=Number(slot?.snapshot?.school||0);return SCHOOL_ASSETS[sc]||'/assets/brand-logo.png';}
function imgEl(src,alt,cls){const i=el('img',undefined,cls);i.src=src;i.alt=alt||'';i.loading='lazy';i.onerror=()=>{i.hidden=true;};return i;}
/* Veteran F2P ("cày chay") presets per class. Kept strictly inside supported, verified profile paths. */
const CLASS_PRESETS=[
 {id:'kunai',school:3,role:'GRINDER',avatar:'/assets/class-3-kunai.png',name:'Kunai · Cày chay',badge:'Khuyên dùng cày chay',
  summary:'Ngoại công (Sức mạnh) · Cày chay bền bỉ · Tỉ lệ SM 70 / TP 10 / TL 20 / CK 0',
  tips:['Kunai dùng dame tay Ngoại công (Sức mạnh): 70% SM + 20% Thể lực + 10% Thân pháp giúp đánh ổn định, ít tốn bình.',
        'Ưu tiên skill diện rộng (AREA) + nhặt 280px; tự ăn + tự mua thức ăn yên theo cấp và Remap khi chết để không nằm bãi.',
        'Mỗi ngày tự chạy NV hằng ngày (06:15) và Tà Thú (07:00) để gom yên khoá/đá nâng đồ.'],
  hp:55,mp:25,potential:{str:70,agi:10,vit:20,chakra:0},skillOrder:'AREA',lootRange:280,lowPotion:10},
 {id:'dao',school:5,role:'GRINDER',avatar:'/assets/class-5-dao.png',name:'Đao · Trâu bò',badge:'Ít tốn bình HP',
  summary:'Ngoại công · Máu cao, giáp dày · Tỉ lệ SM 65 / TP 10 / TL 25 / CK 0',
  tips:['Đao có lượng HP và thủ tự nhiên cao, cực kỳ bền khi treo AFK 24/7 không cần Quạt kè.',
        'Tỉ lệ 65 SM / 25 TL / 10 TP cân bằng sát thương và sinh tồn ở bãi quái đông.',
        'Ưu tiên skill diện rộng (AREA) để quét quái cụm quanh điểm đứng.'],
  hp:55,mp:20,potential:{str:65,agi:10,vit:25,chakra:0},skillOrder:'AREA',lootRange:240,lowPotion:10},
 {id:'kiem',school:1,role:'GRINDER',avatar:'/assets/class-1-kiem.png',name:'Kiếm · Sát thương đơn',badge:'Săn Tà Thú khoẻ',
  summary:'Ngoại công · Đánh cận chiến nhanh · Tỉ lệ SM 65 / TP 20 / TL 15 / CK 0',
  tips:['Cộng 20% Thân pháp giúp tăng chính xác, né tránh và bạo kích khi đánh quái ngang/vượt cấp.',
        'Đặt hồi HP 65% vì Kiếm áp sát trực tiếp; giữ Ưu tiên LEVEL để luôn dồn chiêu cấp cao nhất.',
        'Rất mạnh khi đi Tà Thú hoặc đánh Tinh anh / Thủ lĩnh đơn lẻ.'],
  hp:65,mp:25,potential:{str:65,agi:20,vit:15,chakra:0},skillOrder:'LEVEL',lootRange:220,lowPotion:12},
 {id:'tieu',school:2,role:'GRINDER',avatar:'/assets/class-2-tieu.png',name:'Tiêu · Dọn bãi nhanh',badge:'Farm yên tốc độ',
  summary:'Nội công · Tầm xa cơ động · Tỉ lệ SM 0 / TP 15 / TL 15 / CK 70',
  tips:['Đánh tầm xa + skill diện rộng giúp ăn quái nhanh; mở tầm nhặt 300px để không sót yên.',
        'Tỉ lệ 15% TP + 15% TL giữ né tránh và máu ổn định khi kéo nhiều quái cùng lúc.',
        'Đặt cảnh báo MP/HP bình sớm (ngưỡng hồi MP 30%) vì Tiêu tung chiêu liên tục.'],
  hp:60,mp:30,potential:{str:0,agi:15,vit:15,chakra:70},skillOrder:'AREA',lootRange:300,lowPotion:12},
 {id:'cung',school:4,role:'GRINDER',avatar:'/assets/class-4-cung.png',name:'Cung · Bắn xa Nội công',badge:'An toàn tầm xa',
  summary:'Nội công (Chakra) · Đứng xa tỉa quái · Tỉ lệ SM 0 / TP 15 / TL 15 / CK 70',
  tips:['Cung là hệ Nội công (Chakra): 70% Chakra + 15% Thân pháp + 15% Thể lực giúp bắn tầm xa rất khoẻ.',
        'Đứng xa ít dính đòn nên tiết kiệm bình HP hơn cận chiến; tầm nhặt 300px thu yên hiệu quả.',
        'Giữ HP 55% / MP 30% và bật Remap + giới hạn chết 10/giờ để tự dừng nếu lỡ vào bãi quá nặng.'],
  hp:55,mp:30,potential:{str:0,agi:15,vit:15,chakra:70},skillOrder:'AREA',lootRange:300,lowPotion:10},
 {id:'quat_farm',school:6,role:'GRINDER',avatar:'/assets/class-6-quat.png',name:'Quạt Chiến · Solo',badge:'Tự đánh & hỗ trợ',
  summary:'Nội công · Tự farm độc lập · Tỉ lệ SM 0 / TP 10 / TL 20 / CK 70',
  tips:['Dành cho Quạt cày cấp một mình (vai trò Đánh quái), vừa đánh AREA vừa tự dùng skill hỗ trợ.',
        'Giữ ngưỡng hồi MP 35% và nhắc bình khi còn ≤ 15 bình để không bị đứt quãng chiêu.',
        'Khi muốn chuyển sang làm Quạt buff cho team, chọn preset “Quạt Buff · Hỗ trợ”.'],
  hp:60,mp:35,potential:{str:0,agi:10,vit:20,chakra:70},skillOrder:'AREA',lootRange:280,lowPotion:15},
 {id:'quat_buff',school:6,role:'BUFFER',avatar:'/assets/class-6-quat-buff.png',name:'Quạt Buff · Hỗ trợ',badge:'Nuôi team cày chay',
  summary:'Vai trò Quạt buff · Buff + Hồi sinh · Tự về làng & quay lại điểm chờ',
  tips:['Tự động tắt Tàn sát, Remap và lịch NV ngày/Tà Thú (chỉ dành cho Đánh quái) để không lỗi kích hoạt.',
        'Bật Buff + Hồi sinh, giữ MP dự trữ 25%, bật Quạt tự hồi sinh (chờ 20s) và quay về Cột khu.',
        'Sau khi áp preset, nhớ xuống tab “Nhóm / Buff” tick các ô Đánh quái cùng server cần phục vụ.'],
  hp:75,mp:40,potential:{str:0,agi:10,vit:20,chakra:70},skillOrder:'LEVEL',lootRange:100,lowPotion:15}
];
function presetById(id){return CLASS_PRESETS.find(p=>p.id===id)||CLASS_PRESETS[0];}
function inferPresetForProfile(profile,snap){
 const school=Number(snap?.school||profile?.newCharacter?.school||0);
 if(profile?.role==='BUFFER'||school===6&&profile?.role==='BUFFER')return 'quat_buff';
 const hit=CLASS_PRESETS.find(p=>p.role==='GRINDER'&&p.school===school);
 return hit?hit.id:'kunai';
}
function applyClassPreset(profile,presetId,opts={}){
 const preset=presetById(presetId);
 const foodLevel=smartFoodLevel(opts.level,opts.foodOverride);
 profile.role=preset.role;
 profile.support.autoHp={enabled:true,belowPercent:preset.hp};
 profile.support.autoMp={enabled:true,belowPercent:preset.mp};
 profile.support.autoFood={enabled:true,foodLevel};
 profile.support.autoBuyFood=true;
 profile.support.autoReconnect=true;
 profile.support.onBagFull='NOTIFY';
 profile.support.bagFullBelow=2;
 profile.support.antiPkAtMapEntry=false;
 profile.support.changeMapWhenNoBoss=false;
 profile.support.suicideWhenOutOfMp=false;
 profile.support.onPotionLow='NOTIFY';
 profile.support.potion={...profile.support.potion,monitor:true,lowBelow:preset.lowPotion,buyBelow:5,buyTo:50,maxUnitPrice:0,reserveYen:0};
 profile.support.foodPurchase={...profile.support.foodPurchase,enabled:false};
 profile.loot.filter=[];
 profile.loot.mergeStones=false;
 profile.loot.range=preset.lootRange;
 profile.combat.huntTatl=false;
 profile.combat.followParty=false;
 profile.combat.dodgePk=false;
 profile.combat.usePill=false;
 profile.combat.useClone=false;
 profile.combat.autoHsl=false;
 profile.combat.autoLearn=false;
 profile.combat.attackRange=0;
 profile.equip={...profile.equip,autoEquip:false,rule:'SUSTAIN_MP_HP',allowUpgradeLoss:false,keepHpMp:true,mpWeight:3,hpWeight:2,atkWeight:2,defWeight:1,resistWeight:1,dodgeWeight:1,reductionWeight:1,minScoreGain:1};
 profile.newCharacter={...profile.newCharacter,school:preset.school};
 if(preset.role==='BUFFER'){
  profile.support.useSupportSkill=false;
  if(profile.loot)profile.loot.mergeStones=false;
  profile.support.remap=false;
  profile.support.deathLimitPerHour=0;
  profile.support.onDeathLimit='NOTIFY';
  profile.combat.normal=false;profile.combat.elite=false;profile.combat.leader=false;
  profile.combat.skillBar=[];profile.combat.autoSkillOrder='LEVEL';
  profile.points={autoPotential:false,autoSkill:false,potentialPlan:{...preset.potential}};
  profile.progression={...profile.progression,enabled:false};
  profile.newCharacter.enabled=false;
  profile.daily={...profile.daily,schedule:false};
  profile.taThu={...profile.taThu,schedule:false};
  const hasLeader=!!(profile.party?.leaderName||profile.party?.leaderSlot);
  profile.party={...profile.party,autoParty:hasLeader||profile.party?.role==='INVITE',role:profile.party?.role||'REQUEST'};
  profile.buff={...profile.buff,buff:true,revive:true,reviveSelf:true,reviveSelfWaitSeconds:20,skills:'ALL_BUFF',mpReserve:25,farBuff:false,farRevive:false,returnAfterBuff:true,anchorMode:'ZONE_POLE'};
 }else{
  profile.support.useSupportSkill=true;
  profile.support.remap=true;
  profile.support.reviveWaitSeconds=30;
  profile.support.deathLimitPerHour=10;
  profile.support.onDeathLimit='STOP_GRIND';
  profile.combat.normal=true;profile.combat.elite=true;profile.combat.leader=true;
  profile.combat.skillBar='AUTO';profile.combat.autoSkillOrder=preset.skillOrder;
  profile.points={autoPotential:true,autoSkill:true,potentialPlan:{...preset.potential}};
  profile.daily={...profile.daily,schedule:true,time:profile.daily?.time||'06:15',returnMap:profile.daily?.returnMap??-1};
  profile.taThu={...profile.taThu,schedule:true,time:profile.taThu?.time||'07:00',returnMap:profile.taThu?.returnMap??-1};
  profile.buff={...profile.buff,reviveSelf:false,followTarget:false,returnAfterBuff:false,targetSlot:'',targetSlots:[]};
 }
 return profile;
}
/* Paths come from /api/info (LegacyBridge is the single source); labels are only for messages. */
let unsupported=new Set(),grinderRequired=new Set(),daemonTime={};
function scheduleLabel(){const id=daemonTime.timeZone;if(!id)return 'Giờ chạy (đang chờ múi giờ daemon)';const time=new Intl.DateTimeFormat('vi-VN',{timeZone:id,hour:'2-digit',minute:'2-digit',hourCycle:'h23'}).format(new Date(daemonTime.serverTime?daemonTime.serverTime+(daemonTime.receivedAt?Date.now()-daemonTime.receivedAt:0):Date.now()));return 'Giờ chạy (giờ '+id+', hiện '+time+')';}
function scheduleHint(parent){if(daemonTime.timeZone&&daemonTime.timeZone!=='Asia/Ho_Chi_Minh')parent.append(el('p','Lịch dùng múi giờ '+daemonTime.timeZone+' của daemon; có thể khác giờ Việt Nam.','muted'));}

Object.assign(errorMessages,{APP_REQUIRES_IN_GAME:'Bắt đầu ô và chờ nhân vật vào game để dùng chức năng app.',APP_UNAVAILABLE_IN_SIMULATION:'Chức năng gốc của app có trong worker game thật. Chế độ mô phỏng chỉ minh hoạ farm/buff.',APP_CONTROL_REQUIRED:'Bật “Điều khiển app” để thao tác.',APP_CONTROL_ACTIVE:'Ô đang được điều khiển qua app.',APP_RECOVERY_UNAVAILABLE:'App không cho bật hồi phục tại trạng thái hiện tại.',APP_UPGRADE_PENDING:'Đang chờ kết quả nâng cấp từ server. Làm mới để xem kết quả; không gửi lại lượt đang chờ.',APP_INVENTORY_CHANGED:'Hành trang đã thay đổi. Làm mới rồi chọn lại vật phẩm.',APP_UPGRADE_EQUIPMENT_REQUIRED:'Chọn trang bị cần nâng cấp.',APP_UPGRADE_STONES_REQUIRED:'Chọn ít nhất một ô đá để nâng cấp.',APP_UPGRADE_MAX_LEVEL:'Trang bị đã đạt giới hạn nâng cấp của client.',APP_UPGRADE_MATERIAL_LIMIT:'Số ô vật liệu vượt giới hạn của client.',APP_UPGRADE_INSURANCE_LIMIT:'Chỉ chọn một bảo hiểm cho mỗi lượt.',APP_UPGRADE_TABLE_UNAVAILABLE:'Client chưa có bảng phí/tỉ lệ cho trang bị này.',APP_UPGRADE_FUNDS_REQUIRED:'Không đủ yên/xu hoặc lượng cho lượt nâng cấp này.',APP_UPGRADE_SELECTION_FAILED:'Client không nhận vật phẩm đã chọn. Làm mới hành trang.',APP_VIEW_CHANGED:'Màn hình app đã thay đổi. Bấm Làm mới rồi thực hiện lại thao tác.',INVALID_APP_NUMBER:'Nhập số nguyên hợp lệ trong giới hạn của app.',INVALID_APP_TEXT:'Nội dung không hợp lệ hoặc vượt độ dài cho phép.',INVALID_APP_CHOICE:'Lựa chọn không hợp lệ.'});
const FIELD_LABELS={'equip.autoEquip':'Tự mặc trang bị','combat.autoLearn':'Tự học skill từ sách','support.useSupportSkill':'Dùng skill hỗ trợ','support.autoBuyFood':'Tự mua thức ăn','support.antiPkAtMapEntry':'Tránh PK ở cửa map','support.changeMapWhenNoBoss':'Đổi map khi hết boss','support.remap':'Chết thì về làng rồi quay lại map/khu up (Remap)','support.suicideWhenOutOfMp':'Tự sát hết MP','support.autoFood.enabled':'Tự ăn thức ăn','combat.huntTatl':'Săn tinh anh / thủ lĩnh','combat.followParty':'Theo nhóm','combat.dodgePk':'Tránh PK','combat.usePill':'Dùng đan','combat.useClone':'Dùng phân thân','combat.autoHsl':'Hồi sinh lượng','loot.filter':'ID item lọc (tab Nhặt / Lọc)','combat.normal':'Quái thường','combat.elite':'Tinh anh','combat.leader':'Thủ lĩnh','support.autoHp.enabled':'Tự hồi HP','support.autoMp.enabled':'Tự hồi MP'};
function valueAt(path){try{return get(current,path);}catch{return undefined;}}
/** What the open profile must change before it can run for real, in the user's words. */
function blockedSettings(){
 if(!current)return [];const out=[];
 for(const p of unsupported){const v=valueAt(p);if(Array.isArray(v)?v.length:v===true)out.push('tắt “'+(FIELD_LABELS[p]||p)+'”');}
 if(current.role!=='BUFFER')for(const p of grinderRequired)if(valueAt(p)!==true)out.push('bật “'+(FIELD_LABELS[p]||p)+'”');
 return out;
}
const ROLE_ERROR_CODES=new Set(['SELF_REVIVE_BUFFER_ONLY','SUPPORT_SKILL_GRINDER_ONLY','REMAP_GRINDER_ONLY','DAILY_GRINDER_ONLY','TA_THU_GRINDER_ONLY','PROGRESSION_GRINDER_ONLY','FORGE_GRINDER_ONLY','NEW_CHARACTER_REQUIRES_PROGRESSION']);
/** Turn off every option that does not serve the profile's active role. */
function sanitizeForRole(profile){
 if(!profile)return profile;
 profile.support??={};profile.combat??={};profile.points??={};profile.progression??={};profile.newCharacter??={};profile.daily??={};profile.taThu??={};profile.forge??={};profile.buff??={};
 if(profile.role==='BUFFER'){
  profile.support.useSupportSkill=false;
  if(profile.loot)profile.loot.mergeStones=false;
  profile.support.remap=false;
  if(profile.support.foodPurchase)profile.support.foodPurchase.enabled=false;
  if(profile.support.onPotionLow==='STOP_GRIND')profile.support.onPotionLow='NOTIFY';
  if(profile.support.onDeathLimit==='LOWER_MAP')profile.support.onDeathLimit='NOTIFY';
  profile.combat.normal=false;profile.combat.elite=false;profile.combat.leader=false;profile.combat.huntTatl=false;
  for(const key of ['followParty','dodgePk','usePill','useClone','autoHsl'])profile.combat[key]=false;
  profile.combat.onPk='NONE';
  if(profile.support.onBagFull==='CLEAN')profile.support.onBagFull='NOTIFY';
  profile.combat.attackRange=0;profile.combat.autoLearn=false;profile.combat.skillBar=[];
  profile.points.autoPotential=false;profile.points.autoSkill=false;
  profile.progression.enabled=false;profile.newCharacter.enabled=false;
  if(profile.equip)profile.equip.autoEquip=false;
  profile.daily.schedule=false;profile.taThu.schedule=false;
  for(const key of ['cave','reputation'])if(profile[key])profile[key].schedule=false;
  if(profile.schedule)profile.schedule={items:[],legacy:true,generated:[]};profile.forge.runAtVillage=false;
 }else{
  profile.buff.reviveSelf=false;profile.buff.buff=false;profile.buff.revive=false;
  profile.buff.farBuff=false;profile.buff.farRevive=false;profile.buff.returnAfterBuff=false;
  profile.buff.selfBuff=false;profile.buff.perTarget={};profile.buff.followTarget=false;profile.buff.targetSlot='';profile.buff.targetSlots=[];
 }
 return profile;
}
/** Return human-readable Tab -> Field descriptions for settings incompatible with profile.role. */
function roleConflicts(profile){
 if(!profile)return [];
 const out=[];
 if(profile.role==='BUFFER'){
  if(profile.support?.useSupportSkill)out.push('Tính năng → Tự động → Dùng skill hỗ trợ');
  if(profile.support?.remap)out.push('Tính năng → Tự động → Chết thì về làng rồi quay lại map/khu up (Remap)');
  if(profile.progression?.enabled)out.push('Lên cấp → Tự chuyển map khi lên cấp');
  if(profile.newCharacter?.enabled)out.push('Lên cấp → Nhân vật mới → Tự chạy nhiệm vụ đầu game');
  if(profile.points?.autoPotential)out.push('Lên cấp → Cộng điểm → Tự cộng tiềm năng');
  if(profile.points?.autoSkill)out.push('Lên cấp → Cộng điểm → Tự nâng cấp skill đầu tiên');
  if(profile.combat?.skillBar==='AUTO'||(Array.isArray(profile.combat?.skillBar)&&profile.combat.skillBar.length))out.push('Lên cấp → Skill tấn công');
  if(profile.support?.foodPurchase?.enabled)out.push('Lên cấp → Mua thức ăn từ dữ liệu đã ghi nhận');
  if(profile.support?.onPotionLow==='STOP_GRIND')out.push('Lên cấp → Bình HP / MP → Khi ít bình');
  if(profile.equip?.autoEquip)out.push('Lên cấp → Thay trang bị → Tự mặc trang bị tốt hơn');
  if(profile.combat?.autoLearn)out.push('Lên cấp → Sách học skill → Tự học skill từ sách');
  if(profile.daily?.schedule)out.push('NV hằng ngày → Tự chạy mỗi ngày');
  if(profile.taThu?.schedule)out.push('Tà Thú → Tự chạy mỗi ngày');
  if(profile.forge?.runAtVillage)out.push('Đập đồ → Tự chạy mỗi lần về làng / trường');
  if(profile.combat?.normal||profile.combat?.elite||profile.combat?.leader||profile.combat?.huntTatl)out.push('Tàn sát → Đánh quái');
 }else{
  if(profile.buff?.reviveSelf)out.push('Nhóm / Buff → Quạt tự hồi sinh → Quạt chết thì tự về làng rồi quay lại điểm chờ');
  if(profile.buff?.buff||profile.buff?.revive||profile.buff?.farBuff||profile.buff?.farRevive||profile.buff?.returnAfterBuff||profile.buff?.followTarget||profile.buff?.targetSlot||profile.buff?.targetSlots?.length)out.push('Nhóm / Buff → Auto buff');
 }
 return out;
}
const ERROR_LOCATIONS={
 USERNAME_REQUIRED:{label:'Tài khoản & mạng → Tài khoản',selector:'[data-path="account.username"]'},
 CREDENTIALS_REQUIRED:{label:'Tài khoản & mạng → Mật khẩu',selector:'#password'},
 LEADER_REQUIRED:{label:'Tab Nhóm / Buff → Auto nhóm',tab:'Nhóm / Buff',selector:'[data-path="party.leaderName"]'},
 BUFF_TARGET_NAME_REQUIRED:{label:'Tab Nhóm / Buff → Auto buff',tab:'Nhóm / Buff',selector:'[data-path="buff.targetName"]'},
 UNSUPPORTED_FAR_BUFF:{label:'Tab Nhóm / Buff → Buff xa',tab:'Nhóm / Buff',selector:'[data-path="buff.returnAfterBuff"]'},
 FOOD_LEVEL_NOT_BUYABLE:{label:'Tab Tính năng → Cấp thức ăn',tab:'Tính năng',selector:'[data-path="support.autoFood.foodLevel"]'},
 UNSUPPORTED_FOOD_LEVEL:{label:'Tab Tính năng → Cấp thức ăn',tab:'Tính năng',selector:'[data-path="support.autoFood.foodLevel"]'},
 DAILY_TIME_REQUIRED:{label:'Tab NV hằng ngày → Giờ chạy',tab:'NV hằng ngày',selector:'[data-path="daily.time"]'},
 INVALID_DAILY_TIME:{label:'Tab NV hằng ngày → Giờ chạy',tab:'NV hằng ngày',selector:'[data-path="daily.time"]'},
 TA_THU_TIME_REQUIRED:{label:'Tab Tà Thú → Giờ chạy',tab:'Tà Thú',selector:'[data-path="taThu.time"]'},
 INVALID_TA_THU_TIME:{label:'Tab Tà Thú → Giờ chạy',tab:'Tà Thú',selector:'[data-path="taThu.time"]'},
 PROGRESSION_REQUIRED:{label:'Tab Lên cấp → Bảng lên cấp',tab:'Lên cấp',selector:'[data-path="progression.enabled"]'},
 PROGRESSION_BAND_INVALID:{label:'Tab Lên cấp → Bảng lên cấp',tab:'Lên cấp',selector:'[data-path="progression.enabled"]'},
 PROGRESSION_BAND_OVERLAP:{label:'Tab Lên cấp → Bảng lên cấp',tab:'Lên cấp',selector:'[data-path="progression.enabled"]'},
 POTENTIAL_PLAN_REQUIRED:{label:'Tab Lên cấp → Cộng điểm',tab:'Lên cấp',selector:'[data-path="points.potentialPlan.str"]'},
 SKILL_BAR_REQUIRED:{label:'Tab Lên cấp → Skill tấn công',tab:'Lên cấp',selector:'[data-skill-mode]'},
 INVALID_SKILL_BAR:{label:'Tab Lên cấp → Skill tấn công',tab:'Lên cấp',selector:'[data-skill-mode]'},
 PURCHASE_CONFIG_REQUIRED:{label:'Tab Lên cấp → Bình HP / MP',tab:'Lên cấp',selector:'[data-path="support.potion.hpItem"]'},
 FORGE_ITEM_KINDS_REQUIRED:{label:'Tab Đập đồ → Loại trang bị',tab:'Đập đồ',selector:'[data-forge-kind]'},
 INVALID_SCREEN_SIZE:{label:'Tab Màn hình',tab:'Màn hình',selector:'[data-path="display.screen"]'},
 HUD_PATCH_FAILED:{label:'Tab Màn hình',tab:'Màn hình',selector:'[data-path="display.hideHud"]'}
};
function firstBlockedTab(){
 for(const p of unsupported){const v=valueAt(p);if(Array.isArray(v)?v.length:v===true){if(p==='loot.filter')return 'Nhặt / Lọc';if(p.startsWith('combat.'))return 'Tàn sát';if(p.startsWith('points.'))return 'Lên cấp';return 'Tính năng';}}
 if(current?.role!=='BUFFER')for(const p of grinderRequired)if(valueAt(p)!==true)return p.startsWith('combat.')?'Tàn sát':'Tính năng';
 return 'Tính năng';
}
/** Open Settings and jump/highlight the exact input or tab for a validation error. */
function jumpToField(loc){
 if(!current||!loc)return;
 if($('settings')?.hidden&&typeof clearInterval==='function')showGame(false);
 if($('quickSetup'))$('quickSetup').open=!loc.tab;
 if(loc.tab&&!isTabDisabledForRole(loc.tab)){tab=loc.tab;featureTabs();featureFields();}
 const elTarget=loc.selector?document.querySelector?.(loc.selector):null;
 const box=elTarget?.closest?.('label')||elTarget;
 elTarget?.scrollIntoView?.({block:'center',behavior:'smooth'});
 elTarget?.focus?.();
 if(box?.classList){box.classList.add('field-highlight');globalThis.setTimeout?.(()=>box.classList?.remove?.('field-highlight'),2600);}
}
function report(e,target='error'){
 const settings=/^UNSUPPORTED_(SETTING|FOOD_SETTING|COMBAT_SETTING|LOOT_FILTER|POINTS_SETTING|MOB_FILTER)$/.test(e.message)?blockedSettings():[];
 const conflicts=target==='panelError'&&ROLE_ERROR_CODES.has(e.message)?roleConflicts(current):[];
 const fix=$('panelErrorFix');
 if(fix&&target==='panelError'){
  if(fix.replaceChildren)fix.replaceChildren();
  if(conflicts.length){
   const b=el('button','Tắt hết mục sai vai trò','secondary');
   b.type='button';b.dataset.fixRole='1';
   b.onclick=()=>{sanitizeForRole(current);clearError();featureTabs();featureFields();};
   fix.append(b);fix.hidden=false;
  }else if(current&&ERROR_LOCATIONS[e.message]){
   const loc=ERROR_LOCATIONS[e.message];
   const b=el('button','Đi tới mục cần sửa ('+loc.label+')','secondary');
   b.type='button';b.dataset.jumpError=e.message;
   b.onclick=()=>jumpToField(loc);
   fix.append(b);fix.hidden=false;
  }else if(current&&settings.length){
   const targetTab=firstBlockedTab();
   const b=el('button','Đi tới mục cần sửa (Tab '+targetTab+')','secondary');
   b.type='button';b.dataset.jumpError=e.message;
   b.onclick=()=>jumpToField({tab:targetTab});
   fix.append(b);fix.hidden=false;
  }else fix.hidden=true;
 }
 if(conflicts.length){
  $(target).textContent='Xung đột với vai trò '+(current.role==='BUFFER'?'Quạt buff':'Đánh quái')+': hãy tắt '+conflicts.join('; ')+'.';
  return;
 }
 $(target).textContent=settings.length?'Chưa chạy thật được, hãy '+settings.join(', ')+' rồi Lưu.':errorMessages[e.message]||e.message;
}
function clearError(){ $('error').textContent='';$('panelError').textContent='';const fix=$('panelErrorFix');if(fix){if(fix.replaceChildren)fix.replaceChildren();fix.hidden=true;} }
Object.assign(errorMessages,{MOD_INCOMPATIBLE:'File mod không khớp đầy đủ hook/member với hệ thống auto.',MOD_TOO_LARGE:'File mod vượt quá giới hạn 16 MiB.',MOD_EXISTS:'File mod này đã được tải lên trước đó.',MOD_IS_BUILTIN:'Đây là bản game.jar gốc đã tích hợp sẵn; hãy bấm Chơi trực tiếp ở dòng game.jar (gốc).',MOD_IN_USE:'Đang có ô cấu hình dùng mod này; đổi mod hoặc xoá ô trước khi xoá mod.',MOD_NOT_FOUND:'Không tìm thấy bản mod đã chọn.',MOD_HASH_MISMATCH:'File mod trên ổ đĩa không khớp SHA-256.',MOD_REQUIRES_LIVE_MODE:'Chạy mod tuỳ chỉnh yêu cầu daemon ở chế độ --mode live (hoặc fake để mô phỏng).',INVALID_MOD_NAME:'Tên mod không hợp lệ (1–60 ký tự, không chứa ký tự điều khiển).',INVALID_MOD_JAR:'File tải lên không phải JAR/MIDlet hợp lệ.',ACCOUNT_IN_USE:'Đang có ô dùng tài khoản này; gỡ khỏi ô trước khi xoá.',ACCOUNT_NOT_FOUND:'Không tìm thấy tài khoản game đã chọn.',STOP_BEFORE_CHANGING_ACCOUNT:'Dừng các ô đang dùng tài khoản này trước khi chỉnh sửa.',STOP_BEFORE_CHANGING_GAME:'Dừng ô trước khi đổi bản mod.',INVALID_CREDENTIALS:'Sai tên đăng nhập hoặc mật khẩu.',LOGIN_RATE_LIMIT:'Đăng nhập sai quá nhiều lần; vui lòng chờ 1 phút.',INPUT_RATE_LIMIT:'Gửi thao tác quá nhanh (tối đa 40 lệnh/giây).',LAST_ADMIN:'Không thể xoá hoặc hạ quyền quản trị cuối cùng.',USER_EXISTS:'Tên người dùng đã tồn tại.',NO_FREE_SLOT:'Đã hết ô trống (tối đa 16 ô); hãy dừng và xoá bớt ô cũ.',SLOT_NOT_RUNNING:'Ô chưa chạy; bấm Bắt đầu trước khi điều khiển.',STREAM_LIMIT:'Đã đạt giới hạn 6 luồng xem trực tiếp cùng lúc.',FORBIDDEN:'Bạn không có quyền thực hiện thao tác này.',INVALID_USERNAME:'Tên đăng nhập web gồm 3–32 ký tự chữ thường, số, _, ., -.',INVALID_PASSWORD_LENGTH:'Mật khẩu web phải từ 8 đến 128 ký tự.',INTERNAL_ERROR:'Lỗi nội bộ trên máy chủ (kiểm tra nhật ký dịch vụ nso-farmd).'});
const labels={CONFIGURED:'Đã cấu hình',STARTING:'Đang khởi động',LOGGING_IN:'Đang đăng nhập',IN_GAME:'Trong game',RUNNING:'Đang chạy',RECONNECTING:'Đang kết nối lại',STOPPING:'Đang dừng',ERROR:'Lỗi'};
Object.assign(errorMessages,{BUFF_TARGET_SLOT_NOT_FOUND:'Ô mục tiêu không còn tồn tại.',BUFF_TARGET_SERVER_MISMATCH:'Các ô mục tiêu phải cùng server với Quạt.',BUFF_SELF_TARGET:'Quạt không thể chọn chính ô của mình.',BUFF_TARGET_SLOT_LIST_INVALID:'Danh sách mục tiêu không hợp lệ hoặc có ô bị lặp.',BUFF_TARGET_SLOT_IN_USE:'Bỏ tick ô này trong cấu hình các Quạt trước khi xoá.'});
/* The food levels the client's own menu offers; it eats exactly this level and buys only up to 50. */
const FOOD_LEVELS=[1,10,20,30,40,50,60,70,90];
const GRINDER_ONLY=new Set(['support.useSupportSkill','support.remap']);
/* Food is item type 18; names come from the server's own item data when a slot of that server has logged in. */
function foodLabel(server,level){const dishes=(catalogOf(server)?.items||[]).filter(i=>i.type===18&&i.level===level).map(i=>i.name);return 'Cấp '+level+(dishes.length?' · '+dishes.join(' / '):'')+(level>50?' · tự mua qua cửa hàng đã ghi nhận':'');}
const activityLabels={FOLLOW_REPOSITION:'Quạt đang tìm điểm tiếp cận khác',TA_THU_CONTESTED:'Đổi khu sau ba lần chết tại bãi',FORGE_RUNNING:'Đang auto đập đồ ở làng / trường',ZONE_REJECTED:'Khu không vào được; tạm bỏ chuyến và chờ thử lại',BUFF_STATION:'Buff theo điểm chờ',WAITING_ACTIVATION:'Đang bật auto buff',BUFF_HOME:'Đã về điểm chờ',BUFF_WAITING_READY:'Chờ skill / hồi MP tại điểm chờ',BUFF_RETURNING:'Đang quay về điểm chờ',BUFF_OUTBOUND:'Đang tới buff',WAITING_ZONE_POLE:'Chưa tìm thấy cột khu; hãy chọn vị trí lúc bắt đầu nếu map không có cột',WAITING_SHARED_TARGET:'Chờ vị trí mục tiêu; không dò khu',FOLLOW_SHARED_ZONE:'Đang tới đúng khu được chia sẻ',FOLLOW_MAP_COOLDOWN:'Đang chờ lượt đổi map',GRINDING:'Đang đánh quái',BUFFING:'Đang buff',WAITING_TARGET:'Đang chờ mục tiêu',RECOVERING_MP:'Đang hồi MP',FOLLOW_TARGET_MAP:'Đang tới map của mục tiêu',FOLLOW_SEARCHING_ZONE:'Đang tìm khu của mục tiêu',FOLLOW_WAITING_ZONE_ACK:'Đang chờ đổi khu',FOLLOW_TRAVELLING:'Đang di chuyển tới mục tiêu',FOLLOW_APPROACHING:'Đang tiến vào tầm buff',FOLLOW_WAITING_VISIBILITY:'Đang tìm lại mục tiêu',FOLLOW_ZONE_COOLDOWN:'Đang chờ lượt đổi khu',FOLLOW_MOVE_COOLDOWN:'Đang tiếp cận mục tiêu',FOLLOW_PATH_BLOCKED:'Chưa đi được tới mục tiêu; sẽ thử lại',FOLLOW_IN_RANGE:'Mục tiêu đã trong tầm buff',WAITING_SUPPORT_SKILL:'Chưa có skill hỗ trợ phù hợp',FAN_CLASS_REQUIRED:'Nhân vật cần thuộc phái Quạt',BUFF_WATCHDOG_DISABLED:'Auto buff đã dừng do xung đột chế độ; hãy Dừng rồi Bắt đầu lại',DAILY_STARTING:'Đang bắt đầu nhiệm vụ hằng ngày',DAILY_RESTARTING:'Kết nối lại · tiếp tục nhiệm vụ hằng ngày',DAILY_QUESTING:'Đang làm nhiệm vụ hằng ngày',DAILY_RETURNING:'Xong nhiệm vụ · đang về map up',DAILY_RETURNING_ZONE:'Đang về đúng khu up',DAILY_RETURN_FAILED:'Không về được map up; đánh quái tại chỗ',TA_THU_STARTING:'Đang nhận Tà Thú',TA_THU_RESTARTING:'Kết nối lại · tiếp tục Tà Thú',TA_THU_QUESTING:'Đang truy bắt Tà Thú',TA_THU_RETURNING:'Xong Tà Thú · đang về map up',TA_THU_RETURNING_ZONE:'Đang về đúng khu up',TA_THU_RETURN_FAILED:'Không về được map up; đánh quái tại chỗ'};
/* Outcome of the last daily-quest run, as recorded by the daemon. */
const dailyResults={NOTIFY_DISABLED:'Thông báo đang tắt; lưu cấu hình bật trước khi gửi thử.',INVALID_NOTIFY_CONFIG:'Cấu hình thông báo không hợp lệ.',INVALID_NOTIFY_KIND:'Chọn Telegram hoặc Discord.',INVALID_NOTIFY_CHAT:'Chat ID không hợp lệ.',NOTIFY_CHAT_REQUIRED:'Nhập Chat ID của Telegram.',INVALID_NOTIFY_EVENTS:'Danh sách sự kiện thông báo không hợp lệ.',INVALID_NOTIFY_SECRET:'Token Telegram hoặc URL webhook Discord không hợp lệ.',NOTIFY_QUEUE_FULL:'Hàng đợi thông báo đang đầy.',NOTIFY_SEND_FAILED:'Chưa gửi được thông báo; kiểm tra secret và kết nối.',SELF_HOME_UNKNOWN:'Quạt đã sống lại nhưng chưa có điểm chờ đã lưu. Chọn điểm chờ và bắt đầu lại ô khi nhân vật còn sống.',SELF_REVIVE_BUFFER_ONLY:'“Quạt chết thì tự về làng rồi quay lại điểm chờ” (tab Nhóm / Buff → Quạt tự hồi sinh) chỉ dành cho Quạt buff.',SELF_DEAD:'Quạt đã chết · đang chờ hồi sinh.',SELF_RETURNING:'Quạt đang quay lại điểm chờ sau hồi sinh.',REVIVE_TIMEOUT:'Chờ hồi sinh quá hạn; đã yêu cầu về làng.',REVIVE_FAILED:'Đã yêu cầu về làng nhưng sau 60 giây vẫn chưa hồi sinh.',NOT_DEAD:'Nhân vật còn sống; không gửi yêu cầu về làng.',TRAVEL_IN_PROGRESS:'Nhân vật đang chuyển map; chờ rồi thử lại.',DEATH_LIMIT:'Dừng: đạt giới hạn chết',BAG_FULL:'Dừng: hành trang đầy',DONE:'Hoàn thành',STALLED:'Dừng: 10 phút không tiến triển (đầy hành trang hoặc loại nhiệm vụ auto chưa làm được)',TIMEOUT:'Dừng: quá 3 giờ',STOPPED:'Bạn đã dừng',NOT_STARTED:'Không bắt đầu được nhiệm vụ',START_TIMEOUT:'Game không phản hồi lệnh bắt đầu'};
function dailyResult(code){if(!code)return '';const back=code.endsWith('_RETURN_FAILED'),base=back?code.slice(0,-'_RETURN_FAILED'.length):code;const t=dailyResults[base]||(base.startsWith('REFUSED_')?'Game từ chối: '+(errorMessages[base.slice(8)]||base.slice(8)):base);return back?t+' · không về được map up':t;}
function dailyLine(s){const d=s.daily||{},live=s.snapshot?.daily||{};if(d.phase&&d.phase!=='IDLE'){const n=live.count;return 'NV hằng ngày: '+(activityLabels[s.reason]||'đang chạy')+(n>=0&&n<=20?' · lượt '+n+'/20':'');}
 const last=d.lastDate?' · lần cuối '+d.lastDate.split('-').reverse().slice(0,2).join('/')+': '+dailyResult(d.lastResult):'';return 'NV hằng ngày: '+(d.schedule&&d.time?'tự chạy lúc '+d.time:'chưa hẹn giờ')+last;}
/* Tà Thú: the same run shape; results add NO_QUEST (the headmaster gave no quest). */
const taThuResults={NOTIFY_DISABLED:'Thông báo đang tắt; lưu cấu hình bật trước khi gửi thử.',INVALID_NOTIFY_CONFIG:'Cấu hình thông báo không hợp lệ.',INVALID_NOTIFY_KIND:'Chọn Telegram hoặc Discord.',INVALID_NOTIFY_CHAT:'Chat ID không hợp lệ.',NOTIFY_CHAT_REQUIRED:'Nhập Chat ID của Telegram.',INVALID_NOTIFY_EVENTS:'Danh sách sự kiện thông báo không hợp lệ.',INVALID_NOTIFY_SECRET:'Token Telegram hoặc URL webhook Discord không hợp lệ.',NOTIFY_QUEUE_FULL:'Hàng đợi thông báo đang đầy.',NOTIFY_SEND_FAILED:'Chưa gửi được thông báo; kiểm tra secret và kết nối.',SELF_HOME_UNKNOWN:'Quạt đã sống lại nhưng chưa có điểm chờ đã lưu. Chọn điểm chờ và bắt đầu lại ô khi nhân vật còn sống.',SELF_REVIVE_BUFFER_ONLY:'“Quạt chết thì tự về làng rồi quay lại điểm chờ” (tab Nhóm / Buff → Quạt tự hồi sinh) chỉ dành cho Quạt buff.',SELF_DEAD:'Quạt đã chết · đang chờ hồi sinh.',SELF_RETURNING:'Quạt đang quay lại điểm chờ sau hồi sinh.',REVIVE_TIMEOUT:'Chờ hồi sinh quá hạn; đã yêu cầu về làng.',REVIVE_FAILED:'Đã yêu cầu về làng nhưng sau 60 giây vẫn chưa hồi sinh.',NOT_DEAD:'Nhân vật còn sống; không gửi yêu cầu về làng.',TRAVEL_IN_PROGRESS:'Nhân vật đang chuyển map; chờ rồi thử lại.',DEATH_LIMIT:'Dừng: đạt giới hạn chết',BAG_FULL:'Dừng: hành trang đầy',...dailyResults,DONE:'Hoàn thành (hết lượt hoặc đã đánh xong)',NO_QUEST:'Không nhận được nhiệm vụ Tà Thú (hết lượt hoặc chưa đủ điều kiện)',STALLED:'Dừng: 10 phút không tiến triển (không tìm thấy Tà Thú)',NOT_STARTED:'Không bắt đầu được Tà Thú'};
function taThuResult(code){if(!code)return '';const back=code.endsWith('_RETURN_FAILED'),base=back?code.slice(0,-'_RETURN_FAILED'.length):code;const t=taThuResults[base]||(base.startsWith('REFUSED_')?'Game từ chối: '+(errorMessages[base.slice(8)]||base.slice(8)):base);return back?t+' · không về được map up':t;}
function taThuLine(s){const d=s.taThu||{},live=s.snapshot?.taThu||{},left=live.remaining>=0?' · còn '+live.remaining+' lượt':'';if(d.phase&&d.phase!=='IDLE')return 'Tà Thú: '+(activityLabels[s.reason]||'đang chạy')+(d.rounds>0?' · lần '+d.rounds:'')+left;
 const last=d.lastDate?' · lần cuối '+d.lastDate.split('-').reverse().slice(0,2).join('/')+': '+taThuResult(d.lastResult):'';return 'Tà Thú: '+(d.schedule&&d.time?'tự chạy lúc '+d.time:'chưa hẹn giờ')+left+last;}
async function taThuAction(id,action){await api('slots/'+id+'/ta-thu','POST',{action});slots=await api('slots');render();}
async function restartStoppedGrind(id){if(viewer)throw Error('VIEWER_READ_ONLY');await api('slots/'+id+'/stop','POST',{});await api('slots/'+id+'/start','POST',{});slots=await api('slots');render();}
async function dailyAction(id,action){await api('slots/'+id+'/daily','POST',{action});slots=await api('slots');render();}
async function forgeAction(id,action){await api('slots/'+id+'/forge','POST',{action});slots=await api('slots');render();}
async function quickSlotAction(id,start){if(viewer)throw Error('VIEWER_READ_ONLY');await api('slots/'+id+'/'+(start?'start':'stop'),'POST',{});slots=await api('slots');render();}
Object.assign(errorMessages,{HUD_PATCH_FAILED:'Không ẩn được thông tin phụ trên màn hình game (bản game không khớp); ô đã dừng. Tắt “Ẩn thông tin phụ” trong Cài đặt → Màn hình.',INVALID_SCREEN_SIZE:'Kích thước màn hình không hợp lệ; chọn lại trong Cài đặt → Màn hình.',DISCONNECTED:'Server ngắt kết nối khi đăng nhập (sai tài khoản/mật khẩu, tài khoản đang online nơi khác, hoặc server từ chối)',LOGIN_TIMEOUT:'Hết thời gian chờ đăng nhập',LOGIN_REJECTED:'Server từ chối đăng nhập',CONNECT_FAILED:'Không kết nối được server',CHARACTER_NOT_FOUND:'Không thấy nhân vật đã chọn trong tài khoản'});
Object.assign(errorMessages,{NOTIFY_DISABLED:'Thông báo đang tắt; lưu cấu hình bật trước khi gửi thử.',INVALID_NOTIFY_CONFIG:'Cấu hình thông báo không hợp lệ.',INVALID_NOTIFY_KIND:'Chọn Telegram hoặc Discord.',INVALID_NOTIFY_CHAT:'Chat ID không hợp lệ.',NOTIFY_CHAT_REQUIRED:'Nhập Chat ID của Telegram.',INVALID_NOTIFY_EVENTS:'Danh sách sự kiện thông báo không hợp lệ.',INVALID_NOTIFY_SECRET:'Token Telegram hoặc URL webhook Discord không hợp lệ.',NOTIFY_QUEUE_FULL:'Hàng đợi thông báo đang đầy.',NOTIFY_SEND_FAILED:'Chưa gửi được thông báo; kiểm tra secret và kết nối.',SELF_HOME_UNKNOWN:'Quạt đã sống lại nhưng chưa có điểm chờ đã lưu. Chọn điểm chờ và bắt đầu lại ô khi nhân vật còn sống.',SELF_REVIVE_BUFFER_ONLY:'“Quạt chết thì tự về làng rồi quay lại điểm chờ” (tab Nhóm / Buff → Quạt tự hồi sinh) chỉ dành cho Quạt buff.',SELF_DEAD:'Quạt đã chết · đang chờ hồi sinh.',SELF_RETURNING:'Quạt đang quay lại điểm chờ sau hồi sinh.',REVIVE_TIMEOUT:'Chờ hồi sinh quá hạn; đã yêu cầu về làng.',REVIVE_FAILED:'Đã yêu cầu về làng nhưng sau 60 giây vẫn chưa hồi sinh.',NOT_DEAD:'Nhân vật còn sống; không gửi yêu cầu về làng.',TRAVEL_IN_PROGRESS:'Nhân vật đang chuyển map; chờ rồi thử lại.',DEATH_LIMIT:'Đã đạt giới hạn chết trong một giờ. Bắt đầu lại ô hoặc chọn Thông báo / tiếp tục để bỏ dừng đánh quái.',BAG_FULL:'Hành trang đầy hoặc còn ít ô trống.',INVALID_EVENT_SINCE:'Mốc thời gian nhật ký không hợp lệ.',INVALID_EVENT_CODE:'Mã sự kiện không hợp lệ.',INVALID_EVENT_DETAIL:'Chi tiết sự kiện không hợp lệ.',INVALID_TIME_ZONE:'Múi giờ không hợp lệ; dùng ID IANA, ví dụ Asia/Ho_Chi_Minh.',WAITING_MAINTENANCE:'Server bảo trì · tự thử lại mỗi 5 phút',WAITING_SERVER:'Không kết nối được server (có thể đang bảo trì) · tự thử lại mỗi 5 phút, tối đa 8 giờ',SERVER_UNREACHABLE_TOO_LONG:'Không kết nối được server quá 8 giờ; ô đã dừng.',MAINTENANCE:'Server đang bảo trì',MAINTENANCE_TOO_LONG:'Server bảo trì quá 8 giờ; ô đã dừng.'});
function countdown(ms){const t=Math.max(0,Math.ceil(ms/1000)),h=Math.floor(t/3600),m=Math.floor(t%3600/60),sec=String(t%60).padStart(2,'0');return h?h+':'+String(m).padStart(2,'0')+':'+sec:m+':'+sec;}
function pointsPausedLine(s){const p=s.snapshot?.pointsPaused;return Array.isArray(p)&&p.length?p.map(c=>errorMessages[c]||c).join(' · '):'';}
function retryLine(s){if(s.reason==='RESTING')return restLabel(s);if(s.state!=='RECONNECTING'||!s.nextRetry)return '';const at=new Date(s.nextRetry).toLocaleTimeString('vi-VN');return typeof s.retryInMs==='number'?'Thử lại sau '+countdown(s.retryInMs)+' (lúc '+at+')':'Thử lại lúc '+at;}
function activity(s){if(s.reason==='RESTING')return restLabel(s);if(s.reason==='ITEM_ACTION_PENDING'||s.reason==='WAITING_SCHOOL_SELECTION'||s.reason==='BUYING_SUPPLIES'||s.reason==='POTION_LOW')return errorMessages[s.reason];if(s.reason==='PROGRESSION_TRAVELLING')return errorMessages.PROGRESSION_TRAVELLING;if(s.reason?.startsWith('MAIN_QUEST_'))return 'Nhiệm vụ đầu game: '+(s.mainQuest?.phase==='QUESTING'?'đang chạy':'đang quay lại map lên cấp');if(s.state!=='ERROR'&&!s.error&&s.role==='BUFFER'&&['SELF_DEAD','SELF_RETURNING'].includes(s.snapshot?.buffReason))return errorMessages[s.snapshot.buffReason];if(s.reason==='DEATH_LIMIT')return errorMessages.DEATH_LIMIT;if(s.reason==='BAG_FULL')return errorMessages.BAG_FULL;if(s.reason==='WAITING_MAINTENANCE')return errorMessages.WAITING_MAINTENANCE;if(s.reason==='WAITING_SERVER')return errorMessages.WAITING_SERVER+(s.error?' · lỗi gần nhất: '+(errorMessages[s.error]||s.error):'')+(s.loginMessage?' · Game báo: “'+s.loginMessage+'”':'');if(s.error)return (errorMessages[s.error]||s.error)+(s.loginMessage?' · Game báo: “'+s.loginMessage+'”':'');if(s.appControl&&s.state==='RUNNING')return 'Điều khiển từ app · farm/buff website tạm ngưng';if(['RECOVERING_MP','BUFF_WATCHDOG_DISABLED'].includes(s.reason))return activityLabels[s.reason]||s.reason;const follow=s.snapshot.followReason;if(s.state==='RUNNING'&&s.role==='BUFFER'&&follow&&follow!=='DISABLED')return activityLabels[follow]||activityLabels[s.reason]||s.reason;if(s.reason?.startsWith('DAILY_')&&!activityLabels[s.reason])return 'Nhiệm vụ hằng ngày: '+dailyResult(s.reason.slice(6))+' · đang bật lại đánh quái';if(s.reason?.startsWith('TA_THU_')&&!activityLabels[s.reason])return 'Tà Thú: '+taThuResult(s.reason.slice(7))+' · đang bật lại đánh quái';return activityLabels[s.reason]||s.reason;}
const networkLabel=n=>n==='shared'?'Chung IP':n==='auto'?'Tự gán proxy':n;
const uptime=sec=>{const m=Math.floor((sec||0)/60);return m<60?m+' phút':Math.floor(m/60)+' giờ '+(m%60)+' phút';};
function needsAttention(s){return s.state==='ERROR'||!!s.error||!!s.bagFull||!!s.grindStopped||!!s.schoolWaiting||s.reason==='POTION_LOW'||s.reason==='DEATH_LIMIT';}
function hpMpBar(label,cls,val,max){
 const wrap=el('div',undefined,'bar-item'),head=el('div',undefined,'bar-head'),pct=max>0?Math.max(0,Math.min(100,Math.round(val*100/max))):0;
 head.append(el('span',label),el('b',max>0?fmt(val)+'/'+fmt(max):'—'));
 const track=el('div',undefined,'bar-track'),fill=el('div',undefined,'bar-fill '+cls);
 if(fill.style)fill.style.width=pct+'%';
 track.append(fill);wrap.append(head,track);return wrap;
}
function slotCard(s){
 const snap=s.snapshot||{},card=el('article',undefined,'card'),top=el('div',undefined,'card-top'+(s.state==='ERROR'?' error':s.role==='BUFFER'?' buffer':'')),row=el('div',undefined,'row');
 row.append(el('span','Ô '+s.id,'muted'),el('span',labels[s.state]||s.state,'badge'+(s.state==='RUNNING'?' running':s.state==='ERROR'?' error':needsAttention(s)?' warn':'')));
 const ident=el('div',undefined,'card-ident'),name=el('strong',snap.characterName||'Ô '+s.id);name.title=name.textContent;
 ident.append(imgEl(slotAvatar(s),schoolName(snap.school)||'NSO','slot-avatar'+(s.role==='BUFFER'?' buffer':'')),name);
 top.append(row,ident);
 const body=el('div',undefined,'card-body'),meta=el('div',undefined,'card-meta');
 meta.append(el('span',s.role==='BUFFER'?'Quạt buff':'Đánh quái','chip'+(s.role==='BUFFER'?' buffer':'')));
 if(snap.school>=1&&snap.school<=6)meta.append(el('span',schoolName(snap.school),'chip school'));
 meta.append(el('span',s.server,'chip'),el('span',networkLabel(s.effectiveGroup||s.network),'chip'));
 if(snap.maxHp>0||snap.maxMp>0){
  const bars=el('div',undefined,'bars');
  bars.append(hpMpBar('HP','hp',snap.hp||0,snap.maxHp||0),hpMpBar('MP','mp',snap.mp||0,snap.maxMp||0));
  body.append(meta,bars);
 }else body.append(meta);
 const m=el('div',undefined,'metrics');
 for(const [k,v] of [['Cấp',snap.level??'—'],['Map / khu',snap.map===undefined?'—':mapLabel(s.server,snap.map)+' / '+snap.zone],['Thời gian treo',uptime(s.uptimeSeconds)],['HP / MP',snap.hp===undefined?'—':snap.hp+' / '+snap.mp],['Yên',snap.yen===undefined?'—':fmt(snap.yen)],['Kinh nghiệm',snap.exp===undefined?'—':fmt(snap.exp)],['EXP / giờ',rate(s,'expPerHour')],['Yên / giờ',rate(s,'yenPerHour')]]){const cell=el('div');cell.append(el('span',k),el('b',String(v)));m.append(cell);}
 const noteText=activity(s)||(s.resumable?'Đang chạy trước khi daemon tắt · bấm “Chạy lại” hoặc Bắt đầu':s.desired?'Đang chờ trạng thái…':'Chưa chạy · mở Cài đặt rồi bấm Bắt đầu');
 const note=el('p',noteText,'status-note'+(s.error||s.state==='ERROR'?' error':s.state==='RUNNING'&&!needsAttention(s)?' ok':''));note.title=note.textContent;
 const line=(...parts)=>{const p=el('p');p.append(...parts);p.title=p.textContent;return p;},box=el('div',undefined,'info-box'+(s.role==='BUFFER'?' buffer':''));
 const party=line('Nhóm: '+((snap.partyMembers||[]).join(', ')||'chưa có'));
 if(s.role==='BUFFER'){
  if(snap.lastSeenTarget){const t=snap.lastSeenTarget;box.append(line('Lần cuối thấy '+t.name+' · Map '+mapLabel(s.server,t.map)+' · Khu '+t.zone+' · '+Math.max(0,Math.floor((Date.now()-t.at)/1000))+' giây trước'));}
  if(snap.followReason==='FOLLOW_GAVE_UP')box.append(line('Hết lượt dò khu trong giờ, về điểm chờ.'));
  const target=snap.sharedTargetSlot?line('Đang tới ',el('b','Ô '+snap.sharedTargetSlot),' · Map '+(snap.sharedTargetMap===undefined?'—':mapLabel(s.server,snap.sharedTargetMap))+' · Khu '+(snap.sharedTargetZone??'—')):line('Đang chờ mục tiêu cần buff');
  box.append(target,line('Còn ',el('b',String(snap.remainingTargets??0)),' mục tiêu · Buff: '+(snap.buffCastsSent??0)+' · Hồi sinh: '+(snap.reviveCastsSent??0)),
   line('Lịch buff: '+(snap.buffTiming==='SERVER_EFFECTS'?'theo hiệu ứng server ('+Object.keys(snap.buffEffectBindings||{}).length+' skill đã nhận diện)':'ước tính theo lần gửi skill')),party);
 }else{
  const fans=slots.filter(b=>b.role==='BUFFER'&&(b.snapshot?.sharedTargets||[]).some(t=>t.sourceSlot===s.id));
  box.append(line('Kết nối liên tục '+uptime(s.connectedSeconds)+' · kết nối lại '+(s.reconnects??0)+' lần'+(s.rates?.levelsPerHour?' · '+s.rates.levelsPerHour+' cấp/giờ':'')));
  box.append(fans.length?line('Quạt phục vụ: ',el('b',fans.map(b=>'Ô '+b.id+(b.snapshot.characterName?' · '+b.snapshot.characterName:'')).join(', '))):line('Chưa có Quạt phục vụ'),party,
   line('Toạ độ: '+(snap.selfX===undefined?'—':snap.selfX+', '+snap.selfY)),
   line('Hiệu ứng đang có: '+((snap.effects||[]).filter(e=>e.remaining>0).map(e=>'#'+e.template+' còn '+e.remaining+'s').join(', ')||'không')),line(dailyLine(s)),line(taThuLine(s)));
 }
 if(s.mainQuest?.phase&&s.mainQuest.phase!=='IDLE')box.append(line('Nhiệm vụ đầu game: '+activity(s)));
 else if(s.mainQuestDone&&s.mainQuest?.result)box.append(line('Nhiệm vụ đầu game: '+(s.mainQuest.result==='LEVEL_REACHED'?'Đã tới cấp đặt trước':dailyResult(s.mainQuest.result))));
 if(snap.hpPotions!==undefined)box.append(line('Bình HP: '+snap.hpPotions+' · Bình MP: '+snap.mpPotions));
 if(snap.automation?.status&&snap.automation.status!=='IDLE')box.append(line('Vật phẩm: '+(actionReasons[snap.automation.status]||snap.automation.status)));
 if(s.deathsLastHour!==undefined)box.append(line('Chết trong giờ qua: '+s.deathsLastHour));
 if(snap.bagSize!==undefined){const bag=line('Hành trang: '+snap.bagFree+'/'+snap.bagSize+' ô trống');if(s.bagFull)bag.className='error';box.append(bag);}
 if(s.reason!=='RESTING'&&retryLine(s))box.append(line(retryLine(s)));
 if(pointsPausedLine(s))box.append(line(pointsPausedLine(s)));
 body.append(m,note,box);
 const actions=el('div',undefined,'card-actions');
 if(s.schoolWaiting&&!viewer){const select=el('select');for(let id=1;id<=6;id++){const o=el('option',(s.snapshot?.schools||[]).find(c=>c.id===id)?.name||schoolLabel(id));o.value=String(id);select.append(o);}select.value='1';const choose=el('button','Chọn phái');choose.onclick=()=>busy(choose,'Đang chọn…',async()=>{try{await api('slots/'+s.id+'/school','POST',{school:Number(select.value)});slots=await api('slots');render();}catch(e){report(e);}});actions.append(select,choose);}
 if(!viewer){const run=!!s.desired,q=el('button',run?'Dừng':'Bắt đầu',run?'secondary':'');q.onclick=()=>busy(q,run?'Đang dừng…':'Đang bật…',()=>quickSlotAction(s.id,!run).catch(e=>report(e)));actions.append(q);}
 for(const [label,game] of viewer?[['Xem game',true]]:[['Cài đặt',false],['Xem game',true]]){const key=s.id+':'+game,b=el('button',label,'secondary');b.disabled=!!opening;if(opening===key){b.classList.add('busy');b.setAttribute('aria-busy','true');b.textContent='Đang mở…';}b.onclick=()=>openFrom(b,'Đang mở…',key,()=>openSlot(s.id,game));actions.append(b);}
 if(!viewer){const playLink=el('a','Chơi trên web','btn secondary');playLink.href='/play.html#slot='+s.id;playLink.target='_blank';playLink.rel='noopener';actions.append(playLink);}
 if(!viewer&&s.role!=='BUFFER'&&s.state==='RUNNING'&&!s.appControl){const active=s.daily?.phase&&s.daily.phase!=='IDLE',b=el('button',active?'Dừng NV ngày':'Làm NV ngày','secondary');b.title=active?'Dừng nhiệm vụ, về map up rồi đánh quái tiếp':'Làm nhiệm vụ hằng ngày bây giờ, xong tự về map up';b.onclick=()=>busy(b,active?'Đang dừng…':'Đang gửi…',()=>dailyAction(s.id,active?'stop':'start').catch(e=>report(e)));actions.append(b);}
 if(!viewer&&s.role!=='BUFFER'&&s.state==='RUNNING'&&!s.appControl){const active=s.taThu?.phase&&s.taThu.phase!=='IDLE',other=s.daily?.phase&&s.daily.phase!=='IDLE',b=el('button',active?'Dừng Tà Thú':'Làm Tà Thú','secondary');b.disabled=!active&&other;b.title=active?'Dừng Tà Thú, về map up rồi đánh quái tiếp':other?'Đang làm nhiệm vụ hằng ngày':'Nhận và truy bắt Tà Thú tới khi hết lượt, xong tự về map up';b.onclick=()=>busy(b,active?'Đang dừng…':'Đang gửi…',()=>taThuAction(s.id,active?'stop':'start').catch(e=>report(e)));actions.append(b);}
 if(!viewer&&s.role==='GRINDER'&&s.state==='RUNNING'&&!s.appControl){
  const running=k=>s[k]?.phase&&s[k].phase!=='IDLE';
  for(const [key,label] of [['cave','hang động'],['reputation','Danh vọng']]){
   const active=running(key),b=el('button',active?'Dừng '+label:(key==='cave'?'Đi hang động':'Làm Danh vọng'),'secondary');
   b.disabled=!active&&['mainQuest','daily','taThu','cave','reputation','rest'].some(running);
   b.onclick=()=>busy(b,'Đang xử lý…',async()=>{try{await api('slots/'+s.id+'/'+key,'POST',{action:active?'stop':'start'});slots=await api('slots');render();}catch(e){report(e);}});
   actions.append(b);
   if(key==='reputation'&&s.snapshot?.reputation?.completed!=null){
    for(const q of s.snapshot.questObjectives||[]){
     const kind=({3:'Quái thường',4:'Tinh anh',5:'Thủ lĩnh',6:'Hộ tống'})[q.code];
     if(kind)body.append(line('Danh vọng · '+kind+' · '+q.progress+'/'+q.target+(q.code===6?'':' · Map '+q.map+' · Quái '+q.mob)));
    }
    const r=s.snapshot.reputation;body.append(line('Đã trả '+r.completed+' · Bỏ '+r.skipped+' · Đã dùng '+r.spentYen+' Yên'));
   }
   if(active||s[key]?.result)body.append(line(label+' · '+(active?s.snapshot?.[key]?.phase||s[key].phase:dayResults[s[key].result]||s[key].result)));
  }
  if(running('rest'))body.append(line('Đang nghỉ ở làng'));
 }
 if(!viewer&&s.grindStopped&&!s.appControl){const b=el('button','Bắt đầu lại','secondary');b.title='Dừng và khởi động lại ô để xoá giới hạn chết đang giữ';b.onclick=()=>busy(b,'Đang bắt đầu lại…',()=>restartStoppedGrind(s.id).catch(e=>report(e)));actions.append(b);}
 body.append(actions);card.append(top,body);return card;
}
/* A rate needs at least 2 minutes of in-game samples; until then show how long has been counted. */
const fmt=n=>Number(n).toLocaleString('vi-VN');
function rate(s,key){const r=s.rates||{};if(r[key]!==undefined)return fmt(r[key]);return s.desired&&r.windowSeconds?'đo '+Math.floor(r.windowSeconds/60)+'/2 phút':'—';}
function renderSummary(list){
 const box=$('summary');if(!box?.replaceChildren)return;
 box.replaceChildren();
 if(!list.length)return;
 const running=list.filter(s=>s.state==='RUNNING'||s.desired).length;
 const warn=list.filter(needsAttention).length;
 const exp=list.reduce((sum,s)=>sum+(Number(s.rates?.expPerHour)||0),0);
 const yen=list.reduce((sum,s)=>sum+(Number(s.rates?.yenPerHour)||0),0);
 const tile=(label,value,cls,onClick)=>{
  const k=el(onClick?'button':'div',undefined,'kpi'+(cls?' '+cls:''));
  if(onClick){k.type='button';k.onclick=onClick;}
  k.append(el('span',label),el('strong',value));box.append(k);
 };
 tile('Đang hoạt động',running+' / '+list.length+' ô','running');
 tile('Cần chú ý (bấm lọc)',String(warn),'warn'+(attentionOnly?' active':''),()=>{attentionOnly=!attentionOnly;render();});
 tile('Tổng EXP / giờ',exp>0?fmt(exp):'—');
 tile('Tổng Yên / giờ',yen>0?fmt(yen):'—');
}
function emptyView(){const box=el('div',undefined,'empty');box.append(imgEl('/assets/empty-slots.png','Chưa có ô treo','empty-art'),el('p',viewer?'Chưa có ô phù hợp trong nhóm này.':'Chưa có ô phù hợp trong nhóm này. Chọn “+ Thêm ô” để cấu hình.'));return box;}
const selectedSlots=new Set();
let sortKey='Ô',sortDir=1,browserEnabled=false;
try{browserEnabled=globalThis.localStorage?.getItem('nso.farm.notify')==='1';}catch{}
function sharedWarning(list,limit=daemonTime.sharedWarningThreshold??3){
 const counts=new Map();
 for(const s of list)if(s.network==='shared')counts.set(s.server,(counts.get(s.server)||0)+1);
 const high=[...counts].filter(([,n])=>n>limit).map(([name,n])=>name+' ('+n+' ô)');
 return high.length?'Nhiều ô dùng chung IP trên '+high.join(', ')+'. Ngưỡng cảnh báo là '+limit+' ô.':'';
}
function restLabel(s){
 return 'Đang nghỉ tới '+new Date(s.restUntil).toLocaleTimeString('vi-VN',{timeZone:daemonTime.timeZone||undefined,hour:'2-digit',minute:'2-digit'});
}
function expProgress(s){
 const {levelExp:x,levelCost:max}=s.snapshot||{};
 if(!(max>0&&x>=0&&x<max))return '—';
 const rate=s.rates?.expPerHour;
 const eta=rate>0&&s.rates.windowSeconds>=600?' · ước tính '+countdown((max-x)*3600000/rate):'';
 return (100*x/max).toFixed(1)+'%'+eta;
}
function columnValue(s,key){
 const v=s.snapshot||{};
 return ({'Ô':s.id,'Nhân vật / Phái':v.characterName,'Vai trò':s.role,'Server':s.server,'Trạng thái':s.state,
 'Cấp':v.level,'% EXP':v.levelCost?v.levelExp/v.levelCost:null,'HP / MP':v.hp,
 'Map / Khu':v.map==null?null:mapLabel(s.server,v.map)+' '+v.zone,'EXP/giờ':s.rates?.expPerHour,'Yên/giờ':s.rates?.yenPerHour,
 'Túi':v.bagFree,'Chết/h':s.deathsLastHour,'Kết nối':s.connectedSeconds,'Hoạt động':activity(s)})[key];
}
function compareRows(a,b){
 const x=columnValue(a,sortKey),y=columnValue(b,sortKey);
 if(x==null||y==null)return Number(x==null)-Number(y==null);
 return sortDir*(typeof x==='number'?x-y:String(x).localeCompare(String(y),'vi',{numeric:true}));
}
function updateSelection(){
 if($('selectionTools'))$('selectionTools').hidden=viewer||role!=='admin'||viewMode!=='table';
 if($('selectedCount'))$('selectedCount').textContent='Đã chọn '+selectedSlots.size+' ô';
 for(const id of ['batchStart','batchStop','batchDaily','batchBeast','batchClear'])if($(id)&&!$(id).dataset?.busy)$(id).disabled=!selectedSlots.size;
}
async function runBatch(action,ids){
 clearError();
 const results=await api('slots/bulk','POST',{ids,action});
 slots=await api('slots');render();
 $('error').textContent=Object.entries(results).filter(([,r])=>r.error).map(([id,r])=>'Ô '+id+' · '+(errorMessages[r.error]||r.error)).join('\n');
}
for(const [id,action] of Object.entries({batchStart:'start',batchStop:'stop',batchDaily:'daily',batchBeast:'ta-thu'})){
 const button=$(id);if(button)button.onclick=()=>{
  const ids=[...selectedSlots];
  if(viewer||role!=='admin'||!ids.length||!confirm(button.textContent+' cho ô '+ids.join(', ')+'?'))return;
  return busy(button,'Đang xử lý…',()=>runBatch(action,ids).catch(e=>report(e)));
 };
}
if($('batchClear'))$('batchClear').onclick=()=>{selectedSlots.clear();render();};
function warningCode(s){
 if(s.state==='ERROR')return 'ERROR';
 if(s.reason==='DEATH_LIMIT'||s.grindStopped||s.deathLimitReached)return 'DEATH_LIMIT';
 return s.bagFull?'BAG_FULL':'';
}
function notifyLabel(){
 if($('browserNotify'))$('browserNotify').textContent=(browserEnabled?'Tắt':'Bật')+' thông báo trình duyệt';
}
if($('browserNotify'))$('browserNotify').onclick=async()=>{
 if(viewer)return;
 if(!globalThis.Notification){$('error').textContent='Trình duyệt chưa hỗ trợ thông báo.';return;}
 if(!browserEnabled&&await Notification.requestPermission()!=='granted'){$('error').textContent='Chưa cấp quyền thông báo.';return;}
 browserEnabled=!browserEnabled;notifyLabel();
 try{globalThis.localStorage?.setItem('nso.farm.notify',browserEnabled?'1':'0');}catch{}
};
function updateFromStream(next){
 for(const row of next){
  const prev=slots.find(s=>s.id===row.id),code=warningCode(row);
  if(prev&&!viewer&&browserEnabled&&globalThis.Notification?.permission==='granted'){
   const changes=[];
   if(code==='ERROR'&&prev.state!=='ERROR')changes.push('ERROR');
   if((row.deathLimitReached||row.grindStopped||row.reason==='DEATH_LIMIT')&&!(prev.deathLimitReached||prev.grindStopped||prev.reason==='DEATH_LIMIT'))changes.push('DEATH_LIMIT');
   if(row.bagFull&&!prev.bagFull)changes.push('BAG_FULL');
   for(const kind of changes){
    try{new Notification('Ô '+row.id+' · '+EVENT_INFO[kind][0],{body:errorMessages[row.error]||row.server});}catch{}
   }
  }
  if(current?.slot===row.id&&$('logs')?.hidden===false&&prev?.eventVersion!==row.eventVersion)refreshLogs(row.id);
 }
 slots=next;render();
}
function renderTable(shown){
 const wrap=$('tableWrap');if(!wrap?.replaceChildren)return;
 wrap.replaceChildren();
 if(!shown.length){wrap.append(emptyView());return;}
 const table=el('table',undefined,'slot-table'),thead=el('thead'),hr=el('tr');
 const selectable=!viewer&&role==='admin';
 const heads=['Ô','Nhân vật / Phái','Vai trò','Server','Trạng thái','Cấp','% EXP','HP / MP','Map / Khu','EXP/giờ','Yên/giờ','Túi','Chết/h','Kết nối','Hoạt động'];
 if(selectable)hr.append(el('th','Chọn'));
 for(const h of heads){
  const th=el('th'),b=el('button',h+(sortKey===h?(sortDir>0?' ↑':' ↓'):''),'sort-column');
  b.onclick=()=>{sortDir=sortKey===h?-sortDir:1;sortKey=h;render();};th.append(b);hr.append(th);
 }
 hr.append(el('th','Thao tác'));
 thead.append(hr);const tbody=el('tbody');
 for(const s of [...shown].sort(compareRows)){
  const snap=s.snapshot||{},tr=el('tr',undefined,s.state==='ERROR'?'row-error':needsAttention(s)?'row-warn':'');
  const td=(txt,cls)=>{const c=el('td',txt,cls);return c;};
  if(selectable){
   const cell=el('td'),check=el('input');check.type='checkbox';check.checked=selectedSlots.has(s.id);
   check.setAttribute?.('aria-label','Chọn ô '+s.id);check.onchange=()=>{if(check.checked)selectedSlots.add(s.id);else selectedSlots.delete(s.id);updateSelection();};
   cell.append(check);tr.append(cell);
  }
  tr.append(td('Ô '+s.id));
  const charText=(snap.characterName||'Chưa vào')+(snap.school>=1&&snap.school<=6?' · '+schoolName(snap.school):'');
  const charTd=el('td'),charWrap=el('span',undefined,'table-char');charWrap.append(imgEl(slotAvatar(s),'','table-avatar'),el('span',charText));charTd.append(charWrap);
  tr.append(charTd,td(s.role==='BUFFER'?'Quạt buff':'Đánh quái'),td(s.server));
  const badgeCell=el('td');badgeCell.append(el('span',labels[s.state]||s.state,'badge'+(s.state==='RUNNING'?' running':s.state==='ERROR'?' error':'')));tr.append(badgeCell);
  tr.append(td(String(snap.level??'—')),td(expProgress(s)));
  tr.append(td(snap.hp===undefined?'—':fmt(snap.hp)+' / '+fmt(snap.mp)));
  tr.append(td(snap.map===undefined?'—':mapLabel(s.server,snap.map)+' / '+snap.zone));
  tr.append(td(rate(s,'expPerHour')),td(rate(s,'yenPerHour')));
  tr.append(td(snap.bagSize===undefined?'—':snap.bagFree+'/'+snap.bagSize));
  tr.append(td(s.deathsLastHour===undefined?'—':String(s.deathsLastHour)));
  tr.append(td(countdown((s.connectedSeconds||0)*1000)));
  const act=td(errorMessages[s.error]||activity(s)||'—');act.title=act.textContent;tr.append(act);
  const ops=el('td'),bar=el('div',undefined,'table-actions');
  if(!viewer){const run=!!s.desired,q=el('button',run?'Dừng':'Bắt đầu',run?'secondary':'');q.onclick=()=>busy(q,'…',()=>quickSlotAction(s.id,!run).catch(e=>report(e)));bar.append(q);}
  for(const [label,game] of viewer?[['Xem game',true]]:[['Cài đặt',false],['Xem game',true]]){const key=s.id+':'+game,b=el('button',label,'secondary');b.disabled=!!opening;b.onclick=()=>openFrom(b,'…',key,()=>openSlot(s.id,game));bar.append(b);}
  if(!viewer){const playLink=el('a','Chơi trên web','btn secondary');playLink.href='/play.html#slot='+s.id;playLink.target='_blank';playLink.rel='noopener';bar.append(playLink);}
  ops.append(bar);tr.append(ops);
  const titles=selectable?['Chọn',...heads,'Thao tác']:[...heads,'Thao tác'];
  Array.from(tr.children||[]).forEach((cell,i)=>{if(cell.dataset)cell.dataset.label=titles[i];});tbody.append(tr);
 }
 table.append(thead,tbody);wrap.append(table);
}
function filteredSlots(){
 const q=stripText(searchQuery.trim());
 return slots.filter(s=>{
  if(group!=='all'&&(group==='shared'?s.network!=='shared':s.network==='shared'))return false;
  if(attentionOnly&&!needsAttention(s))return false;
  if(!q)return true;
  const hay=stripText(['o '+s.id,s.id,s.server,s.snapshot?.characterName,s.role==='BUFFER'?'quat buff':'danh quai',schoolName(s.snapshot?.school)].filter(Boolean).join(' '));
  return hay.includes(q);
 });
}
function render(){
 const warning=sharedWarning(slots);
 for(const id of ['sharedWarning','panelWarning'])if($(id)){$(id).textContent=warning;$(id).hidden=!warning;}
 for(const id of selectedSlots)if(!slots.some(s=>s.id===id))selectedSlots.delete(id);
 updateSelection();notifyLabel();
 const resume=slots.filter(s=>s.resumable).map(s=>s.id);$('resume').hidden=!resume.length;$('resume').textContent='Chạy lại '+resume.length+' ô trước đó';$('resume').title=resume.length?'Ô '+resume.join(', ')+' đang chạy khi daemon tắt. Daemon không tự chạy lại.':'';
 for(const s of slots)wantGameData(s.server,s.state==='RUNNING'||s.state==='IN_GAME');
 renderSummary(slots);
 const shown=filteredSlots();
 const cards=$('cards'),tableWrap=$('tableWrap');
 if(cards?.replaceChildren)cards.replaceChildren();
 if(tableWrap?.replaceChildren)tableWrap.replaceChildren();
 if(viewMode==='table'&&tableWrap){
  if(cards)cards.hidden=true;
  tableWrap.hidden=false;
  renderTable(shown);
 }else{
  if(cards)cards.hidden=false;
  if(tableWrap)tableWrap.hidden=true;
  for(const s of shown)cards.append(slotCard(s));
  if(!shown.length)cards.append(emptyView());
 }
 if($('viewCards')?.classList){$('viewCards').classList.toggle('selected',viewMode!=='table');$('viewTable')?.classList.toggle('selected',viewMode==='table');}
 $('proxySummary').textContent=group==='shared'?'':Object.entries(proxies).map(([id,p])=>id+': '+slots.filter(s=>s.desired&&(s.effectiveGroup||s.network)===id).length+'/'+p.maxSlots+' ô').join(' | ');
 if(current&&!panelBusy){const s=slots.find(s=>s.id===current.slot);if(appView?.control&&s?.snapshot?.observation){appView.observation=s.snapshot.observation;$('recordStatus').textContent=recordLabel(s.snapshot.observation);$('appRecord').textContent=s.snapshot.observation.enabled?'Dừng ghi nhận':'Ghi nhận';}$('start').disabled=!!s?.desired;$('stop').disabled=!s?.desired;}
}
let panelBusy=false;
/* One in-flight request per button; the label shows progress and every button in `lock` stays disabled until it settles. */
async function busy(button,label,fn,lock=[button]){
 if(!button||button.dataset.busy)return;
 const text=button.textContent,before=lock.map(b=>[b,b.disabled]);
 button.dataset.busy='1';button.classList.add('busy');button.setAttribute('aria-busy','true');button.textContent=label;for(const b of lock)if(b)b.disabled=true;
 try{return await fn();}finally{delete button.dataset.busy;button.classList.remove('busy');button.removeAttribute('aria-busy');button.textContent=text;for(const [b,d] of before)if(b)b.disabled=d;}
}
/* Cards are rebuilt on every status event, so the "opening" lock lives here instead of on the button; render() re-applies it. */
let opening=null;
function openFrom(button,label,key,fn){
 if(opening||panelBusy)return;opening=key;render();
 busy(button,label,()=>fn().catch(report)).finally(()=>{opening=null;render();});
}
/* While a panel request is in flight the form is inert, so edits cannot be made and then lost when save() replaces `current`. */
async function panelAction(button,label,fn){
 if(panelBusy||appBusy)return;panelBusy=true;clearError();$('settings').inert=true;
 try{await busy(button,label,fn,['save','start','stop','cloneSlot','delete','prepareP5','close'].map($));}catch(e){report(e,'panelError');}finally{panelBusy=false;$('settings').inert=false;render();}
}
/* A viewer token (daemon --viewer) is read-only: the daemon refuses every change; the UI hides the controls (body.viewer). */
function setViewer(on){viewer=on;selectedSlots.clear();
 for(const id of ['dashboardActions','browserNotify','cloneSlot','bulkStart','bulkStop'])if($(id))$(id).hidden=on;
 if($('profileTools'))$('profileTools').hidden=on||role!=='admin';
 updateSelection();$('notifyOpen').hidden=on;if(on)$('notify').close?.();document.body?.classList.toggle('viewer',on);}
function setRole(r,uname=''){
 serverExtras.clear();lookupRequest++;deskRequest++;catalogRequests.clear();
 for(const server of Object.keys(gameData))delete gameData[server];
 role=r||'admin';username=uname||'';
 setViewer(role==='viewer');renderDesk();
 document.body?.classList?.toggle('player',role==='player');
 if($('userBadge')){$('userBadge').hidden=!username&&role==='admin';$('userBadge').textContent=username?username+' ('+role+')':role==='viewer'?'Chỉ xem':'';}
 if($('logoutBtn'))$('logoutBtn').hidden=false;
}
function renderModAction(message,mode){
 const box=$('modAction');if(!box?.replaceChildren)return;
 box.replaceChildren();
 if(!message){box.hidden=true;return;}
 box.append(el('span',message));
 if(mode==='accounts'&&role==='admin'){
  const b=el('button','+ Thêm / Sửa tài khoản game','secondary');b.type='button';b.dataset.openAccounts='1';
  b.onclick=()=>$('accountsOpen')?.onclick?.();
  box.append(b);
 }else if(mode==='slot'){
  const b=el('button','+ Thêm ô mới','secondary');b.type='button';b.dataset.openAddSlot='1';
  b.onclick=()=>$('add')?.onclick?.();
  box.append(b);
 }
 box.hidden=false;
}
function renderMods(){
 const tbody=$('modRows');if(!tbody?.replaceChildren)return;
 tbody.replaceChildren();
 const list=mods.length?mods:[{id:'',name:'game.jar (gốc)',sha256:'',size:0,midletName:'nsotien',uploadedBy:'',uploadedAt:'',builtin:true}];
 const liveMode=daemonTime.mode!=='fake';
 if(liveMode&&!accounts.length){
  renderModAction(role==='admin'?'Chế độ Chạy thật cần ít nhất 1 tài khoản game (kèm mật khẩu) để bấm Chơi trực tiếp.':'Chưa có tài khoản game dùng chung. Liên hệ quản trị thêm tài khoản hoặc tự tạo ô mới.',role==='admin'?'accounts':'slot');
 }else if(liveMode&&accounts.length&&accounts.every(a=>a.hasPassword===false)){
  renderModAction('Các tài khoản game đã tạo chưa có mật khẩu. Bấm để bổ sung mật khẩu trước khi chơi.',role==='admin'?'accounts':'slot');
 }else renderModAction('');
 for(const m of list){
  const tr=el('tr');
  tr.append(el('td',m.name+(m.builtin?' · mặc định':'')),el('td',m.sha256?m.sha256.slice(0,12)+'…':'—'),el('td',m.builtin?'—':Math.max(1,Math.round((m.size||0)/1024))+' KB'),el('td',m.midletName||'—'),el('td',m.builtin?'Tích hợp sẵn':(m.uploadedBy||'admin')+(m.uploadedAt?' · '+m.uploadedAt.slice(0,10):'')));
  const actTd=el('td'),cell=el('div',undefined,'mod-play-cell');
  const accSel=el('select');
  if(!accounts.length){const o=el('option',liveMode?'Chưa có tài khoản — tạo ở mục Tài khoản game':'Mô phỏng / mặc định');o.value='';accSel.append(o);}
  else{
   const emptyOpt=el('option','Chọn tài khoản…');emptyOpt.value='';accSel.append(emptyOpt);
   for(const a of accounts){const o=el('option',a.label+' ('+a.server+')'+(a.hasPassword===false?' · chưa đặt mật khẩu':''));o.value=a.id;accSel.append(o);}
   accSel.value=accounts[0].id;
  }
  const playBtn=el('button','Chơi');playBtn.type='button';
  playBtn.onclick=()=>{
   if(daemonTime.mode!=='fake'&&!accSel.value){
    if($('modError'))$('modError').textContent='Chưa chọn tài khoản game. Hãy bấm nút “+ Thêm / Sửa tài khoản game” bên dưới (hoặc “Tài khoản game” trên thanh công cụ) để thêm tài khoản kèm mật khẩu, rồi chọn và bấm Chơi.';
    renderModAction('Chưa có tài khoản game được chọn để đăng nhập vào game.',role==='admin'?'accounts':'slot');
    return;
   }
   const chosen=accounts.find(a=>a.id===accSel.value);
   if(daemonTime.mode!=='fake'&&chosen&&chosen.hasPassword===false){
    if($('modError'))$('modError').textContent='Tài khoản “'+chosen.label+'” chưa lưu mật khẩu. Hãy bấm “+ Thêm / Sửa tài khoản game” bên dưới → bấm Sửa → nhập Mật khẩu rồi Lưu.';
    renderModAction('Tài khoản “'+chosen.label+'” đang thiếu mật khẩu.',role==='admin'?'accounts':'slot');
    return;
   }
   return busy(playBtn,'Đang mở…',async()=>{
    clearError();if($('modError'))$('modError').textContent='';if($('modMissing'))$('modMissing').hidden=true;
    try{
     const res=await api('play','POST',{mod:m.id||'',accountRef:accSel.value||''});
     slots=await api('slots');render();
     const banner=$('playLinkBanner');
     if(banner){
      banner.replaceChildren(el('span','Đã mở Ô '+res.slot+' với '+m.name+' · '));
      const link=el('a','Mở tab chơi Ô '+res.slot);link.href='/play.html#slot='+res.slot;link.target='_blank';link.rel='noopener';
      banner.append(link);banner.hidden=false;
     }
    }catch(e){
     if($('modError'))$('modError').textContent=e.message==='USERNAME_REQUIRED'?'Chưa có tên tài khoản game hợp lệ. Bấm “+ Thêm / Sửa tài khoản game” bên dưới để tạo/chọn tài khoản rồi thử lại.':e.message==='CREDENTIALS_REQUIRED'?'Tài khoản đã chọn chưa có mật khẩu. Bấm “+ Thêm / Sửa tài khoản game” → Sửa → nhập Mật khẩu rồi thử lại.':errorMessages[e.message]||e.message;
     else report(e);
     if(e.message==='USERNAME_REQUIRED'||e.message==='CREDENTIALS_REQUIRED')renderModAction('Thiếu thông tin tài khoản game để mở phiên chơi.',role==='admin'?'accounts':'slot');
    }
   });
  };
  cell.append(accSel,playBtn);
  if(role==='admin'&&!m.builtin){
   const delBtn=el('button','Xoá','danger');delBtn.type='button';
   delBtn.onclick=()=>{if(!confirm('Xoá mod '+m.name+'?'))return;busy(delBtn,'Đang xoá…',async()=>{try{await api('mods/'+m.id,'DELETE');mods=await api('mods');renderMods();}catch(e){if($('modError'))$('modError').textContent=errorMessages[e.message]||e.message;else report(e);}});};
   cell.append(delBtn);
  }
  actTd.append(cell);tr.append(actTd);tbody.append(tr);
 }
}
/* Sign in with a token: typed, from the daemon's login link (#token=…), or remembered from the last sign-in. The
   daemon makes a new token on every start, so a remembered one simply fails after a restart and the form shows again. */
const TOKEN_KEY='nso.farm.token';
function rememberToken(value){try{if(value)globalThis.localStorage?.setItem(TOKEN_KEY,value);else globalThis.localStorage?.removeItem(TOKEN_KEY);}catch{}}
async function signIn(value,silent=false){token=value;try{const info=await api('info');daemonTime={...info,receivedAt:Date.now()};setRole(info.role||'admin',info.username||'');unsupported=new Set(info.unsupported||[]);appCatalog=info.appEntries||[];grinderRequired=new Set(info.grinderRequired||[]);const reqs=[api('servers'),role==='player'?Promise.resolve({}):api('proxies'),api('slots')];if(role!=='viewer'){reqs.push(api('mods').catch(()=>[]),api('accounts').catch(()=>[]));}if(role==='admin'){reqs.push(api('users').catch(()=>[]));}const res=await Promise.all(reqs);[servers,proxies,slots]=res;mods=res[3]||[];accounts=res[4]||[];usersList=res[5]||[];$('token').value='';if($('modName')){$('modName').value='';$('modName').readOnly=true;}$('auth').hidden=true;$('workspace').hidden=false;$('prepareP5').hidden=info.mode==='live'||info.mode==='p5'&&!info.profileApprovalRequired;$('p5Review').hidden=$('prepareP5').hidden;$('prepareP5').parentElement.hidden=$('prepareP5').hidden;$('banner').textContent=(viewer?'CHỈ XEM · ':role==='player'?'NGƯỜI CHƠI ('+username+') · ':'')+(info.mode==='fake'?'MÔ PHỎNG OFFLINE · ':info.mode==='live'?'CHẠY THẬT · ':info.mode==='p5'?'P5 · ':'OFFLINE · ')+info.message+(viewer?' Bạn chỉ xem được trạng thái, tiến độ và màn hình game.':' Ô mới được cài sẵn thông số Cày chay tối ưu theo phái.');render();renderMods();events();rememberToken(token);return true;}catch(err){token='';setRole('admin','');rememberToken('');if(!silent)report(err);return false;}}
$('login').onsubmit=e=>{e.preventDefault();clearError();busy(e.submitter||$('login').querySelector('button'),'Đang kết nối…',()=>signIn($('token').value.trim()));};
if($('userLogin'))$('userLogin').onsubmit=e=>{e.preventDefault();clearError();const u=$('loginUser').value.trim(),p=$('loginPass').value;busy(e.submitter||$('userLogin').querySelector('button'),'Đang đăng nhập…',async()=>{try{const r=await fetch('/api/login',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({username:u,password:p,browser:true,remember:!!$('rememberLogin')?.checked})});const data=await r.json().catch(()=>({}));if(!r.ok)throw Error(data.error||('HTTP '+r.status));$('loginPass').value='';await signIn(data.browser?'cookie':data.token,false);}catch(err){report(err);}});};
if($('logoutBtn'))$('logoutBtn').onclick=async()=>{try{if(token==='cookie'||role!=='viewer')await api('logout','POST',{});}catch(e){if(token==='cookie'&&e.message!=='UNAUTHORIZED'){report(e);return;}}streamController?.abort();token='';rememberToken('');setRole('admin','');if($('logoutBtn'))$('logoutBtn').hidden=true;if($('userBadge'))$('userBadge').hidden=true;$('workspace').hidden=true;$('auth').hidden=false;$('connection').textContent='Chưa kết nối';$('connection').className='badge';};
/* The token rides in the URL fragment, which the browser never sends to the daemon; it is removed from the address bar at once. */
function autoSignIn(){
 const loc=globalThis.location,m=/^#token=([0-9a-f]{64})$/i.exec(loc?.hash||'');let value='';
 if(m){value=m[1];try{globalThis.history?.replaceState(null,'',loc.pathname+loc.search);}catch{}}
 else{try{value=globalThis.localStorage?.getItem(TOKEN_KEY)||'';}catch{}}
 if(value!=='cookie'&&!/^[0-9a-f]{64}$/i.test(value))return null;
 return signIn(value,!m); // a stale remembered token falls back to the form quietly; a stale link says why
}
async function events(){streamController?.abort();streamController=new AbortController();while(!streamController.signal.aborted){try{const r=await fetch('/api/events',{headers:{Authorization:authHeader()},signal:streamController.signal});if(r.status===401&&token==='cookie'){rememberToken('');globalThis.location.reload();return;}if(!r.ok)throw Error('SSE '+r.status);$('connection').textContent='Daemon đã kết nối';$('connection').className='badge running';const reader=r.body.getReader(),decoder=new TextDecoder();let text='';while(true){const chunk=await reader.read();if(chunk.done)throw Error('Daemon offline');text+=decoder.decode(chunk.value,{stream:true});let end;while((end=text.indexOf('\n\n'))>=0){const event=text.slice(0,end);text=text.slice(end+2);const data=event.split('\n').find(l=>l.startsWith('data: '));if(data){updateFromStream(JSON.parse(data.slice(6)));}}}}catch(e){$('connection').textContent='Mất kết nối · đang thử lại';$('connection').className='badge error';if(streamController.signal.aborted)return;await new Promise(r=>setTimeout(r,2000));}}}
if($('allGroups'))$('allGroups').onclick=()=>{group='all';$('allGroups').classList?.add('selected');$('shared').classList?.remove('selected');$('private').classList?.remove('selected');render();};
$('shared').onclick=()=>{$('allGroups')?.classList?.remove('selected');group='shared';$('shared').classList?.add('selected');$('private').classList?.remove('selected');render();};$('private').onclick=()=>{$('allGroups')?.classList?.remove('selected');group='private';$('private').classList?.add('selected');$('shared').classList?.remove('selected');render();};
if($('viewCards'))$('viewCards').onclick=()=>{viewMode='cards';try{globalThis.localStorage?.setItem('nso.farm.view','cards');}catch{}render();};
if($('viewTable'))$('viewTable').onclick=()=>{viewMode='table';try{globalThis.localStorage?.setItem('nso.farm.view','table');}catch{}render();};
if($('slotSearch'))$('slotSearch').oninput=e=>{searchQuery=e.target.value;render();};
$('add').onclick=()=>openFrom($('add'),'Đang tạo…','add',()=>{let n=1;while(slots.some(s=>s.id===String(n).padStart(2,'0')))n++;return openSlot(String(n).padStart(2,'0'));});
if($('bulkStart'))$('bulkStart').onclick=()=>{
 if(viewer)return;
 const targets=filteredSlots().filter(s=>!s.desired&&s.state!=='RUNNING');
 if(!targets.length){$('error').textContent='Không có ô nào đang dừng trong danh sách hiện tại.';return;}
 if(!confirm('Bắt đầu lần lượt '+targets.length+' ô ('+targets.map(s=>s.id).join(', ')+')? Mỗi ô cách nhau 3 giây để tránh dồn đăng nhập.'))return;
 busy($('bulkStart'),'Đang bật…',async()=>{if(role==='admin')return runBatch('start',targets.map(s=>s.id)).catch(e=>report(e));clearError();const failed=[];for(let i=0;i<targets.length;i++){try{await api('slots/'+targets[i].id+'/start','POST',{});}catch(e){failed.push('Ô '+targets[i].id+': '+(errorMessages[e.message]||e.message));}if(i<targets.length-1)await new Promise(r=>setTimeout(r,3000));}slots=await api('slots');render();if(failed.length)$('error').textContent=failed.join('\n');});
};
if($('bulkStop'))$('bulkStop').onclick=()=>{
 if(viewer)return;
 const targets=slots.filter(s=>role==='admin'||s.desired||s.state==='RUNNING'||s.state==='RECONNECTING');
 if(!targets.length){$('error').textContent='Không có ô nào đang chạy trong danh sách hiện tại.';return;}
 if(!confirm('Dừng tất cả '+targets.length+' ô, kể cả ô đang ẩn bởi bộ lọc ('+targets.map(s=>s.id).join(', ')+')?'))return;
 busy($('bulkStop'),'Đang dừng…',async()=>{if(role==='admin')return runBatch('stop',targets.map(s=>s.id)).catch(e=>report(e));clearError();const failed=[];for(const s of targets){try{await api('slots/'+s.id+'/stop','POST',{});}catch(e){failed.push('Ô '+s.id+': '+(errorMessages[e.message]||e.message));}}slots=await api('slots');render();if(failed.length)$('error').textContent=failed.join('\n');});
};
function field(parent,title,path,type='text',options){
 const label=el('label'),value=get(current,path);let input;
 if(options){input=el('select');for(const option of options){const [v,t]=Array.isArray(option)?option:[option,option],o=el('option',t);o.value=v;input.append(o);}input.value=value;}
 else{input=el('input');input.type=type;if(type==='checkbox'){label.classList.add('check');input.checked=value;}else input.value=Array.isArray(value)?value.join(', '):value;}
 /* Unsupported settings can only be switched off, grinder-required ones only on; a stored invalid value stays editable so it can be fixed. */
 /* Grinder-only settings behave like unsupported ones on a Fan: they can only be switched off. */
 const roleOff=GRINDER_ONLY.has(path)&&current.role==='BUFFER',off=unsupported.has(path)||roleOff,req=!off&&grinderRequired.has(path)&&current.role!=='BUFFER';
 if(type==='checkbox'){
  const phase=title.match(/^(.*) · (P\d+)$/),text=el('span',phase?phase[1]:title),tag=roleOff?'chỉ ô Đánh quái':off?'chưa hỗ trợ':req?'bắt buộc':phase?.[2];if(tag)text.append(el('span',tag,'tag'));label.append(input,text);
  if(off||req){input.disabled=off?!input.checked:input.checked;label.classList.toggle('locked',input.disabled);label.classList.toggle('invalid',!input.disabled);if(input.disabled)label.title=roleOff?'Quạt buff dùng lịch buff riêng; game tự buff sẽ chen ngang':off?'Chưa hỗ trợ khi chạy thật':'Bắt buộc với ô đánh quái';}
 }
 else{const t=el('span',title);if(off)t.append(el('span','chưa hỗ trợ','tag'));label.append(t,input);if(off){input.disabled=!input.value;input.placeholder='Chưa hỗ trợ';label.classList.toggle('locked',input.disabled);label.classList.toggle('invalid',!input.disabled);}}
 input.dataset.path=path;input.onchange=()=>{let v=type==='checkbox'?input.checked:type==='number'?Number(input.value):input.value;if(Array.isArray(value))v=input.value.split(',').map(s=>s.trim()).filter(Boolean);set(current,path,v);if(path==='role'){sanitizeForRole(current);featureTabs();}if(['account.server','role'].includes(path)||off||req)featureFields();if(['buff.farBuff','buff.farRevive'].includes(path)&&v){current.buff.returnAfterBuff=true;featureFields();}if(path==='buff.returnAfterBuff'&&!v){current.buff.farBuff=false;current.buff.farRevive=false;featureFields();}if(path.startsWith('points.potentialPlan.'))featureFields();};
 parent.append(label);return input;}
function section(parent,title,hint){const g=el('section',undefined,'group'),head=el('div',undefined,'group-head');head.append(el('h3',title));if(hint)head.append(el('p',hint,'hint'));g.append(head);parent.append(g);return g;}
const grid=(g,cls='fields')=>{const d=el('div',undefined,cls);g.append(d);return d;};
const wide=input=>{input.closest('label').classList.add('wide');return input;};
function renderPresetBox(){
 const box=$('presetBox');if(!box?.replaceChildren)return;
 box.replaceChildren();
 if(viewer||!current)return;
 const wrap=el('section',undefined,'preset-box');
 const head=el('div',undefined,'group-head');
 head.append(el('h3','Cấu hình nhanh theo phái (Cày chay tối ưu)'),el('p',slotIsNew?'Ô mới đã được cài sẵn preset Cày chay cho Kunai. Chọn đúng hệ phái nhân vật bên dưới để áp thông số chuẩn ngay, rồi nhập Tài khoản + Mật khẩu.':'Chọn hệ phái bên dưới để áp nhanh thông số hồi phục, cộng điểm, skill và lịch nhiệm vụ tối ưu cho cày chay (không ghi đè Tài khoản, Server hay Bảng map).','hint'));
 wrap.append(head);
 if(presetNotice)wrap.append(el('p',presetNotice,'notice ok'));
 const gridEl=el('div',undefined,'preset-grid');
 for(const p of CLASS_PRESETS){
  const card=el('button',undefined,'preset-card'+(p.role==='BUFFER'?' buffer':'')+(selectedPreset===p.id?' selected':''));
  card.type='button';
  card.dataset.preset=p.id;
  const headRow=el('div',undefined,'preset-card-head'),meta=el('div',undefined,'preset-card-meta');
  meta.append(el('span',p.badge,'preset-badge'),el('strong',p.name));
  headRow.append(imgEl(p.avatar,p.name,'preset-avatar'),meta);
  card.append(headRow,el('small',p.summary));
  card.onclick=()=>{
   selectedPreset=p.id;
   if(slotIsNew){
    const snap=slots.find(s=>s.id===current.slot)?.snapshot;
    applyClassPreset(current,p.id,{level:snap?.level,foodOverride:presetFoodOverride});
    presetNotice='Đã cài sẵn cấu hình Cày chay tối ưu cho '+p.name+'.';
    accountFields();featureTabs();featureFields();
   }
   renderPresetBox();
  };
  gridEl.append(card);
 }
 wrap.append(gridEl);
 const active=presetById(selectedPreset),tips=el('div',undefined,'preset-tips');
 tips.append(el('strong',active.name+' — '+active.summary));
 for(const t of active.tips)tips.append(el('p','• '+t));
 wrap.append(tips);
 const actions=el('div',undefined,'preset-actions');
 const foodLbl=el('label','Cấp thức ăn khi áp preset'),foodSel=el('select');
 foodSel.append(el('option','Tự động theo cấp (mặc định cấp 30)'));foodSel.children[0].value='AUTO';
 for(const l of BUYABLE_FOOD_LEVELS){const o=el('option',foodLabel(current.account?.server,l));o.value=String(l);foodSel.append(o);}
 foodSel.value=String(presetFoodOverride);foodSel.onchange=()=>{presetFoodOverride=foodSel.value;};
 foodLbl.append(foodSel);
 const applyBtn=el('button','Áp cấu hình tối ưu cho phái này','secondary');
 applyBtn.type='button';applyBtn.dataset.applyPreset='1';
 applyBtn.onclick=()=>{
  const snap=slots.find(s=>s.id===current.slot)?.snapshot;
  applyClassPreset(current,selectedPreset,{level:snap?.level,foodOverride:presetFoodOverride});
  presetNotice='Đã áp cấu hình Cày chay cho '+active.name+'. Kiểm tra lại rồi bấm Lưu.';
  accountFields();featureTabs();featureFields();renderPresetBox();
 };
 actions.append(foodLbl,applyBtn);wrap.append(actions);
 box.append(wrap);
}
const templateSections={support:'Hỗ trợ',combat:'Đánh quái',loot:'Nhặt đồ',buff:'Buff',daily:'NV ngày',taThu:'Tà Thú',limits:'Giờ nghỉ',schedule:'Lịch',cave:'Hang động',reputation:'Danh vọng',equip:'Trang bị',inventory:'Hành trang',forge:'Đập đồ',progression:'Lên cấp',points:'Cộng điểm'};
const templateChecks=new Map();
let savedTemplates={};
function portableProfile(profile){
 const result={};
 for(const key of Object.keys(templateSections)){
  const section=profile?.[key];if(!section||typeof section!=='object'||Array.isArray(section))continue;
  result[key]=JSON.parse(JSON.stringify(section));
 }
 if(result.buff)for(const key of ['targetName','targetSlot','targetSlots','perTarget'])delete result.buff[key];
 return result;
}
function mergeTemplate(profile,source,keys){
 const clean=portableProfile(source),result={...profile};
 let count=0;
 for(const key of keys)if(Object.hasOwn(clean,key)){
  result[key]={...result[key],...clean[key]};count++;
 }
 if(!count)throw Error('Chọn ít nhất một nhóm có trong mẫu.');
 return result;
}
async function applyTemplate(data){
 if(viewer||role!=='admin'||!current)return;
 const keys=[...templateChecks].filter(([key,c])=>c.checked&&data?.[key]).map(([key])=>key);
 const previous=current,merged=mergeTemplate(current,data,keys);
 const validated=await api('templates/preview','POST',merged);
 if(previous!==current)return;
 current=mergeTemplate(current,validated,keys);
 featureTabs();featureFields();renderLimits();
 $('templateStatus').textContent='Đã điền các nhóm đã chọn. Kiểm tra và bấm Lưu để áp dụng.';
}
if($('templateGroups')?.append){
 for(const [key,name] of Object.entries(templateSections)){
  const check=el('input'),label=el('label',undefined,'check');check.type='checkbox';
  check.checked=['support','combat','loot'].includes(key);templateChecks.set(key,check);
  label.append(check,el('span',name));$('templateGroups').append(label);
 }
}
async function loadTemplates(){
 if(viewer||role!=='admin')return;
 savedTemplates=await api('templates');const select=$('templateChoice');select.replaceChildren();
 for(const key of Object.keys(savedTemplates)){const option=el('option',key);option.value=key;select.append(option);}
 $('templateStatus').textContent=Object.keys(savedTemplates).length+' mẫu đã lưu.';
}
if($('templateList'))$('templateList').onclick=()=>loadTemplates().catch(e=>report(e,'panelError'));
if($('templateSave'))$('templateSave').onclick=async()=>{
 if(!current||viewer||role!=='admin')return;
 if(slotIsNew){$('panelError').textContent='Lưu ô trước khi tạo mẫu.';return;}
 const slot=current.slot,name=prompt('Tên mẫu từ cấu hình đã lưu của ô '+slot)?.trim();if(!name)return;
 try{
  await loadTemplates();
  if(Object.hasOwn(savedTemplates,name)&&!confirm('Ghi đè mẫu '+name+'?'))return;
  await api('templates','POST',{slot,name});await loadTemplates();$('templateChoice').value=name;
 }catch(e){report(e,'panelError');}
};
if($('templateApply'))$('templateApply').onclick=async()=>{
 try{await applyTemplate(savedTemplates[$('templateChoice').value]);}catch(e){report(e,'panelError');}
};
if($('exportProfile'))$('exportProfile').onclick=()=>{
 if(!current||viewer||role!=='admin')return;
 const link=el('a');link.download='cau-hinh-'+current.slot+'.json';
 link.href=URL.createObjectURL(new Blob([JSON.stringify(portableProfile(current),null,2)],{type:'application/json'}));
 link.click();setTimeout(()=>URL.revokeObjectURL(link.href),1000);
};
if($('importProfile'))$('importProfile').onchange=async e=>{
 const file=e.target.files[0],original=current;e.target.value='';if(!file||viewer||role!=='admin')return;
 try{
  if(file.size>65536)throw Error('Tệp cấu hình vượt quá 64 KiB.');
  const parsed=JSON.parse(await file.text());if(original===current)await applyTemplate(parsed);
 }catch(error){report(error instanceof SyntaxError?Error('Tệp JSON không hợp lệ.'):error,'panelError');}
};
function renderLimits(){
 const parent=$('limitFields');if(!parent?.replaceChildren)return;
 parent.replaceChildren();
 const limits=current.limits??={maxHoursPerDay:0,jitterMinutes:0,restWindows:[]};
 const block=section(parent,'Giờ nghỉ tài khoản','Tự thoát game và đăng nhập lại khi hết giờ nghỉ. Giờ theo '+(daemonTime.timeZone||'máy chạy daemon')+'.');
 const fields=grid(block);
 field(fields,'Số giờ tối đa mỗi ngày (0 là không giới hạn)','limits.maxHoursPerDay','number');
 field(fields,'Độ lệch mỗi ngày (0–30 phút)','limits.jitterMinutes','number');
 const windows=limits.restWindows;
 for(const [i,row] of windows.entries()){
  const line=grid(block,'inline-actions');
  for(const [key,title] of [['from','Từ'],['to','Đến']]){
   const label=el('label',title),input=el('input');input.type='time';input.value=row[key];input.onchange=()=>{row[key]=input.value;};label.append(input);line.append(label);
  }
  const remove=el('button','Bỏ khoảng nghỉ','secondary');remove.type='button';remove.onclick=()=>{windows.splice(i,1);renderLimits();};line.append(remove);
 }
 const add=el('button','Thêm khoảng nghỉ','secondary');add.type='button';add.disabled=windows.length>=24;
 add.onclick=()=>{windows.push({from:'23:00',to:'06:00'});renderLimits();};block.append(add);
}
function accountFields(){
 const a=$('account');if(!a?.replaceChildren)return;
 current.game??={mod:''};
 current.account.accountRef??='';
 a.replaceChildren();const g=grid(section(a,'Tài khoản & mạng','Chọn bản mod, chọn tài khoản game có sẵn hoặc nhập riêng cho ô này (mật khẩu lưu riêng trong kho bảo mật Keychain/AES, không nằm trong JSON).'));
 field(g,'Vai trò','role','text',[['GRINDER','Đánh quái'],['BUFFER','Quạt buff']]);
 const modOpts=(mods.length?mods:[{id:'',name:'game.jar (gốc)'}]).map(m=>[m.id,m.name]);
 if(current.game.mod&&!modOpts.some(([id])=>id===current.game.mod))modOpts.push([current.game.mod,'Mod '+current.game.mod.slice(0,12)+'…']);
 field(g,'Bản mod','game.mod','text',modOpts);
 const accOpts=[['','Nhập riêng cho ô này'],...accounts.map(ac=>[ac.id,ac.label+' ('+ac.server+')'])];
 if(current.account.accountRef&&!accOpts.some(([id])=>id===current.account.accountRef))accOpts.push([current.account.accountRef,current.account.accountRef]);
 const accSel=field(g,'Tài khoản game có sẵn','account.accountRef','text',accOpts);
 const locked=!!current.account.accountRef;
 accSel.onchange=()=>{
  const v=accSel.value;
  current.account.accountRef=v;
  if(v){
   const ac=accounts.find(x=>x.id===v);
   current.account.passwordRef='keychain:nso/account-'+v;
   if(ac){
    current.account.server=ac.server;
    if(ac.username!==undefined)current.account.username=ac.username;
    if(ac.characterName!==undefined)current.account.characterName=ac.characterName;
   }
  }else{
   current.account.passwordRef='keychain:nso/slot-'+current.slot;
  }
  accountFields();featureFields();
 };
 const srvSel=field(g,'Server','account.server','text',servers.map(s=>[s.name,s.name+(s.verified?'':' · chưa xác minh')]));
 const userIn=field(g,'Tài khoản','account.username');userIn.placeholder='Tên đăng nhập hoặc SĐT/Email tài khoản game';
 const charIn=field(g,'Tên nhân vật','account.characterName');charIn.placeholder='Bắt buộc nếu tài khoản có nhiều nhân vật';
 const label=el('label','Mật khẩu'),password=el('input');password.id='password';password.type='password';password.autocomplete='new-password';password.placeholder=locked?'Dùng mật khẩu của tài khoản đã chọn':'Để trống để giữ nguyên';label.append(password);g.append(label);
 srvSel.disabled=locked;userIn.disabled=locked;charIn.disabled=locked;password.disabled=locked;
 const netOpts=role==='player'?[['shared','Chung IP']]:[['shared','Chung IP'],['auto','Tự gán proxy còn chỗ'],...Object.keys(proxies)];
 current.network.failover??='NONE';
 const groupInput=field(g,'Nhóm mạng','network.group','text',netOpts);
 const backup=field(g,'Khi proxy mất kết nối','network.failover','text',[['NONE','Dừng ô'],['NEXT_PROXY','Đổi proxy còn chỗ (tối đa 3 lần/ngày)']]);
 const changed=groupInput.onchange;
 const sync=()=>{backup.disabled=groupInput.value==='shared';if(backup.disabled)backup.value=current.network.failover='NONE';};
 groupInput.onchange=e=>{changed(e);sync();};sync();
 renderLimits();
}
async function openSlot(id,game=false,historyOnly=false){clearError();if(viewer)game=true;$('p5Review').textContent='';
 slotIsNew=!viewer&&!slots.some(s=>s.id===id);
 current=await api('slots/'+id+'/profile');
 const snap=slots.find(s=>s.id===id)?.snapshot;
 if(slotIsNew){
  selectedPreset='kunai';
  presetFoodOverride='AUTO';
  applyClassPreset(current,selectedPreset,{level:snap?.level,foodOverride:'30'});
  presetNotice='Ô mới được cài sẵn cấu hình Cày chay cho Kunai. Chọn đúng phái ở trên, nhập Tài khoản + Mật khẩu rồi bấm Lưu → Bắt đầu.';
 }else{
  selectedPreset=inferPresetForProfile(current,snap);
  presetNotice='';
 }
 $('panelTitle').textContent='Ô '+id+(snap?.characterName?' · '+snap.characterName:'');$('panel').hidden=false;$('shade').hidden=false;
 renderPresetBox();accountFields();
 if($('quickSetup'))$('quickSetup').open=slotIsNew;
 featureTabs();featureFields();if(!historyOnly)showGame(game);render();}
const tabs=['Tính năng','Lên cấp','Nhóm / Buff','Nhặt / Lọc','Tàn sát','NV hằng ngày','Tà Thú','Lịch ngày','Màn hình','PK âm','Đập đồ','Danh vọng','Hang động','Auto 20'];
const APP_TABS=new Set(['PK âm','Auto 20']);
const GRINDER_ONLY_TABS=new Set(['Lên cấp','NV hằng ngày','Tà Thú','Lịch ngày','Tàn sát']);
function isTabDisabledForRole(t){return current?.role==='BUFFER'&&GRINDER_ONLY_TABS.has(t);}
function lockContainer(root,reason){
 if(!root)return;
 const walk=n=>{
  const tag=(n.tagName||n.tag||'').toUpperCase();
  if(tag==='INPUT'||tag==='SELECT'||tag==='BUTTON')n.disabled=true;
  if(tag==='LABEL'){n.classList?.add?.('locked');if(reason&&!n.title)n.title=reason;}
  for(const ch of n.children||[])walk(ch);
 };
 walk(root);
}
const featureGroups=[
 ['Farm',['Tính năng','Tàn sát','Lên cấp','Nhóm / Buff']],
 ['Vật phẩm',['Nhặt / Lọc','Đập đồ']],
 ['Hoạt động',['NV hằng ngày','Tà Thú','Danh vọng','Hang động','Lịch ngày','Auto 20']],
 ['Khác',['Màn hình','PK âm']]
];
// NativeApp entry → nearest dashboard editor. An empty editor means only the client form is available.
const nativeEditors={
 "menu":"","automation":"Tính năng","settings":"","upgrade":"Đập đồ","reputation":"Danh vọng",
 "pk-negative":"","pk":"","pk-list":"","no-pk-list":"","yen":"","skills":"Lên cấp","party":"Nhóm / Buff",
 "buff":"Nhóm / Buff","cave":"Hang động","auto-level":"Lên cấp","loot":"Nhặt / Lọc","messages":"",
 "schedule":"Lịch ngày","connection":"Tính năng","block-list":"","priority-list":"","game":""
};
let deskRequest=0;
function closeDesk(){
 deskRequest++;$('deskDialog')?.close?.();$('deskContent')?.replaceChildren?.();
}
function deskBody(title,note){
 deskRequest++;$('deskTitle').textContent=title;$('deskNote').textContent=note;
 const body=$('deskContent');body.replaceChildren();
 if(!$('deskDialog').open)$('deskDialog').showModal();return body;
}
function deskButton(label,fn,secondary=true){
 const b=el('button',label,secondary?'secondary':'');b.type='button';b.onclick=fn;return b;
}
function selectCharacter(title,target,mode='settings'){
 if(viewer&&!['game','history'].includes(mode))return;
 const root=deskBody(title,'Chọn ô cần xem. Mở cài đặt không tự khởi động ô.');
 if(!slots.length)root.append(el('p','Bạn chưa có ô nào.','hint'));
 for(const slot of slots){
  const s=slot.snapshot||{},line=el('div',undefined,'desk-line');
  const meta=el('div');meta.append(el('strong','Ô '+slot.id+' · '+(s.characterName||slot.server)),el('small',slot.server+' · '+(slot.role==='BUFFER'?'Quạt buff':'Đánh quái')+' · '+(labels[slot.state]||slot.state)));
  const disabled=mode==='settings'&&slot.role==='BUFFER'&&GRINDER_ONLY_TABS.has(target);
  const b=deskButton(disabled?'Chỉ ô đánh quái':'Mở',async()=>{
   if(disabled)return;
   closeDesk();
   if(mode==='inventory'){await showInventory(slot);return;}
   if(mode==='settings')tab=target;
   try{
    await openSlot(slot.id,mode==='game',mode==='history');
    if(mode==='history')await showLogs();
    if(mode==='app')await showApp(target);
    if(mode==='settings'&&$('quickSetup'))$('quickSetup').open=false;
   }catch(e){report(e);}
  });
  b.disabled=disabled;line.append(meta,b);root.append(line);
 }
}
const clientGroups=[
 ['Chiến đấu',['pk-negative','pk','pk-list','no-pk-list']],
 ['Giao tiếp',['messages','block-list','priority-list']],
 ['Tiện ích',['settings','yen','menu']]
];
function clientSettings(){
 if(viewer)return;
 const root=deskBody('Cài đặt client','Chọn chức năng và nhân vật. Điều khiển app tạm dừng farm hoặc buff cho đến khi bạn trả quyền. Cài đặt client lưu riêng với cấu hình farm.');
 for(const [name,ids] of clientGroups){
  const group=section(root,name);
  for(const id of ids){
   const entry=appCatalog.find(e=>e.id===id);
   if(entry)group.append(deskButton(entry.label,()=>selectCharacter(entry.label,id,'app')));
  }
 }
 if(!appCatalog.length)root.append(el('p','Chưa tải được menu client.'));
}
function coverageText(c,a){
 const valid=a?.version===c.mapVersion&&a?.server===c.server&&!!a?.maps;
 const places=valid?Object.keys(a.maps||{}).length:0;
 return c.maps.length+' map · '+c.npcs.length+' NPC · '+c.mobs.length+' quái · '+c.items.length+' vật phẩm · '+
 (valid?places+' map đã quan sát':a?.version!=null?'Vị trí thuộc phiên bản cũ':'Chưa có vị trí')+
 (c.schemaVersion<2?' · Cần cập nhật menu NPC':'');
}
async function serverCoverage(){
 const root=deskBody('Dữ liệu từng server','Đọc bản lưu cục bộ. Danh mục cập nhật sau khi nhân vật vào game. Vị trí chỉ được ghi ở map nhân vật đã tới.');
 const request=deskRequest;
 for(const {name} of servers){
  if(request!==deskRequest)return;
  const line=el('div',undefined,'desk-line'),box=el('div'),note=el('p','Đang đọc…','hint');
  box.append(el('strong',name),note);line.append(box);root.append(line);
  try{
   const key=encodeURIComponent(name),c=await api('catalog/'+key);
   if(request!==deskRequest)return;
   const a=await api('atlas/'+key).catch(()=>null);
   if(request!==deskRequest)return;
   note.textContent=coverageText(c,a);
   line.append(deskButton('Tra cứu',()=>{closeDesk();delete gameData[name];openLookup('maps',name);}));
  }catch(e){note.textContent=e.message==='CATALOG_NOT_AVAILABLE'?'Chưa có danh mục':'Không đọc được danh mục';}
 }
}
function routeOptions(c,a,query,level){
 if(!c||a?.server!==c.server||a?.version!==c.mapVersion)return [];
 const q=stripText(query).trim(),rows=[];
 for(const m of c.maps){
  const place=a.maps?.[m.id];if(!place||m.id>255)continue;
  let distance=Infinity;
  const targets=[];
  for(const [id,b] of Object.entries(place.mobs||{})){
   const name=c.mobs?.[id]?.name||'Quái '+id;
   targets.push(name+' ('+b.min+(b.max===b.min?'':'–'+b.max)+')');
   distance=Math.min(distance,Math.abs(b.min-level),Math.abs(b.max-level));
  }
  for(const id of place.npcs||[])targets.push(c.npcs?.[id]?.name||'NPC '+id);
  if(q&&String(m.id)!==q&&!stripText([m.name,...targets].join(' ')).includes(q))continue;
  rows.push({map:m.id,name:m.name,targets,distance,zones:(place.zones||[]).filter(n=>n>=0&&n<=29)});
 }
 return rows.sort((x,y)=>x.distance-y.distance||x.map-y.map);
}
function appendRoute(cfg,map,zone,lo,hi){
 if(![map,zone,lo,hi].every(Number.isInteger)||map<0||map>255||zone< -1||zone>29||lo<1||hi>150||lo>hi)return 'Kiểm tra map, khu và khoảng cấp 1–150.';
 if(cfg.bands.length>=30)return 'Đã đủ 30 khung.';
 if(cfg.bands.some(b=>lo<=b.maxLevel&&hi>=b.minLevel))return 'Khoảng cấp trùng với khung hiện có.';
 cfg.bands.push({minLevel:lo,maxLevel:hi,map,zone});cfg.bands.sort((a,b)=>a.minLevel-b.minLevel);return '';
}
function routePicker(parent,cfg){
 const server=current.account.server,profile=current;
 const panel=el('details');panel.append(el('summary','Tìm bãi theo quái, NPC hoặc tên map'));parent.append(panel);
 const inputs=grid(panel),result=el('div'),status=el('p','','hint');
 const level=slots.find(s=>s.id===current.slot)?.snapshot?.level||1;
 function input(title,type,value){
  const label=el('label',title),node=el('input');node.type=type;node.value=value;label.append(node);inputs.append(label);return node;
 }
 const query=input('Tìm kiếm','search',''),lo=input('Từ cấp','number',level),hi=input('Đến cấp','number',Math.min(150,level+4));
 let atlas,c;
 function draw(){
  result.replaceChildren();
  const rows=routeOptions(c,atlas,query.value,+lo.value);
  status.textContent=rows.length?rows.length+' map · ưu tiên cấp quái gần nhất. Thêm khung chỉ sửa bản nháp.':'Chưa có vị trí phù hợp trên server này.';
  for(const row of rows){
   const box=section(result,row.name+' · #'+row.map,row.targets.join(', ')),zone=el('select');
   for(const n of [-1,...row.zones]){const o=el('option',n===-1?'Tự chọn khu':'Khu '+n);o.value=n;zone.append(o);}
   zone.value='-1';
   const error=el('p','','hint');
   box.append(zone,deskButton('Thêm khung',()=>{
    if(profile!==current||current.account.server!==server||current.progression!==cfg)return;
    error.textContent=appendRoute(cfg,row.map,+zone.value,+lo.value,+hi.value);
    if(!error.textContent)featureFields();
   }),error);
  }
 }
 query.oninput=lo.oninput=()=>{if(c)draw();};
 panel.append(deskButton('Tải vị trí đã thấy',async()=>{
  status.textContent='Đang đọc…';result.replaceChildren();
  try{
   const key=encodeURIComponent(server);
   [c,atlas]=await Promise.all([api('catalog/'+key),api('atlas/'+key)]);
   if(current===profile&&current.account.server===server&&c.server===server)draw();
  }catch{c=null;status.textContent='Chưa đọc được dữ liệu server.';}
 }),status,result);
}
function mappingOverview(){
 if(viewer)return;
 const root=deskBody('Đối chiếu chức năng','Mục có cài đặt web cho biết vị trí liên quan. Nội dung trong app có thể khác và được lưu riêng.');
 const classes=[['Có cài đặt web',e=>nativeEditors[e.id]],['Chỉ qua app',e=>e.id!=='game'&&!nativeEditors[e.id]],['Xem game',e=>e.id==='game']];
 for(const [label,match] of classes){
  const rows=appCatalog.filter(match);if(!rows.length)continue;
  root.append(el('h3',label+' · '+rows.length));
  for(const entry of rows){
   const line=el('div',undefined,'desk-line'),actions=el('div',undefined,'inline-actions');
   const edit=nativeEditors[entry.id];
   if(edit)actions.append(deskButton(edit,()=>selectCharacter(entry.label,edit)));
   actions.append(deskButton(entry.id==='game'?'Xem':'Trong app',()=>selectCharacter(entry.label,entry.id,entry.id==='game'?'game':'app')));
   line.append(el('span',entry.label),actions);root.append(line);
  }
 }
 root.append(el('h3','Giới hạn hiện tại'));
 for(const path of unsupported)root.append(el('p',(FIELD_LABELS[path]||path)+' · chưa hỗ trợ khi chạy thật','hint'));
 root.append(el('p','Luyện đá trong Nhặt / Lọc dùng quy tắc client PC. Lộ trình ghép đá theo vũ khí vẫn dành cho Desktop.','hint'));
}
function renderDesk(){
 const nav=$('deskNav');if(!nav?.replaceChildren)return;
 nav.replaceChildren();
 const admin=!viewer&&role==='admin';
 const heading=label=>nav.append(el('h3',label));
 const add=(label,fn)=>nav.append(deskButton(label,()=>{
  nav.classList?.remove('expanded');$('deskToggle')?.setAttribute?.('aria-expanded','false');fn();
 }));
 const click=id=>()=>$(id)?.click?.();
 heading('Quản lý');
 add('Tổng quan',()=>{$('deskMain')?.scrollIntoView?.({block:'start'});});
 if(admin)add('Tài khoản game',click('accountsOpen'));
 add('Xem nhân vật',()=>selectCharacter('Xem nhân vật','','game'));
 add('Nhật ký & thống kê',()=>selectCharacter('Nhật ký & thống kê','','history'));
 if(!viewer){
  add('Cài đặt client',clientSettings);
  add('Hành trang',()=>selectCharacter('Hành trang','','inventory'));
  add('Mod & chơi trực tiếp',()=>{$('playTools').open=true;$('playTools').scrollIntoView?.();});
  heading('Tự động');
  for(const [name,target] of [['Farm & chiến đấu','Tàn sát'],['Nhặt đồ & đá','Nhặt / Lọc'],['Nâng cấp','Đập đồ'],['Lên cấp','Lên cấp'],['Quạt & tổ đội','Nhóm / Buff'],['Nhiệm vụ','NV hằng ngày'],['Danh vọng','Danh vọng'],['Lịch hoạt động','Lịch ngày']])
   add(name,()=>selectCharacter(name,target));
 }
 heading('Dữ liệu game');
 add('Dữ liệu từng server',serverCoverage);
 for(const [name,kind] of [['Bản đồ','maps'],['Quái vật','mobs'],['NPC & hội thoại','npcs'],['Vật phẩm','items'],['Kỹ năng hỗ trợ','skills']])add(name,()=>openLookup(kind));
 if(role!=='player')add('Giá cửa hàng',()=>openLookup('shops'));
 if(!viewer)add('Đối chiếu chức năng',mappingOverview);
 if(admin){
  heading('Hệ thống');add('Quản lý proxy',click('proxySettings'));add('Thông báo',click('notifyOpen'));add('Người dùng',click('usersOpen'));
 }
}
if($('deskClose'))$('deskClose').onclick=closeDesk;
if($('deskDialog'))$('deskDialog').oncancel=closeDesk;
if($('deskToggle'))$('deskToggle').onclick=()=>{
 const expanded=$('deskNav').classList.toggle('expanded');$('deskToggle').setAttribute('aria-expanded',String(expanded));
};
function featureTabs(){
 if(isTabDisabledForRole(tab))tab='Tính năng';
 const nav=$('features');nav.replaceChildren();
 const groups=$('featureGroups'),active=featureGroups.find(([,items])=>items.includes(tab))||featureGroups[0];
 if(groups?.replaceChildren){
  groups.replaceChildren();
  for(const [name,items] of featureGroups){
   const button=deskButton(name,()=>{tab=items.find(t=>!isTabDisabledForRole(t));featureTabs();featureFields();});
   button.classList.toggle('selected',items.includes(tab));button.disabled=items.every(isTabDisabledForRole);
   groups.append(button);
  }
 }
 for(const t of tabs){
  const roleOff=isTabDisabledForRole(t);
  const cls=(t===tab?'selected':'')+(APP_TABS.has(t)?(t===tab?' ':'')+'app-shortcut':'')+(roleOff?(t===tab||APP_TABS.has(t)?' ':'')+'role-off':'');
  const b=el('button',t,cls||undefined);b.type='button';b.disabled=roleOff;
  if(roleOff)b.title='Chỉ dành cho vai trò Đánh quái';
  b.onclick=()=>{if(isTabDisabledForRole(t))return;tab=t;featureTabs();featureFields();};
  b.hidden=!!groups?.replaceChildren&&!active[1].includes(t);nav.append(b);
 }
}
function renderUnsupportedGroup(parent,items){
 const supportedItems=[],unsupportedItems=[];
 for(const item of items)(unsupported.has(item[2])?unsupportedItems:supportedItems).push(item);
 const mainGrid=grid(parent,'checks');
 for(const [label,path] of supportedItems)field(mainGrid,label,path,'checkbox');
 if(unsupportedItems.length){
  const details=el('details',undefined,'unsupported-box');
  if(unsupportedItems.some(([,p])=>!!valueAt(p)))details.open=true;
  details.append(el('summary','Tính năng chưa hỗ trợ khi chạy thật ('+unsupportedItems.length+' mục)'));
  const sub=grid(details,'checks');
  for(const [label,path] of unsupportedItems)field(sub,label,path,'checkbox');
  const open=el('button','Dùng qua Chức năng app','secondary');open.type='button';
  open.onclick=()=>showApp(unsupportedItems[0][1].startsWith('buff.')?'buff':'automation');
  details.append(open);parent.append(details);
 }
}
const dayResults={CONTESTED:'Dừng sau ba lần chết tại bãi và hết lượt đổi khu',CANCEL_UNAVAILABLE:'Ameji không có mục hủy',CANCEL_UNCONFIRMED:'Chưa xác nhận hủy',SKIP_LIMIT:'Đã hết lượt hủy',MANUAL_QUEST:'Cần tự làm nhiệm vụ này',BUY_DISABLED:'Đang chặn mua',BUY_LIMIT:'Vượt giới hạn mua',ITEM_UNKNOWN:'Chưa xác định được vật phẩm hoặc số lượng',SHOP_NOT_READY:'Chưa có dữ liệu cửa hàng mới',BUY_NO_ACK:'Chưa xác nhận mua',DONE:'Hoàn thành',STOPPED:'Đã dừng',NO_QUEST:'Chưa nhận được nhiệm vụ',UNSUPPORTED_QUEST_KIND:'Chưa hỗ trợ loại nhiệm vụ này',AMEJI_MENU_UNKNOWN:'Chưa xác định được menu nhận và trả ở Ameji',AMEJI_NOT_FOUND:'Chưa thấy Ameji tại trường',RETURN_UNCONFIRMED:'Chưa xác nhận trả nhiệm vụ',REFUSED_CAVE_SOLO_ONLY:'Hãy rời nhóm trước khi đi hang',REFUSED_CAVE_LEVEL_REQUIRED:'Cấp độ chưa phù hợp',REFUSED_CAVE_NO_TURNS:'Hết lượt vào hang',REFUSED_CAVE_NO_TOKEN:'Thiếu lệnh bài',REFUSED_SCHOOL_REQUIRED:'Chọn map trường có Ameji',TIMEOUT:'Hết thời gian',STALLED:'Không có tiến độ'};
const dayKinds={DAILY:'NV ngày',TA_THU:'Tà Thú',CAVE:'Hang động',REPUTATION:'Danh vọng',REST:'Nghỉ'};
function dayRows(){
 const plan=current.schedule??={legacy:true,items:[],generated:[]};
 if(plan.legacy===false)return plan.items;
 return Object.keys(dayKinds).flatMap(kind=>{
  const cfg=current[({DAILY:'daily',TA_THU:'taThu',CAVE:'cave',REPUTATION:'reputation'})[kind]];
  return cfg?.schedule?[{kind,at:cfg.time,durationMinutes:180}]:[];
 });
}
function offlineWindow(item){
 if(!/^([01][0-9]|2[0-3]):[0-5][0-9]$/.test(item.at)||!Number.isInteger(item.durationMinutes)||item.durationMinutes<1||item.durationMinutes>=1440)
  throw Error('Để chuyển sang nghỉ thoát game, hãy chọn giờ và thời lượng từ 1 đến 1439 phút.');
 const [h,m]=item.at.split(':').map(Number),end=(h*60+m+item.durationMinutes)%1440;
 return {from:item.at,to:[Math.floor(end/60),end%60].map(n=>String(n).padStart(2,'0')).join(':')};
}
function dayEditor(f){
 const g=section(f,'Lịch ngày','Mục đến giờ chạy lần lượt từ trên xuống. Nghỉ ở làng đến hết khung giờ. Thời lượng nhiệm vụ là giới hạn tối đa.');
 scheduleHint(g);
 const rows=dayRows(),plan=current.schedule;
 const save=()=>{plan.legacy=false;plan.generated=[];plan.items=rows;featureFields();};
 let drag=-1;
 const move=(i,j)=>{if(i<0||j<0||j>=rows.length||i===j)return;rows.splice(j,0,rows.splice(i,1)[0]);save();};
 const results=slots.find(s=>s.id===current.slot)?.scheduleResults||{};
 for(const [i,row] of rows.entries()){
  const group=section(g,(i+1)+' · '+row.at+' · '+dayKinds[row.kind]);
  group.draggable=true;group.ondragstart=e=>{drag=i;e.dataTransfer.setData('text/plain',String(i));};
  group.ondragover=e=>e.preventDefault();group.ondrop=e=>{e.preventDefault();move(drag,i);};group.ondragend=()=>drag=-1;
  const fields=grid(group);
  for(const [key,label,type] of [['kind','Hoạt động','select'],['at','Giờ','time'],['durationMinutes','Phút','number']]){
   const l=el('label'),input=el(type==='select'?'select':'input');
   if(type==='select')for(const [value,name] of Object.entries(dayKinds)){const opt=el('option',name);opt.value=value;input.append(opt);}
   else input.type=type;
   input.value=row[key];input.onchange=()=>{row[key]=type==='number'?Number(input.value):input.value;save();};l.append(el('span',label),input);fields.append(l);
  }
  const controls=el('div',undefined,'inline-actions');
  for(const [label,fn] of [['↑',()=>move(i,i-1)],['↓',()=>move(i,i+1)],['Xóa',()=>{rows.splice(i,1);save();}]]){
   const b=el('button',label,'secondary');b.type='button';b.onclick=fn;controls.append(b);
  }
  if(row.kind==='REST'){
   const convert=el('button','Chuyển sang nghỉ thoát game','secondary');convert.type='button';
   convert.onclick=()=>{
    try{
     const window=offlineWindow(row);
     current.limits??={maxHoursPerDay:0,jitterMinutes:0,restWindows:[]};
     if(current.limits.restWindows.length>=24)throw Error('INVALID_REST_WINDOW');
     current.limits.restWindows.push(window);rows.splice(i,1);save();renderLimits();
     $('limitFields')?.scrollIntoView?.({block:'start'});
    }catch(e){report(e,'panelError');}
   };controls.append(convert);
  }
  group.append(controls);
  const last=Object.keys(results).filter(k=>k.endsWith('/'+row.kind+'@'+row.at)).sort().pop();
  if(last)group.append(el('p',last.slice(0,10)+' · '+(dayResults[results[last]]||results[last])));
 }
 for(const [label,fn] of [['Thêm mục',()=>{rows.push({kind:'REST',at:'12:00',durationMinutes:30});save();}],['Dùng giờ trong từng tab',()=>{current.schedule={legacy:true,items:[],generated:[]};featureFields();}]]){
  const b=el('button',label,'secondary');b.type='button';b.onclick=fn;g.append(b);
 }
}
function featureFields(){const f=$('featureFields');f.replaceChildren();const check=(p,label,path)=>field(p,label,path,'checkbox'),number=(p,label,path)=>field(p,label,path,'number');
 if(tab==='Tính năng'){
  const heal=grid(section(f,'Hồi phục','Tuỳ chọn: bật tự hồi và đặt ngưỡng. Tự ăn dùng thức ăn đúng cấp đã chọn có trong hành trang khi hết hiệu quả thức ăn. Tự mua chỉ chạy khi nhân vật đứng ở trường/làng (ví dụ lúc làm nhiệm vụ hằng ngày) và chỉ với cấp ≤ 50.'));
  for(const [n,k] of [['HP','autoHp'],['MP','autoMp']]){check(heal,'Tự hồi '+n,'support.'+k+'.enabled');number(heal,'Ngưỡng '+n+' (%)','support.'+k+'.belowPercent');}
  heal.append(el('p','Tự mua thức ăn bằng yên tại làng/trường. Khi bật tự mua, nhân vật dùng món đúng cấp lúc hết hiệu ứng.','hint'));
  check(heal,'Tự ăn thức ăn','support.autoFood.enabled');const food=current.support.autoFood.foodLevel,levels=FOOD_LEVELS.map(l=>[l,foodLabel(current.account.server,l)]);wantGameData(current.account.server,false);if(!FOOD_LEVELS.includes(food))levels.push([food,'Cấp '+food+' · không có trong game, hãy chọn lại']);field(heal,'Cấp thức ăn','support.autoFood.foodLevel','number',levels);
  const autoSection=section(f,'Tự động','Các mục hỗ trợ đang hoạt động ở trên; mục chưa hỗ trợ nằm trong khối thu gọn bên dưới.');
  renderUnsupportedGroup(autoSection,[
   ['Tự kết nối lại','support.autoReconnect','support.autoReconnect'],
   ['Dùng skill hỗ trợ','support.useSupportSkill','support.useSupportSkill'],
   ['Tự mua thức ăn','support.autoBuyFood','support.autoBuyFood'],
   ['Chết thì về làng rồi quay lại map/khu up (Remap)','support.remap','support.remap'],
   ['Tránh PK ở cửa map','support.antiPkAtMapEntry','support.antiPkAtMapEntry'],
   ['Đổi khu khi hết mục tiêu','support.changeMapWhenNoBoss','support.changeMapWhenNoBoss'],
   ['Tự sát khi hết MP','support.suicideWhenOutOfMp','support.suicideWhenOutOfMp']
  ]);
  if(current.role==='GRINDER')number(grid(section(f,'Chờ hồi sinh','Chỉ có hiệu lực khi bật Remap; quá hạn sẽ yêu cầu về làng một lần.')),'Thời gian chờ (10–600 giây)','support.reviveWaitSeconds');
  const death=grid(section(f,'Giới hạn chết','0 = tắt. Dừng đánh quái được giữ cho tới khi Bắt đầu lại ô hoặc chọn tiếp tục.'));number(death,'Số lần chết mỗi giờ (0–60)','support.deathLimitPerHour');field(death,'Khi đạt giới hạn','support.onDeathLimit','text',[['NOTIFY','Thông báo / tiếp tục'],['STOP_GRIND','Dừng đánh quái'],...(current.progression?.enabled?[['LOWER_MAP','Lùi map theo bảng lên cấp']]:current.support.onDeathLimit==='LOWER_MAP'?[['LOWER_MAP','Lùi map · cần bật Lên cấp']]:[])]);
  const bag=grid(section(f,'Hành trang','Đặt danh sách và ngưỡng tự dọn trong Nhặt / Lọc.'));
  field(bag,'Khi hành trang đầy','support.onBagFull','text',[['NOTIFY','Thông báo'],['STOP_GRIND','Dừng đánh quái'],['CONTINUE','Tiếp tục'],['CLEAN','Tự dọn theo Nhặt / Lọc']]);number(bag,'Ngưỡng ô trống (0–10)','support.bagFullBelow');
  const attackRange=number(grid(section(f,'Chiến đấu','Khoảng cách đánh tính từ chỗ bắt đầu up; 0 = đánh toàn map.')),'Khoảng cách đánh (0 = toàn map)','combat.attackRange');
  if(current.role==='BUFFER'){attackRange.disabled=true;const lbl=attackRange.closest?.('label');lbl?.classList?.add?.('locked');if(lbl)lbl.title='Chỉ dành cho vai trò Đánh quái';const span=lbl?.children?.[0];span?.append?.(el('span','chỉ ô Đánh quái','tag'));}
 }
 else if(tab==='Lên cấp'){progressionFields(f);}
 else if(tab==='Nhóm / Buff'){
  if(current.role==='BUFFER'){const self=grid(section(f,'Quạt tự hồi sinh','Chờ Quạt khác hồi sinh trước, quá hạn thì về làng và quay lại điểm chờ.'));check(self,'Quạt chết thì tự về làng rồi quay lại điểm chờ','buff.reviveSelf');number(self,'Thời gian chờ (10–600 giây)','buff.reviveSelfWaitSeconds');}
  const party=section(f,'Auto nhóm');check(grid(party,'checks'),'Tự lập / xin nhóm','party.autoParty');
  const pf=grid(party);field(pf,'Vai trò nhóm','party.role','text',[['REQUEST','Xin vào nhóm'],['INVITE','Mời vào nhóm']]);
  field(pf,'Ô trưởng nhóm (tuỳ chọn)','party.leaderSlot','text',[['','Không chọn'],...slots.filter(s=>s.id!==current.slot).map(s=>[s.id,'Ô '+s.id+(s.snapshot?.characterName?' · '+s.snapshot.characterName:'')])]);
  field(pf,'Tên trưởng nhóm','party.leaderName');field(pf,'Tên thành viên mời','party.members').placeholder='Cách nhau bởi dấu phẩy';
  if(current.role!=='BUFFER')f.append(el('p','Các mục Auto buff bên dưới chỉ dành cho vai trò Quạt buff (đã khoá với ô Đánh quái).','notice'));
  const buffHost=current.role==='BUFFER'?f:el('fieldset',undefined,'role-locked-group');
  if(current.role!=='BUFFER'){buffHost.disabled=true;f.append(buffHost);}
  const buff=section(buffHost,'Auto buff');const bc=grid(buff,'checks');for(const [label,key] of [['Buff','buff'],['Hồi sinh','revive'],['Đi buff xa rồi về','farBuff'],['Đi hồi sinh xa rồi về','farRevive']])check(bc,label,'buff.'+key);
  const bf=grid(buff);field(bf,'Mục tiêu','buff.target','text',[['BY_NAME','Theo tên'],['LEADER','Trưởng nhóm']]);field(bf,'Tên mục tiêu','buff.targetName');
  targetCheckboxes(buffHost);
  const station=section(buffHost,'Buff xa & điểm chờ','Bật buff xa hoặc hồi sinh xa sẽ tự bật đi rồi về. Quạt phục vụ các ô được tick. Ưu tiên hồi sinh, ô lâu chưa buff, rồi ô gần nhất; gộp các ô cùng map/khu. Với ô được tick, Quạt đọc hiệu ứng thật trên mục tiêu: sau khi nhận diện skill nào tạo hiệu ứng nào (thấy khớp 2 lần), chỉ buff lại khi hiệu ứng sắp hết; trước đó tạm tính theo lần gửi skill.');
  check(grid(station,'checks'),'Buff xa: tới buff rồi quay về điểm chờ','buff.returnAfterBuff');
  const sf=grid(station);field(sf,'Điểm chờ','buff.anchorMode','text',[['ZONE_POLE','Cột khu'],['START_POSITION','Vị trí lúc bắt đầu']]);mapField(sf,'Map điểm chờ','buff.followMap');number(sf,'MP dự trữ (%)','buff.mpReserve');number(sf,'Rút về khi HP dưới (%) · 0 để tắt','buff.retreatHp');
  const legacy=section(buffHost,'Tương thích profile cũ','Chỉ dùng khi chưa tick ô mục tiêu nào.');const lf=grid(legacy);check(lf,'Bám mục tiêu cũ khi chưa chọn ô','buff.followTarget');number(lf,'Số khu tối đa khi tìm mục tiêu','buff.followZoneCount');number(lf,'Lượt dò khu mỗi giờ (0 = không dò)','buff.followMaxSearchesPerHour');
  const skills=slots.find(s=>s.id===current.slot)?.snapshot?.skills||[];
  const cfg=current.buff;
  cfg.perTarget??={};
  field(grid(buff),'Chọn skill','buff.skillOrder','text',[['ROUND_ROBIN','Luân phiên'],['PRIORITY','Ưu tiên từ trên xuống']]);
  buffSkillList(buffHost,'Skill cho đồng đội',skills,cfg.skills,v=>cfg.skills=v);
  const own=section(buffHost,'Tự chăm sóc','Ưu tiên đồng đội trước. Tự buff khi thiếu hiệu ứng hoặc còn tối đa 10 giây. Cài bình MP trong Tính năng.');
  check(grid(own,'checks'),'Tự buff','buff.selfBuff');
  buffSkillList(own,'Skill cho bản thân',skills.filter(s=>s.type===2),cfg.selfSkills,v=>cfg.selfSkills=v);
  for(const id of cfg.targetSlots||[]){
   const local=section(buffHost,'Ô '+id+' · Skill riêng');
   const label=el('label',undefined,'check'),toggle=el('input');toggle.type='checkbox';toggle.checked=!!cfg.perTarget[id];
   toggle.onchange=()=>{if(toggle.checked)cfg.perTarget[id]=Array.isArray(cfg.skills)?[...cfg.skills]:skills.map(s=>s.id);else delete cfg.perTarget[id];featureFields();};
   label.append(toggle,el('span','Dùng danh sách riêng'));local.append(label);
   if(toggle.checked)buffSkillList(local,'Thứ tự ô '+id,skills,cfg.perTarget[id],v=>cfg.perTarget[id]=v,false);
  }
  const idle=section(buffHost,'Đánh khi rảnh','Chưa có cách dừng đánh ngay khi đồng đội cần buff. Quạt vẫn chờ tại điểm hẹn.');
  renderUnsupportedGroup(idle,[['Đánh khi rảnh','buff.grindWhenIdle','buff.grindWhenIdle']]);
  if(current.role!=='BUFFER')lockContainer(buffHost,'Chỉ dành cho vai trò Quạt buff');
 }
 else if(tab==='Nhặt / Lọc'){
  const loot=section(f,'Nhặt theo nhóm','Nếu chọn ID, chỉ nhặt ID đã chọn. Xóa hết ID để dùng lại nhóm.');
  const g=grid(loot,'checks');
  for(const [key,label] of Object.entries({yen:'Yên',equipment:'Trang bị',potions:'Bình HP / MP',quest:'Vật phẩm nhiệm vụ',svc:'SVC'}))check(g,label,'loot.'+key);
  const levels=grid(loot);
  number(levels,'Khoảng cách nhặt','loot.range');
  number(levels,'Trang bị từ cấp','loot.equipmentLevel');
  number(levels,'Bình từ cấp','loot.potionLevel');
  const stones=section(f,'Nhặt đá','Có thể bật riêng khi farm. Bộ lọc ID được ưu tiên nếu bạn đã chọn ID.');
  check(grid(stones,'checks'),'Nhặt đá','loot.stones');
  number(grid(stones),'Đá từ cấp (1–7)','loot.stoneLevel');
  if(current.role==='GRINDER'){
   current.loot.mergeStones??=false;current.loot.mergeTo??=4;current.loot.mergeMinYen??=0;
   const merge=section(f,'Luyện đá','Client PC tự về làng hoặc trường khi đủ điều kiện và túi sắp đầy. Có thể tiêu yên và đá trong túi, kể cả khi tắt nhặt đá. Không áp dụng giới hạn dự trữ của Đập đồ.');
   number(grid(merge),'Chỉ bắt đầu khi yên cao hơn (0 = tắt ngưỡng)','loot.mergeMinYen');
   merge.append(el('p','Kiểm tra theo nhịp cập nhật. Lô đã bắt đầu vẫn có thể dùng quá ngưỡng.','hint'));
   check(grid(merge,'checks'),'Cho phép luyện đá tự động','loot.mergeStones');
   field(grid(merge),'Luyện đến cấp','loot.mergeTo','number',[4,5,6,7].map(n=>[n,'Đá cấp '+n]));
  }
  itemPicker(f,'loot.filter','Chỉ nhặt ID');
  if(current.role==='GRINDER')eventPicker(f);
  if(current.role==='GRINDER'){
   const bag=grid(section(f,'Dọn hành trang','Bật Tự dọn ở Tính năng. Bán hoặc vứt cả chồng, không thể hoàn tác. Luôn bỏ qua đồ khóa, có hạn, đã nâng và đang mặc.'));
   field(bag,'Thao tác','inventory.action','text',[['NONE','Không xử lý'],['STORE','Cất rương'],['SELL','Bán theo ID'],['SELL_OTHER','Bán trang bị khác hệ'],['DROP','Vứt tại bãi']]);
   field(bag,'Hệ giữ lại khi bán khác hệ','inventory.keepElement','text',[['WATER','Thủy'],['FIRE','Hỏa'],['WIND','Phong']]);
   bag.append(el('p','Bán khác hệ sẽ bán hết trang bị hợp lệ thuộc hai hệ còn lại khi về làng dọn túi, kể cả ngoài danh sách Cho phép bán. Giữ đồ chưa rõ hệ và ID Luôn giữ.','hint'));
   number(bag,'Dọn khi còn dưới số ô','inventory.whenFreeBelow');
   for(const grade of [4,5])bag.append(deskButton('Thêm đá cấp '+grade+'–7 vào danh sách cất',()=>{
    const cfg=current.inventory;
    const ids=Array.from({length:8-grade},(_,i)=>grade+i-1);
    cfg.storeIds=[...new Set([...(cfg.storeIds||[]).map(Number),...ids])];
    featureFields();
   }));
   bag.append(el('p','Chọn Cất rương để áp dụng. Đá cấp cao trong danh sách được cất trước. Đồ khóa và ID luôn giữ vẫn được bỏ qua.','hint'));
   number(bag,'ID làng để dọn túi hoặc né PK','inventory.village');
   for(const [key,label] of Object.entries({keep:'Luôn giữ',storeIds:'Cho phép cất',sellIds:'Cho phép bán',dropIds:'Cho phép vứt'}))itemPicker(f,'inventory.'+key,label);
  }
 }
 else if(tab==='NV hằng ngày'){
  const g=section(f,'Nhiệm vụ hằng ngày','Dùng auto nhiệm vụ có sẵn trong game: tới trường/làng nhận nhiệm vụ của hiệu trưởng, đánh quái, trả nhiệm vụ, tối đa 20 lượt mỗi ngày. Xong (hoặc khi game báo đã làm hết) thì tự về map up và đánh quái tiếp. Nếu 10 phút không tiến triển (ví dụ đầy hành trang) thì dừng và về map up.');
  if(current.role==='BUFFER'){g.append(el('p','Chỉ dành cho ô Đánh quái. Quạt buff không có map up để quay lại.','notice'));}
  else{
   const c=grid(g,'checks');field(c,'Tự chạy mỗi ngày','daily.schedule','checkbox');
   scheduleHint(g);const t=grid(g);field(t,scheduleLabel(),'daily.time','time');mapField(t,'Map quay lại up','daily.returnMap');
   g.append(el('p','“Map hiện tại” = map và khu ô đang up lúc bắt đầu nhiệm vụ. Nếu lúc đó ô chưa vào game, nhiệm vụ chạy ngay khi ô vào game (trong cùng ngày). Mỗi ngày chạy một lần; bấm “Làm NV ngày” trên thẻ ô để chạy thêm.','hint'));
  }
 }
 else if(tab==='Lịch ngày')dayEditor(f);
 else if(tab==='Tà Thú'){
  current.taThu??={schedule:false,time:'',returnMap:-1};
  const g=section(f,'Truy bắt Tà Thú','Dùng auto Tà Thú có sẵn trong game: tới trường gặp hiệu trưởng nhận nhiệm vụ Tà Thú, tới map có Tà Thú và đánh tới khi game báo “Xong Tà Thú”. Còn lượt thì nhận tiếp; hết lượt thì tự về map up và đánh quái tiếp. Nếu hiệu trưởng không giao nhiệm vụ trong 90 giây, hoặc 10 phút không tiến triển, thì dừng và về map up.');
  if(current.role==='BUFFER'){g.append(el('p','Chỉ dành cho ô Đánh quái. Quạt buff không có map up để quay lại.','notice'));}
  else{
   const c=grid(g,'checks');field(c,'Tự chạy mỗi ngày','taThu.schedule','checkbox');
   scheduleHint(g);const t=grid(g);field(t,scheduleLabel(),'taThu.time','time');mapField(t,'Map quay lại up','taThu.returnMap');
   number(t,'Chờ khi không thấy quái (phút)','taThu.waitMinutes');number(t,'Số lần đổi khu tối đa','taThu.maxZoneTries');
   g.append(el('p','Nếu cùng giờ với nhiệm vụ hằng ngày thì làm nhiệm vụ hằng ngày trước, Tà Thú sau. Mỗi ngày chạy một lần; bấm “Làm Tà Thú” trên thẻ ô để chạy thêm. Phần thưởng/trả nhiệm vụ do game xử lý như khi bạn gõ lệnh auto Tà Thú trong game.','hint'));
  }
 }
 else if(tab==='Màn hình'){
  current.display||={screen:'176x220',hideHud:false};
  const g=section(f,'Màn hình game','Màn hình lớn hơn thì thấy được nhiều map hơn (game tự dàn giao diện theo kích thước). Áp dụng khi ô bắt đầu hoặc chạy lại; ô đang chạy giữ kích thước cũ cho tới lần khởi động sau. Màn hình càng lớn càng tốn CPU.');
  field(grid(g),'Kích thước','display.screen','text',SCREEN_OPTIONS);
  check(grid(g,'checks'),'Ẩn thông tin phụ trên màn hình game','display.hideHud');
  g.append(el('p','Ẩn cột chữ bên trái màn hình game: biểu tượng hiệu ứng, trạng thái auto (Tàn sát, Auto PK âm, Kích yên, Quái/TA/TL), gợi ý nhiệm vụ, thông báo. Dashboard vẫn hiện các thông tin này. Game, auto và nhiệm vụ không bị ảnh hưởng.','hint'));
 }
 else if(tab==='Tàn sát'){
  const combatSection=section(f,'Đánh quái','Tự tắt với vai trò Quạt buff. Các mục chưa hỗ trợ được gom vào khối thu gọn bên dưới.');
  if(current.role==='BUFFER')combatSection.append(el('p','Chỉ dành cho ô Đánh quái. Với Quạt buff, các mục đánh quái luôn tự tắt.','notice'));
  renderUnsupportedGroup(combatSection,[
   ['Quái thường','combat.normal','combat.normal'],
   ['Tinh anh','combat.elite','combat.elite'],
   ['Thủ lĩnh','combat.leader','combat.leader'],
   ['Săn tinh anh / thủ lĩnh','combat.huntTatl','combat.huntTatl'],
   ['Theo nhóm','combat.followParty','combat.followParty'],
   ['Tránh PK','combat.dodgePk','combat.dodgePk'],
   ['Dùng đan','combat.usePill','combat.usePill'],
   ['Dùng phân thân','combat.useClone','combat.useClone'],
   ['Hồi sinh bằng Lượng (bật cả Remap, tiêu Lượng)','combat.autoHsl','combat.autoHsl']
  ]);
  if(current.role==='GRINDER')field(grid(combatSection),'Khi bị PK (cách nhau 2 phút)','combat.onPk','text',[['NONE','Không làm gì'],['CHANGE_ZONE','Đổi khu'],['RETURN_VILLAGE','Về làng và dừng']]);
  if(current.role==='BUFFER')lockContainer(combatSection,'Chỉ dành cho vai trò Đánh quái');
 }
 else if(tab==='Đập đồ'){
  const manual=section(f,'Đập đồ thủ công trong app','Form riêng để tự chọn từng trang bị, đá/bảo hiểm và phương pháp nâng cấp.');
  const openBtn=el('button','Mở Đập đồ trong app');openBtn.type='button';openBtn.onclick=()=>showApp('upgrade');manual.append(openBtn);
  forgeFields(f);
 }
 else {
  if(current.role==='GRINDER'&&['Hang động','Danh vọng'].includes(tab)){
   const cave=tab==='Hang động',key=cave?'cave':'reputation';
   current[key]??={schedule:false,time:'',returnMap:-1,...(cave?{useToken:false}:{schoolMap:1})};
   const cfg=section(f,'Auto '+tab,cave?'Đi một mình. Chỉ dùng lệnh bài khi hết lượt và đã bật tùy chọn.':'Nhận tiếp sau mỗi lần trả hoặc hủy tại Ameji. Dừng nếu không nhận được nhiệm vụ mới.');
   const c=grid(cfg,'checks');check(c,'Tự chạy mỗi ngày',key+'.schedule');
   if(cave){
    check(c,'Dùng lệnh bài khi hết lượt','cave.useToken');
    current.cave.minWeaponLevel??=0;
    number(grid(cfg),'Cấp yêu cầu tối thiểu của vũ khí đang mặc (0 = bỏ qua)','cave.minWeaponLevel');
   }
   const t=grid(cfg);field(t,scheduleLabel(),key+'.time','time');
   if(!cave)mapField(t,'Trường có Ameji','reputation.schoolMap');
   mapField(t,'Map quay lại up',key+'.returnMap');
   if(!cave){
    current.reputation={...{"skipNormal":false,"skipFarm":false,"skipCollect":false,"skipElite":false,"skipLeader":false,"skipRare":false,"skipBoss":true,"skipPk":true,"skipBuy":false,"skipExpensive":true,"buyItems":false,"noBuyFromLevel":50,"maxSpendYen":0,"maxSkips":5},...current.reputation};
    const skip=section(f,'Bỏ nhiệm vụ','Đánh dấu loại muốn hủy. Nếu Ameji không có lựa chọn hủy, auto dừng. Boss và PK cần tự làm nếu giữ lại.');
    const options=grid(skip,'checks');
    for(const [id,name] of [["skipNormal","Quái thường"],["skipFarm","Quái ở bãi farm"],["skipCollect","Thu thập từ quái"],["skipElite","Tinh anh"],["skipLeader","Thủ lĩnh"],["skipRare","Vật phẩm hiếm"],["skipBoss","Boss"],["skipPk","PK"],["skipBuy","Yêu cầu mua vật phẩm"],["skipExpensive","Vật phẩm đắt hoặc bị chặn cấp"]])check(options,name,'reputation.'+id);
    number(grid(skip),'Số lần hủy tối đa mỗi chuỗi','reputation.maxSkips');
    const shop=section(f,'Mua vật phẩm','Chỉ mua bằng Yên khi xác định được ID và cấp vật phẩm. Đặt 50 để chặn từ cấp 50 trở lên. Ngân sách 0 chặn mọi giao dịch.');
    check(grid(shop,'checks'),'Cho phép mua','reputation.buyItems');
    const limits=grid(shop);number(limits,'Cấm mua từ cấp vật phẩm','reputation.noBuyFromLevel');number(limits,'Tổng Yên tối đa mỗi chuỗi','reputation.maxSpendYen');
   }
  }
  const entry={'PK âm':'pk-negative','Hang động':'cave','Auto 20':'auto-level','Danh vọng':'reputation'}[tab];
  const hints={'Danh vọng':'Form riêng hiển thị 10 chỉ số danh vọng và tiến độ nhiệm vụ hiện có trong game.'};
  const g=section(f,tab,hints[tab]||'Các ô nhập, lựa chọn và nút lưu được đọc trực tiếp từ app.');
  const b=el('button','Mở '+tab+' trong app');b.type='button';b.onclick=()=>showApp(entry);g.append(b);
 }
 if(current.schedule?.legacy===false&&['NV hằng ngày','Tà Thú','Danh vọng','Hang động'].includes(tab)){
  f.append(el('p','Đang dùng Lịch ngày. Chỉnh giờ và thứ tự trong tab Lịch ngày.','notice'));
  for(const input of f.querySelectorAll?.('[data-path$=".schedule"],[data-path$=".time"]')||[])input.disabled=true;
 }
 if(['Tính năng','Nhóm / Buff','Nhặt / Lọc','Tàn sát'].includes(tab)){
  const entry={'Tính năng':'automation','Nhóm / Buff':'party','Nhặt / Lọc':'loot','Tàn sát':'menu'}[tab],g=section(f,'Chức năng đầy đủ trong app','Dùng menu gốc để thao tác các mục ngoài cấu hình farm/buff bên trên.');
  const b=el('button','Mở trong app','secondary');b.type='button';b.onclick=()=>showApp(entry);g.append(b);
 }
}
const mapMeasurements={},mapMeasurementLoads={};
function progressionHint(server,band){
 const rows=(mapMeasurements[server]?.rows||[]).filter(r=>r.map===band.map&&r.minLevel<=band.maxLevel&&r.maxLevel>=band.minLevel);
 return rows.length?rows.map(r=>'Cấp '+r.minLevel+'–'+r.maxLevel+': '+Number(r.expPerHour).toLocaleString('vi-VN')+' EXP/giờ · '+Number(r.deathsPerHour).toFixed(1)+' chết/giờ · đo '+Number(r.minutes).toFixed(1)+' phút · '+(r.configLabel||'chưa có nhóm cấu hình')).join(' | '):'Chưa có số liệu map này trong khung cấp.';
}
async function refreshMapMeasurements(){const server=current?.account?.server;if(!server)return;try{mapMeasurements[server]=await api('map-stats/'+encodeURIComponent(server));if(current?.account?.server===server&&tab==='Lên cấp')featureFields();}catch(e){mapMeasurements[server]=null;report(e,'panelError');}}
async function progressionTemplate(save){
 const profile=current,server=profile.account.server;
 try{const cfg=await api('progression/'+encodeURIComponent(server),save?'PUT':'GET',save?profile.progression:undefined);
  if(current!==profile)return;
  if(!save){profile.progression={...cfg,enabled:profile.progression.enabled};featureFields();}
  else $('panelError').textContent='Đã lưu mẫu cho server '+server+'.';
 }catch(e){report(e,'panelError');}
}
const FORGE_KINDS=[[0,'Nón (0)'],[1,'Vũ khí (1)'],[2,'Áo (2)'],[3,'Dây chuyền (3)'],[4,'Găng tay (4)'],[5,'Nhẫn (5)'],[6,'Quần (6)'],[7,'Ngọc bội (7)'],[8,'Giày (8)'],[9,'Bùa (9)']];
function forgeFields(parent){
 current.forge??={enabled:false,runAtVillage:false,targetLevel:4,maxStoneLevel:6,useCareful:false,useInsurance:false,insuranceFromLevel:8,allowLockUnbound:false,allowExcessStones:false,reserveYen:50000,reserveGold:0,maxAttempts:10,stopOnFailStreak:3,itemKinds:[1]};
 current.forge.itemKinds??=[1];
 const g=section(parent,'Auto đập đồ theo cài đặt','Tự động chọn trang bị trong hành trang, ghép đủ đá theo bảng tỉ lệ/phí của server để nâng cấp từng nấc. Chỉ chạy khi nhân vật đang đứng ở làng hoặc trường.');
 const forgeBanner=el('div',undefined,'forge-banner');forgeBanner.append(imgEl('/assets/forge-banner.png','Lò rèn nâng cấp trang bị','forge-banner-img'));g.append(forgeBanner);
 const flags=grid(g,'checks');
 field(flags,'Bật Auto đập đồ','forge.enabled','checkbox');
 if(current.role==='BUFFER')g.append(el('p','Ô Quạt buff không tự đập khi về làng; chỉ dùng nút chạy tay khi đang đứng ở làng.','hint'));
 else field(flags,'Tự chạy mỗi lần về làng / trường','forge.runAtVillage','checkbox');
 current.forge.yenOnly??=!current.forge.useCareful;
 const yen=field(flags,'Chỉ dùng yên (bỏ chọn có thể tốn xu)','forge.yenOnly','checkbox');
 const careful=field(flags,'Dùng Cẩn thận (tăng 1,5× tỉ lệ, tốn lượng)','forge.useCareful','checkbox');
 careful.disabled=!!current.forge.yenOnly;
 yen.onchange=()=>{
  current.forge.yenOnly=yen.checked;
  if(yen.checked)current.forge.useCareful=false;
  featureFields();
 };
 field(flags,'Dùng Bảo hiểm (khi đạt mốc cấp)','forge.useInsurance','checkbox');
 field(flags,'Cho phép tự khoá đồ chưa khoá','forge.allowLockUnbound','checkbox');
 field(flags,'Cho phép đập khi vượt 250% đá','forge.allowExcessStones','checkbox');
 current.forge.targetItem??=-1;current.forge.targetSlot??=-1;current.forge.fromEquipment??=false;
 const exact=el('details');exact.open=current.forge.targetItem>=0||current.forge.targetSlot>=0||current.forge.fromEquipment;
 exact.append(el('summary','Chọn chính xác trang bị'),el('p','Nhập cả ID và số ô như trong Hành trang. Để cả hai là -1 và bỏ chọn đồ đang mặc để tự chọn trong túi. Loại trang bị phải khớp danh sách bên dưới.','hint'));
 g.append(exact);
 const pick=grid(exact);
 field(pick,'ID trang bị','forge.targetItem','number');
 field(pick,'Số ô','forge.targetSlot','number');
 field(pick,'Tháo đồ đang mặc để nâng (ô 0–9, cần ô túi trống)','forge.fromEquipment','checkbox');
 const nums=grid(g);
 field(nums,'Nâng tới cấp mục tiêu (1–16)','forge.targetLevel','number');
 g.append(el('p','Tỉ lệ nâng phụ thuộc cấp trang bị và bảng của server. Xem tỉ lệ dự kiến trước khi chạy.','hint'));
 field(nums,'Dùng đá tối đa cấp (1–12)','forge.maxStoneLevel','number');
 field(nums,'Dùng bảo hiểm từ cấp (1–16)','forge.insuranceFromLevel','number');
 field(nums,'Yên dự trữ tối thiểu','forge.reserveYen','number');
 field(nums,'Lượng dự trữ tối thiểu','forge.reserveGold','number');
 field(nums,'Số lượt đập tối đa mỗi phiên (1–50)','forge.maxAttempts','number');
 field(nums,'Dừng khi trượt liên tiếp (0: tắt)','forge.stopOnFailStreak','number');
 const kindsBox=el('fieldset',undefined,'app-choice wide');kindsBox.append(el('legend','Loại trang bị tự đập trong hành trang'));
 const kindGrid=grid(kindsBox,'checks');
 for(const [kind,label] of FORGE_KINDS){
  const l=el('label',undefined,'check'),c=el('input');c.type='checkbox';
  c.checked=current.forge.itemKinds.includes(kind);c.dataset.forgeKind=String(kind);
  c.onchange=()=>{current.forge.itemKinds=c.checked?[...new Set([...current.forge.itemKinds,kind])]:current.forge.itemKinds.filter(k=>k!==kind);};
  l.append(c,el('span',label));kindGrid.append(l);
 }
 g.append(kindsBox);
 const liveSlot=slots.find(s=>s.id===current.slot),fg=liveSlot?.snapshot?.forge;
 if(fg){
  const msg=(fg.running?'Đang chạy ('+fg.phase+')':'Đang dừng')+' · đã thử '+fg.attempts+' lần (đạt '+fg.successes+', trượt '+fg.failures+')'+(fg.lastReason?' · lý do: '+(errorMessages[fg.lastReason]||fg.lastReason):'');
  g.append(el('p',msg,'notice'+(fg.running?' ok':'')));
 }
 if(!viewer&&liveSlot?.state==='RUNNING'&&!liveSlot?.appControl){
  const active=!!fg?.running,bar=el('div',undefined,'inline-actions');
  const b=el('button',active?'Dừng auto đập đồ':'Chạy auto đập đồ ngay',active?'secondary':'');
  b.type='button';
  b.onclick=()=>busy(b,active?'Đang dừng…':'Đang chạy…',async()=>{try{await save();await forgeAction(current.slot,active?'stop':'start');featureFields();}catch(e){report(e,'panelError');}});
  bar.append(b);g.append(bar);
 }
}
function progressionFields(parent){current.combat.autoSkillOrder??='LEVEL';
 if(current.role!=='GRINDER'){parent.append(el('p','Chỉ dành cho ô Đánh quái.','notice'));return;}
 const server=current.account.server;if(mapMeasurements[server]===undefined&&!mapMeasurementLoads[server]){mapMeasurementLoads[server]=true;refreshMapMeasurements().finally(()=>{mapMeasurementLoads[server]=false;});}
 const cfg=current.progression,g=section(parent,'Bảng cấp → map / khu','Chọn map theo dữ liệu của server. Cấp ổn định ít nhất 60 giây mới đổi; mỗi lần đổi cách nhau ít nhất 10 phút. Không có bảng map mặc định.');
 field(g,'Tự chuyển map khi lên cấp','progression.enabled','checkbox');field(g,'Kiểm tra mỗi (1–3600 giây)','progression.checkEverySeconds','number');
 for(let i=0;i<cfg.bands.length;i++) {
  const band=cfg.bands[i],row=grid(section(g,'Khung '+(i+1)));
  for(const [label,key] of [['Từ cấp','minLevel'],['Tới cấp','maxLevel']]){const input=field(row,label,'progression.bands.'+i+'.'+key,'number'),change=input.onchange;input.onchange=()=>{change();featureFields();};}
  const catalog=catalogOf(current.account.server);wantGameData(current.account.server,false);
  const maps=catalog?.maps.map(m=>[m.id,m.name+' ('+m.id+')']);
  if(maps&&!maps.some(([id])=>id===band.map))maps.push([band.map,'Map '+band.map+' · chưa có trong catalog']);
  const map=field(row,'Map','progression.bands.'+i+'.map','number',maps),old=map.onchange;map.onchange=()=>{old();featureFields();};
  field(row,'Khu (-1: client tự chọn)','progression.bands.'+i+'.zone','number');
  const fallback=el('label','Map lùi riêng (trống: khung liền trước)'),input=el('input');input.type='number';input.min=0;input.max=255;input.value=band.fallbackMap??'';input.dataset.fallback=String(i);input.onchange=()=>{if(input.value==='')delete band.fallbackMap;else band.fallbackMap=Number(input.value);};fallback.append(input);row.append(fallback);
  const remove=el('button','Xoá khung');remove.type='button';remove.onclick=()=>{cfg.bands.splice(i,1);featureFields();};row.append(remove);
  row.append(el('p',progressionHint(current.account.server,band),'muted'));
 }
 const add=el('button','Thêm khung cấp');add.type='button';add.disabled=cfg.bands.length>=30;add.onclick=()=>{const min=Math.min(150,Math.max(0,...cfg.bands.map(b=>b.maxLevel))+1);cfg.bands.push({minLevel:min,maxLevel:min,map:0,zone:-1});featureFields();};g.append(add);
 for(const [label,fn] of [['Lưu mẫu cho server',()=>progressionTemplate(true)],['Nạp mẫu của server',()=>progressionTemplate(false)],['Cập nhật số liệu map',refreshMapMeasurements]]){const b=el('button',label,'secondary');b.type='button';b.onclick=()=>busy(b,'Đang xử lý…',fn);g.append(b);}
 routePicker(g,cfg);
 progressionAssistance(g);
 g.append(el('p','EXP/giờ là trung vị các lượt đo độc lập; số liệu chỉ để tham khảo, không tự sửa bảng. NV ngày / Tà Thú có map quay lại -1 sẽ về map của khung cấp.','hint'));
 const safety=grid(section(parent,'Lùi map khi chết nhiều','Map hiện tại bị khoá 2 giờ khi lùi. Nếu không có map thấp hơn, ô dừng đánh quái.'));
 field(safety,'Giới hạn chết mỗi giờ (0: tắt)','support.deathLimitPerHour','number');field(safety,'Khi đạt giới hạn','support.onDeathLimit','text',[['NOTIFY','Thông báo / tiếp tục'],['STOP_GRIND','Dừng đánh quái'],['LOWER_MAP','Lùi map (cần bật Lên cấp)']]);
 const points=grid(section(parent,'Cộng điểm','Có thể chọn preset ở trên hoặc nhập tỉ lệ theo ý bạn. Tối đa 10 tiềm năng và 1 kỹ năng mỗi lượt, chờ server xác nhận trước lượt sau.'));
 field(points,'Tự cộng tiềm năng','points.autoPotential','checkbox');
 for(const [name,key] of [['Sức mạnh','str'],['Thân pháp','agi'],['Thể lực','vit'],['Chakra','chakra']])field(points,name+' (tỉ lệ 0–100)','points.potentialPlan.'+key,'number');
 const plan=current.points?.potentialPlan||{},sum=(Number(plan.str)||0)+(Number(plan.agi)||0)+(Number(plan.vit)||0)+(Number(plan.chakra)||0);
 const ratio=el('p',sum>0?'Tổng tỉ lệ: '+sum+' (SM '+Math.round((Number(plan.str)||0)*100/sum)+'% · TP '+Math.round((Number(plan.agi)||0)*100/sum)+'% · TL '+Math.round((Number(plan.vit)||0)*100/sum)+'% · CK '+Math.round((Number(plan.chakra)||0)*100/sum)+'%)':'Chưa đặt tỉ lệ cộng tiềm năng (tổng = 0).','ratio-readout wide'+(sum===0&&current.points?.autoPotential?' warn':''));
 points.append(ratio);
 pointTemplateControls(points);
 field(points,'Tự nâng cấp skill đầu tiên của thanh skill','points.autoSkill','checkbox');
 field(points,'Ưu tiên AUTO','combat.autoSkillOrder','text',[['LEVEL','Cấp yêu cầu cao trước'],['AREA','Diện rộng trước khi đánh quái thường']]);points.append(el('p','Chưa đủ dữ liệu sát thương để ước tính DPS; không quy đổi hồi chiêu hay MP thành sát thương.','hint'));
 const skills=section(parent,'Skill tấn công','AUTO xếp tối đa 5 skill tấn công đã học, cấp yêu cầu cao nhất trước. Tự nâng skill cộng điểm lần lượt theo thứ tự trên thanh. Để trống danh sách sẽ giữ cài skill trong app.');
 const label=el('label','Cách chọn'),mode=el('select');for(const [value,text] of [['KEEP','Giữ cài đặt trong app'],['AUTO','Tự chọn (AUTO)'],['LIST','Danh sách ID']]){const o=el('option',text);o.value=value;mode.append(o);}mode.value=cfg&&current.combat.skillBar==='AUTO'?'AUTO':current.combat.skillBar.length?'LIST':'KEEP';mode.dataset.skillMode=true;mode.onchange=()=>{current.combat.skillBar=mode.value==='AUTO'?'AUTO':[];featureFields();};label.append(mode);skills.append(label);
 if(mode.value!=='AUTO'){const ids=el('label','ID skill đã học (cách nhau bởi dấu phẩy)'),input=el('input');input.value=current.combat.skillBar.join(', ');input.dataset.skillIds=true;input.onchange=()=>{current.combat.skillBar=input.value.trim()?input.value.split(',').map(v=>Number(v.trim())):[];};ids.append(input);skills.append(ids);}
 itemAutomationFields(parent);
 const fresh=grid(section(parent,'Nhân vật mới','Dùng task Auto 20 của client (as20). Khi task kết thúc hoặc đạt cấp đặt trước, tự chuyển sang bảng lên cấp. Chọn phái 0: giữ theo client; nếu chưa vào phái, task có thể dừng để bạn chọn. Task gốc có các bước dùng đồ, mua và nâng cấp đồ nhiệm vụ.'));
 field(fresh,'Tự chạy nhiệm vụ đầu game','newCharacter.enabled','checkbox');field(fresh,'Dừng ở cấp (2–20)','newCharacter.untilLevel','number');field(fresh,'Phái (0: theo client)','newCharacter.school','number',[['0',schoolLabel(0)],...Array.from({length:6},(_,i)=>[String(i+1),schoolLabel(i+1)])]);
}
function selectItem(parent,title,path){const items=catalogOf(current.account.server)?.items,options=items?[[-1,'Chưa chọn'],...items.map(item=>[item.id,item.name+' ('+item.id+')'])]:undefined;return field(parent,title+(items?'':' (ID)'),path,'number',options);}
function itemAutomationFields(parent){
 // Profiles returned by old fixtures may lack the new sections; real profiles are migrated by the daemon.
 current.support.potion??={monitor:false,lowBelow:0};current.support.onPotionLow??='NOTIFY';current.support.foodPurchase??={enabled:false,item:-1,maxUnitPrice:0,reserveYen:0};current.combat.books??=[];current.combat.autoSkillOrder??='LEVEL';
 current.equip??={autoEquip:false,rule:'LEVEL_HIGHER',allowUpgradeLoss:false};
 current.equip.rule??='LEVEL_HIGHER';current.equip.allowUpgradeLoss??=false;current.equip.keepHpMp??=true;current.equip.mpWeight??=3;current.equip.hpWeight??=2;current.equip.atkWeight??=2;current.equip.defWeight??=1;current.equip.minScoreGain??=1;
 const potions=grid(section(parent,'Bình HP / MP','Theo dõi lượng bình có sẵn trong hành trang.'));
 field(potions,'Theo dõi số bình','support.potion.monitor','checkbox');field(potions,'Ngưỡng cảnh báo (0: hết bình)','support.potion.lowBelow','number');field(potions,'Khi ít bình','support.onPotionLow','text',[['NOTIFY','Thông báo'],['STOP_GRIND','Dừng đánh quái']]);
 const food=grid(section(parent,'Mua thức ăn từ dữ liệu đã ghi nhận','Mua từng phần bằng yên ở làng/trường khi hết món đúng cấp đã chọn. Bật Tự mua thức ăn trong Tính năng.'));field(food,'Dùng cửa hàng đã ghi nhận','support.foodPurchase.enabled','checkbox');selectItem(food,'Thức ăn','support.foodPurchase.item');purchaseLimits(food,'support.foodPurchase');
 const equip=grid(section(parent,'Thay trang bị','Giữ đồ đã khoá, có hạn giờ hoặc đang chọn Đập đồ. Chế độ “Ưu tiên chỉ số cày chay” đọc trực tiếp dòng kích hoạt của món đồ để tránh việc nhặt đồ 4x chỉ có MP thay đè mất đồ 3x có cả HP + MP. Vũ khí vẫn chỉ dùng mẫu đã xác nhận trong Ghi nhận.'));
 field(equip,'Tự mặc trang bị tốt hơn','equip.autoEquip','checkbox');
 field(equip,'Cho phép giảm cấp nâng khi thay','equip.allowUpgradeLoss','checkbox');
 const ruleSel=field(equip,'Tiêu chí đánh giá','equip.rule','text',[['SUSTAIN_MP_HP','Ưu tiên chỉ số cày chay (MP > HP > Công/Thủ · khuyên dùng)'],['LEVEL_HIGHER','Chỉ theo cấp yêu cầu cao hơn (cũ)']]);
 const oldRuleChange=ruleSel.onchange;ruleSel.onchange=()=>{oldRuleChange();featureFields();};
 if(current.equip.rule==='SUSTAIN_MP_HP'){
  field(equip,'Không thay nếu mất dòng HP hoặc MP đang có','equip.keepHpMp','checkbox');
  field(equip,'Trọng số MP (0–20)','equip.mpWeight','number');
  field(equip,'Trọng số HP (0–20)','equip.hpWeight','number');
  field(equip,'Trọng số Công đúng phái (0–20)','equip.atkWeight','number');
  current.equip.resistWeight??=current.equip.defWeight;current.equip.dodgeWeight??=1;current.equip.reductionWeight??=1;
  field(equip,'Trọng số phòng thủ (0–20)','equip.defWeight','number');
  field(equip,'Trọng số kháng (0–20)','equip.resistWeight','number');
  field(equip,'Trọng số né tránh (0–20)','equip.dodgeWeight','number');
  field(equip,'Trọng số giảm sát thương (0–20)','equip.reductionWeight','number');
  field(equip,'Điểm chênh lệch tối thiểu để đổi (0–10000)','equip.minScoreGain','number');
 }
 const books=section(parent,'Sách học skill','Chỉ dùng sách trong danh sách trắng hoặc cặp sách → skill đã xác nhận cho cùng phái và giới tính. Chờ skill mới; không có kết quả thì khoá cuốn đó.');field(books,'Tự học skill từ sách','combat.autoLearn','checkbox');
 const schoolOptions=Array.from({length:7},(_,i)=>[i,schoolLabel(i)]);
 for(let i=0;i<current.combat.books.length;i++){const row=grid(section(books,'Sách '+(i+1))),prefix='combat.books.'+i;selectItem(row,'Sách',prefix+'.item');field(row,'Cấp tối thiểu',prefix+'.minLevel','number');field(row,'Phái',prefix+'.school','number',schoolOptions);field(row,'Giới tính',prefix+'.gender','number',[[0,'0 · theo client'],[1,'1 · theo client'],[2,'Cả hai']]);const desc=catalogOf(current.account.server)?.items?.find(it=>it.id===get(current,prefix+'.item'))?.description;if(desc)row.append(el('p',desc,'hint'));const del=el('button','Xoá sách');del.type='button';del.onclick=()=>{current.combat.books.splice(i,1);featureFields();};row.append(del);}
 const add=el('button','Thêm sách vào danh sách trắng');add.type='button';add.disabled=current.combat.books.length>=100;add.onclick=()=>{current.combat.books.push({item:0,minLevel:1,school:current.newCharacter.school||slots.find(s=>s.id===current.slot)?.snapshot?.school||0,gender:2});featureFields();};books.append(add);
 const observed=section(parent,'Dữ liệu đã ghi nhận','Mở Chức năng app → Điều khiển app → Ghi nhận, rồi thao tác mỗi lần một món. Dữ liệu tách riêng từng server; không tự chuyển sang server khác.');
 const show=el('button','Xem dữ liệu ghi nhận'),clear=el('button','Bỏ khoá các item đã lỗi','secondary');show.type=clear.type='button';show.onclick=()=>busy(show,'Đang đọc…',async()=>{try{const data=await api('observed/'+encodeURIComponent(current.account.server));const summary=el('div');summary.append(el('p',(data.shops?.length||0)+' hàng cửa hàng · '+(data.books?.length||0)+' sách → skill · '+(data.equipment?.length||0)+' món đã mặc'));for(const kind of ['shops','books','equipment','blocked'])for(const row of data[kind]||[])summary.append(el('p','#'+row.item+' · '+(row.currency?row.currency+' '+row.price:row.skill!==undefined?'skill #'+row.skill:row.action||'đã mặc')+(row.reason?' · '+(actionReasons[row.reason]||row.reason):'')));observed.append(summary);}catch(e){report(e,'panelError');}});clear.onclick=()=>busy(clear,'Đang bỏ khoá…',async()=>{try{await api('observed/'+encodeURIComponent(current.account.server)+'/clear-blocks','POST',{});$('panelError').textContent='Đã bỏ khoá; chỉ thử lại sau khi bạn đã kiểm tra nguyên nhân.';}catch(e){report(e,'panelError');}});observed.append(show,clear);
}
function purchaseLimits(parent,prefix){for(const [label,key] of [['Trần giá yên / món','maxUnitPrice'],['Yên dự trữ','reserveYen']])field(parent,label,prefix+'.'+key,'number');}
function pointTemplateControls(parent){
 const label=el('label','Mẫu tiềm năng theo phái'),school=el('select');for(let i=0;i<=6;i++){const o=el('option',schoolLabel(i));o.value=String(i);school.append(o);}school.value=String(slots.find(s=>s.id===current.slot)?.snapshot?.school||current.newCharacter.school||0);label.append(school);parent.append(label);
 for(const [title,save] of [['Lưu mẫu tiềm năng',true],['Nạp mẫu tiềm năng',false]]){const b=el('button',title,'secondary');b.type='button';b.onclick=()=>busy(b,'Đang xử lý…',async()=>{const profile=current;try{const plan=await api('point-templates/'+encodeURIComponent(profile.account.server)+'/'+school.value,save?'PUT':'GET',save?profile.points.potentialPlan:undefined);if(!save&&current===profile){profile.points.potentialPlan=plan;featureFields();}}catch(e){report(e,'panelError');}});parent.append(b);}
}
function progressionAssistance(parent){
 const peers=slots.filter(s=>s.id!==current.slot&&s.role==='GRINDER'&&s.server===current.account.server),select=el('select');for(const s of peers){const o=el('option','Ô '+s.id);o.value=s.id;select.append(o);}if(peers.length)select.value=peers[0].id;
 const copy=el('button','Chép bảng từ ô khác','secondary');copy.type='button';copy.disabled=!peers.length;copy.onclick=()=>busy(copy,'Đang chép…',async()=>{const profile=current;try{const other=await api('slots/'+select.value+'/profile');if(current===profile&&other.account.server===profile.account.server){profile.progression.bands=JSON.parse(JSON.stringify(other.progression.bands));featureFields();}}catch(e){report(e,'panelError');}});parent.append(select,copy);
 const context=el('select'),contexts=new Map((mapMeasurements[current.account.server]?.rows||[]).filter(row=>/^[a-f0-9]{64}$/.test(row.fingerprint||'')).map(row=>[row.fingerprint,row.configLabel]));for(const [id,label] of contexts){const o=el('option',label);o.value=id;context.append(o);}if(contexts.size)context.value=contexts.keys().next().value;
 const max=el('input'),minutes=el('input');max.type=minutes.type='number';max.value='2';minutes.value='10';max.min='0';max.max='60';minutes.min='2';const deathLabel=el('label','Chết/giờ tối đa'),timeLabel=el('label','Số phút đo tối thiểu');deathLabel.append(max);timeLabel.append(minutes);
 const propose=el('button','Đề xuất bảng từ số liệu','secondary');propose.type='button';propose.disabled=!contexts.size;propose.onclick=()=>busy(propose,'Đang tổng hợp…',async()=>{const profile=current;try{const data=await api('map-stats/'+encodeURIComponent(profile.account.server)+'/propose','POST',{fingerprint:context.value,maxDeathsPerHour:Number(max.value),minMinutes:Number(minutes.value)});if(current!==profile)return;const preview=section(parent,'Bảng đề xuất — cần bạn duyệt','Chỉ các khung đủ số liệu trong cùng nhóm cấu hình; không tự lưu hay đổi ô đang chạy.');for(const band of data.bands)preview.append(el('p','Cấp '+band.minLevel+'–'+band.maxLevel+' → '+(nameOf(profile.account.server,'maps',band.map)||'Map '+band.map)));if(!data.bands.length)preview.append(el('p','Chưa có khung nào đủ điều kiện.'));const apply=el('button','Dùng bảng đề xuất');apply.type='button';apply.disabled=!data.bands.length;apply.onclick=()=>{profile.progression.bands=data.bands;featureFields();};preview.append(apply);}catch(e){report(e,'panelError');}});parent.append(context,deathLabel,timeLabel,propose);
}
function recordLabel(record){if(!record)return 'Chưa ghi nhận';return ({OFF:'Đang tắt',READY:'Sẵn sàng ghi nhận',WAITING_RESULT:'Đang chờ kết quả — chưa thao tác món khác',BOOK_CONFIRMED:'Đã xác nhận sách → skill',EQUIP_CONFIRMED:'Đã xác nhận mặc đồ',BUY_CONFIRMED:'Đã xác nhận mua'}[record.status]||errorMessages[record.status]||record.status);}
$('appRecord').onclick=()=>{if(!appView?.control)return;return appTask(async(id,request)=>{const view=await api('slots/'+id+'/app','POST',{op:'record',enabled:!appView.observation?.enabled});if(current?.slot===id&&request===appRequest)renderApp(view);});};
function buffSkillList(parent,title,skills,value,save,allowAll=true){
 const sectionNode=section(parent,title,'Bỏ chọn Tất cả để tùy chỉnh. Kéo thả hoặc dùng ↑ ↓ để đổi thứ tự ưu tiên.');
 const all=!Array.isArray(value),ids=all?skills.map(s=>s.id):[...value];
 const change=v=>{save(v);featureFields();};
 if(allowAll){
  const label=el('label',undefined,'check'),toggle=el('input');toggle.type='checkbox';toggle.checked=all;
  toggle.onchange=()=>change(toggle.checked?'ALL_BUFF':ids);
  label.append(toggle,el('span','Tất cả skill đã học'));sectionNode.append(label);
 }
 if(!skills.length)sectionNode.append(el('p','Vào game để xem skill đã học.','hint'));
 const move=(from,to)=>{
  if(from===to||from<0||to<0||from>=ids.length||to>=ids.length)return;
  const list=[...ids];list.splice(to,0,list.splice(from,1)[0]);change(list);
 };
 let dragging=-1;
 for(const id of new Set([...ids,...skills.map(s=>s.id)])){
  const skill=skills.find(s=>s.id===id),index=ids.indexOf(id),row=el('div',undefined,'inline-actions');
  const label=el('label',undefined,'check'),toggle=el('input');toggle.type='checkbox';toggle.checked=index>=0;
  toggle.onchange=()=>change(toggle.checked?[...ids,id]:ids.filter(i=>i!==id));
  label.append(toggle,el('span',(skill?.name||'Skill')+' · ID '+id));row.append(label);
  if(index>=0&&!all){
   row.draggable=true;row.ondragstart=ev=>{dragging=index;ev.dataTransfer.setData('text/plain',String(id));};
   row.ondragover=ev=>ev.preventDefault();row.ondrop=ev=>{ev.preventDefault();move(dragging,index);};row.ondragend=()=>dragging=-1;
   for(const [step,symbol] of [[-1,'↑'],[1,'↓']]){
    const b=el('button',symbol,'secondary');b.type='button';b.disabled=index+step<0||index+step>=ids.length;
    b.title=(step<0?'Nâng':'Hạ')+' ưu tiên ID '+id;b.onclick=()=>move(index,index+step);row.append(b);
   }
  }
  sectionNode.append(row);
 }
}
function targetCheckboxes(parent){
 const g=section(parent,'Các ô mục tiêu (cùng server)','Bỏ trống để dùng tên hoặc trưởng nhóm. Chọn ô cùng server để theo dõi vị trí và hiệu ứng.');
 const selected=current.buff.targetSlots||[],peers=slots.filter(s=>s.id!==current.slot&&s.server===current.account.server),list=el('div',undefined,'target-list');
 if(!peers.length)g.append(el('p','Chưa có ô khác cùng server. Tạo và lưu ô mục tiêu trước.','hint'));
 for(const peer of peers){
  const label=el('label',undefined,'check'),input=el('input');
  input.type='checkbox';input.checked=selected.includes(peer.id);input.dataset.targetSlot=peer.id;
  input.onchange=()=>{current.buff.targetSlots=input.checked?[...new Set([...current.buff.targetSlots,peer.id])]:current.buff.targetSlots.filter(id=>id!==peer.id);current.buff.targetSlot='';if(input.checked){current.buff.returnAfterBuff=true;const station=document.querySelector('[data-path="buff.returnAfterBuff"]');if(station)station.checked=true;}else if(current.buff.perTarget)delete current.buff.perTarget[peer.id];if(tab==='Nhóm / Buff')featureFields();};
  label.append(input,el('span','Ô '+peer.id+' · '+(peer.snapshot.characterName||peer.id)));list.append(label);
 }
 if(peers.length)g.append(list);
 const invalid=selected.filter(id=>!peers.some(s=>s.id===id));
 if(invalid.length){const actions=el('div',undefined,'inline-actions');for(const id of invalid){const button=el('button','Bỏ Ô '+id+' (khác server / không còn tồn tại)','secondary');button.type='button';button.onclick=()=>{current.buff.targetSlots=current.buff.targetSlots.filter(slot=>slot!==id);if(current.buff.perTarget)delete current.buff.perTarget[id];featureFields();};actions.append(button);}g.append(actions);}
}
function closePanel(){if(panelBusy||appBusy)return;setZoom(false);$('panel').hidden=true;$('shade').hidden=true;clearInterval(frameTimer);frameTimer=null;if(frameUrl){URL.revokeObjectURL(frameUrl);frameUrl=null;}current=null;appView=null;appRequest++;}
// Game view: frames per second (remembered in this browser) and a zoom that fills the screen without distortion.
const FPS_OPTIONS=[1,2,5,10,15];
const SCREEN_OPTIONS=[['176x220','176×220 · gốc (nhỏ nhất)'],['240x320','240×320'],['360x640','360×640 · dọc'],['480x640','480×640 · dọc'],['480x800','480×800 · dọc'],['640x360','640×360 · ngang'],['800x480','800×480 · ngang'],['1280x720','1280×720 · ngang, rộng nhất']];
let fps=(()=>{try{const v=Number(globalThis.localStorage?.getItem('nso.farm.fps'));return FPS_OPTIONS.includes(v)?v:2;}catch{return 2;}})();
function frameInterval(){return Math.round(1000/fps);}
function restartFrames(){if(frameTimer){clearInterval(frameTimer);frameTimer=setInterval(updateFrame,frameInterval());}}
function fpsNote(){$('fpsNote').textContent='Frame cập nhật '+fps+' lần/giây khi worker đang chạy'+(fps>5?' · FPS cao tốn CPU của máy và worker hơn.':'.');}
function setFps(value){if(!FPS_OPTIONS.includes(value))return;fps=value;try{globalThis.localStorage?.setItem('nso.farm.fps',String(value));}catch{}fpsNote();restartFrames();}
let fpsReady=false;
function fpsControl(){if(fpsReady)return;fpsReady=true;const select=$('fps');select.replaceChildren(...FPS_OPTIONS.map(v=>{const o=el('option',v+' FPS'+(v===2?' (mặc định)':''));o.value=String(v);return o;}));select.value=String(fps);select.onchange=()=>setFps(Number(select.value));fpsNote();}
let isZoomed=false;
function zoomed(){return isZoomed;}
function setZoom(on){const stage=$('gameStage');if(on===isZoomed)return;isZoomed=on;stage.classList.toggle('zoomed',on);
 if(on){stage.requestFullscreen?.().catch(()=>{});}else if(document.fullscreenElement){document.exitFullscreen?.().catch(()=>{});}}
$('zoom').onclick=()=>setZoom(true);$('unzoom').onclick=()=>setZoom(false);$('gameFrame').ondblclick=()=>setZoom(!zoomed());
document.addEventListener('fullscreenchange',()=>{if(!document.fullscreenElement&&isZoomed){isZoomed=false;$('gameStage').classList.remove('zoomed');}});
$('close').onclick=closePanel;$('shade').onclick=closePanel;document.addEventListener('keydown',e=>{if(e.key!=='Escape')return;if(zoomed()){setZoom(false);return;}closePanel();});
async function save(){if(!current)return;const id=current.slot,currentProfile=current;if($('password').value&&slots.some(s=>s.id===id&&s.desired))throw Error('STOP_BEFORE_CHANGING_ACCOUNT');const saved=await api('slots/'+id+'/profile','PUT',currentProfile);current=saved;slotIsNew=false;const password=$('password').value;if(password){try{await api('slots/'+id+'/credentials','PUT',{password});}finally{$('password').value='';}}slots=await api('slots');render();}
$('prepareP5').onclick=()=>panelAction($('prepareP5'),'Đang kiểm tra…',async()=>{await save();const review=await api('slots/'+current.slot+'/prepare-p5','POST');$('p5Review').textContent=JSON.stringify(review,null,2);});
$('save').onclick=()=>panelAction($('save'),'Đang lưu…',save);
$('start').onclick=()=>panelAction($('start'),'Đang khởi động…',async()=>{await save();await api('slots/'+current.slot+'/start','POST');slots=await api('slots');});
$('stop').onclick=()=>panelAction($('stop'),'Đang dừng…',async()=>{await api('slots/'+current.slot+'/stop','POST');slots=await api('slots');});
if($('cloneSlot'))$('cloneSlot').onclick=()=>{
 if(viewer||!current||panelBusy||appBusy)return;
 let n=1;while(slots.some(s=>s.id===String(n).padStart(2,'0')))n++;
 if(slots.length>=16){$('panelError').textContent=errorMessages.SLOT_LIMIT_16;return;}
 const newId=String(n).padStart(2,'0'),srcId=current.slot;
 const copy=JSON.parse(JSON.stringify(current));
 copy.slot=newId;copy.owner='';
 copy.account={...copy.account,accountRef:'',username:'',characterName:'',passwordRef:'keychain:nso/slot-'+newId};
 if(Array.isArray(copy.buff?.targetSlots))copy.buff.targetSlots=copy.buff.targetSlots.filter(id=>id!==newId);
 if(copy.buff?.perTarget)delete copy.buff.perTarget[newId];
 clearError();$('p5Review').textContent='';
 current=copy;slotIsNew=true;if($('quickSetup'))$('quickSetup').open=true;selectedPreset=inferPresetForProfile(current,null);
 presetNotice='Đã nhân bản cài đặt từ Ô '+srcId+' sang Ô '+newId+'. Nhập Tài khoản + Mật khẩu mới rồi bấm Lưu.';
 $('panelTitle').textContent='Ô '+newId+' (nhân bản)';
 renderPresetBox();accountFields();featureTabs();featureFields();showGame(false);
};
$('delete').onclick=()=>{if(!current||panelBusy||!confirm('Xoá ô '+current.slot+'? Cấu hình của ô sẽ bị xoá.'))return;let deleted=false;panelAction($('delete'),'Đang xoá…',async()=>{await api('slots/'+current.slot,'DELETE');deleted=true;slots=await api('slots');}).then(()=>{if(deleted)closePanel();});};
function hideLogs(){if($('logs'))$('logs').hidden=true;if($('logsTab')?.classList)$('logsTab').classList.remove('selected');}
function showGame(game){if(appBusy)return;hideLogs();$('save').hidden=false;$('app').hidden=true;$('appTab').classList.remove('selected');$('settings').hidden=game;$('game').hidden=!game;$('settingsTab').classList.toggle('selected',!game);$('gameTab').classList.toggle('selected',game);clearInterval(frameTimer);frameTimer=null;if(!game)setZoom(false);if(game){fpsControl();updateFrame();frameTimer=setInterval(updateFrame,frameInterval());}}
async function updateFrame(){if(loadingFrame||!current||(!$('app').hidden&&$('clientPreview')?.hidden))return;loadingFrame=true;const id=current.slot,target=$('app').hidden?$('gameFrame'):$('appFrame');try{const r=await fetch('/api/slots/'+id+'/frame',{headers:{Authorization:authHeader()}});if(!r.ok)throw Error('Frame chưa có; hãy bắt đầu ô.');const blob=await r.blob();if(current?.slot!==id)return;const url=URL.createObjectURL(blob);target.src=url;if(frameUrl)URL.revokeObjectURL(frameUrl);frameUrl=url;}catch(e){target.alt=e.message;}finally{loadingFrame=false;}}
$('settingsTab').onclick=()=>showGame(false);$('gameTab').onclick=()=>showGame(true);

const EVENT_INFO={
 PROXY_FAILOVER:['Đổi proxy dự phòng','PROXY'],PROXY_CREDENTIALS_REQUIRED:['Thiếu mật khẩu proxy','PROXY'],
 REST_STARTED:['Bắt đầu nghỉ','CONNECT'],REST_ENDED:['Hết giờ nghỉ','CONNECT'],
 IN_GAME:['Vào game thành công','CONNECT'],DISCONNECTED:['Mất kết nối','CONNECT'],MAINTENANCE_STARTED:['Server bắt đầu bảo trì','CONNECT'],MAINTENANCE_ENDED:['Server hết bảo trì','CONNECT'],SERVER_UNREACHABLE_STARTED:['Không kết nối được server','CONNECT'],SERVER_REACHABLE:['Đã kết nối lại được server','CONNECT'],PROXY_DOWN:['Proxy bị ngắt','PROXY'],PROXY_AUTH_FAILED:['Proxy sai tài khoản/mật khẩu','PROXY'],ERROR:['Ô dừng do lỗi','CONNECT'],
 FAN_HP_LOSS:['Quạt mất HP','COMBAT'],MARKED_SALES:['Bán món đánh dấu','ITEM'],DIED:['Nhân vật bị chết','COMBAT'],REVIVED:['Đã hồi sinh','COMBAT'],REVIVE_TIMEOUT:['Quạt hồi sinh quá hạn · về làng','COMBAT'],REVIVE_FAILED:['Hồi sinh thất bại','COMBAT'],DEATH_LIMIT:['Đạt giới hạn chết trong giờ','COMBAT'],LEVEL_UP:['Lên cấp mới','COMBAT'],POINTS_SPENT:['Đã tự cộng điểm','COMBAT'],POINTS_PAUSED:['Tạm dừng tự cộng điểm','COMBAT'],
 DAILY_STARTED:['Bắt đầu NV hằng ngày','QUEST'],DAILY_FINISHED:['Xong NV hằng ngày','QUEST'],TA_THU_STARTED:['Bắt đầu Tà Thú','QUEST'],TA_THU_FINISHED:['Xong Tà Thú','QUEST'],MAIN_QUEST_STARTED:['Bắt đầu NV đầu game','QUEST'],MAIN_QUEST_FINISHED:['Xong NV đầu game','QUEST'],MAP_PROGRESSED:['Chuyển map theo cấp','QUEST'],MAP_LOWERED:['Lùi map do chết nhiều','QUEST'],PROGRESSION_FAILED:['Không tới được map lên cấp','QUEST'],SCHOOL_SELECTION_REQUIRED:['Chờ chọn phái','QUEST'],SCHOOL_SELECTED:['Đã chọn phái','QUEST'],
 BAG_FULL:['Hành trang đầy','ITEM'],POTION_LOW:['Sắp hết bình HP/MP','ITEM'],FOOD_BOUGHT:['Đã mua thức ăn','ITEM'],BUY_OK:['Mua vật phẩm thành công','ITEM'],BUY_BLOCKED:['Tạm khoá mua vật phẩm','ITEM'],BOOK_USED:['Đã học sách kỹ năng','ITEM'],BOOK_BLOCKED:['Tạm khoá sách kỹ năng','ITEM'],EQUIP_OK:['Đã thay trang bị mới','ITEM'],EQUIP_BLOCKED:['Tạm khoá mặc trang bị','ITEM'],
 FORGE_STARTED:['Bắt đầu auto đập đồ','ITEM'],FORGE_SUCCESS:['Đập đồ thành công','ITEM'],FORGE_FAILED:['Đập đồ thất bại','ITEM'],FORGE_FINISHED:['Kết thúc auto đập đồ','ITEM']
};
function formatLogDetail(ev){
 const d=ev.detail||{},parts=[];
 if(d.level!==undefined)parts.push('Cấp '+d.level);
 if(d.from!==undefined&&d.to!==undefined)parts.push((ev.code==='PROXY_FAILOVER'?'Proxy ':'Map ')+d.from+' → '+d.to);
 else if(d.map!==undefined)parts.push('Map '+d.map+(d.zone!==undefined?' khu '+d.zone:''));
 if(d.bagFree!==undefined&&d.bagSize!==undefined)parts.push('Còn '+d.bagFree+'/'+d.bagSize+' ô');
 if(d.deaths!==undefined)parts.push(d.deaths+' lần/giờ');
 if(d.points!==undefined)parts.push('+'+d.points+' điểm');
 if(d.school!==undefined)parts.push(schoolName(d.school));
 if(d.item!==undefined)parts.push('Item #'+d.item);
 if(d.skill!==undefined)parts.push('Skill #'+d.skill);
 if(d.result)parts.push(dailyResults[d.result]||taThuResults[d.result]||actionReasons[d.result]||d.result);
 if(d.error)parts.push(errorMessages[d.error]||d.error);
 return parts.join(' · ');
}
function renderLogs(){
 const rows=$('logRows'),status=$('logStatus');if(!rows?.replaceChildren)return;
 rows.replaceChildren();
 const filtered=logEvents.filter(ev=>logFilter==='ALL'||(EVENT_INFO[ev.code]?.[1]||'CONNECT')===logFilter);
 if(status)status.textContent=filtered.length+' / '+logEvents.length+' sự kiện';
 if(!filtered.length){rows.append(el('p','Chưa có sự kiện phù hợp.','hint'));return;}
 const tz=daemonTime.timeZone||undefined;
 for(const ev of [...filtered].reverse()){
  const info=EVENT_INFO[ev.code]||[ev.code,'CONNECT'];
  const isErr=['ERROR','PROXY_DOWN','PROXY_AUTH_FAILED','REVIVE_FAILED','PROGRESSION_FAILED'].includes(ev.code);
  const isWarn=['DIED','DEATH_LIMIT','BAG_FULL','POTION_LOW','DISCONNECTED','POINTS_PAUSED'].includes(ev.code);
  const row=el('div',undefined,'log-row'+(isErr?' error':isWarn?' warn':''));
  const main=el('div',undefined,'log-main');
  main.append(el('strong',info[0]));
  const detail=formatLogDetail(ev);if(detail)main.append(el('span',detail,'hint'));
  let timeStr='';try{timeStr=new Intl.DateTimeFormat('vi-VN',{timeZone:tz,hour:'2-digit',minute:'2-digit',second:'2-digit',day:'2-digit',month:'2-digit'}).format(new Date(ev.at));}catch{timeStr=String(ev.at);}
  row.append(main,el('span',timeStr,'log-time'));
  rows.append(row);
 }
}
let logRequest=0,chartRequest=0;
async function refreshLogs(id){
 const request=++logRequest;
 try{
  const rows=await api('slots/'+id+'/events');
  if(request!==logRequest||current?.slot!==id||$('logs')?.hidden)return;
  logEvents=rows;renderLogs();
 }catch(e){if(request===logRequest&&current?.slot===id)report(e,'panelError');}
}
function seriesPoints(rows,key,start,end){
 const points=rows.filter(row=>Number.isFinite(row[key]));
 const values=points.map(row=>row[key]),lo=Math.min(...values),hi=Math.max(...values);
 return points.map(row=>({time:row.at,value:row[key],x:4+312*(row.at-start)/Math.max(1,end-start),y:hi===lo?40:75-70*(row[key]-lo)/(hi-lo)}));
}
function renderCharts(rows,hours){
 const host=$('charts');if(!host?.replaceChildren)return;
 host.replaceChildren();
 if(!rows.length){host.append(el('p','Chưa có dữ liệu trong khoảng này.','hint'));return;}
 const end=Date.now(),start=end-hours*3600000;
 const svgNode=(tag,attrs)=>{const node=document.createElementNS('http://www.w3.org/2000/svg',tag);
  for(const [k,v] of Object.entries(attrs))node.setAttribute(k,String(v));return node;};
 const stamp=at=>new Date(at).toLocaleString('vi-VN',{timeZone:daemonTime.timeZone||undefined,day:'2-digit',month:'2-digit',hour:'2-digit',minute:'2-digit'});
 for(const [key,title] of [['exp','EXP'],['level','Cấp'],['yen','Yên'],['deaths','Lần chết'],['onlineSeconds','Online (phút)'],['rssKb','RAM (MiB)']]){
  const points=seriesPoints(rows,key,start,end);if(!points.length)continue;
  const format=v=>key==='onlineSeconds'?Math.round(v/60):key==='rssKb'?(v/1024).toFixed(1):fmt(v);
  const box=el('div',undefined,'chart'),svg=svgNode('svg',{viewBox:'0 0 320 80',role:'img','aria-label':title});
  const summary=['deaths','onlineSeconds'].includes(key)?points.reduce((sum,p)=>sum+p.value,0):points.at(-1).value;
  box.append(el('strong',title+' · '+format(summary)));
  let last=-Infinity,path='';
  for(const p of points){
   path+=(p.time-last>(hours===24?300000:3600000)?'M':'L')+p.x+' '+p.y;last=p.time;
   const circle=svgNode('circle',{cx:p.x,cy:p.y,r:2}),hint=svgNode('title',{});
   hint.textContent=stamp(p.time)+' · '+format(p.value);circle.append(hint);svg.append(circle);
  }
  svg.append(svgNode('path',{d:path,fill:'none',stroke:'currentColor','stroke-width':1.5}));
  box.append(svg,el('small',stamp(start)+' — '+stamp(end),'hint'));host.append(box);
 }
}
async function loadHistory(){
 if(!current||!$('charts'))return;
 const request=++chartRequest,id=current.slot,hours=Number($('historyHours')?.value)||24;
 $('charts').replaceChildren(el('p','Đang tải lịch sử…'));
 try{
  const rows=await api('slots/'+id+'/metrics?hours='+hours);
  if(request===chartRequest&&current?.slot===id)renderCharts(rows,hours);
 }catch(e){if(request===chartRequest&&current?.slot===id)$('charts').replaceChildren(el('p',errorMessages[e.message]||'Không tải được lịch sử.'));}
}
if($('historyHours'))$('historyHours').onchange=loadHistory;
async function showLogs(){
 if(appBusy||panelBusy||!current)return;
 setZoom(false);clearInterval(frameTimer);frameTimer=null;
 $('save').hidden=true;$('settings').hidden=true;$('game').hidden=true;$('app').hidden=true;
 if($('logs'))$('logs').hidden=false;
 $('settingsTab').classList?.remove('selected');$('gameTab').classList?.remove('selected');$('appTab').classList?.remove('selected');$('logsTab')?.classList?.add('selected');
 if($('logStatus'))$('logStatus').textContent='Đang tải nhật ký…';
 logEvents=[];$('logRows')?.replaceChildren?.();
 await Promise.all([refreshLogs(current.slot),loadHistory()]);
}
if($('logsTab'))$('logsTab').onclick=()=>showLogs();
if($('logRefresh'))$('logRefresh').onclick=()=>showLogs();
if($('logFilter'))$('logFilter').onchange=e=>{logFilter=e.target.value;renderLogs();};

function renderGuide(){
 const body=$('guideBody');if(!body?.replaceChildren)return;
 body.replaceChildren();
 const s1=el('section',undefined,'guide-card');
 s1.append(el('h3','1. Khởi tạo nhanh trong 3 bước cho người mới'));
 const ol=el('ol');
 for(const txt of [
  'Bấm “+ Thêm ô”: hệ thống tự nạp cấu hình Cày chay chuẩn (tự ăn thức ăn, tự cộng điểm/skill, Remap, lịch NV ngày & Tà Thú).',
  'Chọn đúng Hệ phái của nhân vật ở khung “Cấu hình nhanh theo phái”, chọn Server, nhập Tên tài khoản và Mật khẩu game.',
  'Bấm “Lưu” → “Bắt đầu”. Với Quạt Buff, mở tab “Nhóm / Buff” và tick các ô Đánh quái cùng server để Quạt tự phục vụ.'
 ])ol.append(el('li',txt));
 s1.append(ol);body.append(s1);

 const s2=el('section',undefined,'guide-card');
 s2.append(el('h3','2. Bảng tham khảo cộng điểm Cày chay theo 6 phái NSO'));
 const tbl=el('table',undefined,'guide-table'),th=el('thead'),hr=el('tr');
 for(const h of ['Phái (ID)','Hệ','Tỉ lệ mặc định','Ghi chú treo máy'])hr.append(el('th',h));
 th.append(hr);const tb=el('tbody');
 for(const row of [
  [1,'1 · Kiếm (Hirosaki)','Ngoại','65 SM · 20 TP · 15 TL','Đánh đơn nhanh, hợp săn Tà Thú'],
  [2,'2 · Tiêu (Hirosaki)','Nội','70 CK · 15 TP · 15 TL','Dọn quái cụm nhanh, nên mở tầm nhặt 300px'],
  [3,'3 · Kunai (Ookaza)','Ngoại','70 SM · 10 TP · 20 TL','Khuyên dùng cày chay: dame tay ổn định, ít tốn bình'],
  [4,'4 · Cung (Ookaza)','Nội','70 CK · 15 TP · 15 TL','Đứng xa tỉa quái an toàn, nhặt rộng 300px'],
  [5,'5 · Đao (Haruna)','Ngoại','65 SM · 10 TP · 25 TL','Máu dày nhất, treo 24/7 cực kỳ ít tốn bình'],
  [6,'6 · Quạt (Haruna)','Nội','Buff / 70 CK solo','Quạt Buff nuôi team tự hồi sinh & về cột khu']
 ]){const tr=el('tr'),schoolCell=el('td'),wrap=el('span',undefined,'guide-school');wrap.append(imgEl(SCHOOL_ASSETS[row[0]],row[1],'guide-avatar'),el('span',row[1]));schoolCell.append(wrap);tr.append(schoolCell);for(const c of row.slice(2))tr.append(el('td',c));tb.append(tr);}
 tbl.append(th,tb);s2.append(tbl);body.append(s2);

 const s3=el('section',undefined,'guide-card');
 s3.append(el('h3','3. Mẹo cày chay 24/7 không tốn xu/lượng'));
 const ul=el('ul');
 for(const txt of [
  'Thức ăn mua tự động bằng yên chỉ hỗ trợ cấp ≤ 50 (mặc định cấp 30). Nếu nhân vật dưới cấp 30, hạ cấp thức ăn xuống 10 hoặc 20 trong tab Tính năng để ăn được ngay.',
  'Bật “Giới hạn chết = 10 lần/giờ → Dừng đánh quái” để tránh treo ở map quá sức làm tụt EXP và hao bình.',
  'Bật Thông báo Telegram/Discord để nhận cảnh báo ngay khi đầy hành trang, hết bình hoặc lỗi kết nối.',
  'Khi muốn nâng cấp đồ hoặc làm nhiệm vụ tay, vào tab “Chức năng app” → “Điều khiển app”; xong thì bấm “Trở lại farm / buff”.'
 ])ul.append(el('li',txt));
 s3.append(ul);body.append(s3);
}
if($('guideOpen'))$('guideOpen').onclick=()=>{renderGuide();$('guide').showModal?.();};
if($('guideClose'))$('guideClose').onclick=()=>$('guide').close?.();

async function proxyRows(){proxies=await api('proxies');const rows=$('proxyRows');rows.replaceChildren();for(const [id,p] of Object.entries(proxies)){const row=el('div',undefined,'proxy-row');row.append(el('span',id+' · '+p.host+':'+p.port+' · '+(p.used??0)+'/'+p.maxSlots+' ô'+(p.suspectUntil>Date.now()?' · nghi lỗi tới '+new Date(p.suspectUntil).toLocaleTimeString('vi-VN',{timeZone:daemonTime.timeZone||undefined}):'')));const b=el('button','Xoá','danger');if(deletingProxies.has(id)){b.disabled=true;b.classList.add('busy');b.textContent='Đang xoá…';}b.onclick=()=>{if(deletingProxies.has(id)||!confirm('Xoá proxy '+id+'?'))return;deletingProxies.add(id);proxyTask(b,'Đang xoá…',async()=>{try{await api('proxies/'+id,'DELETE');}catch(e){report(e,'proxyError');}finally{deletingProxies.delete(id);}try{await proxyRows();render();}catch(e){report(e,'proxyError');}});};row.append(b);rows.append(row);}}
/* The dialog stays open while a proxy request runs, so its result and errors are never shown into a closed dialog. */
let proxyBusy=0;const deletingProxies=new Set();
function proxyTask(button,label,fn){proxyBusy++;$('proxyClose').disabled=true;return busy(button,label,fn).finally(()=>{if(!--proxyBusy)$('proxyClose').disabled=false;});}
$('proxies').addEventListener('cancel',e=>{if(proxyBusy)e.preventDefault();});
$('proxySettings').onclick=()=>busy($('proxySettings'),'Đang tải…',async()=>{try{await proxyRows();$('proxies').showModal();}catch(e){report(e);}});$('proxyClose').onclick=()=>{if(!proxyBusy)$('proxies').close();};$('proxyForm').onsubmit=e=>{e.preventDefault();const form=e.target,p=new FormData(form),id=p.get('id');$('proxyError').textContent='';const submit=form.querySelector('button');proxyTask(submit,'Đang lưu…',async()=>{for(const input of form.elements)if(input!==submit)input.readOnly=true;try{await api('proxies/'+id,'PUT',{host:p.get('host'),port:Number(p.get('port')),username:p.get('username'),maxSlots:Number(p.get('maxSlots'))});if(p.get('password'))await api('proxies/'+id+'/credentials','PUT',{password:p.get('password')});form.elements.password.value='';await proxyRows();render();}catch(err){report(err,'proxyError');}finally{for(const input of form.elements)input.readOnly=false;}});};

// Project the actual PC menu/forms into HTML. The worker owns command IDs, validation and stale-view checks.
let appView=null,appBusy=false,appRequest=0,pendingAppEntry='menu';
let appCatalog=[];
function appEntries(entries=appCatalog){
 if(entries.length)appCatalog=entries;
 const select=$('appEntry');select.replaceChildren();
 for(const item of entries){const option=el('option',item.label);option.value=item.id;select.append(option);}select.value=pendingAppEntry;
}
async function appTask(fn){
 if(appBusy||panelBusy||!current)return;appBusy=true;const id=current.slot,request=++appRequest;
 $('appError').textContent='';$('appView').inert=true;$('appKeys').inert=true;
 for(const key of ['appEnable','appResume','appRefresh','appEntry','save','start','stop','cloneSlot','delete','close'])if($(key))$(key).disabled=true;
 try{await fn(id,request);}catch(e){if(current?.slot===id&&request===appRequest)report(e,'appError');}
 finally{appBusy=false;$('appView').inert=false;$('appKeys').inert=false;
  for(const key of ['appEnable','appResume','appRefresh','save','cloneSlot','delete','close'])if($(key))$(key).disabled=false;
  $('appEntry').disabled=!appView?.control;render();}
}
async function showApp(entry='menu'){
 if(appBusy||panelBusy||!current)return;hideLogs();appKeys();pendingAppEntry=entry;appView=null;renderApp({control:false,entries:appCatalog});$('appStatus').textContent='Đang đọc trạng thái app…';$('appError').textContent='';
 $('app').hidden=false;$('settings').hidden=true;$('game').hidden=true;$('save').hidden=true;
 $('appTab').classList.add('selected');$('gameTab').classList.remove('selected');$('settingsTab').classList.remove('selected');
 setZoom(false);clearInterval(frameTimer);frameTimer=setInterval(updateFrame,frameInterval());updateFrame();
 await appTask(async(id,request)=>{
  const view=await api('slots/'+id+'/app');if(current?.slot!==id||request!==appRequest)return;
  renderApp(view);
  if(view.control)await appOpen(id,entry,request);
 });
}
async function appOpen(id,entry,request){
 const view=await api('slots/'+id+'/app','POST',{op:'open',entry});
 if(current?.slot===id&&request===appRequest){pendingAppEntry=entry;renderApp(view);updateFrame();}
}
function appValues(){
 const values={};for(const field of appView?.fields||[]){
  if(field.type==='input'&&!field.readOnly){const input=document.querySelector('[data-app-input="'+field.id+'"]');if(input&&(!field.password||input.value))values[field.id]=input.value;}
  if(field.type==='choice'){const select=document.querySelector('[data-app-select="'+field.id+'"]');values[field.id]=field.options.map((_,index)=>select?Number(select.value)===index:!!document.querySelector('[data-app-choice="'+field.id+'-'+index+'"]')?.checked);}
 }return values;
}
function appSubmit(operation,action){
 const revision=appView?.revision,values=action&&[2,3,7].includes(action.commandType)?{}:appValues();
 return appTask(async(id,request)=>{
  const view=await api('slots/'+id+'/app','POST',{op:operation,revision,values,...(action?{action:action.id}:{})});
  if(current?.slot===id&&request===appRequest){renderApp(view);updateFrame();}
 });
}
function clientQuickLinks(view){
 const box=$('clientQuick');if(!box?.replaceChildren)return;
 box.replaceChildren();
 const group=clientGroups.find(([,ids])=>ids.includes(pendingAppEntry));
 const preview=$('clientPreview');
 if(preview)preview.hidden=!!(group&&view.control&&view.kind==='form'&&view.fields?.length);
 if(!group||viewer)return;
 for(const id of group[1]){
  const entry=appCatalog.find(e=>e.id===id);if(!entry)continue;
  const b=deskButton(entry.label,()=>{
   if(appBusy||panelBusy)return;
   if(view.control)return appTask((slot,request)=>appOpen(slot,id,request));
   pendingAppEntry=id;renderApp(view);
  },id!==pendingAppEntry);
  b.disabled=id===pendingAppEntry;box.append(b);
 }
 if(!view.control)box.append(el('small','Chọn Điều khiển app để đọc và chỉnh sửa trong biểu mẫu web.','hint'));
}
function filterChoices(box,options){
 const input=el('input');input.type='search';input.placeholder='Tìm trong danh sách';
 const status=el('small','','hint');
 const rows=[...box.children].filter(node=>node.tagName==='LABEL'||node.tag==='label');
 input.oninput=()=>{
  const q=stripText(input.value).trim();let count=0;
  rows.forEach((row,i)=>{row.hidden=!stripText(options[i]).includes(q);if(!row.hidden)count++;});
  status.textContent=count+' / '+options.length;
 };
 const filter=el('label','Lọc');filter.append(input,status);box.prepend(filter);input.oninput();
}
function renderApp(view){
 appView=view;if(view.entry)pendingAppEntry=view.entry;appEntries(view.entries);$('appEntry').disabled=!view.control;
 $('appEnable').hidden=!!view.control;$('appResume').hidden=!view.control;
 $('appStatus').textContent=view.control?'App đang điều khiển ô. Farm/buff của website đang tạm ngưng.':'Farm/buff vẫn do website điều khiển.';
 $('appRecord').disabled=!view.control;$('appRecord').textContent=view.observation?.enabled?'Dừng ghi nhận':'Ghi nhận';$('recordStatus').textContent=recordLabel(view.observation);
 clientQuickLinks(view);
 const parent=$('appView');parent.replaceChildren();if(!view.control||!view.fields)return;
 const group=section(parent,view.title||'App');
 if(view.quote)upgradeQuote(group,view.quote);
 const form=grid(group);
 group.classList.add('app-form');if(view.kind==='reputation')group.classList.add('reputation-form');
 for(const field of view.fields){
  if(field.type==='text'){const p=el('p',field.text,'hint wide');if(field.label)p.prepend(el('strong',field.label+' '));form.append(p);continue;}
  if(field.type==='input'){
   const label=el('label',(field.label||'Nội dung')+(field.min===undefined?'':' ('+field.min+'–'+field.max+')')),input=el('input');input.type=field.password?'password':'text';input.value=field.value;input.maxLength=field.maxLength;input.readOnly=field.readOnly;input.dataset.appInput=field.id;input.autocomplete='off';if(field.numeric)input.inputMode='numeric';label.append(input);form.append(label);
  }else if(field.type==='choice'){
   const box=el('fieldset',undefined,'app-choice wide');box.append(el('legend',field.label||'Lựa chọn'));
   if(!field.multiple&&view.kind==='upgrade'){
    const select=el('select');select.dataset.appSelect=field.id;
    field.options.forEach((option,index)=>{const item=el('option',option);item.value=String(index);select.append(item);});select.value=String(field.selected.indexOf(true));select.onchange=()=>appSubmit('edit');box.append(select);form.append(box);continue;
   }
   if(!field.options.length)box.append(el('p','Không có vật phẩm phù hợp trong hành trang.','hint'));
   field.options.forEach((option,index)=>{const label=el('label',undefined,'check'),input=el('input');input.type=field.multiple?'checkbox':'radio';input.name='app-'+field.id;input.dataset.appChoice=field.id+'-'+index;input.checked=field.selected[index];input.disabled=(field.locked||[]).includes(index)&&!input.checked;input.onchange=()=>appSubmit('edit');label.append(input,el('span',option));box.append(label);});
   if(field.options.length>=8&&box.prepend)filterChoices(box,field.options);
   form.append(box);
  }
 }
 const actions=el('div',undefined,'inline-actions');
 for(const action of view.actions||[]){const button=el('button',action.label,[2,3,7].includes(action.commandType)?'secondary':'');button.type='button';button.disabled=!!action.disabled;button.onclick=()=>appSubmit('action',action);actions.append(button);}group.append(actions);
 if(!view.fields.length&&!view.actions.length)group.append(el('p','Thao tác trên màn hình app hoặc mở một chức năng từ danh sách phía trên.','hint'));
}
function upgradeQuote(parent,quote={}){
 const box=el('div',undefined,'upgrade-quote');
 const money=n=>new Intl.NumberFormat('vi-VN').format(n??0);
 const rows=[['Trang bị',quote.equipment?(quote.equipment+' · +'+quote.level+' → +'+quote.nextLevel):'Chưa chọn'],['Tài sản',money(quote.yen)+' yên · '+money(quote.xu)+' xu · '+money(quote.gold)+' lượng'],['Vật liệu',(quote.stones??0)+' ô đá · '+(quote.insurance??0)+' bảo hiểm']];
 if(quote.quoteAvailable)rows.push(['Phí theo client',money(quote.moneyCost)+' yên/xu'+(quote.goldCost?' + '+money(quote.goldCost)+' lượng':'')],['Tỉ lệ hiển thị trong game',quote.successPercent+'%']);
 for(const [label,value] of rows){const row=el('div');row.append(el('span',label),el('strong',value));box.append(row);}parent.append(box);
 if(quote.quoteAvailable&&!quote.enoughMoney)parent.append(el('p','Chưa đủ yên/xu hoặc lượng cho phương pháp đang chọn.','notice'));
 if(quote.equipment&&!quote.quoteAvailable)parent.append(el('p',quote.atMaxLevel?'Trang bị đã đạt giới hạn nâng cấp +'+quote.maxLevel+'.':'Client chưa có bảng phí/tỉ lệ hợp lệ cho lựa chọn hiện tại.','notice'));
}
$('appTab').onclick=()=>showApp();
$('appEnable').onclick=()=>appTask(async(id,request)=>{const control=await api('slots/'+id+'/app','POST',{op:'control',enabled:true});if(current?.slot!==id||request!==appRequest)return;renderApp(control);await appOpen(id,pendingAppEntry,request);});
$('appResume').onclick=()=>appTask(async(id,request)=>{const view=await api('slots/'+id+'/app','POST',{op:'control',enabled:false});if(current?.slot===id&&request===appRequest){renderApp(view);slots=await api('slots');render();}});
$('appRefresh').onclick=()=>appTask(async(id,request)=>{const view=await api('slots/'+id+'/app');if(current?.slot===id&&request===appRequest)renderApp(view);});
$('appEntry').onchange=()=>{const entry=$('appEntry').value;appTask((id,request)=>appOpen(id,entry,request));};
function appKey(key){if(!appView?.control)return;return appTask(async(id,request)=>{await api('slots/'+id+'/app-key','POST',{key});await new Promise(resolve=>setTimeout(resolve,150));const view=await api('slots/'+id+'/app');if(current?.slot===id&&request===appRequest){renderApp(view);updateFrame();}});}
function appKeys(){if($('appKeys').children.length)return;for(const [key,label] of [['SOFT1','Phím trái'],['UP','↑'],['SOFT2','Phím phải'],['LEFT','←'],['FIRE','Chọn'],['RIGHT','→'],['STAR','*'],['DOWN','↓'],['POUND','#'],...Array.from({length:10},(_,n)=>[String(n),String(n)])]){const button=el('button',label,'secondary');button.type='button';button.onclick=()=>appKey(key);$('appKeys').append(button);}}
$('appFrame').onkeydown=e=>{const key={ArrowUp:'UP',ArrowDown:'DOWN',ArrowLeft:'LEFT',ArrowRight:'RIGHT',Enter:'FIRE',F1:'SOFT1',F2:'SOFT2','*':'STAR','#':'POUND'}[e.key]||(/^[0-9]$/.test(e.key)?e.key:null);if(key){e.preventDefault();if(!e.repeat)appKey(key);}};
$('appFrame').onclick=e=>{
 if(!appView?.control||appBusy)return;const frame=$('appFrame'),rect=frame.getBoundingClientRect();
 if(!frame.naturalWidth||!frame.naturalHeight)return;
 const x=Math.max(0,Math.min(frame.naturalWidth-1,Math.floor((e.clientX-rect.left)*frame.naturalWidth/rect.width))),y=Math.max(0,Math.min(frame.naturalHeight-1,Math.floor((e.clientY-rect.top)*frame.naturalHeight/rect.height)));
 frame.focus();appTask(async(id,request)=>{await api('slots/'+id+'/app-pointer','POST',{x,y});await new Promise(resolve=>setTimeout(resolve,150));const view=await api('slots/'+id+'/app');if(current?.slot===id&&request===appRequest){renderApp(view);updateFrame();}});
};
/* Game data (map/item/mob/NPC names) per server, from the client's own server data; absent until a slot of that server logged in once. */
const gameData={},gameDataAt={},catalogRequests=new Map();
function wantGameData(server,inGame){
 if(!server||gameData[server]==='loading')return;
 const now=Date.now();if(gameData[server]&&typeof gameData[server]==='object')return;
 if(gameData[server]===null&&!(inGame&&now-(gameDataAt[server]||0)>30000))return;
 const request=Symbol();catalogRequests.set(server,request);
 gameData[server]='loading';gameDataAt[server]=now;
 api('catalog/'+encodeURIComponent(server)).then(c=>{if(catalogRequests.get(server)!==request||gameData[server]!=='loading')return;gameData[server]=c;render();if(current?.account?.server===server&&!panelBusy)featureFields();if($('lookup').open)lookupRows();})
  .catch(()=>{if(catalogRequests.get(server)!==request||gameData[server]!=='loading')return;gameData[server]=null;if($('lookup')?.open&&$('lookupServer').value===server)lookupRows();});
}
const catalogOf=server=>gameData[server]&&typeof gameData[server]==='object'?gameData[server]:null;
function nameOf(server,kind,id){const row=catalogOf(server)?.[kind]?.[id];return row&&row.id===Number(id)?row.name:undefined;}
const mapLabel=(server,id)=>{const n=id>=0?nameOf(server,'maps',id):undefined;return n?n+' ('+id+')':String(id);};
/* Map selector when the server's catalog is known; otherwise the plain number field, so nothing depends on the catalog. */
function mapField(parent,title,path){
 const server=current.account.server,c=catalogOf(server);wantGameData(server,false);
 if(!c){const input=field(parent,title+' (-1: map hiện tại)',path,'number');input.title='Mở “Tra cứu ID” để xem tên map sau khi một ô server này đăng nhập.';return input;}
 const value=get(current,path),options=[[-1,current.progression?.enabled?'Map của khung cấp hiện tại':'Map hiện tại'],...c.maps.map(m=>[m.id,m.name+' ('+m.id+')'])];
 if(value>=0&&!c.maps.some(m=>m.id===value))options.push([value,'Map '+value+' (không có trong dữ liệu server)']);
 return field(parent,title,path,'number',options);
}
/* Item IDs chosen by name. An unsupported path keeps its stored IDs visible and removable, but cannot gain new ones. */
function eventRange(place,level,gap){
 if(!level||!place)return 'Chưa có cấp nhân vật hoặc dữ liệu bãi.';
 const samples=Object.values(place.mobs||{}).flatMap(m=>[m.min,m.max]).filter(Number.isFinite);
 if(!samples.length)return 'Chưa ghi nhận cấp quái ở map này.';
 return samples.some(v=>Math.abs(v-level)<=gap)?'Có mẫu quái trong khoảng cấp đã chọn.':'Cảnh báo · Chưa thấy quái trong khoảng cấp đã chọn.';
}
function eventPicker(parent){
 const profile=current,server=profile.account.server;
 const box=el('details');box.append(el('summary','Vật phẩm sự kiện và cấp quái'));parent.append(box);
 box.append(el('p','ID lớn nhất được liệt kê trước. Hãy kiểm tra tên vì ID cao chưa chắc là vật phẩm sự kiện. Khi chọn ID, bộ lọc nhóm sẽ bị thay thế.','hint'));
 const search=el('input'),items=el('div');search.type='search';search.placeholder='Tên hoặc ID nguyên liệu';
 function draw(){
  items.replaceChildren();
  const q=stripText(search.value).trim(),c=catalogOf(server);
  if(!c){items.append(el('p','Chưa có danh mục của server.'));return;}
  for(const item of [...c.items].reverse().filter(x=>!q||stripText(x.name).includes(q)||String(x.id)===q).slice(0,12)){
   const b=deskButton(item.id+' · '+item.name,()=>{
    if(current!==profile||current.account.server!==server)return;
    current.loot.filter=[...new Set([...(current.loot.filter||[]).map(Number),item.id])];featureFields();
   });
   b.disabled=unsupported.has('loot.filter')||(profile.loot.filter||[]).map(Number).includes(item.id);items.append(b);
  }
 }
 search.oninput=draw;box.ontoggle=()=>{if(box.open)draw();};
 const gap=el('input'),label=el('label','Chênh lệch cấp để đối chiếu (±)'),status=el('p','','hint');
 gap.type='number';gap.min='0';gap.max='150';gap.value='5';label.append(gap);
 box.append(search,items,label,deskButton('Kiểm tra bãi hiện tại',async()=>{
  const s=slots.find(x=>x.id===profile.slot&&x.server===server)?.snapshot;
  if(!s?.inGame){status.textContent='Chờ nhân vật vào game.';return;}
  if(!gap.value||!Number.isInteger(+gap.value)||+gap.value<0||+gap.value>150){status.textContent='Nhập số nguyên từ 0 đến 150.';return;}
  try{
   const a=await api('atlas/'+encodeURIComponent(server));
   const c=catalogOf(server);
   const place=c&&a.server===server&&a.version===c.mapVersion?a.maps?.[s.map]:null;
   status.textContent=eventRange(place,s.level,+gap.value)+' Đây là gợi ý theo mẫu đã thấy, chưa xác nhận luật rơi đồ.';
  }catch{status.textContent='Chưa đọc được dữ liệu map.';}
 }),status);
}
function itemPicker(parent,path,title){
 const server=current.account.server,c=catalogOf(server),ids=get(current,path)||[],off=unsupported.has(path);wantGameData(server,false);
 const g=section(parent,title,off?'Chưa hỗ trợ khi chạy thật; chỉ xoá được các item đã lưu.':c?'Gõ tên item rồi chọn trong danh sách gợi ý.':'Chưa có dữ liệu item của server này; nhập ID, cách nhau bởi dấu phẩy.');
 const chips=el('div',undefined,'chips');
 for(const id of ids){const chip=el('span',(nameOf(server,'items',id)||'Item')+' · ID '+id,'chip'),x=el('button','✕','icon secondary');x.type='button';x.setAttribute('aria-label','Bỏ item '+id);x.onclick=()=>{set(current,path,ids.filter(v=>v!==id));featureFields();};chip.append(x);chips.append(chip);}
 if(!ids.length)chips.append(el('span','Chưa chọn item','muted'));
 g.append(chips);if(off)return;
 const label=el('label',undefined,'wide'),input=el('input'),list=el('datalist');list.id='itemOptions-'+path.replaceAll('.','-');input.setAttribute('list',list.id);input.placeholder=c?'Tên item hoặc ID':'ID item, cách nhau bởi dấu phẩy';
 if(c)for(const it of c.items){const o=el('option');o.value=it.name+' · ID '+it.id;list.append(o);}
 input.onchange=()=>{const added=input.value.split(',').map(t=>{const m=t.match(/ID\s*(\d+)\s*$/)||t.trim().match(/^(\d+)$/);if(m)return Number(m[1]);const hit=c?.items.find(it=>it.name.toLowerCase()===t.trim().toLowerCase());return hit?hit.id:null;});
  if(added.some(v=>v===null||v<0||v>32767)){$('panelError').textContent='Không tìm thấy item “'+input.value+'”. Chọn trong danh sách gợi ý hoặc nhập ID.';return;}
  $('panelError').textContent='';set(current,path,[...new Set([...ids,...added].map(Number))]);featureFields();};
 label.append(el('span','Thêm item'),input,list);grid(g).append(label);
}
const serverExtras=new Map();
let lookupIndex=0,lookupRequest=0;
const observedKinds=['shops','books','equipment'];
function namedItem(server,item){
 return nameOf(server,'items',item.id)||'Vật phẩm #'+item.id;
}
function itemDescription(item){
 const text=['Ô '+item.slot,'ID '+item.id,'Cấp '+item.level,'×'+item.count];
 if(item.upgrade)text.push('+'+item.upgrade);
 if(item.bound)text.push('Đã khóa');
 if(item.timed)text.push('Có hạn');
 return text.join(' · ');
}
function inventoryOptions(parent,item){
 for(const o of item.options||[]){
  const label=String(o.label||'Thuộc tính '+o.id);
  parent.append(el('small',(label.includes('#')?label.replace('#',String(o.value)):label+' '+o.value)+(o.active?'':' · chưa kích hoạt')));
 }
 if(!item.options?.length)parent.append(el('small',item.details?'Không có dòng thuộc tính bổ sung.':'Chưa nhận được thuộc tính chi tiết.','hint'));
}
function needsDetails(item){return item?.element!=null&&!item.details;}
function renderInventory(root,slot,view,refresh){
 root.replaceChildren();
 const gear=view.gear||[],bag=view.bag||[];
 const time=new Date().toLocaleTimeString('vi-VN');
 root.append(el('p',(view.simulated?'Mô phỏng · ':'')+'Cập nhật lúc '+time+' · '+bag.length+' ô có đồ','hint'),
  deskButton('Đọc lại hành trang',()=>showInventory(slot)));
 if(bag.some(i=>i.saleKey))root.append(el('p','Đã đánh dấu '+bag.filter(i=>i.marked).length+' món · Bán cả chồng khi hồi sinh ở làng. Dấu chỉ có hiệu lực trong phiên này và được bỏ nếu món thay đổi.','hint'));
 if(!view.gearKnown)root.append(el('p','Chưa có thông tin trang bị đang mặc.','hint'));
 for(const [name,items] of [['Đang mặc',gear],['Trong túi',bag]]){
  root.append(el('h3',name+' · '+items.length));
  const grid=el('div',undefined,'bag-grid');root.append(grid);
  for(const item of [...items].sort((a,b)=>a.slot-b.slot)){
   const details=el('details',undefined,'bag-item'),summary=el('summary');
   summary.append(el('strong',namedItem(slot.server,item)),el('small',itemDescription(item)));details.append(summary);
   details.dataset.itemKey=name+'-'+item.slot+'-'+item.id;
   const desc=catalogOf(slot.server)?.items?.[item.id]?.description;
   if(desc)details.append(el('p',desc,'hint'));
   if(item.element!=null)summary.append(el('small',({1:'Hỏa',2:'Thủy',3:'Phong'})[item.element]||(item.details?'Chưa rõ hệ · giữ lại':'Chưa tải thuộc tính')));
   if(item.marked)summary.append(el('strong','✓ Chờ bán khi hồi sinh'));
   if(item.saleKey&&items===bag){
    const button=deskButton(item.marked?'Bỏ đánh dấu':'Đánh dấu bán khi hồi sinh',async()=>{
     if(!item.marked&&!confirm('Bán '+item.count+' × '+namedItem(slot.server,item)+' khi hồi sinh ở làng? Không thể hoàn tác giao dịch.'))return;
     button.disabled=true;
     try{
      await api('slots/'+slot.id+'/mark-sale','POST',{slot:item.slot,key:item.saleKey,marked:!item.marked});
      if(root.isConnected)await showInventory(slot);
     }catch(e){button.disabled=false;details.append(el('p',errorMessages[e.message]||'Không thể cập nhật. Đọc lại túi và kiểm tra ô đang chạy.','hint'));}
    });
    details.append(button);
   }
   inventoryOptions(details,item);
   const currentGear=items===bag&&gear.find(x=>x.type===item.type);
   if(currentGear){
    details.append(el('strong','Đang mặc cùng loại · '+namedItem(slot.server,currentGear)),el('small',itemDescription(currentGear)));
    if(currentGear.element!=null)details.append(el('small',({1:'Hỏa',2:'Thủy',3:'Phong'})[currentGear.element]||(currentGear.details?'Chưa rõ hệ · giữ lại':'Chưa tải thuộc tính')));
    inventoryOptions(details,currentGear);
   }
   if(refresh&&(needsDetails(item)||needsDetails(currentGear))){
    details.append(deskButton('Đọc lại thuộc tính',refresh));
    details.addEventListener('toggle',()=>{if(details.open&&!details.restored)refresh();details.restored=false;});
   }
   grid.append(details);
  }
 }
}
async function showInventory(slot){
 if(viewer)return;
 const root=deskBody('Hành trang · Ô '+slot.id,'Bấm vào món để so sánh hoặc đánh dấu bán khi hồi sinh ở làng.');
 const req=deskRequest;
 if(!slot.snapshot?.inGame){root.append(el('p','Chờ nhân vật vào game để đọc hành trang.'));return;}
 root.append(el('p','Đang đọc hành trang…'));
 try{
  const [data,c]=await Promise.all([api('slots/'+slot.id+'/inventory'),catalogOf(slot.server)||api('catalog/'+encodeURIComponent(slot.server)).catch(()=>null)]);
  if(req!==deskRequest||viewer)return;
  if(c)gameData[slot.server]=c;
  const dialog=$('deskDialog');
  const active=()=>req===deskRequest&&!viewer&&dialog.open;
  let timer,busy=false,attempts=0,last='';
  async function refresh(){
   if(!active()||busy)return;
   clearTimeout(timer);busy=true;
   try{
    const next=await api('slots/'+slot.id+'/inventory');
    if(active())paint(next);
   }catch(e){
    if(active()){
     $('deskNote').textContent='Chưa đọc được dữ liệu mới. Đang giữ kết quả lần trước.';
     if(attempts++<30)timer=setTimeout(refresh,4000);
    }
   }finally{busy=false;}
  }
  function paint(view){
   const waiting=[...view.bag,...view.gear].filter(needsDetails).length;
   const key=JSON.stringify(view);
   if(last!==key){
    const expanded=new Set([...root.querySelectorAll('details[open]')].map(d=>d.dataset.itemKey));
    const top=dialog.scrollTop,scroll=root.scrollTop;
    renderInventory(root,slot,view,refresh);
    for(const d of root.querySelectorAll('details'))if(expanded.has(d.dataset.itemKey)){
     d.restored=true;d.open=true;
    }
    dialog.scrollTop=top;root.scrollTop=scroll;last=key;
   }
   $('deskNote').textContent=waiting?'Đang đọc thuộc tính · còn '+waiting+' món. Mở món để kiểm tra lại.':'Đã cập nhật lúc '+new Date().toLocaleTimeString('vi-VN')+' · Bấm vào món để so sánh hoặc đánh dấu bán.';
   // Keep the dialog current even after the initial inventory was completely loaded.
   timer=setTimeout(refresh,waiting&&attempts++<30?2000:10000);
  }
  paint(data);
 }catch(e){if(req===deskRequest)root.replaceChildren(el('p',errorMessages[e.message]||'Chưa đọc được hành trang.'));}
}
function atlasData(server,catalog){
 const extras=serverExtras.get(server)||{};
 const places=extras.atlas?.version===catalog?.mapVersion?extras.atlas?.maps||{}:{};
 const mobs=new Map(),npcs=new Map();
 for(const [map,place] of Object.entries(places)){
  for(const [id,level] of Object.entries(place.mobs||{})){
   if(!mobs.has(+id))mobs.set(+id,[]);mobs.get(+id).push({map:+map,...level});
  }
  for(const id of place.npcs||[]){
   if(!npcs.has(id))npcs.set(id,[]);npcs.get(id).push(+map);
  }
 }
 return {places,mobs,npcs,stats:extras.stats?.rows||[],observed:extras.observed};
}
function catalogRows(server,kind,c,atlas){
 if(kind==='skills'){
  return slots.filter(s=>s.server===server&&s.snapshot?.inGame).flatMap(s=>(s.snapshot.skills||[]).map(skill=>({...skill,slot:s.id})));
 }
 if(observedKinds.includes(kind))return (atlas.observed?.[kind]||[]).map(r=>({...r,id:r.item,name:namedItem(server,{id:r.item})}));
 if(kind==='itemOptions')return (c?.itemOptions||[]).map(o=>({...o,name:o.label}));
 return c?.[kind]||[];
}
function placeName(server,id){return nameOf(server,'maps',id)||'Map '+id;}
function rangeText(row){return 'Cấp '+row.min+(row.min===row.max?'':'–'+row.max);}
function lookupDetail(server,kind,r,a){
 const lines=[];
 if(kind==='maps'){
  const place=a.places[r.id];
  if(place){
   lines.push('Khu đã thấy · '+place.zones.join(', '));
   for(const [id,level] of Object.entries(place.mobs))lines.push((nameOf(server,'mobs',id)||'Quái #'+id)+' · '+rangeText(level));
   for(const id of place.npcs)lines.push('NPC · '+(nameOf(server,'npcs',id)||'#'+id));
  }else lines.push('Chưa ghi nhận khu, quái hoặc NPC tại đây.');
  for(const row of a.stats.filter(x=>x.map===r.id))lines.push('Cấp '+row.minLevel+'–'+row.maxLevel+' · '+fmt(row.expPerHour)+' EXP/giờ · '+Number(row.deathsPerHour).toFixed(1)+' lần chết/giờ');
 }else if(kind==='mobs'){
  lines.push('HP '+fmt(r.hp)+' · Loại '+r.type);
  for(const loc of a.mobs.get(r.id)||[])lines.push(placeName(server,loc.map)+' · '+rangeText(loc));
 }else if(kind==='npcs'){
  const maps=a.npcs.get(r.id)||[];
  if(maps.length)lines.push('Đã thấy ở '+maps.map(id=>placeName(server,id)).join(', '));
  for(const menu of r.menus||[])if(menu.length)lines.push(menu.join(' → '));
  if(!r.menus?.length)lines.push('Chưa có menu trong danh mục.');
 }else if(kind==='itemOptions')lines.push('Nhóm thuộc tính '+r.kind);
 else if(kind==='skills')lines.push('Ô '+r.slot+' · '+r.mp+' MP · Hồi '+r.cooldownMs/1000+' giây · Tầm '+r.rangeX+' × '+r.rangeY);
 else{
  lines.push('Cấp '+r.level+' · Loại '+r.type);
  if(r.description)lines.push(r.description);
  if(kind==='shops'){
   const unit=({YEN:'yên',XU:'xu',GOLD:'lượng'})[r.currency];
   lines.push((unit?fmt(r.price)+' '+unit:'Chưa rõ tiền tệ')+' · '+placeName(server,r.map)+' · NPC '+(nameOf(server,'npcs',r.npc)||r.npc));
  }
  if(kind==='books')lines.push(schoolName(r.school)+' · Kỹ năng #'+r.skill);
  if(kind==='equipment')lines.push(schoolName(r.school)+' · Ô trang bị '+r.slot);
 }
 return lines;
}
function lookupRows(){
 const server=$('lookupServer').value,kind=$('lookupKind').value,q=stripText($('lookupQuery').value.trim()),c=catalogOf(server);
 const rows=$('lookupRows'),status=$('lookupStatus'),a=atlasData(server,c);
 rows.replaceChildren();
 const levels=['items','shops','books','equipment','mobs'].includes(kind),location=['maps','npcs','mobs'].includes(kind);
 for(const id of ['levelFilter','levelCeiling'])if($(id))$(id).hidden=!levels;
 if($('knownFilter'))$('knownFilter').hidden=!location;
 if($('lookupPager'))$('lookupPager').hidden=true;
 if(!c&&kind!=='skills'&&!observedKinds.includes(kind)){
  status.textContent=gameData[server]==='loading'?'Đang tải…':'Chưa có dữ liệu cho server '+server+'. Dữ liệu tự lưu khi một ô đăng nhập vào game.';return;
 }
 const all=catalogRows(server,kind,c,a),min=Number($('lookupMin')?.value||0),max=Number($('lookupMax')?.value||255);
 const hits=all.filter(r=>{
  if(location&&$('lookupKnown')?.checked&&!(kind==='maps'?a.places[r.id]:a[kind].has(r.id)))return false;
  if(levels&&(min>0||max<255)){
   if(kind==='mobs'){if(!a.mobs.get(r.id)?.some(m=>m.min<=max&&m.max>=min))return false;}
   else if(r.level<min||r.level>max)return false;
  }
  return !q||String(r.id)===q||stripText([r.name,r.description,...(r.menus||[]).flat()].filter(Boolean).join(' ')).includes(q);
 });
 const size=50,pages=Math.max(1,Math.ceil(hits.length/size));lookupIndex=Math.max(0,Math.min(lookupIndex,pages-1));
 const source=kind==='skills'?'Ô đang trong game':observedKinds.includes(kind)?'Ghi nhận trước đây, có thể đã thay đổi':
  'Phiên bản '+(['items','itemOptions'].includes(kind)?c.itemVersion:c.mapVersion);
 status.textContent=hits.length+' / '+all.length+' kết quả · '+source;
 if(kind==='skills'&&!all.length)status.textContent='Chưa có ô đang hiển thị kỹ năng hỗ trợ đã học trên server này.';
 if(observedKinds.includes(kind)&&!all.length)status.textContent='Chưa có dữ liệu ghi nhận cho mục này.';
 if(location)status.textContent+=' · Vị trí lấy từ các lần quan sát, có thể chưa đầy đủ.';
 for(const r of hits.slice(lookupIndex*size,(lookupIndex+1)*size)){
  const row=el('div',undefined,'lookup-row'),content=el('div');
  content.append(el('strong',r.name||'#'+r.id));
  for(const text of lookupDetail(server,kind,r,a))content.append(el('small',text,'muted'));
  const copy=deskButton('Chép ID',async()=>{try{await navigator.clipboard.writeText(String(r.id));copy.textContent='Đã chép';}catch{copy.textContent='ID '+r.id;}});
  row.append(el('code',String(r.id)),content,copy);rows.append(row);
 }
 rows.scrollTop=0;
 if($('lookupPager')){
  $('lookupPager').hidden=pages<=1;$('lookupPage').textContent=(lookupIndex+1)+' / '+pages;
  $('lookupPrev').disabled=lookupIndex===0;$('lookupNext').disabled=lookupIndex===pages-1;
 }
}
function resetLookup(){lookupIndex=0;lookupRows();}
async function loadLookup(force=false){
 const server=$('lookupServer').value;if(!server)return;
 const req=++lookupRequest,path=encodeURIComponent(server);
 if(force)delete gameData[server];
 wantGameData(server,true);resetLookup();
 const read=key=>api(key+'/'+path).catch(()=>null);
 const [atlas,stats,observed]=await Promise.all([read('atlas'),read('map-stats'),role==='player'?null:read('observed')]);
 if(req!==lookupRequest||$('lookupServer').value!==server)return;
 serverExtras.set(server,{atlas,stats,observed});lookupRows();
}
function openLookup(kind='maps',sourceServer=''){
 const sel=$('lookupServer');sel.replaceChildren();
 const used=new Set(slots.map(s=>s.server));
 for(const s of [...servers].sort((a,b)=>Number(used.has(b.name))-Number(used.has(a.name)))){
  const o=el('option',s.name);o.value=s.name;sel.append(o);
 }
 if(sourceServer||current)sel.value=sourceServer||current.account.server;
 for(const option of $('lookupKind').options||[])option.hidden=role==='player'&&observedKinds.includes(option.value);
 $('lookupKind').value=kind;$('lookupQuery').value='';
 if($('lookupMin')){$('lookupMin').value='';$('lookupMax').value='';$('lookupKnown').checked=false;}
 $('lookup').showModal();loadLookup();$('lookupQuery').focus();
}
$('lookupOpen').onclick=()=>openLookup();
$('lookupServer').onchange=()=>loadLookup();
$('lookupKind').onchange=resetLookup;$('lookupQuery').oninput=resetLookup;
for(const id of ['lookupMin','lookupMax','lookupKnown'])if($(id))$(id).oninput=resetLookup;
if($('lookupRefresh'))$('lookupRefresh').onclick=()=>loadLookup(true);
if($('lookupPrev'))$('lookupPrev').onclick=()=>{lookupIndex--;lookupRows();};
if($('lookupNext'))$('lookupNext').onclick=()=>{lookupIndex++;lookupRows();};
$('lookupClose').onclick=()=>$('lookup').close();
$('resume').onclick=()=>busy($('resume'),'Đang bắt đầu…',async()=>{clearError();try{const r=await api('resume','POST');if(r.failed.length)$('error').textContent='Chưa bắt đầu được ô '+r.failed.join(', ')+'; mở Cài đặt của ô để xem lỗi.';slots=await api('slots');render();}catch(e){report(e);}});
autoSignIn();

const notifyLabels={POTION_LOW:'Sắp hết bình HP/MP',AUTOMATION_BLOCKED:'Tạm khoá thao tác vật phẩm',SCHOOL_SELECTION_REQUIRED:'Nhân vật cần chọn phái',ERROR:'Ô dừng do lỗi',MAINTENANCE_TOO_LONG:'Bảo trì quá 8 giờ',SERVER_UNREACHABLE_TOO_LONG:'Mất kết nối server quá 8 giờ',PROGRESSION_FAILED:'Không tới được map lên cấp',POINTS_PAUSED:'Tạm dừng tự cộng điểm',DEATH_LIMIT:'Đạt giới hạn chết',BAG_FULL:'Hành trang đầy',PROXY_DOWN:'Proxy bị ngắt',REVIVE_FAILED:'Hồi sinh thất bại',DAILY_FINISHED:'NV ngày có kết quả khác hoàn thành',TA_THU_FINISHED:'Tà Thú có kết quả khác hoàn thành'};
function notifyStatusText(cfg){return (cfg.enabled?'Đang bật':'Đang tắt')+' · '+(cfg.secretStored?'Đã lưu secret':'Chưa lưu secret')+' · đã gửi '+cfg.sent+' · gộp trùng '+cfg.coalesced+(cfg.lastError?' · '+(errorMessages[cfg.lastError]||cfg.lastError):'');}
async function openNotify(){if(viewer)throw Error('VIEWER_READ_ONLY');const cfg=await api('notify');$('notifyEnabled').checked=cfg.enabled;$('notifyKind').value=cfg.kind;$('notifyChat').value=cfg.chatId;$('notifyName').checked=cfg.includeCharacterName;$('notifySecret').value='';$('notifyEvents').replaceChildren();for(const [code,label] of Object.entries(notifyLabels)){const row=el('label'),input=el('input');input.type='checkbox';input.dataset.event=code;input.checked=cfg.events.includes(code);row.append(input,el('span',label));$('notifyEvents').append(row);}$('notifyStatus').textContent=notifyStatusText(cfg);$('notifyError').textContent='';$('notify').showModal();}
function notifyConfig(){return {enabled:$('notifyEnabled').checked,kind:$('notifyKind').value,chatId:$('notifyChat').value.trim(),includeCharacterName:$('notifyName').checked,events:[...$('notifyEvents').querySelectorAll('input')].filter(i=>i.checked).map(i=>i.dataset.event)};}
$('notifyOpen').onclick=()=>busy($('notifyOpen'),'Đang tải…',()=>openNotify().catch(e=>report(e)));
$('notifyClose').onclick=()=>{$('notifySecret').value='';$('notify').close();};
$('notifyForm').onsubmit=e=>{e.preventDefault();return busy($('notifySave'),'Đang lưu…',async()=>{try{const cfg=notifyConfig(),secret=$('notifySecret').value;if(secret){await api('notify','PUT',{...cfg,enabled:false});await api('notify/credentials','PUT',{secret});$('notifySecret').value='';}const saved=await api('notify','PUT',cfg);$('notifyStatus').textContent=notifyStatusText(saved);$('notifyError').textContent='';}catch(err){report(err,'notifyError');}});};
$('notifyTest').onclick=()=>busy($('notifyTest'),'Đang gửi…',async()=>{try{await api('notify/test','POST',{});$('notifyStatus').textContent='Đã xếp hàng gửi thử; đóng và mở lại để xem kết quả.';$('notifyError').textContent='';}catch(err){report(err,'notifyError');}});

if($('modName')){const unlockModName=()=>{$('modName').readOnly=false;};$('modName').addEventListener?.('focus',unlockModName);$('modName').addEventListener?.('pointerdown',unlockModName);}
if($('modUploadForm'))$('modUploadForm').onsubmit=e=>{
 e.preventDefault();
 const file=$('modFile')?.files?.[0],name=$('modName')?.value?.trim();
 if(!file||!name){if($('modError'))$('modError').textContent='Chọn file .jar và nhập tên mod.';return;}
 if($('modError'))$('modError').textContent='';
 if($('modMissing')){$('modMissing').hidden=true;$('modMissing').textContent='';}
 busy($('modUploadBtn'),'Đang kiểm tra & tải lên…',async()=>{
  try{
   const r=await fetch('/api/mods',{method:'POST',headers:{Authorization:authHeader(),'Content-Type':'application/java-archive','X-Mod-Name':encodeURIComponent(name)},body:file});
   const data=await r.json().catch(()=>({error:'HTTP '+r.status}));
   if(r.status===401)rememberToken('');
   if(!r.ok){
    if($('modError'))$('modError').textContent=errorMessages[data.error]||data.error;
    if(Array.isArray(data.missing)&&data.missing.length&&$('modMissing')){
     $('modMissing').textContent='Thiếu hoặc sai descriptor:\n'+data.missing.join('\n');
     $('modMissing').hidden=false;
    }
    return;
   }
   $('modName').value='';$('modFile').value='';
   mods=await api('mods');renderMods();
  }catch(err){if($('modError'))$('modError').textContent=errorMessages[err.message]||err.message;}
 });
};

function renderAccountRows(){
 const rows=$('accountRows');if(!rows?.replaceChildren)return;
 rows.replaceChildren();
 for(const a of accounts){
  const row=el('div',undefined,'proxy-row');
  row.append(el('span',a.label+' · '+a.server+' · '+a.username+(a.characterName?' ('+a.characterName+')':'')+(a.hasPassword?' · đã có mật khẩu':' · chưa đặt mật khẩu')));
  const editBtn=el('button','Sửa','secondary');editBtn.type='button';
  editBtn.onclick=()=>{$('accEditId').value=a.id;$('accLabel').value=a.label;$('accServer').value=a.server;$('accUsername').value=a.username;$('accChar').value=a.characterName||'';$('accPassword').value='';$('accReset').hidden=false;};
  const delBtn=el('button','Xoá','danger');delBtn.type='button';
  delBtn.onclick=()=>{if(!confirm('Xoá tài khoản '+a.label+'?'))return;busy(delBtn,'Đang xoá…',async()=>{try{await api('accounts/'+a.id,'DELETE');accounts=await api('accounts');renderAccountRows();renderMods();}catch(e){report(e,'accountError');}});};
  row.append(editBtn,delBtn);rows.append(row);
 }
}
function resetAccountForm(){if($('accEditId'))$('accEditId').value='';if($('accLabel'))$('accLabel').value='';if($('accUsername'))$('accUsername').value='';if($('accChar'))$('accChar').value='';if($('accPassword'))$('accPassword').value='';if($('accReset'))$('accReset').hidden=true;}
if($('accReset'))$('accReset').onclick=resetAccountForm;
if($('accountsOpen'))$('accountsOpen').onclick=()=>busy($('accountsOpen'),'Đang tải…',async()=>{
 try{
  accounts=await api('accounts');
  const sel=$('accServer');sel.replaceChildren();
  for(const s of servers){const o=el('option',s.name);o.value=s.name;sel.append(o);}
  resetAccountForm();renderAccountRows();$('accountError').textContent='';$('accountsDialog').showModal();
 }catch(e){report(e);}
});
if($('accountsClose'))$('accountsClose').onclick=()=>$('accountsDialog').close();
if($('accountForm'))$('accountForm').onsubmit=e=>{
 e.preventDefault();$('accountError').textContent='';
 const id=$('accEditId').value,payload={label:$('accLabel').value.trim(),server:$('accServer').value,username:$('accUsername').value.trim(),characterName:$('accChar').value.trim()},pw=$('accPassword').value;
 busy(e.submitter||$('accountForm').querySelector('button[type=submit]'),'Đang lưu…',async()=>{
  try{
   const saved=id?await api('accounts/'+id,'PUT',payload):await api('accounts','POST',payload);
   if(pw)await api('accounts/'+saved.id+'/credentials','PUT',{password:pw});
   accounts=await api('accounts');resetAccountForm();renderAccountRows();renderMods();
  }catch(err){report(err,'accountError');}
 });
};

function renderUserRows(){
 const rows=$('userRows');if(!rows?.replaceChildren)return;
 rows.replaceChildren();
 for(const u of usersList){
  const row=el('div',undefined,'user-row');
  row.append(el('strong',u.username));
  const roleSel=el('select');
  for(const [v,lbl] of [['player','player'],['admin','admin'],['viewer','viewer']]){const o=el('option',lbl);o.value=v;roleSel.append(o);}
  roleSel.value=u.role;
  roleSel.onchange=async()=>{try{await api('users/'+encodeURIComponent(u.username),'PUT',{role:roleSel.value});usersList=await api('users');renderUserRows();}catch(e){report(e,'userError');renderUserRows();}};
  const pwBtn=el('button','Đổi mật khẩu','secondary');pwBtn.type='button';
  pwBtn.onclick=()=>{const np=prompt('Nhập mật khẩu mới cho '+u.username+' (8–128 ký tự):');if(!np)return;busy(pwBtn,'Đang lưu…',async()=>{try{await api('users/'+encodeURIComponent(u.username),'PUT',{password:np});$('userError').textContent='Đã đổi mật khẩu cho '+u.username+'.';}catch(e){report(e,'userError');}});};
  const delBtn=el('button','Xoá','danger');delBtn.type='button';
  delBtn.onclick=()=>{if(!confirm('Xoá người dùng '+u.username+'?'))return;busy(delBtn,'Đang xoá…',async()=>{try{await api('users/'+encodeURIComponent(u.username),'DELETE');usersList=await api('users');renderUserRows();}catch(e){report(e,'userError');}});};
  const revoke=el('button','Đăng xuất mọi thiết bị','secondary');revoke.type='button';
  revoke.onclick=async()=>{
   if(!confirm('Đăng xuất '+u.username+' trên tất cả thiết bị? Các ô đang chạy vẫn hoạt động.'))return;
   try{
    await api('users/'+encodeURIComponent(u.username)+'/revoke','POST',{});
    if(username===u.username){rememberToken('');globalThis.location.reload();return;}
    $('userError').textContent='Đã đăng xuất '+u.username+' trên mọi thiết bị.';
   }catch(e){report(e,'userError');}
  };
  row.append(roleSel,pwBtn,revoke,delBtn);rows.append(row);
 }
}
if($('usersOpen'))$('usersOpen').onclick=()=>busy($('usersOpen'),'Đang tải…',async()=>{
 try{usersList=await api('users');renderUserRows();$('userError').textContent='';$('usersDialog').showModal();}catch(e){report(e);}
});
if($('usersClose'))$('usersClose').onclick=()=>$('usersDialog').close();
if($('userForm'))$('userForm').onsubmit=e=>{
 e.preventDefault();$('userError').textContent='';
 const payload={username:$('userNewName').value.trim(),role:$('userNewRole').value,password:$('userNewPass').value};
 busy(e.submitter||$('userForm').querySelector('button[type=submit]'),'Đang tạo…',async()=>{
  try{await api('users','POST',payload);$('userNewName').value='';$('userNewPass').value='';usersList=await api('users');renderUserRows();}catch(err){report(err,'userError');}
 });
};
