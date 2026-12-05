package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import defpackage.Fx;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.recyclerview.widget.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChildHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0085b {
    public final InterfaceC0037b a;
    public final a b = new a();
    public final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$a */
    /* JADX INFO: compiled from: ChildHelper.java */
    public static class a {
        public long a = 0;
        public a b;

        public final void a(int i) {
            if (i < 64) {
                this.a &= (1 << i) ^ (-1);
                return;
            }
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(i - 64);
            }
        }

        public final int b(int i) {
            a aVar = this.b;
            if (aVar == null) {
                return i >= 64 ? Long.bitCount(this.a) : Long.bitCount(this.a & ((1 << i) - 1));
            }
            if (i < 64) {
                return Long.bitCount(this.a & ((1 << i) - 1));
            }
            return Long.bitCount(this.a) + aVar.b(i - 64);
        }

        public final void c() {
            if (this.b == null) {
                this.b = new a();
            }
        }

        public final boolean d(int i) {
            if (i < 64) {
                return (this.a & (1 << i)) != 0;
            }
            c();
            return this.b.d(i - 64);
        }

        public final void e(int i, boolean z) {
            if (i >= 64) {
                c();
                this.b.e(i - 64, z);
                return;
            }
            long j = this.a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.a = ((j & (j2 ^ (-1))) << 1) | (j & j2);
            if (z) {
                h(i);
            } else {
                a(i);
            }
            if (z2 || this.b != null) {
                c();
                this.b.e(0, z2);
            }
        }

        public final boolean f(int i) {
            if (i >= 64) {
                c();
                return this.b.f(i - 64);
            }
            long j = 1 << i;
            long j2 = this.a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (j ^ (-1));
            this.a = j3;
            long j4 = j - 1;
            this.a = (j3 & j4) | Long.rotateRight((j4 ^ (-1)) & j3, 1);
            a aVar = this.b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.b.f(0);
            }
            return z;
        }

        public final void g() {
            this.a = 0L;
            a aVar = this.b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public final void h(int i) {
            if (i < 64) {
                this.a |= 1 << i;
            } else {
                c();
                this.b.h(i - 64);
            }
        }

        public final String toString() {
            if (this.b == null) {
                return Long.toBinaryString(this.a);
            }
            return this.b.toString() + "xx" + Long.toBinaryString(this.a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChildHelper.java */
    public interface InterfaceC0037b {
    }

    public C0085b(v vVar) {
        this.a = vVar;
    }

    public final void a(View view, int i, boolean z) {
        InterfaceC0037b interfaceC0037b = this.a;
        int childCount = i < 0 ? ((v) interfaceC0037b).a.getChildCount() : f(i);
        this.b.e(childCount, z);
        if (z) {
            i(view);
        }
        ((v) interfaceC0037b).a.addView(view, childCount);
        RecyclerView.I(view);
    }

    public final void b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        InterfaceC0037b interfaceC0037b = this.a;
        int childCount = i < 0 ? ((v) interfaceC0037b).a.getChildCount() : f(i);
        this.b.e(childCount, z);
        if (z) {
            i(view);
        }
        v vVar = (v) interfaceC0037b;
        vVar.getClass();
        RecyclerView.A aI = RecyclerView.I(view);
        RecyclerView recyclerView = vVar.a;
        if (aI != null) {
            if (!aI.k() && !aI.q()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + aI + recyclerView.y());
            }
            aI.k &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i) {
        RecyclerView.A aI;
        int iF = f(i);
        this.b.f(iF);
        RecyclerView recyclerView = ((v) this.a).a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null && (aI = RecyclerView.I(childAt)) != null) {
            if (aI.k() && !aI.q()) {
                throw new IllegalArgumentException("called detach on an already detached child " + aI + recyclerView.y());
            }
            aI.a(256);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i) {
        return ((v) this.a).a.getChildAt(f(i));
    }

    public final int e() {
        return ((v) this.a).a.getChildCount() - this.c.size();
    }

    public final int f(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = ((v) this.a).a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            a aVar = this.b;
            int iB = i - (i2 - aVar.b(i2));
            if (iB == 0) {
                while (aVar.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    public final View g(int i) {
        return ((v) this.a).a.getChildAt(i);
    }

    public final int h() {
        return ((v) this.a).a.getChildCount();
    }

    public final void i(View view) {
        this.c.add(view);
        v vVar = (v) this.a;
        vVar.getClass();
        RecyclerView.A aI = RecyclerView.I(view);
        if (aI != null) {
            int i = aI.r;
            View view2 = aI.b;
            if (i != -1) {
                aI.q = i;
            } else {
                aI.q = Fx.j(view2);
            }
            RecyclerView recyclerView = vVar.a;
            if (!recyclerView.L()) {
                Fx.L(view2, 4);
            } else {
                aI.r = 4;
                recyclerView.s0.add(aI);
            }
        }
    }

    public final boolean j(View view) {
        return this.c.contains(view);
    }

    public final void k(View view) {
        if (this.c.remove(view)) {
            v vVar = (v) this.a;
            vVar.getClass();
            RecyclerView.A aI = RecyclerView.I(view);
            if (aI != null) {
                int i = aI.q;
                RecyclerView recyclerView = vVar.a;
                if (recyclerView.L()) {
                    aI.r = i;
                    recyclerView.s0.add(aI);
                } else {
                    Fx.L(aI.b, i);
                }
                aI.q = 0;
            }
        }
    }

    public final String toString() {
        return this.b.toString() + ", hidden list:" + this.c.size();
    }
}
