package defpackage;

/* JADX INFO: renamed from: vu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0847vu implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Eb c;

    public /* synthetic */ RunnableC0847vu(Eb eb, int i) {
        this.b = i;
        this.c = eb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.a();
                break;
            default:
                this.c.b();
                break;
        }
    }
}
