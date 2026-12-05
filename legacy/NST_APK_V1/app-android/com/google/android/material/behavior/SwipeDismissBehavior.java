package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.C0494m0;
import defpackage.Fx;
import defpackage.Ix;
import defpackage.Ru;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public Ix a;
    public boolean b;
    public boolean c;
    public int d = 2;
    public final float e = 0.5f;
    public float f = 0.0f;
    public float g = 0.5f;
    public final a h = new a();

    public class a extends Ix.c {
        public int a;
        public int b = -1;

        public a() {
        }

        @Override // Ix.c
        public final int a(int i, View view) {
            int width;
            int width2;
            int width3;
            boolean z = Fx.k(view) == 1;
            int i2 = SwipeDismissBehavior.this.d;
            if (i2 == 0) {
                if (z) {
                    width = this.a - view.getWidth();
                    width2 = this.a;
                } else {
                    width = this.a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i2 != 1) {
                width = this.a - view.getWidth();
                width2 = view.getWidth() + this.a;
            } else if (z) {
                width = this.a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.a - view.getWidth();
                width2 = this.a;
            }
            return Math.min(Math.max(width, i), width2);
        }

        @Override // Ix.c
        public final int b(int i, View view) {
            return view.getTop();
        }

        @Override // Ix.c
        public final int c(View view) {
            return view.getWidth();
        }

        @Override // Ix.c
        public final void e(int i, View view) {
            this.b = i;
            this.a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
                swipeDismissBehavior.c = true;
                parent.requestDisallowInterceptTouchEvent(true);
                swipeDismissBehavior.c = false;
            }
        }

        @Override // Ix.c
        public final void f(int i) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // Ix.c
        public final void g(View view, int i, int i2) {
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            float f = width * swipeDismissBehavior.f;
            float width2 = view.getWidth() * swipeDismissBehavior.g;
            float fAbs = Math.abs(i - this.a);
            if (fAbs <= f) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f) / (width2 - f))), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0055  */
        /* JADX WARN: Code duplicated, block: B:31:0x0059  */
        /* JADX WARN: Code duplicated, block: B:34:0x0062  */
        /* JADX WARN: Code duplicated, block: B:35:0x0064  */
        /* JADX WARN: Code duplicated, block: B:36:0x0069  */
        @Override // Ix.c
        public final void h(View view, float f, float f2) {
            int i;
            int left;
            int i2;
            this.b = -1;
            int width = view.getWidth();
            boolean z = true;
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            if (f != 0.0f) {
                boolean z2 = Fx.k(view) == 1;
                int i3 = swipeDismissBehavior.d;
                if (i3 != 2 && (i3 != 0 ? i3 != 1 || (!z2 ? f < 0.0f : f > 0.0f) : !z2 ? f > 0.0f : f < 0.0f)) {
                    i = this.a;
                    z = false;
                } else if (f >= 0.0f) {
                    left = view.getLeft();
                    i2 = this.a;
                    if (left < i2) {
                        i = this.a - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.a - width;
                }
            } else {
                if (Math.abs(view.getLeft() - this.a) < Math.round(view.getWidth() * swipeDismissBehavior.e)) {
                    i = this.a;
                    z = false;
                } else if (f >= 0.0f) {
                    left = view.getLeft();
                    i2 = this.a;
                    if (left < i2) {
                        i = this.a - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.a - width;
                }
            }
            if (swipeDismissBehavior.a.o(i, view.getTop())) {
                Fx.z(view, new b(view, z));
            }
        }

        @Override // Ix.c
        public final boolean i(int i, View view) {
            int i2 = this.b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.s(view);
        }
    }

    public class b implements Runnable {
        public final View b;

        public b(View view, boolean z) {
            this.b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Ix ix = SwipeDismissBehavior.this.a;
            if (ix == null || !ix.f()) {
                return;
            }
            Fx.z(this.b, this);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean zP = this.b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zP = coordinatorLayout.p(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.b = zP;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.b = false;
        }
        if (!zP) {
            return false;
        }
        if (this.a == null) {
            this.a = new Ix(coordinatorLayout.getContext(), coordinatorLayout, this.h);
        }
        return !this.c && this.a.p(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (Fx.j(v) != 0) {
            return false;
        }
        Fx.L(v, 1);
        Fx.B(1048576, v);
        if (!s(v)) {
            return false;
        }
        Fx.D(v, C0494m0.a.j, new Ru(this));
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (this.a == null) {
            return false;
        }
        if (this.c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.a.j(motionEvent);
        return true;
    }

    public boolean s(View view) {
        return true;
    }
}
