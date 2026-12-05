package androidx.lifecycle;

import android.os.Handler;
import defpackage.Cj;

/* JADX INFO: compiled from: ProcessLifecycleOwner.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class g implements Cj {
    public static final g j = new g();
    public Handler f;
    public int b = 0;
    public int c = 0;
    public boolean d = true;
    public boolean e = true;
    public final e g = new e(this);
    public final a h = new a();
    public final b i = new b();

    /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g gVar = g.this;
            int i = gVar.c;
            e eVar = gVar.g;
            if (i == 0) {
                gVar.d = true;
                eVar.f(c.b.ON_PAUSE);
            }
            if (gVar.b == 0 && gVar.d) {
                eVar.f(c.b.ON_STOP);
                gVar.e = true;
            }
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
    public class b implements i.a {
        public b() {
        }
    }

    public final void a() {
        int i = this.c + 1;
        this.c = i;
        if (i == 1) {
            if (!this.d) {
                this.f.removeCallbacks(this.h);
            } else {
                this.g.f(c.b.ON_RESUME);
                this.d = false;
            }
        }
    }

    @Override // defpackage.Cj
    public final c getLifecycle() {
        return this.g;
    }
}
