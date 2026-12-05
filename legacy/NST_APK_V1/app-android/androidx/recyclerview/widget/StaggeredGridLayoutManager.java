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
import defpackage.C0494m0;
import defpackage.Fx;
import defpackage.V0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class StaggeredGridLayoutManager extends RecyclerView.m implements RecyclerView.w.b {
    public final d B;
    public final int C;
    public boolean D;
    public boolean E;
    public e F;
    public final Rect G;
    public final b H;
    public final boolean I;
    public int[] J;
    public final a K;
    public final int p;
    public final f[] q;
    public final s r;
    public final s s;
    public final int t;
    public int u;
    public final n v;
    public boolean w;
    public final BitSet y;
    public boolean x = false;
    public int z = -1;
    public int A = Graphics3D.COMMAND_END;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StaggeredGridLayoutManager.this.y0();
        }
    }

    public class b {
        public int a;
        public int b;
        public boolean c;
        public boolean d;
        public boolean e;
        public int[] f;

        public b() {
            a();
        }

        public final void a() {
            this.a = -1;
            this.b = Graphics3D.COMMAND_END;
            this.c = false;
            this.d = false;
            this.e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    public static class c extends RecyclerView.n {
        public f e;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(int i, int i2) {
            super(i, i2);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();
        public int b;
        public int c;
        public int d;
        public int[] e;
        public int f;
        public int[] g;
        public List<d.a> h;
        public boolean i;
        public boolean j;
        public boolean k;

        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i) {
                return new e[i];
            }
        }

        public e() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            if (this.d > 0) {
                parcel.writeIntArray(this.e);
            }
            parcel.writeInt(this.f);
            if (this.f > 0) {
                parcel.writeIntArray(this.g);
            }
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeInt(this.k ? 1 : 0);
            parcel.writeList(this.h);
        }

        public e(Parcel parcel) {
            this.b = parcel.readInt();
            this.c = parcel.readInt();
            int i = parcel.readInt();
            this.d = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.e = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.f = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.g = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.i = parcel.readInt() == 1;
            this.j = parcel.readInt() == 1;
            this.k = parcel.readInt() == 1;
            this.h = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.d = eVar.d;
            this.b = eVar.b;
            this.c = eVar.c;
            this.e = eVar.e;
            this.f = eVar.f;
            this.g = eVar.g;
            this.i = eVar.i;
            this.j = eVar.j;
            this.k = eVar.k;
            this.h = eVar.h;
        }
    }

    public class f {
        public final ArrayList<View> a = new ArrayList<>();
        public int b = Graphics3D.COMMAND_END;
        public int c = Graphics3D.COMMAND_END;
        public int d = 0;
        public final int e;

        public f(int i) {
            this.e = i;
        }

        public final void a() {
            View view = (View) V0.n(this.a, 1);
            c cVar = (c) view.getLayoutParams();
            this.c = StaggeredGridLayoutManager.this.r.b(view);
            cVar.getClass();
        }

        public final void b() {
            this.a.clear();
            this.b = Graphics3D.COMMAND_END;
            this.c = Graphics3D.COMMAND_END;
            this.d = 0;
        }

        public final int c() {
            boolean z = StaggeredGridLayoutManager.this.w;
            ArrayList<View> arrayList = this.a;
            return z ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
        }

        public final int d() {
            boolean z = StaggeredGridLayoutManager.this.w;
            ArrayList<View> arrayList = this.a;
            return z ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
        }

        public final int e(int i, int i2) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            int iK = staggeredGridLayoutManager.r.k();
            int iG = staggeredGridLayoutManager.r.g();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.a.get(i);
                int iE = staggeredGridLayoutManager.r.e(view);
                int iB = staggeredGridLayoutManager.r.b(view);
                boolean z = iE <= iG;
                boolean z2 = iB >= iK;
                if (z && z2 && (iE < iK || iB > iG)) {
                    return RecyclerView.m.E(view);
                }
                i += i3;
            }
            return -1;
        }

        public final int f(int i) {
            int i2 = this.c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            a();
            return this.c;
        }

        public final View g(int i, int i2) {
            ArrayList<View> arrayList = this.a;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            View view = null;
            if (i2 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = arrayList.get(size);
                    if ((staggeredGridLayoutManager.w && RecyclerView.m.E(view2) >= i) || ((!staggeredGridLayoutManager.w && RecyclerView.m.E(view2) <= i) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = arrayList.get(i3);
                    if ((staggeredGridLayoutManager.w && RecyclerView.m.E(view3) <= i) || ((!staggeredGridLayoutManager.w && RecyclerView.m.E(view3) >= i) || !view3.hasFocusable())) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        public final int h(int i) {
            int i2 = this.b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            View view = this.a.get(0);
            c cVar = (c) view.getLayoutParams();
            this.b = StaggeredGridLayoutManager.this.r.e(view);
            cVar.getClass();
            return this.b;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        d dVar = new d();
        this.B = dVar;
        this.C = 2;
        this.G = new Rect();
        this.H = new b();
        this.I = true;
        this.K = new a();
        RecyclerView.m.d dVarF = RecyclerView.m.F(context, attributeSet, i, i2);
        int i3 = dVarF.a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i3 != this.t) {
            this.t = i3;
            s sVar = this.r;
            this.r = this.s;
            this.s = sVar;
            i0();
        }
        int i4 = dVarF.b;
        c(null);
        if (i4 != this.p) {
            int[] iArr = dVar.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            dVar.b = null;
            i0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new f[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new f(i5);
            }
            i0();
        }
        boolean z = dVarF.c;
        c(null);
        e eVar = this.F;
        if (eVar != null && eVar.i != z) {
            eVar.i = z;
        }
        this.w = z;
        i0();
        this.v = new n();
        this.r = s.a(this, this.t);
        this.s = s.a(this, 1 - this.t);
    }

    public static int a1(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    public final int A0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        s sVar = this.r;
        boolean z = this.I;
        return y.b(xVar, sVar, E0(!z), D0(!z), this, this.I, this.x);
    }

    public final int B0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        s sVar = this.r;
        boolean z = this.I;
        return y.c(xVar, sVar, E0(!z), D0(!z), this, this.I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int C0(RecyclerView.s sVar, n nVar, RecyclerView.x xVar) {
        f fVar;
        ?? r6;
        int i;
        int iH;
        int iC;
        int iK;
        int iC2;
        int i2;
        int i3;
        int i4;
        int i5 = 1;
        this.y.set(0, this.p, true);
        n nVar2 = this.v;
        int i6 = nVar2.i ? nVar.e == 1 ? ReverbSourceControl.DISCONNECT : Graphics3D.COMMAND_END : nVar.e == 1 ? nVar.g + nVar.b : nVar.f - nVar.b;
        int i7 = nVar.e;
        for (int i8 = 0; i8 < this.p; i8++) {
            if (!this.q[i8].a.isEmpty()) {
                Z0(this.q[i8], i7, i6);
            }
        }
        int iG = this.x ? this.r.g() : this.r.k();
        boolean z = false;
        while (true) {
            int i9 = nVar.c;
            if (!(i9 >= 0 && i9 < xVar.b()) || (!nVar2.i && this.y.isEmpty())) {
                break;
            }
            View view = sVar.j(nVar.c, StopTimeControl.RESET).b;
            nVar.c += nVar.d;
            c cVar = (c) view.getLayoutParams();
            int iB = cVar.a.b();
            d dVar = this.B;
            int[] iArr = dVar.a;
            int i10 = (iArr == null || iB >= iArr.length) ? -1 : iArr[iB];
            if (i10 == -1) {
                if (Q0(nVar.e)) {
                    i3 = this.p - i5;
                    i2 = -1;
                    i4 = -1;
                } else {
                    i2 = this.p;
                    i3 = 0;
                    i4 = 1;
                }
                f fVar2 = null;
                if (nVar.e == i5) {
                    int iK2 = this.r.k();
                    int i11 = ReverbSourceControl.DISCONNECT;
                    while (i3 != i2) {
                        f fVar3 = this.q[i3];
                        int iF = fVar3.f(iK2);
                        if (iF < i11) {
                            i11 = iF;
                            fVar2 = fVar3;
                        }
                        i3 += i4;
                    }
                } else {
                    int iG2 = this.r.g();
                    int i12 = Graphics3D.COMMAND_END;
                    while (i3 != i2) {
                        f fVar4 = this.q[i3];
                        int iH2 = fVar4.h(iG2);
                        if (iH2 > i12) {
                            fVar2 = fVar4;
                            i12 = iH2;
                        }
                        i3 += i4;
                    }
                }
                fVar = fVar2;
                dVar.a(iB);
                dVar.a[iB] = fVar.e;
            } else {
                fVar = this.q[i10];
            }
            cVar.e = fVar;
            if (nVar.e == 1) {
                r6 = 0;
                b(view, -1, false);
            } else {
                r6 = 0;
                b(view, 0, false);
            }
            if (this.t == 1) {
                i = 1;
                O0(view, RecyclerView.m.w(r6, this.u, this.l, r6, ((ViewGroup.MarginLayoutParams) cVar).width), RecyclerView.m.w(true, this.o, this.m, A() + D(), ((ViewGroup.MarginLayoutParams) cVar).height));
            } else {
                i = 1;
                O0(view, RecyclerView.m.w(true, this.n, this.l, C() + B(), ((ViewGroup.MarginLayoutParams) cVar).width), RecyclerView.m.w(false, this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) cVar).height));
            }
            if (nVar.e == i) {
                iC = fVar.f(iG);
                iH = this.r.c(view) + iC;
            } else {
                iH = fVar.h(iG);
                iC = iH - this.r.c(view);
            }
            if (nVar.e == 1) {
                f fVar5 = cVar.e;
                fVar5.getClass();
                c cVar2 = (c) view.getLayoutParams();
                cVar2.e = fVar5;
                ArrayList<View> arrayList = fVar5.a;
                arrayList.add(view);
                fVar5.c = Graphics3D.COMMAND_END;
                if (arrayList.size() == 1) {
                    fVar5.b = Graphics3D.COMMAND_END;
                }
                if (cVar2.a.i() || cVar2.a.l()) {
                    fVar5.d = StaggeredGridLayoutManager.this.r.c(view) + fVar5.d;
                }
            } else {
                f fVar6 = cVar.e;
                fVar6.getClass();
                c cVar3 = (c) view.getLayoutParams();
                cVar3.e = fVar6;
                ArrayList<View> arrayList2 = fVar6.a;
                arrayList2.add(0, view);
                fVar6.b = Graphics3D.COMMAND_END;
                if (arrayList2.size() == 1) {
                    fVar6.c = Graphics3D.COMMAND_END;
                }
                if (cVar3.a.i() || cVar3.a.l()) {
                    fVar6.d = StaggeredGridLayoutManager.this.r.c(view) + fVar6.d;
                }
            }
            if (N0() && this.t == 1) {
                iC2 = this.s.g() - (((this.p - 1) - fVar.e) * this.u);
                iK = iC2 - this.s.c(view);
            } else {
                iK = this.s.k() + (fVar.e * this.u);
                iC2 = this.s.c(view) + iK;
            }
            if (this.t == 1) {
                RecyclerView.m.K(view, iK, iC, iC2, iH);
            } else {
                RecyclerView.m.K(view, iC, iK, iH, iC2);
            }
            Z0(fVar, nVar2.e, i6);
            S0(sVar, nVar2);
            if (nVar2.h && view.hasFocusable()) {
                this.y.set(fVar.e, false);
            }
            i5 = 1;
            z = true;
        }
        if (!z) {
            S0(sVar, nVar2);
        }
        int iK3 = nVar2.e == -1 ? this.r.k() - K0(this.r.k()) : J0(this.r.g()) - this.r.g();
        if (iK3 > 0) {
            return Math.min(nVar.b, iK3);
        }
        return 0;
    }

    public final View D0(boolean z) {
        int iK = this.r.k();
        int iG = this.r.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = this.r.e(viewU);
            int iB = this.r.b(viewU);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View E0(boolean z) {
        int iK = this.r.k();
        int iG = this.r.g();
        int iV = v();
        View view = null;
        for (int i = 0; i < iV; i++) {
            View viewU = u(i);
            int iE = this.r.e(viewU);
            if (this.r.b(viewU) > iK && iE < iG) {
                if (iE >= iK || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void F0(RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int iG;
        int iJ0 = J0(Graphics3D.COMMAND_END);
        if (iJ0 != Integer.MIN_VALUE && (iG = this.r.g() - iJ0) > 0) {
            int i = iG - (-W0(-iG, sVar, xVar));
            if (!z || i <= 0) {
                return;
            }
            this.r.p(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int G(RecyclerView.s sVar, RecyclerView.x xVar) {
        return this.t == 0 ? this.p : super.G(sVar, xVar);
    }

    public final void G0(RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int iK;
        int iK0 = K0(ReverbSourceControl.DISCONNECT);
        if (iK0 != Integer.MAX_VALUE && (iK = iK0 - this.r.k()) > 0) {
            int iW0 = iK - W0(iK, sVar, xVar);
            if (!z || iW0 <= 0) {
                return;
            }
            this.r.p(-iW0);
        }
    }

    public final int H0() {
        if (v() == 0) {
            return 0;
        }
        return RecyclerView.m.E(u(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean I() {
        return this.C != 0;
    }

    public final int I0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return RecyclerView.m.E(u(iV - 1));
    }

    public final int J0(int i) {
        int iF = this.q[0].f(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iF2 = this.q[i2].f(i);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    public final int K0(int i) {
        int iH = this.q[0].h(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iH2 = this.q[i2].h(i);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void L(int i) {
        super.L(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            f fVar = this.q[i2];
            int i3 = fVar.b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.b = i3 + i;
            }
            int i4 = fVar.c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void L0(int i, int i2, int i3) {
        int i4;
        int i5;
        d dVar;
        int iI0;
        int iI1 = this.x ? I0() : H0();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            dVar = this.B;
            dVar.b(i5);
            if (i3 != 1) {
                dVar.c(i, i2);
            } else if (i3 != 2) {
                dVar.d(i, i2);
            } else if (i3 == 8) {
                dVar.d(i, 1);
                dVar.c(i2, 1);
            }
            if (i4 <= iI1) {
                return;
            }
            if (this.x) {
                iI0 = H0();
            } else {
                iI0 = I0();
            }
            if (i5 <= iI0) {
                i0();
            }
        }
        i4 = i + i2;
        i5 = i;
        dVar = this.B;
        dVar.b(i5);
        if (i3 != 1) {
            dVar.c(i, i2);
        } else if (i3 != 2) {
            dVar.d(i, i2);
        } else if (i3 == 8) {
            dVar.d(i, 1);
            dVar.c(i2, 1);
        }
        if (i4 <= iI1) {
            return;
        }
        if (this.x) {
            iI0 = H0();
        } else {
            iI0 = I0();
        }
        if (i5 <= iI0) {
            i0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void M(int i) {
        super.M(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            f fVar = this.q[i2];
            int i3 = fVar.b;
            if (i3 != Integer.MIN_VALUE) {
                fVar.b = i3 + i;
            }
            int i4 = fVar.c;
            if (i4 != Integer.MIN_VALUE) {
                fVar.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x002c A[SYNTHETIC] */
    public final View M0() {
        boolean z;
        boolean z2;
        int iV = v();
        int i = iV - 1;
        BitSet bitSet = new BitSet(this.p);
        bitSet.set(0, this.p, true);
        byte b2 = (this.t == 1 && N0()) ? (byte) 1 : (byte) -1;
        if (this.x) {
            iV = -1;
        } else {
            i = 0;
        }
        int i2 = i < iV ? 1 : -1;
        while (i != iV) {
            View viewU = u(i);
            c cVar = (c) viewU.getLayoutParams();
            if (bitSet.get(cVar.e.e)) {
                f fVar = cVar.e;
                if (this.x) {
                    int i3 = fVar.c;
                    if (i3 == Integer.MIN_VALUE) {
                        fVar.a();
                        i3 = fVar.c;
                    }
                    if (i3 < this.r.g()) {
                        ((c) ((View) V0.n(fVar.a, 1)).getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(cVar.e.e);
                } else {
                    int i4 = fVar.b;
                    if (i4 == Integer.MIN_VALUE) {
                        View view = fVar.a.get(0);
                        c cVar2 = (c) view.getLayoutParams();
                        fVar.b = StaggeredGridLayoutManager.this.r.e(view);
                        cVar2.getClass();
                        i4 = fVar.b;
                    }
                    if (i4 > this.r.k()) {
                        ((c) fVar.a.get(0).getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(cVar.e.e);
                }
            }
            i += i2;
            if (i != iV) {
                View viewU2 = u(i);
                if (this.x) {
                    int iB = this.r.b(viewU);
                    int iB2 = this.r.b(viewU2);
                    if (iB < iB2) {
                        return viewU;
                    }
                    if (iB == iB2) {
                        if (cVar.e.e - ((c) viewU2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b2 < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iE = this.r.e(viewU);
                    int iE2 = this.r.e(viewU2);
                    if (iE > iE2) {
                        return viewU;
                    }
                    if (iE == iE2) {
                        if (cVar.e.e - ((c) viewU2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b2 < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void N(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
        recyclerView.requestLayout();
    }

    public final boolean N0() {
        return Fx.k(this.b) == 1;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0058  */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final View O(View view, int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        View viewA;
        int i2;
        if (v() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (viewA = recyclerView.A(view)) == null || this.a.j(viewA)) {
            viewA = null;
        }
        if (viewA == null) {
            return null;
        }
        V0();
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i == 66 ? this.t == 0 : !(i != 130 || this.t != 1)) {
                            i2 = 1;
                        }
                    } else if (this.t == 1) {
                        i2 = -1;
                    }
                    i2 = Graphics3D.COMMAND_END;
                } else if (this.t == 0) {
                    i2 = -1;
                } else {
                    i2 = Graphics3D.COMMAND_END;
                }
            } else if (this.t != 1 && N0()) {
                i2 = -1;
            } else {
                i2 = 1;
            }
        } else if (this.t != 1 && N0()) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewA.getLayoutParams();
        cVar.getClass();
        f fVar = cVar.e;
        int iI0 = i2 == 1 ? I0() : H0();
        Y0(iI0, xVar);
        X0(i2);
        n nVar = this.v;
        nVar.c = nVar.d + iI0;
        nVar.b = (int) (this.r.l() * 0.33333334f);
        nVar.h = true;
        nVar.a = false;
        C0(sVar, nVar, xVar);
        this.D = this.x;
        View viewG = fVar.g(iI0, i2);
        if (viewG != null && viewG != viewA) {
            return viewG;
        }
        if (Q0(i2)) {
            for (int i3 = this.p - 1; i3 >= 0; i3--) {
                View viewG2 = this.q[i3].g(iI0, i2);
                if (viewG2 != null && viewG2 != viewA) {
                    return viewG2;
                }
            }
        } else {
            for (int i4 = 0; i4 < this.p; i4++) {
                View viewG3 = this.q[i4].g(iI0, i2);
                if (viewG3 != null && viewG3 != viewA) {
                    return viewG3;
                }
            }
        }
        boolean z = (this.w ^ true) == (i2 == -1);
        View viewQ = q(z ? fVar.c() : fVar.d());
        if (viewQ != null && viewQ != viewA) {
            return viewQ;
        }
        if (Q0(i2)) {
            for (int i5 = this.p - 1; i5 >= 0; i5--) {
                if (i5 != fVar.e) {
                    View viewQ2 = q(z ? this.q[i5].c() : this.q[i5].d());
                    if (viewQ2 != null && viewQ2 != viewA) {
                        return viewQ2;
                    }
                }
            }
        } else {
            for (int i6 = 0; i6 < this.p; i6++) {
                View viewQ3 = q(z ? this.q[i6].c() : this.q[i6].d());
                if (viewQ3 != null && viewQ3 != viewA) {
                    return viewQ3;
                }
            }
        }
        return null;
    }

    public final void O0(View view, int i, int i2) {
        RecyclerView recyclerView = this.b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.J(view));
        }
        c cVar = (c) view.getLayoutParams();
        int iA1 = a1(i, ((ViewGroup.MarginLayoutParams) cVar).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int iA2 = a1(i2, ((ViewGroup.MarginLayoutParams) cVar).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect.bottom);
        if (r0(view, iA1, iA2, cVar)) {
            view.measure(iA1, iA2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void P(AccessibilityEvent accessibilityEvent) {
        super.P(accessibilityEvent);
        if (v() > 0) {
            View viewE0 = E0(false);
            View viewD0 = D0(false);
            if (viewE0 == null || viewD0 == null) {
                return;
            }
            int iE = RecyclerView.m.E(viewE0);
            int iE2 = RecyclerView.m.E(viewD0);
            if (iE < iE2) {
                accessibilityEvent.setFromIndex(iE);
                accessibilityEvent.setToIndex(iE2);
            } else {
                accessibilityEvent.setFromIndex(iE2);
                accessibilityEvent.setToIndex(iE);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:116:0x01da  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:249:0x0410  */
    /* JADX WARN: Code duplicated, block: B:260:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x01ea A[SYNTHETIC] */
    public final void P0(RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        boolean z2;
        e eVar;
        int iV;
        int i;
        int iE;
        int iE2;
        int iV2;
        int i2;
        e eVar2 = this.F;
        b bVar = this.H;
        if (!(eVar2 == null && this.z == -1) && xVar.b() == 0) {
            c0(sVar);
            bVar.a();
            return;
        }
        boolean z3 = (bVar.e && this.z == -1 && this.F == null) ? false : true;
        d dVar = this.B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
        if (z3) {
            bVar.a();
            e eVar3 = this.F;
            if (eVar3 != null) {
                int i3 = eVar3.d;
                if (i3 > 0) {
                    if (i3 == this.p) {
                        for (int i4 = 0; i4 < this.p; i4++) {
                            this.q[i4].b();
                            e eVar4 = this.F;
                            int iG = eVar4.e[i4];
                            if (iG != Integer.MIN_VALUE) {
                                iG += eVar4.j ? this.r.g() : this.r.k();
                            }
                            f fVar = this.q[i4];
                            fVar.b = iG;
                            fVar.c = iG;
                        }
                    } else {
                        eVar3.e = null;
                        eVar3.d = 0;
                        eVar3.f = 0;
                        eVar3.g = null;
                        eVar3.h = null;
                        eVar3.b = eVar3.c;
                    }
                }
                e eVar5 = this.F;
                this.E = eVar5.k;
                boolean z4 = eVar5.i;
                c(null);
                e eVar6 = this.F;
                if (eVar6 != null && eVar6.i != z4) {
                    eVar6.i = z4;
                }
                this.w = z4;
                i0();
                V0();
                e eVar7 = this.F;
                int i5 = eVar7.b;
                if (i5 != -1) {
                    this.z = i5;
                    bVar.c = eVar7.j;
                } else {
                    bVar.c = this.x;
                }
                if (eVar7.f > 1) {
                    dVar.a = eVar7.g;
                    dVar.b = eVar7.h;
                }
            } else {
                V0();
                bVar.c = this.x;
            }
            if (xVar.g || (i2 = this.z) == -1) {
                if (this.D) {
                    int iB = xVar.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iE2 = 0;
                            break;
                        }
                        iE2 = RecyclerView.m.E(u(iV2));
                        if (iE2 < 0 && iE2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = xVar.b();
                    iV = v();
                    i = 0;
                    while (true) {
                        if (i >= iV) {
                            iE2 = 0;
                            break;
                        }
                        iE = RecyclerView.m.E(u(i));
                        if (iE < 0 && iE < iB2) {
                            iE2 = iE;
                            break;
                        }
                        i++;
                    }
                }
                bVar.a = iE2;
                bVar.b = Graphics3D.COMMAND_END;
            } else if (i2 < 0 || i2 >= xVar.b()) {
                this.z = -1;
                this.A = Graphics3D.COMMAND_END;
                if (this.D) {
                    int iB3 = xVar.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iE2 = 0;
                            break;
                        } else {
                            iE2 = RecyclerView.m.E(u(iV2));
                            if (iE2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = xVar.b();
                    iV = v();
                    i = 0;
                    while (true) {
                        if (i >= iV) {
                            iE2 = 0;
                            break;
                        } else {
                            iE = RecyclerView.m.E(u(i));
                            if (iE < 0) {
                            }
                            i++;
                        }
                    }
                }
                bVar.a = iE2;
                bVar.b = Graphics3D.COMMAND_END;
            } else {
                e eVar8 = this.F;
                if (eVar8 == null || eVar8.b == -1 || eVar8.d < 1) {
                    View viewQ = q(this.z);
                    if (viewQ != null) {
                        bVar.a = this.x ? I0() : H0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (bVar.c) {
                                bVar.b = (this.r.g() - this.A) - this.r.b(viewQ);
                            } else {
                                bVar.b = (this.r.k() + this.A) - this.r.e(viewQ);
                            }
                        } else if (this.r.c(viewQ) > this.r.l()) {
                            bVar.b = bVar.c ? this.r.g() : this.r.k();
                        } else {
                            int iE3 = this.r.e(viewQ) - this.r.k();
                            if (iE3 < 0) {
                                bVar.b = -iE3;
                            } else {
                                int iG2 = this.r.g() - this.r.b(viewQ);
                                if (iG2 < 0) {
                                    bVar.b = iG2;
                                } else {
                                    bVar.b = Graphics3D.COMMAND_END;
                                }
                            }
                        }
                    } else {
                        int i6 = this.z;
                        bVar.a = i6;
                        int i7 = this.A;
                        if (i7 == Integer.MIN_VALUE) {
                            boolean z5 = x0(i6) == 1;
                            bVar.c = z5;
                            bVar.b = z5 ? staggeredGridLayoutManager.r.g() : staggeredGridLayoutManager.r.k();
                        } else if (bVar.c) {
                            bVar.b = staggeredGridLayoutManager.r.g() - i7;
                        } else {
                            bVar.b = staggeredGridLayoutManager.r.k() + i7;
                        }
                        bVar.d = true;
                    }
                } else {
                    bVar.b = Graphics3D.COMMAND_END;
                    bVar.a = this.z;
                }
            }
            bVar.e = true;
        }
        if (this.F == null && this.z == -1 && (bVar.c != this.D || N0() != this.E)) {
            int[] iArr = dVar.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            dVar.b = null;
            bVar.d = true;
        }
        if (v() > 0 && ((eVar = this.F) == null || eVar.d < 1)) {
            if (bVar.d) {
                for (int i8 = 0; i8 < this.p; i8++) {
                    this.q[i8].b();
                    int i9 = bVar.b;
                    if (i9 != Integer.MIN_VALUE) {
                        f fVar2 = this.q[i8];
                        fVar2.b = i9;
                        fVar2.c = i9;
                    }
                }
            } else if (z3 || bVar.f == null) {
                for (int i10 = 0; i10 < this.p; i10++) {
                    f fVar3 = this.q[i10];
                    boolean z6 = this.x;
                    int i11 = bVar.b;
                    int iF = z6 ? fVar3.f(Graphics3D.COMMAND_END) : fVar3.h(Graphics3D.COMMAND_END);
                    fVar3.b();
                    if (iF != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                        if ((!z6 || iF >= staggeredGridLayoutManager2.r.g()) && (z6 || iF <= staggeredGridLayoutManager2.r.k())) {
                            if (i11 != Integer.MIN_VALUE) {
                                iF += i11;
                            }
                            fVar3.c = iF;
                            fVar3.b = iF;
                        }
                    }
                }
                f[] fVarArr = this.q;
                int length = fVarArr.length;
                int[] iArr2 = bVar.f;
                if (iArr2 == null || iArr2.length < length) {
                    bVar.f = new int[staggeredGridLayoutManager.q.length];
                }
                for (int i12 = 0; i12 < length; i12++) {
                    bVar.f[i12] = fVarArr[i12].h(Graphics3D.COMMAND_END);
                }
            } else {
                for (int i13 = 0; i13 < this.p; i13++) {
                    f fVar4 = this.q[i13];
                    fVar4.b();
                    int i14 = bVar.f[i13];
                    fVar4.b = i14;
                    fVar4.c = i14;
                }
            }
        }
        p(sVar);
        n nVar = this.v;
        nVar.a = false;
        int iL = this.s.l();
        this.u = iL / this.p;
        View.MeasureSpec.makeMeasureSpec(iL, this.s.i());
        Y0(bVar.a, xVar);
        if (bVar.c) {
            X0(-1);
            C0(sVar, nVar, xVar);
            X0(1);
            nVar.c = bVar.a + nVar.d;
            C0(sVar, nVar, xVar);
        } else {
            X0(1);
            C0(sVar, nVar, xVar);
            X0(-1);
            nVar.c = bVar.a + nVar.d;
            C0(sVar, nVar, xVar);
        }
        if (this.s.i() != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i15 = 0; i15 < iV3; i15++) {
                View viewU = u(i15);
                float fC = this.s.c(viewU);
                if (fC >= fMax) {
                    ((c) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i16 = this.u;
            int iRound = Math.round(fMax * this.p);
            if (this.s.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.s.l());
            }
            this.u = iRound / this.p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.s.i());
            if (this.u != i16) {
                for (int i17 = 0; i17 < iV3; i17++) {
                    View viewU2 = u(i17);
                    c cVar = (c) viewU2.getLayoutParams();
                    cVar.getClass();
                    if (N0() && this.t == 1) {
                        int i18 = -((this.p - 1) - cVar.e.e);
                        viewU2.offsetLeftAndRight((this.u * i18) - (i18 * i16));
                    } else {
                        int i19 = cVar.e.e;
                        int i20 = this.u * i19;
                        int i21 = i19 * i16;
                        if (this.t == 1) {
                            viewU2.offsetLeftAndRight(i20 - i21);
                        } else {
                            viewU2.offsetTopAndBottom(i20 - i21);
                        }
                    }
                }
            }
        }
        if (v() > 0) {
            if (this.x) {
                F0(sVar, xVar, true);
                G0(sVar, xVar, false);
            } else {
                G0(sVar, xVar, true);
                F0(sVar, xVar, false);
            }
        }
        if (z && !xVar.g && this.C != 0 && v() > 0 && M0() != null) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            z2 = y0();
        }
        if (xVar.g) {
            bVar.a();
        }
        this.D = bVar.c;
        this.E = N0();
        if (z2) {
            bVar.a();
            P0(sVar, xVar, false);
        }
    }

    public final boolean Q0(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == N0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void R(RecyclerView.s sVar, RecyclerView.x xVar, View view, C0494m0 c0494m0) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            Q(view, c0494m0);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.t == 0) {
            f fVar = cVar.e;
            c0494m0.j(C0494m0.c.a(false, fVar == null ? -1 : fVar.e, 1, -1, -1));
        } else {
            f fVar2 = cVar.e;
            c0494m0.j(C0494m0.c.a(false, -1, -1, fVar2 == null ? -1 : fVar2.e, 1));
        }
    }

    public final void R0(int i, RecyclerView.x xVar) {
        int iH0;
        int i2;
        if (i > 0) {
            iH0 = I0();
            i2 = 1;
        } else {
            iH0 = H0();
            i2 = -1;
        }
        n nVar = this.v;
        nVar.a = true;
        Y0(iH0, xVar);
        X0(i2);
        nVar.c = iH0 + nVar.d;
        nVar.b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void S(int i, int i2) {
        L0(i, i2, 1);
    }

    public final void S0(RecyclerView.s sVar, n nVar) {
        int iMin;
        if (!nVar.a || nVar.i) {
            return;
        }
        if (nVar.b == 0) {
            if (nVar.e == -1) {
                T0(nVar.g, sVar);
                return;
            } else {
                U0(nVar.f, sVar);
                return;
            }
        }
        int i = 1;
        if (nVar.e == -1) {
            int i2 = nVar.f;
            int iH = this.q[0].h(i2);
            while (i < this.p) {
                int iH2 = this.q[i].h(i2);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i++;
            }
            int i3 = i2 - iH;
            T0(i3 < 0 ? nVar.g : nVar.g - Math.min(i3, nVar.b), sVar);
            return;
        }
        int i4 = nVar.g;
        int iF = this.q[0].f(i4);
        while (i < this.p) {
            int iF2 = this.q[i].f(i4);
            if (iF2 < iF) {
                iF = iF2;
            }
            i++;
        }
        int i5 = iF - nVar.g;
        if (i5 < 0) {
            iMin = nVar.f;
        } else {
            iMin = Math.min(i5, nVar.b) + nVar.f;
        }
        U0(iMin, sVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void T() {
        d dVar = this.B;
        int[] iArr = dVar.a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        dVar.b = null;
        i0();
    }

    public final void T0(int i, RecyclerView.s sVar) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.r.e(viewU) < i || this.r.o(viewU) < i) {
                return;
            }
            c cVar = (c) viewU.getLayoutParams();
            cVar.getClass();
            if (cVar.e.a.size() == 1) {
                return;
            }
            f fVar = cVar.e;
            ArrayList<View> arrayList = fVar.a;
            int size = arrayList.size();
            View viewRemove = arrayList.remove(size - 1);
            c cVar2 = (c) viewRemove.getLayoutParams();
            cVar2.e = null;
            if (cVar2.a.i() || cVar2.a.l()) {
                fVar.d -= StaggeredGridLayoutManager.this.r.c(viewRemove);
            }
            if (size == 1) {
                fVar.b = Graphics3D.COMMAND_END;
            }
            fVar.c = Graphics3D.COMMAND_END;
            e0(viewU, sVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void U(int i, int i2) {
        L0(i, i2, 8);
    }

    public final void U0(int i, RecyclerView.s sVar) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.r.b(viewU) > i || this.r.n(viewU) > i) {
                return;
            }
            c cVar = (c) viewU.getLayoutParams();
            cVar.getClass();
            if (cVar.e.a.size() == 1) {
                return;
            }
            f fVar = cVar.e;
            ArrayList<View> arrayList = fVar.a;
            View viewRemove = arrayList.remove(0);
            c cVar2 = (c) viewRemove.getLayoutParams();
            cVar2.e = null;
            if (arrayList.size() == 0) {
                fVar.c = Graphics3D.COMMAND_END;
            }
            if (cVar2.a.i() || cVar2.a.l()) {
                fVar.d -= StaggeredGridLayoutManager.this.r.c(viewRemove);
            }
            fVar.b = Graphics3D.COMMAND_END;
            e0(viewU, sVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void V(int i, int i2) {
        L0(i, i2, 2);
    }

    public final void V0() {
        if (this.t == 1 || !N0()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void W(int i, int i2) {
        L0(i, i2, 4);
    }

    public final int W0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        R0(i, xVar);
        n nVar = this.v;
        int iC0 = C0(sVar, nVar, xVar);
        if (nVar.b >= iC0) {
            i = i < 0 ? -iC0 : iC0;
        }
        this.r.p(-i);
        this.D = this.x;
        nVar.b = 0;
        S0(sVar, nVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void X(RecyclerView.s sVar, RecyclerView.x xVar) {
        P0(sVar, xVar, true);
    }

    public final void X0(int i) {
        n nVar = this.v;
        nVar.e = i;
        nVar.d = this.x != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Y(RecyclerView.x xVar) {
        this.z = -1;
        this.A = Graphics3D.COMMAND_END;
        this.F = null;
        this.H.a();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    public final void Y0(int i, RecyclerView.x xVar) {
        int iL;
        int iL2;
        RecyclerView recyclerView;
        int i2;
        n nVar = this.v;
        boolean z = false;
        nVar.b = 0;
        nVar.c = i;
        RecyclerView.w wVar = this.e;
        if ((wVar != null && wVar.e) && (i2 = xVar.a) != -1) {
            if (this.x == (i2 < i)) {
                iL = this.r.l();
            } else {
                iL2 = this.r.l();
                iL = 0;
            }
            recyclerView = this.b;
            if (recyclerView == null && recyclerView.h) {
                nVar.f = this.r.k() - iL2;
                nVar.g = this.r.g() + iL;
            } else {
                nVar.g = this.r.f() + iL;
                nVar.f = -iL2;
            }
            nVar.h = false;
            nVar.a = true;
            if (this.r.i() == 0 && this.r.f() == 0) {
                z = true;
            }
            nVar.i = z;
        }
        iL = 0;
        iL2 = 0;
        recyclerView = this.b;
        if (recyclerView == null) {
            nVar.g = this.r.f() + iL;
            nVar.f = -iL2;
        } else {
            nVar.g = this.r.f() + iL;
            nVar.f = -iL2;
        }
        nVar.h = false;
        nVar.a = true;
        if (this.r.i() == 0) {
            z = true;
        }
        nVar.i = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Z(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.F = (e) parcelable;
            i0();
        }
    }

    public final void Z0(f fVar, int i, int i2) {
        int i3 = fVar.d;
        int i4 = fVar.e;
        if (i != -1) {
            int i5 = fVar.c;
            if (i5 == Integer.MIN_VALUE) {
                fVar.a();
                i5 = fVar.c;
            }
            if (i5 - i3 >= i2) {
                this.y.set(i4, false);
                return;
            }
            return;
        }
        int i6 = fVar.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = fVar.a.get(0);
            c cVar = (c) view.getLayoutParams();
            fVar.b = StaggeredGridLayoutManager.this.r.e(view);
            cVar.getClass();
            i6 = fVar.b;
        }
        if (i6 + i3 <= i2) {
            this.y.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public final PointF a(int i) {
        int iX0 = x0(i);
        PointF pointF = new PointF();
        if (iX0 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = iX0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iX0;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final Parcelable a0() {
        int iH;
        int iK;
        int[] iArr;
        e eVar = this.F;
        if (eVar != null) {
            return new e(eVar);
        }
        e eVar2 = new e();
        eVar2.i = this.w;
        eVar2.j = this.D;
        eVar2.k = this.E;
        d dVar = this.B;
        if (dVar == null || (iArr = dVar.a) == null) {
            eVar2.f = 0;
        } else {
            eVar2.g = iArr;
            eVar2.f = iArr.length;
            eVar2.h = dVar.b;
        }
        if (v() > 0) {
            eVar2.b = this.D ? I0() : H0();
            View viewD0 = this.x ? D0(true) : E0(true);
            eVar2.c = viewD0 != null ? RecyclerView.m.E(viewD0) : -1;
            int i = this.p;
            eVar2.d = i;
            eVar2.e = new int[i];
            for (int i2 = 0; i2 < this.p; i2++) {
                if (this.D) {
                    iH = this.q[i2].f(Graphics3D.COMMAND_END);
                    if (iH != Integer.MIN_VALUE) {
                        iK = this.r.g();
                        iH -= iK;
                    }
                } else {
                    iH = this.q[i2].h(Graphics3D.COMMAND_END);
                    if (iH != Integer.MIN_VALUE) {
                        iK = this.r.k();
                        iH -= iK;
                    }
                }
                eVar2.e[i2] = iH;
            }
        } else {
            eVar2.b = -1;
            eVar2.c = -1;
            eVar2.d = 0;
        }
        return eVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void b0(int i) {
        if (i == 0) {
            y0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean d() {
        return this.t == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean e() {
        return this.t == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean f(RecyclerView.n nVar) {
        return nVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void h(int i, int i2, RecyclerView.x xVar, RecyclerView.m.c cVar) {
        n nVar;
        int iF;
        int iH;
        if (this.t != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        R0(i, xVar);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.p) {
            this.J = new int[this.p];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.p;
            nVar = this.v;
            if (i3 >= i5) {
                break;
            }
            if (nVar.d == -1) {
                iF = nVar.f;
                iH = this.q[i3].h(iF);
            } else {
                iF = this.q[i3].f(nVar.g);
                iH = nVar.g;
            }
            int i6 = iF - iH;
            if (i6 >= 0) {
                this.J[i4] = i6;
                i4++;
            }
            i3++;
        }
        Arrays.sort(this.J, 0, i4);
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = nVar.c;
            if (i8 < 0 || i8 >= xVar.b()) {
                return;
            }
            ((m.b) cVar).a(nVar.c, this.J[i7]);
            nVar.c += nVar.d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int j(RecyclerView.x xVar) {
        return z0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int j0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        return W0(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int k(RecyclerView.x xVar) {
        return A0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void k0(int i) {
        e eVar = this.F;
        if (eVar != null && eVar.b != i) {
            eVar.e = null;
            eVar.d = 0;
            eVar.b = -1;
            eVar.c = -1;
        }
        this.z = i;
        this.A = Graphics3D.COMMAND_END;
        i0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int l(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int l0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        return W0(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int m(RecyclerView.x xVar) {
        return z0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int n(RecyclerView.x xVar) {
        return A0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int o(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void o0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        int iC = C() + B();
        int iA = A() + D();
        if (this.t == 1) {
            iG2 = RecyclerView.m.g(i2, rect.height() + iA, Fx.l(this.b));
            iG = RecyclerView.m.g(i, (this.u * this.p) + iC, Fx.m(this.b));
        } else {
            iG = RecyclerView.m.g(i, rect.width() + iC, Fx.m(this.b));
            iG2 = RecyclerView.m.g(i2, (this.u * this.p) + iA, Fx.l(this.b));
        }
        this.b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n r() {
        return this.t == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n s(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void u0(RecyclerView recyclerView, int i) {
        o oVar = new o(recyclerView.getContext());
        oVar.a = i;
        v0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean w0() {
        return this.F == null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int x(RecyclerView.s sVar, RecyclerView.x xVar) {
        return this.t == 1 ? this.p : super.x(sVar, xVar);
    }

    public final int x0(int i) {
        if (v() == 0) {
            return this.x ? 1 : -1;
        }
        return (i < H0()) != this.x ? -1 : 1;
    }

    public final boolean y0() {
        int iH0;
        if (v() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                iH0 = I0();
                H0();
            } else {
                iH0 = H0();
                I0();
            }
            d dVar = this.B;
            if (iH0 == 0 && M0() != null) {
                int[] iArr = dVar.a;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                dVar.b = null;
                this.f = true;
                i0();
                return true;
            }
        }
        return false;
    }

    public final int z0(RecyclerView.x xVar) {
        if (v() == 0) {
            return 0;
        }
        s sVar = this.r;
        boolean z = this.I;
        return y.a(xVar, sVar, E0(!z), D0(!z), this, this.I);
    }

    public static class d {
        public int[] a;
        public List<a> b;

        public final void a(int i) {
            int[] iArr = this.a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int length = iArr.length;
                while (length <= i) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x000e  */
        public final int b(int i) {
            int i2;
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            List<a> list = this.b;
            if (list == null) {
                i2 = -1;
            } else {
                a aVar = null;
                if (list != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        a aVar2 = this.b.get(size);
                        if (aVar2.b == i) {
                            aVar = aVar2;
                            break;
                        }
                    }
                }
                if (aVar != null) {
                    this.b.remove(aVar);
                }
                int size2 = this.b.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        i3 = -1;
                        break;
                    }
                    if (this.b.get(i3).b >= i) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1) {
                    a aVar3 = this.b.get(i3);
                    this.b.remove(i3);
                    i2 = aVar3.b;
                } else {
                    i2 = -1;
                }
            }
            if (i2 == -1) {
                int[] iArr2 = this.a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.a.length;
            }
            int i4 = i2 + 1;
            Arrays.fill(this.a, i, i4, -1);
            return i4;
        }

        public final void c(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            a(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.a, i, i3, -1);
            List<a> list = this.b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.b.get(size);
                int i4 = aVar.b;
                if (i4 >= i) {
                    aVar.b = i4 + i2;
                }
            }
        }

        public final void d(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            a(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            List<a> list = this.b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.b.get(size);
                int i4 = aVar.b;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.b.remove(size);
                    } else {
                        aVar.b = i4 - i2;
                    }
                }
            }
        }

        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0035a();
            public int b;
            public final int c;
            public final int[] d;
            public final boolean e;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public static class C0035a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public final a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public final a[] newArray(int i) {
                    return new a[i];
                }
            }

            public a(Parcel parcel) {
                this.b = parcel.readInt();
                this.c = parcel.readInt();
                this.e = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.d = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final String toString() {
                return "FullSpanItem{mPosition=" + this.b + ", mGapDir=" + this.c + ", mHasUnwantedGapAfter=" + this.e + ", mGapPerSpan=" + Arrays.toString(this.d) + '}';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.b);
                parcel.writeInt(this.c);
                parcel.writeInt(this.e ? 1 : 0);
                int[] iArr = this.d;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.d);
                }
            }

            public a() {
            }
        }
    }
}
