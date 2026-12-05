package defpackage;

/* JADX INFO: renamed from: p7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0609p7 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0645q7.a c;
    public final /* synthetic */ String d;

    public /* synthetic */ RunnableC0609p7(C0645q7.a aVar, String str, int i) {
        this.b = i;
        this.c = aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.b.onCameraAvailable(this.d);
                break;
            default:
                this.c.b.onCameraUnavailable(this.d);
                break;
        }
    }
}
