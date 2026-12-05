package defpackage;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: j7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraExecutor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ExecutorC0393j7 implements Executor {
    public static final a d = new a();
    public final Object b = new Object();
    public ThreadPoolExecutor c;

    /* JADX INFO: renamed from: j7$a */
    /* JADX INFO: compiled from: CameraExecutor.java */
    public class a implements ThreadFactory {
        public final AtomicInteger b = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            Locale locale = Locale.US;
            thread.setName("CameraX-core_camera_" + this.b.getAndIncrement());
            return thread;
        }
    }

    public ExecutorC0393j7() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), d);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandlerC0359i7());
        this.c = threadPoolExecutor;
    }

    public final void a(InterfaceC0429k7 interfaceC0429k7) {
        ThreadPoolExecutor threadPoolExecutor;
        interfaceC0429k7.getClass();
        synchronized (this.b) {
            try {
                if (this.c.isShutdown()) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), d);
                    threadPoolExecutor2.setRejectedExecutionHandler(new RejectedExecutionHandlerC0359i7());
                    this.c = threadPoolExecutor2;
                }
                threadPoolExecutor = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, interfaceC0429k7.c().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.b) {
            this.c.execute(runnable);
        }
    }
}
