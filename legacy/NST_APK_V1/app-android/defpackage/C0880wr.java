package defpackage;

/* JADX INFO: renamed from: wr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RunnableDisposable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0880wr extends AbstractC0879wq<Runnable> {
    public C0880wr(Runnable runnable) {
        super(runnable);
    }

    @Override // defpackage.AbstractC0879wq
    public final void b(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return "RunnableDisposable(disposed=" + a() + ", " + get() + ")";
    }
}
