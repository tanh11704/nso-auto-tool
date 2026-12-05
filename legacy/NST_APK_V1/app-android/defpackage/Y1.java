package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Y1 implements Runnable {
    public final /* synthetic */ U1 b;

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class a extends C0242ey {
        public a() {
        }

        @Override // defpackage.InterfaceC0206dy
        public final void b(View view) {
            Y1 y1 = Y1.this;
            y1.b.w.setAlpha(1.0f);
            U1 u1 = y1.b;
            u1.z.d(null);
            u1.z = null;
        }

        @Override // defpackage.C0242ey, defpackage.InterfaceC0206dy
        public final void c(View view) {
            Y1.this.b.w.setVisibility(0);
        }
    }

    public Y1(U1 u1) {
        this.b = u1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        U1 u1 = this.b;
        u1.x.showAtLocation(u1.w, 55, 0, 0);
        C0099ay c0099ay = u1.z;
        if (c0099ay != null) {
            c0099ay.b();
        }
        if (!(u1.B && (viewGroup = u1.C) != null && Fx.t(viewGroup))) {
            u1.w.setAlpha(1.0f);
            u1.w.setVisibility(0);
            return;
        }
        u1.w.setAlpha(0.0f);
        C0099ay c0099ayA = Fx.a(u1.w);
        c0099ayA.a(1.0f);
        u1.z = c0099ayA;
        c0099ayA.d(new a());
    }
}
