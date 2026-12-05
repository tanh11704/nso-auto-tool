package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: renamed from: yw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0957yw extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public C0957yw(InterfaceC0206dy interfaceC0206dy, View view) {
        this.b = interfaceC0206dy;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                ((InterfaceC0206dy) this.b).a((View) this.c);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ((C0497m3) this.b).remove(animator);
                ((AbstractC0921xw) this.c).n.remove(animator);
                break;
            default:
                ((InterfaceC0206dy) this.b).b((View) this.c);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ((AbstractC0921xw) this.c).n.add(animator);
                break;
            default:
                ((InterfaceC0206dy) this.b).c((View) this.c);
                break;
        }
    }

    public C0957yw(AbstractC0921xw abstractC0921xw, C0497m3 c0497m3) {
        this.c = abstractC0921xw;
        this.b = c0497m3;
    }
}
