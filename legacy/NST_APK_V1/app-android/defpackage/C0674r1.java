package defpackage;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Animatable2Compat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0674r1 extends Animatable2.AnimationCallback {
    public final /* synthetic */ AbstractC0710s1 a;

    public C0674r1(AbstractC0710s1 abstractC0710s1) {
        this.a = abstractC0710s1;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        this.a.a(drawable);
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        this.a.b(drawable);
    }
}
