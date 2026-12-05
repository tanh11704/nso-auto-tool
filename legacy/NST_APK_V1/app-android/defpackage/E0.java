package defpackage;

/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class E0 implements Runnable {
    public final /* synthetic */ H0.a b;
    public final /* synthetic */ Object c;

    public E0(H0.a aVar, Object obj) {
        this.b = aVar;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a = this.c;
    }
}
