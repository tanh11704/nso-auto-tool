package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ComponentCallbacksC0760tf;
import defpackage.Fx;
import defpackage.InterfaceC0631pt;
import defpackage.O7;
import defpackage.V0;
import defpackage.Yt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: SpecialEffectsController.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class m {
    public final ViewGroup a;
    public final ArrayList<d> b = new ArrayList<>();
    public final ArrayList<d> c = new ArrayList<>();
    public boolean d = false;
    public boolean e = false;

    /* JADX INFO: compiled from: SpecialEffectsController.java */
    public class a implements Runnable {
        public final /* synthetic */ c b;

        public a(c cVar) {
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList<d> arrayList = m.this.b;
            c cVar = this.b;
            if (arrayList.contains(cVar)) {
                cVar.a.a(cVar.c.H);
            }
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.java */
    public class b implements Runnable {
        public final /* synthetic */ c b;

        public b(c cVar) {
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m mVar = m.this;
            ArrayList<d> arrayList = mVar.b;
            c cVar = this.b;
            arrayList.remove(cVar);
            mVar.c.remove(cVar);
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.java */
    public static class c extends d {
        public final k h;

        public c(d.c cVar, d.b bVar, k kVar, O7 o7) {
            super(cVar, bVar, kVar.c, o7);
            this.h = kVar;
        }

        @Override // androidx.fragment.app.m.d
        public final void b() {
            super.b();
            this.h.k();
        }

        @Override // androidx.fragment.app.m.d
        public final void d() {
            if (this.b == d.b.ADDING) {
                k kVar = this.h;
                ComponentCallbacksC0760tf componentCallbacksC0760tf = kVar.c;
                View viewFindFocus = componentCallbacksC0760tf.H.findFocus();
                if (viewFindFocus != null) {
                    componentCallbacksC0760tf.f().k = viewFindFocus;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        viewFindFocus.toString();
                        componentCallbacksC0760tf.toString();
                    }
                }
                View viewZ = this.c.Z();
                if (viewZ.getParent() == null) {
                    kVar.b();
                    viewZ.setAlpha(0.0f);
                }
                if (viewZ.getAlpha() == 0.0f && viewZ.getVisibility() == 0) {
                    viewZ.setVisibility(4);
                }
                ComponentCallbacksC0760tf.c cVar = componentCallbacksC0760tf.K;
                viewZ.setAlpha(cVar == null ? 1.0f : cVar.j);
            }
        }
    }

    public m(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static m f(ViewGroup viewGroup, InterfaceC0631pt interfaceC0631pt) {
        Object tag = viewGroup.getTag(2131296841);
        if (tag instanceof m) {
            return (m) tag;
        }
        ((i.f) interfaceC0631pt).getClass();
        g gVar = new g(viewGroup);
        viewGroup.setTag(2131296841, gVar);
        return gVar;
    }

    public final void a(d.c cVar, d.b bVar, k kVar) {
        synchronized (this.b) {
            try {
                O7 o7 = new O7();
                d dVarD = d(kVar.c);
                if (dVarD != null) {
                    dVarD.c(cVar, bVar);
                    return;
                }
                c cVar2 = new c(cVar, bVar, kVar, o7);
                this.b.add(cVar2);
                cVar2.d.add(new a(cVar2));
                cVar2.d.add(new b(cVar2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void b(ArrayList arrayList, boolean z);

    public final void c() {
        if (this.e) {
            return;
        }
        if (!Fx.s(this.a)) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    ArrayList<d> arrayList = new ArrayList(this.c);
                    this.c.clear();
                    for (d dVar : arrayList) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            V0.t(dVar);
                        }
                        dVar.a();
                        if (!dVar.g) {
                            this.c.add(dVar);
                        }
                    }
                    h();
                    ArrayList arrayList2 = new ArrayList(this.b);
                    this.b.clear();
                    this.c.addAll(arrayList2);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).d();
                    }
                    b(arrayList2, this.d);
                    this.d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final d d(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        for (d dVar : this.b) {
            if (dVar.c.equals(componentCallbacksC0760tf) && !dVar.f) {
                return dVar;
            }
        }
        return null;
    }

    public final void e() {
        boolean zS = Fx.s(this.a);
        synchronized (this.b) {
            try {
                h();
                Iterator<d> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().d();
                }
                for (d dVar : new ArrayList(this.c)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (!zS) {
                            V0.u(this.a);
                        }
                        V0.t(dVar);
                    }
                    dVar.a();
                }
                for (d dVar2 : new ArrayList(this.b)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (!zS) {
                            V0.u(this.a);
                        }
                        V0.t(dVar2);
                    }
                    dVar2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (this.b) {
            try {
                h();
                this.e = false;
                for (int size = this.b.size() - 1; size >= 0; size--) {
                    d dVar = this.b.get(size);
                    d.c cVarC = d.c.c(dVar.c.H);
                    d.c cVar = dVar.a;
                    d.c cVar2 = d.c.VISIBLE;
                    if (cVar == cVar2 && cVarC != cVar2) {
                        dVar.c.getClass();
                        this.e = false;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        for (d dVar : this.b) {
            if (dVar.b == d.b.ADDING) {
                dVar.c(d.c.b(dVar.c.Z().getVisibility()), d.b.NONE);
            }
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.java */
    public static class d {
        public c a;
        public b b;
        public final ComponentCallbacksC0760tf c;
        public final ArrayList d = new ArrayList();
        public final HashSet<O7> e = new HashSet<>();
        public boolean f = false;
        public boolean g = false;

        /* JADX INFO: compiled from: SpecialEffectsController.java */
        public class a implements O7.a {
            public a() {
            }

            @Override // O7.a
            public final void a() {
                d.this.a();
            }
        }

        /* JADX INFO: compiled from: SpecialEffectsController.java */
        public enum b {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: compiled from: SpecialEffectsController.java */
        public enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            public static c b(int i) {
                if (i == 0) {
                    return VISIBLE;
                }
                if (i == 4) {
                    return INVISIBLE;
                }
                if (i == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException(Yt.c(i, "Unknown visibility "));
            }

            public static c c(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : b(view.getVisibility());
            }

            public final void a(View view) {
                int iOrdinal = ordinal();
                if (iOrdinal == 0) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (iOrdinal == 1) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        V0.u(view);
                    }
                    view.setVisibility(0);
                } else if (iOrdinal == 2) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        V0.u(view);
                    }
                    view.setVisibility(8);
                } else {
                    if (iOrdinal != 3) {
                        return;
                    }
                    if (Log.isLoggable("FragmentManager", 2)) {
                        V0.u(view);
                    }
                    view.setVisibility(4);
                }
            }
        }

        public d(c cVar, b bVar, ComponentCallbacksC0760tf componentCallbacksC0760tf, O7 o7) {
            this.a = cVar;
            this.b = bVar;
            this.c = componentCallbacksC0760tf;
            o7.b(new a());
        }

        public final void a() {
            if (this.f) {
                return;
            }
            this.f = true;
            HashSet<O7> hashSet = this.e;
            if (hashSet.isEmpty()) {
                b();
                return;
            }
            Iterator it = new ArrayList(hashSet).iterator();
            while (it.hasNext()) {
                ((O7) it.next()).a();
            }
        }

        public void b() {
            if (this.g) {
                return;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
            }
            this.g = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void c(c cVar, b bVar) {
            int iOrdinal = bVar.ordinal();
            c cVar2 = c.REMOVED;
            ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
            if (iOrdinal == 0) {
                if (this.a != cVar2) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        V0.u(componentCallbacksC0760tf);
                        V0.u(this.a);
                        cVar.toString();
                    }
                    this.a = cVar;
                    return;
                }
                return;
            }
            if (iOrdinal == 1) {
                if (this.a == cVar2) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        V0.u(componentCallbacksC0760tf);
                        V0.u(this.b);
                    }
                    this.a = c.VISIBLE;
                    this.b = b.ADDING;
                    return;
                }
                return;
            }
            if (iOrdinal != 2) {
                return;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                V0.u(componentCallbacksC0760tf);
                V0.u(this.a);
                V0.u(this.b);
            }
            this.a = cVar2;
            this.b = b.REMOVING;
        }

        public final String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.a + "} {mLifecycleImpact = " + this.b + "} {mFragment = " + this.c + "}";
        }

        public void d() {
        }
    }
}
