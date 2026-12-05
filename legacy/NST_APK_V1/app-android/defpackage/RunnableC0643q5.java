package defpackage;

/* JADX INFO: renamed from: q5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallbackWithHandler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RunnableC0643q5 implements Runnable {
    public final /* synthetic */ C0509mf b;
    public final /* synthetic */ int c;

    public RunnableC0643q5(C0509mf c0509mf, int i) {
        this.b = c0509mf;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Yq.f fVar = ((Ow.a) this.b).m;
        if (fVar != null) {
            fVar.b(this.c);
        }
    }
}
