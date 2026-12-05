package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: WindowDecorActionBar.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Oy extends AbstractC0709s0 implements ActionBarOverlayLayout.d {
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public InterfaceC0613pb e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public d i;
    public d j;
    public AbstractC0889x0.a k;
    public boolean l;
    public final ArrayList<AbstractC0709s0.b> m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public C0171cy t;
    public boolean u;
    public boolean v;
    public final a w;
    public final b x;
    public final c y;
    public static final AccelerateInterpolator z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class a extends C0242ey {
        public a() {
        }

        @Override // defpackage.InterfaceC0206dy
        public final void b(View view) {
            View view2;
            Oy oy = Oy.this;
            if (oy.o && (view2 = oy.g) != null) {
                view2.setTranslationY(0.0f);
                oy.d.setTranslationY(0.0f);
            }
            oy.d.setVisibility(8);
            oy.d.setTransitioning(false);
            oy.t = null;
            AbstractC0889x0.a aVar = oy.k;
            if (aVar != null) {
                aVar.c(oy.j);
                oy.j = null;
                oy.k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = oy.c;
            if (actionBarOverlayLayout != null) {
                Fx.E(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class b extends C0242ey {
        public b() {
        }

        @Override // defpackage.InterfaceC0206dy
        public final void b(View view) {
            Oy oy = Oy.this;
            oy.t = null;
            oy.d.requestLayout();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class c implements InterfaceC0278fy {
        public c() {
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class d extends AbstractC0889x0 implements f.a {
        public final Context d;
        public final f e;
        public AbstractC0889x0.a f;
        public WeakReference<View> g;

        public d(Context context, U1.f fVar) {
            this.d = context;
            this.f = fVar;
            f fVar2 = new f(context);
            fVar2.l = 1;
            this.e = fVar2;
            fVar2.e = this;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(f fVar, MenuItem menuItem) {
            AbstractC0889x0.a aVar = this.f;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(f fVar) {
            if (this.f == null) {
                return;
            }
            i();
            androidx.appcompat.widget.a aVar = Oy.this.f.e;
            if (aVar != null) {
                aVar.l();
            }
        }

        @Override // defpackage.AbstractC0889x0
        public final void c() {
            Oy oy = Oy.this;
            if (oy.i != this) {
                return;
            }
            boolean z = oy.p;
            boolean z2 = oy.q;
            if (z || z2) {
                oy.j = this;
                oy.k = this.f;
            } else {
                this.f.c(this);
            }
            this.f = null;
            oy.u(false);
            ActionBarContextView actionBarContextView = oy.f;
            if (actionBarContextView.l == null) {
                actionBarContextView.h();
            }
            oy.c.setHideOnContentScrollEnabled(oy.v);
            oy.i = null;
        }

        @Override // defpackage.AbstractC0889x0
        public final View d() {
            WeakReference<View> weakReference = this.g;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // defpackage.AbstractC0889x0
        public final f e() {
            return this.e;
        }

        @Override // defpackage.AbstractC0889x0
        public final MenuInflater f() {
            return new C0310gu(this.d);
        }

        @Override // defpackage.AbstractC0889x0
        public final CharSequence g() {
            return Oy.this.f.getSubtitle();
        }

        @Override // defpackage.AbstractC0889x0
        public final CharSequence h() {
            return Oy.this.f.getTitle();
        }

        @Override // defpackage.AbstractC0889x0
        public final void i() {
            if (Oy.this.i != this) {
                return;
            }
            f fVar = this.e;
            fVar.x();
            try {
                this.f.b(this, fVar);
            } finally {
                fVar.w();
            }
        }

        @Override // defpackage.AbstractC0889x0
        public final boolean j() {
            return Oy.this.f.t;
        }

        @Override // defpackage.AbstractC0889x0
        public final void k(View view) {
            Oy.this.f.setCustomView(view);
            this.g = new WeakReference<>(view);
        }

        @Override // defpackage.AbstractC0889x0
        public final void l(int i) {
            m(Oy.this.a.getResources().getString(i));
        }

        @Override // defpackage.AbstractC0889x0
        public final void m(CharSequence charSequence) {
            Oy.this.f.setSubtitle(charSequence);
        }

        @Override // defpackage.AbstractC0889x0
        public final void n(int i) {
            o(Oy.this.a.getResources().getString(i));
        }

        @Override // defpackage.AbstractC0889x0
        public final void o(CharSequence charSequence) {
            Oy.this.f.setTitle(charSequence);
        }

        @Override // defpackage.AbstractC0889x0
        public final void p(boolean z) {
            this.c = z;
            Oy.this.f.setTitleOptional(z);
        }
    }

    public Oy(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList<>();
        this.n = 0;
        this.o = true;
        this.s = true;
        this.w = new a();
        this.x = new b();
        this.y = new c();
        View decorView = activity.getWindow().getDecorView();
        v(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    @Override // defpackage.AbstractC0709s0
    public final boolean b() {
        InterfaceC0613pb interfaceC0613pb = this.e;
        if (interfaceC0613pb == null || !interfaceC0613pb.k()) {
            return false;
        }
        this.e.collapseActionView();
        return true;
    }

    @Override // defpackage.AbstractC0709s0
    public final void c(boolean z2) {
        if (z2 == this.l) {
            return;
        }
        this.l = z2;
        ArrayList<AbstractC0709s0.b> arrayList = this.m;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).a();
        }
    }

    @Override // defpackage.AbstractC0709s0
    public final int d() {
        return this.e.n();
    }

    @Override // defpackage.AbstractC0709s0
    public final Context e() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(2130968588, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    @Override // defpackage.AbstractC0709s0
    public final void f() {
        if (this.p) {
            return;
        }
        this.p = true;
        x(false);
    }

    @Override // defpackage.AbstractC0709s0
    public final void h() {
        w(this.a.getResources().getBoolean(2131034112));
    }

    @Override // defpackage.AbstractC0709s0
    public final boolean j(int i, KeyEvent keyEvent) {
        f fVar;
        d dVar = this.i;
        if (dVar == null || (fVar = dVar.e) == null) {
            return false;
        }
        fVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return fVar.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.AbstractC0709s0
    public final void m(boolean z2) {
        if (this.h) {
            return;
        }
        n(z2);
    }

    @Override // defpackage.AbstractC0709s0
    public final void n(boolean z2) {
        int i = z2 ? 4 : 0;
        int iN = this.e.n();
        this.h = true;
        this.e.l((i & 4) | (iN & (-5)));
    }

    @Override // defpackage.AbstractC0709s0
    public final void o(float f) {
        ActionBarContainer actionBarContainer = this.d;
        AtomicInteger atomicInteger = Fx.a;
        if (Build.VERSION.SDK_INT >= 21) {
            Fx.i.s(actionBarContainer, f);
        }
    }

    @Override // defpackage.AbstractC0709s0
    public final void p(boolean z2) {
        C0171cy c0171cy;
        this.u = z2;
        if (z2 || (c0171cy = this.t) == null) {
            return;
        }
        c0171cy.a();
    }

    @Override // defpackage.AbstractC0709s0
    public final void q() {
        r(this.a.getString(2131820961));
    }

    @Override // defpackage.AbstractC0709s0
    public final void r(String str) {
        this.e.setTitle(str);
    }

    @Override // defpackage.AbstractC0709s0
    public final void s(CharSequence charSequence) {
        this.e.setWindowTitle(charSequence);
    }

    @Override // defpackage.AbstractC0709s0
    public final AbstractC0889x0 t(U1.f fVar) {
        d dVar = this.i;
        if (dVar != null) {
            dVar.c();
        }
        this.c.setHideOnContentScrollEnabled(false);
        this.f.h();
        d dVar2 = new d(this.f.getContext(), fVar);
        f fVar2 = dVar2.e;
        fVar2.x();
        try {
            boolean zD = dVar2.f.d(dVar2, fVar2);
            fVar2.w();
            if (!zD) {
                return null;
            }
            this.i = dVar2;
            dVar2.i();
            this.f.f(dVar2);
            u(true);
            return dVar2;
        } catch (Throwable th) {
            fVar2.w();
            throw th;
        }
    }

    public final void u(boolean z2) {
        C0099ay c0099ayP;
        C0099ay c0099ayE;
        if (z2) {
            if (!this.r) {
                this.r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                x(false);
            }
        } else if (this.r) {
            this.r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            x(false);
        }
        if (!Fx.t(this.d)) {
            if (z2) {
                this.e.j(4);
                this.f.setVisibility(0);
                return;
            } else {
                this.e.j(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            c0099ayE = this.e.p(4, 100L);
            c0099ayP = this.f.e(0, 200L);
        } else {
            c0099ayP = this.e.p(0, 200L);
            c0099ayE = this.f.e(8, 100L);
        }
        C0171cy c0171cy = new C0171cy();
        ArrayList<C0099ay> arrayList = c0171cy.a;
        arrayList.add(c0099ayE);
        View view = c0099ayE.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = c0099ayP.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c0099ayP);
        c0171cy.b();
    }

    public final void v(View view) {
        InterfaceC0613pb wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296474);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(2131296310);
        if (callbackFindViewById instanceof InterfaceC0613pb) {
            wrapper = (InterfaceC0613pb) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(2131296319);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(2131296312);
        this.d = actionBarContainer;
        InterfaceC0613pb interfaceC0613pb = this.e;
        if (interfaceC0613pb == null || this.f == null || actionBarContainer == null) {
            throw new IllegalStateException(Oy.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.a = interfaceC0613pb.c();
        if ((this.e.n() & 4) != 0) {
            this.h = true;
        }
        Context context = this.a;
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        w(context.getResources().getBoolean(2131034112));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, C0664qq.a, 2130968583, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.i) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            o(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void w(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            this.e.m();
        } else {
            this.e.m();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        this.e.q(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void x(boolean z2) {
        boolean z3 = this.r || !(this.p || this.q);
        View view = this.g;
        c cVar = this.y;
        if (!z3) {
            if (this.s) {
                this.s = false;
                C0171cy c0171cy = this.t;
                if (c0171cy != null) {
                    c0171cy.a();
                }
                int i = this.n;
                a aVar = this.w;
                if (i != 0 || (!this.u && !z2)) {
                    aVar.b(null);
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                C0171cy c0171cy2 = new C0171cy();
                float f = -this.d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                C0099ay c0099ayA = Fx.a(this.d);
                c0099ayA.f(f);
                c0099ayA.e(cVar);
                boolean z4 = c0171cy2.e;
                ArrayList<C0099ay> arrayList = c0171cy2.a;
                if (!z4) {
                    arrayList.add(c0099ayA);
                }
                if (this.o && view != null) {
                    C0099ay c0099ayA2 = Fx.a(view);
                    c0099ayA2.f(f);
                    if (!c0171cy2.e) {
                        arrayList.add(c0099ayA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = z;
                boolean z5 = c0171cy2.e;
                if (!z5) {
                    c0171cy2.c = accelerateInterpolator;
                }
                if (!z5) {
                    c0171cy2.b = 250L;
                }
                if (!z5) {
                    c0171cy2.d = aVar;
                }
                this.t = c0171cy2;
                c0171cy2.b();
                return;
            }
            return;
        }
        if (this.s) {
            return;
        }
        this.s = true;
        C0171cy c0171cy3 = this.t;
        if (c0171cy3 != null) {
            c0171cy3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        b bVar = this.x;
        if (i2 == 0 && (this.u || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d.setTranslationY(f2);
            C0171cy c0171cy4 = new C0171cy();
            C0099ay c0099ayA3 = Fx.a(this.d);
            c0099ayA3.f(0.0f);
            c0099ayA3.e(cVar);
            boolean z6 = c0171cy4.e;
            ArrayList<C0099ay> arrayList2 = c0171cy4.a;
            if (!z6) {
                arrayList2.add(c0099ayA3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                C0099ay c0099ayA4 = Fx.a(view);
                c0099ayA4.f(0.0f);
                if (!c0171cy4.e) {
                    arrayList2.add(c0099ayA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = A;
            boolean z7 = c0171cy4.e;
            if (!z7) {
                c0171cy4.c = decelerateInterpolator;
            }
            if (!z7) {
                c0171cy4.b = 250L;
            }
            if (!z7) {
                c0171cy4.d = bVar;
            }
            this.t = c0171cy4;
            c0171cy4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            bVar.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            Fx.E(actionBarOverlayLayout);
        }
    }

    public Oy(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList<>();
        this.n = 0;
        this.o = true;
        this.s = true;
        this.w = new a();
        this.x = new b();
        this.y = new c();
        v(dialog.getWindow().getDecorView());
    }
}
