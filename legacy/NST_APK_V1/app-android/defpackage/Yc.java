package defpackage;

import android.R;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.preference.EditTextPreference;

/* JADX INFO: compiled from: EditTextPreferenceDialogFragmentCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Yc extends androidx.preference.a {
    public EditText v0;
    public CharSequence w0;
    public final a x0 = new a();
    public long y0 = -1;

    /* JADX INFO: compiled from: EditTextPreferenceDialogFragmentCompat.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Yc.this.n0();
        }
    }

    @Override // androidx.preference.a, defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void G(Bundle bundle) {
        super.G(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.w0);
    }

    @Override // androidx.preference.a
    public final void j0(View view) {
        super.j0(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.v0 = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.v0.setText(this.w0);
        EditText editText2 = this.v0;
        editText2.setSelection(editText2.getText().length());
        ((EditTextPreference) i0()).getClass();
    }

    @Override // androidx.preference.a
    public final void k0(boolean z) {
        if (z) {
            String string = this.v0.getText().toString();
            EditTextPreference editTextPreference = (EditTextPreference) i0();
            if (editTextPreference.a(string)) {
                editTextPreference.z(string);
            }
        }
    }

    @Override // androidx.preference.a
    public final void m0() {
        this.y0 = SystemClock.currentThreadTimeMillis();
        n0();
    }

    public final void n0() {
        long j = this.y0;
        if (j == -1 || j + 1000 <= SystemClock.currentThreadTimeMillis()) {
            return;
        }
        EditText editText = this.v0;
        if (editText == null || !editText.isFocused()) {
            this.y0 = -1L;
            return;
        }
        if (((InputMethodManager) this.v0.getContext().getSystemService("input_method")).showSoftInput(this.v0, 0)) {
            this.y0 = -1L;
            return;
        }
        EditText editText2 = this.v0;
        a aVar = this.x0;
        editText2.removeCallbacks(aVar);
        this.v0.postDelayed(aVar, 50L);
    }

    @Override // androidx.preference.a, defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        super.v(bundle);
        if (bundle == null) {
            this.w0 = ((EditTextPreference) i0()).U;
        } else {
            this.w0 = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }
}
