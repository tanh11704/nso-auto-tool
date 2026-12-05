package defpackage;

import android.util.SparseIntArray;
import com.google.gson.Gson;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.a;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import ru.playsoftware.j2meloader.util.SparseIntArrayAdapter;

/* JADX INFO: compiled from: GsonBuilder.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ag {
    public final Excluder a = Excluder.g;
    public final EnumC0729sk.a b = EnumC0729sk.b;
    public final EnumC0544ne.a c = EnumC0544ne.b;
    public final HashMap d = new HashMap();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final int g;
    public final int h;
    public final boolean i;
    public boolean j;
    public final boolean k;
    public final EnumC0169cw.a l;
    public final EnumC0169cw.b m;

    public Ag() {
        TypeToken<?> typeToken = Gson.l;
        this.g = 2;
        this.h = 2;
        this.i = true;
        this.j = false;
        this.k = true;
        this.l = EnumC0169cw.b;
        this.m = EnumC0169cw.c;
    }

    public final Gson a() {
        int i;
        Lw lwA;
        Lw lwA2;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        boolean z = a.a;
        DefaultDateTypeAdapter.a.C0050a c0050a = DefaultDateTypeAdapter.a.b;
        int i2 = this.g;
        if (i2 != 2 && (i = this.h) != 2) {
            Lw lwA3 = c0050a.a(i2, i);
            if (z) {
                lwA = a.c.a(i2, i);
                lwA2 = a.b.a(i2, i);
            } else {
                lwA = null;
                lwA2 = null;
            }
            arrayList3.add(lwA3);
            if (z) {
                arrayList3.add(lwA);
                arrayList3.add(lwA2);
            }
        }
        return new Gson(this.a, this.c, this.d, this.i, this.j, this.k, this.b, arrayList3, this.l, this.m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(SparseIntArrayAdapter sparseIntArrayAdapter) {
        boolean z = sparseIntArrayAdapter instanceof InterfaceC0263fj;
        if (!z && !(sparseIntArrayAdapter instanceof Yi)) {
            boolean z2 = sparseIntArrayAdapter instanceof InterfaceC0799ui;
        }
        if (sparseIntArrayAdapter instanceof InterfaceC0799ui) {
            this.d.put(SparseIntArray.class, (InterfaceC0799ui) sparseIntArrayAdapter);
        }
        ArrayList arrayList = this.e;
        if (z || (sparseIntArrayAdapter instanceof Yi)) {
            arrayList.add(TreeTypeAdapter.a(TypeToken.get((Type) SparseIntArray.class), sparseIntArrayAdapter));
        }
        arrayList.add(TypeAdapters.a(TypeToken.get((Type) SparseIntArray.class), sparseIntArrayAdapter));
    }
}
