package com.google.android.material.carousel;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.AbstractC0713s4;
import defpackage.C0509mf;
import defpackage.C0610p8;
import defpackage.C0826v9;
import defpackage.C0854w1;
import defpackage.Fx;
import defpackage.Rk;
import defpackage.V0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CarouselLayoutManager extends RecyclerView.m {
    public int p;
    public int q;
    public int r;
    public com.google.android.material.carousel.a v;
    public final b s = new b();
    public int w = 0;
    public final AbstractC0713s4 t = new com.google.android.material.carousel.c();
    public com.google.android.material.carousel.b u = null;

    public static final class a {
        public final View a;
        public final float b;
        public final c c;

        public a(View view, float f, c cVar) {
            this.a = view;
            this.b = f;
            this.c = cVar;
        }
    }

    public static class b extends RecyclerView.l {
        public final Paint a;
        public List<com.google.android.material.carousel.a.b> b;

        public b() {
            Paint paint = new Paint();
            this.a = paint;
            this.b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public final void e(Canvas canvas, RecyclerView recyclerView) {
            Paint paint = this.a;
            paint.setStrokeWidth(recyclerView.getResources().getDimension(2131165418));
            for (com.google.android.material.carousel.a.b bVar : this.b) {
                float f = bVar.c;
                ThreadLocal<double[]> threadLocal = C0826v9.a;
                float f2 = 1.0f - f;
                paint.setColor(Color.argb((int) ((Color.alpha(-16776961) * f) + (Color.alpha(-65281) * f2)), (int) ((Color.red(-16776961) * f) + (Color.red(-65281) * f2)), (int) ((Color.green(-16776961) * f) + (Color.green(-65281) * f2)), (int) ((Color.blue(-16776961) * f) + (Color.blue(-65281) * f2))));
                float fD = ((CarouselLayoutManager) recyclerView.getLayoutManager()).D();
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) recyclerView.getLayoutManager();
                float fA = carouselLayoutManager.o - carouselLayoutManager.A();
                float f3 = bVar.b;
                canvas.drawLine(f3, fD, f3, fA, paint);
            }
        }
    }

    public static class c {
        public final com.google.android.material.carousel.a.b a;
        public final com.google.android.material.carousel.a.b b;

        public c(com.google.android.material.carousel.a.b bVar, com.google.android.material.carousel.a.b bVar2) {
            C0509mf.d(bVar.a <= bVar2.a);
            this.a = bVar;
            this.b = bVar2;
        }
    }

    public CarouselLayoutManager() {
        i0();
    }

    public static c E0(List<com.google.android.material.carousel.a.b> list, float f, boolean z) {
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        float f4 = Float.MAX_VALUE;
        float f5 = -3.4028235E38f;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < list.size(); i5++) {
            com.google.android.material.carousel.a.b bVar = list.get(i5);
            float f6 = z ? bVar.b : bVar.a;
            float fAbs = Math.abs(f6 - f);
            if (f6 <= f && fAbs <= f2) {
                i = i5;
                f2 = fAbs;
            }
            if (f6 > f && fAbs <= f3) {
                i3 = i5;
                f3 = fAbs;
            }
            if (f6 <= f4) {
                i2 = i5;
                f4 = f6;
            }
            if (f6 > f5) {
                i4 = i5;
                f5 = f6;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new c(list.get(i), list.get(i3));
    }

    public final float A0(View view, float f, c cVar) {
        com.google.android.material.carousel.a.b bVar = cVar.a;
        float f2 = bVar.b;
        com.google.android.material.carousel.a.b bVar2 = cVar.b;
        float f3 = bVar2.b;
        float f4 = bVar.a;
        float f5 = bVar2.a;
        float fB = C0854w1.b(f2, f3, f4, f5, f);
        if (bVar2 != this.v.b() && bVar != this.v.d()) {
            return fB;
        }
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        return fB + (((1.0f - bVar2.c) + ((((ViewGroup.MarginLayoutParams) nVar).rightMargin + ((ViewGroup.MarginLayoutParams) nVar).leftMargin) / this.v.a)) * (f - f5));
    }

    public final int B0(int i) {
        return x0((F0() ? this.n : 0) - this.p, (int) (this.v.a * i));
    }

    public final void C0(RecyclerView.s sVar, RecyclerView.x xVar) {
        while (v() > 0) {
            View viewU = u(0);
            Rect rect = new Rect();
            super.y(viewU, rect);
            float fCenterX = rect.centerX();
            if (!H0(fCenterX, E0(this.v.b, fCenterX, true))) {
                break;
            } else {
                e0(viewU, sVar);
            }
        }
        while (v() - 1 >= 0) {
            View viewU2 = u(v() - 1);
            Rect rect2 = new Rect();
            super.y(viewU2, rect2);
            float fCenterX2 = rect2.centerX();
            if (!G0(fCenterX2, E0(this.v.b, fCenterX2, true))) {
                break;
            } else {
                e0(viewU2, sVar);
            }
        }
        if (v() == 0) {
            z0(this.w - 1, sVar);
            y0(this.w, sVar, xVar);
        } else {
            int iE = RecyclerView.m.E(u(0));
            int iE2 = RecyclerView.m.E(u(v() - 1));
            z0(iE - 1, sVar);
            y0(iE2 + 1, sVar, xVar);
        }
    }

    public final int D0(com.google.android.material.carousel.a aVar, int i) {
        if (!F0()) {
            return (int) ((aVar.a / 2.0f) + ((i * aVar.a) - aVar.a().a));
        }
        float f = this.n - aVar.c().a;
        float f2 = aVar.a;
        return (int) ((f - (i * f2)) - (f2 / 2.0f));
    }

    public final boolean F0() {
        return Fx.k(this.b) == 1;
    }

    public final boolean G0(float f, c cVar) {
        com.google.android.material.carousel.a.b bVar = cVar.a;
        float f2 = bVar.d;
        com.google.android.material.carousel.a.b bVar2 = cVar.b;
        float fB = C0854w1.b(f2, bVar2.d, bVar.b, bVar2.b, f);
        int i = (int) f;
        int i2 = (int) (fB / 2.0f);
        int i3 = F0() ? i + i2 : i - i2;
        if (F0()) {
            if (i3 >= 0) {
                return false;
            }
        } else if (i3 <= this.n) {
            return false;
        }
        return true;
    }

    public final boolean H0(float f, c cVar) {
        com.google.android.material.carousel.a.b bVar = cVar.a;
        float f2 = bVar.d;
        com.google.android.material.carousel.a.b bVar2 = cVar.b;
        int iX0 = x0((int) f, (int) (C0854w1.b(f2, bVar2.d, bVar.b, bVar2.b, f) / 2.0f));
        if (F0()) {
            if (iX0 <= this.n) {
                return false;
            }
        } else if (iX0 >= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a I0(RecyclerView.s sVar, float f, int i) {
        float f2 = this.v.a / 2.0f;
        View view = sVar.j(i, StopTimeControl.RESET).b;
        J0(view);
        float fX0 = x0((int) f, (int) f2);
        c cVarE0 = E0(this.v.b, fX0, false);
        float fA0 = A0(view, fX0, cVarE0);
        if (view instanceof Rk) {
            float f3 = cVarE0.a.c;
            float f4 = cVarE0.b.c;
            LinearInterpolator linearInterpolator = C0854w1.a;
            ((Rk) view).a();
        }
        return new a(view, fA0, cVarE0);
    }

    public final void J0(View view) {
        if (!(view instanceof Rk)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        Rect rect = new Rect();
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.J(view));
        }
        int i = rect.left + rect.right;
        int i2 = rect.top + rect.bottom;
        com.google.android.material.carousel.b bVar = this.u;
        view.measure(RecyclerView.m.w(true, this.n, this.l, C() + B() + ((ViewGroup.MarginLayoutParams) nVar).leftMargin + ((ViewGroup.MarginLayoutParams) nVar).rightMargin + i, (int) (bVar != null ? bVar.a.a : ((ViewGroup.MarginLayoutParams) nVar).width)), RecyclerView.m.w(false, this.o, this.m, A() + D() + ((ViewGroup.MarginLayoutParams) nVar).topMargin + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin + i2, ((ViewGroup.MarginLayoutParams) nVar).height));
    }

    public final void K0() {
        com.google.android.material.carousel.a aVarB;
        com.google.android.material.carousel.a aVar;
        int i = this.r;
        int i2 = this.q;
        if (i <= i2) {
            if (F0()) {
                List<com.google.android.material.carousel.a> list = this.u.c;
                aVar = list.get(list.size() - 1);
            } else {
                List<com.google.android.material.carousel.a> list2 = this.u.b;
                aVar = list2.get(list2.size() - 1);
            }
            this.v = aVar;
        } else {
            com.google.android.material.carousel.b bVar = this.u;
            float f = this.p;
            float f2 = i2;
            float f3 = i;
            float f4 = bVar.f + f2;
            float f5 = f3 - bVar.g;
            if (f < f4) {
                aVarB = com.google.android.material.carousel.b.b(bVar.b, C0854w1.b(1.0f, 0.0f, f2, f4, f), bVar.d);
            } else if (f > f5) {
                aVarB = com.google.android.material.carousel.b.b(bVar.c, C0854w1.b(0.0f, 1.0f, f5, f3, f), bVar.e);
            } else {
                aVarB = bVar.a;
            }
            this.v = aVarB;
        }
        List<com.google.android.material.carousel.a.b> list3 = this.v.b;
        b bVar2 = this.s;
        bVar2.getClass();
        bVar2.b = Collections.unmodifiableList(list3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void P(AccessibilityEvent accessibilityEvent) {
        super.P(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(RecyclerView.m.E(u(0)));
            accessibilityEvent.setToIndex(RecyclerView.m.E(u(v() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void X(RecyclerView.s sVar, RecyclerView.x xVar) {
        CarouselLayoutManager carouselLayoutManager;
        boolean z;
        com.google.android.material.carousel.a aVar;
        int i;
        com.google.android.material.carousel.a aVar2;
        int i2;
        float f;
        List<com.google.android.material.carousel.a.b> list;
        int i3;
        int i4;
        int size;
        if (xVar.b() <= 0) {
            c0(sVar);
            this.w = 0;
            return;
        }
        boolean zF0 = F0();
        int i5 = 1;
        boolean z2 = this.u == null;
        if (z2) {
            View view = sVar.j(0, StopTimeControl.RESET).b;
            J0(view);
            ((com.google.android.material.carousel.c) this.t).getClass();
            float f2 = this.n;
            RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
            float f3 = ((ViewGroup.MarginLayoutParams) nVar).leftMargin + ((ViewGroup.MarginLayoutParams) nVar).rightMargin;
            float dimension = view.getContext().getResources().getDimension(2131165423) + f3;
            float dimension2 = view.getContext().getResources().getDimension(2131165422) + f3;
            float measuredWidth = view.getMeasuredWidth();
            float fMin = Math.min(measuredWidth + f3, f2);
            float f4 = (measuredWidth / 3.0f) + f3;
            float dimension3 = view.getContext().getResources().getDimension(2131165423) + f3;
            float dimension4 = view.getContext().getResources().getDimension(2131165422) + f3;
            float f5 = f4 < dimension3 ? dimension3 : f4 > dimension4 ? dimension4 : f4;
            float f6 = (fMin + f5) / 2.0f;
            int[] iArr = com.google.android.material.carousel.c.c;
            int[] iArr2 = com.google.android.material.carousel.c.d;
            int i6 = Graphics3D.COMMAND_END;
            int i7 = 0;
            int i8 = Graphics3D.COMMAND_END;
            while (true) {
                i2 = 2;
                if (i7 >= 2) {
                    break;
                }
                int i9 = iArr2[i7];
                if (i9 > i8) {
                    i8 = i9;
                }
                i7++;
            }
            float f7 = f2 - (i8 * f6);
            for (int i10 = 0; i10 < 1; i10++) {
                int i11 = iArr[i10];
                if (i11 > i6) {
                    i6 = i11;
                }
            }
            int iMax = (int) Math.max(1.0d, Math.floor((f7 - (i6 * dimension2)) / fMin));
            int iCeil = (int) Math.ceil(f2 / fMin);
            int i12 = (iCeil - iMax) + 1;
            int[] iArr3 = new int[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                iArr3[i13] = iCeil - i13;
            }
            com.google.android.material.carousel.c.a aVar3 = null;
            int i14 = 1;
            int i15 = 0;
            loop3: while (true) {
                if (i15 >= i12) {
                    f = f3;
                    break;
                }
                int i16 = iArr3[i15];
                int i17 = 0;
                while (i17 < i2) {
                    int i18 = iArr2[i17];
                    int i19 = i14;
                    int i20 = 0;
                    while (i20 < i5) {
                        int i21 = i20;
                        int i22 = i15;
                        int[] iArr4 = iArr3;
                        f = f3;
                        com.google.android.material.carousel.c.a aVar4 = new com.google.android.material.carousel.c.a(i19, f5, dimension, dimension2, iArr[i20], f6, i18, fMin, i16, f2);
                        float f8 = aVar4.h;
                        if (aVar3 == null || f8 < aVar3.h) {
                            if (f8 == 0.0f) {
                                aVar3 = aVar4;
                                break loop3;
                            }
                            aVar3 = aVar4;
                        }
                        i19++;
                        i20 = i21 + 1;
                        i15 = i22;
                        iArr3 = iArr4;
                        f3 = f;
                        i5 = 1;
                    }
                    i17++;
                    i14 = i19;
                    i5 = 1;
                    i2 = 2;
                }
                i15++;
                i5 = 1;
                i2 = 2;
            }
            float dimension5 = view.getContext().getResources().getDimension(2131165420) + f;
            float f9 = dimension5 / 2.0f;
            float f10 = 0.0f - f9;
            float f11 = (aVar3.f / 2.0f) + 0.0f;
            int i23 = aVar3.g;
            float fMax = Math.max(0, i23 - 1);
            float f12 = aVar3.f;
            float f13 = (fMax * f12) + f11;
            float f14 = (f12 / 2.0f) + f13;
            int i24 = aVar3.d;
            if (i24 > 0) {
                f13 = (aVar3.e / 2.0f) + f14;
            }
            if (i24 > 0) {
                f14 = (aVar3.e / 2.0f) + f13;
            }
            int i25 = aVar3.c;
            float f15 = i25 > 0 ? (aVar3.b / 2.0f) + f14 : f13;
            float f16 = this.n + f9;
            float f17 = 1.0f - ((dimension5 - f) / (f12 - f));
            float f18 = 1.0f - ((aVar3.b - f) / (f12 - f));
            float f19 = 1.0f - ((aVar3.e - f) / (f12 - f));
            com.google.android.material.carousel.a.C0040a c0040a = new com.google.android.material.carousel.a.C0040a(f12);
            c0040a.a(f10, false, f17, dimension5);
            float f20 = aVar3.f;
            if (i23 > 0 && f20 > 0.0f) {
                int i26 = 0;
                while (i26 < i23) {
                    c0040a.a((i26 * f20) + f11, true, 0.0f, f20);
                    i26++;
                    i23 = i23;
                    f11 = f11;
                    zF0 = zF0;
                }
            }
            z = zF0;
            if (i24 > 0) {
                c0040a.a(f13, false, f19, aVar3.e);
            }
            if (i25 > 0) {
                float f21 = aVar3.b;
                if (i25 > 0 && f21 > 0.0f) {
                    for (int i27 = 0; i27 < i25; i27++) {
                        c0040a.a((i27 * f21) + f15, false, f18, f21);
                    }
                }
            }
            c0040a.a(f16, false, f17, dimension5);
            com.google.android.material.carousel.a aVarB = c0040a.b();
            if (z) {
                com.google.android.material.carousel.a.C0040a c0040a2 = new com.google.android.material.carousel.a.C0040a(aVarB.a);
                float f22 = 2.0f;
                float f23 = aVarB.b().b - (aVarB.b().d / 2.0f);
                List<com.google.android.material.carousel.a.b> list2 = aVarB.b;
                int size2 = list2.size() - 1;
                while (size2 >= 0) {
                    com.google.android.material.carousel.a.b bVar = list2.get(size2);
                    float f24 = bVar.d;
                    c0040a2.a((f24 / f22) + f23, size2 >= aVarB.c && size2 <= aVarB.d, bVar.c, f24);
                    f23 += bVar.d;
                    size2--;
                    f22 = 2.0f;
                }
                aVarB = c0040a2.b();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVarB);
            int i28 = 0;
            while (true) {
                list = aVarB.b;
                if (i28 >= list.size()) {
                    i28 = -1;
                    break;
                } else if (list.get(i28).b >= 0.0f) {
                    break;
                } else {
                    i28++;
                }
            }
            float f25 = aVarB.a().b - (aVarB.a().d / 2.0f);
            int i29 = aVarB.d;
            int i30 = aVarB.c;
            if (f25 > 0.0f && aVarB.a() != aVarB.b() && i28 != -1) {
                int i31 = (i30 - 1) - i28;
                float f26 = aVarB.b().b - (aVarB.b().d / 2.0f);
                for (int i32 = 0; i32 <= i31; i32++) {
                    com.google.android.material.carousel.a aVar5 = (com.google.android.material.carousel.a) V0.n(arrayList, 1);
                    int size3 = list.size() - 1;
                    int i33 = (i28 + i32) - 1;
                    if (i33 >= 0) {
                        float f27 = list.get(i33).c;
                        int i34 = aVar5.d;
                        while (true) {
                            List<com.google.android.material.carousel.a.b> list3 = aVar5.b;
                            if (i34 >= list3.size()) {
                                i4 = 1;
                                size = list3.size() - 1;
                                break;
                            } else {
                                if (f27 == list3.get(i34).c) {
                                    size = i34;
                                    i4 = 1;
                                    break;
                                }
                                i34++;
                            }
                        }
                        size3 = size - i4;
                    }
                    arrayList.add(com.google.android.material.carousel.b.c(aVar5, i28, size3, f26, (i30 - i32) - 1, (i29 - i32) - 1));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(aVarB);
            int size4 = list.size() - 1;
            while (true) {
                if (size4 < 0) {
                    carouselLayoutManager = this;
                    size4 = -1;
                    break;
                } else {
                    carouselLayoutManager = this;
                    if (list.get(size4).b <= carouselLayoutManager.n) {
                        break;
                    } else {
                        size4--;
                    }
                }
            }
            if ((aVarB.c().d / 2.0f) + aVarB.c().b < carouselLayoutManager.n && aVarB.c() != aVarB.d() && size4 != -1) {
                int i35 = size4 - i29;
                float f28 = aVarB.b().b - (aVarB.b().d / 2.0f);
                for (int i36 = 0; i36 < i35; i36++) {
                    com.google.android.material.carousel.a aVar6 = (com.google.android.material.carousel.a) V0.n(arrayList2, 1);
                    int i37 = (size4 - i36) + 1;
                    if (i37 < list.size()) {
                        float f29 = list.get(i37).c;
                        int i38 = aVar6.c - 1;
                        while (true) {
                            if (i38 < 0) {
                                i38 = 0;
                                break;
                            } else if (f29 == aVar6.b.get(i38).c) {
                                break;
                            } else {
                                i38--;
                            }
                        }
                        i3 = i38 + 1;
                    } else {
                        i3 = 0;
                    }
                    arrayList2.add(com.google.android.material.carousel.b.c(aVar6, size4, i3, f28, i30 + i36 + 1, i29 + i36 + 1));
                }
            }
            carouselLayoutManager.u = new com.google.android.material.carousel.b(aVarB, arrayList, arrayList2);
        } else {
            carouselLayoutManager = this;
            z = zF0;
        }
        com.google.android.material.carousel.b bVar2 = carouselLayoutManager.u;
        boolean zF1 = F0();
        if (zF1) {
            List<com.google.android.material.carousel.a> list4 = bVar2.c;
            aVar = list4.get(list4.size() - 1);
        } else {
            List<com.google.android.material.carousel.a> list5 = bVar2.b;
            aVar = list5.get(list5.size() - 1);
        }
        com.google.android.material.carousel.a.b bVarC = zF1 ? aVar.c() : aVar.a();
        RecyclerView recyclerView = carouselLayoutManager.b;
        float fP = (recyclerView != null ? Fx.p(recyclerView) : 0) * (zF1 ? 1 : -1);
        int i39 = (int) bVarC.a;
        int i40 = (int) (aVar.a / 2.0f);
        int i41 = (int) ((fP + (F0() ? carouselLayoutManager.n : 0)) - (F0() ? i39 + i40 : i39 - i40));
        com.google.android.material.carousel.b bVar3 = carouselLayoutManager.u;
        boolean zF2 = F0();
        if (zF2) {
            List<com.google.android.material.carousel.a> list6 = bVar3.b;
            i = 1;
            aVar2 = list6.get(list6.size() - 1);
        } else {
            i = 1;
            List<com.google.android.material.carousel.a> list7 = bVar3.c;
            aVar2 = list7.get(list7.size() - 1);
        }
        com.google.android.material.carousel.a.b bVarA = zF2 ? aVar2.a() : aVar2.c();
        float fB = (xVar.b() - i) * aVar2.a;
        RecyclerView recyclerView2 = carouselLayoutManager.b;
        float fO = (fB + (recyclerView2 != null ? Fx.o(recyclerView2) : 0)) * (zF2 ? -1.0f : 1.0f);
        float f30 = bVarA.a - (F0() ? carouselLayoutManager.n : 0);
        int i42 = Math.abs(f30) > Math.abs(fO) ? 0 : (int) ((fO - f30) + ((F0() ? 0 : carouselLayoutManager.n) - bVarA.a));
        int i43 = z ? i42 : i41;
        carouselLayoutManager.q = i43;
        if (z) {
            i42 = i41;
        }
        carouselLayoutManager.r = i42;
        if (z2) {
            carouselLayoutManager.p = i41;
        } else {
            int i44 = carouselLayoutManager.p;
            carouselLayoutManager.p = (i44 < i43 ? i43 - i44 : i44 > i42 ? i42 - i44 : 0) + i44;
        }
        carouselLayoutManager.w = C0509mf.j(carouselLayoutManager.w, 0, xVar.b());
        K0();
        p(sVar);
        C0(sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Y(RecyclerView.x xVar) {
        if (v() == 0) {
            this.w = 0;
        } else {
            this.w = RecyclerView.m.E(u(0));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean h0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        com.google.android.material.carousel.b bVar = this.u;
        if (bVar == null) {
            return false;
        }
        int iD0 = D0(bVar.a, RecyclerView.m.E(view)) - this.p;
        if (z2 || iD0 == 0) {
            return false;
        }
        recyclerView.scrollBy(iD0, 0);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int j(RecyclerView.x xVar) {
        return (int) this.u.a.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int j0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        int i2 = this.p;
        int i3 = this.q;
        int i4 = this.r;
        int i5 = i2 + i;
        if (i5 < i3) {
            i = i3 - i2;
        } else if (i5 > i4) {
            i = i4 - i2;
        }
        this.p = i2 + i;
        K0();
        float f = this.v.a / 2.0f;
        int iB0 = B0(RecyclerView.m.E(u(0)));
        Rect rect = new Rect();
        for (int i6 = 0; i6 < v(); i6++) {
            View viewU = u(i6);
            float fX0 = x0(iB0, (int) f);
            c cVarE0 = E0(this.v.b, fX0, false);
            float fA0 = A0(viewU, fX0, cVarE0);
            if (viewU instanceof Rk) {
                float f2 = cVarE0.a.c;
                float f3 = cVarE0.b.c;
                LinearInterpolator linearInterpolator = C0854w1.a;
                ((Rk) viewU).a();
            }
            super.y(viewU, rect);
            viewU.offsetLeftAndRight((int) (fA0 - (rect.left + f)));
            iB0 = x0(iB0, (int) this.v.a);
        }
        C0(sVar, xVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int k(RecyclerView.x xVar) {
        return this.p;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void k0(int i) {
        com.google.android.material.carousel.b bVar = this.u;
        if (bVar == null) {
            return;
        }
        this.p = D0(bVar.a, i);
        this.w = C0509mf.j(i, 0, Math.max(0, z() - 1));
        K0();
        i0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int l(RecyclerView.x xVar) {
        return this.r - this.q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n r() {
        return new RecyclerView.n(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void u0(RecyclerView recyclerView, int i) {
        C0610p8 c0610p8 = new C0610p8(this, recyclerView.getContext());
        c0610p8.a = i;
        v0(c0610p8);
    }

    public final int x0(int i, int i2) {
        return F0() ? i - i2 : i + i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void y(View view, Rect rect) {
        super.y(view, rect);
        float fCenterX = rect.centerX();
        c cVarE0 = E0(this.v.b, fCenterX, true);
        com.google.android.material.carousel.a.b bVar = cVarE0.a;
        float f = bVar.d;
        com.google.android.material.carousel.a.b bVar2 = cVarE0.b;
        float fWidth = (rect.width() - C0854w1.b(f, bVar2.d, bVar.b, bVar2.b, fCenterX)) / 2.0f;
        rect.set((int) (rect.left + fWidth), rect.top, (int) (rect.right - fWidth), rect.bottom);
    }

    public final void y0(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        int iB0 = B0(i);
        while (i < xVar.b()) {
            a aVarI0 = I0(sVar, iB0, i);
            float f = aVarI0.b;
            c cVar = aVarI0.c;
            if (G0(f, cVar)) {
                return;
            }
            iB0 = x0(iB0, (int) this.v.a);
            if (!H0(f, cVar)) {
                View view = aVarI0.a;
                float f2 = this.v.a / 2.0f;
                b(view, -1, false);
                RecyclerView.m.K(view, (int) (f - f2), D(), (int) (f + f2), this.o - A());
            }
            i++;
        }
    }

    public final void z0(int i, RecyclerView.s sVar) {
        int iB0 = B0(i);
        while (i >= 0) {
            a aVarI0 = I0(sVar, iB0, i);
            float f = aVarI0.b;
            c cVar = aVarI0.c;
            if (H0(f, cVar)) {
                return;
            }
            int i2 = (int) this.v.a;
            iB0 = F0() ? iB0 + i2 : iB0 - i2;
            if (!G0(f, cVar)) {
                View view = aVarI0.a;
                float f2 = this.v.a / 2.0f;
                b(view, 0, false);
                RecyclerView.m.K(view, (int) (f - f2), D(), (int) (f + f2), this.o - A());
            }
            i--;
        }
    }
}
