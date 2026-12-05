package defpackage;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.a;

/* JADX INFO: renamed from: d9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0182d9 extends AbstractC0974zd {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public final TimeInterpolator h;
    public EditText i;
    public final ViewOnClickListenerC0140c3 j;
    public final ViewOnFocusChangeListenerC0111b9 k;
    public AnimatorSet l;
    public ValueAnimator m;

    public C0182d9(a aVar) {
        super(aVar);
        this.j = new ViewOnClickListenerC0140c3(1, this);
        this.k = new ViewOnFocusChangeListenerC0111b9(this, 0);
        this.e = C0875wm.c(aVar.getContext(), 2130969405, 100);
        this.f = C0875wm.c(aVar.getContext(), 2130969405, 150);
        this.g = C0875wm.d(aVar.getContext(), 2130969414, C0854w1.a);
        this.h = C0875wm.d(aVar.getContext(), 2130969412, C0854w1.d);
    }

    @Override // defpackage.AbstractC0974zd
    public final void a() {
        if (this.b.q != null) {
            return;
        }
        t(u());
    }

    @Override // defpackage.AbstractC0974zd
    public final int c() {
        return 2131820717;
    }

    @Override // defpackage.AbstractC0974zd
    public final int d() {
        return 2131230937;
    }

    @Override // defpackage.AbstractC0974zd
    public final View.OnFocusChangeListener e() {
        return this.k;
    }

    @Override // defpackage.AbstractC0974zd
    public final View.OnClickListener f() {
        return this.j;
    }

    @Override // defpackage.AbstractC0974zd
    public final View.OnFocusChangeListener g() {
        return this.k;
    }

    @Override // defpackage.AbstractC0974zd
    public final void m(EditText editText) {
        this.i = editText;
        this.a.setEndIconVisible(u());
    }

    @Override // defpackage.AbstractC0974zd
    public final void p(boolean z) {
        if (this.b.q == null) {
            return;
        }
        t(z);
    }

    @Override // defpackage.AbstractC0974zd
    public final void r() {
        int i = 0;
        int i2 = 1;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.h);
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.addUpdateListener(new C0146c9(this, i2));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i3 = this.e;
        valueAnimatorOfFloat2.setDuration(i3);
        valueAnimatorOfFloat2.addUpdateListener(new C0146c9(this, i));
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.l.addListener(new H4(i2, this));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i3);
        valueAnimatorOfFloat3.addUpdateListener(new C0146c9(this, i));
        this.m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new C0818v1(1, this));
    }

    @Override // defpackage.AbstractC0974zd
    public final void s() {
        EditText editText = this.i;
        if (editText != null) {
            editText.post(new V4(6, this));
        }
    }

    public final void t(boolean z) {
        boolean z2 = this.b.c() == z;
        if (z && !this.l.isRunning()) {
            this.m.cancel();
            this.l.start();
            if (z2) {
                this.l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.l.cancel();
        this.m.start();
        if (z2) {
            this.m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.i;
        return editText != null && (editText.hasFocus() || this.d.hasFocus()) && this.i.getText().length() > 0;
    }
}
