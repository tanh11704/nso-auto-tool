package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: fs, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SequentialExecutor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ExecutorC0272fs implements Executor {
    public final Executor c;
    public final ArrayDeque b = new ArrayDeque();
    public final b d = new b();
    public int e = 1;
    public long f = 0;

    /* JADX INFO: renamed from: fs$a */
    /* JADX INFO: compiled from: SequentialExecutor.java */
    public class a implements Runnable {
        public final /* synthetic */ Runnable b;

        public a(Runnable runnable) {
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.run();
        }
    }

    /* JADX INFO: renamed from: fs$b */
    /* JADX INFO: compiled from: SequentialExecutor.java */
    public final class b implements Runnable {
        public b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
        
            java.lang.Thread.currentThread().interrupt();
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0049, code lost:
        
            r4.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x004f, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0050, code lost:
        
            defpackage.C0622pk.c("SequentialExecutor", "Exception while executing runnable " + r4, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a() {
            boolean z = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (ExecutorC0272fs.this.b) {
                        if (!z) {
                            ExecutorC0272fs executorC0272fs = ExecutorC0272fs.this;
                            if (executorC0272fs.e != 4) {
                                executorC0272fs.f++;
                                executorC0272fs.e = 4;
                                z = true;
                            }
                        }
                        Runnable runnable = (Runnable) ExecutorC0272fs.this.b.poll();
                        if (runnable == null) {
                            ExecutorC0272fs.this.e = 1;
                        }
                    }
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                a();
            } catch (Error e) {
                synchronized (ExecutorC0272fs.this.b) {
                    ExecutorC0272fs.this.e = 1;
                    throw e;
                }
            }
        }
    }

    public ExecutorC0272fs(Executor executor) {
        executor.getClass();
        this.c = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.b) {
            int i = this.e;
            if (i != 4 && i != 3) {
                long j = this.f;
                a aVar = new a(runnable);
                this.b.add(aVar);
                this.e = 2;
                try {
                    this.c.execute(this.d);
                    if (this.e != 2) {
                        return;
                    }
                    synchronized (this.b) {
                        try {
                            if (this.f == j && this.e == 2) {
                                this.e = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.b) {
                        try {
                            int i2 = this.e;
                            boolean z = true;
                            if ((i2 != 1 && i2 != 2) || !this.b.removeLastOccurrence(aVar)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
            }
            this.b.add(runnable);
        }
    }
}
