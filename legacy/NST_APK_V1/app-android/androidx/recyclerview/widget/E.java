package androidx.recyclerview.widget;

import defpackage.C0321h5;
import defpackage.C0765tk;
import defpackage.Ms;

/* JADX INFO: compiled from: ViewInfoStore.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class E {
    public final Ms<RecyclerView.A, a> a = new Ms<>();
    public final C0765tk<RecyclerView.A> b = new C0765tk<>();

    /* JADX INFO: compiled from: ViewInfoStore.java */
    public static class a {
        public static final C0321h5 d = new C0321h5(20, 1);
        public int a;
        public RecyclerView.j.c b;
        public RecyclerView.j.c c;

        public static a a() {
            a aVar = (a) d.a();
            return aVar == null ? new a() : aVar;
        }
    }

    public final void a(RecyclerView.A a2, RecyclerView.j.c cVar) {
        Ms<RecyclerView.A, a> ms = this.a;
        a orDefault = ms.getOrDefault(a2, null);
        if (orDefault == null) {
            orDefault = a.a();
            ms.put(a2, orDefault);
        }
        orDefault.c = cVar;
        orDefault.a |= 8;
    }

    public final RecyclerView.j.c b(RecyclerView.A a2, int i) {
        a aVarL;
        RecyclerView.j.c cVar;
        Ms<RecyclerView.A, a> ms = this.a;
        int iG = ms.g(a2);
        if (iG >= 0 && (aVarL = ms.l(iG)) != null) {
            int i2 = aVarL.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (i ^ (-1));
                aVarL.a = i3;
                if (i == 4) {
                    cVar = aVarL.b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarL.c;
                }
                if ((i3 & 12) == 0) {
                    ms.k(iG);
                    aVarL.a = 0;
                    aVarL.b = null;
                    aVarL.c = null;
                    a.d.l(aVarL);
                }
                return cVar;
            }
        }
        return null;
    }

    public final void c(RecyclerView.A a2) {
        a orDefault = this.a.getOrDefault(a2, null);
        if (orDefault == null) {
            return;
        }
        orDefault.a &= -2;
    }

    public final void d(RecyclerView.A a2) {
        C0765tk<RecyclerView.A> c0765tk = this.b;
        for (int iG = c0765tk.g() - 1; iG >= 0; iG--) {
            if (a2 == c0765tk.h(iG)) {
                Object[] objArr = c0765tk.d;
                Object obj = objArr[iG];
                Object obj2 = C0765tk.f;
                if (obj == obj2) {
                    break;
                }
                objArr[iG] = obj2;
                c0765tk.b = true;
                break;
            }
        }
        a aVarRemove = this.a.remove(a2);
        if (aVarRemove != null) {
            aVarRemove.a = 0;
            aVarRemove.b = null;
            aVarRemove.c = null;
            a.d.l(aVarRemove);
        }
    }
}
