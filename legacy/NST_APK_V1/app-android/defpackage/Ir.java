package defpackage;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ir implements Lr.b {
    public final Lr a;
    public boolean b;
    public Bundle c;
    public final C0168cv d;

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    public static final class a extends AbstractC0657qj implements Sf<Jr> {
        public final /* synthetic */ Ux b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ux ux) {
            super(0);
            this.b = ux;
        }

        @Override // defpackage.Sf
        public final Jr c() {
            return Hr.b(this.b);
        }
    }

    public Ir(Lr lr, Ux ux) {
        Bi.e("savedStateRegistry", lr);
        Bi.e("viewModelStoreOwner", ux);
        this.a = lr;
        this.d = new C0168cv(new a(ux));
    }

    @Override // Lr.b
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((Jr) this.d.a()).d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((Gr) entry.getValue()).e.a();
            if (!Bi.a(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundle;
    }
}
