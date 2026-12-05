package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: renamed from: sb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RunnableC0720sb extends Ed implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final RunnableC0720sb h;
    public static final long i;

    static {
        Long l;
        RunnableC0720sb runnableC0720sb = new RunnableC0720sb();
        h = runnableC0720sb;
        runnableC0720sb.c = 1 + runnableC0720sb.c;
        runnableC0720sb.d = true;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        i = timeUnit.toNanos(l.longValue());
    }

    @Override // defpackage.Fd
    public final Thread O() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // defpackage.Fd
    public final void P(long j, Ed.a aVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.Ed
    public final void Q(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.Q(runnable);
    }

    public final synchronized void X() {
        int i2 = debugStatus;
        if (i2 == 2 || i2 == 3) {
            debugStatus = 3;
            V();
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Lv.a.set(this);
        try {
            synchronized (this) {
                int i2 = debugStatus;
                if (i2 != 2 && i2 != 3) {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long jU = U();
                        if (jU == StopTimeControl.RESET) {
                            long jNanoTime = System.nanoTime();
                            if (j == StopTimeControl.RESET) {
                                j = i + jNanoTime;
                            }
                            long j2 = j - jNanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                X();
                                if (T()) {
                                    return;
                                }
                                O();
                                return;
                            }
                            if (jU > j2) {
                                jU = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (jU > 0) {
                            int i3 = debugStatus;
                            if (i3 == 2 || i3 == 3) {
                                break;
                                break;
                            }
                            LockSupport.parkNanos(this, jU);
                        }
                    }
                    _thread = null;
                    X();
                    if (T()) {
                        return;
                    }
                    O();
                    return;
                }
                _thread = null;
                X();
                if (T()) {
                    return;
                }
                O();
            }
        } catch (Throwable th) {
            _thread = null;
            X();
            if (!T()) {
                O();
            }
            throw th;
        }
    }

    @Override // defpackage.Ed, defpackage.Dd
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
