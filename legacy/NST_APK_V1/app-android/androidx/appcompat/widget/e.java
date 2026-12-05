package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar.f;
import defpackage.C0099ay;
import defpackage.C0242ey;
import defpackage.C0548ni;
import defpackage.C0664qq;
import defpackage.C0808ur;
import defpackage.C0927y2;
import defpackage.Fx;
import defpackage.InterfaceC0613pb;
import defpackage.ViewOnClickListenerC0348hw;
import defpackage.Wv;

/* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class e implements InterfaceC0613pb {
    public final Toolbar a;
    public int b;
    public d c;
    public final View d;
    public Drawable e;
    public Drawable f;
    public final Drawable g;
    public boolean h;
    public CharSequence i;
    public final CharSequence j;
    public final CharSequence k;
    public Window.Callback l;
    public boolean m;
    public androidx.appcompat.widget.a n;
    public final int o;
    public final Drawable p;

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    public class a extends C0242ey {
        public boolean a = false;
        public final /* synthetic */ int b;

        public a(int i) {
            this.b = i;
        }

        @Override // defpackage.C0242ey, defpackage.InterfaceC0206dy
        public final void a(View view) {
            this.a = true;
        }

        @Override // defpackage.InterfaceC0206dy
        public final void b(View view) {
            if (this.a) {
                return;
            }
            e.this.a.setVisibility(this.b);
        }

        @Override // defpackage.C0242ey, defpackage.InterfaceC0206dy
        public final void c(View view) {
            e.this.a.setVisibility(0);
        }
    }

    public e(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.o = 0;
        this.a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        Wv wvE = Wv.e(toolbar.getContext(), null, C0664qq.a, 2130968583, 0);
        int i = 15;
        this.p = wvE.b(15);
        if (z) {
            TypedArray typedArray = wvE.b;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                setTitle(text);
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.j = text2;
                if ((this.b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableB = wvE.b(20);
            if (drawableB != null) {
                this.f = drawableB;
                s();
            }
            Drawable drawableB2 = wvE.b(17);
            if (drawableB2 != null) {
                setIcon(drawableB2);
            }
            if (this.g == null && (drawable = this.p) != null) {
                this.g = drawable;
                int i2 = this.b & 4;
                Toolbar toolbar2 = this.a;
                if (i2 != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            l(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.d;
                if (view != null && (this.b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.d = viewInflate;
                if (viewInflate != null && (this.b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                l(this.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                if (toolbar.u == null) {
                    toolbar.u = new C0808ur();
                }
                toolbar.u.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.m = resourceId2;
                C0927y2 c0927y2 = toolbar.c;
                if (c0927y2 != null) {
                    c0927y2.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.n = resourceId3;
                C0927y2 c0927y3 = toolbar.d;
                if (c0927y3 != null) {
                    c0927y3.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.p = toolbar.getNavigationIcon();
            } else {
                i = 11;
            }
            this.b = i;
        }
        wvE.f();
        if (2131820602 != this.o) {
            this.o = 2131820602;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i3 = this.o;
                this.k = i3 != 0 ? toolbar.getContext().getString(i3) : null;
                r();
            }
        }
        this.k = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC0348hw(this));
    }

    @Override // defpackage.InterfaceC0613pb
    public final void a(Menu menu, j.a aVar) {
        androidx.appcompat.widget.a aVar2 = this.n;
        Toolbar toolbar = this.a;
        if (aVar2 == null) {
            this.n = new androidx.appcompat.widget.a(toolbar.getContext());
        }
        androidx.appcompat.widget.a aVar3 = this.n;
        aVar3.f = aVar;
        f fVar = (f) menu;
        if (fVar == null && toolbar.b == null) {
            return;
        }
        toolbar.e();
        f fVar2 = toolbar.b.b;
        if (fVar2 == fVar) {
            return;
        }
        if (fVar2 != null) {
            fVar2.r(toolbar.M);
            fVar2.r(toolbar.N);
        }
        if (toolbar.N == null) {
            toolbar.N = toolbar.new f();
        }
        aVar3.r = true;
        if (fVar != null) {
            fVar.b(aVar3, toolbar.k);
            fVar.b(toolbar.N, toolbar.k);
        } else {
            aVar3.d(toolbar.k, null);
            toolbar.N.d(toolbar.k, null);
            aVar3.e();
            toolbar.N.e();
        }
        toolbar.b.setPopupTheme(toolbar.l);
        toolbar.b.setPresenter(aVar3);
        toolbar.M = aVar3;
        toolbar.t();
    }

    @Override // defpackage.InterfaceC0613pb
    public final boolean b() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.a.b;
        return (actionMenuView == null || (aVar = actionMenuView.f) == null || !aVar.k()) ? false : true;
    }

    @Override // defpackage.InterfaceC0613pb
    public final Context c() {
        return this.a.getContext();
    }

    @Override // defpackage.InterfaceC0613pb
    public final void collapseActionView() {
        Toolbar.f fVar = this.a.N;
        h hVar = fVar == null ? null : fVar.c;
        if (hVar != null) {
            hVar.collapseActionView();
        }
    }

    @Override // defpackage.InterfaceC0613pb
    public final void d() {
        this.m = true;
    }

    @Override // defpackage.InterfaceC0613pb
    public final boolean e() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.a.b;
        return (actionMenuView == null || (aVar = actionMenuView.f) == null || (aVar.v == null && !aVar.k())) ? false : true;
    }

    @Override // defpackage.InterfaceC0613pb
    public final boolean f() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.a.b;
        return (actionMenuView == null || (aVar = actionMenuView.f) == null || !aVar.f()) ? false : true;
    }

    @Override // defpackage.InterfaceC0613pb
    public final boolean g() {
        return this.a.s();
    }

    @Override // defpackage.InterfaceC0613pb
    public final CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // defpackage.InterfaceC0613pb
    public final boolean h() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.b) != null && actionMenuView.e;
    }

    @Override // defpackage.InterfaceC0613pb
    public final void i() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.a.b;
        if (actionMenuView == null || (aVar = actionMenuView.f) == null) {
            return;
        }
        aVar.f();
        androidx.appcompat.widget.a.C0016a c0016a = aVar.u;
        if (c0016a == null || !c0016a.b()) {
            return;
        }
        c0016a.j.dismiss();
    }

    @Override // defpackage.InterfaceC0613pb
    public final void j(int i) {
        this.a.setVisibility(i);
    }

    @Override // defpackage.InterfaceC0613pb
    public final boolean k() {
        Toolbar.f fVar = this.a.N;
        return (fVar == null || fVar.c == null) ? false : true;
    }

    @Override // defpackage.InterfaceC0613pb
    public final void l(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    r();
                }
                int i3 = this.b & 4;
                Toolbar toolbar = this.a;
                if (i3 != 0) {
                    Drawable drawable = this.g;
                    if (drawable == null) {
                        drawable = this.p;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                s();
            }
            int i4 = i2 & 8;
            Toolbar toolbar2 = this.a;
            if (i4 != 0) {
                if ((i & 8) != 0) {
                    toolbar2.setTitle(this.i);
                    toolbar2.setSubtitle(this.j);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.d) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    @Override // defpackage.InterfaceC0613pb
    public final void m() {
        d dVar = this.c;
        if (dVar != null) {
            ViewParent parent = dVar.getParent();
            Toolbar toolbar = this.a;
            if (parent == toolbar) {
                toolbar.removeView(this.c);
            }
        }
        this.c = null;
    }

    @Override // defpackage.InterfaceC0613pb
    public final int n() {
        return this.b;
    }

    @Override // defpackage.InterfaceC0613pb
    public final void o(int i) {
        this.f = i != 0 ? C0548ni.s(this.a.getContext(), i) : null;
        s();
    }

    @Override // defpackage.InterfaceC0613pb
    public final C0099ay p(int i, long j) {
        C0099ay c0099ayA = Fx.a(this.a);
        c0099ayA.a(i == 0 ? 1.0f : 0.0f);
        c0099ayA.c(j);
        c0099ayA.d(new a(i));
        return c0099ayA;
    }

    @Override // defpackage.InterfaceC0613pb
    public final void q(boolean z) {
        this.a.setCollapsible(z);
    }

    public final void r() {
        if ((this.b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.k);
            Toolbar toolbar = this.a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.o);
            } else {
                toolbar.setNavigationContentDescription(this.k);
            }
        }
    }

    public final void s() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f) == null) {
            drawable = this.e;
        }
        this.a.setLogo(drawable);
    }

    @Override // defpackage.InterfaceC0613pb
    public final void setIcon(int i) {
        setIcon(i != 0 ? C0548ni.s(this.a.getContext(), i) : null);
    }

    @Override // defpackage.InterfaceC0613pb
    public final void setTitle(CharSequence charSequence) {
        this.h = true;
        this.i = charSequence;
        if ((this.b & 8) != 0) {
            Toolbar toolbar = this.a;
            toolbar.setTitle(charSequence);
            if (this.h) {
                Fx.I(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.InterfaceC0613pb
    public final void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // defpackage.InterfaceC0613pb
    public final void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        this.i = charSequence;
        if ((this.b & 8) != 0) {
            Toolbar toolbar = this.a;
            toolbar.setTitle(charSequence);
            if (this.h) {
                Fx.I(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.InterfaceC0613pb
    public final void setIcon(Drawable drawable) {
        this.e = drawable;
        s();
    }
}
