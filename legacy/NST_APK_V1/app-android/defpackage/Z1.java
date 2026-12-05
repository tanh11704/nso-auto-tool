package defpackage;

import android.view.View;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Z1 extends C0242ey {
    public final /* synthetic */ U1 a;

    public Z1(U1 u1) {
        this.a = u1;
    }

    @Override // defpackage.InterfaceC0206dy
    public final void b(View view) {
        U1 u1 = this.a;
        u1.w.setAlpha(1.0f);
        u1.z.d(null);
        u1.z = null;
    }

    @Override // defpackage.C0242ey, defpackage.InterfaceC0206dy
    public final void c(View view) {
        U1 u1 = this.a;
        u1.w.setVisibility(0);
        if (u1.w.getParent() instanceof View) {
            Fx.E((View) u1.w.getParent());
        }
    }
}
