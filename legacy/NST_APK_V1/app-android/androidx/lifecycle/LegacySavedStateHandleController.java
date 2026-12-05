package androidx.lifecycle;

import defpackage.Cj;
import defpackage.Lr;
import defpackage.Nr;
import defpackage.Ox;
import defpackage.Tx;
import defpackage.Ux;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class LegacySavedStateHandleController {

    public static final class a implements Lr.a {
        @Override // Lr.a
        public final void a(Nr nr) {
            if (!(nr instanceof Ux)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            Tx viewModelStore = ((Ux) nr).getViewModelStore();
            Lr savedStateRegistry = nr.getSavedStateRegistry();
            viewModelStore.getClass();
            HashMap<String, Ox> map = viewModelStore.a;
            Iterator it = new HashSet(map.keySet()).iterator();
            while (it.hasNext()) {
                LegacySavedStateHandleController.a(map.get((String) it.next()), savedStateRegistry, nr.getLifecycle());
            }
            if (new HashSet(map.keySet()).isEmpty()) {
                return;
            }
            savedStateRegistry.d();
        }
    }

    public static void a(Ox ox, Lr lr, c cVar) {
        Object obj;
        boolean z;
        HashMap map = ox.a;
        if (map == null) {
            obj = null;
        } else {
            synchronized (map) {
                obj = ox.a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController == null || (z = savedStateHandleController.b)) {
            return;
        }
        if (z) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        savedStateHandleController.b = true;
        cVar.a(savedStateHandleController);
        lr.c(savedStateHandleController.a, savedStateHandleController.c.e);
        b(lr, cVar);
    }

    public static void b(final Lr lr, final c cVar) {
        c.EnumC0027c enumC0027cB = cVar.b();
        if (enumC0027cB == c.EnumC0027c.INITIALIZED || enumC0027cB.a(c.EnumC0027c.STARTED)) {
            lr.d();
        } else {
            cVar.a(new d() { // from class: androidx.lifecycle.LegacySavedStateHandleController.1
                @Override // androidx.lifecycle.d
                public final void d(Cj cj, c.b bVar) {
                    if (bVar == c.b.ON_START) {
                        cVar.c(this);
                        lr.d();
                    }
                }
            });
        }
    }
}
