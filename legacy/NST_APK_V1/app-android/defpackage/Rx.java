package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: ViewModelProvider.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Rx {
    public final Tx a;
    public final b b;
    public final Ya c;

    /* JADX INFO: compiled from: ViewModelProvider.kt */
    public static class a extends c {
        public static a d;
        public final Application c;

        public a(Application application) {
            this.c = application;
        }

        @Override // Rx.c, Rx.b
        public final <T extends Ox> T a(Class<T> cls) {
            Application application = this.c;
            if (application != null) {
                return (T) b(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        public final <T extends Ox> T b(Class<T> cls, Application application) {
            if (!C0639q1.class.isAssignableFrom(cls)) {
                return (T) super.a(cls);
            }
            try {
                T tNewInstance = cls.getConstructor(Application.class).newInstance(application);
                Bi.d("{\n                try {\n…          }\n            }", tNewInstance);
                return tNewInstance;
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            }
        }

        @Override // Rx.c, Rx.b
        public final Ox c(Class cls, Dm dm) {
            if (this.c != null) {
                return a(cls);
            }
            Application application = (Application) dm.a.get(Qx.a);
            if (application != null) {
                return b(cls, application);
            }
            if (C0639q1.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(cls);
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.kt */
    public interface b {
        <T extends Ox> T a(Class<T> cls);

        Ox c(Class cls, Dm dm);
    }

    /* JADX INFO: compiled from: ViewModelProvider.kt */
    public static class c implements b {
        public static c b;

        @Override // Rx.b
        public <T extends Ox> T a(Class<T> cls) {
            try {
                T tNewInstance = cls.newInstance();
                Bi.d("{\n                modelC…wInstance()\n            }", tNewInstance);
                return tNewInstance;
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }

        @Override // Rx.b
        public Ox c(Class cls, Dm dm) {
            return a(cls);
        }
    }

    public Rx(Tx tx, b bVar, Ya ya) {
        Bi.e("store", tx);
        Bi.e("defaultCreationExtras", ya);
        this.a = tx;
        this.b = bVar;
        this.c = ya;
    }

    public final <T extends Ox> T a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) b(cls, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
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
    public final Ox b(Class cls, String str) {
        Ox oxA;
        Bi.e("key", str);
        Tx tx = this.a;
        Ox ox = tx.a.get(str);
        boolean zIsInstance = cls.isInstance(ox);
        b bVar = this.b;
        if (zIsInstance) {
            d dVar = bVar instanceof d ? (d) bVar : null;
            if (dVar != null) {
                Bi.d("viewModel", ox);
                dVar.b(ox);
            }
            if (ox != null) {
                return ox;
            }
            throw new NullPointerException("null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        }
        Dm dm = new Dm(this.c);
        dm.a.put(Sx.a, str);
        try {
            oxA = bVar.c(cls, dm);
        } catch (AbstractMethodError unused) {
            oxA = bVar.a(cls);
        }
        Ox oxPut = tx.a.put(str, oxA);
        if (oxPut != null) {
            oxPut.b();
        }
        return oxA;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Rx(Tx tx, b bVar) {
        this(tx, bVar, Ya.a.b);
        Bi.e("store", tx);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Rx(Ux ux) {
        b defaultViewModelProviderFactory;
        Ya defaultViewModelCreationExtras;
        Bi.e("owner", ux);
        Tx viewModelStore = ux.getViewModelStore();
        Bi.d("owner.viewModelStore", viewModelStore);
        boolean z = ux instanceof Lg;
        if (z) {
            defaultViewModelProviderFactory = ((Lg) ux).getDefaultViewModelProviderFactory();
            Bi.d("owner.defaultViewModelProviderFactory", defaultViewModelProviderFactory);
        } else {
            if (c.b == null) {
                c.b = new c();
            }
            defaultViewModelProviderFactory = c.b;
            Bi.b(defaultViewModelProviderFactory);
        }
        if (z) {
            defaultViewModelCreationExtras = ((Lg) ux).getDefaultViewModelCreationExtras();
            Bi.d("{\n        owner.defaultV…ModelCreationExtras\n    }", defaultViewModelCreationExtras);
        } else {
            defaultViewModelCreationExtras = Ya.a.b;
        }
        this(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
    }

    /* JADX INFO: compiled from: ViewModelProvider.kt */
    public static class d {
        public void b(Ox ox) {
        }
    }
}
