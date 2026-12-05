package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import defpackage.Bi;
import defpackage.C0639q1;
import defpackage.Dm;
import defpackage.Gr;
import defpackage.Hr;
import defpackage.Lr;
import defpackage.Nr;
import defpackage.Or;
import defpackage.Ox;
import defpackage.Qx;
import defpackage.Rx;
import defpackage.Sx;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: SavedStateViewModelFactory.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class j extends Rx.d implements Rx.b {
    public final Application b;
    public final Rx.a c;
    public final Bundle d;
    public final c e;
    public final Lr f;

    @SuppressLint({"LambdaLast"})
    public j(Application application, Nr nr, Bundle bundle) {
        Rx.a aVar;
        Bi.e("owner", nr);
        this.f = nr.getSavedStateRegistry();
        this.e = nr.getLifecycle();
        this.d = bundle;
        this.b = application;
        if (application != null) {
            if (Rx.a.d == null) {
                Rx.a.d = new Rx.a(application);
            }
            aVar = Rx.a.d;
            Bi.b(aVar);
        } else {
            aVar = new Rx.a(null);
        }
        this.c = aVar;
    }

    @Override // Rx.b
    public final <T extends Ox> T a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // Rx.d
    public final void b(Ox ox) {
        c cVar = this.e;
        if (cVar != null) {
            LegacySavedStateHandleController.a(ox, this.f, cVar);
        }
    }

    @Override // Rx.b
    public final Ox c(Class cls, Dm dm) {
        Sx sx = Sx.a;
        LinkedHashMap linkedHashMap = dm.a;
        String str = (String) linkedHashMap.get(sx);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(Hr.a) == null || linkedHashMap.get(Hr.b) == null) {
            if (this.e != null) {
                return d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(Qx.a);
        boolean zIsAssignableFrom = C0639q1.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? Or.a(cls, Or.b) : Or.a(cls, Or.a);
        if (constructorA == null) {
            return this.c.c(cls, dm);
        }
        return (!zIsAssignableFrom || application == null) ? Or.b(cls, constructorA, Hr.a(dm)) : Or.b(cls, constructorA, application, Hr.a(dm));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Ox d(Class cls, String str) {
        Object obj;
        Application application;
        if (this.e == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = C0639q1.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || this.b == null) ? Or.a(cls, Or.b) : Or.a(cls, Or.a);
        if (constructorA == null) {
            if (this.b != null) {
                return this.c.a(cls);
            }
            if (Rx.c.b == null) {
                Rx.c.b = new Rx.c();
            }
            Rx.c cVar = Rx.c.b;
            Bi.b(cVar);
            return cVar.a(cls);
        }
        Lr lr = this.f;
        c cVar2 = this.e;
        Bundle bundle = this.d;
        Bundle bundleA = lr.a(str);
        Class<? extends Object>[] clsArr = Gr.f;
        Gr grA = Gr.a.a(bundleA, bundle);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, grA);
        savedStateHandleController.b = true;
        cVar2.a(savedStateHandleController);
        lr.c(str, grA.e);
        LegacySavedStateHandleController.b(lr, cVar2);
        Ox oxB = (!zIsAssignableFrom || (application = this.b) == null) ? Or.b(cls, constructorA, grA) : Or.b(cls, constructorA, application, grA);
        synchronized (oxB.a) {
            try {
                obj = oxB.a.get("androidx.lifecycle.savedstate.vm.tag");
                if (obj == null) {
                    oxB.a.put("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            savedStateHandleController = obj;
        }
        if (oxB.c) {
            Ox.a(savedStateHandleController);
        }
        return oxB;
    }
}
