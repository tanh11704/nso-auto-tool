package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import defpackage.AbstractC0572o6;
import defpackage.C0495m1;
import defpackage.C0509mf;
import defpackage.C0622pk;
import defpackage.C0630ps;
import defpackage.C0787u6;
import defpackage.Eh;
import defpackage.InterfaceC0751t6;
import defpackage.Nh;
import defpackage.RunnableC0459l1;
import defpackage.S2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MetadataImageReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class d implements Nh, b.a {
    public final Object a;
    public final a b;
    public int c;
    public final S2 d;
    public boolean e;
    public final Nh f;
    public Nh.a g;
    public Executor h;
    public final LongSparseArray<Eh> i;
    public final LongSparseArray<c> j;
    public int k;
    public final ArrayList l;
    public final ArrayList m;

    /* JADX INFO: compiled from: MetadataImageReader.java */
    public class a extends AbstractC0572o6 {
        public a() {
        }

        @Override // defpackage.AbstractC0572o6
        public final void b(InterfaceC0751t6 interfaceC0751t6) {
            d dVar = d.this;
            synchronized (dVar.a) {
                try {
                    if (dVar.e) {
                        return;
                    }
                    dVar.i.put(interfaceC0751t6.getTimestamp(), new C0787u6(interfaceC0751t6));
                    dVar.n();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public d(int i, int i2, int i3, int i4) {
        C0495m1 c0495m1 = new C0495m1(ImageReader.newInstance(i, i2, i3, i4));
        this.a = new Object();
        this.b = new a();
        this.c = 0;
        this.d = new S2(16, this);
        this.e = false;
        this.i = new LongSparseArray<>();
        this.j = new LongSparseArray<>();
        this.m = new ArrayList();
        this.f = c0495m1;
        this.k = 0;
        this.l = new ArrayList(i());
    }

    @Override // defpackage.Nh
    public final Surface a() {
        Surface surfaceA;
        synchronized (this.a) {
            surfaceA = this.f.a();
        }
        return surfaceA;
    }

    @Override // defpackage.Nh
    public final int b() {
        int iB;
        synchronized (this.a) {
            iB = this.f.b();
        }
        return iB;
    }

    @Override // defpackage.Nh
    public final int c() {
        int iC;
        synchronized (this.a) {
            iC = this.f.c();
        }
        return iC;
    }

    @Override // defpackage.Nh
    public final void close() {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                Iterator it = new ArrayList(this.l).iterator();
                while (it.hasNext()) {
                    ((c) it.next()).close();
                }
                this.l.clear();
                this.f.close();
                this.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.b.a
    public final void d(c cVar) {
        synchronized (this.a) {
            k(cVar);
        }
    }

    @Override // defpackage.Nh
    public final c e() {
        synchronized (this.a) {
            try {
                if (this.l.isEmpty()) {
                    return null;
                }
                if (this.k >= this.l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.l.size() - 1; i++) {
                    if (!this.m.contains(this.l.get(i))) {
                        arrayList.add((c) this.l.get(i));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).close();
                }
                int size = this.l.size();
                ArrayList arrayList2 = this.l;
                this.k = size;
                c cVar = (c) arrayList2.get(size - 1);
                this.m.add(cVar);
                return cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.Nh
    public final int f() {
        int iF;
        synchronized (this.a) {
            iF = this.f.f();
        }
        return iF;
    }

    @Override // defpackage.Nh
    public final void g() {
        synchronized (this.a) {
            this.f.g();
            this.g = null;
            this.h = null;
            this.c = 0;
        }
    }

    @Override // defpackage.Nh
    public final void h(Nh.a aVar, Executor executor) {
        synchronized (this.a) {
            aVar.getClass();
            this.g = aVar;
            executor.getClass();
            this.h = executor;
            this.f.h(this.d, executor);
        }
    }

    @Override // defpackage.Nh
    public final int i() {
        int i;
        synchronized (this.a) {
            i = this.f.i();
        }
        return i;
    }

    @Override // defpackage.Nh
    public final c j() {
        synchronized (this.a) {
            try {
                if (this.l.isEmpty()) {
                    return null;
                }
                if (this.k >= this.l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.l;
                int i = this.k;
                this.k = i + 1;
                c cVar = (c) arrayList.get(i);
                this.m.add(cVar);
                return cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(c cVar) {
        synchronized (this.a) {
            try {
                int iIndexOf = this.l.indexOf(cVar);
                if (iIndexOf >= 0) {
                    this.l.remove(iIndexOf);
                    int i = this.k;
                    if (iIndexOf <= i) {
                        this.k = i - 1;
                    }
                }
                this.m.remove(cVar);
                if (this.c > 0) {
                    m(this.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(C0630ps c0630ps) {
        Nh.a aVar;
        Executor executor;
        synchronized (this.a) {
            try {
                if (this.l.size() < i()) {
                    c0630ps.a(this);
                    this.l.add(c0630ps);
                    aVar = this.g;
                    executor = this.h;
                } else {
                    C0622pk.a("TAG");
                    c0630ps.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new RunnableC0459l1(this, 14, aVar));
            } else {
                aVar.f(this);
            }
        }
    }

    public final void m(Nh nh) {
        c cVarJ;
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                int size = this.j.size() + this.l.size();
                if (size >= nh.i()) {
                    C0622pk.a("MetadataImageReader");
                    return;
                }
                do {
                    try {
                        cVarJ = nh.j();
                        if (cVarJ != null) {
                            this.c--;
                            size++;
                            this.j.put(cVarJ.i().getTimestamp(), cVarJ);
                            n();
                        }
                    } catch (IllegalStateException unused) {
                        C0622pk.e(3, C0622pk.f("MetadataImageReader"));
                        cVarJ = null;
                    }
                    if (cVarJ == null || this.c <= 0) {
                        break;
                    }
                } while (size < nh.i());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        synchronized (this.a) {
            try {
                for (int size = this.i.size() - 1; size >= 0; size--) {
                    Eh eh = (Eh) this.i.valueAt(size);
                    long timestamp = eh.getTimestamp();
                    c cVar = (c) this.j.get(timestamp);
                    if (cVar != null) {
                        this.j.remove(timestamp);
                        this.i.removeAt(size);
                        l(new C0630ps(cVar, null, eh));
                    }
                }
                o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        synchronized (this.a) {
            try {
                if (this.j.size() != 0 && this.i.size() != 0) {
                    long jKeyAt = this.j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.i.keyAt(0);
                    C0509mf.d(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.j.size() - 1; size >= 0; size--) {
                            if (this.j.keyAt(size) < jKeyAt2) {
                                ((c) this.j.valueAt(size)).close();
                                this.j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.i.size() - 1; size2 >= 0; size2--) {
                            if (this.i.keyAt(size2) < jKeyAt) {
                                this.i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
