package defpackage;

/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Fj extends Na implements Runnable, Nb {
    public final Na c;
    public final int d;
    public final /* synthetic */ Nb e;
    public final C0514mk<Runnable> f;
    public final Object g;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public Fj(Na na, int i) {
        this.c = na;
        this.d = i;
        Nb nb = na instanceof Nb ? (Nb) na : null;
        this.e = nb == null ? C0756tb.a : nb;
        this.f = new C0514mk<>();
        this.g = new Object();
    }

    @Override // defpackage.Na
    public final void J(Ma ma, Runnable runnable) {
        this.f.a(runnable);
        if (this.runningWorkers >= this.d) {
            return;
        }
        synchronized (this.g) {
            if (this.runningWorkers >= this.d) {
                return;
            }
            this.runningWorkers++;
            this.c.J(this, this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            int i = 0;
            while (true) {
                Runnable runnableD = this.f.d();
                if (runnableD != null) {
                    try {
                        runnableD.run();
                    } catch (Throwable th) {
                        C0505mb.w(C0722sd.b, th);
                    }
                    i++;
                    if (i >= 16 && this.c.K()) {
                        this.c.J(this, this);
                        return;
                    }
                }
            }
            synchronized (this.g) {
                this.runningWorkers--;
                if (this.f.c() == 0) {
                    return;
                } else {
                    this.runningWorkers++;
                }
            }
        }
    }
}
