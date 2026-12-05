package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: sw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TransactionExecutor.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ExecutorC0741sw implements Executor {
    public final Executor b;
    public final ArrayDeque<Runnable> c;
    public Runnable d;
    public final Object e;

    public ExecutorC0741sw(Executor executor) {
        Bi.e("executor", executor);
        this.b = executor;
        this.c = new ArrayDeque<>();
        this.e = new Object();
    }

    public final void a() {
        synchronized (this.e) {
            Runnable runnablePoll = this.c.poll();
            Runnable runnable = runnablePoll;
            this.d = runnable;
            if (runnablePoll != null) {
                this.b.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Bi.e("command", runnable);
        synchronized (this.e) {
            this.c.offer(new RunnableC0459l1(runnable, 28, this));
            if (this.d == null) {
                a();
            }
        }
    }
}
