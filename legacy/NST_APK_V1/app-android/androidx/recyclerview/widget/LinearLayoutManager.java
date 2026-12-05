package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.Fx;
import defpackage.Yt;
import java.util.List;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class LinearLayoutManager extends RecyclerView.m implements RecyclerView.w.b {
    public final a A;
    public final b B;
    public final int C;
    public final int[] D;
    public int p;
    public c q;
    public s r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public d z;

    public static class a {
        public s a;
        public int b;
        public int c;
        public boolean d;
        public boolean e;

        public a() {
            d();
        }

        public final void a() {
            this.c = this.d ? this.a.g() : this.a.k();
        }

        public final void b(int i, View view) {
            if (this.d) {
                this.c = this.a.m() + this.a.b(view);
            } else {
                this.c = this.a.e(view);
            }
            this.b = i;
        }

        public final void c(int i, View view) {
            int iM = this.a.m();
            if (iM >= 0) {
                b(i, view);
                return;
            }
            this.b = i;
            if (!this.d) {
                int iE = this.a.e(view);
                int iK = iE - this.a.k();
                this.c = iE;
                if (iK > 0) {
                    int iG = (this.a.g() - Math.min(0, (this.a.g() - iM) - this.a.b(view))) - (this.a.c(view) + iE);
                    if (iG < 0) {
                        this.c -= Math.min(iK, -iG);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG2 = (this.a.g() - iM) - this.a.b(view);
            this.c = this.a.g() - iG2;
            if (iG2 > 0) {
                int iC = this.c - this.a.c(view);
                int iK2 = this.a.k();
                int iMin = iC - (Math.min(this.a.e(view) - iK2, 0) + iK2);
                if (iMin < 0) {
                    this.c = Math.min(iG2, -iMin) + this.c;
                }
            }
        }

        public final void d() {
            this.b = -1;
            this.c = Graphics3D.COMMAND_END;
            this.d = false;
            this.e = false;
        }

        public final String toString() {
            return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
        }
    }

    public static class b {
        public int a;
        public boolean b;
        public boolean c;
        public boolean d;
    }

    public static class c {
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int j;
        public boolean l;
        public boolean a = true;
        public int h = 0;
        public int i = 0;
        public List<RecyclerView.A> k = null;

        public final void a(View view) {
            int iB;
            int size = this.k.size();
            View view2 = null;
            int i = ReverbSourceControl.DISCONNECT;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.k.get(i2).b;
                RecyclerView.n nVar = (RecyclerView.n) view3.getLayoutParams();
                if (view3 != view && !nVar.a.i() && (iB = (nVar.a.b() - this.d) * this.e) >= 0 && iB < i) {
                    view2 = view3;
                    if (iB == 0) {
                        break;
                    } else {
                        i = iB;
                    }
                }
            }
            if (view2 == null) {
                this.d = -1;
            } else {
                this.d = ((RecyclerView.n) view2.getLayoutParams()).a.b();
            }
        }

        public final View b(RecyclerView.s sVar) {
            List<RecyclerView.A> list = this.k;
            if (list == null) {
                View view = sVar.j(this.d, StopTimeControl.RESET).b;
                this.d += this.e;
                return view;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view2 = this.k.get(i).b;
                RecyclerView.n nVar = (RecyclerView.n) view2.getLayoutParams();
                if (!nVar.a.i() && this.d == nVar.a.b()) {
                    a(view2);
                    return view2;
                }
            }
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();
        public int b;
        public int c;
        public boolean d;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i) {
                return new d[i];
            }
        }

        public d() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d ? 1 : 0);
        }

        public d(Parcel parcel) {
            this.b = parcel.readInt();
            this.c = parcel.readInt();
            this.d = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.b = dVar.b;
            this.c = dVar.c;
            this.d = dVar.d;
        }
    }

    public LinearLayoutManager() {
        this(1);
    }

    public final int A0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        D0();
        s sVar = this.r;
        boolean z = !this.w;
        return y.b(xVar, sVar, G0(z), F0(z), this, this.w, this.u);
    }

    public final int B0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        D0();
        s sVar = this.r;
        boolean z = !this.w;
        return y.c(xVar, sVar, G0(z), F0(z), this, this.w);
    }

    public final int C0(int i) {
        if (i == 1) {
            return (this.p != 1 && P0()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.p != 1 && P0()) ? -1 : 1;
        }
        if (i == 17) {
            if (this.p == 0) {
                return -1;
            }
            return Graphics3D.COMMAND_END;
        }
        if (i == 33) {
            if (this.p == 1) {
                return -1;
            }
            return Graphics3D.COMMAND_END;
        }
        if (i == 66) {
            if (this.p == 0) {
                return 1;
            }
            return Graphics3D.COMMAND_END;
        }
        if (i == 130 && this.p == 1) {
            return 1;
        }
        return Graphics3D.COMMAND_END;
    }

    public final void D0() {
        if (this.q == null) {
            this.q = new c();
        }
    }

    public final int E0(RecyclerView.s sVar, c cVar, RecyclerView.x xVar, boolean z) {
        int i;
        int i2 = cVar.c;
        int i3 = cVar.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                cVar.g = i3 + i2;
            }
            S0(sVar, cVar);
        }
        int i4 = cVar.c + cVar.h;
        while (true) {
            if ((!cVar.l && i4 <= 0) || (i = cVar.d) < 0 || i >= xVar.b()) {
                break;
            }
            b bVar = this.B;
            bVar.a = 0;
            bVar.b = false;
            bVar.c = false;
            bVar.d = false;
            Q0(sVar, xVar, cVar, bVar);
            if (!bVar.b) {
                int i5 = cVar.b;
                int i6 = bVar.a;
                cVar.b = (cVar.f * i6) + i5;
                if (!bVar.c || cVar.k != null || !xVar.g) {
                    cVar.c -= i6;
                    i4 -= i6;
                }
                int i7 = cVar.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    cVar.g = i8;
                    int i9 = cVar.c;
                    if (i9 < 0) {
                        cVar.g = i8 + i9;
                    }
                    S0(sVar, cVar);
                }
                if (z && bVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - cVar.c;
    }

    public final View F0(boolean z) {
        return this.u ? J0(0, v(), z) : J0(v() - 1, -1, z);
    }

    public final View G0(boolean z) {
        return this.u ? J0(v() - 1, -1, z) : J0(0, v(), z);
    }

    public final int H0() {
        View viewJ0 = J0(v() - 1, -1, false);
        if (viewJ0 == null) {
            return -1;
        }
        return RecyclerView.m.E(viewJ0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean I() {
        return true;
    }

    public final View I0(int i, int i2) {
        int i3;
        int i4;
        D0();
        if (i2 <= i && i2 >= i) {
            return u(i);
        }
        if (this.r.e(u(i)) < this.r.k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.p == 0 ? this.c.a(i, i2, i3, i4) : this.d.a(i, i2, i3, i4);
    }

    public final View J0(int i, int i2, boolean z) {
        D0();
        int i3 = z ? 24579 : 320;
        return this.p == 0 ? this.c.a(i, i2, i3, 320) : this.d.a(i, i2, i3, 320);
    }

    public View K0(RecyclerView.s sVar, RecyclerView.x xVar, int i, int i2, int i3) {
        D0();
        int iK = this.r.k();
        int iG = this.r.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iE = RecyclerView.m.E(viewU);
            if (iE >= 0 && iE < i3) {
                if (((RecyclerView.n) viewU.getLayoutParams()).a.i()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.r.e(viewU) < iG && this.r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    public final int L0(int i, RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int iG;
        int iG2 = this.r.g() - i;
        if (iG2 <= 0) {
            return 0;
        }
        int i2 = -V0(-iG2, sVar, xVar);
        int i3 = i + i2;
        if (!z || (iG = this.r.g() - i3) <= 0) {
            return i2;
        }
        this.r.p(iG);
        return iG + i2;
    }

    public final int M0(int i, RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int iK;
        int iK2 = i - this.r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i2 = -V0(iK2, sVar, xVar);
        int i3 = i + i2;
        if (!z || (iK = i3 - this.r.k()) <= 0) {
            return i2;
        }
        this.r.p(-iK);
        return i2 - iK;
    }

    public final View N0() {
        return u(this.u ? 0 : v() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public View O(View view, int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        int iC0;
        View viewI0;
        U0();
        if (v() == 0 || (iC0 = C0(i)) == Integer.MIN_VALUE) {
            return null;
        }
        D0();
        Y0(iC0, (int) (this.r.l() * 0.33333334f), false, xVar);
        c cVar = this.q;
        cVar.g = Graphics3D.COMMAND_END;
        cVar.a = false;
        E0(sVar, cVar, xVar, true);
        if (iC0 == -1) {
            viewI0 = this.u ? I0(v() - 1, -1) : I0(0, v());
        } else {
            viewI0 = this.u ? I0(0, v()) : I0(v() - 1, -1);
        }
        View viewO0 = iC0 == -1 ? O0() : N0();
        if (!viewO0.hasFocusable()) {
            return viewI0;
        }
        if (viewI0 == null) {
            return null;
        }
        return viewO0;
    }

    public final View O0() {
        return u(this.u ? v() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void P(AccessibilityEvent accessibilityEvent) {
        super.P(accessibilityEvent);
        if (v() > 0) {
            View viewJ0 = J0(0, v(), false);
            accessibilityEvent.setFromIndex(viewJ0 == null ? -1 : RecyclerView.m.E(viewJ0));
            accessibilityEvent.setToIndex(H0());
        }
    }

    public final boolean P0() {
        return Fx.k(this.b) == 1;
    }

    public void Q0(RecyclerView.s sVar, RecyclerView.x xVar, c cVar, b bVar) {
        int iB;
        int i;
        int i2;
        int iD;
        View viewB = cVar.b(sVar);
        if (viewB == null) {
            bVar.b = true;
            return;
        }
        RecyclerView.n nVar = (RecyclerView.n) viewB.getLayoutParams();
        if (cVar.k == null) {
            if (this.u == (cVar.f == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (this.u == (cVar.f == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        RecyclerView.n nVar2 = (RecyclerView.n) viewB.getLayoutParams();
        Rect rectJ = this.b.J(viewB);
        int i3 = rectJ.left + rectJ.right;
        int i4 = rectJ.top + rectJ.bottom;
        int iW = RecyclerView.m.w(d(), this.n, this.l, C() + B() + ((ViewGroup.MarginLayoutParams) nVar2).leftMargin + ((ViewGroup.MarginLayoutParams) nVar2).rightMargin + i3, ((ViewGroup.MarginLayoutParams) nVar2).width);
        int iW2 = RecyclerView.m.w(e(), this.o, this.m, A() + D() + ((ViewGroup.MarginLayoutParams) nVar2).topMargin + ((ViewGroup.MarginLayoutParams) nVar2).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) nVar2).height);
        if (r0(viewB, iW, iW2, nVar2)) {
            viewB.measure(iW, iW2);
        }
        bVar.a = this.r.c(viewB);
        if (this.p == 1) {
            if (P0()) {
                iD = this.n - C();
                iB = iD - this.r.d(viewB);
            } else {
                iB = B();
                iD = this.r.d(viewB) + iB;
            }
            if (cVar.f == -1) {
                i = cVar.b;
                i2 = i - bVar.a;
            } else {
                i2 = cVar.b;
                i = bVar.a + i2;
            }
        } else {
            int iD2 = D();
            int iD3 = this.r.d(viewB) + iD2;
            if (cVar.f == -1) {
                int i5 = cVar.b;
                int i6 = i5 - bVar.a;
                iD = i5;
                i = iD3;
                iB = i6;
                i2 = iD2;
            } else {
                int i7 = cVar.b;
                int i8 = bVar.a + i7;
                iB = i7;
                i = iD3;
                i2 = iD2;
                iD = i8;
            }
        }
        RecyclerView.m.K(viewB, iB, i2, iD, i);
        if (nVar.a.i() || nVar.a.l()) {
            bVar.c = true;
        }
        bVar.d = viewB.hasFocusable();
    }

    public final void S0(RecyclerView.s sVar, c cVar) {
        if (!cVar.a || cVar.l) {
            return;
        }
        int i = cVar.g;
        int i2 = cVar.i;
        if (cVar.f == -1) {
            int iV = v();
            if (i < 0) {
                return;
            }
            int iF = (this.r.f() - i) + i2;
            if (this.u) {
                for (int i3 = 0; i3 < iV; i3++) {
                    View viewU = u(i3);
                    if (this.r.e(viewU) < iF || this.r.o(viewU) < iF) {
                        T0(sVar, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iV - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewU2 = u(i5);
                if (this.r.e(viewU2) < iF || this.r.o(viewU2) < iF) {
                    T0(sVar, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iV2 = v();
        if (!this.u) {
            for (int i7 = 0; i7 < iV2; i7++) {
                View viewU3 = u(i7);
                if (this.r.b(viewU3) > i6 || this.r.n(viewU3) > i6) {
                    T0(sVar, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iV2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewU4 = u(i9);
            if (this.r.b(viewU4) > i6 || this.r.n(viewU4) > i6) {
                T0(sVar, i8, i9);
                return;
            }
        }
    }

    public final void T0(RecyclerView.s sVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                f0(i, sVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                f0(i3, sVar);
            }
        }
    }

    public final void U0() {
        if (this.p == 1 || !P0()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    public final int V0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        D0();
        this.q.a = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        Y0(i2, iAbs, true, xVar);
        c cVar = this.q;
        int iE0 = E0(sVar, cVar, xVar, false) + cVar.g;
        if (iE0 < 0) {
            return 0;
        }
        if (iAbs > iE0) {
            i = i2 * iE0;
        }
        this.r.p(-i);
        this.q.j = i;
        return i;
    }

    public final void W0(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(Yt.c(i, "invalid orientation:"));
        }
        c(null);
        if (i != this.p || this.r == null) {
            s sVarA = s.a(this, i);
            this.r = sVarA;
            this.A.a = sVarA;
            this.p = i;
            i0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019f  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01da  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:116:0x0204  */
    /* JADX WARN: Code duplicated, block: B:118:0x0208  */
    /* JADX WARN: Code duplicated, block: B:119:0x021e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0233  */
    /* JADX WARN: Code duplicated, block: B:123:0x023e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0264  */
    /* JADX WARN: Code duplicated, block: B:132:0x026b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0274  */
    /* JADX WARN: Code duplicated, block: B:136:0x027b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0281  */
    /* JADX WARN: Code duplicated, block: B:91:0x0188  */
    /* JADX WARN: Code duplicated, block: B:93:0x018c  */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void X(RecyclerView.s sVar, RecyclerView.x xVar) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        View viewK0;
        int iK;
        RecyclerView.n nVar;
        int i;
        int i2;
        int i3;
        List<RecyclerView.A> list;
        int i4;
        int i5;
        int iL0;
        int i6;
        View viewQ;
        int iE;
        int iG;
        int i7;
        int i8 = -1;
        if (!(this.z == null && this.x == -1) && xVar.b() == 0) {
            c0(sVar);
            return;
        }
        d dVar = this.z;
        if (dVar != null && (i7 = dVar.b) >= 0) {
            this.x = i7;
        }
        D0();
        this.q.a = false;
        U0();
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.a.j(focusedChild)) {
            focusedChild = null;
        }
        a aVar = this.A;
        if (!aVar.e || this.x != -1 || this.z != null) {
            aVar.d();
            aVar.d = this.u ^ this.v;
            if (xVar.g || (i = this.x) == -1) {
                if (v() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.a.j(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        nVar = (RecyclerView.n) focusedChild2.getLayoutParams();
                        if (nVar.a.i() && nVar.a.b() >= 0 && nVar.a.b() < xVar.b()) {
                            aVar.c(RecyclerView.m.E(focusedChild2), focusedChild2);
                        } else if (this.s == this.v) {
                            if (aVar.d) {
                                if (this.u) {
                                    viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                                } else {
                                    viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                                }
                            } else if (this.u) {
                                viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                            } else {
                                viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                            }
                            if (viewK0 != null) {
                                aVar.b(RecyclerView.m.E(viewK0), viewK0);
                                if (!xVar.g && w0() && (this.r.e(viewK0) >= this.r.g() || this.r.b(viewK0) < this.r.k())) {
                                    if (aVar.d) {
                                        iK = this.r.g();
                                    } else {
                                        iK = this.r.k();
                                    }
                                    aVar.c = iK;
                                }
                            } else {
                                aVar.a();
                                if (this.v) {
                                    iB = xVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                aVar.b = iB;
                            }
                        } else {
                            aVar.a();
                            if (this.v) {
                                iB = xVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            aVar.b = iB;
                        }
                    } else if (this.s == this.v) {
                        if (aVar.d) {
                            if (this.u) {
                                viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                            } else {
                                viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                            }
                        } else if (this.u) {
                            viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                        } else {
                            viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                        }
                        if (viewK0 != null) {
                            aVar.b(RecyclerView.m.E(viewK0), viewK0);
                            if (!xVar.g) {
                                if (aVar.d) {
                                    iK = this.r.g();
                                } else {
                                    iK = this.r.k();
                                }
                                aVar.c = iK;
                            }
                        } else {
                            aVar.a();
                            if (this.v) {
                                iB = xVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            aVar.b = iB;
                        }
                    } else {
                        aVar.a();
                        if (this.v) {
                            iB = xVar.b() - 1;
                        } else {
                            iB = 0;
                        }
                        aVar.b = iB;
                    }
                } else {
                    aVar.a();
                    if (this.v) {
                        iB = xVar.b() - 1;
                    } else {
                        iB = 0;
                    }
                    aVar.b = iB;
                }
            } else if (i < 0 || i >= xVar.b()) {
                this.x = -1;
                this.y = Graphics3D.COMMAND_END;
                if (v() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        nVar = (RecyclerView.n) focusedChild2.getLayoutParams();
                        if (nVar.a.i()) {
                            if (this.s == this.v) {
                                if (aVar.d) {
                                    if (this.u) {
                                        viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                                    } else {
                                        viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                                    }
                                } else if (this.u) {
                                    viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                                } else {
                                    viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                                }
                                if (viewK0 != null) {
                                    aVar.b(RecyclerView.m.E(viewK0), viewK0);
                                    if (!xVar.g) {
                                        if (aVar.d) {
                                            iK = this.r.g();
                                        } else {
                                            iK = this.r.k();
                                        }
                                        aVar.c = iK;
                                    }
                                } else {
                                    aVar.a();
                                    if (this.v) {
                                        iB = xVar.b() - 1;
                                    } else {
                                        iB = 0;
                                    }
                                    aVar.b = iB;
                                }
                            } else {
                                aVar.a();
                                if (this.v) {
                                    iB = xVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                aVar.b = iB;
                            }
                        } else if (this.s == this.v) {
                            if (aVar.d) {
                                if (this.u) {
                                    viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                                } else {
                                    viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                                }
                            } else if (this.u) {
                                viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                            } else {
                                viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                            }
                            if (viewK0 != null) {
                                aVar.b(RecyclerView.m.E(viewK0), viewK0);
                                if (!xVar.g) {
                                    if (aVar.d) {
                                        iK = this.r.g();
                                    } else {
                                        iK = this.r.k();
                                    }
                                    aVar.c = iK;
                                }
                            } else {
                                aVar.a();
                                if (this.v) {
                                    iB = xVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                aVar.b = iB;
                            }
                        } else {
                            aVar.a();
                            if (this.v) {
                                iB = xVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            aVar.b = iB;
                        }
                    } else if (this.s == this.v) {
                        if (aVar.d) {
                            if (this.u) {
                                viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                            } else {
                                viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                            }
                        } else if (this.u) {
                            viewK0 = K0(sVar, xVar, v() - 1, -1, xVar.b());
                        } else {
                            viewK0 = K0(sVar, xVar, 0, v(), xVar.b());
                        }
                        if (viewK0 != null) {
                            aVar.b(RecyclerView.m.E(viewK0), viewK0);
                            if (!xVar.g) {
                                if (aVar.d) {
                                    iK = this.r.g();
                                } else {
                                    iK = this.r.k();
                                }
                                aVar.c = iK;
                            }
                        } else {
                            aVar.a();
                            if (this.v) {
                                iB = xVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            aVar.b = iB;
                        }
                    } else {
                        aVar.a();
                        if (this.v) {
                            iB = xVar.b() - 1;
                        } else {
                            iB = 0;
                        }
                        aVar.b = iB;
                    }
                } else {
                    aVar.a();
                    if (this.v) {
                        iB = xVar.b() - 1;
                    } else {
                        iB = 0;
                    }
                    aVar.b = iB;
                }
            } else {
                int i9 = this.x;
                aVar.b = i9;
                d dVar2 = this.z;
                if (dVar2 != null && dVar2.b >= 0) {
                    boolean z = dVar2.d;
                    aVar.d = z;
                    if (z) {
                        aVar.c = this.r.g() - this.z.c;
                    } else {
                        aVar.c = this.r.k() + this.z.c;
                    }
                } else if (this.y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i9);
                    if (viewQ2 == null) {
                        if (v() > 0) {
                            aVar.d = (this.x < RecyclerView.m.E(u(0))) == this.u;
                        }
                        aVar.a();
                    } else if (this.r.c(viewQ2) > this.r.l()) {
                        aVar.a();
                    } else if (this.r.e(viewQ2) - this.r.k() < 0) {
                        aVar.c = this.r.k();
                        aVar.d = false;
                    } else if (this.r.g() - this.r.b(viewQ2) < 0) {
                        aVar.c = this.r.g();
                        aVar.d = true;
                    } else {
                        aVar.c = aVar.d ? this.r.m() + this.r.b(viewQ2) : this.r.e(viewQ2);
                    }
                } else {
                    boolean z2 = this.u;
                    aVar.d = z2;
                    if (z2) {
                        aVar.c = this.r.g() - this.y;
                    } else {
                        aVar.c = this.r.k() + this.y;
                    }
                }
            }
            aVar.e = true;
        } else if (focusedChild != null && (this.r.e(focusedChild) >= this.r.g() || this.r.b(focusedChild) <= this.r.k())) {
            aVar.c(RecyclerView.m.E(focusedChild), focusedChild);
        }
        c cVar = this.q;
        cVar.f = cVar.j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        x0(xVar, iArr);
        int iK2 = this.r.k() + Math.max(0, iArr[0]);
        int iH = this.r.h() + Math.max(0, iArr[1]);
        if (xVar.g && (i6 = this.x) != -1 && this.y != Integer.MIN_VALUE && (viewQ = q(i6)) != null) {
            if (this.u) {
                iG = this.r.g() - this.r.b(viewQ);
                iE = this.y;
            } else {
                iE = this.r.e(viewQ) - this.r.k();
                iG = this.y;
            }
            int i10 = iG - iE;
            if (i10 > 0) {
                iK2 += i10;
            } else {
                iH -= i10;
            }
        }
        if (!aVar.d ? !this.u : this.u) {
            i8 = 1;
        }
        R0(sVar, xVar, aVar, i8);
        p(sVar);
        this.q.l = this.r.i() == 0 && this.r.f() == 0;
        this.q.getClass();
        this.q.i = 0;
        if (aVar.d) {
            a1(aVar.b, aVar.c);
            c cVar2 = this.q;
            cVar2.h = iK2;
            E0(sVar, cVar2, xVar, false);
            c cVar3 = this.q;
            i3 = cVar3.b;
            int i11 = cVar3.d;
            int i12 = cVar3.c;
            if (i12 > 0) {
                iH += i12;
            }
            Z0(aVar.b, aVar.c);
            c cVar4 = this.q;
            cVar4.h = iH;
            cVar4.d += cVar4.e;
            E0(sVar, cVar4, xVar, false);
            c cVar5 = this.q;
            i2 = cVar5.b;
            int i13 = cVar5.c;
            if (i13 > 0) {
                a1(i11, i3);
                c cVar6 = this.q;
                cVar6.h = i13;
                E0(sVar, cVar6, xVar, false);
                i3 = this.q.b;
            }
        } else {
            Z0(aVar.b, aVar.c);
            c cVar7 = this.q;
            cVar7.h = iH;
            E0(sVar, cVar7, xVar, false);
            c cVar8 = this.q;
            i2 = cVar8.b;
            int i14 = cVar8.d;
            int i15 = cVar8.c;
            if (i15 > 0) {
                iK2 += i15;
            }
            a1(aVar.b, aVar.c);
            c cVar9 = this.q;
            cVar9.h = iK2;
            cVar9.d += cVar9.e;
            E0(sVar, cVar9, xVar, false);
            c cVar10 = this.q;
            i3 = cVar10.b;
            int i16 = cVar10.c;
            if (i16 > 0) {
                Z0(i14, i2);
                c cVar11 = this.q;
                cVar11.h = i16;
                E0(sVar, cVar11, xVar, false);
                i2 = this.q.b;
            }
        }
        if (v() > 0) {
            if (this.u ^ this.v) {
                int iL1 = L0(i2, sVar, xVar, true);
                i4 = i3 + iL1;
                i5 = i2 + iL1;
                iL0 = M0(i4, sVar, xVar, false);
            } else {
                int iM0 = M0(i3, sVar, xVar, true);
                i4 = i3 + iM0;
                i5 = i2 + iM0;
                iL0 = L0(i5, sVar, xVar, false);
            }
            i3 = i4 + iL0;
            i2 = i5 + iL0;
        }
        if (xVar.k && v() != 0 && !xVar.g && w0()) {
            List<RecyclerView.A> list2 = sVar.d;
            int size = list2.size();
            int iE2 = RecyclerView.m.E(u(0));
            int iC = 0;
            int iC2 = 0;
            for (int i17 = 0; i17 < size; i17++) {
                RecyclerView.A a2 = list2.get(i17);
                if (!a2.i()) {
                    boolean z3 = a2.b() < iE2;
                    boolean z4 = this.u;
                    View view = a2.b;
                    if (z3 != z4) {
                        iC += this.r.c(view);
                    } else {
                        iC2 += this.r.c(view);
                    }
                }
            }
            this.q.k = list2;
            if (iC > 0) {
                a1(RecyclerView.m.E(O0()), i3);
                c cVar12 = this.q;
                cVar12.h = iC;
                cVar12.c = 0;
                cVar12.a(null);
                E0(sVar, this.q, xVar, false);
            }
            if (iC2 > 0) {
                Z0(RecyclerView.m.E(N0()), i2);
                c cVar13 = this.q;
                cVar13.h = iC2;
                cVar13.c = 0;
                list = null;
                cVar13.a(null);
                E0(sVar, this.q, xVar, false);
            } else {
                list = null;
            }
            this.q.k = list;
        }
        if (xVar.g) {
            aVar.d();
        } else {
            s sVar2 = this.r;
            sVar2.b = sVar2.l();
        }
        this.s = this.v;
    }

    public void X0(boolean z) {
        c(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        i0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void Y(RecyclerView.x xVar) {
        this.z = null;
        this.x = -1;
        this.y = Graphics3D.COMMAND_END;
        this.A.d();
    }

    public final void Y0(int i, int i2, boolean z, RecyclerView.x xVar) {
        int iK;
        this.q.l = this.r.i() == 0 && this.r.f() == 0;
        this.q.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        x0(xVar, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        c cVar = this.q;
        int i3 = z2 ? iMax2 : iMax;
        cVar.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        cVar.i = iMax;
        if (z2) {
            cVar.h = this.r.h() + i3;
            View viewN0 = N0();
            c cVar2 = this.q;
            cVar2.e = this.u ? -1 : 1;
            int iE = RecyclerView.m.E(viewN0);
            c cVar3 = this.q;
            cVar2.d = iE + cVar3.e;
            cVar3.b = this.r.b(viewN0);
            iK = this.r.b(viewN0) - this.r.g();
        } else {
            View viewO0 = O0();
            c cVar4 = this.q;
            cVar4.h = this.r.k() + cVar4.h;
            c cVar5 = this.q;
            cVar5.e = this.u ? 1 : -1;
            int iE2 = RecyclerView.m.E(viewO0);
            c cVar6 = this.q;
            cVar5.d = iE2 + cVar6.e;
            cVar6.b = this.r.e(viewO0);
            iK = (-this.r.e(viewO0)) + this.r.k();
        }
        c cVar7 = this.q;
        cVar7.c = i2;
        if (z) {
            cVar7.c = i2 - iK;
        }
        cVar7.g = iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Z(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.z = (d) parcelable;
            i0();
        }
    }

    public final void Z0(int i, int i2) {
        this.q.c = this.r.g() - i2;
        c cVar = this.q;
        cVar.e = this.u ? -1 : 1;
        cVar.d = i;
        cVar.f = 1;
        cVar.b = i2;
        cVar.g = Graphics3D.COMMAND_END;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public final PointF a(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < RecyclerView.m.E(u(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final Parcelable a0() {
        d dVar = this.z;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (v() > 0) {
            D0();
            boolean z = this.s ^ this.u;
            dVar2.d = z;
            if (z) {
                View viewN0 = N0();
                dVar2.c = this.r.g() - this.r.b(viewN0);
                dVar2.b = RecyclerView.m.E(viewN0);
            } else {
                View viewO0 = O0();
                dVar2.b = RecyclerView.m.E(viewO0);
                dVar2.c = this.r.e(viewO0) - this.r.k();
            }
        } else {
            dVar2.b = -1;
        }
        return dVar2;
    }

    public final void a1(int i, int i2) {
        this.q.c = i2 - this.r.k();
        c cVar = this.q;
        cVar.d = i;
        cVar.e = this.u ? 1 : -1;
        cVar.f = -1;
        cVar.b = i2;
        cVar.g = Graphics3D.COMMAND_END;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void c(String str) {
        if (this.z == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean d() {
        return this.p == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean e() {
        return this.p == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void h(int i, int i2, RecyclerView.x xVar, RecyclerView.m.c cVar) {
        if (this.p != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        D0();
        Y0(i > 0 ? 1 : -1, Math.abs(i), true, xVar);
        y0(xVar, this.q, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void i(int i, RecyclerView.m.c cVar) {
        boolean z;
        int i2;
        d dVar = this.z;
        if (dVar == null || (i2 = dVar.b) < 0) {
            U0();
            z = this.u;
            i2 = this.x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = dVar.d;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            ((m.b) cVar).a(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int j(RecyclerView.x xVar) {
        return z0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int j0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.p == 1) {
            return 0;
        }
        return V0(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int k(RecyclerView.x xVar) {
        return A0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void k0(int i) {
        this.x = i;
        this.y = Graphics3D.COMMAND_END;
        d dVar = this.z;
        if (dVar != null) {
            dVar.b = -1;
        }
        i0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int l(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int l0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.p == 0) {
            return 0;
        }
        return V0(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int m(RecyclerView.x xVar) {
        return z0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int n(RecyclerView.x xVar) {
        return A0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int o(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final View q(int i) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iE = i - RecyclerView.m.E(u(0));
        if (iE >= 0 && iE < iV) {
            View viewU = u(iE);
            if (RecyclerView.m.E(viewU) == i) {
                return viewU;
            }
        }
        return super.q(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.n r() {
        return new RecyclerView.n(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean s0() {
        if (this.m == 1073741824 || this.l == 1073741824) {
            return false;
        }
        int iV = v();
        for (int i = 0; i < iV; i++) {
            ViewGroup.LayoutParams layoutParams = u(i).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void u0(RecyclerView recyclerView, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.a = i;
        v0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean w0() {
        return this.z == null && this.s == this.v;
    }

    public void x0(RecyclerView.x xVar, int[] iArr) {
        int i;
        int iL = xVar.a != -1 ? this.r.l() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i;
    }

    public void y0(RecyclerView.x xVar, c cVar, RecyclerView.m.c cVar2) {
        int i = cVar.d;
        if (i < 0 || i >= xVar.b()) {
            return;
        }
        ((m.b) cVar2).a(i, Math.max(0, cVar.g));
    }

    public final int z0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        D0();
        s sVar = this.r;
        boolean z = !this.w;
        return y.a(xVar, sVar, G0(z), F0(z), this, this.w);
    }

    public LinearLayoutManager(int i) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Graphics3D.COMMAND_END;
        this.z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        W0(i);
        c(null);
        if (this.t) {
            this.t = false;
            i0();
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Graphics3D.COMMAND_END;
        this.z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        RecyclerView.m.d dVarF = RecyclerView.m.F(context, attributeSet, i, i2);
        W0(dVarF.a);
        boolean z = dVarF.c;
        c(null);
        if (z != this.t) {
            this.t = z;
            i0();
        }
        X0(dVarF.d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void N(RecyclerView recyclerView) {
    }

    public void R0(RecyclerView.s sVar, RecyclerView.x xVar, a aVar, int i) {
    }
}
