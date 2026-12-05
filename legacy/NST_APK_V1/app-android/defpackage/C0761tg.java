package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: tg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FutureChain.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0761tg<V> implements Xj<V> {
    public final Xj<V> b;
    public C0607p5.a<V> c;

    /* JADX INFO: renamed from: tg$a */
    /* JADX INFO: compiled from: FutureChain.java */
    public class a implements C0607p5.c<V> {
        public a() {
        }

        @Override // defpackage.C0607p5.c
        public final Object e(C0607p5.a<V> aVar) {
            C0761tg c0761tg = C0761tg.this;
            C0509mf.i("The result can only set once!", c0761tg.c == null);
            c0761tg.c = aVar;
            return "FutureChain[" + c0761tg + "]";
        }
    }

    public C0761tg(Xj<V> xj) {
        xj.getClass();
        this.b = xj;
    }

    public static <V> C0761tg<V> b(Xj<V> xj) {
        return xj instanceof C0761tg ? (C0761tg) xj : new C0761tg<>(xj);
    }

    @Override // defpackage.Xj
    public final void a(Runnable runnable, Executor executor) {
        this.b.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.b.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }

    public C0761tg() {
        this.b = C0607p5.a(new a());
    }
}
