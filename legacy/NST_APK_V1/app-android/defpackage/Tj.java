package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import androidx.preference.ListPreference;

/* JADX INFO: compiled from: ListPreferenceDialogFragmentCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Tj extends androidx.preference.a {
    public int v0;
    public CharSequence[] w0;
    public CharSequence[] x0;

    /* JADX INFO: compiled from: ListPreferenceDialogFragmentCompat.java */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Tj tj = Tj.this;
            tj.v0 = i;
            tj.u0 = -1;
            dialogInterface.dismiss();
        }
    }

    @Override // androidx.preference.a, defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void G(Bundle bundle) {
        super.G(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.v0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.w0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.x0);
    }

    @Override // androidx.preference.a
    public final void k0(boolean z) {
        int i;
        if (!z || (i = this.v0) < 0) {
            return;
        }
        String string = this.x0[i].toString();
        ListPreference listPreference = (ListPreference) i0();
        if (listPreference.a(string)) {
            listPreference.B(string);
        }
    }

    @Override // androidx.preference.a
    public final void l0(d.a aVar) {
        CharSequence[] charSequenceArr = this.w0;
        int i = this.v0;
        a aVar2 = new a();
        AlertController.b bVar = aVar.a;
        bVar.r = charSequenceArr;
        bVar.t = aVar2;
        bVar.z = i;
        bVar.y = true;
        aVar.g(null, null);
    }

    @Override // androidx.preference.a, defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.v(bundle);
        if (bundle != null) {
            this.v0 = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.w0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.x0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) i0();
        if (listPreference.U == null || (charSequenceArr = listPreference.V) == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.v0 = listPreference.z(listPreference.W);
        this.w0 = listPreference.U;
        this.x0 = charSequenceArr;
    }
}
