package defpackage;

import android.util.SparseArray;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: mc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DirectedAcyclicGraph.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0506mc {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;

    public C0506mc(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, TextView textView3) {
        this.a = textView;
        this.b = textView2;
        this.c = imageView;
        this.d = textView3;
    }

    public void a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((Ms) this.b).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                a(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public C0506mc(int i) {
        switch (i) {
            case 2:
                this.a = new C0497m3();
                this.b = new SparseArray();
                this.c = new C0765tk();
                this.d = new C0497m3();
                break;
            default:
                this.a = new C0321h5(10, 1);
                this.b = new Ms();
                this.c = new ArrayList();
                this.d = new HashSet();
                break;
        }
    }
}
