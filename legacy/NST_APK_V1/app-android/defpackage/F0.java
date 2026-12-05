package defpackage;

import android.app.Application;

/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class F0 implements Runnable {
    public final /* synthetic */ Application b;
    public final /* synthetic */ H0.a c;

    public F0(Application application, H0.a aVar) {
        this.b = application;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.unregisterActivityLifecycleCallbacks(this.c);
    }
}
