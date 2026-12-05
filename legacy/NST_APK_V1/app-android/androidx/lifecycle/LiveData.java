package androidx.lifecycle;

import android.os.Looper;
import defpackage.C0247f3;
import defpackage.Cj;
import defpackage.Er;
import defpackage.Gn;
import defpackage.V0;
import java.util.Map;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class LiveData<T> {
    public static final Object k = new Object();
    public final Object a;
    public final Er<Gn<? super T>, LiveData<T>.c> b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final a j;

    public class LifecycleBoundObserver extends LiveData<T>.c implements d {
        public final Cj e;

        public LifecycleBoundObserver(Cj cj, Gn<? super T> gn) {
            super(gn);
            this.e = cj;
        }

        @Override // androidx.lifecycle.LiveData.c
        public final void b() {
            this.e.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        public final boolean c(Cj cj) {
            return this.e == cj;
        }

        @Override // androidx.lifecycle.d
        public final void d(Cj cj, androidx.lifecycle.c.b bVar) {
            Cj cj2 = this.e;
            androidx.lifecycle.c.EnumC0027c enumC0027cB = cj2.getLifecycle().b();
            if (enumC0027cB == androidx.lifecycle.c.EnumC0027c.DESTROYED) {
                LiveData.this.i(this.a);
                return;
            }
            androidx.lifecycle.c.EnumC0027c enumC0027c = null;
            while (enumC0027c != enumC0027cB) {
                a(e());
                enumC0027c = enumC0027cB;
                enumC0027cB = cj2.getLifecycle().b();
            }
        }

        @Override // androidx.lifecycle.LiveData.c
        public final boolean e() {
            return this.e.getLifecycle().b().a(androidx.lifecycle.c.EnumC0027c.STARTED);
        }
    }

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            synchronized (LiveData.this.a) {
                obj = LiveData.this.f;
                LiveData.this.f = LiveData.k;
            }
            LiveData.this.j(obj);
        }
    }

    public class b extends LiveData<T>.c {
        public b(LiveData liveData, Gn<? super T> gn) {
            super(gn);
        }

        @Override // androidx.lifecycle.LiveData.c
        public final boolean e() {
            return true;
        }
    }

    public LiveData(T t) {
        this.a = new Object();
        this.b = new Er<>();
        this.c = 0;
        this.f = k;
        this.j = new a();
        this.e = t;
        this.g = 0;
    }

    public static void a(String str) {
        C0247f3.o().c.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(V0.r("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.c cVar) {
        if (cVar.b) {
            if (!cVar.e()) {
                cVar.a(false);
                return;
            }
            int i = cVar.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            cVar.c = i2;
            cVar.a.a((Object) this.e);
        }
    }

    public final void c(LiveData<T>.c cVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (cVar != null) {
                b(cVar);
                cVar = null;
            } else {
                Er<Gn<? super T>, LiveData<T>.c> er = this.b;
                er.getClass();
                Er.d dVar = new Er.d();
                er.d.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((c) ((Map.Entry) dVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public T d() {
        T t = (T) this.e;
        if (t != k) {
            return t;
        }
        return null;
    }

    public final void e(Cj cj, Gn<? super T> gn) {
        a("observe");
        if (cj.getLifecycle().b() == androidx.lifecycle.c.EnumC0027c.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(cj, gn);
        LiveData<T>.c cVarC = this.b.c(gn, lifecycleBoundObserver);
        if (cVarC != null && !cVarC.c(cj)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarC != null) {
            return;
        }
        cj.getLifecycle().a(lifecycleBoundObserver);
    }

    public final void f(Gn<? super T> gn) {
        a("observeForever");
        b bVar = new b(this, gn);
        LiveData<T>.c cVarC = this.b.c(gn, bVar);
        if (cVarC instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarC != null) {
            return;
        }
        bVar.a(true);
    }

    public void i(Gn<? super T> gn) {
        a("removeObserver");
        LiveData<T>.c cVarD = this.b.d(gn);
        if (cVarD == null) {
            return;
        }
        cVarD.b();
        cVarD.a(false);
    }

    public abstract void j(T t);

    public LiveData() {
        this.a = new Object();
        this.b = new Er<>();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new a();
        this.e = obj;
        this.g = -1;
    }

    public abstract class c {
        public final Gn<? super T> a;
        public boolean b;
        public int c = -1;

        public c(Gn<? super T> gn) {
            this.a = gn;
        }

        public final void a(boolean z) {
            if (z == this.b) {
                return;
            }
            this.b = z;
            int i = z ? 1 : -1;
            LiveData liveData = LiveData.this;
            int i2 = liveData.c;
            liveData.c = i + i2;
            if (!liveData.d) {
                liveData.d = true;
                while (true) {
                    try {
                        int i3 = liveData.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            liveData.g();
                        } else if (z3) {
                            liveData.h();
                        }
                        i2 = i3;
                    } catch (Throwable th) {
                        liveData.d = false;
                        throw th;
                    }
                }
                liveData.d = false;
            }
            if (this.b) {
                liveData.c(this);
            }
        }

        public boolean c(Cj cj) {
            return false;
        }

        public abstract boolean e();

        public void b() {
        }
    }

    public void g() {
    }

    public void h() {
    }
}
