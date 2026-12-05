package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.AbstractC0421k;
import defpackage.AbstractC0709s0;
import defpackage.C0310gu;
import defpackage.C0354i2;
import defpackage.C0382iw;
import defpackage.C0424k2;
import defpackage.C0456ky;
import defpackage.C0548ni;
import defpackage.C0664qq;
import defpackage.C0808ur;
import defpackage.C0927y2;
import defpackage.C0941yg;
import defpackage.Fl;
import defpackage.Fx;
import defpackage.InterfaceC0253f9;
import defpackage.InterfaceC0613pb;
import defpackage.Jn;
import defpackage.Ll;
import defpackage.Qk;
import defpackage.RunnableC0240ew;
import defpackage.V4;
import defpackage.Wv;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Toolbar extends ViewGroup {
    public ColorStateList A;
    public ColorStateList B;
    public boolean C;
    public boolean D;
    public final ArrayList<View> E;
    public final ArrayList<View> F;
    public final int[] G;
    public final Fl H;
    public ArrayList<MenuItem> I;
    public h J;
    public final a K;
    public androidx.appcompat.widget.e L;
    public androidx.appcompat.widget.a M;
    public f N;
    public j.a O;
    public androidx.appcompat.view.menu.f.a P;
    public boolean Q;
    public OnBackInvokedCallback R;
    public OnBackInvokedDispatcher S;
    public boolean T;
    public final b U;
    public ActionMenuView b;
    public C0927y2 c;
    public C0927y2 d;
    public C0354i2 e;
    public C0424k2 f;
    public final Drawable g;
    public final CharSequence h;
    public C0354i2 i;
    public View j;
    public Context k;
    public int l;
    public int m;
    public int n;
    public final int o;
    public final int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public C0808ur u;
    public int v;
    public int w;
    public final int x;
    public CharSequence y;
    public CharSequence z;

    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Toolbar.this.s();
        }
    }

    public class c implements androidx.appcompat.view.menu.f.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            androidx.appcompat.view.menu.f.a aVar = Toolbar.this.P;
            return aVar != null && aVar.a(fVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(androidx.appcompat.view.menu.f fVar) {
            Toolbar toolbar = Toolbar.this;
            androidx.appcompat.widget.a aVar = toolbar.b.f;
            if (aVar == null || !aVar.k()) {
                Iterator<Ll> it = toolbar.H.b.iterator();
                while (it.hasNext()) {
                    it.next().d();
                }
            }
            androidx.appcompat.view.menu.f.a aVar2 = toolbar.P;
            if (aVar2 != null) {
                aVar2.b(fVar);
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f fVar = Toolbar.this.N;
            androidx.appcompat.view.menu.h hVar = fVar == null ? null : fVar.c;
            if (hVar != null) {
                hVar.collapseActionView();
            }
        }
    }

    public static class e {
        public static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        public static OnBackInvokedCallback b(Runnable runnable) {
            runnable.getClass();
            return new Jn(runnable);
        }

        public static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        public static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public interface h {
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static g g(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof AbstractC0709s0.a) {
            return new g((AbstractC0709s0.a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i2 = 0; i2 < menu.size(); i2++) {
            arrayList.add(menu.getItem(i2));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C0310gu(getContext());
    }

    public static int i(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i2 = Build.VERSION.SDK_INT;
        return (i2 >= 17 ? Qk.a.b(marginLayoutParams) : marginLayoutParams.rightMargin) + (i2 >= 17 ? Qk.a.c(marginLayoutParams) : marginLayoutParams.leftMargin);
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i2) {
        boolean z = Fx.k(this) == 1;
        int childCount = getChildCount();
        int iA = C0941yg.a(i2, Fx.k(this));
        arrayList.clear();
        if (!z) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.b == 0 && r(childAt)) {
                    int i4 = gVar.a;
                    int iK = Fx.k(this);
                    int iA2 = C0941yg.a(i4, iK) & 7;
                    if (iA2 != 1 && iA2 != 3 && iA2 != 5) {
                        iA2 = iK == 1 ? 5 : 3;
                    }
                    if (iA2 == iA) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.b == 0 && r(childAt2)) {
                int i6 = gVar2.a;
                int iK2 = Fx.k(this);
                int iA3 = C0941yg.a(i6, iK2) & 7;
                if (iA3 != 1 && iA3 != 3 && iA3 != 5) {
                    iA3 = iK2 == 1 ? 5 : 3;
                }
                if (iA3 == iA) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        g gVarG;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarG = new g();
        } else {
            gVarG = !checkLayoutParams(layoutParams) ? g(layoutParams) : (g) layoutParams;
        }
        gVarG.b = 1;
        if (!z || this.j == null) {
            addView(view, gVarG);
        } else {
            view.setLayoutParams(gVarG);
            this.F.add(view);
        }
    }

    public final void c() {
        if (this.i == null) {
            C0354i2 c0354i2 = new C0354i2(getContext(), null, 2130969813);
            this.i = c0354i2;
            c0354i2.setImageDrawable(this.g);
            this.i.setContentDescription(this.h);
            g gVar = new g();
            gVar.a = (this.o & 112) | 8388611;
            gVar.b = 2;
            this.i.setLayoutParams(gVar);
            this.i.setOnClickListener(new d());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public final void d() {
        e();
        ActionMenuView actionMenuView = this.b;
        if (actionMenuView.b == null) {
            androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) actionMenuView.getMenu();
            if (this.N == null) {
                this.N = new f();
            }
            this.b.setExpandedActionViewsExclusive(true);
            fVar.b(this.N, this.k);
            t();
        }
    }

    public final void e() {
        if (this.b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.b = actionMenuView;
            actionMenuView.setPopupTheme(this.l);
            this.b.setOnMenuItemClickListener(this.K);
            ActionMenuView actionMenuView2 = this.b;
            j.a aVar = this.O;
            c cVar = new c();
            actionMenuView2.g = aVar;
            actionMenuView2.h = cVar;
            g gVar = new g();
            gVar.a = (this.o & 112) | 8388613;
            this.b.setLayoutParams(gVar);
            b(this.b, false);
        }
    }

    public final void f() {
        if (this.e == null) {
            this.e = new C0354i2(getContext(), null, 2130969813);
            g gVar = new g();
            gVar.a = (this.o & 112) | 8388611;
            this.e.setLayoutParams(gVar);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return g(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C0354i2 c0354i2 = this.i;
        if (c0354i2 != null) {
            return c0354i2.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C0354i2 c0354i2 = this.i;
        if (c0354i2 != null) {
            return c0354i2.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0808ur c0808ur = this.u;
        if (c0808ur != null) {
            return c0808ur.g ? c0808ur.a : c0808ur.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i2 = this.w;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0808ur c0808ur = this.u;
        if (c0808ur != null) {
            return c0808ur.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0808ur c0808ur = this.u;
        if (c0808ur != null) {
            return c0808ur.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0808ur c0808ur = this.u;
        if (c0808ur != null) {
            return c0808ur.g ? c0808ur.b : c0808ur.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i2 = this.v;
        return i2 != Integer.MIN_VALUE ? i2 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.f fVar;
        ActionMenuView actionMenuView = this.b;
        return (actionMenuView == null || (fVar = actionMenuView.b) == null || !fVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.w, 0));
    }

    public int getCurrentContentInsetLeft() {
        return Fx.k(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return Fx.k(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.v, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C0424k2 c0424k2 = this.f;
        if (c0424k2 != null) {
            return c0424k2.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C0424k2 c0424k2 = this.f;
        if (c0424k2 != null) {
            return c0424k2.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        d();
        return this.b.getMenu();
    }

    public View getNavButtonView() {
        return this.e;
    }

    public CharSequence getNavigationContentDescription() {
        C0354i2 c0354i2 = this.e;
        if (c0354i2 != null) {
            return c0354i2.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C0354i2 c0354i2 = this.e;
        if (c0354i2 != null) {
            return c0354i2.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.a getOuterActionMenuPresenter() {
        return this.M;
    }

    public Drawable getOverflowIcon() {
        d();
        return this.b.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.k;
    }

    public int getPopupTheme() {
        return this.l;
    }

    public CharSequence getSubtitle() {
        return this.z;
    }

    public final TextView getSubtitleTextView() {
        return this.d;
    }

    public CharSequence getTitle() {
        return this.y;
    }

    public int getTitleMarginBottom() {
        return this.t;
    }

    public int getTitleMarginEnd() {
        return this.r;
    }

    public int getTitleMarginStart() {
        return this.q;
    }

    public int getTitleMarginTop() {
        return this.s;
    }

    public final TextView getTitleTextView() {
        return this.c;
    }

    public InterfaceC0613pb getWrapper() {
        if (this.L == null) {
            this.L = new androidx.appcompat.widget.e(this, true);
        }
        return this.L;
    }

    public final int h(int i2, View view) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i3 = i2 > 0 ? (measuredHeight - i2) / 2 : 0;
        int i4 = gVar.a & 112;
        if (i4 != 16 && i4 != 48 && i4 != 80) {
            i4 = this.x & 112;
        }
        if (i4 == 48) {
            return getPaddingTop() - i3;
        }
        if (i4 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i3;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i5) {
            iMax = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i6 < i7) {
                iMax = Math.max(0, iMax - (i7 - i6));
            }
        }
        return paddingTop + iMax;
    }

    public void k(int i2) {
        getMenuInflater().inflate(i2, getMenu());
    }

    public final void l() {
        Iterator<MenuItem> it = this.I.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator<Ll> it2 = this.H.b.iterator();
        while (it2.hasNext()) {
            it2.next().b();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.I = currentMenuItems2;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.F.contains(view);
    }

    public final int n(View view, int i2, int i3, int[] iArr) {
        g gVar = (g) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i4) + i2;
        iArr[0] = Math.max(0, -i4);
        int iH = h(i3, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iH, iMax + measuredWidth, view.getMeasuredHeight() + iH);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin + iMax;
    }

    public final int o(View view, int i2, int i3, int[] iArr) {
        g gVar = (g) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i2 - Math.max(0, i4);
        iArr[1] = Math.max(0, -i4);
        int iH = h(i3, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iH, iMax, view.getMeasuredHeight() + iH);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.U);
        t();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.D = false;
        }
        if (!this.D) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.D = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.D = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027c  */
    /* JADX WARN: Code duplicated, block: B:102:0x027f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0291 A[LOOP:0: B:104:0x028f->B:105:0x0291, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02ad A[LOOP:1: B:107:0x02ab->B:108:0x02ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02cd A[LOOP:2: B:110:0x02cb->B:111:0x02cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x030e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0310  */
    /* JADX WARN: Code duplicated, block: B:117:0x0314  */
    /* JADX WARN: Code duplicated, block: B:120:0x031b A[LOOP:3: B:119:0x0319->B:120:0x031b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x012b  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0132  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0179  */
    /* JADX WARN: Code duplicated, block: B:70:0x017b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0186  */
    /* JADX WARN: Code duplicated, block: B:74:0x0192  */
    /* JADX WARN: Code duplicated, block: B:75:0x019e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x0212  */
    /* JADX WARN: Code duplicated, block: B:89:0x0215  */
    /* JADX WARN: Code duplicated, block: B:90:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x021d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0221  */
    /* JADX WARN: Code duplicated, block: B:96:0x0234  */
    /* JADX WARN: Code duplicated, block: B:97:0x0257  */
    /* JADX WARN: Code duplicated, block: B:99:0x025a  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int iN;
        int iO;
        int iMax;
        int iMin;
        boolean zR;
        boolean zR2;
        int measuredHeight;
        C0927y2 c0927y2;
        C0927y2 c0927y3;
        g gVar;
        g gVar2;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList<View> arrayList;
        int size;
        int iN2;
        int i18;
        int i19;
        int size2;
        int i20;
        int size3;
        int i21;
        int i22;
        int i23;
        int measuredWidth;
        int i24;
        int i25;
        int i26;
        int size4;
        boolean z3 = Fx.k(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i27 = width - paddingRight;
        int[] iArr = this.G;
        iArr[1] = 0;
        iArr[0] = 0;
        int iL = Fx.l(this);
        int iMin2 = iL >= 0 ? Math.min(iL, i5 - i3) : 0;
        if (r(this.e)) {
            if (z3) {
                iO = o(this.e, i27, iMin2, iArr);
                iN = paddingLeft;
            } else {
                iN = n(this.e, paddingLeft, iMin2, iArr);
            }
            if (r(this.i)) {
                if (z3) {
                    iO = o(this.i, iO, iMin2, iArr);
                } else {
                    iN = n(this.i, iN, iMin2, iArr);
                }
            }
            if (r(this.b)) {
                if (z3) {
                    iN = n(this.b, iN, iMin2, iArr);
                } else {
                    iO = o(this.b, iO, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iN);
            iArr[1] = Math.max(0, currentContentInsetRight - (i27 - iO));
            iMax = Math.max(iN, currentContentInsetLeft);
            iMin = Math.min(iO, i27 - currentContentInsetRight);
            if (r(this.j)) {
                if (z3) {
                    iMin = o(this.j, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.j, iMax, iMin2, iArr);
                }
            }
            if (r(this.f)) {
                if (z3) {
                    iMin = o(this.f, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.f, iMax, iMin2, iArr);
                }
            }
            zR = r(this.c);
            zR2 = r(this.d);
            if (zR) {
                g gVar3 = (g) this.c.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin + this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar3).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zR2) {
                g gVar4 = (g) this.d.getLayoutParams();
                measuredHeight += this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).topMargin + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin;
            }
            if (!zR || zR2) {
                if (zR) {
                    c0927y2 = this.c;
                } else {
                    c0927y2 = this.d;
                }
                if (zR2) {
                    c0927y3 = this.d;
                } else {
                    c0927y3 = this.c;
                }
                gVar = (g) c0927y2.getLayoutParams();
                gVar2 = (g) c0927y3.getLayoutParams();
                z2 = (!zR && this.c.getMeasuredWidth() > 0) || (zR2 && this.d.getMeasuredWidth() > 0);
                i6 = this.x & 112;
                i7 = paddingLeft;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.s;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.s;
                    if (iMax2 < i14) {
                        iMax2 = i14;
                    } else {
                        i15 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i17 = this.t;
                        if (i15 < i16 + i17) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.t) - measuredHeight;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.q;
                    } else {
                        i11 = 0;
                    }
                    int i28 = i11 - iArr[1];
                    iMin -= Math.max(0, i28);
                    iArr[1] = Math.max(0, -i28);
                    if (zR) {
                        g gVar5 = (g) this.c.getLayoutParams();
                        int measuredWidth2 = iMin - this.c.getMeasuredWidth();
                        int measuredHeight2 = this.c.getMeasuredHeight() + paddingTop;
                        this.c.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth2 - this.r;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zR2) {
                        int i29 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.d.getLayoutParams())).topMargin;
                        this.d.layout(iMin - this.d.getMeasuredWidth(), i29, iMin, this.d.getMeasuredHeight() + i29);
                        i13 = iMin - this.r;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                } else {
                    if (z2) {
                        i8 = this.q;
                    } else {
                        i8 = 0;
                    }
                    int i30 = i8 - iArr[0];
                    iMax += Math.max(0, i30);
                    iArr[0] = Math.max(0, -i30);
                    if (zR) {
                        g gVar6 = (g) this.c.getLayoutParams();
                        int measuredWidth3 = this.c.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.c.getMeasuredHeight() + paddingTop;
                        this.c.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i9 = measuredWidth3 + this.r;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zR2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.d.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.d.getMeasuredWidth() + iMax;
                        this.d.layout(iMax, i31, measuredWidth4, this.d.getMeasuredHeight() + i31);
                        i10 = measuredWidth4 + this.r;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
            } else {
                i7 = paddingLeft;
                iMin2 = iMin2;
            }
            arrayList = this.E;
            a(arrayList, 3);
            size = arrayList.size();
            iN2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iN2 = n(arrayList.get(i18), iN2, iMin2, iArr);
            }
            i19 = iMin2;
            a(arrayList, 5);
            size2 = arrayList.size();
            for (i20 = 0; i20 < size2; i20++) {
                iMin = o(arrayList.get(i20), iMin, i19, iArr);
            }
            a(arrayList, 1);
            int i32 = iArr[0];
            int i33 = iArr[1];
            size3 = arrayList.size();
            i21 = i33;
            i22 = i32;
            i23 = 0;
            measuredWidth = 0;
            while (i23 < size3) {
                View view = arrayList.get(i23);
                g gVar7 = (g) view.getLayoutParams();
                int i34 = ((ViewGroup.MarginLayoutParams) gVar7).leftMargin - i22;
                int i35 = ((ViewGroup.MarginLayoutParams) gVar7).rightMargin - i21;
                int iMax3 = Math.max(0, i34);
                int iMax4 = Math.max(0, i35);
                int iMax5 = Math.max(0, -i34);
                int iMax6 = Math.max(0, -i35);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i23++;
                i21 = iMax6;
                i22 = iMax5;
            }
            i25 = ((((width - i7) - paddingRight) / 2) + i7) - (measuredWidth / 2);
            i26 = measuredWidth + i25;
            if (i25 >= iN2) {
                if (i26 > iMin) {
                    iN2 = i25 - (i26 - iMin);
                } else {
                    iN2 = i25;
                }
            }
            size4 = arrayList.size();
            for (i24 = 0; i24 < size4; i24++) {
                iN2 = n(arrayList.get(i24), iN2, i19, iArr);
            }
            arrayList.clear();
        }
        iN = paddingLeft;
        iO = i27;
        if (r(this.i)) {
            if (z3) {
                iO = o(this.i, iO, iMin2, iArr);
            } else {
                iN = n(this.i, iN, iMin2, iArr);
            }
        }
        if (r(this.b)) {
            if (z3) {
                iN = n(this.b, iN, iMin2, iArr);
            } else {
                iO = o(this.b, iO, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iN);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i27 - iO));
        iMax = Math.max(iN, currentContentInsetLeft2);
        iMin = Math.min(iO, i27 - currentContentInsetRight2);
        if (r(this.j)) {
            if (z3) {
                iMin = o(this.j, iMin, iMin2, iArr);
            } else {
                iMax = n(this.j, iMax, iMin2, iArr);
            }
        }
        if (r(this.f)) {
            if (z3) {
                iMin = o(this.f, iMin, iMin2, iArr);
            } else {
                iMax = n(this.f, iMax, iMin2, iArr);
            }
        }
        zR = r(this.c);
        zR2 = r(this.d);
        if (zR) {
            g gVar8 = (g) this.c.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin + this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zR2) {
            g gVar9 = (g) this.d.getLayoutParams();
            measuredHeight += this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar9).topMargin + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin;
        }
        if (zR) {
            if (zR) {
                c0927y2 = this.c;
            } else {
                c0927y2 = this.d;
            }
            if (zR2) {
                c0927y3 = this.d;
            } else {
                c0927y3 = this.c;
            }
            gVar = (g) c0927y2.getLayoutParams();
            gVar2 = (g) c0927y3.getLayoutParams();
            if (zR) {
            }
            i6 = this.x & 112;
            i7 = paddingLeft;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.s;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.s;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i17 = this.t;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.t) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i11 = this.q;
                } else {
                    i11 = 0;
                }
                int i210 = i11 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zR) {
                    g gVar10 = (g) this.c.getLayoutParams();
                    int measuredWidth5 = iMin - this.c.getMeasuredWidth();
                    int measuredHeight4 = this.c.getMeasuredHeight() + paddingTop;
                    this.c.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth5 - this.r;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zR2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.d.getLayoutParams())).topMargin;
                    this.d.layout(iMin - this.d.getMeasuredWidth(), i211, iMin, this.d.getMeasuredHeight() + i211);
                    i13 = iMin - this.r;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
            } else {
                if (z2) {
                    i8 = this.q;
                } else {
                    i8 = 0;
                }
                int i36 = i8 - iArr[0];
                iMax += Math.max(0, i36);
                iArr[0] = Math.max(0, -i36);
                if (zR) {
                    g gVar11 = (g) this.c.getLayoutParams();
                    int measuredWidth6 = this.c.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.c.getMeasuredHeight() + paddingTop;
                    this.c.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i9 = measuredWidth6 + this.r;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zR2) {
                    int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.d.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.d.getMeasuredWidth() + iMax;
                    this.d.layout(iMax, i37, measuredWidth7, this.d.getMeasuredHeight() + i37);
                    i10 = measuredWidth7 + this.r;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zR) {
                c0927y2 = this.c;
            } else {
                c0927y2 = this.d;
            }
            if (zR2) {
                c0927y3 = this.d;
            } else {
                c0927y3 = this.c;
            }
            gVar = (g) c0927y2.getLayoutParams();
            gVar2 = (g) c0927y3.getLayoutParams();
            if (zR) {
            }
            i6 = this.x & 112;
            i7 = paddingLeft;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.s;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.s;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i17 = this.t;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.t) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i11 = this.q;
                } else {
                    i11 = 0;
                }
                int i212 = i11 - iArr[1];
                iMin -= Math.max(0, i212);
                iArr[1] = Math.max(0, -i212);
                if (zR) {
                    g gVar12 = (g) this.c.getLayoutParams();
                    int measuredWidth8 = iMin - this.c.getMeasuredWidth();
                    int measuredHeight6 = this.c.getMeasuredHeight() + paddingTop;
                    this.c.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth8 - this.r;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zR2) {
                    int i213 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.d.getLayoutParams())).topMargin;
                    this.d.layout(iMin - this.d.getMeasuredWidth(), i213, iMin, this.d.getMeasuredHeight() + i213);
                    i13 = iMin - this.r;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
            } else {
                if (z2) {
                    i8 = this.q;
                } else {
                    i8 = 0;
                }
                int i38 = i8 - iArr[0];
                iMax += Math.max(0, i38);
                iArr[0] = Math.max(0, -i38);
                if (zR) {
                    g gVar13 = (g) this.c.getLayoutParams();
                    int measuredWidth9 = this.c.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.c.getMeasuredHeight() + paddingTop;
                    this.c.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i9 = measuredWidth9 + this.r;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar13).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zR2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.d.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.d.getMeasuredWidth() + iMax;
                    this.d.layout(iMax, i39, measuredWidth10, this.d.getMeasuredHeight() + i39);
                    i10 = measuredWidth10 + this.r;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        arrayList = this.E;
        a(arrayList, 3);
        size = arrayList.size();
        iN2 = iMax;
        while (i18 < size) {
            iN2 = n(arrayList.get(i18), iN2, iMin2, iArr);
        }
        i19 = iMin2;
        a(arrayList, 5);
        size2 = arrayList.size();
        while (i20 < size2) {
            iMin = o(arrayList.get(i20), iMin, i19, iArr);
        }
        a(arrayList, 1);
        int i310 = iArr[0];
        int i311 = iArr[1];
        size3 = arrayList.size();
        i21 = i311;
        i22 = i310;
        i23 = 0;
        measuredWidth = 0;
        while (i23 < size3) {
            View view2 = arrayList.get(i23);
            g gVar14 = (g) view2.getLayoutParams();
            int i312 = ((ViewGroup.MarginLayoutParams) gVar14).leftMargin - i22;
            int i313 = ((ViewGroup.MarginLayoutParams) gVar14).rightMargin - i21;
            int iMax7 = Math.max(0, i312);
            int iMax8 = Math.max(0, i313);
            int iMax9 = Math.max(0, -i312);
            int iMax10 = Math.max(0, -i313);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i23++;
            i21 = iMax10;
            i22 = iMax9;
        }
        i25 = ((((width - i7) - paddingRight) / 2) + i7) - (measuredWidth / 2);
        i26 = measuredWidth + i25;
        if (i25 >= iN2) {
            if (i26 > iMin) {
                iN2 = i25 - (i26 - iMin);
            } else {
                iN2 = i25;
            }
        }
        size4 = arrayList.size();
        while (i24 < size4) {
            iN2 = n(arrayList.get(i24), iN2, i19, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        int iMax;
        int iCombineMeasuredStates;
        int i5;
        int iCombineMeasuredStates2;
        int iMax2;
        int iJ;
        boolean zA = C0456ky.a(this);
        int i6 = !zA ? 1 : 0;
        int i7 = 0;
        if (r(this.e)) {
            q(this.e, i2, 0, i3, this.p);
            i4 = i(this.e) + this.e.getMeasuredWidth();
            iMax = Math.max(0, j(this.e) + this.e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.e.getMeasuredState());
        } else {
            i4 = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (r(this.i)) {
            q(this.i, i2, 0, i3, this.p);
            i4 = i(this.i) + this.i.getMeasuredWidth();
            iMax = Math.max(iMax, j(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, i4);
        int iMax4 = Math.max(0, currentContentInsetStart - i4);
        int[] iArr = this.G;
        iArr[zA ? 1 : 0] = iMax4;
        if (r(this.b)) {
            q(this.b, i2, iMax3, i3, this.p);
            i5 = i(this.b) + this.b.getMeasuredWidth();
            iMax = Math.max(iMax, j(this.b) + this.b.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.b.getMeasuredState());
        } else {
            i5 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, i5);
        iArr[i6] = Math.max(0, currentContentInsetEnd - i5);
        if (r(this.j)) {
            iMax5 += p(this.j, i2, iMax5, i3, 0, iArr);
            iMax = Math.max(iMax, j(this.j) + this.j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.j.getMeasuredState());
        }
        if (r(this.f)) {
            iMax5 += p(this.f, i2, iMax5, i3, 0, iArr);
            iMax = Math.max(iMax, j(this.f) + this.f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (((g) childAt.getLayoutParams()).b == 0 && r(childAt)) {
                iMax5 += p(childAt, i2, iMax5, i3, 0, iArr);
                iMax = Math.max(iMax, j(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i9 = this.s + this.t;
        int i10 = this.q + this.r;
        if (r(this.c)) {
            p(this.c, i2, iMax5 + i10, i3, i9, iArr);
            int i11 = i(this.c) + this.c.getMeasuredWidth();
            iJ = j(this.c) + this.c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
            iMax2 = i11;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            iJ = 0;
        }
        if (r(this.d)) {
            iMax2 = Math.max(iMax2, p(this.d, i2, iMax5 + i10, i3, iJ + i9, iArr));
            iJ += j(this.d) + this.d.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.d.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iJ);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i2, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, iCombineMeasuredStates2 << 16);
        if (!this.Q) {
            i7 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i7 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i7);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.b);
        ActionMenuView actionMenuView = this.b;
        androidx.appcompat.view.menu.f fVar = actionMenuView != null ? actionMenuView.b : null;
        int i2 = iVar.d;
        if (i2 != 0 && this.N != null && fVar != null && (menuItemFindItem = fVar.findItem(i2)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.e) {
            b bVar = this.U;
            removeCallbacks(bVar);
            post(bVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i2);
        }
        if (this.u == null) {
            this.u = new C0808ur();
        }
        C0808ur c0808ur = this.u;
        boolean z = i2 == 1;
        if (z == c0808ur.g) {
            return;
        }
        c0808ur.g = z;
        if (!c0808ur.h) {
            c0808ur.a = c0808ur.e;
            c0808ur.b = c0808ur.f;
            return;
        }
        if (z) {
            int i3 = c0808ur.d;
            if (i3 == Integer.MIN_VALUE) {
                i3 = c0808ur.e;
            }
            c0808ur.a = i3;
            int i4 = c0808ur.c;
            if (i4 == Integer.MIN_VALUE) {
                i4 = c0808ur.f;
            }
            c0808ur.b = i4;
            return;
        }
        int i5 = c0808ur.c;
        if (i5 == Integer.MIN_VALUE) {
            i5 = c0808ur.e;
        }
        c0808ur.a = i5;
        int i6 = c0808ur.d;
        if (i6 == Integer.MIN_VALUE) {
            i6 = c0808ur.f;
        }
        c0808ur.b = i6;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.widget.a aVar;
        androidx.appcompat.view.menu.h hVar;
        i iVar = new i(super.onSaveInstanceState());
        f fVar = this.N;
        if (fVar != null && (hVar = fVar.c) != null) {
            iVar.d = hVar.a;
        }
        ActionMenuView actionMenuView = this.b;
        iVar.e = (actionMenuView == null || (aVar = actionMenuView.f) == null || !aVar.k()) ? false : true;
        return iVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    public final int p(View view, int i2, int i3, int i4, int i5, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i6 = marginLayoutParams.leftMargin - iArr[0];
        int i7 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i7) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i6);
        iArr[1] = Math.max(0, -i7);
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + iMax + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void q(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean s() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.b;
        return (actionMenuView == null || (aVar = actionMenuView.f) == null || !aVar.l()) ? false : true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.T != z) {
            this.T = z;
            t();
        }
    }

    public void setCollapseContentDescription(int i2) {
        setCollapseContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setCollapseIcon(int i2) {
        setCollapseIcon(C0548ni.s(getContext(), i2));
    }

    public void setCollapsible(boolean z) {
        this.Q = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i2) {
        if (i2 < 0) {
            i2 = Graphics3D.COMMAND_END;
        }
        if (i2 != this.w) {
            this.w = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i2) {
        if (i2 < 0) {
            i2 = Graphics3D.COMMAND_END;
        }
        if (i2 != this.v) {
            this.v = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i2) {
        setLogo(C0548ni.s(getContext(), i2));
    }

    public void setLogoDescription(int i2) {
        setLogoDescription(getContext().getText(i2));
    }

    public void setNavigationContentDescription(int i2) {
        setNavigationContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setNavigationIcon(int i2) {
        setNavigationIcon(C0548ni.s(getContext(), i2));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.J = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        d();
        this.b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i2) {
        if (this.l != i2) {
            this.l = i2;
            if (i2 == 0) {
                this.k = getContext();
            } else {
                this.k = new ContextThemeWrapper(getContext(), i2);
            }
        }
    }

    public void setSubtitle(int i2) {
        setSubtitle(getContext().getText(i2));
    }

    public void setSubtitleTextColor(int i2) {
        setSubtitleTextColor(ColorStateList.valueOf(i2));
    }

    public void setTitle(int i2) {
        setTitle(getContext().getText(i2));
    }

    public void setTitleMarginBottom(int i2) {
        this.t = i2;
        requestLayout();
    }

    public void setTitleMarginEnd(int i2) {
        this.r = i2;
        requestLayout();
    }

    public void setTitleMarginStart(int i2) {
        this.q = i2;
        requestLayout();
    }

    public void setTitleMarginTop(int i2) {
        this.s = i2;
        requestLayout();
    }

    public void setTitleTextColor(int i2) {
        setTitleTextColor(ColorStateList.valueOf(i2));
    }

    public final void t() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            f fVar = this.N;
            boolean z = (fVar == null || fVar.c == null || onBackInvokedDispatcherA == null || !Fx.s(this) || !this.T) ? false : true;
            if (z && this.S == null) {
                if (this.R == null) {
                    this.R = e.b(new RunnableC0240ew(0, this));
                }
                e.c(onBackInvokedDispatcherA, this.R);
                this.S = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.S) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.R);
            this.S = null;
        }
    }

    public static class g extends AbstractC0709s0.a {
        public int b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = 0;
        }

        public g() {
            this.b = 0;
            this.a = 8388627;
        }

        public g(g gVar) {
            super((AbstractC0709s0.a) gVar);
            this.b = 0;
            this.b = gVar.b;
        }

        public g(AbstractC0709s0.a aVar) {
            super(aVar);
            this.b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, 2130969814);
        this.x = 8388627;
        this.E = new ArrayList<>();
        this.F = new ArrayList<>();
        this.G = new int[2];
        this.H = new Fl(new V4(23, this));
        this.I = new ArrayList<>();
        this.K = new a();
        this.U = new b();
        Context context2 = getContext();
        int[] iArr = C0664qq.y;
        Wv wvE = Wv.e(context2, attributeSet, iArr, 2130969814, 0);
        Fx.F(this, context, iArr, attributeSet, wvE.b, 2130969814);
        TypedArray typedArray = wvE.b;
        this.m = typedArray.getResourceId(28, 0);
        this.n = typedArray.getResourceId(19, 0);
        this.x = typedArray.getInteger(0, 8388627);
        this.o = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.t = dimensionPixelOffset;
        this.s = dimensionPixelOffset;
        this.r = dimensionPixelOffset;
        this.q = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.q = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.r = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.s = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.t = dimensionPixelOffset5;
        }
        this.p = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Graphics3D.COMMAND_END);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Graphics3D.COMMAND_END);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        if (this.u == null) {
            this.u = new C0808ur();
        }
        C0808ur c0808ur = this.u;
        c0808ur.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c0808ur.e = dimensionPixelSize;
            c0808ur.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c0808ur.f = dimensionPixelSize2;
            c0808ur.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c0808ur.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.v = typedArray.getDimensionPixelOffset(10, Graphics3D.COMMAND_END);
        this.w = typedArray.getDimensionPixelOffset(6, Graphics3D.COMMAND_END);
        this.g = wvE.b(4);
        this.h = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.k = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableB = wvE.b(16);
        if (drawableB != null) {
            setNavigationIcon(drawableB);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableB2 = wvE.b(11);
        if (drawableB2 != null) {
            setLogo(drawableB2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(wvE.a(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(wvE.a(20));
        }
        if (typedArray.hasValue(14)) {
            k(typedArray.getResourceId(14, 0));
        }
        wvE.f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C0354i2 c0354i2 = this.i;
        if (c0354i2 != null) {
            c0354i2.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.i.setImageDrawable(drawable);
        } else {
            C0354i2 c0354i2 = this.i;
            if (c0354i2 != null) {
                c0354i2.setImageDrawable(this.g);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f == null) {
                this.f = new C0424k2(getContext());
            }
            if (!m(this.f)) {
                b(this.f, true);
            }
        } else {
            C0424k2 c0424k2 = this.f;
            if (c0424k2 != null && m(c0424k2)) {
                removeView(this.f);
                this.F.remove(this.f);
            }
        }
        C0424k2 c0424k3 = this.f;
        if (c0424k3 != null) {
            c0424k3.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f == null) {
            this.f = new C0424k2(getContext());
        }
        C0424k2 c0424k2 = this.f;
        if (c0424k2 != null) {
            c0424k2.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        C0354i2 c0354i2 = this.e;
        if (c0354i2 != null) {
            c0354i2.setContentDescription(charSequence);
            C0382iw.a(this.e, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.e)) {
                b(this.e, true);
            }
        } else {
            C0354i2 c0354i2 = this.e;
            if (c0354i2 != null && m(c0354i2)) {
                removeView(this.e);
                this.F.remove(this.e);
            }
        }
        C0354i2 c0354i3 = this.e;
        if (c0354i3 != null) {
            c0354i3.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0927y2 c0927y2 = this.d;
            if (c0927y2 != null && m(c0927y2)) {
                removeView(this.d);
                this.F.remove(this.d);
            }
        } else {
            if (this.d == null) {
                Context context = getContext();
                C0927y2 c0927y3 = new C0927y2(context, null);
                this.d = c0927y3;
                c0927y3.setSingleLine();
                this.d.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.n;
                if (i2 != 0) {
                    this.d.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.d.setTextColor(colorStateList);
                }
            }
            if (!m(this.d)) {
                b(this.d, true);
            }
        }
        C0927y2 c0927y4 = this.d;
        if (c0927y4 != null) {
            c0927y4.setText(charSequence);
        }
        this.z = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        C0927y2 c0927y2 = this.d;
        if (c0927y2 != null) {
            c0927y2.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0927y2 c0927y2 = this.c;
            if (c0927y2 != null && m(c0927y2)) {
                removeView(this.c);
                this.F.remove(this.c);
            }
        } else {
            if (this.c == null) {
                Context context = getContext();
                C0927y2 c0927y3 = new C0927y2(context, null);
                this.c = c0927y3;
                c0927y3.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.m;
                if (i2 != 0) {
                    this.c.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!m(this.c)) {
                b(this.c, true);
            }
        }
        C0927y2 c0927y4 = this.c;
        if (c0927y4 != null) {
            c0927y4.setText(charSequence);
        }
        this.y = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        C0927y2 c0927y2 = this.c;
        if (c0927y2 != null) {
            c0927y2.setTextColor(colorStateList);
        }
    }

    public static class i extends AbstractC0421k {
        public static final Parcelable.Creator<i> CREATOR = new a();
        public int d;
        public boolean e;

        public class a implements Parcelable.ClassLoaderCreator<i> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new i[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = parcel.readInt();
            this.e = parcel.readInt() != 0;
        }

        @Override // defpackage.AbstractC0421k, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public class f implements j {
        public androidx.appcompat.view.menu.f b;
        public androidx.appcompat.view.menu.h c;

        public f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean c(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            KeyEvent.Callback callback = toolbar.j;
            if (callback instanceof InterfaceC0253f9) {
                ((InterfaceC0253f9) callback).onActionViewCollapsed();
            }
            toolbar.removeView(toolbar.j);
            toolbar.removeView(toolbar.i);
            toolbar.j = null;
            ArrayList<View> arrayList = toolbar.F;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                toolbar.addView(arrayList.get(size));
            }
            arrayList.clear();
            this.c = null;
            toolbar.requestLayout();
            hVar.C = false;
            hVar.n.p(false);
            toolbar.t();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void d(Context context, androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.h hVar;
            androidx.appcompat.view.menu.f fVar2 = this.b;
            if (fVar2 != null && (hVar = this.c) != null) {
                fVar2.d(hVar);
            }
            this.b = fVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void e() {
            if (this.c != null) {
                androidx.appcompat.view.menu.f fVar = this.b;
                if (fVar != null) {
                    int size = fVar.f.size();
                    for (int i = 0; i < size; i++) {
                        if (this.b.getItem(i) == this.c) {
                            return;
                        }
                    }
                }
                c(this.c);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean g(m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean h() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public final boolean j(androidx.appcompat.view.menu.h hVar) {
            Toolbar toolbar = Toolbar.this;
            toolbar.c();
            ViewParent parent = toolbar.i.getParent();
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.i);
                }
                toolbar.addView(toolbar.i);
            }
            View actionView = hVar.getActionView();
            toolbar.j = actionView;
            this.c = hVar;
            ViewParent parent2 = actionView.getParent();
            if (parent2 != toolbar) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar.j);
                }
                g gVar = new g();
                gVar.a = (toolbar.o & 112) | 8388611;
                gVar.b = 2;
                toolbar.j.setLayoutParams(gVar);
                toolbar.addView(toolbar.j);
            }
            for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = toolbar.getChildAt(childCount);
                if (((g) childAt.getLayoutParams()).b != 2 && childAt != toolbar.b) {
                    toolbar.removeViewAt(childCount);
                    toolbar.F.add(childAt);
                }
            }
            toolbar.requestLayout();
            hVar.C = true;
            hVar.n.p(false);
            KeyEvent.Callback callback = toolbar.j;
            if (callback instanceof InterfaceC0253f9) {
                ((InterfaceC0253f9) callback).onActionViewExpanded();
            }
            toolbar.t();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z) {
        }
    }
}
