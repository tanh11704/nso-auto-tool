package androidx.camera.lifecycle;

import android.os.Build;
import androidx.lifecycle.c;
import androidx.lifecycle.f;
import defpackage.AbstractC0455kx;
import defpackage.Bj;
import defpackage.Cj;
import defpackage.F7;
import defpackage.InterfaceC0464l6;
import defpackage.InterfaceC0486ls;
import defpackage.InterfaceC0501m7;
import defpackage.M6;
import defpackage.P6;
import defpackage.Zn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
final class LifecycleCamera implements Bj, InterfaceC0464l6 {
    public final Cj b;
    public final F7 c;
    public final Object a = new Object();
    public boolean d = false;

    public LifecycleCamera(Cj cj, F7 f7) {
        this.b = cj;
        this.c = f7;
        if (cj.getLifecycle().b().a(c.EnumC0027c.STARTED)) {
            f7.j();
        } else {
            f7.s();
        }
        cj.getLifecycle().a(this);
    }

    @Override // defpackage.InterfaceC0464l6
    public final InterfaceC0501m7 a() {
        return this.c.q;
    }

    public final void c(M6 m6) {
        F7 f7 = this.c;
        synchronized (f7.k) {
            if (m6 == null) {
                try {
                    m6 = P6.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!f7.e.isEmpty() && !((P6.a) f7.j).E.equals(((P6.a) m6).E)) {
                throw new IllegalStateException("Need to unbind all use cases before binding with extension enabled");
            }
            f7.j = m6;
            InterfaceC0486ls interfaceC0486ls = (InterfaceC0486ls) ((Zn) ((P6.a) m6).r()).q(M6.c, null);
            if (interfaceC0486ls != null) {
                interfaceC0486ls.c();
                f7.p.getClass();
            } else {
                f7.p.getClass();
            }
            f7.a.c(f7.j);
        }
    }

    public final void j(List list) {
        synchronized (this.a) {
            this.c.d(list);
        }
    }

    public final Cj m() {
        Cj cj;
        synchronized (this.a) {
            cj = this.b;
        }
        return cj;
    }

    public final List<AbstractC0455kx> o() {
        List<AbstractC0455kx> listUnmodifiableList;
        synchronized (this.a) {
            listUnmodifiableList = Collections.unmodifiableList(this.c.v());
        }
        return listUnmodifiableList;
    }

    @f(c.b.ON_DESTROY)
    public void onDestroy(Cj cj) {
        synchronized (this.a) {
            F7 f7 = this.c;
            f7.z((ArrayList) f7.v());
        }
    }

    @f(c.b.ON_PAUSE)
    public void onPause(Cj cj) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.c.a.b(false);
        }
    }

    @f(c.b.ON_RESUME)
    public void onResume(Cj cj) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.c.a.b(true);
        }
    }

    @f(c.b.ON_START)
    public void onStart(Cj cj) {
        synchronized (this.a) {
            try {
                if (!this.d) {
                    this.c.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @f(c.b.ON_STOP)
    public void onStop(Cj cj) {
        synchronized (this.a) {
            try {
                if (!this.d) {
                    this.c.s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean p(AbstractC0455kx abstractC0455kx) {
        boolean zContains;
        synchronized (this.a) {
            zContains = ((ArrayList) this.c.v()).contains(abstractC0455kx);
        }
        return zContains;
    }

    public final void q() {
        synchronized (this.a) {
            try {
                if (this.d) {
                    return;
                }
                onStop(this.b);
                this.d = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        synchronized (this.a) {
            F7 f7 = this.c;
            f7.z((ArrayList) f7.v());
        }
    }

    public final void s() {
        synchronized (this.a) {
            try {
                if (this.d) {
                    this.d = false;
                    if (this.b.getLifecycle().b().a(c.EnumC0027c.STARTED)) {
                        onStart(this.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
