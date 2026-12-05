package defpackage;

/* JADX INFO: renamed from: qv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0669qv extends AbstractRunnableC0597ov {
    public final Runnable d;

    public C0669qv(Runnable runnable, long j, C0633pv c0633pv) {
        super(j, c0633pv);
        this.d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.d.run();
        } finally {
            this.c.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.d;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(C0505mb.u(runnable));
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append(']');
        return sb.toString();
    }
}
