package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: gy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0314gy implements Hn {
    public final /* synthetic */ C0420jy.a b;
    public final /* synthetic */ C0420jy.b c;

    public C0314gy(N4 n4, C0420jy.b bVar) {
        this.b = n4;
        this.c = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    @Override // defpackage.Hn
    public final Ty b(View view, Ty ty) {
        boolean z;
        C0420jy.b bVar = this.c;
        int i = bVar.a;
        N4 n4 = (N4) this.b;
        n4.getClass();
        Ty.k kVar = ty.a;
        C0476li c0476liF = kVar.f(7);
        C0476li c0476liF2 = kVar.f(32);
        int i2 = c0476liF.b;
        BottomSheetBehavior bottomSheetBehavior = n4.b;
        bottomSheetBehavior.w = i2;
        boolean zA = C0420jy.a(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z2 = bottomSheetBehavior.o;
        if (z2) {
            int iA = ty.a();
            bottomSheetBehavior.v = iA;
            paddingBottom = iA + bVar.c;
        }
        int i3 = bVar.b;
        boolean z3 = bottomSheetBehavior.p;
        int i4 = c0476liF.a;
        if (z3) {
            paddingLeft = (zA ? i3 : i) + i4;
        }
        boolean z4 = bottomSheetBehavior.q;
        int i5 = c0476liF.c;
        if (z4) {
            if (!zA) {
                i = i3;
            }
            paddingRight = i + i5;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z5 = true;
        if (!bottomSheetBehavior.s || marginLayoutParams.leftMargin == i4) {
            z = false;
        } else {
            marginLayoutParams.leftMargin = i4;
            z = true;
        }
        if (bottomSheetBehavior.t && marginLayoutParams.rightMargin != i5) {
            marginLayoutParams.rightMargin = i5;
            z = true;
        }
        if (bottomSheetBehavior.u) {
            int i6 = marginLayoutParams.topMargin;
            int i7 = c0476liF.b;
            if (i6 != i7) {
                marginLayoutParams.topMargin = i7;
            } else {
                z5 = z;
            }
        } else {
            z5 = z;
        }
        if (z5) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z6 = n4.a;
        if (z6) {
            bottomSheetBehavior.m = c0476liF2.d;
        }
        if (z2 || z6) {
            bottomSheetBehavior.H();
        }
        return ty;
    }
}
