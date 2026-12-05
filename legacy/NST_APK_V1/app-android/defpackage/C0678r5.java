package defpackage;

import android.os.Handler;

/* JADX INFO: renamed from: r5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallbackWithHandler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0678r5 {
    public final C0509mf a;
    public final Handler b;

    public C0678r5(Ow.a aVar, Handler handler) {
        this.a = aVar;
        this.b = handler;
    }

    public final void a(Cif.a aVar) {
        int i = aVar.b;
        Handler handler = this.b;
        C0509mf c0509mf = this.a;
        if (i == 0) {
            handler.post(new RunnableC0427k5(c0509mf, aVar.a));
        } else {
            handler.post(new RunnableC0643q5(c0509mf, i));
        }
    }
}
