package defpackage;

import android.net.Uri;
import java.util.List;

/* JADX INFO: renamed from: a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0062a3 implements InterfaceC0827va, J0, Gn {
    public final /* synthetic */ C0211e3 b;

    public /* synthetic */ C0062a3(C0211e3 c0211e3) {
        this.b = c0211e3;
    }

    @Override // defpackage.Gn
    public void a(Object obj) {
        C0211e3 c0211e3 = this.b;
        Z2 z2 = c0211e3.g0;
        z2.b = (List) obj;
        z2.d.filter(z2.e);
        Uri uri = c0211e3.h0;
        if (uri != null) {
            C0763ti.l0(uri).h0(c0211e3.l(), "installer");
            c0211e3.h0 = null;
        }
    }

    @Override // defpackage.InterfaceC0827va
    public void accept(Object obj) {
        this.b.g0.d.filter((String) obj);
    }

    @Override // defpackage.J0
    public void b(Object obj) {
        Uri uri = (Uri) obj;
        C0211e3 c0211e3 = this.b;
        if (uri == null) {
            c0211e3.getClass();
        } else {
            c0211e3.i0.edit().putString("pref_last_path", De.r0.getPath()).apply();
            C0763ti.l0(uri).h0(c0211e3.l(), "installer");
        }
    }
}
