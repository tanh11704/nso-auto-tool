package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: RecyclerView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class w implements C0084a.InterfaceC0036a {
    public final /* synthetic */ RecyclerView a;

    public w(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public final void a(C0084a.b bVar) {
        int i = bVar.a;
        RecyclerView recyclerView = this.a;
        if (i == 1) {
            recyclerView.n.S(bVar.b, bVar.d);
            return;
        }
        if (i == 2) {
            recyclerView.n.V(bVar.b, bVar.d);
        } else if (i == 4) {
            recyclerView.n.W(bVar.b, bVar.d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.n.U(bVar.b, bVar.d);
        }
    }

    public final RecyclerView.A b(int i) {
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.f.h();
        RecyclerView.A a = null;
        for (int i2 = 0; i2 < iH; i2++) {
            RecyclerView.A aI = RecyclerView.I(recyclerView.f.g(i2));
            if (aI != null && !aI.i() && aI.d == i) {
                if (!recyclerView.f.j(aI.b)) {
                    a = aI;
                    break;
                }
                a = aI;
            }
        }
        if (a == null || recyclerView.f.j(a.b)) {
            return null;
        }
        return a;
    }

    public final void c(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.f.h();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iH; i6++) {
            View viewG = recyclerView.f.g(i6);
            RecyclerView.A aI = RecyclerView.I(viewG);
            if (aI != null && !aI.q() && (i4 = aI.d) >= i && i4 < i5) {
                aI.a(2);
                if (obj == null) {
                    aI.a(1024);
                } else if ((1024 & aI.k) == 0) {
                    if (aI.l == null) {
                        ArrayList arrayList = new ArrayList();
                        aI.l = arrayList;
                        aI.m = Collections.unmodifiableList(arrayList);
                    }
                    aI.l.add(obj);
                }
                ((RecyclerView.n) viewG.getLayoutParams()).c = true;
            }
        }
        RecyclerView.s sVar = recyclerView.c;
        ArrayList<RecyclerView.A> arrayList2 = sVar.c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            RecyclerView.A a = arrayList2.get(size);
            if (a != null && (i3 = a.d) >= i && i3 < i5) {
                a.a(2);
                sVar.f(size);
            }
        }
        recyclerView.j0 = true;
    }

    public final void d(int i, int i2) {
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.f.h();
        for (int i3 = 0; i3 < iH; i3++) {
            RecyclerView.A aI = RecyclerView.I(recyclerView.f.g(i3));
            if (aI != null && !aI.q() && aI.d >= i) {
                aI.m(i2, false);
                recyclerView.f0.f = true;
            }
        }
        ArrayList<RecyclerView.A> arrayList = recyclerView.c.c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView.A a = arrayList.get(i4);
            if (a != null && a.d >= i) {
                a.m(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.i0 = true;
    }

    public final void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.f.h();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iH; i11++) {
            RecyclerView.A aI = RecyclerView.I(recyclerView.f.g(i11));
            if (aI != null && (i9 = aI.d) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    aI.m(i2 - i, false);
                } else {
                    aI.m(i5, false);
                }
                recyclerView.f0.f = true;
            }
        }
        RecyclerView.s sVar = recyclerView.c;
        sVar.getClass();
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        ArrayList<RecyclerView.A> arrayList = sVar.c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.A a = arrayList.get(i12);
            if (a != null && (i8 = a.d) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    a.m(i2 - i, false);
                } else {
                    a.m(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.i0 = true;
    }
}
