package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import java.util.ArrayList;

/* JADX INFO: renamed from: v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedVectorDrawableCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0818v1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0818v1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                C0782u1 c0782u1 = (C0782u1) this.b;
                ArrayList arrayList = new ArrayList(c0782u1.g);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC0710s1) arrayList.get(i)).a(c0782u1);
                }
                break;
            case 1:
                ((C0182d9) this.b).b.g(false);
                break;
            case 2:
                Mc mc = (Mc) this.b;
                mc.q();
                mc.r.start();
                break;
            default:
                ((ExpandableTransformationBehavior) this.b).b = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                C0782u1 c0782u1 = (C0782u1) this.b;
                ArrayList arrayList = new ArrayList(c0782u1.g);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC0710s1) arrayList.get(i)).b(c0782u1);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
