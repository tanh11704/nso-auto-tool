package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Jg extends AbstractExecutorService implements ScheduledExecutorService {
    public final Handler b;

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    public class a extends ThreadLocal<ScheduledExecutorService> {
        @Override // java.lang.ThreadLocal
        public final ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return C0505mb.E();
            }
            if (Looper.myLooper() != null) {
                return new Jg(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    public class b implements Callable<Void> {
        public final /* synthetic */ Runnable b;

        public b(Runnable runnable) {
            this.b = runnable;
        }

        @Override // java.util.concurrent.Callable
        public final Void call() {
            this.b.run();
            return null;
        }
    }

    static {
        new a();
    }

    public Jg(Handler handler) {
        this.b = handler;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(Jg.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Handler handler = this.b;
        if (handler.post(runnable)) {
            return;
        }
        throw new RejectedExecutionException(handler + " is shutting down");
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return schedule(new b(runnable), j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(Jg.class.getSimpleName().concat(" does not yet support fixed-rate scheduling."));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(Jg.class.getSimpleName().concat(" does not yet support fixed-delay scheduling."));
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException(Jg.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(Jg.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    public static class c<V> implements RunnableScheduledFuture<V> {
        public final AtomicReference<C0607p5.a<V>> b = new AtomicReference<>(null);
        public final long c;
        public final Callable<V> d;
        public final C0607p5.d e;

        /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
        public class a implements C0607p5.c<V> {
            public final /* synthetic */ Handler b;
            public final /* synthetic */ Callable c;

            /* JADX INFO: renamed from: Jg$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
            public class RunnableC0002a implements Runnable {
                public RunnableC0002a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = a.this;
                    if (c.this.b.getAndSet(null) != null) {
                        aVar.b.removeCallbacks(c.this);
                    }
                }
            }

            public a(Handler handler, Callable callable) {
                this.b = handler;
                this.c = callable;
            }

            @Override // defpackage.C0607p5.c
            public final Object e(C0607p5.a<V> aVar) {
                RunnableC0002a runnableC0002a = new RunnableC0002a();
                ExecutorC0470lc executorC0470lcP = C0505mb.p();
                Vq<Void> vq = aVar.c;
                if (vq != null) {
                    vq.a(runnableC0002a, executorC0470lcP);
                }
                c.this.b.set(aVar);
                return "HandlerScheduledFuture-" + this.c.toString();
            }
        }

        public c(Handler handler, long j, Callable<V> callable) {
            this.c = j;
            this.d = callable;
            this.e = C0607p5.a(new a(handler, callable));
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            return this.e.cancel(z);
        }

        @Override // java.lang.Comparable
        public final int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return (getDelay(timeUnit) > delayed.getDelay(timeUnit) ? 1 : (getDelay(timeUnit) == delayed.getDelay(timeUnit) ? 0 : -1));
        }

        @Override // java.util.concurrent.Future
        public final V get() {
            return (V) this.e.c.get();
        }

        @Override // java.util.concurrent.Delayed
        public final long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.c - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.e.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.e.c.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public final boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            C0607p5.a andSet = this.b.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.a(this.d.call());
                } catch (Exception e) {
                    andSet.b(e);
                }
            }
        }

        @Override // java.util.concurrent.Future
        public final V get(long j, TimeUnit timeUnit) {
            return (V) this.e.c.get(j, timeUnit);
        }
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
        long jConvert = TimeUnit.MILLISECONDS.convert(j, timeUnit) + SystemClock.uptimeMillis();
        Handler handler = this.b;
        c cVar = new c(handler, jConvert, callable);
        if (handler.postAtTime(cVar, jConvert)) {
            return cVar;
        }
        return new Th.b(new RejectedExecutionException(handler + " is shutting down"));
    }
}
