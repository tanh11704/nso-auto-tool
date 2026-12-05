package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: compiled from: BottomAppBar.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class H4 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ H4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                BottomAppBar bottomAppBar = (BottomAppBar) this.b;
                bottomAppBar.getClass();
                bottomAppBar.W = null;
                break;
            case 1:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                ((HideBottomViewOnScrollBehavior) this.b).i = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ((BottomAppBar) this.b).getClass();
                break;
            case 1:
                ((C0182d9) this.b).b.g(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
