package defpackage;

import android.graphics.Typeface;

/* JADX INFO: renamed from: k5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CacheDispatcher.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RunnableC0427k5 implements Runnable {
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public RunnableC0427k5(C0509mf c0509mf, Typeface typeface) {
        this.c = c0509mf;
        this.d = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                try {
                    ((C0463l5) this.d).c.put((Oq) this.c);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
                break;
            default:
                Yq.f fVar = ((Ow.a) ((C0509mf) this.c)).m;
                if (fVar != null) {
                    fVar.c((Typeface) this.d);
                }
                break;
        }
    }

    public RunnableC0427k5(C0463l5 c0463l5, Oq oq) {
        this.d = c0463l5;
        this.c = oq;
    }
}
