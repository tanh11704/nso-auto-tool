package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Hr {
    public static final b a = new b();
    public static final c b = new c();
    public static final a c = new a();

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    public static final class a {
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    public static final class b {
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    public static final class c {
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    public static final class d extends AbstractC0657qj implements Uf<Ya, Jr> {
        public static final d b = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.Uf
        public final Jr d(Ya ya) {
            Bi.e("$this$initializer", ya);
            return new Jr();
        }
    }

    public static final Gr a(Dm dm) {
        b bVar = a;
        LinkedHashMap linkedHashMap = dm.a;
        Nr nr = (Nr) linkedHashMap.get(bVar);
        if (nr == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        Ux ux = (Ux) linkedHashMap.get(b);
        if (ux == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(c);
        String str = (String) linkedHashMap.get(Sx.a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        Lr.b bVarB = nr.getSavedStateRegistry().b();
        Ir ir = bVarB instanceof Ir ? (Ir) bVarB : null;
        if (ir == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        Jr jrB = b(ux);
        Gr gr = (Gr) jrB.d.get(str);
        if (gr != null) {
            return gr;
        }
        Class<? extends Object>[] clsArr = Gr.f;
        if (!ir.b) {
            ir.c = ir.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            ir.b = true;
        }
        Bundle bundle2 = ir.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = ir.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = ir.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            ir.c = null;
        }
        Gr grA = Gr.a.a(bundle3, bundle);
        jrB.d.put(str, grA);
        return grA;
    }

    public static final Jr b(Ux ux) {
        Ya defaultViewModelCreationExtras;
        Bi.e("<this>", ux);
        ArrayList arrayList = new ArrayList();
        C0915xq.a.getClass();
        Class<?> clsA = new X8(Jr.class).a();
        Bi.c("null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>", clsA);
        arrayList.add(new Px(clsA));
        Object[] array = arrayList.toArray(new Px[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Px[] pxArr = (Px[]) array;
        C0646q8 c0646q8 = new C0646q8((Px[]) Arrays.copyOf(pxArr, pxArr.length));
        Tx viewModelStore = ux.getViewModelStore();
        Bi.d("owner.viewModelStore", viewModelStore);
        if (ux instanceof Lg) {
            defaultViewModelCreationExtras = ((Lg) ux).getDefaultViewModelCreationExtras();
            Bi.d("{\n        owner.defaultV…ModelCreationExtras\n    }", defaultViewModelCreationExtras);
        } else {
            defaultViewModelCreationExtras = Ya.a.b;
        }
        return (Jr) new Rx(viewModelStore, c0646q8, defaultViewModelCreationExtras).b(Jr.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
