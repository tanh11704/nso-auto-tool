package defpackage;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.a;

/* JADX INFO: renamed from: ro, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PasswordToggleEndIconDelegate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0697ro extends AbstractC0974zd {
    public final int e;
    public EditText f;
    public final Xc g;

    public C0697ro(a aVar, int i) {
        super(aVar);
        this.e = 2131230862;
        this.g = new Xc(2, this);
        if (i != 0) {
            this.e = i;
        }
    }

    @Override // defpackage.AbstractC0974zd
    public final void b() {
        q();
    }

    @Override // defpackage.AbstractC0974zd
    public final int c() {
        return 2131820926;
    }

    @Override // defpackage.AbstractC0974zd
    public final int d() {
        return this.e;
    }

    @Override // defpackage.AbstractC0974zd
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // defpackage.AbstractC0974zd
    public final boolean k() {
        return true;
    }

    @Override // defpackage.AbstractC0974zd
    public final boolean l() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // defpackage.AbstractC0974zd
    public final void m(EditText editText) {
        this.f = editText;
        q();
    }

    @Override // defpackage.AbstractC0974zd
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // defpackage.AbstractC0974zd
    public final void s() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
