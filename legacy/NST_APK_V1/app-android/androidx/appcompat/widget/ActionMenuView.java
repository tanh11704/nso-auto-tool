package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.C0276fw;
import defpackage.C0456ky;
import defpackage.Ll;
import java.util.Iterator;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ActionMenuView extends androidx.appcompat.widget.c implements f.b, k {
    public f b;
    public Context c;
    public int d;
    public boolean e;
    public androidx.appcompat.widget.a f;
    public j.a g;
    public f.a h;
    public boolean i;
    public int j;
    public final int k;
    public final int l;
    public e m;

    public interface a {
        boolean a();

        boolean b();
    }

    public static class c extends androidx.appcompat.widget.c.a {

        @ViewDebug.ExportedProperty
        public boolean a;

        @ViewDebug.ExportedProperty
        public int b;

        @ViewDebug.ExportedProperty
        public int c;

        @ViewDebug.ExportedProperty
        public boolean d;

        @ViewDebug.ExportedProperty
        public boolean e;
        public boolean f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.a = cVar.a;
        }

        public c() {
            super(-2, -2);
            this.a = false;
        }
    }

    public class d implements f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(f fVar, MenuItem menuItem) {
            boolean z;
            boolean zOnMenuItemSelected;
            e eVar = ActionMenuView.this.m;
            if (eVar == null) {
                return false;
            }
            Toolbar toolbar = Toolbar.this;
            Iterator<Ll> it = toolbar.H.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (it.next().c()) {
                    z = true;
                    break;
                }
            }
            if (z) {
                zOnMenuItemSelected = true;
            } else {
                Toolbar.h hVar = toolbar.J;
                zOnMenuItemSelected = hVar != null ? C0276fw.this.b.onMenuItemSelected(0, menuItem) : false;
            }
            return zOnMenuItemSelected;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(f fVar) {
            f.a aVar = ActionMenuView.this.h;
            if (aVar != null) {
                aVar.b(fVar);
            }
        }
    }

    public interface e {
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.k = (int) (56.0f * f);
        this.l = (int) (f * 4.0f);
        this.c = context;
        this.d = 0;
    }

    public static c d(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            c cVar = new c();
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
            return cVar;
        }
        c cVar2 = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar2).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar2).gravity = 16;
        }
        return cVar2;
    }

    @Override // androidx.appcompat.view.menu.f.b
    public final boolean a(h hVar) {
        return this.b.q(hVar, null, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public final void b(f fVar) {
        this.b = fVar;
    }

    @Override // androidx.appcompat.widget.c, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public final boolean e(int i) {
        boolean zA = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof a)) {
            zA = ((a) childAt).a();
        }
        return (i <= 0 || !(childAt2 instanceof a)) ? zA : zA | ((a) childAt2).b();
    }

    @Override // androidx.appcompat.widget.c, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        c cVar = new c();
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.c, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return d(layoutParams);
    }

    public Menu getMenu() {
        if (this.b == null) {
            Context context = getContext();
            f fVar = new f(context);
            this.b = fVar;
            fVar.e = new d();
            androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a(context);
            this.f = aVar;
            aVar.m = true;
            aVar.n = true;
            j.a bVar = this.g;
            if (bVar == null) {
                bVar = new b();
            }
            aVar.f = bVar;
            this.b.b(aVar, this.c);
            androidx.appcompat.widget.a aVar2 = this.f;
            aVar2.i = this;
            this.b = aVar2.d;
        }
        return this.b;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        androidx.appcompat.widget.a aVar = this.f;
        androidx.appcompat.widget.a.d dVar = aVar.j;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (aVar.l) {
            return aVar.k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.d;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.a aVar = this.f;
        if (aVar != null) {
            aVar.e();
            if (this.f.k()) {
                this.f.f();
                this.f.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.a aVar = this.f;
        if (aVar != null) {
            aVar.f();
            androidx.appcompat.widget.a.C0016a c0016a = aVar.u;
            if (c0016a == null || !c0016a.b()) {
                return;
            }
            c0016a.j.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.c, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.i) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zA = C0456ky.a(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (e(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    e(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @Override // androidx.appcompat.widget.c, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        ?? r1;
        int i7;
        f fVar;
        boolean z2 = this.i;
        boolean z3 = View.MeasureSpec.getMode(i) == 1073741824;
        this.i = z3;
        if (z2 != z3) {
            this.j = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.i && (fVar = this.b) != null && size != this.j) {
            this.j = size;
            fVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.i || childCount <= 0) {
            for (int i8 = 0; i8 < childCount; i8++) {
                c cVar = (c) getChildAt(i8).getLayoutParams();
                ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i9 = size2 - paddingRight;
        int i10 = this.k;
        int i11 = i9 / i10;
        int i12 = i9 % i10;
        if (i11 == 0) {
            setMeasuredDimension(i9, 0);
            return;
        }
        int i13 = (i12 / i11) + i10;
        int childCount2 = getChildCount();
        int i14 = 0;
        int iMax = 0;
        int i15 = 0;
        boolean z4 = false;
        long j = 0;
        int i16 = 0;
        int iMax2 = 0;
        while (true) {
            i3 = this.l;
            if (i15 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i15);
            int i17 = size3;
            if (childAt.getVisibility() != 8) {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i18 = i14 + 1;
                if (z5) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                c cVar2 = (c) childAt.getLayoutParams();
                cVar2.f = false;
                cVar2.c = 0;
                cVar2.b = 0;
                cVar2.d = false;
                ((LinearLayout.LayoutParams) cVar2).leftMargin = 0;
                ((LinearLayout.LayoutParams) cVar2).rightMargin = 0;
                cVar2.e = z5 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int i19 = cVar2.a ? 1 : i11;
                c cVar3 = (c) childAt.getLayoutParams();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z5 ? (ActionMenuItemView) childAt : null;
                boolean z6 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
                if (i19 <= 0 || (z6 && i19 < 2)) {
                    i7 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i19 * i13, Graphics3D.COMMAND_END), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i7 = measuredWidth / i13;
                    if (measuredWidth % i13 != 0) {
                        i7++;
                    }
                    if (z6 && i7 < 2) {
                        i7 = 2;
                    }
                }
                cVar3.d = !cVar3.a && z6;
                cVar3.b = i7;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7 * i13, 1073741824), iMakeMeasureSpec);
                iMax = Math.max(iMax, i7);
                if (cVar2.d) {
                    i16++;
                }
                if (cVar2.a) {
                    z4 = true;
                }
                i11 -= i7;
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                if (i7 == 1) {
                    j |= (long) (1 << i15);
                }
                i14 = i18;
            }
            i15++;
            size3 = i17;
            paddingBottom = paddingBottom;
            i9 = i9;
        }
        int i20 = i9;
        int i21 = size3;
        int i22 = iMax2;
        boolean z7 = z4 && i14 == 2;
        boolean z8 = false;
        while (true) {
            if (i16 <= 0 || i11 <= 0) {
                i4 = i22;
                z = z8;
                break;
            }
            int i23 = ReverbSourceControl.DISCONNECT;
            int i24 = 0;
            int i25 = 0;
            long j2 = 0;
            while (i25 < childCount2) {
                int i26 = i22;
                c cVar4 = (c) getChildAt(i25).getLayoutParams();
                boolean z9 = z8;
                if (cVar4.d) {
                    int i27 = cVar4.b;
                    if (i27 < i23) {
                        j2 = 1 << i25;
                        i23 = i27;
                        i24 = 1;
                    } else if (i27 == i23) {
                        i24++;
                        j2 |= 1 << i25;
                    }
                }
                i25++;
                z8 = z9;
                i22 = i26;
            }
            i4 = i22;
            z = z8;
            j |= j2;
            if (i24 > i11) {
                break;
            }
            int i28 = i23 + 1;
            int i29 = 0;
            while (i29 < childCount2) {
                View childAt2 = getChildAt(i29);
                c cVar5 = (c) childAt2.getLayoutParams();
                int i30 = mode;
                int i31 = childMeasureSpec;
                int i32 = childCount2;
                long j3 = 1 << i29;
                if ((j2 & j3) != 0) {
                    if (z7 && cVar5.e) {
                        r1 = 1;
                        r1 = 1;
                        if (i11 == 1) {
                            childAt2.setPadding(i3 + i13, 0, i3, 0);
                        }
                    } else {
                        r1 = 1;
                    }
                    cVar5.b += r1;
                    cVar5.f = r1;
                    i11--;
                } else if (cVar5.b == i28) {
                    j |= j3;
                }
                i29++;
                childMeasureSpec = i31;
                mode = i30;
                childCount2 = i32;
            }
            i22 = i4;
            z8 = true;
        }
        int i33 = childMeasureSpec;
        int i34 = childCount2;
        boolean z10 = !z4 && i14 == 1;
        if (i11 <= 0 || j == 0 || (i11 >= i14 - 1 && !z10 && iMax <= 1)) {
            i5 = i34;
        } else {
            float fBitCount = Long.bitCount(j);
            if (!z10) {
                if ((j & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                int i35 = i34 - 1;
                if ((j & ((long) (1 << i35))) != 0 && !((c) getChildAt(i35).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i36 = fBitCount > 0.0f ? (int) ((i11 * i13) / fBitCount) : 0;
            i5 = i34;
            for (int i37 = 0; i37 < i5; i37++) {
                if ((j & ((long) (1 << i37))) != 0) {
                    View childAt3 = getChildAt(i37);
                    c cVar6 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar6.c = i36;
                        cVar6.f = true;
                        if (i37 == 0 && !cVar6.e) {
                            ((LinearLayout.LayoutParams) cVar6).leftMargin = (-i36) / 2;
                        }
                    } else if (cVar6.a) {
                        cVar6.c = i36;
                        cVar6.f = true;
                        ((LinearLayout.LayoutParams) cVar6).rightMargin = (-i36) / 2;
                    } else {
                        if (i37 != 0) {
                            ((LinearLayout.LayoutParams) cVar6).leftMargin = i36 / 2;
                        }
                        if (i37 != i5 - 1) {
                            ((LinearLayout.LayoutParams) cVar6).rightMargin = i36 / 2;
                        }
                    }
                    z = true;
                }
            }
        }
        if (z) {
            int i38 = 0;
            while (i38 < i5) {
                View childAt4 = getChildAt(i38);
                c cVar7 = (c) childAt4.getLayoutParams();
                if (cVar7.f) {
                    i6 = i33;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar7.b * i13) + cVar7.c, 1073741824), i6);
                } else {
                    i6 = i33;
                }
                i38++;
                i33 = i6;
            }
        }
        setMeasuredDimension(i20, mode != 1073741824 ? i4 : i21);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.f.r = z;
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.m = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        androidx.appcompat.widget.a aVar = this.f;
        androidx.appcompat.widget.a.d dVar = aVar.j;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            aVar.l = true;
            aVar.k = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.e = z;
    }

    public void setPopupTheme(int i) {
        if (this.d != i) {
            this.d = i;
            if (i == 0) {
                this.c = getContext();
            } else {
                this.c = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.a aVar) {
        this.f = aVar;
        aVar.i = this;
        this.b = aVar.d;
    }

    @Override // androidx.appcompat.widget.c, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ androidx.appcompat.widget.c.a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return d(layoutParams);
    }

    @Override // androidx.appcompat.widget.c, android.view.ViewGroup
    public final androidx.appcompat.widget.c.a generateDefaultLayoutParams() {
        c cVar = new c();
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.c, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.c, android.view.ViewGroup
    public final androidx.appcompat.widget.c.a generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public static class b implements j.a {
        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(f fVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(f fVar, boolean z) {
        }
    }
}
