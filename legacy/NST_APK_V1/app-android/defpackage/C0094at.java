package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: at, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SingleTimeout.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0094at<T> extends Ps<T> {
    public final Ps a;
    public final TimeUnit c;
    public final Sr d;
    public final long b = 3;
    public final Ps e = null;

    /* JADX INFO: renamed from: at$a */
    /* JADX INFO: compiled from: SingleTimeout.java */
    public static final class a<T> extends AtomicReference<InterfaceC0865wc> implements Ws<T>, Runnable, InterfaceC0865wc {
        public final Ws<? super T> b;
        public final AtomicReference<InterfaceC0865wc> c = new AtomicReference<>();
        public final C0038a<T> d;
        public Ps e;
        public final long f;
        public final TimeUnit g;

        /* JADX INFO: renamed from: at$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SingleTimeout.java */
        public static final class C0038a<T> extends AtomicReference<InterfaceC0865wc> implements Ws<T> {
            public final Ws<? super T> b;

            public C0038a(Ws<? super T> ws) {
                this.b = ws;
            }

            @Override // defpackage.Ws
            public final void onError(Throwable th) {
                this.b.onError(th);
            }

            @Override // defpackage.Ws
            public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
                EnumC0973zc.e(this, interfaceC0865wc);
            }

            @Override // defpackage.Ws
            public final void onSuccess(T t) {
                this.b.onSuccess(t);
            }
        }

        public a(Ws<? super T> ws, Ps ps, long j, TimeUnit timeUnit) {
            this.b = ws;
            this.e = ps;
            this.f = j;
            this.g = timeUnit;
            if (ps != null) {
                this.d = new C0038a<>(ws);
            } else {
                this.d = null;
            }
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            EnumC0973zc.a(this);
            EnumC0973zc.a(this.c);
            C0038a<T> c0038a = this.d;
            if (c0038a != null) {
                EnumC0973zc.a(c0038a);
            }
        }

        @Override // defpackage.Ws
        public final void onError(Throwable th) {
            InterfaceC0865wc interfaceC0865wc = get();
            EnumC0973zc enumC0973zc = EnumC0973zc.DISPOSED;
            if (interfaceC0865wc == enumC0973zc || !compareAndSet(interfaceC0865wc, enumC0973zc)) {
                C0916xr.b(th);
            } else {
                EnumC0973zc.a(this.c);
                this.b.onError(th);
            }
        }

        @Override // defpackage.Ws
        public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
            EnumC0973zc.e(this, interfaceC0865wc);
        }

        @Override // defpackage.Ws
        public final void onSuccess(T t) {
            InterfaceC0865wc interfaceC0865wc = get();
            EnumC0973zc enumC0973zc = EnumC0973zc.DISPOSED;
            if (interfaceC0865wc == enumC0973zc || !compareAndSet(interfaceC0865wc, enumC0973zc)) {
                return;
            }
            EnumC0973zc.a(this.c);
            this.b.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC0865wc interfaceC0865wc = get();
            EnumC0973zc enumC0973zc = EnumC0973zc.DISPOSED;
            if (interfaceC0865wc == enumC0973zc || !compareAndSet(interfaceC0865wc, enumC0973zc)) {
                return;
            }
            if (interfaceC0865wc != null) {
                interfaceC0865wc.c();
            }
            Ps ps = this.e;
            if (ps != null) {
                this.e = null;
                ps.b(this.d);
                return;
            }
            Gd.a aVar = Gd.a;
            this.b.onError(new TimeoutException("The source did not signal an event for " + this.f + " " + this.g.toString().toLowerCase() + " and has been terminated."));
        }
    }

    public C0094at(Ss ss, TimeUnit timeUnit, Sr sr) {
        this.a = ss;
        this.c = timeUnit;
        this.d = sr;
    }

    @Override // defpackage.Ps
    public final void c(Ws<? super T> ws) {
        a aVar = new a(ws, this.e, this.b, this.c);
        ws.onSubscribe(aVar);
        EnumC0973zc.d(aVar.c, this.d.c(aVar, this.b, this.c));
        this.a.b(aVar);
    }
}
