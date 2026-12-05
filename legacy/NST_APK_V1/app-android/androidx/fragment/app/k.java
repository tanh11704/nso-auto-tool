package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.Af;
import defpackage.C0202du;
import defpackage.C0391j5;
import defpackage.C0976zf;
import defpackage.Cf;
import defpackage.Cj;
import defpackage.ComponentCallbacksC0760tf;
import defpackage.Df;
import defpackage.Ef;
import defpackage.Ff;
import defpackage.Fx;
import defpackage.Gf;
import defpackage.Hf;
import defpackage.Mr;
import defpackage.P5;
import defpackage.Tx;
import defpackage.Ux;
import defpackage.V0;
import defpackage.Yt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: compiled from: FragmentStateManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class k {
    public final Cf a;
    public final C0391j5 b;
    public final ComponentCallbacksC0760tf c;
    public boolean d = false;
    public int e = -1;

    public k(Cf cf, C0391j5 c0391j5, ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        this.a = cf;
        this.b = c0391j5;
        this.c = componentCallbacksC0760tf;
    }

    public final void a() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        Bundle bundle = componentCallbacksC0760tf.c;
        componentCallbacksC0760tf.u.G();
        componentCallbacksC0760tf.b = 3;
        componentCallbacksC0760tf.F = false;
        componentCallbacksC0760tf.r(bundle);
        if (!componentCallbacksC0760tf.F) {
            throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onActivityCreated()"));
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            componentCallbacksC0760tf.toString();
        }
        View view = componentCallbacksC0760tf.H;
        if (view != null) {
            Bundle bundle2 = componentCallbacksC0760tf.c;
            SparseArray<Parcelable> sparseArray = componentCallbacksC0760tf.d;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                componentCallbacksC0760tf.d = null;
            }
            if (componentCallbacksC0760tf.H != null) {
                Hf hf = componentCallbacksC0760tf.Q;
                hf.f.b(componentCallbacksC0760tf.e);
                componentCallbacksC0760tf.e = null;
            }
            componentCallbacksC0760tf.F = false;
            componentCallbacksC0760tf.K(bundle2);
            if (!componentCallbacksC0760tf.F) {
                throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onViewStateRestored()"));
            }
            if (componentCallbacksC0760tf.H != null) {
                componentCallbacksC0760tf.Q.a(androidx.lifecycle.c.b.ON_CREATE);
            }
        }
        componentCallbacksC0760tf.c = null;
        Df df = componentCallbacksC0760tf.u;
        df.A = false;
        df.B = false;
        df.H.i = false;
        df.o(4);
        this.a.a(false);
    }

    public final void b() {
        View view;
        View view2;
        C0391j5 c0391j5 = this.b;
        c0391j5.getClass();
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        ViewGroup viewGroup = componentCallbacksC0760tf.G;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) c0391j5.a;
            int iIndexOf = arrayList.indexOf(componentCallbacksC0760tf);
            for (int i = iIndexOf - 1; i >= 0; i--) {
                ComponentCallbacksC0760tf componentCallbacksC0760tf2 = (ComponentCallbacksC0760tf) arrayList.get(i);
                if (componentCallbacksC0760tf2.G == viewGroup && (view2 = componentCallbacksC0760tf2.H) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                ComponentCallbacksC0760tf componentCallbacksC0760tf3 = (ComponentCallbacksC0760tf) arrayList.get(iIndexOf);
                if (componentCallbacksC0760tf3.G == viewGroup && (view = componentCallbacksC0760tf3.H) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        componentCallbacksC0760tf.G.addView(componentCallbacksC0760tf.H, iIndexOfChild);
    }

    public final void c() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        ComponentCallbacksC0760tf componentCallbacksC0760tf2 = componentCallbacksC0760tf.h;
        k kVar = null;
        C0391j5 c0391j5 = this.b;
        if (componentCallbacksC0760tf2 != null) {
            k kVar2 = (k) ((HashMap) c0391j5.b).get(componentCallbacksC0760tf2.f);
            if (kVar2 == null) {
                throw new IllegalStateException("Fragment " + componentCallbacksC0760tf + " declared target fragment " + componentCallbacksC0760tf.h + " that does not belong to this FragmentManager!");
            }
            componentCallbacksC0760tf.i = componentCallbacksC0760tf.h.f;
            componentCallbacksC0760tf.h = null;
            kVar = kVar2;
        } else {
            String str = componentCallbacksC0760tf.i;
            if (str != null && (kVar = (k) ((HashMap) c0391j5.b).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(componentCallbacksC0760tf);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(Yt.d(sb, componentCallbacksC0760tf.i, " that does not belong to this FragmentManager!"));
            }
        }
        if (kVar != null) {
            kVar.k();
        }
        i iVar = componentCallbacksC0760tf.s;
        componentCallbacksC0760tf.t = iVar.p;
        componentCallbacksC0760tf.v = iVar.r;
        Cf cf = this.a;
        cf.g(false);
        ArrayList<ComponentCallbacksC0760tf.e> arrayList = componentCallbacksC0760tf.V;
        Iterator<ComponentCallbacksC0760tf.e> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        arrayList.clear();
        componentCallbacksC0760tf.u.b(componentCallbacksC0760tf.t, componentCallbacksC0760tf.d(), componentCallbacksC0760tf);
        componentCallbacksC0760tf.b = 0;
        componentCallbacksC0760tf.F = false;
        componentCallbacksC0760tf.t(componentCallbacksC0760tf.t.d);
        if (!componentCallbacksC0760tf.F) {
            throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onAttach()"));
        }
        Iterator<Ff> it2 = componentCallbacksC0760tf.s.n.iterator();
        while (it2.hasNext()) {
            it2.next().a(componentCallbacksC0760tf);
        }
        Df df = componentCallbacksC0760tf.u;
        df.A = false;
        df.B = false;
        df.H.i = false;
        df.o(0);
        cf.b(false);
    }

    public final int d() {
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (componentCallbacksC0760tf.s == null) {
            return componentCallbacksC0760tf.b;
        }
        int iMin = this.e;
        int iOrdinal = componentCallbacksC0760tf.O.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (componentCallbacksC0760tf.n) {
            if (componentCallbacksC0760tf.o) {
                iMin = Math.max(this.e, 2);
                View view = componentCallbacksC0760tf.H;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.e < 4 ? Math.min(iMin, componentCallbacksC0760tf.b) : Math.min(iMin, 1);
            }
        }
        if (!componentCallbacksC0760tf.l) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = componentCallbacksC0760tf.G;
        m.d.b bVar = null;
        m.d dVar = null;
        if (viewGroup != null) {
            m mVarF = m.f(viewGroup, componentCallbacksC0760tf.l().A());
            mVarF.getClass();
            m.d dVarD = mVarF.d(componentCallbacksC0760tf);
            m.d.b bVar2 = dVarD != null ? dVarD.b : null;
            for (m.d dVar2 : mVarF.c) {
                if (dVar2.c.equals(componentCallbacksC0760tf) && !dVar2.f) {
                    dVar = dVar2;
                    break;
                }
            }
            bVar = (dVar == null || !(bVar2 == null || bVar2 == m.d.b.NONE)) ? bVar2 : dVar.b;
        }
        if (bVar == m.d.b.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (bVar == m.d.b.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (componentCallbacksC0760tf.m) {
            iMin = componentCallbacksC0760tf.r > 0 ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (componentCallbacksC0760tf.I && componentCallbacksC0760tf.b < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            V0.u(componentCallbacksC0760tf);
        }
        return iMin;
    }

    public final void e() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        final ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        if (componentCallbacksC0760tf.N) {
            componentCallbacksC0760tf.a0(componentCallbacksC0760tf.c);
            componentCallbacksC0760tf.b = 1;
            return;
        }
        Cf cf = this.a;
        cf.h(false);
        Bundle bundle = componentCallbacksC0760tf.c;
        componentCallbacksC0760tf.u.G();
        componentCallbacksC0760tf.b = 1;
        componentCallbacksC0760tf.F = false;
        if (Build.VERSION.SDK_INT >= 19) {
            componentCallbacksC0760tf.P.a(new androidx.lifecycle.d() { // from class: androidx.fragment.app.Fragment$5
                @Override // androidx.lifecycle.d
                public final void d(Cj cj, androidx.lifecycle.c.b bVar) {
                    View view;
                    if (bVar != androidx.lifecycle.c.b.ON_STOP || (view = componentCallbacksC0760tf.H) == null) {
                        return;
                    }
                    view.cancelPendingInputEvents();
                }
            });
        }
        componentCallbacksC0760tf.T.b(bundle);
        componentCallbacksC0760tf.v(bundle);
        componentCallbacksC0760tf.N = true;
        if (!componentCallbacksC0760tf.F) {
            throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onCreate()"));
        }
        componentCallbacksC0760tf.P.f(androidx.lifecycle.c.b.ON_CREATE);
        cf.c(false);
    }

    public final void f() {
        String resourceName;
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (componentCallbacksC0760tf.n) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            V0.u(componentCallbacksC0760tf);
        }
        LayoutInflater layoutInflaterB = componentCallbacksC0760tf.B(componentCallbacksC0760tf.c);
        componentCallbacksC0760tf.M = layoutInflaterB;
        ViewGroup viewGroup = componentCallbacksC0760tf.G;
        if (viewGroup == null) {
            int i = componentCallbacksC0760tf.x;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException(P5.k("Cannot create fragment ", componentCallbacksC0760tf, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) componentCallbacksC0760tf.s.q.f(i);
                if (viewGroup == null && !componentCallbacksC0760tf.p) {
                    try {
                        resourceName = componentCallbacksC0760tf.m().getResourceName(componentCallbacksC0760tf.x);
                    } catch (Resources.NotFoundException unused) {
                        resourceName = "unknown";
                    }
                    throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(componentCallbacksC0760tf.x) + " (" + resourceName + ") for fragment " + componentCallbacksC0760tf);
                }
            }
        }
        componentCallbacksC0760tf.G = viewGroup;
        componentCallbacksC0760tf.N(layoutInflaterB, viewGroup, componentCallbacksC0760tf.c);
        View view = componentCallbacksC0760tf.H;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            componentCallbacksC0760tf.H.setTag(2131296554, componentCallbacksC0760tf);
            if (viewGroup != null) {
                b();
            }
            if (componentCallbacksC0760tf.z) {
                componentCallbacksC0760tf.H.setVisibility(8);
            }
            if (Fx.s(componentCallbacksC0760tf.H)) {
                Fx.E(componentCallbacksC0760tf.H);
            } else {
                View view2 = componentCallbacksC0760tf.H;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            componentCallbacksC0760tf.J(componentCallbacksC0760tf.c);
            componentCallbacksC0760tf.u.o(2);
            this.a.m(false);
            int visibility = componentCallbacksC0760tf.H.getVisibility();
            componentCallbacksC0760tf.f().j = componentCallbacksC0760tf.H.getAlpha();
            if (componentCallbacksC0760tf.G != null && visibility == 0) {
                View viewFindFocus = componentCallbacksC0760tf.H.findFocus();
                if (viewFindFocus != null) {
                    componentCallbacksC0760tf.f().k = viewFindFocus;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        viewFindFocus.toString();
                        V0.u(componentCallbacksC0760tf);
                    }
                }
                componentCallbacksC0760tf.H.setAlpha(0.0f);
            }
        }
        componentCallbacksC0760tf.b = 2;
    }

    public final void g() {
        ComponentCallbacksC0760tf componentCallbacksC0760tfB;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        boolean zIsChangingConfigurations = true;
        boolean z = componentCallbacksC0760tf.m && componentCallbacksC0760tf.r <= 0;
        C0391j5 c0391j5 = this.b;
        if (!z) {
            Ef ef = (Ef) c0391j5.c;
            if (!((ef.d.containsKey(componentCallbacksC0760tf.f) && ef.g) ? ef.h : true)) {
                String str = componentCallbacksC0760tf.i;
                if (str != null && (componentCallbacksC0760tfB = c0391j5.b(str)) != null && componentCallbacksC0760tfB.B) {
                    componentCallbacksC0760tf.h = componentCallbacksC0760tfB;
                }
                componentCallbacksC0760tf.b = 0;
                return;
            }
        }
        Af<?> af = componentCallbacksC0760tf.t;
        if (af instanceof Ux) {
            zIsChangingConfigurations = ((Ef) c0391j5.c).h;
        } else {
            Context context = af.d;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z || zIsChangingConfigurations) {
            Ef ef2 = (Ef) c0391j5.c;
            ef2.getClass();
            if (Log.isLoggable("FragmentManager", 3)) {
                V0.u(componentCallbacksC0760tf);
            }
            HashMap<String, Ef> map = ef2.e;
            Ef ef3 = map.get(componentCallbacksC0760tf.f);
            if (ef3 != null) {
                ef3.b();
                map.remove(componentCallbacksC0760tf.f);
            }
            HashMap<String, Tx> map2 = ef2.f;
            Tx tx = map2.get(componentCallbacksC0760tf.f);
            if (tx != null) {
                tx.a();
                map2.remove(componentCallbacksC0760tf.f);
            }
        }
        componentCallbacksC0760tf.u.j();
        componentCallbacksC0760tf.P.f(androidx.lifecycle.c.b.ON_DESTROY);
        componentCallbacksC0760tf.b = 0;
        componentCallbacksC0760tf.F = false;
        componentCallbacksC0760tf.N = false;
        componentCallbacksC0760tf.y();
        if (!componentCallbacksC0760tf.F) {
            throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onDestroy()"));
        }
        this.a.d(false);
        for (k kVar : c0391j5.d()) {
            if (kVar != null) {
                String str2 = componentCallbacksC0760tf.f;
                ComponentCallbacksC0760tf componentCallbacksC0760tf2 = kVar.c;
                if (str2.equals(componentCallbacksC0760tf2.i)) {
                    componentCallbacksC0760tf2.h = componentCallbacksC0760tf;
                    componentCallbacksC0760tf2.i = null;
                }
            }
        }
        String str3 = componentCallbacksC0760tf.i;
        if (str3 != null) {
            componentCallbacksC0760tf.h = c0391j5.b(str3);
        }
        c0391j5.h(this);
    }

    public final void h() {
        View view;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        ViewGroup viewGroup = componentCallbacksC0760tf.G;
        if (viewGroup != null && (view = componentCallbacksC0760tf.H) != null) {
            viewGroup.removeView(view);
        }
        componentCallbacksC0760tf.O();
        this.a.n(false);
        componentCallbacksC0760tf.G = null;
        componentCallbacksC0760tf.H = null;
        componentCallbacksC0760tf.Q = null;
        componentCallbacksC0760tf.R.j(null);
        componentCallbacksC0760tf.o = false;
    }

    public final void i() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        componentCallbacksC0760tf.b = -1;
        componentCallbacksC0760tf.F = false;
        componentCallbacksC0760tf.A();
        componentCallbacksC0760tf.M = null;
        if (!componentCallbacksC0760tf.F) {
            throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onDetach()"));
        }
        Df df = componentCallbacksC0760tf.u;
        if (!df.C) {
            df.j();
            componentCallbacksC0760tf.u = new Df();
        }
        this.a.e(false);
        componentCallbacksC0760tf.b = -1;
        componentCallbacksC0760tf.t = null;
        componentCallbacksC0760tf.v = null;
        componentCallbacksC0760tf.s = null;
        if (!componentCallbacksC0760tf.m || componentCallbacksC0760tf.r > 0) {
            Ef ef = (Ef) this.b.c;
            boolean z = true;
            if (ef.d.containsKey(componentCallbacksC0760tf.f) && ef.g) {
                z = ef.h;
            }
            if (!z) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            V0.u(componentCallbacksC0760tf);
        }
        componentCallbacksC0760tf.P = new androidx.lifecycle.e(componentCallbacksC0760tf);
        componentCallbacksC0760tf.T = new Mr(componentCallbacksC0760tf);
        componentCallbacksC0760tf.S = null;
        componentCallbacksC0760tf.f = UUID.randomUUID().toString();
        componentCallbacksC0760tf.l = false;
        componentCallbacksC0760tf.m = false;
        componentCallbacksC0760tf.n = false;
        componentCallbacksC0760tf.o = false;
        componentCallbacksC0760tf.p = false;
        componentCallbacksC0760tf.r = 0;
        componentCallbacksC0760tf.s = null;
        componentCallbacksC0760tf.u = new Df();
        componentCallbacksC0760tf.t = null;
        componentCallbacksC0760tf.w = 0;
        componentCallbacksC0760tf.x = 0;
        componentCallbacksC0760tf.y = null;
        componentCallbacksC0760tf.z = false;
        componentCallbacksC0760tf.A = false;
    }

    public final void j() {
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (componentCallbacksC0760tf.n && componentCallbacksC0760tf.o && !componentCallbacksC0760tf.q) {
            if (Log.isLoggable("FragmentManager", 3)) {
                V0.u(componentCallbacksC0760tf);
            }
            LayoutInflater layoutInflaterB = componentCallbacksC0760tf.B(componentCallbacksC0760tf.c);
            componentCallbacksC0760tf.M = layoutInflaterB;
            componentCallbacksC0760tf.N(layoutInflaterB, null, componentCallbacksC0760tf.c);
            View view = componentCallbacksC0760tf.H;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                componentCallbacksC0760tf.H.setTag(2131296554, componentCallbacksC0760tf);
                if (componentCallbacksC0760tf.z) {
                    componentCallbacksC0760tf.H.setVisibility(8);
                }
                componentCallbacksC0760tf.J(componentCallbacksC0760tf.c);
                componentCallbacksC0760tf.u.o(2);
                this.a.m(false);
                componentCallbacksC0760tf.b = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z = this.d;
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (z) {
            if (Log.isLoggable("FragmentManager", 2)) {
                V0.u(componentCallbacksC0760tf);
                return;
            }
            return;
        }
        try {
            this.d = true;
            while (true) {
                int iD = d();
                int i = componentCallbacksC0760tf.b;
                if (iD == i) {
                    if (componentCallbacksC0760tf.L) {
                        if (componentCallbacksC0760tf.H != null && (viewGroup = componentCallbacksC0760tf.G) != null) {
                            m mVarF = m.f(viewGroup, componentCallbacksC0760tf.l().A());
                            boolean z2 = componentCallbacksC0760tf.z;
                            m.d.b bVar = m.d.b.NONE;
                            if (z2) {
                                mVarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    V0.u(componentCallbacksC0760tf);
                                }
                                mVarF.a(m.d.c.GONE, bVar, this);
                            } else {
                                mVarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    V0.u(componentCallbacksC0760tf);
                                }
                                mVarF.a(m.d.c.VISIBLE, bVar, this);
                            }
                        }
                        i iVar = componentCallbacksC0760tf.s;
                        if (iVar != null && componentCallbacksC0760tf.l && i.C(componentCallbacksC0760tf)) {
                            iVar.z = true;
                        }
                        componentCallbacksC0760tf.L = false;
                    }
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            componentCallbacksC0760tf.b = 1;
                            break;
                        case 2:
                            componentCallbacksC0760tf.o = false;
                            componentCallbacksC0760tf.b = 2;
                            break;
                        case 3:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                V0.u(componentCallbacksC0760tf);
                            }
                            if (componentCallbacksC0760tf.H != null && componentCallbacksC0760tf.d == null) {
                                o();
                            }
                            if (componentCallbacksC0760tf.H != null && (viewGroup3 = componentCallbacksC0760tf.G) != null) {
                                m mVarF2 = m.f(viewGroup3, componentCallbacksC0760tf.l().A());
                                mVarF2.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    V0.u(componentCallbacksC0760tf);
                                }
                                mVarF2.a(m.d.c.REMOVED, m.d.b.REMOVING, this);
                            }
                            componentCallbacksC0760tf.b = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            componentCallbacksC0760tf.b = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (componentCallbacksC0760tf.H != null && (viewGroup2 = componentCallbacksC0760tf.G) != null) {
                                m mVarF3 = m.f(viewGroup2, componentCallbacksC0760tf.l().A());
                                m.d.c cVarB = m.d.c.b(componentCallbacksC0760tf.H.getVisibility());
                                mVarF3.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    V0.u(componentCallbacksC0760tf);
                                }
                                mVarF3.a(cVarB, m.d.b.ADDING, this);
                            }
                            componentCallbacksC0760tf.b = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            componentCallbacksC0760tf.b = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
            }
        } finally {
            this.d = false;
        }
    }

    public final void l() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        componentCallbacksC0760tf.u.o(5);
        if (componentCallbacksC0760tf.H != null) {
            componentCallbacksC0760tf.Q.a(androidx.lifecycle.c.b.ON_PAUSE);
        }
        componentCallbacksC0760tf.P.f(androidx.lifecycle.c.b.ON_PAUSE);
        componentCallbacksC0760tf.b = 6;
        componentCallbacksC0760tf.F = false;
        componentCallbacksC0760tf.D();
        if (!componentCallbacksC0760tf.F) {
            throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onPause()"));
        }
        this.a.f(false);
    }

    public final void m(ClassLoader classLoader) {
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        Bundle bundle = componentCallbacksC0760tf.c;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        componentCallbacksC0760tf.d = componentCallbacksC0760tf.c.getSparseParcelableArray("android:view_state");
        componentCallbacksC0760tf.e = componentCallbacksC0760tf.c.getBundle("android:view_registry_state");
        String string = componentCallbacksC0760tf.c.getString("android:target_state");
        componentCallbacksC0760tf.i = string;
        if (string != null) {
            componentCallbacksC0760tf.j = componentCallbacksC0760tf.c.getInt("android:target_req_state", 0);
        }
        boolean z = componentCallbacksC0760tf.c.getBoolean("android:user_visible_hint", true);
        componentCallbacksC0760tf.J = z;
        if (z) {
            return;
        }
        componentCallbacksC0760tf.I = true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    public final void n() {
        View viewFindFocus;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        ComponentCallbacksC0760tf.c cVar = componentCallbacksC0760tf.K;
        View view = cVar == null ? null : cVar.k;
        if (view != null) {
            if (view == componentCallbacksC0760tf.H) {
                view.requestFocus();
                if (Log.isLoggable("FragmentManager", 2)) {
                    view.toString();
                    V0.u(componentCallbacksC0760tf);
                    viewFindFocus = componentCallbacksC0760tf.H.findFocus();
                    if (viewFindFocus != null) {
                        viewFindFocus.toString();
                    }
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == componentCallbacksC0760tf.H) {
                            view.requestFocus();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                view.toString();
                                V0.u(componentCallbacksC0760tf);
                                viewFindFocus = componentCallbacksC0760tf.H.findFocus();
                                if (viewFindFocus != null) {
                                    viewFindFocus.toString();
                                }
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        componentCallbacksC0760tf.f().k = null;
        componentCallbacksC0760tf.u.G();
        componentCallbacksC0760tf.u.s(true);
        componentCallbacksC0760tf.b = 7;
        componentCallbacksC0760tf.F = false;
        componentCallbacksC0760tf.F();
        if (!componentCallbacksC0760tf.F) {
            throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onResume()"));
        }
        androidx.lifecycle.e eVar = componentCallbacksC0760tf.P;
        androidx.lifecycle.c.b bVar = androidx.lifecycle.c.b.ON_RESUME;
        eVar.f(bVar);
        if (componentCallbacksC0760tf.H != null) {
            componentCallbacksC0760tf.Q.a(bVar);
        }
        Df df = componentCallbacksC0760tf.u;
        df.A = false;
        df.B = false;
        df.H.i = false;
        df.o(7);
        this.a.i(false);
        componentCallbacksC0760tf.c = null;
        componentCallbacksC0760tf.d = null;
        componentCallbacksC0760tf.e = null;
    }

    public final void o() {
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (componentCallbacksC0760tf.H == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        componentCallbacksC0760tf.H.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            componentCallbacksC0760tf.d = sparseArray;
        }
        Bundle bundle = new Bundle();
        componentCallbacksC0760tf.Q.f.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        componentCallbacksC0760tf.e = bundle;
    }

    public final void p() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        componentCallbacksC0760tf.u.G();
        componentCallbacksC0760tf.u.s(true);
        componentCallbacksC0760tf.b = 5;
        componentCallbacksC0760tf.F = false;
        componentCallbacksC0760tf.H();
        if (!componentCallbacksC0760tf.F) {
            throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onStart()"));
        }
        androidx.lifecycle.e eVar = componentCallbacksC0760tf.P;
        androidx.lifecycle.c.b bVar = androidx.lifecycle.c.b.ON_START;
        eVar.f(bVar);
        if (componentCallbacksC0760tf.H != null) {
            componentCallbacksC0760tf.Q.a(bVar);
        }
        Df df = componentCallbacksC0760tf.u;
        df.A = false;
        df.B = false;
        df.H.i = false;
        df.o(5);
        this.a.k(false);
    }

    public final void q() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.c;
        if (zIsLoggable) {
            V0.u(componentCallbacksC0760tf);
        }
        Df df = componentCallbacksC0760tf.u;
        df.B = true;
        df.H.i = true;
        df.o(4);
        if (componentCallbacksC0760tf.H != null) {
            componentCallbacksC0760tf.Q.a(androidx.lifecycle.c.b.ON_STOP);
        }
        componentCallbacksC0760tf.P.f(androidx.lifecycle.c.b.ON_STOP);
        componentCallbacksC0760tf.b = 4;
        componentCallbacksC0760tf.F = false;
        componentCallbacksC0760tf.I();
        if (!componentCallbacksC0760tf.F) {
            throw new C0202du(P5.k("Fragment ", componentCallbacksC0760tf, " did not call through to super.onStop()"));
        }
        this.a.l(false);
    }

    public k(Cf cf, C0391j5 c0391j5, ClassLoader classLoader, C0976zf c0976zf, Gf gf) {
        this.a = cf;
        this.b = c0391j5;
        ComponentCallbacksC0760tf componentCallbacksC0760tfA = c0976zf.a(gf.b);
        this.c = componentCallbacksC0760tfA;
        Bundle bundle = gf.k;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        componentCallbacksC0760tfA.c0(bundle);
        componentCallbacksC0760tfA.f = gf.c;
        componentCallbacksC0760tfA.n = gf.d;
        componentCallbacksC0760tfA.p = true;
        componentCallbacksC0760tfA.w = gf.e;
        componentCallbacksC0760tfA.x = gf.f;
        componentCallbacksC0760tfA.y = gf.g;
        componentCallbacksC0760tfA.B = gf.h;
        componentCallbacksC0760tfA.m = gf.i;
        componentCallbacksC0760tfA.A = gf.j;
        componentCallbacksC0760tfA.z = gf.l;
        componentCallbacksC0760tfA.O = androidx.lifecycle.c.EnumC0027c.values()[gf.m];
        Bundle bundle2 = gf.n;
        if (bundle2 != null) {
            componentCallbacksC0760tfA.c = bundle2;
        } else {
            componentCallbacksC0760tfA.c = new Bundle();
        }
        if (!Log.isLoggable("FragmentManager", 2) || componentCallbacksC0760tfA == null) {
            return;
        }
        componentCallbacksC0760tfA.toString();
    }

    public k(Cf cf, C0391j5 c0391j5, ComponentCallbacksC0760tf componentCallbacksC0760tf, Gf gf) {
        this.a = cf;
        this.b = c0391j5;
        this.c = componentCallbacksC0760tf;
        componentCallbacksC0760tf.d = null;
        componentCallbacksC0760tf.e = null;
        componentCallbacksC0760tf.r = 0;
        componentCallbacksC0760tf.o = false;
        componentCallbacksC0760tf.l = false;
        ComponentCallbacksC0760tf componentCallbacksC0760tf2 = componentCallbacksC0760tf.h;
        componentCallbacksC0760tf.i = componentCallbacksC0760tf2 != null ? componentCallbacksC0760tf2.f : null;
        componentCallbacksC0760tf.h = null;
        Bundle bundle = gf.n;
        if (bundle != null) {
            componentCallbacksC0760tf.c = bundle;
        } else {
            componentCallbacksC0760tf.c = new Bundle();
        }
    }

    /* JADX INFO: compiled from: FragmentStateManager.java */
    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View b;

        public a(View view) {
            this.b = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            View view2 = this.b;
            view2.removeOnAttachStateChangeListener(this);
            Fx.E(view2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
