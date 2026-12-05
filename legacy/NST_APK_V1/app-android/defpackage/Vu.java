package defpackage;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Vu implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Xu c;
    public final /* synthetic */ Uu d;

    public /* synthetic */ Vu(Xu xu, Uu uu, int i) {
        this.b = i;
        this.c = xu;
        this.d = uu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                Xu xu = this.c;
                xu.f.getClass();
                xu.f.q(this.d);
                return;
            default:
                Xu xu2 = this.c;
                Uu uu = this.d;
                C0360i8 c0360i8 = xu2.b;
                synchronized (c0360i8.b) {
                    c0360i8.c.remove(xu2);
                    c0360i8.d.remove(xu2);
                    break;
                }
                xu2.q(uu);
                xu2.f.getClass();
                xu2.f.m(uu);
                return;
        }
    }
}
