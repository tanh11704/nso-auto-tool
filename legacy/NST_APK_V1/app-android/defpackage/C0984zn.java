package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: zn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableDebounceTimed.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0984zn<T> extends B<T, T> {
    public final long d;
    public final TimeUnit e;
    public final Sr f;

    /* JADX INFO: renamed from: zn$a */
    /* JADX INFO: compiled from: ObservableDebounceTimed.java */
    public static final class a<T> extends AtomicReference<InterfaceC0865wc> implements Runnable, InterfaceC0865wc {
        public final T b;
        public final long c;
        public final b<T> d;
        public final AtomicBoolean e = new AtomicBoolean();

        public a(T t, long j, b<T> bVar) {
            this.b = t;
            this.c = j;
            this.d = bVar;
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            EnumC0973zc.a(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.e.compareAndSet(false, true)) {
                b<T> bVar = this.d;
                long j = this.c;
                T t = this.b;
                if (j == bVar.h) {
                    bVar.b.b(t);
                    EnumC0973zc.a(this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: zn$b */
    /* JADX INFO: compiled from: ObservableDebounceTimed.java */
    public static final class b<T> implements Fn<T>, InterfaceC0865wc {
        public final Fn<? super T> b;
        public final long c;
        public final TimeUnit d;
        public final Sr.b e;
        public InterfaceC0865wc f;
        public a g;
        public volatile long h;
        public boolean i;

        public b(C0344hs c0344hs, long j, TimeUnit timeUnit, Sr.b bVar) {
            this.b = c0344hs;
            this.c = j;
            this.d = timeUnit;
            this.e = bVar;
        }

        @Override // defpackage.Fn
        public final void a() {
            if (this.i) {
                return;
            }
            this.i = true;
            a aVar = this.g;
            if (aVar != null) {
                EnumC0973zc.a(aVar);
            }
            if (aVar != null) {
                aVar.run();
            }
            this.b.a();
            this.e.c();
        }

        @Override // defpackage.Fn
        public final void b(T t) {
            if (this.i) {
                return;
            }
            long j = this.h + 1;
            this.h = j;
            a aVar = this.g;
            if (aVar != null) {
                EnumC0973zc.a(aVar);
            }
            a aVar2 = new a(t, j, this);
            this.g = aVar2;
            EnumC0973zc.d(aVar2, this.e.b(aVar2, this.c, this.d));
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            this.f.c();
            this.e.c();
        }

        @Override // defpackage.Fn
        public final void onError(Throwable th) {
            if (this.i) {
                C0916xr.b(th);
                return;
            }
            a aVar = this.g;
            if (aVar != null) {
                EnumC0973zc.a(aVar);
            }
            this.i = true;
            this.b.onError(th);
            this.e.c();
        }

        @Override // defpackage.Fn
        public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
            if (EnumC0973zc.f(this.f, interfaceC0865wc)) {
                this.f = interfaceC0865wc;
                this.b.onSubscribe(this);
            }
        }
    }

    public C0984zn(C0948yn c0948yn, TimeUnit timeUnit, Sr sr) {
        super(c0948yn);
        this.d = 300L;
        this.e = timeUnit;
        this.f = sr;
    }

    @Override // defpackage.AbstractC0713s4
    public final void m(Fn<? super T> fn) {
        this.c.k(new b(new C0344hs(fn), this.d, this.e, this.f.a()));
    }
}
