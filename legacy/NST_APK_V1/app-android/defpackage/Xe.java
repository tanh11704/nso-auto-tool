package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: FlowableUnsubscribeOn.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Xe<T> extends AbstractC0744t<T, T> {
    public final Sr c;

    /* JADX INFO: compiled from: FlowableUnsubscribeOn.java */
    public static final class a<T> extends AtomicBoolean implements We<T>, InterfaceC0095au {
        public final We b;
        public final Sr c;
        public InterfaceC0095au d;

        /* JADX INFO: renamed from: Xe$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableUnsubscribeOn.java */
        public final class RunnableC0012a implements Runnable {
            public RunnableC0012a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.d.cancel();
            }
        }

        public a(We we, Sr sr) {
            this.b = we;
            this.c = sr;
        }

        @Override // defpackage.We
        public final void a() {
            if (get()) {
                return;
            }
            this.b.a();
        }

        @Override // defpackage.We
        public final void b(T t) {
            if (get()) {
                return;
            }
            this.b.b(t);
        }

        @Override // defpackage.InterfaceC0095au
        public final void cancel() {
            if (compareAndSet(false, true)) {
                this.c.b(new RunnableC0012a());
            }
        }

        @Override // defpackage.InterfaceC0095au
        public final void d(long j) {
            this.d.d(j);
        }

        @Override // defpackage.We
        public final void i(InterfaceC0095au interfaceC0095au) {
            if (EnumC0132bu.e(this.d, interfaceC0095au)) {
                this.d = interfaceC0095au;
                this.b.i(this);
            }
        }

        @Override // defpackage.We
        public final void onError(Throwable th) {
            if (get()) {
                C0916xr.b(th);
            } else {
                this.b.onError(th);
            }
        }
    }

    public Xe(Ve ve, Md md) {
        super(ve);
        this.c = md;
    }

    @Override // defpackage.Me
    public final void c(We we) {
        this.b.b(new a(we, this.c));
    }
}
