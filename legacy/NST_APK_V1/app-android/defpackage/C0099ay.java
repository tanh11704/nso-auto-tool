package defpackage;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: ay, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0099ay {
    public final WeakReference<View> a;
    public int b = -1;

    /* JADX INFO: renamed from: ay$a */
    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    public static class a {
        public static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    /* JADX INFO: renamed from: ay$b */
    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    public static class b implements InterfaceC0206dy {
        public final C0099ay a;
        public boolean b;

        public b(C0099ay c0099ay) {
            this.a = c0099ay;
        }

        @Override // defpackage.InterfaceC0206dy
        public final void a(View view) {
            Object tag = view.getTag(2113929216);
            InterfaceC0206dy interfaceC0206dy = tag instanceof InterfaceC0206dy ? (InterfaceC0206dy) tag : null;
            if (interfaceC0206dy != null) {
                interfaceC0206dy.a(view);
            }
        }

        @Override // defpackage.InterfaceC0206dy
        @SuppressLint({"WrongConstant"})
        public final void b(View view) {
            C0099ay c0099ay = this.a;
            int i = c0099ay.b;
            if (i > -1) {
                view.setLayerType(i, null);
                c0099ay.b = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.b) {
                Object tag = view.getTag(2113929216);
                InterfaceC0206dy interfaceC0206dy = tag instanceof InterfaceC0206dy ? (InterfaceC0206dy) tag : null;
                if (interfaceC0206dy != null) {
                    interfaceC0206dy.b(view);
                }
                this.b = true;
            }
        }

        @Override // defpackage.InterfaceC0206dy
        public final void c(View view) {
            this.b = false;
            if (this.a.b > -1) {
                view.setLayerType(2, null);
            }
            Object tag = view.getTag(2113929216);
            InterfaceC0206dy interfaceC0206dy = tag instanceof InterfaceC0206dy ? (InterfaceC0206dy) tag : null;
            if (interfaceC0206dy != null) {
                interfaceC0206dy.c(view);
            }
        }
    }

    public C0099ay(View view) {
        this.a = new WeakReference<>(view);
    }

    public final void a(float f) {
        View view = this.a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void b() {
        View view = this.a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j) {
        View view = this.a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void d(InterfaceC0206dy interfaceC0206dy) {
        View view = this.a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT < 16) {
                view.setTag(2113929216, interfaceC0206dy);
                view.animate().setListener(new C0957yw(new b(this), view));
            } else if (interfaceC0206dy != null) {
                view.animate().setListener(new C0957yw(interfaceC0206dy, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(InterfaceC0278fy interfaceC0278fy) {
        View view = this.a.get();
        if (view == null || Build.VERSION.SDK_INT < 19) {
            return;
        }
        a.a(view.animate(), interfaceC0278fy != null ? new C0146c9(interfaceC0278fy, view) : null);
    }

    public final void f(float f) {
        View view = this.a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }
}
