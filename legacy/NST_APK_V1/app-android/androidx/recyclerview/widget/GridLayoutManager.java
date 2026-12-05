package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.C0494m0;
import defpackage.Fx;
import defpackage.P5;
import defpackage.Yt;
import java.util.Arrays;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final a K;
    public final Rect L;

    public static final class a extends c {
    }

    public static abstract class c {
        public final SparseIntArray a = new SparseIntArray();
        public final SparseIntArray b = new SparseIntArray();

        public static int a(int i, int i2) {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i3++;
                if (i3 == i2) {
                    i4++;
                    i3 = 0;
                } else if (i3 > i2) {
                    i4++;
                    i3 = 1;
                }
            }
            return i3 + 1 > i2 ? i4 + 1 : i4;
        }

        public final void b() {
            this.a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        i1(RecyclerView.m.F(context, attributeSet, i, i2).b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int G(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.p == 0) {
            return this.F;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return e1(xVar.b() - 1, sVar, xVar) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View K0(RecyclerView.s sVar, RecyclerView.x xVar, int i, int i2, int i3) {
        D0();
        int iK = this.r.k();
        int iG = this.r.g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewU = u(i);
            int iE = RecyclerView.m.E(viewU);
            if (iE >= 0 && iE < i3 && f1(iE, sVar, xVar) == 0) {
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

    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    /* JADX WARN: Code duplicated, block: B:85:0x0126  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00df, code lost:
    
        if (r13 == (r2 > r15)) goto L55;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View O(View view, int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        View viewA;
        int iV;
        int iV2;
        int i2;
        View view2;
        View view3;
        int iMin;
        RecyclerView.s sVar2 = sVar;
        RecyclerView.x xVar2 = xVar;
        RecyclerView recyclerView = this.b;
        View view4 = null;
        if (recyclerView == null || (viewA = recyclerView.A(view)) == null || this.a.j(viewA)) {
            viewA = null;
        }
        if (viewA == null) {
            return null;
        }
        b bVar = (b) viewA.getLayoutParams();
        int i3 = bVar.e;
        int i4 = bVar.f + i3;
        if (super.O(view, i, sVar, xVar) == null) {
            return null;
        }
        if ((C0(i) == 1) != this.u) {
            iV2 = v() - 1;
            iV = -1;
            i2 = -1;
        } else {
            iV = v();
            iV2 = 0;
            i2 = 1;
        }
        boolean z = this.p == 1 && P0();
        int iE1 = e1(iV2, sVar2, xVar2);
        int i5 = iV2;
        int i6 = i2;
        int i7 = -1;
        int i8 = 0;
        int iMin2 = 0;
        int i9 = -1;
        View view5 = null;
        while (i5 != iV) {
            int i10 = iV;
            int iE2 = e1(i5, sVar2, xVar2);
            View viewU = u(i5);
            if (viewU == viewA) {
                break;
            }
            if (!viewU.hasFocusable() || iE2 == iE1) {
                b bVar2 = (b) viewU.getLayoutParams();
                int i11 = bVar2.e;
                view2 = viewA;
                int i12 = bVar2.f + i11;
                if (viewU.hasFocusable() && i11 == i3 && i12 == i4) {
                    return viewU;
                }
                if (!(viewU.hasFocusable() && view4 == null) && (viewU.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i12, i4) - Math.max(i11, i3);
                    if (!viewU.hasFocusable()) {
                        if (view4 == null) {
                            iMin = i8;
                            if (!(this.c.b(viewU) && this.d.b(viewU))) {
                                if (iMin3 <= iMin2) {
                                    if (iMin3 == iMin2) {
                                        if (z == (i11 > i7)) {
                                        }
                                        i5 += i6;
                                        sVar2 = sVar;
                                        xVar2 = xVar;
                                        iV = i10;
                                        viewA = view2;
                                        i8 = iMin;
                                    }
                                }
                                if (viewU.hasFocusable()) {
                                    int i13 = bVar2.e;
                                    iMin = Math.min(i12, i4) - Math.max(i11, i3);
                                    i9 = i13;
                                    view5 = view3;
                                    view4 = viewU;
                                } else {
                                    int i14 = bVar2.e;
                                    iMin2 = Math.min(i12, i4) - Math.max(i11, i3);
                                    i7 = i14;
                                    view5 = viewU;
                                }
                                i5 += i6;
                                sVar2 = sVar;
                                xVar2 = xVar;
                                iV = i10;
                                viewA = view2;
                                i8 = iMin;
                            }
                        }
                        view5 = view3;
                        i5 += i6;
                        sVar2 = sVar;
                        xVar2 = xVar;
                        iV = i10;
                        viewA = view2;
                        i8 = iMin;
                    } else if (iMin3 <= i8) {
                        if (iMin3 == i8) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                iMin = i8;
                if (viewU.hasFocusable()) {
                    int i15 = bVar2.e;
                    iMin = Math.min(i12, i4) - Math.max(i11, i3);
                    i9 = i15;
                    view5 = view3;
                    view4 = viewU;
                } else {
                    int i16 = bVar2.e;
                    iMin2 = Math.min(i12, i4) - Math.max(i11, i3);
                    i7 = i16;
                    view5 = viewU;
                }
                i5 += i6;
                sVar2 = sVar;
                xVar2 = xVar;
                iV = i10;
                viewA = view2;
                i8 = iMin;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewA;
                view3 = view5;
            }
            iMin = i8;
            view5 = view3;
            i5 += i6;
            sVar2 = sVar;
            xVar2 = xVar;
            iV = i10;
            viewA = view2;
            i8 = iMin;
        }
        return view4 != null ? view4 : view5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v38 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q0(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i;
        int i2;
        int i3;
        int iD;
        int iB;
        int iD2;
        int i4;
        int iW;
        int iW2;
        ?? r8;
        int i5;
        View viewB;
        int iJ = this.r.j();
        boolean z = iJ != 1073741824;
        int i6 = v() > 0 ? this.G[this.F] : 0;
        if (z) {
            j1();
        }
        boolean z2 = cVar.e == 1;
        int iF1 = this.F;
        if (!z2) {
            iF1 = f1(cVar.d, sVar, xVar) + g1(cVar.d, sVar, xVar);
        }
        int i7 = 0;
        while (i7 < this.F && (i5 = cVar.d) >= 0 && i5 < xVar.b() && iF1 > 0) {
            int i8 = cVar.d;
            int iG1 = g1(i8, sVar, xVar);
            if (iG1 > this.F) {
                StringBuilder sb = new StringBuilder("Item at position ");
                sb.append(i8);
                sb.append(" requires ");
                sb.append(iG1);
                sb.append(" spans but GridLayoutManager has only ");
                throw new IllegalArgumentException(P5.m(sb, this.F, " spans."));
            }
            iF1 -= iG1;
            if (iF1 < 0 || (viewB = cVar.b(sVar)) == null) {
                break;
            }
            this.H[i7] = viewB;
            i7++;
        }
        if (i7 == 0) {
            bVar.b = true;
            return;
        }
        if (z2) {
            i2 = i7;
            i = 0;
            i3 = 1;
        } else {
            i = i7 - 1;
            i2 = -1;
            i3 = -1;
        }
        int i9 = 0;
        while (i != i2) {
            View view = this.H[i];
            b bVar2 = (b) view.getLayoutParams();
            int iG2 = g1(RecyclerView.m.E(view), sVar, xVar);
            bVar2.f = iG2;
            bVar2.e = i9;
            i9 += iG2;
            i += i3;
        }
        float f = 0.0f;
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            View view2 = this.H[i11];
            if (cVar.k != null) {
                r8 = 0;
                r8 = 0;
                if (z2) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z2) {
                r8 = 0;
                b(view2, -1, false);
            } else {
                r8 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.b;
            Rect rect = this.L;
            if (recyclerView == null) {
                rect.set(r8, r8, r8, r8);
            } else {
                rect.set(recyclerView.J(view2));
            }
            h1(view2, iJ, r8);
            int iC = this.r.c(view2);
            if (iC > i10) {
                i10 = iC;
            }
            float fD = (this.r.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f;
            if (fD > f) {
                f = fD;
            }
        }
        if (z) {
            b1(Math.max(Math.round(f * this.F), i6));
            i10 = 0;
            for (int i12 = 0; i12 < i7; i12++) {
                View view3 = this.H[i12];
                h1(view3, 1073741824, true);
                int iC2 = this.r.c(view3);
                if (iC2 > i10) {
                    i10 = iC2;
                }
            }
        }
        for (int i13 = 0; i13 < i7; i13++) {
            View view4 = this.H[i13];
            if (this.r.c(view4) != i10) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect2 = bVar3.b;
                int i14 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i15 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int iD1 = d1(bVar3.e, bVar3.f);
                if (this.p == 1) {
                    iW2 = RecyclerView.m.w(false, iD1, 1073741824, i15, ((ViewGroup.MarginLayoutParams) bVar3).width);
                    iW = View.MeasureSpec.makeMeasureSpec(i10 - i14, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10 - i15, 1073741824);
                    iW = RecyclerView.m.w(false, iD1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) bVar3).height);
                    iW2 = iMakeMeasureSpec;
                }
                if (t0(view4, iW2, iW, (RecyclerView.n) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        bVar.a = i10;
        if (this.p != 1) {
            if (cVar.f == -1) {
                int i16 = cVar.b;
                iB = i16 - i10;
                iD = i16;
            } else {
                int i17 = cVar.b;
                iD = i17 + i10;
                iB = i17;
            }
            iD2 = 0;
            i4 = 0;
        } else if (cVar.f == -1) {
            int i18 = cVar.b;
            iB = 0;
            iD = 0;
            i4 = i18 - i10;
            iD2 = i18;
        } else {
            i4 = cVar.b;
            iD2 = i4 + i10;
            iB = 0;
            iD = 0;
        }
        for (int i19 = 0; i19 < i7; i19++) {
            View view5 = this.H[i19];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.p != 1) {
                int iD3 = D() + this.G[bVar4.e];
                i4 = iD3;
                iD2 = this.r.d(view5) + iD3;
            } else if (P0()) {
                int iB2 = B() + this.G[this.F - bVar4.e];
                iD = iB2;
                iB = iB2 - this.r.d(view5);
            } else {
                iB = B() + this.G[bVar4.e];
                iD = this.r.d(view5) + iB;
            }
            RecyclerView.m.K(view5, iB, i4, iD, iD2);
            if (bVar4.a.i() || bVar4.a.l()) {
                bVar.c = true;
            }
            bVar.d = view5.hasFocusable() | bVar.d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void R(RecyclerView.s sVar, RecyclerView.x xVar, View view, C0494m0 c0494m0) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            Q(view, c0494m0);
            return;
        }
        b bVar = (b) layoutParams;
        int iE1 = e1(bVar.a.b(), sVar, xVar);
        if (this.p == 0) {
            c0494m0.j(C0494m0.c.a(false, bVar.e, bVar.f, iE1, 1));
        } else {
            c0494m0.j(C0494m0.c.a(false, iE1, 1, bVar.e, bVar.f));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void R0(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.a aVar, int i) {
        j1();
        if (xVar.b() > 0 && !xVar.g) {
            boolean z = i == 1;
            int iF1 = f1(aVar.b, sVar, xVar);
            if (z) {
                while (iF1 > 0) {
                    int i2 = aVar.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    aVar.b = i3;
                    iF1 = f1(i3, sVar, xVar);
                }
            } else {
                int iB = xVar.b() - 1;
                int i4 = aVar.b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iF2 = f1(i5, sVar, xVar);
                    if (iF2 <= iF1) {
                        break;
                    }
                    i4 = i5;
                    iF1 = iF2;
                }
                aVar.b = i4;
            }
        }
        c1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void S(int i, int i2) {
        a aVar = this.K;
        aVar.b();
        aVar.b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void T() {
        a aVar = this.K;
        aVar.b();
        aVar.b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void U(int i, int i2) {
        a aVar = this.K;
        aVar.b();
        aVar.b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void V(int i, int i2) {
        a aVar = this.K;
        aVar.b();
        aVar.b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void W(int i, int i2) {
        a aVar = this.K;
        aVar.b();
        aVar.b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final void X(RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z = xVar.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                b bVar = (b) u(i).getLayoutParams();
                int iB = bVar.a.b();
                sparseIntArray2.put(iB, bVar.f);
                sparseIntArray.put(iB, bVar.e);
            }
        }
        super.X(sVar, xVar);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void X0(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.X0(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final void Y(RecyclerView.x xVar) {
        super.Y(xVar);
        this.E = false;
    }

    public final void b1(int i) {
        int i2;
        int[] iArr = this.G;
        int i3 = this.F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.G = iArr;
    }

    public final void c1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final int d1(int i, int i2) {
        if (this.p != 1 || !P0()) {
            int[] iArr = this.G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.G;
        int i3 = this.F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int e1(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z = xVar.g;
        a aVar = this.K;
        if (!z) {
            int i2 = this.F;
            aVar.getClass();
            return c.a(i, i2);
        }
        int iB = sVar.b(i);
        if (iB != -1) {
            int i3 = this.F;
            aVar.getClass();
            return c.a(iB, i3);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean f(RecyclerView.n nVar) {
        return nVar instanceof b;
    }

    public final int f1(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z = xVar.g;
        a aVar = this.K;
        if (!z) {
            int i2 = this.F;
            aVar.getClass();
            return i % i2;
        }
        int i3 = this.J.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int iB = sVar.b(i);
        if (iB != -1) {
            int i4 = this.F;
            aVar.getClass();
            return iB % i4;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    public final int g1(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z = xVar.g;
        a aVar = this.K;
        if (!z) {
            aVar.getClass();
            return 1;
        }
        int i2 = this.I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (sVar.b(i) != -1) {
            aVar.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    public final void h1(View view, int i, boolean z) {
        int iW;
        int iW2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iD1 = d1(bVar.e, bVar.f);
        if (this.p == 1) {
            iW2 = RecyclerView.m.w(false, iD1, i, i3, ((ViewGroup.MarginLayoutParams) bVar).width);
            iW = RecyclerView.m.w(true, this.r.l(), this.m, i2, ((ViewGroup.MarginLayoutParams) bVar).height);
        } else {
            int iW3 = RecyclerView.m.w(false, iD1, i, i2, ((ViewGroup.MarginLayoutParams) bVar).height);
            int iW4 = RecyclerView.m.w(true, this.r.l(), this.l, i3, ((ViewGroup.MarginLayoutParams) bVar).width);
            iW = iW3;
            iW2 = iW4;
        }
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        if (z ? t0(view, iW2, iW, nVar) : r0(view, iW2, iW, nVar)) {
            view.measure(iW2, iW);
        }
    }

    public final void i1(int i) {
        if (i == this.F) {
            return;
        }
        this.E = true;
        if (i < 1) {
            throw new IllegalArgumentException(Yt.c(i, "Span count should be at least 1. Provided "));
        }
        this.F = i;
        this.K.b();
        i0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int j0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        j1();
        c1();
        return super.j0(i, sVar, xVar);
    }

    public final void j1() {
        int iA;
        int iD;
        if (this.p == 1) {
            iA = this.n - C();
            iD = B();
        } else {
            iA = this.o - A();
            iD = D();
        }
        b1(iA - iD);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int k(RecyclerView.x xVar) {
        return A0(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int l(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int l0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        j1();
        c1();
        return super.l0(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int n(RecyclerView.x xVar) {
        return A0(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final int o(RecyclerView.x xVar) {
        return B0(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void o0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.o0(rect, i, i2);
        }
        int iC = C() + B();
        int iA = A() + D();
        if (this.p == 1) {
            iG2 = RecyclerView.m.g(i2, rect.height() + iA, Fx.l(this.b));
            int[] iArr = this.G;
            iG = RecyclerView.m.g(i, iArr[iArr.length - 1] + iC, Fx.m(this.b));
        } else {
            iG = RecyclerView.m.g(i, rect.width() + iC, Fx.m(this.b));
            int[] iArr2 = this.G;
            iG2 = RecyclerView.m.g(i2, iArr2[iArr2.length - 1] + iA, Fx.l(this.b));
        }
        this.b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n r() {
        return this.p == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n s(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public final boolean w0() {
        return this.z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int x(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.p == 1) {
            return this.F;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return e1(xVar.b() - 1, sVar, xVar) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void y0(RecyclerView.x xVar, LinearLayoutManager.c cVar, RecyclerView.m.c cVar2) {
        int i;
        int i2 = this.F;
        for (int i3 = 0; i3 < this.F && (i = cVar.d) >= 0 && i < xVar.b() && i2 > 0; i3++) {
            ((m.b) cVar2).a(cVar.d, Math.max(0, cVar.g));
            this.K.getClass();
            i2--;
            cVar.d += cVar.e;
        }
    }

    public static class b extends RecyclerView.n {
        public int e;
        public int f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.e = -1;
            this.f = 0;
        }

        public b(int i, int i2) {
            super(i, i2);
            this.e = -1;
            this.f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.e = -1;
            this.f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.e = -1;
            this.f = 0;
        }
    }

    public GridLayoutManager(int i) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        i1(i);
    }
}
