package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.CheckedTextView;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: AppCompatCheckedTextViewHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Q1 {
    public final CheckedTextView a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public Q1(CheckedTextView checkedTextView) {
        this.a = checkedTextView;
    }

    public final void a() {
        Drawable drawableB;
        int i = Build.VERSION.SDK_INT;
        CheckedTextView checkedTextView = this.a;
        if (i >= 16) {
            drawableB = C0897x8.b(checkedTextView);
        } else {
            if (!C0548ni.o) {
                try {
                    Field declaredField = CheckedTextView.class.getDeclaredField("mCheckMarkDrawable");
                    C0548ni.n = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused) {
                }
                C0548ni.o = true;
            }
            Field field = C0548ni.n;
            if (field != null) {
                try {
                    drawableB = (Drawable) field.get(checkedTextView);
                } catch (IllegalAccessException unused2) {
                    C0548ni.n = null;
                    drawableB = null;
                }
            } else {
                drawableB = null;
            }
        }
        if (drawableB != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = Dc.j(drawableB).mutate();
                if (this.d) {
                    Dc.h(drawableMutate, this.b);
                }
                if (this.e) {
                    Dc.i(drawableMutate, this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(checkedTextView.getDrawableState());
                }
                checkedTextView.setCheckMarkDrawable(drawableMutate);
            }
        }
    }
}
