package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class k extends z {
    public static TimeInterpolator s;
    public final ArrayList<RecyclerView.A> h = new ArrayList<>();
    public final ArrayList<RecyclerView.A> i = new ArrayList<>();
    public final ArrayList<b> j = new ArrayList<>();
    public final ArrayList<a> k = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.A>> l = new ArrayList<>();
    public final ArrayList<ArrayList<b>> m = new ArrayList<>();
    public final ArrayList<ArrayList<a>> n = new ArrayList<>();
    public final ArrayList<RecyclerView.A> o = new ArrayList<>();
    public final ArrayList<RecyclerView.A> p = new ArrayList<>();
    public final ArrayList<RecyclerView.A> q = new ArrayList<>();
    public final ArrayList<RecyclerView.A> r = new ArrayList<>();

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    public static class a {
        public RecyclerView.A a;
        public RecyclerView.A b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public a(RecyclerView.A a, RecyclerView.A a2, int i, int i2, int i3, int i4) {
            this.a = a;
            this.b = a2;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
        }

        public final String toString() {
            return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    public static class b {
        public final RecyclerView.A a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public b(RecyclerView.A a, int i, int i2, int i3, int i4) {
            this.a = a;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((RecyclerView.A) arrayList.get(size)).b.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final void d(RecyclerView.A a2) {
        View view = a2.b;
        view.animate().cancel();
        ArrayList<b> arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).a == a2) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(a2);
                arrayList.remove(size);
            }
        }
        j(this.k, a2);
        if (this.h.remove(a2)) {
            view.setAlpha(1.0f);
            c(a2);
        }
        if (this.i.remove(a2)) {
            view.setAlpha(1.0f);
            c(a2);
        }
        ArrayList<ArrayList<a>> arrayList2 = this.n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<a> arrayList3 = arrayList2.get(size2);
            j(arrayList3, a2);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<b>> arrayList4 = this.m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<b> arrayList5 = arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (arrayList5.get(size4).a == a2) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(a2);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.A>> arrayList6 = this.l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.A> arrayList7 = arrayList6.get(size5);
            if (arrayList7.remove(a2)) {
                view.setAlpha(1.0f);
                c(a2);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.q.remove(a2);
        this.o.remove(a2);
        this.r.remove(a2);
        this.p.remove(a2);
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final void e() {
        ArrayList<b> arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = arrayList.get(size);
            View view = bVar.a.b;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(bVar.a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.A> arrayList2 = this.h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.A> arrayList3 = this.i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.A a2 = arrayList3.get(size3);
            a2.b.setAlpha(1.0f);
            c(a2);
            arrayList3.remove(size3);
        }
        ArrayList<a> arrayList4 = this.k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            a aVar = arrayList4.get(size4);
            RecyclerView.A a3 = aVar.a;
            if (a3 != null) {
                k(aVar, a3);
            }
            RecyclerView.A a4 = aVar.b;
            if (a4 != null) {
                k(aVar, a4);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList<ArrayList<b>> arrayList5 = this.m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList<b> arrayList6 = arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    b bVar2 = arrayList6.get(size6);
                    View view2 = bVar2.a.b;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(bVar2.a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.A>> arrayList7 = this.l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.A> arrayList8 = arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.A a5 = arrayList8.get(size8);
                    a5.b.setAlpha(1.0f);
                    c(a5);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList<ArrayList<a>> arrayList9 = this.n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList<a> arrayList10 = arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    a aVar2 = arrayList10.get(size10);
                    RecyclerView.A a6 = aVar2.a;
                    if (a6 != null) {
                        k(aVar2, a6);
                    }
                    RecyclerView.A a7 = aVar2.b;
                    if (a7 != null) {
                        k(aVar2, a7);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList<RecyclerView.j.a> arrayList11 = this.b;
            int size11 = arrayList11.size();
            for (int i = 0; i < size11; i++) {
                arrayList11.get(i).a();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.z
    public final boolean g(RecyclerView.A a2, int i, int i2, int i3, int i4) {
        View view = a2.b;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) a2.b.getTranslationY());
        l(a2);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(a2);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.j.add(new b(a2, translationX, translationY, i3, i4));
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList<RecyclerView.j.a> arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).a();
        }
        arrayList.clear();
    }

    public final void j(ArrayList arrayList, RecyclerView.A a2) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            if (k(aVar, a2) && aVar.a == null && aVar.b == null) {
                arrayList.remove(aVar);
            }
        }
    }

    public final boolean k(a aVar, RecyclerView.A a2) {
        if (aVar.b == a2) {
            aVar.b = null;
        } else {
            if (aVar.a != a2) {
                return false;
            }
            aVar.a = null;
        }
        a2.b.setAlpha(1.0f);
        View view = a2.b;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(a2);
        return true;
    }

    public final void l(RecyclerView.A a2) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        a2.b.animate().setInterpolator(s);
        d(a2);
    }
}
