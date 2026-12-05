package defpackage;

/* JADX INFO: renamed from: kv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0453kv implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0489lv c;

    public /* synthetic */ RunnableC0453kv(C0489lv c0489lv, int i) {
        this.b = i;
        this.c = c0489lv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                C0489lv c0489lv = this.c;
                c0489lv.d = null;
                c0489lv.b();
                break;
            default:
                this.c.b();
                break;
        }
    }
}
