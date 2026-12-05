package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.textfield.a;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Mc extends AbstractC0974zd {
    public static final boolean s;
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public AutoCompleteTextView h;
    public final ViewOnClickListenerC0140c3 i;
    public final ViewOnFocusChangeListenerC0111b9 j;
    public final S2 k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public AccessibilityManager p;
    public ValueAnimator q;
    public ValueAnimator r;

    static {
        s = Build.VERSION.SDK_INT >= 21;
    }

    public Mc(a aVar) {
        super(aVar);
        this.i = new ViewOnClickListenerC0140c3(3, this);
        this.j = new ViewOnFocusChangeListenerC0111b9(this, 1);
        this.k = new S2(12, this);
        this.o = StopTimeControl.RESET;
        this.f = C0875wm.c(aVar.getContext(), 2130969405, 67);
        this.e = C0875wm.c(aVar.getContext(), 2130969405, 50);
        this.g = C0875wm.d(aVar.getContext(), 2130969414, C0854w1.a);
    }

    @Override // defpackage.AbstractC0974zd
    public final void a() {
        if (this.p.isTouchExplorationEnabled() && C0505mb.B(this.h) && !this.d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new V4(11, this));
    }

    @Override // defpackage.AbstractC0974zd
    public final int c() {
        return 2131820741;
    }

    @Override // defpackage.AbstractC0974zd
    public final int d() {
        return s ? 2131230934 : 2131230935;
    }

    @Override // defpackage.AbstractC0974zd
    public final View.OnFocusChangeListener e() {
        return this.j;
    }

    @Override // defpackage.AbstractC0974zd
    public final View.OnClickListener f() {
        return this.i;
    }

    @Override // defpackage.AbstractC0974zd
    public final O h() {
        return this.k;
    }

    @Override // defpackage.AbstractC0974zd
    public final boolean i(int i) {
        return i != 0;
    }

    @Override // defpackage.AbstractC0974zd
    public final boolean j() {
        return this.l;
    }

    @Override // defpackage.AbstractC0974zd
    public final boolean l() {
        return this.n;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [Lc] */
    @Override // defpackage.AbstractC0974zd
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: Kc
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Mc mc = this.b;
                mc.getClass();
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - mc.o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        mc.m = false;
                    }
                    mc.u();
                    mc.m = true;
                    mc.o = System.currentTimeMillis();
                }
                return false;
            }
        });
        if (s) {
            this.h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: Lc
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    Mc mc = this.a;
                    mc.m = true;
                    mc.o = System.currentTimeMillis();
                    mc.t(false);
                }
            });
        }
        this.h.setThreshold(0);
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!C0505mb.B(editText) && this.p.isTouchExplorationEnabled()) {
            Fx.L(this.d, 2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // defpackage.AbstractC0974zd
    public final void n(C0494m0 c0494m0) {
        boolean zIsShowingHintText;
        boolean zB = C0505mb.B(this.h);
        AccessibilityNodeInfo accessibilityNodeInfo = c0494m0.a;
        if (!zB) {
            accessibilityNodeInfo.setClassName(Spinner.class.getName());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            zIsShowingHintText = accessibilityNodeInfo.isShowingHintText();
        } else {
            Bundle bundleF = c0494m0.f();
            if (bundleF == null) {
                zIsShowingHintText = false;
            } else {
                zIsShowingHintText = (bundleF.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) == 4;
            }
        }
        if (zIsShowingHintText) {
            c0494m0.k(null);
        }
    }

    @Override // defpackage.AbstractC0974zd
    @SuppressLint({"WrongConstant"})
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (!this.p.isEnabled() || C0505mb.B(this.h)) {
            return;
        }
        boolean z = accessibilityEvent.getEventType() == 32768 && this.n && !this.h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z) {
            u();
            this.m = true;
            this.o = System.currentTimeMillis();
        }
    }

    @Override // defpackage.AbstractC0974zd
    public final void r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Jc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Mc mc = this.a;
                mc.getClass();
                mc.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.e);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Jc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Mc mc = this.a;
                mc.getClass();
                mc.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new C0818v1(2, this));
        this.p = (AccessibilityManager) this.c.getSystemService("accessibility");
    }

    @Override // defpackage.AbstractC0974zd
    @SuppressLint({"ClickableViewAccessibility"})
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (s) {
                this.h.setOnDismissListener(null);
            }
        }
    }

    public final void t(boolean z) {
        if (this.n != z) {
            this.n = z;
            this.r.cancel();
            this.q.start();
        }
    }

    public final void u() {
        if (this.h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        if (s) {
            t(!this.n);
        } else {
            this.n = !this.n;
            q();
        }
        if (!this.n) {
            this.h.dismissDropDown();
        } else {
            this.h.requestFocus();
            this.h.showDropDown();
        }
    }
}
