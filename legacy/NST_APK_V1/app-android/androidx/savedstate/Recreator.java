package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.c;
import androidx.lifecycle.d;
import defpackage.Bi;
import defpackage.Cj;
import defpackage.Lr;
import defpackage.Nr;
import defpackage.P5;
import defpackage.V0;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: Recreator.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Recreator implements d {
    public final Nr a;

    /* JADX INFO: compiled from: Recreator.kt */
    public static final class a implements Lr.b {
        public final LinkedHashSet a;

        public a(Lr lr) {
            Bi.e("registry", lr);
            this.a = new LinkedHashSet();
            lr.c("androidx.savedstate.Restarter", this);
        }

        @Override // Lr.b
        public final Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
            return bundle;
        }
    }

    public Recreator(Nr nr) {
        Bi.e("owner", nr);
        this.a = nr;
    }

    @Override // androidx.lifecycle.d
    public final void d(Cj cj, c.b bVar) {
        if (bVar != c.b.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        cj.getLifecycle().c(this);
        Nr nr = this.a;
        Bundle bundleA = nr.getSavedStateRegistry().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(Lr.a.class);
                Bi.d("{\n                Class.…class.java)\n            }", clsAsSubclass);
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(null);
                        Bi.d("{\n                constr…wInstance()\n            }", objNewInstance);
                        ((Lr.a) objNewInstance).a(nr);
                    } catch (Exception e) {
                        throw new RuntimeException(P5.l("Failed to instantiate ", str), e);
                    }
                } catch (NoSuchMethodException e2) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                }
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException(V0.r("Class ", str, " wasn't found"), e3);
            }
        }
    }
}
