package androidx.activity.result;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.c;
import androidx.lifecycle.d;
import defpackage.Cj;
import defpackage.I0;
import defpackage.J0;
import defpackage.K0;
import defpackage.O0;
import defpackage.P0;
import defpackage.P5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: compiled from: ActivityResultRegistry.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class a {
    public Random a = new Random();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public ArrayList<String> e = new ArrayList<>();
    public final transient HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public final Bundle h = new Bundle();

    /* JADX INFO: renamed from: androidx.activity.result.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityResultRegistry.java */
    public static class C0014a<O> {
        public final J0<O> a;
        public final K0<?, O> b;

        public C0014a(K0 k0, J0 j0) {
            this.a = j0;
            this.b = k0;
        }
    }

    /* JADX INFO: compiled from: ActivityResultRegistry.java */
    public static class b {
        public final c a;
        public final ArrayList<d> b = new ArrayList<>();

        public b(c cVar) {
            this.a = cVar;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v4 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final boolean a(int r4, int r5, android.content.Intent r6) {
        /*
            r3 = this;
            java.util.HashMap r0 = r3.b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r0.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L10
            r4 = 0
            return r4
        L10:
            java.util.HashMap r0 = r3.f
            java.lang.Object r0 = r0.get(r4)
            androidx.activity.result.a$a r0 = (androidx.activity.result.a.C0014a) r0
            if (r0 == 0) goto L35
            J0<O> r1 = r0.a
            if (r1 == 0) goto L35
            java.util.ArrayList<java.lang.String> r2 = r3.e
            boolean r2 = r2.contains(r4)
            if (r2 == 0) goto L35
            K0<?, O> r0 = r0.b
            java.lang.Object r5 = r0.c(r6, r5)
            r1.b(r5)
            java.util.ArrayList<java.lang.String> r5 = r3.e
            r5.remove(r4)
            goto L44
        L35:
            java.util.HashMap r0 = r3.g
            r0.remove(r4)
            I0 r0 = new I0
            r0.<init>(r6, r5)
            android.os.Bundle r5 = r3.h
            r5.putParcelable(r4, r0)
        L44:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.result.a.a(int, int, android.content.Intent):boolean");
    }

    public abstract void b(int i, K0 k0, @SuppressLint({"UnknownNullness"}) Object obj);

    public final O0 c(final String str, Cj cj, final K0 k0, final J0 j0) {
        c lifecycle = cj.getLifecycle();
        if (lifecycle.b().a(c.EnumC0027c.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + cj + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        e(str);
        HashMap map = this.d;
        b bVar = (b) map.get(str);
        if (bVar == null) {
            bVar = new b(lifecycle);
        }
        d dVar = new d() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.lifecycle.d
            public final void d(Cj cj2, c.b bVar2) {
                boolean zEquals = c.b.ON_START.equals(bVar2);
                String str2 = str;
                a aVar = this.d;
                if (!zEquals) {
                    if (c.b.ON_STOP.equals(bVar2)) {
                        aVar.f.remove(str2);
                        return;
                    } else {
                        if (c.b.ON_DESTROY.equals(bVar2)) {
                            aVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap map2 = aVar.f;
                J0 j1 = j0;
                K0 k1 = k0;
                map2.put(str2, new a.C0014a(k1, j1));
                HashMap map3 = aVar.g;
                if (map3.containsKey(str2)) {
                    Object obj = map3.get(str2);
                    map3.remove(str2);
                    j1.b(obj);
                }
                Bundle bundle = aVar.h;
                I0 i0 = (I0) bundle.getParcelable(str2);
                if (i0 != null) {
                    bundle.remove(str2);
                    j1.b(k1.c(i0.c, i0.b));
                }
            }
        };
        bVar.a.a(dVar);
        bVar.b.add(dVar);
        map.put(str, bVar);
        return new O0(this, str, k0);
    }

    public final P0 d(String str, K0 k0, J0 j0) {
        e(str);
        this.f.put(str, new C0014a(k0, j0));
        HashMap map = this.g;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            j0.b(obj);
        }
        Bundle bundle = this.h;
        I0 i0 = (I0) bundle.getParcelable(str);
        if (i0 != null) {
            bundle.remove(str);
            j0.b(k0.c(i0.c, i0.b));
        }
        return new P0(this, str, k0);
    }

    public final void e(String str) {
        HashMap map = this.c;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        int iNextInt = this.a.nextInt(2147418112);
        while (true) {
            int i = iNextInt + 65536;
            HashMap map2 = this.b;
            if (!map2.containsKey(Integer.valueOf(i))) {
                map2.put(Integer.valueOf(i), str);
                map.put(str, Integer.valueOf(i));
                return;
            }
            iNextInt = this.a.nextInt(2147418112);
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.e.contains(str) && (num = (Integer) this.c.remove(str)) != null) {
            this.b.remove(num);
        }
        this.f.remove(str);
        HashMap map = this.g;
        if (map.containsKey(str)) {
            StringBuilder sbN = P5.n("Dropping pending result for request ", str, ": ");
            sbN.append(map.get(str));
            Log.w("ActivityResultRegistry", sbN.toString());
            map.remove(str);
        }
        Bundle bundle = this.h;
        if (bundle.containsKey(str)) {
            StringBuilder sbN2 = P5.n("Dropping pending result for request ", str, ": ");
            sbN2.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", sbN2.toString());
            bundle.remove(str);
        }
        HashMap map2 = this.d;
        b bVar = (b) map2.get(str);
        if (bVar != null) {
            ArrayList<d> arrayList = bVar.b;
            Iterator<d> it = arrayList.iterator();
            while (it.hasNext()) {
                bVar.a.c(it.next());
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
