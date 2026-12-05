package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: compiled from: FlowableFlatMapMaybe.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Qe<T, R> extends AbstractC0744t<T, R> {
    public final InterfaceC0224eg<? super T, ? extends InterfaceC0874wl<? extends R>> c;
    public final boolean d;
    public final int e;

    /* JADX INFO: compiled from: FlowableFlatMapMaybe.java */
    public static final class a<T, R> extends AtomicInteger implements We<T>, InterfaceC0095au {
        public final We b;
        public final boolean c;
        public final int d;
        public final InterfaceC0224eg<? super T, ? extends InterfaceC0874wl<? extends R>> i;
        public InterfaceC0095au k;
        public volatile boolean l;
        public final AtomicLong e = new AtomicLong();
        public final O9 f = new O9(0);
        public final C0892x3 h = new C0892x3();
        public final AtomicInteger g = new AtomicInteger(1);
        public final AtomicReference<C0738st<R>> j = new AtomicReference<>();

        /* JADX INFO: renamed from: Qe$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableFlatMapMaybe.java */
        public final class C0008a extends AtomicReference<InterfaceC0865wc> implements InterfaceC0838vl<R>, InterfaceC0865wc {
            public C0008a() {
            }

            @Override // defpackage.InterfaceC0838vl
            public final void a() {
                a aVar = a.this;
                aVar.f.b(this);
                int i = aVar.get();
                AtomicInteger atomicInteger = aVar.g;
                int i2 = aVar.d;
                if (i == 0) {
                    if (aVar.compareAndSet(0, 1)) {
                        boolean z = atomicInteger.decrementAndGet() == 0;
                        C0738st<R> c0738st = aVar.j.get();
                        if (!z || (c0738st != null && !c0738st.isEmpty())) {
                            if (i2 != Integer.MAX_VALUE) {
                                aVar.k.d(1L);
                            }
                            if (aVar.decrementAndGet() == 0) {
                                return;
                            }
                            aVar.h();
                            return;
                        }
                        Throwable thB = aVar.h.b();
                        We we = aVar.b;
                        if (thB != null) {
                            we.onError(thB);
                            return;
                        } else {
                            we.a();
                            return;
                        }
                    }
                }
                atomicInteger.decrementAndGet();
                if (i2 != Integer.MAX_VALUE) {
                    aVar.k.d(1L);
                }
                aVar.e();
            }

            @Override // defpackage.InterfaceC0865wc
            public final void c() {
                EnumC0973zc.a(this);
            }

            @Override // defpackage.InterfaceC0838vl
            public final void onError(Throwable th) {
                a aVar = a.this;
                O9 o9 = aVar.f;
                o9.b(this);
                if (!aVar.h.a(th)) {
                    C0916xr.b(th);
                    return;
                }
                if (!aVar.c) {
                    aVar.k.cancel();
                    o9.c();
                } else if (aVar.d != Integer.MAX_VALUE) {
                    aVar.k.d(1L);
                }
                aVar.g.decrementAndGet();
                aVar.e();
            }

            @Override // defpackage.InterfaceC0838vl
            public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
                EnumC0973zc.e(this, interfaceC0865wc);
            }

            /* JADX WARN: Code duplicated, block: B:33:0x007c  */
            /* JADX WARN: Code duplicated, block: B:45:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
            @Override // defpackage.InterfaceC0838vl
            public final void onSuccess(R r) {
                C0738st<R> c0738stK;
                a aVar = a.this;
                aVar.f.b(this);
                if (aVar.get() == 0) {
                    if (aVar.compareAndSet(0, 1)) {
                        boolean z = aVar.g.decrementAndGet() == 0;
                        if (aVar.e.get() != 0) {
                            aVar.b.b(r);
                            C0738st<R> c0738st = aVar.j.get();
                            if (z && (c0738st == null || c0738st.isEmpty())) {
                                Throwable thB = aVar.h.b();
                                if (thB != null) {
                                    aVar.b.onError(thB);
                                    return;
                                } else {
                                    aVar.b.a();
                                    return;
                                }
                            }
                            C0548ni.v(aVar.e, 1L);
                            if (aVar.d != Integer.MAX_VALUE) {
                                aVar.k.d(1L);
                            }
                        } else {
                            C0738st<R> c0738stK2 = aVar.k();
                            synchronized (c0738stK2) {
                                c0738stK2.e(r);
                            }
                        }
                        if (aVar.decrementAndGet() == 0) {
                            return;
                        }
                    } else {
                        c0738stK = aVar.k();
                        synchronized (c0738stK) {
                            c0738stK.e(r);
                        }
                        aVar.g.decrementAndGet();
                        if (aVar.getAndIncrement() != 0) {
                            return;
                        }
                    }
                } else {
                    c0738stK = aVar.k();
                    synchronized (c0738stK) {
                        c0738stK.e(r);
                        aVar.g.decrementAndGet();
                        if (aVar.getAndIncrement() != 0) {
                            return;
                        }
                    }
                }
                aVar.h();
            }
        }

        public a(We we, InterfaceC0224eg<? super T, ? extends InterfaceC0874wl<? extends R>> interfaceC0224eg, boolean z, int i) {
            this.b = we;
            this.i = interfaceC0224eg;
            this.c = z;
            this.d = i;
        }

        @Override // defpackage.We
        public final void a() {
            this.g.decrementAndGet();
            e();
        }

        @Override // defpackage.We
        public final void b(T t) {
            try {
                InterfaceC0874wl<? extends R> interfaceC0874wlMo0apply = this.i.mo0apply(t);
                C0840vn.b("The mapper returned a null MaybeSource", interfaceC0874wlMo0apply);
                InterfaceC0874wl<? extends R> interfaceC0874wl = interfaceC0874wlMo0apply;
                this.g.getAndIncrement();
                C0008a c0008a = new C0008a();
                if (this.l || !this.f.a(c0008a)) {
                    return;
                }
                interfaceC0874wl.a(c0008a);
            } catch (Throwable th) {
                C0505mb.J(th);
                this.k.cancel();
                onError(th);
            }
        }

        public final void c() {
            C0738st<R> c0738st = this.j.get();
            if (c0738st != null) {
                c0738st.clear();
            }
        }

        @Override // defpackage.InterfaceC0095au
        public final void cancel() {
            this.l = true;
            this.k.cancel();
            this.f.c();
        }

        @Override // defpackage.InterfaceC0095au
        public final void d(long j) {
            if (EnumC0132bu.c(j)) {
                C0548ni.a(this.e, j);
                e();
            }
        }

        public final void e() {
            if (getAndIncrement() == 0) {
                h();
            }
        }

        public final void h() {
            We we = this.b;
            AtomicInteger atomicInteger = this.g;
            AtomicReference<C0738st<R>> atomicReference = this.j;
            int iAddAndGet = 1;
            do {
                long j = this.e.get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        break;
                    }
                    if (this.l) {
                        c();
                        return;
                    }
                    if (!this.c && this.h.get() != null) {
                        Throwable thB = this.h.b();
                        c();
                        we.onError(thB);
                        return;
                    }
                    boolean z = atomicInteger.get() == 0;
                    C0738st<R> c0738st = atomicReference.get();
                    R rH = c0738st != null ? c0738st.h() : null;
                    boolean z2 = rH == null;
                    if (z && z2) {
                        Throwable thB2 = this.h.b();
                        if (thB2 != null) {
                            we.onError(thB2);
                            return;
                        } else {
                            we.a();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    we.b(rH);
                    j2++;
                }
                if (j2 == j) {
                    if (this.l) {
                        c();
                        return;
                    }
                    if (!this.c && this.h.get() != null) {
                        Throwable thB3 = this.h.b();
                        c();
                        we.onError(thB3);
                        return;
                    }
                    boolean z3 = atomicInteger.get() == 0;
                    C0738st<R> c0738st2 = atomicReference.get();
                    boolean z4 = c0738st2 == null || c0738st2.isEmpty();
                    if (z3 && z4) {
                        Throwable thB4 = this.h.b();
                        if (thB4 != null) {
                            we.onError(thB4);
                            return;
                        } else {
                            we.a();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    C0548ni.v(this.e, j2);
                    if (this.d != Integer.MAX_VALUE) {
                        this.k.d(j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.We
        public final void i(InterfaceC0095au interfaceC0095au) {
            if (EnumC0132bu.e(this.k, interfaceC0095au)) {
                this.k = interfaceC0095au;
                this.b.i(this);
                int i = this.d;
                if (i == Integer.MAX_VALUE) {
                    interfaceC0095au.d(StopTimeControl.RESET);
                } else {
                    interfaceC0095au.d(i);
                }
            }
        }

        public final C0738st<R> k() {
            while (true) {
                AtomicReference<C0738st<R>> atomicReference = this.j;
                C0738st<R> c0738st = atomicReference.get();
                if (c0738st != null) {
                    return c0738st;
                }
                C0738st<R> c0738st2 = new C0738st<>(Me.a);
                while (!atomicReference.compareAndSet(null, c0738st2)) {
                    if (atomicReference.get() != null) {
                    }
                }
                return c0738st2;
            }
        }

        @Override // defpackage.We
        public final void onError(Throwable th) {
            this.g.decrementAndGet();
            if (!this.h.a(th)) {
                C0916xr.b(th);
                return;
            }
            if (!this.c) {
                this.f.c();
            }
            e();
        }
    }

    public Qe(Se se, C0646q8 c0646q8) {
        super(se);
        this.c = c0646q8;
        this.d = false;
        this.e = ReverbSourceControl.DISCONNECT;
    }

    @Override // defpackage.Me
    public final void c(We we) {
        this.b.b(new a(we, this.c, this.d, this.e));
    }
}
