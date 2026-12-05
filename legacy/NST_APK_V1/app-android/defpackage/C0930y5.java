package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraControl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0930y5 {
    public final F5 c;
    public final Executor d;
    public C0607p5.a<Void> g;
    public boolean a = false;
    public boolean b = false;
    public final Object e = new Object();
    public C0322h6.a f = new C0322h6.a();
    public final C0894x5 h = new C0894x5(0, this);

    public C0930y5(F5 f5, ExecutorC0272fs executorC0272fs) {
        this.c = f5;
        this.d = executorC0272fs;
    }

    public final C0322h6 a() {
        C0322h6 c0322h6;
        synchronized (this.e) {
            try {
                C0607p5.a<Void> aVar = this.g;
                if (aVar != null) {
                    this.f.a.O(C0322h6.L, Integer.valueOf(aVar.hashCode()));
                }
                C0322h6.a aVar2 = this.f;
                aVar2.getClass();
                c0322h6 = new C0322h6(Zn.K(aVar2.a));
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0322h6;
    }

    public final void b(C0607p5.a<Void> aVar) {
        this.b = true;
        C0607p5.a<Void> aVar2 = this.g;
        if (aVar2 == null) {
            aVar2 = null;
        }
        this.g = aVar;
        if (this.a) {
            F5 f5 = this.c;
            f5.getClass();
            f5.c.execute(new I(2, f5));
            this.b = false;
        }
        if (aVar2 != null) {
            aVar2.b(new Q6("Camera2CameraControl was updated with new options."));
        }
    }
}
