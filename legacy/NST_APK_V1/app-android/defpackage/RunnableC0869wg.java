package defpackage;

/* JADX INFO: renamed from: wg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RunnableC0869wg implements Runnable {
    public final /* synthetic */ Xj b;

    public RunnableC0869wg(Xj xj) {
        this.b = xj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.cancel(true);
    }
}
