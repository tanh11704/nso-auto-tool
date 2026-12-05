package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatPopupWindow.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0496m2 extends PopupWindow {
    public static final boolean b;
    public final boolean a;

    static {
        b = Build.VERSION.SDK_INT < 21;
    }

    public C0496m2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Wv wvE = Wv.e(context, attributeSet, C0664qq.s, i, i2);
        TypedArray typedArray = wvE.b;
        if (typedArray.hasValue(2)) {
            boolean z = typedArray.getBoolean(2, false);
            if (b) {
                this.a = z;
            } else {
                C0305gp.a(this, z);
            }
        }
        setBackgroundDrawable(wvE.b(0));
        wvE.f();
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2) {
        if (b && this.a) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public final void update(View view, int i, int i2, int i3, int i4) {
        if (b && this.a) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2, int i3) {
        if (b && this.a) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }
}
