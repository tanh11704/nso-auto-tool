package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Build;
import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: ie, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Fade.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0366ie extends AbstractC0995zy {

    /* JADX INFO: renamed from: ie$a */
    /* JADX INFO: compiled from: Fade.java */
    public static class a extends AnimatorListenerAdapter {
        public final View a;
        public boolean b = false;

        public a(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C0509mf c0509mf = C0384iy.a;
            View view = this.a;
            c0509mf.E(view, 1.0f);
            if (this.b) {
                view.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            AtomicInteger atomicInteger = Fx.a;
            int i = Build.VERSION.SDK_INT;
            View view = this.a;
            if ((i >= 16 ? Fx.d.h(view) : true) && view.getLayerType() == 0) {
                this.b = true;
                view.setLayerType(2, null);
            }
        }
    }

    public C0366ie(int i) {
        this.x = i;
    }

    public final ObjectAnimator H(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C0384iy.a.E(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, C0384iy.b, f2);
        objectAnimatorOfFloat.addListener(new a(view));
        a(new C0330he(view));
        return objectAnimatorOfFloat;
    }

    @Override // defpackage.AbstractC0921xw
    public final void g(Ew ew) {
        AbstractC0995zy.F(ew);
        ew.a.put("android:fade:transitionAlpha", Float.valueOf(C0384iy.a.t(ew.b)));
    }

    public C0366ie() {
    }
}
