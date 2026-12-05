package defpackage;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.i;
import androidx.lifecycle.j;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: tf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Fragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ComponentCallbacksC0760tf implements ComponentCallbacks, View.OnCreateContextMenuListener, Cj, Ux, Lg, Nr {
    public static final Object W = new Object();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean F;
    public ViewGroup G;
    public View H;
    public boolean I;
    public c K;
    public boolean L;
    public LayoutInflater M;
    public boolean N;
    public Hf Q;
    public Bundle c;
    public SparseArray<Parcelable> d;
    public Bundle e;
    public Bundle g;
    public ComponentCallbacksC0760tf h;
    public int j;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public i s;
    public Af<?> t;
    public ComponentCallbacksC0760tf v;
    public int w;
    public int x;
    public String y;
    public boolean z;
    public int b = -1;
    public String f = UUID.randomUUID().toString();
    public String i = null;
    public Boolean k = null;
    public Df u = new Df();
    public final boolean E = true;
    public boolean J = true;
    public androidx.lifecycle.c.EnumC0027c O = androidx.lifecycle.c.EnumC0027c.RESUMED;
    public final Em<Cj> R = new Em<>();
    public final AtomicInteger U = new AtomicInteger();
    public final ArrayList<e> V = new ArrayList<>();
    public androidx.lifecycle.e P = new androidx.lifecycle.e(this);
    public Mr T = new Mr(this);
    public j S = null;

    /* JADX INFO: renamed from: tf$a */
    /* JADX INFO: compiled from: Fragment.java */
    public class a extends AbstractC0713s4 {
        public a() {
        }

        @Override // defpackage.AbstractC0713s4
        public final View f(int i) {
            ComponentCallbacksC0760tf componentCallbacksC0760tf = ComponentCallbacksC0760tf.this;
            View view = componentCallbacksC0760tf.H;
            if (view != null) {
                return view.findViewById(i);
            }
            throw new IllegalStateException("Fragment " + componentCallbacksC0760tf + " does not have a view");
        }

        @Override // defpackage.AbstractC0713s4
        public final boolean i() {
            return ComponentCallbacksC0760tf.this.H != null;
        }
    }

    /* JADX INFO: renamed from: tf$b */
    /* JADX INFO: compiled from: Fragment.java */
    public class b implements InterfaceC0654qg<Void, androidx.activity.result.a> {
        public b() {
        }

        @Override // defpackage.InterfaceC0654qg
        /* JADX INFO: renamed from: apply */
        public final Object mo0apply(Object obj) {
            ComponentCallbacksC0760tf componentCallbacksC0760tf = ComponentCallbacksC0760tf.this;
            Object obj2 = componentCallbacksC0760tf.t;
            return obj2 instanceof Q0 ? ((Q0) obj2).getActivityResultRegistry() : componentCallbacksC0760tf.W().getActivityResultRegistry();
        }
    }

    /* JADX INFO: renamed from: tf$c */
    /* JADX INFO: compiled from: Fragment.java */
    public static class c {
        public boolean a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public final Object g;
        public final Object h;
        public final Object i;
        public float j;
        public View k;

        public c() {
            Object obj = ComponentCallbacksC0760tf.W;
            this.g = obj;
            this.h = obj;
            this.i = obj;
            this.j = 1.0f;
            this.k = null;
        }
    }

    /* JADX INFO: renamed from: tf$d */
    /* JADX INFO: compiled from: Fragment.java */
    public static class d extends RuntimeException {
        public d(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: renamed from: tf$e */
    /* JADX INFO: compiled from: Fragment.java */
    public static abstract class e {
        public abstract void a();
    }

    public void A() {
        this.F = true;
    }

    public LayoutInflater B(Bundle bundle) {
        Af<?> af = this.t;
        if (af == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterP = af.p();
        Bf bf = this.u.f;
        layoutInflaterP.setFactory2(bf);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflaterP.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                C0836vj.a(layoutInflaterP, (LayoutInflater.Factory2) factory);
            } else {
                C0836vj.a(layoutInflaterP, bf);
            }
        }
        return layoutInflaterP;
    }

    public boolean C(MenuItem menuItem) {
        return false;
    }

    public void D() {
        this.F = true;
    }

    public void F() {
        this.F = true;
    }

    public void H() {
        this.F = true;
    }

    public void I() {
        this.F = true;
    }

    public void K(Bundle bundle) {
        this.F = true;
    }

    public final void L() {
        this.F = true;
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.u.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.L();
            }
        }
    }

    public final boolean M(MenuItem menuItem) {
        if (this.z) {
            return false;
        }
        if (u(menuItem)) {
            return true;
        }
        return this.u.h(menuItem);
    }

    public void N(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.u.G();
        this.q = true;
        this.Q = new Hf(this, getViewModelStore());
        View viewX = x(layoutInflater, viewGroup, bundle);
        this.H = viewX;
        if (viewX == null) {
            if (this.Q.e != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.Q = null;
            return;
        }
        this.Q.b();
        this.H.setTag(2131296932, this.Q);
        this.H.setTag(2131296935, this.Q);
        View view = this.H;
        Hf hf = this.Q;
        Bi.e("<this>", view);
        view.setTag(2131296934, hf);
        this.R.j(this.Q);
    }

    public final void O() {
        this.u.o(1);
        if (this.H != null) {
            Hf hf = this.Q;
            hf.b();
            if (hf.e.b.a(androidx.lifecycle.c.EnumC0027c.CREATED)) {
                this.Q.a(androidx.lifecycle.c.b.ON_DESTROY);
            }
        }
        this.b = 1;
        this.F = false;
        z();
        if (!this.F) {
            throw new C0202du(P5.k("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        C0595ot<C0157ck.a> c0595ot = AbstractC0122bk.a(this).b.d;
        int iF = c0595ot.f();
        for (int i = 0; i < iF; i++) {
            c0595ot.g(i).m();
        }
        this.q = false;
    }

    public final void P() {
        this.F = true;
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.u.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.P();
            }
        }
    }

    public final void Q(boolean z) {
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.u.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.Q(z);
            }
        }
    }

    public final boolean R(MenuItem menuItem) {
        if (this.z) {
            return false;
        }
        if (this.D && this.E && C(menuItem)) {
            return true;
        }
        return this.u.k(menuItem);
    }

    public final void S() {
        if (this.z) {
            return;
        }
        this.u.l();
    }

    public final void T(boolean z) {
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.u.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.T(z);
            }
        }
    }

    public final boolean U() {
        boolean z = false;
        if (this.z) {
            return false;
        }
        if (this.D && this.E) {
            z = true;
        }
        return z | this.u.n();
    }

    public final <I, O> N0<I> V(K0<I, O> k0, J0<O> j0) {
        b bVar = new b();
        if (this.b > 1) {
            throw new IllegalStateException(P5.k("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        C0796uf c0796uf = new C0796uf(this, bVar, atomicReference, k0, j0);
        if (this.b >= 0) {
            c0796uf.a();
        } else {
            this.V.add(c0796uf);
        }
        return new C0832vf(atomicReference);
    }

    public final ActivityC0868wf W() {
        ActivityC0868wf activityC0868wfG = g();
        if (activityC0868wfG != null) {
            return activityC0868wfG;
        }
        throw new IllegalStateException(P5.k("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle X() {
        Bundle bundle = this.g;
        if (bundle != null) {
            return bundle;
        }
        throw new IllegalStateException(P5.k("Fragment ", this, " does not have any arguments."));
    }

    public final Context Y() {
        Context contextI = i();
        if (contextI != null) {
            return contextI;
        }
        throw new IllegalStateException(P5.k("Fragment ", this, " not attached to a context."));
    }

    public final View Z() {
        View view = this.H;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(P5.k("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public final void a0(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.u.L(parcelable);
        Df df = this.u;
        df.A = false;
        df.B = false;
        df.H.i = false;
        df.o(1);
    }

    public final void b0(int i, int i2, int i3, int i4) {
        if (this.K == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        f().b = i;
        f().c = i2;
        f().d = i3;
        f().e = i4;
    }

    public final void c0(Bundle bundle) {
        i iVar = this.s;
        if (iVar != null && (iVar.A || iVar.B)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.g = bundle;
    }

    public AbstractC0713s4 d() {
        return new a();
    }

    @Deprecated
    public final void d0(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        i iVar = this.s;
        i iVar2 = componentCallbacksC0760tf != null ? componentCallbacksC0760tf.s : null;
        if (iVar != null && iVar2 != null && iVar != iVar2) {
            throw new IllegalArgumentException(P5.k("Fragment ", componentCallbacksC0760tf, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (ComponentCallbacksC0760tf componentCallbacksC0760tfP = componentCallbacksC0760tf; componentCallbacksC0760tfP != null; componentCallbacksC0760tfP = componentCallbacksC0760tfP.p()) {
            if (super.equals(this)) {
                throw new IllegalArgumentException("Setting " + componentCallbacksC0760tf + " as the target of " + this + " would create a target cycle");
            }
        }
        if (componentCallbacksC0760tf == null) {
            this.i = null;
            this.h = null;
        } else if (this.s == null || componentCallbacksC0760tf.s == null) {
            this.i = null;
            this.h = componentCallbacksC0760tf;
        } else {
            this.i = componentCallbacksC0760tf.f;
            this.h = null;
        }
        this.j = 0;
    }

    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.w));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.x));
        printWriter.print(" mTag=");
        printWriter.println(this.y);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.b);
        printWriter.print(" mWho=");
        printWriter.print(this.f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.r);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.n);
        printWriter.print(" mInLayout=");
        printWriter.println(this.o);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.z);
        printWriter.print(" mDetached=");
        printWriter.print(this.A);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.E);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.D);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.B);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.J);
        if (this.s != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.s);
        }
        if (this.t != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.t);
        }
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.v);
        }
        if (this.g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.g);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.d);
        }
        if (this.e != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.e);
        }
        ComponentCallbacksC0760tf componentCallbacksC0760tfP = p();
        if (componentCallbacksC0760tfP != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(componentCallbacksC0760tfP);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        c cVar = this.K;
        printWriter.println(cVar == null ? false : cVar.a);
        c cVar2 = this.K;
        if ((cVar2 == null ? 0 : cVar2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            c cVar3 = this.K;
            printWriter.println(cVar3 == null ? 0 : cVar3.b);
        }
        c cVar4 = this.K;
        if ((cVar4 == null ? 0 : cVar4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            c cVar5 = this.K;
            printWriter.println(cVar5 == null ? 0 : cVar5.c);
        }
        c cVar6 = this.K;
        if ((cVar6 == null ? 0 : cVar6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            c cVar7 = this.K;
            printWriter.println(cVar7 == null ? 0 : cVar7.d);
        }
        c cVar8 = this.K;
        if ((cVar8 == null ? 0 : cVar8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            c cVar9 = this.K;
            printWriter.println(cVar9 != null ? cVar9.e : 0);
        }
        if (this.G != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.G);
        }
        if (this.H != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.H);
        }
        c cVar10 = this.K;
        if (cVar10 != null) {
            cVar10.getClass();
        }
        if (i() != null) {
            AbstractC0122bk.a(this).b(printWriter, str);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.u + ":");
        this.u.p(V0.q(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final void e0(@SuppressLint({"UnknownNullness"}) Intent intent) {
        Af<?> af = this.t;
        if (af == null) {
            throw new IllegalStateException(P5.k("Fragment ", this, " not attached to Activity"));
        }
        int i = Build.VERSION.SDK_INT;
        Context context = af.d;
        if (i >= 16) {
            Da.a.b(context, intent, null);
        } else {
            context.startActivity(intent);
        }
    }

    public final c f() {
        if (this.K == null) {
            this.K = new c();
        }
        return this.K;
    }

    public final ActivityC0868wf g() {
        Af<?> af = this.t;
        if (af == null) {
            return null;
        }
        return (ActivityC0868wf) af.c;
    }

    @Override // defpackage.Lg
    public final Ya getDefaultViewModelCreationExtras() {
        return Ya.a.b;
    }

    @Override // defpackage.Lg
    public final Rx.b getDefaultViewModelProviderFactory() {
        Application application;
        Context applicationContext;
        if (this.s == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.S == null) {
            Context applicationContext2 = Y().getApplicationContext();
            while (true) {
                if (!(applicationContext2 instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext2 instanceof Application) {
                    application = (Application) applicationContext2;
                    break;
                }
                applicationContext2 = ((ContextWrapper) applicationContext2).getBaseContext();
            }
            if (application == null && Log.isLoggable("FragmentManager", 3) && (applicationContext = Y().getApplicationContext()) != null) {
                applicationContext.toString();
            }
            this.S = new j(application, this, this.g);
        }
        return this.S;
    }

    @Override // defpackage.Cj
    public final androidx.lifecycle.c getLifecycle() {
        return this.P;
    }

    @Override // defpackage.Nr
    public final Lr getSavedStateRegistry() {
        return this.T.b;
    }

    @Override // defpackage.Ux
    public final Tx getViewModelStore() {
        if (this.s == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (k() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap<String, Tx> map = this.s.H.f;
        Tx tx = map.get(this.f);
        if (tx != null) {
            return tx;
        }
        Tx tx2 = new Tx();
        map.put(this.f, tx2);
        return tx2;
    }

    public final i h() {
        if (this.t != null) {
            return this.u;
        }
        throw new IllegalStateException(P5.k("Fragment ", this, " has not been attached yet."));
    }

    public final Context i() {
        Af<?> af = this.t;
        if (af == null) {
            return null;
        }
        return af.d;
    }

    public final LayoutInflater j() {
        LayoutInflater layoutInflater = this.M;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterB = B(null);
        this.M = layoutInflaterB;
        return layoutInflaterB;
    }

    public final int k() {
        androidx.lifecycle.c.EnumC0027c enumC0027c = this.O;
        return (enumC0027c == androidx.lifecycle.c.EnumC0027c.INITIALIZED || this.v == null) ? enumC0027c.ordinal() : Math.min(enumC0027c.ordinal(), this.v.k());
    }

    public final i l() {
        i iVar = this.s;
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalStateException(P5.k("Fragment ", this, " not associated with a fragment manager."));
    }

    public final Resources m() {
        return Y().getResources();
    }

    public final String n(int i) {
        return m().getString(i);
    }

    public final String o(int i, Object... objArr) {
        return m().getString(i, objArr);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.F = true;
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        W().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.F = true;
    }

    @Deprecated
    public final ComponentCallbacksC0760tf p() {
        String str;
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.h;
        if (componentCallbacksC0760tf != null) {
            return componentCallbacksC0760tf;
        }
        i iVar = this.s;
        if (iVar == null || (str = this.i) == null) {
            return null;
        }
        return iVar.c.b(str);
    }

    public final CharSequence q(int i) {
        return m().getText(i);
    }

    @Deprecated
    public void r(Bundle bundle) {
        this.F = true;
    }

    @Deprecated
    public void s() {
        this.F = true;
    }

    public void t(Context context) {
        this.F = true;
        Af<?> af = this.t;
        if ((af == null ? null : af.c) != null) {
            this.F = false;
            s();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f);
        if (this.w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.w));
        }
        if (this.y != null) {
            sb.append(" tag=");
            sb.append(this.y);
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean u(MenuItem menuItem) {
        return false;
    }

    public void v(Bundle bundle) {
        this.F = true;
        a0(bundle);
        Df df = this.u;
        if (df.o >= 1) {
            return;
        }
        df.A = false;
        df.B = false;
        df.H.i = false;
        df.o(1);
    }

    public View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void y() {
        this.F = true;
    }

    public void z() {
        this.F = true;
    }

    public void G(Bundle bundle) {
    }

    public void J(Bundle bundle) {
    }

    public void w(Menu menu, MenuInflater menuInflater) {
    }

    @Deprecated
    public void E(int i, String[] strArr, int[] iArr) {
    }
}
