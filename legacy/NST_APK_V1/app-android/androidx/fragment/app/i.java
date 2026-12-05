package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import defpackage.AbstractC0713s4;
import defpackage.Af;
import defpackage.Bf;
import defpackage.C0391j5;
import defpackage.C0586ok;
import defpackage.C0976zf;
import defpackage.C0979zi;
import defpackage.Cf;
import defpackage.Cj;
import defpackage.ComponentCallbacksC0760tf;
import defpackage.Df;
import defpackage.Ef;
import defpackage.Ff;
import defpackage.Gf;
import defpackage.I0;
import defpackage.In;
import defpackage.InterfaceC0631pt;
import defpackage.InterfaceC0863wa;
import defpackage.J0;
import defpackage.K0;
import defpackage.Kn;
import defpackage.L0;
import defpackage.M0;
import defpackage.M7;
import defpackage.O7;
import defpackage.P0;
import defpackage.P5;
import defpackage.Q0;
import defpackage.Rx;
import defpackage.Ux;
import defpackage.V0;
import defpackage.Yt;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FragmentManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class i {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ArrayList<androidx.fragment.app.a> E;
    public ArrayList<Boolean> F;
    public ArrayList<ComponentCallbacksC0760tf> G;
    public Ef H;
    public final g I;
    public boolean b;
    public ArrayList<androidx.fragment.app.a> d;
    public ArrayList<ComponentCallbacksC0760tf> e;
    public OnBackPressedDispatcher g;
    public final Cf m;
    public final CopyOnWriteArrayList<Ff> n;
    public int o;
    public Af<?> p;
    public AbstractC0713s4 q;
    public ComponentCallbacksC0760tf r;
    public ComponentCallbacksC0760tf s;
    public final e t;
    public final f u;
    public P0 v;
    public P0 w;
    public P0 x;
    public ArrayDeque<k> y;
    public boolean z;
    public final ArrayList<l> a = new ArrayList<>();
    public final C0391j5 c = new C0391j5(2);
    public final Bf f = new Bf(this);
    public final c h = new c();
    public final AtomicInteger i = new AtomicInteger();
    public final Map<String, Bundle> j = Collections.synchronizedMap(new HashMap());
    public final Map<String, Object> k = Collections.synchronizedMap(new HashMap());
    public final Map<ComponentCallbacksC0760tf, HashSet<O7>> l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: compiled from: FragmentManager.java */
    public class a implements J0<I0> {
        public a() {
        }

        @Override // defpackage.J0
        public final void b(I0 i0) {
            I0 i1 = i0;
            i iVar = i.this;
            k kVarPollFirst = iVar.y.pollFirst();
            if (kVarPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = kVarPollFirst.b;
            ComponentCallbacksC0760tf componentCallbacksC0760tfC = iVar.c.c(str);
            if (componentCallbacksC0760tfC == null) {
                Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            } else {
                int i = i1.b;
                if (Log.isLoggable("FragmentManager", 2)) {
                    componentCallbacksC0760tfC.toString();
                    V0.u(i1.c);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class b implements J0<Map<String, Boolean>> {
        public b() {
        }

        @Override // defpackage.J0
        @SuppressLint({"SyntheticAccessor"})
        public final void b(Map<String, Boolean> map) {
            Map<String, Boolean> map2 = map;
            String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
            }
            i iVar = i.this;
            k kVarPollFirst = iVar.y.pollFirst();
            if (kVarPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            C0391j5 c0391j5 = iVar.c;
            String str = kVarPollFirst.b;
            ComponentCallbacksC0760tf componentCallbacksC0760tfC = c0391j5.c(str);
            if (componentCallbacksC0760tfC != null) {
                componentCallbacksC0760tfC.E(kVarPollFirst.c, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class c extends In {
        public c() {
        }

        @Override // defpackage.In
        public final void a() {
            i iVar = i.this;
            iVar.s(true);
            if (iVar.h.a) {
                iVar.H();
            } else {
                iVar.g.b();
            }
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class d {
        public d(i iVar) {
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class e extends C0976zf {
        public e() {
        }

        @Override // defpackage.C0976zf
        public final ComponentCallbacksC0760tf a(String str) {
            try {
                return C0976zf.c(i.this.p.d.getClassLoader(), str).getConstructor(null).newInstance(null);
            } catch (IllegalAccessException e) {
                throw new ComponentCallbacksC0760tf.d(V0.r("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
            } catch (InstantiationException e2) {
                throw new ComponentCallbacksC0760tf.d(V0.r("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
            } catch (NoSuchMethodException e3) {
                throw new ComponentCallbacksC0760tf.d(V0.r("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
            } catch (InvocationTargetException e4) {
                throw new ComponentCallbacksC0760tf.d(V0.r("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
            }
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class f implements InterfaceC0631pt {
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i.this.s(true);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class h implements Ff {
        public final /* synthetic */ ComponentCallbacksC0760tf b;

        public h(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
            this.b = componentCallbacksC0760tf;
        }

        @Override // defpackage.Ff
        public final void a(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
            this.b.getClass();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentManager.java */
    public class C0025i implements J0<I0> {
        public C0025i() {
        }

        @Override // defpackage.J0
        public final void b(I0 i0) {
            I0 i1 = i0;
            i iVar = i.this;
            k kVarPollFirst = iVar.y.pollFirst();
            if (kVarPollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = kVarPollFirst.b;
            ComponentCallbacksC0760tf componentCallbacksC0760tfC = iVar.c.c(str);
            if (componentCallbacksC0760tfC == null) {
                Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            } else {
                int i = i1.b;
                if (Log.isLoggable("FragmentManager", 2)) {
                    componentCallbacksC0760tfC.toString();
                    V0.u(i1.c);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public static class j extends K0<C0979zi, I0> {
        @Override // defpackage.K0
        public final Intent a(Context context, C0979zi c0979zi) {
            Bundle bundleExtra;
            C0979zi c0979zi2 = c0979zi;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = c0979zi2.c;
            if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    c0979zi2 = new C0979zi(c0979zi2.b, null, c0979zi2.d, c0979zi2.e);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c0979zi2);
            if (Log.isLoggable("FragmentManager", 2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // defpackage.K0
        public final Object c(Intent intent, int i) {
            return new I0(intent, i);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public interface l {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public class m implements l {
        public final int a;
        public final int b = 1;

        public m(int i) {
            this.a = i;
        }

        @Override // androidx.fragment.app.i.l
        public final boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            i iVar = i.this;
            ComponentCallbacksC0760tf componentCallbacksC0760tf = iVar.s;
            int i = this.a;
            if (componentCallbacksC0760tf == null || i >= 0 || !componentCallbacksC0760tf.h().H()) {
                return iVar.I(arrayList, arrayList2, i, this.b);
            }
            return false;
        }
    }

    public i() {
        new d(this);
        this.m = new Cf(this);
        this.n = new CopyOnWriteArrayList<>();
        this.o = -1;
        this.t = new e();
        this.u = new f();
        this.y = new ArrayDeque<>();
        this.I = new g();
    }

    public static boolean C(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (!componentCallbacksC0760tf.D || !componentCallbacksC0760tf.E) {
            boolean zC = false;
            for (ComponentCallbacksC0760tf componentCallbacksC0760tf2 : componentCallbacksC0760tf.u.c.e()) {
                if (componentCallbacksC0760tf2 != null) {
                    zC = C(componentCallbacksC0760tf2);
                }
                if (zC) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean D(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (componentCallbacksC0760tf == null) {
            return true;
        }
        return componentCallbacksC0760tf.E && (componentCallbacksC0760tf.s == null || D(componentCallbacksC0760tf.v));
    }

    public static boolean E(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (componentCallbacksC0760tf == null) {
            return true;
        }
        i iVar = componentCallbacksC0760tf.s;
        return componentCallbacksC0760tf.equals(iVar.s) && E(iVar.r);
    }

    public final InterfaceC0631pt A() {
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.r;
        return componentCallbacksC0760tf != null ? componentCallbacksC0760tf.s.A() : this.u;
    }

    public final void B(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (Log.isLoggable("FragmentManager", 2)) {
            V0.u(componentCallbacksC0760tf);
        }
        if (componentCallbacksC0760tf.z) {
            return;
        }
        componentCallbacksC0760tf.z = true;
        componentCallbacksC0760tf.L = true ^ componentCallbacksC0760tf.L;
        R(componentCallbacksC0760tf);
    }

    public final void F(int i, boolean z) {
        HashMap map;
        Af<?> af;
        if (this.p == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.o) {
            this.o = i;
            C0391j5 c0391j5 = this.c;
            Iterator it = ((ArrayList) c0391j5.a).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = (HashMap) c0391j5.b;
                if (!zHasNext) {
                    break;
                }
                androidx.fragment.app.k kVar = (androidx.fragment.app.k) map.get(((ComponentCallbacksC0760tf) it.next()).f);
                if (kVar != null) {
                    kVar.k();
                }
            }
            for (androidx.fragment.app.k kVar2 : map.values()) {
                if (kVar2 != null) {
                    kVar2.k();
                    ComponentCallbacksC0760tf componentCallbacksC0760tf = kVar2.c;
                    if (componentCallbacksC0760tf.m && componentCallbacksC0760tf.r <= 0) {
                        c0391j5.h(kVar2);
                    }
                }
            }
            S();
            if (this.z && (af = this.p) != null && this.o == 7) {
                af.q();
                this.z = false;
            }
        }
    }

    public final void G() {
        if (this.p == null) {
            return;
        }
        this.A = false;
        this.B = false;
        this.H.i = false;
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.u.G();
            }
        }
    }

    public final boolean H() {
        s(false);
        r(true);
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.s;
        if (componentCallbacksC0760tf != null && componentCallbacksC0760tf.h().H()) {
            return true;
        }
        boolean zI = I(this.E, this.F, -1, 0);
        if (zI) {
            this.b = true;
            try {
                K(this.E, this.F);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        T();
        if (this.D) {
            this.D = false;
            S();
        }
        ((HashMap) this.c.b).values().removeAll(Collections.singleton(null));
        return zI;
    }

    public final boolean I(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        int size;
        androidx.fragment.app.a aVar;
        ArrayList<androidx.fragment.app.a> arrayList3 = this.d;
        if (arrayList3 == null) {
            return false;
        }
        if (i >= 0 || (i2 & 1) != 0) {
            if (i >= 0) {
                size = arrayList3.size() - 1;
                while (size >= 0) {
                    androidx.fragment.app.a aVar2 = this.d.get(size);
                    if (i >= 0 && i == aVar2.s) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    do {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        aVar = this.d.get(size);
                        if (i < 0) {
                            break;
                        }
                    } while (i == aVar.s);
                }
            } else {
                size = -1;
            }
            if (size == this.d.size() - 1) {
                return false;
            }
            for (int size2 = this.d.size() - 1; size2 > size; size2--) {
                arrayList.add(this.d.remove(size2));
                arrayList2.add(Boolean.TRUE);
            }
        } else {
            int size3 = arrayList3.size() - 1;
            if (size3 < 0) {
                return false;
            }
            arrayList.add(this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void J(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (Log.isLoggable("FragmentManager", 2)) {
            V0.u(componentCallbacksC0760tf);
            int i = componentCallbacksC0760tf.r;
        }
        boolean z = !(componentCallbacksC0760tf.r > 0);
        if (!componentCallbacksC0760tf.A || z) {
            C0391j5 c0391j5 = this.c;
            synchronized (((ArrayList) c0391j5.a)) {
                ((ArrayList) c0391j5.a).remove(componentCallbacksC0760tf);
            }
            componentCallbacksC0760tf.l = false;
            if (C(componentCallbacksC0760tf)) {
                this.z = true;
            }
            componentCallbacksC0760tf.m = true;
            R(componentCallbacksC0760tf);
        }
    }

    public final void K(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).p) {
                if (i2 != i) {
                    u(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).p) {
                        i2++;
                    }
                }
                u(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            u(arrayList, arrayList2, i2, size);
        }
    }

    public final void L(Parcelable parcelable) {
        Cf cf;
        int i;
        androidx.fragment.app.k kVar;
        if (parcelable == null) {
            return;
        }
        androidx.fragment.app.j jVar = (androidx.fragment.app.j) parcelable;
        if (jVar.b == null) {
            return;
        }
        C0391j5 c0391j5 = this.c;
        ((HashMap) c0391j5.b).clear();
        Iterator<Gf> it = jVar.b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            cf = this.m;
            if (!zHasNext) {
                break;
            }
            Gf next = it.next();
            if (next != null) {
                ComponentCallbacksC0760tf componentCallbacksC0760tf = this.H.d.get(next.c);
                if (componentCallbacksC0760tf != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        componentCallbacksC0760tf.toString();
                    }
                    kVar = new androidx.fragment.app.k(cf, c0391j5, componentCallbacksC0760tf, next);
                } else {
                    kVar = new androidx.fragment.app.k(this.m, this.c, this.p.d.getClassLoader(), z(), next);
                }
                ComponentCallbacksC0760tf componentCallbacksC0760tf2 = kVar.c;
                componentCallbacksC0760tf2.s = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    componentCallbacksC0760tf2.toString();
                }
                kVar.m(this.p.d.getClassLoader());
                c0391j5.g(kVar);
                kVar.e = this.o;
            }
        }
        Ef ef = this.H;
        ef.getClass();
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf3 : new ArrayList(ef.d.values())) {
            if (!(((HashMap) c0391j5.b).get(componentCallbacksC0760tf3.f) != null)) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    componentCallbacksC0760tf3.toString();
                    V0.u(jVar.b);
                }
                this.H.d(componentCallbacksC0760tf3);
                componentCallbacksC0760tf3.s = this;
                androidx.fragment.app.k kVar2 = new androidx.fragment.app.k(cf, c0391j5, componentCallbacksC0760tf3);
                kVar2.e = 1;
                kVar2.k();
                componentCallbacksC0760tf3.m = true;
                kVar2.k();
            }
        }
        ArrayList<String> arrayList = jVar.c;
        ((ArrayList) c0391j5.a).clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                ComponentCallbacksC0760tf componentCallbacksC0760tfB = c0391j5.b(str);
                if (componentCallbacksC0760tfB == null) {
                    throw new IllegalStateException(V0.r("No instantiated fragment for (", str, ")"));
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    componentCallbacksC0760tfB.toString();
                }
                c0391j5.a(componentCallbacksC0760tfB);
            }
        }
        ComponentCallbacksC0760tf componentCallbacksC0760tf4 = null;
        if (jVar.d != null) {
            this.d = new ArrayList<>(jVar.d.length);
            int i2 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = jVar.d;
                if (i2 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.b bVar = bVarArr[i2];
                bVar.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(this);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    int[] iArr = bVar.b;
                    if (i3 >= iArr.length) {
                        break;
                    }
                    androidx.fragment.app.l.a aVar2 = new androidx.fragment.app.l.a();
                    int i5 = i3 + 1;
                    aVar2.a = iArr[i3];
                    if (Log.isLoggable("FragmentManager", 2)) {
                        aVar.toString();
                        int i6 = iArr[i5];
                    }
                    String str2 = bVar.c.get(i4);
                    if (str2 != null) {
                        aVar2.b = c0391j5.b(str2);
                    } else {
                        aVar2.b = componentCallbacksC0760tf4;
                    }
                    aVar2.g = androidx.lifecycle.c.EnumC0027c.values()[bVar.d[i4]];
                    aVar2.h = androidx.lifecycle.c.EnumC0027c.values()[bVar.e[i4]];
                    int i7 = iArr[i5];
                    aVar2.c = i7;
                    int i8 = iArr[i3 + 2];
                    aVar2.d = i8;
                    int i9 = i3 + 4;
                    int i10 = iArr[i3 + 3];
                    aVar2.e = i10;
                    i3 += 5;
                    int i11 = iArr[i9];
                    aVar2.f = i11;
                    aVar.b = i7;
                    aVar.c = i8;
                    aVar.d = i10;
                    aVar.e = i11;
                    aVar.b(aVar2);
                    i4++;
                    componentCallbacksC0760tf4 = null;
                }
                aVar.f = bVar.f;
                aVar.i = bVar.g;
                aVar.s = bVar.h;
                aVar.g = true;
                aVar.j = bVar.i;
                aVar.k = bVar.j;
                aVar.l = bVar.k;
                aVar.m = bVar.l;
                aVar.n = bVar.m;
                aVar.o = bVar.n;
                aVar.p = bVar.o;
                aVar.e(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    aVar.toString();
                    PrintWriter printWriter = new PrintWriter(new C0586ok());
                    aVar.g(printWriter, "  ", false);
                    printWriter.close();
                }
                this.d.add(aVar);
                i2++;
                componentCallbacksC0760tf4 = null;
            }
            i = 0;
        } else {
            i = 0;
            this.d = null;
        }
        this.i.set(jVar.e);
        String str3 = jVar.f;
        if (str3 != null) {
            ComponentCallbacksC0760tf componentCallbacksC0760tfB2 = c0391j5.b(str3);
            this.s = componentCallbacksC0760tfB2;
            m(componentCallbacksC0760tfB2);
        }
        ArrayList<String> arrayList2 = jVar.g;
        if (arrayList2 != null) {
            while (i < arrayList2.size()) {
                Bundle bundle = jVar.h.get(i);
                bundle.setClassLoader(this.p.d.getClassLoader());
                this.j.put(arrayList2.get(i), bundle);
                i++;
            }
        }
        this.y = new ArrayDeque<>(jVar.i);
    }

    public final androidx.fragment.app.j M() {
        int i;
        androidx.fragment.app.b[] bVarArr;
        ArrayList<String> arrayList;
        int size;
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            androidx.fragment.app.m mVar = (androidx.fragment.app.m) it.next();
            if (mVar.e) {
                mVar.e = false;
                mVar.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((androidx.fragment.app.m) it2.next()).e();
        }
        s(true);
        this.A = true;
        this.H.i = true;
        C0391j5 c0391j5 = this.c;
        c0391j5.getClass();
        HashMap map = (HashMap) c0391j5.b;
        ArrayList<Gf> arrayList2 = new ArrayList<>(map.size());
        Iterator it3 = map.values().iterator();
        while (true) {
            bVarArr = null;
            bVarArr = null;
            if (!it3.hasNext()) {
                break;
            }
            androidx.fragment.app.k kVar = (androidx.fragment.app.k) it3.next();
            if (kVar != null) {
                ComponentCallbacksC0760tf componentCallbacksC0760tf = kVar.c;
                Gf gf = new Gf(componentCallbacksC0760tf);
                if (componentCallbacksC0760tf.b <= -1 || gf.n != null) {
                    gf.n = componentCallbacksC0760tf.c;
                } else {
                    Bundle bundle = new Bundle();
                    componentCallbacksC0760tf.G(bundle);
                    componentCallbacksC0760tf.T.c(bundle);
                    androidx.fragment.app.j jVarM = componentCallbacksC0760tf.u.M();
                    if (jVarM != null) {
                        bundle.putParcelable("android:support:fragments", jVarM);
                    }
                    kVar.a.j(false);
                    Bundle bundle2 = bundle.isEmpty() ? null : bundle;
                    if (componentCallbacksC0760tf.H != null) {
                        kVar.o();
                    }
                    if (componentCallbacksC0760tf.d != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", componentCallbacksC0760tf.d);
                    }
                    if (componentCallbacksC0760tf.e != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBundle("android:view_registry_state", componentCallbacksC0760tf.e);
                    }
                    if (!componentCallbacksC0760tf.J) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", componentCallbacksC0760tf.J);
                    }
                    gf.n = bundle2;
                    if (componentCallbacksC0760tf.i != null) {
                        if (bundle2 == null) {
                            gf.n = new Bundle();
                        }
                        gf.n.putString("android:target_state", componentCallbacksC0760tf.i);
                        int i2 = componentCallbacksC0760tf.j;
                        if (i2 != 0) {
                            gf.n.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(gf);
                if (Log.isLoggable("FragmentManager", 2)) {
                    V0.u(componentCallbacksC0760tf);
                    V0.u(gf.n);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            Log.isLoggable("FragmentManager", 2);
            return null;
        }
        C0391j5 c0391j6 = this.c;
        synchronized (((ArrayList) c0391j6.a)) {
            try {
                if (((ArrayList) c0391j6.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList<>(((ArrayList) c0391j6.a).size());
                    for (ComponentCallbacksC0760tf componentCallbacksC0760tf2 : (ArrayList) c0391j6.a) {
                        arrayList.add(componentCallbacksC0760tf2.f);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            componentCallbacksC0760tf2.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new androidx.fragment.app.b[size];
            for (i = 0; i < size; i++) {
                bVarArr[i] = new androidx.fragment.app.b(this.d.get(i));
                if (Log.isLoggable("FragmentManager", 2)) {
                    V0.u(this.d.get(i));
                }
            }
        }
        androidx.fragment.app.j jVar = new androidx.fragment.app.j();
        jVar.b = arrayList2;
        jVar.c = arrayList;
        jVar.d = bVarArr;
        jVar.e = this.i.get();
        ComponentCallbacksC0760tf componentCallbacksC0760tf3 = this.s;
        if (componentCallbacksC0760tf3 != null) {
            jVar.f = componentCallbacksC0760tf3.f;
        }
        jVar.g.addAll(this.j.keySet());
        jVar.h.addAll(this.j.values());
        jVar.i = new ArrayList<>(this.y);
        return jVar;
    }

    public final void N() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.p.e.removeCallbacks(this.I);
                    this.p.e.post(this.I);
                    T();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O(ComponentCallbacksC0760tf componentCallbacksC0760tf, boolean z) {
        ViewGroup viewGroupY = y(componentCallbacksC0760tf);
        if (viewGroupY == null || !(viewGroupY instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupY).setDrawDisappearingViewsLast(!z);
    }

    public final void P(ComponentCallbacksC0760tf componentCallbacksC0760tf, androidx.lifecycle.c.EnumC0027c enumC0027c) {
        if (componentCallbacksC0760tf.equals(this.c.b(componentCallbacksC0760tf.f)) && (componentCallbacksC0760tf.t == null || componentCallbacksC0760tf.s == this)) {
            componentCallbacksC0760tf.O = enumC0027c;
            return;
        }
        throw new IllegalArgumentException("Fragment " + componentCallbacksC0760tf + " is not an active fragment of FragmentManager " + this);
    }

    public final void Q(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (componentCallbacksC0760tf != null) {
            if (!componentCallbacksC0760tf.equals(this.c.b(componentCallbacksC0760tf.f)) || (componentCallbacksC0760tf.t != null && componentCallbacksC0760tf.s != this)) {
                throw new IllegalArgumentException("Fragment " + componentCallbacksC0760tf + " is not an active fragment of FragmentManager " + this);
            }
        }
        ComponentCallbacksC0760tf componentCallbacksC0760tf2 = this.s;
        this.s = componentCallbacksC0760tf;
        m(componentCallbacksC0760tf2);
        m(this.s);
    }

    public final void R(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        ViewGroup viewGroupY = y(componentCallbacksC0760tf);
        if (viewGroupY != null) {
            ComponentCallbacksC0760tf.c cVar = componentCallbacksC0760tf.K;
            if ((cVar == null ? 0 : cVar.e) + (cVar == null ? 0 : cVar.d) + (cVar == null ? 0 : cVar.c) + (cVar == null ? 0 : cVar.b) > 0) {
                if (viewGroupY.getTag(2131296965) == null) {
                    viewGroupY.setTag(2131296965, componentCallbacksC0760tf);
                }
                ComponentCallbacksC0760tf componentCallbacksC0760tf2 = (ComponentCallbacksC0760tf) viewGroupY.getTag(2131296965);
                ComponentCallbacksC0760tf.c cVar2 = componentCallbacksC0760tf.K;
                boolean z = cVar2 != null ? cVar2.a : false;
                if (componentCallbacksC0760tf2.K == null) {
                    return;
                }
                componentCallbacksC0760tf2.f().a = z;
            }
        }
    }

    public final void S() {
        for (androidx.fragment.app.k kVar : this.c.d()) {
            ComponentCallbacksC0760tf componentCallbacksC0760tf = kVar.c;
            if (componentCallbacksC0760tf.I) {
                if (this.b) {
                    this.D = true;
                } else {
                    componentCallbacksC0760tf.I = false;
                    kVar.k();
                }
            }
        }
    }

    public final void T() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    c cVar = this.h;
                    cVar.a = true;
                    InterfaceC0863wa<Boolean> interfaceC0863wa = cVar.c;
                    if (interfaceC0863wa != null) {
                        interfaceC0863wa.accept(Boolean.TRUE);
                    }
                    return;
                }
                c cVar2 = this.h;
                ArrayList<androidx.fragment.app.a> arrayList = this.d;
                boolean z = (arrayList != null ? arrayList.size() : 0) > 0 && E(this.r);
                cVar2.a = z;
                InterfaceC0863wa<Boolean> interfaceC0863wa2 = cVar2.c;
                if (interfaceC0863wa2 != null) {
                    interfaceC0863wa2.accept(Boolean.valueOf(z));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final androidx.fragment.app.k a(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (Log.isLoggable("FragmentManager", 2)) {
            V0.u(componentCallbacksC0760tf);
        }
        androidx.fragment.app.k kVarF = f(componentCallbacksC0760tf);
        componentCallbacksC0760tf.s = this;
        C0391j5 c0391j5 = this.c;
        c0391j5.g(kVarF);
        if (!componentCallbacksC0760tf.A) {
            c0391j5.a(componentCallbacksC0760tf);
            componentCallbacksC0760tf.m = false;
            if (componentCallbacksC0760tf.H == null) {
                componentCallbacksC0760tf.L = false;
            }
            if (C(componentCallbacksC0760tf)) {
                this.z = true;
            }
        }
        return kVarF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    public final void b(Af<?> af, AbstractC0713s4 abstractC0713s4, ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        Cj cj;
        if (this.p != null) {
            throw new IllegalStateException("Already attached");
        }
        this.p = af;
        this.q = abstractC0713s4;
        this.r = componentCallbacksC0760tf;
        CopyOnWriteArrayList<Ff> copyOnWriteArrayList = this.n;
        if (componentCallbacksC0760tf != null) {
            copyOnWriteArrayList.add(new h(componentCallbacksC0760tf));
        } else if (af instanceof Ff) {
            copyOnWriteArrayList.add((Ff) af);
        }
        if (this.r != null) {
            T();
        }
        if (af instanceof Kn) {
            Kn kn = (Kn) af;
            OnBackPressedDispatcher onBackPressedDispatcher = kn.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            if (componentCallbacksC0760tf != null) {
                cj = kn;
                cj = componentCallbacksC0760tf;
            }
            cj = kn;
            onBackPressedDispatcher.a(cj, this.h);
        }
        if (componentCallbacksC0760tf != null) {
            Ef ef = componentCallbacksC0760tf.s.H;
            HashMap<String, Ef> map = ef.e;
            Ef ef2 = map.get(componentCallbacksC0760tf.f);
            if (ef2 == null) {
                ef2 = new Ef(ef.g);
                map.put(componentCallbacksC0760tf.f, ef2);
            }
            this.H = ef2;
        } else if (af instanceof Ux) {
            this.H = (Ef) new Rx(((Ux) af).getViewModelStore(), Ef.j).a(Ef.class);
        } else {
            this.H = new Ef(false);
        }
        Ef ef3 = this.H;
        ef3.i = this.A || this.B;
        this.c.c = ef3;
        Object obj = this.p;
        if (obj instanceof Q0) {
            androidx.activity.result.a activityResultRegistry = ((Q0) obj).getActivityResultRegistry();
            String strL = P5.l("FragmentManager:", componentCallbacksC0760tf != null ? Yt.d(new StringBuilder(), componentCallbacksC0760tf.f, ":") : "");
            this.v = activityResultRegistry.d(V0.q(strL, "StartActivityForResult"), new L0(1), new C0025i());
            this.w = activityResultRegistry.d(V0.q(strL, "StartIntentSenderForResult"), new j(), new a());
            this.x = activityResultRegistry.d(V0.q(strL, "RequestPermissions"), new M0(0), new b());
        }
    }

    public final void c(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (Log.isLoggable("FragmentManager", 2)) {
            V0.u(componentCallbacksC0760tf);
        }
        if (componentCallbacksC0760tf.A) {
            componentCallbacksC0760tf.A = false;
            if (componentCallbacksC0760tf.l) {
                return;
            }
            this.c.a(componentCallbacksC0760tf);
            if (Log.isLoggable("FragmentManager", 2)) {
                componentCallbacksC0760tf.toString();
            }
            if (C(componentCallbacksC0760tf)) {
                this.z = true;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.F.clear();
        this.E.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((androidx.fragment.app.k) it.next()).c.G;
            if (viewGroup != null) {
                hashSet.add(androidx.fragment.app.m.f(viewGroup, A()));
            }
        }
        return hashSet;
    }

    public final androidx.fragment.app.k f(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        String str = componentCallbacksC0760tf.f;
        C0391j5 c0391j5 = this.c;
        androidx.fragment.app.k kVar = (androidx.fragment.app.k) ((HashMap) c0391j5.b).get(str);
        if (kVar != null) {
            return kVar;
        }
        androidx.fragment.app.k kVar2 = new androidx.fragment.app.k(this.m, c0391j5, componentCallbacksC0760tf);
        kVar2.m(this.p.d.getClassLoader());
        kVar2.e = this.o;
        return kVar2;
    }

    public final void g(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (Log.isLoggable("FragmentManager", 2)) {
            V0.u(componentCallbacksC0760tf);
        }
        if (componentCallbacksC0760tf.A) {
            return;
        }
        componentCallbacksC0760tf.A = true;
        if (componentCallbacksC0760tf.l) {
            if (Log.isLoggable("FragmentManager", 2)) {
                componentCallbacksC0760tf.toString();
            }
            C0391j5 c0391j5 = this.c;
            synchronized (((ArrayList) c0391j5.a)) {
                ((ArrayList) c0391j5.a).remove(componentCallbacksC0760tf);
            }
            componentCallbacksC0760tf.l = false;
            if (C(componentCallbacksC0760tf)) {
                this.z = true;
            }
            R(componentCallbacksC0760tf);
        }
    }

    public final boolean h(MenuItem menuItem) {
        if (this.o < 1) {
            return false;
        }
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.c.f()) {
            if (componentCallbacksC0760tf != null && componentCallbacksC0760tf.M(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(Menu menu, MenuInflater menuInflater) {
        boolean zI;
        boolean z;
        if (this.o < 1) {
            return false;
        }
        ArrayList<ComponentCallbacksC0760tf> arrayList = null;
        boolean z2 = false;
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.c.f()) {
            if (componentCallbacksC0760tf != null && D(componentCallbacksC0760tf)) {
                if (componentCallbacksC0760tf.z) {
                    zI = false;
                } else {
                    if (componentCallbacksC0760tf.D && componentCallbacksC0760tf.E) {
                        componentCallbacksC0760tf.w(menu, menuInflater);
                        z = true;
                    } else {
                        z = false;
                    }
                    zI = z | componentCallbacksC0760tf.u.i(menu, menuInflater);
                }
                if (zI) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(componentCallbacksC0760tf);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                ComponentCallbacksC0760tf componentCallbacksC0760tf2 = this.e.get(i);
                if (arrayList == null || !arrayList.contains(componentCallbacksC0760tf2)) {
                    componentCallbacksC0760tf2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z2;
    }

    public final void j() {
        this.C = true;
        s(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((androidx.fragment.app.m) it.next()).e();
        }
        o(-1);
        this.p = null;
        this.q = null;
        this.r = null;
        if (this.g != null) {
            Iterator<M7> it2 = this.h.b.iterator();
            while (it2.hasNext()) {
                it2.next().cancel();
            }
            this.g = null;
        }
        P0 p0 = this.v;
        if (p0 != null) {
            p0.b();
            this.w.b();
            this.x.b();
        }
    }

    public final boolean k(MenuItem menuItem) {
        if (this.o < 1) {
            return false;
        }
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.c.f()) {
            if (componentCallbacksC0760tf != null && componentCallbacksC0760tf.R(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void l() {
        if (this.o < 1) {
            return;
        }
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.S();
            }
        }
    }

    public final void m(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (componentCallbacksC0760tf != null) {
            if (componentCallbacksC0760tf.equals(this.c.b(componentCallbacksC0760tf.f))) {
                componentCallbacksC0760tf.s.getClass();
                boolean zE = E(componentCallbacksC0760tf);
                Boolean bool = componentCallbacksC0760tf.k;
                if (bool == null || bool.booleanValue() != zE) {
                    componentCallbacksC0760tf.k = Boolean.valueOf(zE);
                    Df df = componentCallbacksC0760tf.u;
                    df.T();
                    df.m(df.s);
                }
            }
        }
    }

    public final boolean n() {
        boolean z = false;
        if (this.o < 1) {
            return false;
        }
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.c.f()) {
            if (componentCallbacksC0760tf != null && D(componentCallbacksC0760tf) && componentCallbacksC0760tf.U()) {
                z = true;
            }
        }
        return z;
    }

    public final void o(int i) {
        try {
            this.b = true;
            for (androidx.fragment.app.k kVar : ((HashMap) this.c.b).values()) {
                if (kVar != null) {
                    kVar.e = i;
                }
            }
            F(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((androidx.fragment.app.m) it.next()).e();
            }
            this.b = false;
            s(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strQ = V0.q(str, "    ");
        C0391j5 c0391j5 = this.c;
        c0391j5.getClass();
        String str2 = str + "    ";
        HashMap map = (HashMap) c0391j5.b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (androidx.fragment.app.k kVar : map.values()) {
                printWriter.print(str);
                if (kVar != null) {
                    ComponentCallbacksC0760tf componentCallbacksC0760tf = kVar.c;
                    printWriter.println(componentCallbacksC0760tf);
                    componentCallbacksC0760tf.e(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) c0391j5.a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                ComponentCallbacksC0760tf componentCallbacksC0760tf2 = (ComponentCallbacksC0760tf) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC0760tf2.toString());
            }
        }
        ArrayList<ComponentCallbacksC0760tf> arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                ComponentCallbacksC0760tf componentCallbacksC0760tf3 = this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC0760tf3.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                androidx.fragment.app.a aVar = this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.g(printWriter, strQ, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (l) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.p);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.q);
        if (this.r != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.o);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.A);
        printWriter.print(" mStopped=");
        printWriter.print(this.B);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.C);
        if (this.z) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.z);
        }
    }

    public final void q(l lVar, boolean z) {
        if (!z) {
            if (this.p == null) {
                if (!this.C) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.A || this.B) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.a) {
            try {
                if (this.p == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(lVar);
                    N();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(boolean z) {
        if (this.b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.p == null) {
            if (!this.C) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.p.e.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && (this.A || this.B)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.E == null) {
            this.E = new ArrayList<>();
            this.F = new ArrayList<>();
        }
        this.b = false;
    }

    public final boolean s(boolean z) {
        boolean zA;
        r(z);
        boolean z2 = false;
        while (true) {
            ArrayList<androidx.fragment.app.a> arrayList = this.E;
            ArrayList<Boolean> arrayList2 = this.F;
            synchronized (this.a) {
                try {
                    if (this.a.isEmpty()) {
                        zA = false;
                    } else {
                        int size = this.a.size();
                        zA = false;
                        for (int i = 0; i < size; i++) {
                            zA |= this.a.get(i).a(arrayList, arrayList2);
                        }
                        this.a.clear();
                        this.p.e.removeCallbacks(this.I);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!zA) {
                break;
            }
            z2 = true;
            this.b = true;
            try {
                K(this.E, this.F);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        T();
        if (this.D) {
            this.D = false;
            S();
        }
        ((HashMap) this.c.b).values().removeAll(Collections.singleton(null));
        return z2;
    }

    public final void t(androidx.fragment.app.a aVar, boolean z) {
        if (z && (this.p == null || this.C)) {
            return;
        }
        r(z);
        aVar.a(this.E, this.F);
        this.b = true;
        try {
            K(this.E, this.F);
            d();
            T();
            if (this.D) {
                this.D = false;
                S();
            }
            ((HashMap) this.c.b).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.r;
        if (componentCallbacksC0760tf != null) {
            sb.append(componentCallbacksC0760tf.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.r)));
            sb.append("}");
        } else {
            Af<?> af = this.p;
            if (af != null) {
                sb.append(af.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.p)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:62:0x014b  */
    public final void u(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        ViewGroup viewGroup;
        C0391j5 c0391j5;
        C0391j5 c0391j6;
        C0391j5 c0391j7;
        int i3;
        ArrayList<androidx.fragment.app.a> arrayList3 = arrayList;
        boolean z = arrayList3.get(i).p;
        ArrayList<ComponentCallbacksC0760tf> arrayList4 = this.G;
        if (arrayList4 == null) {
            this.G = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        ArrayList<ComponentCallbacksC0760tf> arrayList5 = this.G;
        C0391j5 c0391j8 = this.c;
        arrayList5.addAll(c0391j8.f());
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.s;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int i5 = 1;
            if (i4 >= i2) {
                C0391j5 c0391j9 = c0391j8;
                this.G.clear();
                if (!z && this.o >= 1) {
                    for (int i6 = i; i6 < i2; i6++) {
                        Iterator<androidx.fragment.app.l.a> it = arrayList.get(i6).a.iterator();
                        while (it.hasNext()) {
                            ComponentCallbacksC0760tf componentCallbacksC0760tf2 = it.next().b;
                            if (componentCallbacksC0760tf2 == null || componentCallbacksC0760tf2.s == null) {
                                c0391j5 = c0391j9;
                            } else {
                                c0391j5 = c0391j9;
                                c0391j5.g(f(componentCallbacksC0760tf2));
                            }
                            c0391j9 = c0391j5;
                        }
                    }
                }
                for (int i7 = i; i7 < i2; i7++) {
                    androidx.fragment.app.a aVar = arrayList.get(i7);
                    if (arrayList2.get(i7).booleanValue()) {
                        aVar.e(-1);
                        aVar.i();
                    } else {
                        aVar.e(1);
                        aVar.h();
                    }
                }
                boolean zBooleanValue = arrayList2.get(i2 - 1).booleanValue();
                for (int i8 = i; i8 < i2; i8++) {
                    androidx.fragment.app.a aVar2 = arrayList.get(i8);
                    if (zBooleanValue) {
                        for (int size = aVar2.a.size() - 1; size >= 0; size--) {
                            ComponentCallbacksC0760tf componentCallbacksC0760tf3 = aVar2.a.get(size).b;
                            if (componentCallbacksC0760tf3 != null) {
                                f(componentCallbacksC0760tf3).k();
                            }
                        }
                    } else {
                        Iterator<androidx.fragment.app.l.a> it2 = aVar2.a.iterator();
                        while (it2.hasNext()) {
                            ComponentCallbacksC0760tf componentCallbacksC0760tf4 = it2.next().b;
                            if (componentCallbacksC0760tf4 != null) {
                                f(componentCallbacksC0760tf4).k();
                            }
                        }
                    }
                }
                F(this.o, true);
                HashSet<androidx.fragment.app.m> hashSet = new HashSet();
                for (int i9 = i; i9 < i2; i9++) {
                    Iterator<androidx.fragment.app.l.a> it3 = arrayList.get(i9).a.iterator();
                    while (it3.hasNext()) {
                        ComponentCallbacksC0760tf componentCallbacksC0760tf5 = it3.next().b;
                        if (componentCallbacksC0760tf5 != null && (viewGroup = componentCallbacksC0760tf5.G) != null) {
                            hashSet.add(androidx.fragment.app.m.f(viewGroup, A()));
                        }
                    }
                }
                for (androidx.fragment.app.m mVar : hashSet) {
                    mVar.d = zBooleanValue;
                    mVar.g();
                    mVar.c();
                }
                for (int i10 = i; i10 < i2; i10++) {
                    androidx.fragment.app.a aVar3 = arrayList.get(i10);
                    if (arrayList2.get(i10).booleanValue() && aVar3.s >= 0) {
                        aVar3.s = -1;
                    }
                    aVar3.getClass();
                }
                return;
            }
            androidx.fragment.app.a aVar4 = arrayList3.get(i4);
            if (arrayList2.get(i4).booleanValue()) {
                c0391j6 = c0391j8;
                int i11 = 1;
                ArrayList<ComponentCallbacksC0760tf> arrayList6 = this.G;
                ArrayList<androidx.fragment.app.l.a> arrayList7 = aVar4.a;
                int size2 = arrayList7.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.l.a aVar5 = arrayList7.get(size2);
                    int i12 = aVar5.a;
                    if (i12 != i11) {
                        if (i12 != 3) {
                            switch (i12) {
                                case 6:
                                    arrayList6.add(aVar5.b);
                                    break;
                                case 8:
                                    componentCallbacksC0760tf = null;
                                    break;
                                case 9:
                                    componentCallbacksC0760tf = aVar5.b;
                                    break;
                                case 10:
                                    aVar5.h = aVar5.g;
                                    break;
                            }
                        } else {
                            arrayList6.add(aVar5.b);
                        }
                        size2--;
                        i11 = 1;
                    }
                    arrayList6.remove(aVar5.b);
                    size2--;
                    i11 = 1;
                }
            } else {
                ArrayList<ComponentCallbacksC0760tf> arrayList8 = this.G;
                int i13 = 0;
                while (true) {
                    ArrayList<androidx.fragment.app.l.a> arrayList9 = aVar4.a;
                    if (i13 < arrayList9.size()) {
                        androidx.fragment.app.l.a aVar6 = arrayList9.get(i13);
                        int i14 = aVar6.a;
                        if (i14 == i5) {
                            c0391j7 = c0391j8;
                            i3 = 1;
                            arrayList8.add(aVar6.b);
                        } else if (i14 != 2) {
                            if (i14 == 3 || i14 == 6) {
                                arrayList8.remove(aVar6.b);
                                ComponentCallbacksC0760tf componentCallbacksC0760tf6 = aVar6.b;
                                if (componentCallbacksC0760tf6 == componentCallbacksC0760tf) {
                                    arrayList9.add(i13, new androidx.fragment.app.l.a(9, componentCallbacksC0760tf6));
                                    i13++;
                                    c0391j7 = c0391j8;
                                    i3 = 1;
                                    componentCallbacksC0760tf = null;
                                }
                            } else if (i14 == 7) {
                                c0391j7 = c0391j8;
                                i3 = 1;
                                arrayList8.add(aVar6.b);
                            } else if (i14 == 8) {
                                arrayList9.add(i13, new androidx.fragment.app.l.a(9, componentCallbacksC0760tf));
                                i13++;
                                componentCallbacksC0760tf = aVar6.b;
                            }
                            c0391j7 = c0391j8;
                            i3 = 1;
                        } else {
                            ComponentCallbacksC0760tf componentCallbacksC0760tf7 = aVar6.b;
                            int i15 = componentCallbacksC0760tf7.x;
                            int size3 = arrayList8.size() - 1;
                            boolean z3 = false;
                            while (size3 >= 0) {
                                C0391j5 c0391j10 = c0391j8;
                                ComponentCallbacksC0760tf componentCallbacksC0760tf8 = arrayList8.get(size3);
                                if (componentCallbacksC0760tf8.x == i15) {
                                    if (componentCallbacksC0760tf8 == componentCallbacksC0760tf7) {
                                        z3 = true;
                                    } else {
                                        if (componentCallbacksC0760tf8 == componentCallbacksC0760tf) {
                                            arrayList9.add(i13, new androidx.fragment.app.l.a(9, componentCallbacksC0760tf8));
                                            i13++;
                                            componentCallbacksC0760tf = null;
                                        }
                                        androidx.fragment.app.l.a aVar7 = new androidx.fragment.app.l.a(3, componentCallbacksC0760tf8);
                                        aVar7.c = aVar6.c;
                                        aVar7.e = aVar6.e;
                                        aVar7.d = aVar6.d;
                                        aVar7.f = aVar6.f;
                                        arrayList9.add(i13, aVar7);
                                        arrayList8.remove(componentCallbacksC0760tf8);
                                        i13++;
                                        componentCallbacksC0760tf = componentCallbacksC0760tf;
                                    }
                                }
                                size3--;
                                c0391j8 = c0391j10;
                            }
                            c0391j7 = c0391j8;
                            i3 = 1;
                            if (z3) {
                                arrayList9.remove(i13);
                                i13--;
                            } else {
                                aVar6.a = 1;
                                arrayList8.add(componentCallbacksC0760tf7);
                            }
                        }
                        i13 += i3;
                        c0391j8 = c0391j7;
                        i5 = 1;
                    } else {
                        c0391j6 = c0391j8;
                    }
                }
            }
            z2 = z2 || aVar4.g;
            i4++;
            arrayList3 = arrayList;
            c0391j8 = c0391j6;
        }
    }

    public final ComponentCallbacksC0760tf w(int i) {
        C0391j5 c0391j5 = this.c;
        ArrayList arrayList = (ArrayList) c0391j5.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ComponentCallbacksC0760tf componentCallbacksC0760tf = (ComponentCallbacksC0760tf) arrayList.get(size);
            if (componentCallbacksC0760tf != null && componentCallbacksC0760tf.w == i) {
                return componentCallbacksC0760tf;
            }
        }
        for (androidx.fragment.app.k kVar : ((HashMap) c0391j5.b).values()) {
            if (kVar != null) {
                ComponentCallbacksC0760tf componentCallbacksC0760tf2 = kVar.c;
                if (componentCallbacksC0760tf2.w == i) {
                    return componentCallbacksC0760tf2;
                }
            }
        }
        return null;
    }

    public final ComponentCallbacksC0760tf x(String str) {
        C0391j5 c0391j5 = this.c;
        ArrayList arrayList = (ArrayList) c0391j5.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ComponentCallbacksC0760tf componentCallbacksC0760tf = (ComponentCallbacksC0760tf) arrayList.get(size);
            if (componentCallbacksC0760tf != null && str.equals(componentCallbacksC0760tf.y)) {
                return componentCallbacksC0760tf;
            }
        }
        for (androidx.fragment.app.k kVar : ((HashMap) c0391j5.b).values()) {
            if (kVar != null) {
                ComponentCallbacksC0760tf componentCallbacksC0760tf2 = kVar.c;
                if (str.equals(componentCallbacksC0760tf2.y)) {
                    return componentCallbacksC0760tf2;
                }
            }
        }
        return null;
    }

    public final ViewGroup y(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        ViewGroup viewGroup = componentCallbacksC0760tf.G;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (componentCallbacksC0760tf.x > 0 && this.q.i()) {
            View viewF = this.q.f(componentCallbacksC0760tf.x);
            if (viewF instanceof ViewGroup) {
                return (ViewGroup) viewF;
            }
        }
        return null;
    }

    public final C0976zf z() {
        ComponentCallbacksC0760tf componentCallbacksC0760tf = this.r;
        return componentCallbacksC0760tf != null ? componentCallbacksC0760tf.s.z() : this.t;
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    @SuppressLint({"BanParcelableUsage"})
    public static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new a();
        public final String b;
        public final int c;

        /* JADX INFO: compiled from: FragmentManager.java */
        public class a implements Parcelable.Creator<k> {
            @Override // android.os.Parcelable.Creator
            public final k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final k[] newArray(int i) {
                return new k[i];
            }
        }

        public k(String str, int i) {
            this.b = str;
            this.c = i;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.b);
            parcel.writeInt(this.c);
        }

        public k(Parcel parcel) {
            this.b = parcel.readString();
            this.c = parcel.readInt();
        }
    }

    public final void v(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
    }
}
