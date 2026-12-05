package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: StrictSubscriber.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Nt<T> extends AtomicInteger implements We<T>, InterfaceC0095au {
    public final We b;
    public final C0892x3 c = new C0892x3();
    public final AtomicLong d = new AtomicLong();
    public final AtomicReference<InterfaceC0095au> e = new AtomicReference<>();
    public final AtomicBoolean f = new AtomicBoolean();
    public volatile boolean g;

    public Nt(We we) {
        this.b = we;
    }

    @Override // defpackage.We
    public final void a() {
        this.g = true;
        We we = this.b;
        C0892x3 c0892x3 = this.c;
        if (getAndIncrement() == 0) {
            Throwable thB = c0892x3.b();
            if (thB != null) {
                we.onError(thB);
            } else {
                we.a();
            }
        }
    }

    @Override // defpackage.We
    public final void b(T t) {
        if (get() == 0 && compareAndSet(0, 1)) {
            We we = this.b;
            we.b(t);
            if (decrementAndGet() != 0) {
                Throwable thB = this.c.b();
                if (thB != null) {
                    we.onError(thB);
                } else {
                    we.a();
                }
            }
        }
    }

    @Override // defpackage.InterfaceC0095au
    public final void cancel() {
        if (this.g) {
            return;
        }
        EnumC0132bu.a(this.e);
    }

    @Override // defpackage.InterfaceC0095au
    public final void d(long j) {
        if (j <= 0) {
            cancel();
            onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j));
            return;
        }
        AtomicReference<InterfaceC0095au> atomicReference = this.e;
        AtomicLong atomicLong = this.d;
        InterfaceC0095au interfaceC0095au = atomicReference.get();
        if (interfaceC0095au != null) {
            interfaceC0095au.d(j);
            return;
        }
        if (EnumC0132bu.c(j)) {
            C0548ni.a(atomicLong, j);
            InterfaceC0095au interfaceC0095au2 = atomicReference.get();
            if (interfaceC0095au2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    interfaceC0095au2.d(andSet);
                }
            }
        }
    }

    @Override // defpackage.We
    public final void i(InterfaceC0095au interfaceC0095au) {
        if (!this.f.compareAndSet(false, true)) {
            interfaceC0095au.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
            return;
        }
        this.b.i(this);
        AtomicReference<InterfaceC0095au> atomicReference = this.e;
        AtomicLong atomicLong = this.d;
        if (EnumC0132bu.b(atomicReference, interfaceC0095au)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                interfaceC0095au.d(andSet);
            }
        }
    }

    @Override // defpackage.We
    public final void onError(Throwable th) {
        this.g = true;
        We we = this.b;
        C0892x3 c0892x3 = this.c;
        if (!c0892x3.a(th)) {
            C0916xr.b(th);
        } else if (getAndIncrement() == 0) {
            we.onError(c0892x3.b());
        }
    }
}
