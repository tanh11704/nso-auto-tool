package defpackage;

import android.R;
import android.app.Activity;
import org.acra.dialog.CrashReportDialog;

/* JADX INFO: renamed from: dc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogConfiguration.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0185dc implements InterfaceC0254fa {
    public final boolean b;
    public final Class<? extends Activity> c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final String i;
    public final String j;
    public final Integer k;

    public C0185dc() {
        this(false, null, null, null, null, null, 0, null, null, null, 1023, null);
    }

    @Override // defpackage.InterfaceC0254fa
    public final boolean g() {
        return this.b;
    }

    public C0185dc(boolean z, Class<? extends Activity> cls, String str, String str2, String str3, String str4, int i, String str5, String str6, Integer num) {
        Bi.e("reportDialogClass", cls);
        this.b = z;
        this.c = cls;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = i;
        this.i = str5;
        this.j = str6;
        this.k = num;
    }

    public /* synthetic */ C0185dc(boolean z, Class cls, String str, String str2, String str3, String str4, int i, String str5, String str6, Integer num, int i2, C0684rb c0684rb) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? CrashReportDialog.class : cls, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? R.drawable.ic_dialog_alert : i, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) == 0 ? num : null);
    }
}
