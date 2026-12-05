package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentManagerViewModel.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ef extends Ox {
    public static final a j = new a();
    public final boolean g;
    public final HashMap<String, ComponentCallbacksC0760tf> d = new HashMap<>();
    public final HashMap<String, Ef> e = new HashMap<>();
    public final HashMap<String, Tx> f = new HashMap<>();
    public boolean h = false;
    public boolean i = false;

    /* JADX INFO: compiled from: FragmentManagerViewModel.java */
    public class a implements Rx.b {
        @Override // Rx.b
        public final <T extends Ox> T a(Class<T> cls) {
            return new Ef(true);
        }

        @Override // Rx.b
        public final Ox c(Class cls, Dm dm) {
            return a(cls);
        }
    }

    public Ef(boolean z) {
        this.g = z;
    }

    @Override // defpackage.Ox
    public final void b() {
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        this.h = true;
    }

    public final void c(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (this.i) {
            Log.isLoggable("FragmentManager", 2);
            return;
        }
        HashMap<String, ComponentCallbacksC0760tf> map = this.d;
        if (map.containsKey(componentCallbacksC0760tf.f)) {
            return;
        }
        map.put(componentCallbacksC0760tf.f, componentCallbacksC0760tf);
        if (Log.isLoggable("FragmentManager", 2)) {
            componentCallbacksC0760tf.toString();
        }
    }

    public final void d(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
        if (this.i) {
            Log.isLoggable("FragmentManager", 2);
        } else {
            if (this.d.remove(componentCallbacksC0760tf.f) == null || !Log.isLoggable("FragmentManager", 2)) {
                return;
            }
            componentCallbacksC0760tf.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Ef.class != obj.getClass()) {
            return false;
        }
        Ef ef = (Ef) obj;
        return this.d.equals(ef.d) && this.e.equals(ef.e) && this.f.equals(ef.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + (this.d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<ComponentCallbacksC0760tf> it = this.d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
