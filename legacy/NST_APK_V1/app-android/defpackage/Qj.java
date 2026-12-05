package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ListFuture.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Qj<V> implements Xj<List<V>> {
    public List<? extends Xj<? extends V>> b;
    public ArrayList c;
    public final boolean d;
    public final AtomicInteger e;
    public final C0607p5.d f = C0607p5.a(new Nj(this));
    public C0607p5.a<List<V>> g;

    public Qj(ArrayList arrayList, boolean z, ExecutorC0470lc executorC0470lc) {
        this.b = arrayList;
        this.c = new ArrayList(arrayList.size());
        this.d = z;
        this.e = new AtomicInteger(arrayList.size());
        a(new Oj(0, this), C0505mb.p());
        if (this.b.isEmpty()) {
            this.g.a(new ArrayList(this.c));
            return;
        }
        for (int i = 0; i < this.b.size(); i++) {
            this.c.add(null);
        }
        List<? extends Xj<? extends V>> list = this.b;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Xj<? extends V> xj = list.get(i2);
            xj.a(new Pj(this, i2, xj), executorC0470lc);
        }
    }

    @Override // defpackage.Xj
    public final void a(Runnable runnable, Executor executor) {
        this.f.c.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        List<? extends Xj<? extends V>> list = this.b;
        if (list != null) {
            Iterator<? extends Xj<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z);
            }
        }
        return this.f.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.f.c.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f.c.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        List<? extends Xj<? extends V>> list = this.b;
        if (list != null && !isDone()) {
            loop0: for (Xj<? extends V> xj : list) {
                while (!xj.isDone()) {
                    try {
                        xj.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e2) {
                        throw e2;
                    } catch (Throwable unused) {
                        if (this.d) {
                            return (List) this.f.c.get();
                        }
                    }
                }
            }
        }
        return (List) this.f.c.get();
    }
}
