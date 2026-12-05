package defpackage;

import android.os.Bundle;
import androidx.lifecycle.c;
import androidx.lifecycle.d;
import androidx.savedstate.Recreator;
import java.util.Map;

/* JADX INFO: compiled from: SavedStateRegistryController.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Mr {
    public final Nr a;
    public final Lr b = new Lr();
    public boolean c;

    public Mr(Nr nr) {
        this.a = nr;
    }

    public final void a() {
        Nr nr = this.a;
        c lifecycle = nr.getLifecycle();
        Bi.d("owner.lifecycle", lifecycle);
        if (lifecycle.b() != c.EnumC0027c.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        lifecycle.a(new Recreator(nr));
        final Lr lr = this.b;
        lr.getClass();
        if (!(!lr.b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        lifecycle.a(new d() { // from class: Kr
            @Override // androidx.lifecycle.d
            public final void d(Cj cj, c.b bVar) {
                Lr lr2 = lr;
                Bi.e("this$0", lr2);
                if (bVar == c.b.ON_START) {
                    lr2.f = true;
                } else if (bVar == c.b.ON_STOP) {
                    lr2.f = false;
                }
            }
        });
        lr.b = true;
        this.c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.c) {
            a();
        }
        c lifecycle = this.a.getLifecycle();
        Bi.d("owner.lifecycle", lifecycle);
        if (!(!lifecycle.b().a(c.EnumC0027c.STARTED))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
        }
        Lr lr = this.b;
        if (!lr.b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!lr.d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        lr.c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        lr.d = true;
    }

    public final void c(Bundle bundle) {
        Bi.e("outBundle", bundle);
        Lr lr = this.b;
        lr.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = lr.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        Er<String, Lr.b> er = lr.a;
        er.getClass();
        Er.d dVar = new Er.d();
        er.d.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((Lr.b) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
