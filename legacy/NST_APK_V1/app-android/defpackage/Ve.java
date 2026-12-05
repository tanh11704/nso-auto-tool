package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableSubscribeOn.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ve<T> extends AbstractC0744t<T, T> {
    public final Sr c;
    public final boolean d;

    /* JADX INFO: compiled from: FlowableSubscribeOn.java */
    public static final class a<T> extends AtomicReference<Thread> implements We<T>, InterfaceC0095au, Runnable {
        public final We b;
        public final Sr.b c;
        public final AtomicReference<InterfaceC0095au> d = new AtomicReference<>();
        public final AtomicLong e = new AtomicLong();
        public final boolean f;
        public InterfaceC0091aq<T> g;

        /* JADX INFO: renamed from: Ve$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableSubscribeOn.java */
        public static final class RunnableC0011a implements Runnable {
            public final InterfaceC0095au b;
            public final long c;

            public RunnableC0011a(long j, InterfaceC0095au interfaceC0095au) {
                this.b = interfaceC0095au;
                this.c = j;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.b.d(this.c);
            }
        }

        public a(We we, Sr.b bVar, InterfaceC0091aq<T> interfaceC0091aq, boolean z) {
            this.b = we;
            this.c = bVar;
            this.g = interfaceC0091aq;
            this.f = !z;
        }

        @Override // defpackage.We
        public final void a() {
            this.b.a();
            this.c.c();
        }

        @Override // defpackage.We
        public final void b(T t) {
            this.b.b(t);
        }

        public final void c(long j, InterfaceC0095au interfaceC0095au) {
            if (this.f || Thread.currentThread() == get()) {
                interfaceC0095au.d(j);
            } else {
                this.c.a(new RunnableC0011a(j, interfaceC0095au));
            }
        }

        @Override // defpackage.InterfaceC0095au
        public final void cancel() {
            EnumC0132bu.a(this.d);
            this.c.c();
        }

        @Override // defpackage.InterfaceC0095au
        public final void d(long j) {
            if (EnumC0132bu.c(j)) {
                AtomicReference<InterfaceC0095au> atomicReference = this.d;
                InterfaceC0095au interfaceC0095au = atomicReference.get();
                if (interfaceC0095au != null) {
                    c(j, interfaceC0095au);
                    return;
                }
                AtomicLong atomicLong = this.e;
                C0548ni.a(atomicLong, j);
                InterfaceC0095au interfaceC0095au2 = atomicReference.get();
                if (interfaceC0095au2 != null) {
                    long andSet = atomicLong.getAndSet(0L);
                    if (andSet != 0) {
                        c(andSet, interfaceC0095au2);
                    }
                }
            }
        }

        @Override // defpackage.We
        public final void i(InterfaceC0095au interfaceC0095au) {
            if (EnumC0132bu.b(this.d, interfaceC0095au)) {
                long andSet = this.e.getAndSet(0L);
                if (andSet != 0) {
                    c(andSet, interfaceC0095au);
                }
            }
        }

        @Override // defpackage.We
        public final void onError(Throwable th) {
            this.b.onError(th);
            this.c.c();
        }

        @Override // java.lang.Runnable
        public final void run() {
            lazySet(Thread.currentThread());
            InterfaceC0091aq<T> interfaceC0091aq = this.g;
            this.g = null;
            interfaceC0091aq.a(this);
        }
    }

    public Ve(Me<T> me, Sr sr, boolean z) {
        super(me);
        this.c = sr;
        this.d = z;
    }

    @Override // defpackage.Me
    public final void c(We we) {
        Sr.b bVarA = this.c.a();
        a aVar = new a(we, bVarA, this.b, this.d);
        we.i(aVar);
        bVarA.a(aVar);
    }
}
