package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import androidx.preference.MultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: ym, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultiSelectListPreferenceDialogFragmentCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0947ym extends androidx.preference.a {
    public final HashSet v0 = new HashSet();
    public boolean w0;
    public CharSequence[] x0;
    public CharSequence[] y0;

    /* JADX INFO: renamed from: ym$a */
    /* JADX INFO: compiled from: MultiSelectListPreferenceDialogFragmentCompat.java */
    public class a implements DialogInterface.OnMultiChoiceClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
            C0947ym c0947ym = C0947ym.this;
            if (z) {
                c0947ym.w0 = c0947ym.v0.add(c0947ym.y0[i].toString()) | c0947ym.w0;
            } else {
                c0947ym.w0 = c0947ym.v0.remove(c0947ym.y0[i].toString()) | c0947ym.w0;
            }
        }
    }

    @Override // androidx.preference.a, defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void G(Bundle bundle) {
        super.G(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.v0));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.w0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.x0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.y0);
    }

    @Override // androidx.preference.a
    public final void k0(boolean z) {
        if (z && this.w0) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) i0();
            HashSet hashSet = this.v0;
            if (multiSelectListPreference.a(hashSet)) {
                multiSelectListPreference.z(hashSet);
            }
        }
        this.w0 = false;
    }

    @Override // androidx.preference.a
    public final void l0(d.a aVar) {
        int length = this.y0.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = this.v0.contains(this.y0[i].toString());
        }
        CharSequence[] charSequenceArr = this.x0;
        a aVar2 = new a();
        AlertController.b bVar = aVar.a;
        bVar.r = charSequenceArr;
        bVar.A = aVar2;
        bVar.w = zArr;
        bVar.x = true;
    }

    @Override // androidx.preference.a, defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.v(bundle);
        HashSet hashSet = this.v0;
        if (bundle != null) {
            hashSet.clear();
            hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.w0 = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.x0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.y0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) i0();
        if (multiSelectListPreference.U == null || (charSequenceArr = multiSelectListPreference.V) == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        hashSet.clear();
        hashSet.addAll(multiSelectListPreference.W);
        this.w0 = false;
        this.x0 = multiSelectListPreference.U;
        this.y0 = charSequenceArr;
    }
}
