package defpackage;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DeferrableSurface.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Eb {
    public static final Size i = new Size(0, 0);
    public static final boolean j = C0622pk.d("DeferrableSurface");
    public static final AtomicInteger k = new AtomicInteger(0);
    public static final AtomicInteger l = new AtomicInteger(0);
    public final Object a;
    public int b;
    public boolean c;
    public C0607p5.a<Void> d;
    public final C0607p5.d e;
    public final Size f;
    public final int g;
    public Class<?> h;

    /* JADX INFO: compiled from: DeferrableSurface.java */
    public static final class a extends Exception {
        public final Eb b;

        public a(String str, Eb eb) {
            super(str);
            this.b = eb;
        }
    }

    /* JADX INFO: compiled from: DeferrableSurface.java */
    public static final class b extends Exception {
        public b() {
            super("Surface request will not complete.");
        }
    }

    public Eb() {
        this(i, 0);
    }

    public final void a() {
        C0607p5.a<Void> aVar;
        synchronized (this.a) {
            try {
                if (this.c) {
                    aVar = null;
                } else {
                    this.c = true;
                    if (this.b == 0) {
                        aVar = this.d;
                        this.d = null;
                    } else {
                        aVar = null;
                    }
                    if (C0622pk.d("DeferrableSurface")) {
                        toString();
                        C0622pk.a("DeferrableSurface");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.a(null);
        }
    }

    public final void b() {
        C0607p5.a<Void> aVar;
        synchronized (this.a) {
            try {
                int i2 = this.b;
                if (i2 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i3 = i2 - 1;
                this.b = i3;
                if (i3 == 0 && this.c) {
                    aVar = this.d;
                    this.d = null;
                } else {
                    aVar = null;
                }
                if (C0622pk.d("DeferrableSurface")) {
                    toString();
                    C0622pk.a("DeferrableSurface");
                    if (this.b == 0) {
                        e("Surface no longer in use", l.get(), k.decrementAndGet());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.a(null);
        }
    }

    public final Xj<Surface> c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new Th.a(new a("DeferrableSurface already closed.", this));
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i2 = this.b;
                if (i2 == 0 && this.c) {
                    throw new a("Cannot begin use on a closed surface.", this);
                }
                this.b = i2 + 1;
                if (C0622pk.d("DeferrableSurface")) {
                    if (this.b == 1) {
                        e("New surface in use", l.get(), k.incrementAndGet());
                    }
                    toString();
                    C0622pk.a("DeferrableSurface");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(String str, int i2, int i3) {
        if (!j && C0622pk.d("DeferrableSurface")) {
            C0622pk.a("DeferrableSurface");
        }
        toString();
        C0622pk.a("DeferrableSurface");
    }

    public abstract Xj<Surface> f();

    public Eb(Size size, int i2) {
        this.a = new Object();
        this.b = 0;
        this.c = false;
        this.f = size;
        this.g = i2;
        C0607p5.d dVarA = C0607p5.a(new S2(11, this));
        this.e = dVarA;
        if (C0622pk.d("DeferrableSurface")) {
            e("Surface created", l.incrementAndGet(), k.get());
            dVarA.c.a(new RunnableC0459l1(this, 8, Log.getStackTraceString(new Exception())), C0505mb.p());
        }
    }
}
