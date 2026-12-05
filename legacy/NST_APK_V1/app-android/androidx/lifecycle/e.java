package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.os.Looper;
import defpackage.Bj;
import defpackage.C0247f3;
import defpackage.C0508me;
import defpackage.Cj;
import defpackage.Ej;
import defpackage.Er;
import defpackage.Rf;
import defpackage.V0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LifecycleRegistry.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class e extends c {
    public final WeakReference<Cj> c;
    public C0508me<Bj, a> a = new C0508me<>();
    public int d = 0;
    public boolean e = false;
    public boolean f = false;
    public final ArrayList<c.EnumC0027c> g = new ArrayList<>();
    public c.EnumC0027c b = c.EnumC0027c.INITIALIZED;
    public final boolean h = true;

    /* JADX INFO: compiled from: LifecycleRegistry.java */
    public static class a {
        public c.EnumC0027c a;
        public final d b;

        public a(Bj bj, c.EnumC0027c enumC0027c) {
            d reflectiveGenericLifecycleObserver;
            HashMap map = Ej.a;
            boolean z = bj instanceof d;
            boolean z2 = bj instanceof Rf;
            if (z && z2) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((Rf) bj, (d) bj);
            } else if (z2) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((Rf) bj, null);
            } else if (z) {
                reflectiveGenericLifecycleObserver = (d) bj;
            } else {
                Class<?> cls = bj.getClass();
                if (Ej.c(cls) == 2) {
                    List list = (List) Ej.b.get(cls);
                    if (list.size() == 1) {
                        reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(Ej.a((Constructor) list.get(0), bj));
                    } else {
                        b[] bVarArr = new b[list.size()];
                        for (int i = 0; i < list.size(); i++) {
                            bVarArr[i] = Ej.a((Constructor) list.get(i), bj);
                        }
                        reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(bVarArr);
                    }
                } else {
                    reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(bj);
                }
            }
            this.b = reflectiveGenericLifecycleObserver;
            this.a = enumC0027c;
        }

        public final void a(Cj cj, c.b bVar) {
            c.EnumC0027c enumC0027cA = bVar.a();
            c.EnumC0027c enumC0027c = this.a;
            if (enumC0027cA.compareTo(enumC0027c) < 0) {
                enumC0027c = enumC0027cA;
            }
            this.a = enumC0027c;
            this.b.d(cj, bVar);
            this.a = enumC0027cA;
        }
    }

    public e(Cj cj) {
        this.c = new WeakReference<>(cj);
    }

    @Override // androidx.lifecycle.c
    public final void a(Bj bj) {
        Cj cj;
        c.b bVar;
        e("addObserver");
        c.EnumC0027c enumC0027c = this.b;
        c.EnumC0027c enumC0027c2 = c.EnumC0027c.DESTROYED;
        if (enumC0027c != enumC0027c2) {
            enumC0027c2 = c.EnumC0027c.INITIALIZED;
        }
        a aVar = new a(bj, enumC0027c2);
        if (this.a.c(bj, aVar) == null && (cj = this.c.get()) != null) {
            boolean z = this.d != 0 || this.e;
            c.EnumC0027c enumC0027cD = d(bj);
            this.d++;
            while (aVar.a.compareTo(enumC0027cD) < 0 && this.a.f.containsKey(bj)) {
                this.g.add(aVar.a);
                int iOrdinal = aVar.a.ordinal();
                if (iOrdinal == 1) {
                    bVar = c.b.ON_CREATE;
                } else if (iOrdinal != 2) {
                    bVar = iOrdinal != 3 ? null : c.b.ON_RESUME;
                } else {
                    bVar = c.b.ON_START;
                }
                if (bVar == null) {
                    throw new IllegalStateException("no event up from " + aVar.a);
                }
                aVar.a(cj, bVar);
                ArrayList<c.EnumC0027c> arrayList = this.g;
                arrayList.remove(arrayList.size() - 1);
                enumC0027cD = d(bj);
            }
            if (!z) {
                h();
            }
            this.d--;
        }
    }

    @Override // androidx.lifecycle.c
    public final c.EnumC0027c b() {
        return this.b;
    }

    @Override // androidx.lifecycle.c
    public final void c(Bj bj) {
        e("removeObserver");
        this.a.d(bj);
    }

    public final c.EnumC0027c d(Bj bj) {
        HashMap<Bj, Er.c<Bj, a>> map = this.a.f;
        Er.c<Bj, a> cVar = map.containsKey(bj) ? map.get(bj).e : null;
        c.EnumC0027c enumC0027c = cVar != null ? cVar.c.a : null;
        ArrayList<c.EnumC0027c> arrayList = this.g;
        c.EnumC0027c enumC0027c2 = arrayList.isEmpty() ? null : (c.EnumC0027c) V0.n(arrayList, 1);
        c.EnumC0027c enumC0027c3 = this.b;
        if (enumC0027c == null || enumC0027c.compareTo(enumC0027c3) >= 0) {
            enumC0027c = enumC0027c3;
        }
        return (enumC0027c2 == null || enumC0027c2.compareTo(enumC0027c) >= 0) ? enumC0027c : enumC0027c2;
    }

    @SuppressLint({"RestrictedApi"})
    public final void e(String str) {
        if (this.h) {
            C0247f3.o().c.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(V0.r("Method ", str, " must be called on the main thread"));
            }
        }
    }

    public final void f(c.b bVar) {
        e("handleLifecycleEvent");
        g(bVar.a());
    }

    public final void g(c.EnumC0027c enumC0027c) {
        c.EnumC0027c enumC0027c2 = this.b;
        if (enumC0027c2 == enumC0027c) {
            return;
        }
        c.EnumC0027c enumC0027c3 = c.EnumC0027c.INITIALIZED;
        c.EnumC0027c enumC0027c4 = c.EnumC0027c.DESTROYED;
        if (enumC0027c2 == enumC0027c3 && enumC0027c == enumC0027c4) {
            throw new IllegalStateException("no event down from " + this.b);
        }
        this.b = enumC0027c;
        if (this.e || this.d != 0) {
            this.f = true;
            return;
        }
        this.e = true;
        h();
        this.e = false;
        if (this.b == enumC0027c4) {
            this.a = new C0508me<>();
        }
    }

    public final void h() {
        c.b bVar;
        c.b bVar2;
        Cj cj = this.c.get();
        if (cj == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C0508me<Bj, a> c0508me = this.a;
            if (c0508me.e != 0) {
                a aVar = c0508me.b.c;
                c.EnumC0027c enumC0027c = aVar.a;
                c.EnumC0027c enumC0027c2 = c0508me.c.c.a;
                if (enumC0027c != enumC0027c2 || this.b != enumC0027c2) {
                    this.f = false;
                    if (this.b.compareTo(aVar.a) < 0) {
                        C0508me<Bj, a> c0508me2 = this.a;
                        Er.b bVar3 = new Er.b(c0508me2.c, c0508me2.b);
                        c0508me2.d.put(bVar3, Boolean.FALSE);
                        while (bVar3.hasNext() && !this.f) {
                            Map.Entry entry = (Map.Entry) bVar3.next();
                            a aVar2 = (a) entry.getValue();
                            while (aVar2.a.compareTo(this.b) > 0 && !this.f) {
                                if (!this.a.f.containsKey((Bj) entry.getKey())) {
                                    break;
                                }
                                int iOrdinal = aVar2.a.ordinal();
                                if (iOrdinal == 2) {
                                    bVar2 = c.b.ON_DESTROY;
                                } else if (iOrdinal != 3) {
                                    bVar2 = iOrdinal != 4 ? null : c.b.ON_PAUSE;
                                } else {
                                    bVar2 = c.b.ON_STOP;
                                }
                                if (bVar2 == null) {
                                    throw new IllegalStateException("no event down from " + aVar2.a);
                                }
                                this.g.add(bVar2.a());
                                aVar2.a(cj, bVar2);
                                ArrayList<c.EnumC0027c> arrayList = this.g;
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                    Er.c<Bj, a> cVar = this.a.c;
                    if (!this.f && cVar != null && this.b.compareTo(cVar.c.a) > 0) {
                        C0508me<Bj, a> c0508me3 = this.a;
                        c0508me3.getClass();
                        Er.d dVar = new Er.d();
                        c0508me3.d.put(dVar, Boolean.FALSE);
                        while (dVar.hasNext() && !this.f) {
                            Map.Entry entry2 = (Map.Entry) dVar.next();
                            a aVar3 = (a) entry2.getValue();
                            while (aVar3.a.compareTo(this.b) < 0 && !this.f) {
                                if (!this.a.f.containsKey((Bj) entry2.getKey())) {
                                    break;
                                }
                                this.g.add(aVar3.a);
                                int iOrdinal2 = aVar3.a.ordinal();
                                if (iOrdinal2 == 1) {
                                    bVar = c.b.ON_CREATE;
                                } else if (iOrdinal2 != 2) {
                                    bVar = iOrdinal2 != 3 ? null : c.b.ON_RESUME;
                                } else {
                                    bVar = c.b.ON_START;
                                }
                                if (bVar == null) {
                                    throw new IllegalStateException("no event up from " + aVar3.a);
                                }
                                aVar3.a(cj, bVar);
                                ArrayList<c.EnumC0027c> arrayList2 = this.g;
                                arrayList2.remove(arrayList2.size() - 1);
                            }
                        }
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        this.f = false;
    }
}
