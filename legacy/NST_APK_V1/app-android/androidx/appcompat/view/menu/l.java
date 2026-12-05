package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import defpackage.Fx;
import defpackage.Ic;
import defpackage.Jl;
import defpackage.Kl;

/* JADX INFO: compiled from: StandardMenuPopup.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class l extends Jl implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context c;
    public final f d;
    public final e e;
    public final boolean f;
    public final int g;
    public final int h;
    public final int i;
    public final Kl j;
    public PopupWindow.OnDismissListener m;
    public View n;
    public View o;
    public j.a p;
    public ViewTreeObserver q;
    public boolean r;
    public boolean s;
    public int t;
    public boolean v;
    public final a k = new a();
    public final b l = new b();
    public int u = 0;

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            l lVar = l.this;
            if (!lVar.b() || lVar.j.z) {
                return;
            }
            View view = lVar.o;
            if (view == null || !view.isShown()) {
                lVar.dismiss();
            } else {
                lVar.j.show();
            }
        }
    }

    public l(int i, int i2, Context context, View view, f fVar, boolean z) {
        this.c = context;
        this.d = fVar;
        this.f = z;
        this.e = new e(fVar, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        this.i = i2;
        Resources resources = context.getResources();
        this.g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.n = view;
        this.j = new Kl(context, i, i2);
        fVar.b(this, context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(f fVar, boolean z) {
        if (fVar != this.d) {
            return;
        }
        dismiss();
        j.a aVar = this.p;
        if (aVar != null) {
            aVar.a(fVar, z);
        }
    }

    @Override // defpackage.Js
    public final boolean b() {
        return !this.r && this.j.A.isShowing();
    }

    @Override // defpackage.Js
    public final void dismiss() {
        if (b()) {
            this.j.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e() {
        this.s = false;
        e eVar = this.e;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // defpackage.Js
    public final Ic f() {
        return this.j.d;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(m mVar) {
        if (mVar.hasVisibleItems()) {
            View view = this.o;
            i iVar = new i(this.h, this.i, this.c, view, mVar, this.f);
            j.a aVar = this.p;
            iVar.i = aVar;
            Jl jl = iVar.j;
            if (jl != null) {
                jl.i(aVar);
            }
            boolean zT = Jl.t(mVar);
            iVar.h = zT;
            Jl jl2 = iVar.j;
            if (jl2 != null) {
                jl2.n(zT);
            }
            iVar.k = this.m;
            this.m = null;
            this.d.c(false);
            Kl kl = this.j;
            int width = kl.g;
            int iL = kl.l();
            if ((Gravity.getAbsoluteGravity(this.u, Fx.k(this.n)) & 7) == 5) {
                width += this.n.getWidth();
            }
            if (!iVar.b()) {
                if (iVar.f != null) {
                    iVar.d(width, iL, true, true);
                }
            }
            j.a aVar2 = this.p;
            if (aVar2 != null) {
                aVar2.b(mVar);
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(j.a aVar) {
        this.p = aVar;
    }

    @Override // defpackage.Jl
    public final void m(View view) {
        this.n = view;
    }

    @Override // defpackage.Jl
    public final void n(boolean z) {
        this.e.d = z;
    }

    @Override // defpackage.Jl
    public final void o(int i) {
        this.u = i;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.r = true;
        this.d.c(true);
        ViewTreeObserver viewTreeObserver = this.q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.q = this.o.getViewTreeObserver();
            }
            this.q.removeGlobalOnLayoutListener(this.k);
            this.q = null;
        }
        this.o.removeOnAttachStateChangeListener(this.l);
        PopupWindow.OnDismissListener onDismissListener = this.m;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.Jl
    public final void p(int i) {
        this.j.g = i;
    }

    @Override // defpackage.Jl
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.m = onDismissListener;
    }

    @Override // defpackage.Jl
    public final void r(boolean z) {
        this.v = z;
    }

    @Override // defpackage.Jl
    public final void s(int i) {
        this.j.h(i);
    }

    @Override // defpackage.Js
    public final void show() {
        View view;
        if (b()) {
            return;
        }
        if (this.r || (view = this.n) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.o = view;
        Kl kl = this.j;
        kl.A.setOnDismissListener(this);
        kl.q = this;
        kl.z = true;
        kl.A.setFocusable(true);
        View view2 = this.o;
        boolean z = this.q == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.q = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.k);
        }
        view2.addOnAttachStateChangeListener(this.l);
        kl.p = view2;
        kl.m = this.u;
        boolean z2 = this.s;
        Context context = this.c;
        e eVar = this.e;
        if (!z2) {
            this.t = Jl.l(eVar, context, this.g);
            this.s = true;
        }
        kl.q(this.t);
        kl.A.setInputMethodMode(2);
        Rect rect = this.b;
        kl.y = rect != null ? new Rect(rect) : null;
        kl.show();
        Ic ic = kl.d;
        ic.setOnKeyListener(this);
        if (this.v) {
            f fVar = this.d;
            if (fVar.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) ic, false);
                TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                if (textView != null) {
                    textView.setText(fVar.m);
                }
                frameLayout.setEnabled(false);
                ic.addHeaderView(frameLayout, null, false);
            }
        }
        kl.o(eVar);
        kl.show();
    }

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            l lVar = l.this;
            ViewTreeObserver viewTreeObserver = lVar.q;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    lVar.q = view.getViewTreeObserver();
                }
                lVar.q.removeGlobalOnLayoutListener(lVar.k);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }

    @Override // defpackage.Jl
    public final void k(f fVar) {
    }
}
