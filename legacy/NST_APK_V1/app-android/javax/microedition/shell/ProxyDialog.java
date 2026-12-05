package javax.microedition.shell;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import defpackage.D6;
import defpackage.DialogInterfaceOnClickListenerC0105b3;
import defpackage.DialogInterfaceOnClickListenerC0315h;
import defpackage.RunnableC0785u4;
import defpackage.Up;
import defpackage.V0;
import defpackage.Vp;
import defpackage.W4;
import defpackage.Wp;
import defpackage.Yt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.microedition.shell.ProxyDialog;
import org.microemu.cldc.socket.proxy.MidletTabs;
import org.microemu.cldc.socket.proxy.ProxyConfig;
import org.microemu.cldc.socket.proxy.ProxyDialer;
import org.microemu.cldc.socket.proxy.ProxyInfo;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ProxyDialog {
    private final Activity act;
    private final float d;

    public ProxyDialog(Activity activity) {
        this.act = activity;
        this.d = activity.getResources().getDisplayMetrics().density;
    }

    private void confirmDelete(ProxyInfo proxyInfo) {
        int iRouteCount = ProxyConfig.get().routeCount(proxyInfo.id);
        if (iRouteCount <= 0) {
            d.a aVar = new d.a(this.act);
            AlertController.b bVar = aVar.a;
            bVar.e = "Xoá proxy?";
            bVar.g = proxyInfo.toString();
            aVar.g("Xoá", new W4(this, 6, proxyInfo));
            aVar.e("Huỷ", null);
            aVar.j();
            return;
        }
        d.a aVar2 = new d.a(this.act);
        AlertController.b bVar2 = aVar2.a;
        bVar2.e = "Proxy đang được gán";
        bVar2.g = proxyInfo + "\n\nĐang gán cho " + iRouteCount + " màn/tab. Vào \"Gán proxy\" bỏ gán trước rồi mới xoá được.";
        aVar2.g("OK", new Vp(this, 3));
        aVar2.j();
    }

    private int dp(float f) {
        return (int) (f * this.d);
    }

    private EditText field(String str, String str2, int i) {
        EditText editText = new EditText(this.act);
        editText.setHint(str);
        editText.setInputType(i);
        if (str2 != null) {
            editText.setText(str2);
        }
        return editText;
    }

    private LinearLayout labeled(String str, View view) {
        LinearLayout linearLayout = new LinearLayout(this.act);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView = new TextView(this.act);
        textView.setText(str);
        textView.setMinWidth(dp(60.0f));
        linearLayout.addView(textView);
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2, 1.0f));
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$confirmDelete$7(DialogInterface dialogInterface, int i) {
        showProxyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$confirmDelete$8(ProxyInfo proxyInfo, DialogInterface dialogInterface, int i) {
        toast(ProxyConfig.get().removeProxy(proxyInfo.id) ? "Đã xoá" : "Proxy vừa được gán, chưa xoá");
        showProxyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAdvancedProxyPicker$21(SlotSession slotSession, List list, DialogInterface dialogInterface, int i) {
        showTabPicker(slotSession, i == 0 ? null : (ProxyInfo) list.get(i - 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAdvancedProxyPicker$22(SlotSession slotSession, DialogInterface dialogInterface, int i) {
        showScreenPicker(slotSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAssign$13(DialogInterface dialogInterface, int i) {
        showProxyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAssign$14(List list, DialogInterface dialogInterface, int i) {
        showScreenPicker((SlotSession) list.get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDisconnectQuestion$19(SlotSession slotSession, DialogInterface dialogInterface, int i) {
        slotSession.network().disconnectActive();
        showAssign();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDisconnectQuestion$20(DialogInterface dialogInterface, int i) {
        showAssign();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showImport$3(Spinner spinner, EditText editText, DialogInterface dialogInterface, int i) {
        int iImportProxies = ProxyConfig.get().importProxies(editText.getText().toString(), spinner.getSelectedItemPosition() == 1 ? ProxyInfo.TYPE_HTTP : ProxyInfo.TYPE_SOCKS5);
        toast(iImportProxies > 0 ? V0.p("Đã import ", iImportProxies, " proxy") : "Không có dòng hợp lệ");
        showProxyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showImport$4(DialogInterface dialogInterface, int i) {
        showProxyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showProxyActions$5(ProxyInfo proxyInfo, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            showProxyForm(proxyInfo);
        } else if (i == 1) {
            testProxy(proxyInfo);
        } else {
            confirmDelete(proxyInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showProxyActions$6(DialogInterface dialogInterface, int i) {
        showProxyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showProxyForm$10(DialogInterface dialogInterface, int i) {
        showProxyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showProxyForm$9(EditText editText, EditText editText2, Spinner spinner, EditText editText3, EditText editText4, ProxyInfo proxyInfo, DialogInterface dialogInterface, int i) {
        String strTrim = editText.getText().toString().trim();
        int i2 = parseInt(editText2.getText().toString().trim());
        if (strTrim.isEmpty() || i2 <= 0 || i2 > 65535) {
            toast("Host/Port không hợp lệ");
            return;
        }
        String str = spinner.getSelectedItemPosition() == 1 ? ProxyInfo.TYPE_HTTP : ProxyInfo.TYPE_SOCKS5;
        String strTrim2 = editText3.getText().toString().trim();
        String string = editText4.getText().toString();
        String str2 = strTrim + ":" + i2;
        ProxyConfig proxyConfig = ProxyConfig.get();
        try {
            if (proxyInfo == null) {
                proxyConfig.addProxy(str, strTrim, i2, strTrim2, string, str2);
            } else {
                proxyInfo.type = str;
                proxyInfo.host = strTrim;
                proxyInfo.port = i2;
                proxyInfo.user = strTrim2;
                proxyInfo.pass = string;
                proxyInfo.label = str2;
                proxyConfig.updateProxy(proxyInfo);
            }
            toast("Đã lưu");
            showProxyList();
        } catch (IllegalArgumentException e) {
            toast(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showProxyList$0(List list, DialogInterface dialogInterface, int i) {
        if (i < list.size()) {
            showProxyActions((ProxyInfo) list.get(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showProxyList$1(DialogInterface dialogInterface, int i) {
        showImport();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showProxyList$2(DialogInterface dialogInterface, int i) {
        showProxyForm(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showScreenPicker$15(int[] iArr, DialogInterface dialogInterface, int i) {
        iArr[0] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showScreenPicker$16(int[] iArr, List list, ProxyConfig proxyConfig, SlotSession slotSession, DialogInterface dialogInterface, int i) {
        int i2 = iArr[0];
        int i3 = i2 != 0 ? ((ProxyInfo) list.get(i2 - 1)).id : 0;
        proxyConfig.assignScreen(slotSession.getAppId(), slotSession.slot, i3);
        toast(i3 == 0 ? "Màn này dùng mạng trực tiếp" : "Đã gán proxy cho màn này");
        showDisconnectQuestion(slotSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showScreenPicker$17(SlotSession slotSession, List list, DialogInterface dialogInterface, int i) {
        showAdvancedProxyPicker(slotSession, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showScreenPicker$18(DialogInterface dialogInterface, int i) {
        showAssign();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showTabPicker$23(boolean[] zArr, DialogInterface dialogInterface, int i, boolean z) {
        zArr[i] = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTabPicker$24(List list, ProxyConfig proxyConfig, String str, SlotSession slotSession, ProxyInfo proxyInfo, boolean[] zArr, DialogInterface dialogInterface, int i) {
        HashMap map = new HashMap();
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str2 = ((MidletTabs.Tab) list.get(i3)).prefix;
            int iProxyIdForTab = proxyConfig.proxyIdForTab(str, slotSession.slot, str2);
            if (proxyInfo == null && zArr[i3]) {
                map.put(str2, 0);
            } else {
                if (proxyInfo != null && zArr[i3]) {
                    map.put(str2, Integer.valueOf(proxyInfo.id));
                } else if (proxyInfo != null && iProxyIdForTab == proxyInfo.id) {
                    map.put(str2, 0);
                }
            }
            i2++;
        }
        proxyConfig.assignTabs(str, slotSession.slot, map);
        toast(proxyInfo == null ? V0.p("Đã bỏ override ", i2, " tab") : "Đã gán " + proxyInfo.label + " cho " + i2 + " tab");
        showDisconnectQuestion(slotSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$testProxy$11(d dVar, String str, ProxyInfo proxyInfo) {
        String strD;
        dVar.dismiss();
        d.a aVar = new d.a(this.act);
        String str2 = str == null ? "✅ OK" : "❌ Lỗi";
        AlertController.b bVar = aVar.a;
        bVar.e = str2;
        if (str == null) {
            strD = Yt.d(new StringBuilder("Proxy "), proxyInfo.label, " hoạt động.");
        } else {
            strD = "Proxy " + proxyInfo.label + " fail:\n" + str;
        }
        bVar.g = strD;
        aVar.g("OK", null);
        aVar.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$testProxy$12(ProxyInfo proxyInfo, d dVar) {
        this.act.runOnUiThread(new RunnableC0785u4(this, dVar, ProxyDialer.test(proxyInfo, "1.1.1.1", 80), proxyInfo, 5));
    }

    private static int parseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    private void showAdvancedProxyPicker(SlotSession slotSession, List<ProxyInfo> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("Dùng proxy mặc định của màn");
        Iterator<ProxyInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        d.a aVar = new d.a(this.act);
        aVar.a.e = "Proxy riêng từng tab — Màn " + (slotSession.slot + 1);
        aVar.b((CharSequence[]) arrayList.toArray(new CharSequence[0]), new Up(this, slotSession, list, 1));
        aVar.e("Quay lại", new DialogInterfaceOnClickListenerC0105b3(this, 8, slotSession));
        aVar.j();
    }

    private void showDisconnectQuestion(SlotSession slotSession) {
        d.a aVar = new d.a(this.act);
        AlertController.b bVar = aVar.a;
        bVar.e = "Áp dụng cho kết nối mới";
        bVar.g = "Socket đang mở vẫn giữ đường cũ. Ngắt chúng để game tự kết nối lại ngay?";
        aVar.g("Ngắt ngay", new W4(this, 4, slotSession));
        aVar.e("Để lần kết nối sau", new Vp(this, 1));
        aVar.j();
    }

    private void showImport() {
        LinearLayout linearLayout = new LinearLayout(this.act);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(16.0f), dp(8.0f), dp(16.0f), 0);
        TextView textView = new TextView(this.act);
        textView.setText("Mỗi dòng 1 proxy:\nip:port:user:pass");
        textView.setTextSize(12.0f);
        textView.setAlpha(0.75f);
        textView.setPadding(0, 0, 0, dp(8.0f));
        linearLayout.addView(textView);
        Spinner spinner = new Spinner(this.act);
        int i = 2;
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(this.act, R.layout.simple_spinner_dropdown_item, new String[]{"SOCKS5", "HTTP"}));
        linearLayout.addView(labeled("Loại", spinner));
        EditText editText = new EditText(this.act);
        editText.setInputType(131073);
        editText.setMinLines(5);
        editText.setGravity(8388659);
        editText.setHint("Dán danh sách proxy vào đây...");
        linearLayout.addView(editText);
        ScrollView scrollView = new ScrollView(this.act);
        scrollView.addView(linearLayout);
        d.a aVar = new d.a(this.act);
        aVar.a.e = "Import proxy";
        aVar.i(scrollView);
        aVar.g("Import", new Up(this, spinner, editText, i));
        aVar.e("Huỷ", new Vp(this, i));
        aVar.j();
    }

    private void showProxyActions(ProxyInfo proxyInfo) {
        d.a aVar = new d.a(this.act);
        aVar.a.e = proxyInfo.toString();
        aVar.b(new CharSequence[]{"✏️ Sửa", "🧪 Test", "🗑️ Xoá"}, new DialogInterfaceOnClickListenerC0105b3(this, 9, proxyInfo));
        aVar.e("Quay lại", new Wp(this, 2));
        aVar.j();
    }

    private void showProxyForm(final ProxyInfo proxyInfo) {
        LinearLayout linearLayout = new LinearLayout(this.act);
        int i = 1;
        linearLayout.setOrientation(1);
        int i2 = 0;
        linearLayout.setPadding(dp(16.0f), dp(8.0f), dp(16.0f), 0);
        final Spinner spinner = new Spinner(this.act);
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(this.act, R.layout.simple_spinner_dropdown_item, new String[]{"SOCKS5", "HTTP"}));
        if (proxyInfo != null && proxyInfo.isHttp()) {
            i2 = 1;
        }
        spinner.setSelection(i2);
        linearLayout.addView(labeled("Loại", spinner));
        final EditText editTextField = field("IP", proxyInfo != null ? proxyInfo.host : "", 1);
        final EditText editTextField2 = field("Port", proxyInfo != null ? String.valueOf(proxyInfo.port) : "", 2);
        final EditText editTextField3 = field("User ", proxyInfo != null ? proxyInfo.user : "", 1);
        final EditText editTextField4 = field("Pass", proxyInfo != null ? proxyInfo.pass : "", 1);
        linearLayout.addView(editTextField);
        linearLayout.addView(editTextField2);
        linearLayout.addView(editTextField3);
        linearLayout.addView(editTextField4);
        ScrollView scrollView = new ScrollView(this.act);
        scrollView.addView(linearLayout);
        d.a aVar = new d.a(this.act);
        aVar.a.e = proxyInfo == null ? "Thêm proxy" : "Sửa proxy";
        aVar.i(scrollView);
        aVar.g("Lưu", new DialogInterface.OnClickListener() { // from class: Xp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.b.lambda$showProxyForm$9(editTextField, editTextField2, spinner, editTextField3, editTextField4, proxyInfo, dialogInterface, i3);
            }
        });
        aVar.e("Huỷ", new Wp(this, i));
        aVar.j();
    }

    private void showScreenPicker(final SlotSession slotSession) {
        final ProxyConfig proxyConfig = ProxyConfig.get();
        final List<ProxyInfo> listListProxies = proxyConfig.listProxies();
        ArrayList arrayList = new ArrayList();
        arrayList.add("Mặc định - không proxy");
        int iProxyIdForScreen = proxyConfig.proxyIdForScreen(slotSession.getAppId(), slotSession.slot);
        final int[] iArr = {0};
        for (int i = 0; i < listListProxies.size(); i++) {
            ProxyInfo proxyInfo = listListProxies.get(i);
            arrayList.add(proxyInfo.toString());
            if (proxyInfo.id == iProxyIdForScreen) {
                iArr[0] = i + 1;
            }
        }
        d.a aVar = new d.a(this.act);
        String str = "Proxy mặc định — Màn " + (slotSession.slot + 1);
        AlertController.b bVar = aVar.a;
        bVar.e = str;
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        int i2 = iArr[0];
        DialogInterfaceOnClickListenerC0315h dialogInterfaceOnClickListenerC0315h = new DialogInterfaceOnClickListenerC0315h(3, iArr);
        bVar.r = charSequenceArr;
        bVar.t = dialogInterfaceOnClickListenerC0315h;
        bVar.z = i2;
        bVar.y = true;
        aVar.g("Lưu", new DialogInterface.OnClickListener() { // from class: Tp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.b.lambda$showScreenPicker$16(iArr, listListProxies, proxyConfig, slotSession, dialogInterface, i3);
            }
        });
        Up up = new Up(this, slotSession, listListProxies, 0);
        bVar.l = "Proxy riêng từng tab";
        bVar.m = up;
        aVar.e("Quay lại", new Vp(this, 0));
        aVar.j();
    }

    private void showTabPicker(final SlotSession slotSession, final ProxyInfo proxyInfo) {
        final ProxyConfig proxyConfig = ProxyConfig.get();
        final List<MidletTabs.Tab> list = MidletTabs.read(slotSession.getAppPath());
        if (list.isEmpty()) {
            d.a aVar = new d.a(this.act);
            AlertController.b bVar = aVar.a;
            bVar.e = "Không đọc được danh sách tab";
            bVar.g = "Không tìm thấy manifest game. Hãy chắc chắn game đã được cài/mở 1 lần.";
            aVar.g("OK", null);
            aVar.j();
            return;
        }
        final String appId = slotSession.getAppId();
        final boolean[] zArr = new boolean[list.size()];
        CharSequence[] charSequenceArr = new CharSequence[list.size()];
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                break;
            }
            MidletTabs.Tab tab = list.get(i);
            int iProxyIdForTab = proxyConfig.proxyIdForTab(appId, slotSession.slot, tab.prefix);
            String strD = "";
            if (proxyInfo == null) {
                zArr[i] = iProxyIdForTab > 0;
                if (iProxyIdForTab > 0) {
                    strD = "  (có override)";
                }
            } else if (iProxyIdForTab == proxyInfo.id) {
                zArr[i] = true;
            } else if (iProxyIdForTab > 0) {
                ProxyInfo proxyInfoFindById = proxyConfig.findById(iProxyIdForTab);
                strD = Yt.d(new StringBuilder("  (đang: "), proxyInfoFindById != null ? proxyInfoFindById.label : "?", ")");
            }
            StringBuilder sb = new StringBuilder("Tab ");
            sb.append(tab.index);
            sb.append(" — ");
            charSequenceArr[i] = Yt.d(sb, tab.name, strD);
            i++;
        }
        d.a aVar2 = new d.a(this.act);
        String strD2 = proxyInfo == null ? "Dùng proxy mặc định của màn" : Yt.d(new StringBuilder("Gán \""), proxyInfo.label, "\" cho tab");
        AlertController.b bVar2 = aVar2.a;
        bVar2.e = strD2;
        DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener = new DialogInterface.OnMultiChoiceClickListener() { // from class: Yp
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public final void onClick(DialogInterface dialogInterface, int i2, boolean z) {
                ProxyDialog.lambda$showTabPicker$23(zArr, dialogInterface, i2, z);
            }
        };
        bVar2.r = charSequenceArr;
        bVar2.A = onMultiChoiceClickListener;
        bVar2.w = zArr;
        bVar2.x = true;
        aVar2.g("Lưu", new DialogInterface.OnClickListener() { // from class: Zp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.b.lambda$showTabPicker$24(list, proxyConfig, appId, slotSession, proxyInfo, zArr, dialogInterface, i2);
            }
        });
        aVar2.e("Huỷ", null);
        aVar2.j();
    }

    private void testProxy(ProxyInfo proxyInfo) {
        d.a aVar = new d.a(this.act);
        String strD = Yt.d(new StringBuilder("Đang test "), proxyInfo.label, " ...");
        AlertController.b bVar = aVar.a;
        bVar.g = strD;
        bVar.n = false;
        d dVarA = aVar.a();
        dVarA.show();
        new Thread(new D6(this, proxyInfo, dVarA, 5), "ProxyTest").start();
    }

    private void toast(String str) {
        Toast.makeText(this.act, str, 0).show();
    }

    public void showAssign() {
        ProxyConfig proxyConfig = ProxyConfig.get();
        ArrayList arrayList = new ArrayList();
        for (SlotSession slotSession : SlotRegistry.all()) {
            if (slotSession.getAppId() != null) {
                arrayList.add(slotSession);
            }
        }
        if (arrayList.isEmpty()) {
            toast("Chưa có màn nào đang chạy game");
            return;
        }
        if (proxyConfig.listProxies().isEmpty()) {
            d.a aVar = new d.a(this.act);
            AlertController.b bVar = aVar.a;
            bVar.e = "Chưa có proxy";
            bVar.g = "Hãy vào \"Thêm proxy\" để import/thêm trước.";
            aVar.g("Thêm ngay", new Wp(this, 0));
            aVar.e("Đóng", null);
            aVar.j();
            return;
        }
        CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            SlotSession slotSession2 = (SlotSession) arrayList.get(i);
            int iProxyIdForScreen = proxyConfig.proxyIdForScreen(slotSession2.getAppId(), slotSession2.slot);
            ProxyInfo proxyInfoFindById = iProxyIdForScreen > 0 ? proxyConfig.findById(iProxyIdForScreen) : null;
            charSequenceArr[i] = "Màn " + (slotSession2.slot + 1) + " — " + (iProxyIdForScreen <= 0 ? "Trực tiếp" : proxyInfoFindById != null ? proxyInfoFindById.toString() : V0.p("Proxy #", iProxyIdForScreen, " không còn"));
        }
        d.a aVar2 = new d.a(this.act);
        aVar2.a.e = "Gán proxy theo màn";
        aVar2.b(charSequenceArr, new W4(this, 5, arrayList));
        aVar2.e("Đóng", null);
        aVar2.j();
    }

    public void showProxyList() {
        ProxyConfig proxyConfig = ProxyConfig.get();
        List<ProxyInfo> listListProxies = proxyConfig.listProxies();
        ArrayList arrayList = new ArrayList();
        for (ProxyInfo proxyInfo : listListProxies) {
            int iRouteCount = proxyConfig.routeCount(proxyInfo.id);
            StringBuilder sb = new StringBuilder();
            sb.append(proxyInfo.toString());
            sb.append(iRouteCount > 0 ? V0.p("   ✓ ", iRouteCount, " màn") : "");
            arrayList.add(sb.toString());
        }
        if (arrayList.isEmpty()) {
            arrayList.add("(chưa có proxy — bấm Import hoặc Thêm)");
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.act, R.layout.simple_list_item_1, arrayList);
        d.a aVar = new d.a(this.act);
        String str = "Danh sách proxy (" + listListProxies.size() + ")";
        AlertController.b bVar = aVar.a;
        bVar.e = str;
        DialogInterfaceOnClickListenerC0105b3 dialogInterfaceOnClickListenerC0105b3 = new DialogInterfaceOnClickListenerC0105b3(this, 10, listListProxies);
        bVar.s = arrayAdapter;
        bVar.t = dialogInterfaceOnClickListenerC0105b3;
        aVar.g("📥 Import", new Wp(this, 3));
        Vp vp = new Vp(this, 4);
        bVar.l = "➕ Thêm 1";
        bVar.m = vp;
        aVar.e("Đóng", null);
        aVar.j();
    }
}
