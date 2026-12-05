package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: ViewOffsetBehavior.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Vx<V extends View> extends CoordinatorLayout.c<V> {
    public Yn a;
    public int b;

    public Vx() {
        this.b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v, int i) {
        u(coordinatorLayout, v, i);
        if (this.a == null) {
            this.a = new Yn(v);
        }
        Yn yn = this.a;
        View view = (View) yn.d;
        yn.a = view.getTop();
        yn.b = view.getLeft();
        this.a.b();
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        Yn yn2 = this.a;
        if (yn2.c != i2) {
            yn2.c = i2;
            yn2.b();
        }
        this.b = 0;
        return true;
    }

    public final int s() {
        Yn yn = this.a;
        if (yn != null) {
            return yn.c;
        }
        return 0;
    }

    public int t() {
        return s();
    }

    public void u(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.r(i, v);
    }

    public Vx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
    }
}
