package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Tk implements AdapterView.OnItemClickListener {
    public final /* synthetic */ Uk b;

    public Tk(Uk uk) {
        this.b = uk;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Object item;
        Uk uk = this.b;
        if (i < 0) {
            Sj sj = uk.f;
            item = !sj.A.isShowing() ? null : sj.d.getSelectedItem();
        } else {
            item = uk.getAdapter().getItem(i);
        }
        Uk.a(uk, item);
        AdapterView.OnItemClickListener onItemClickListener = uk.getOnItemClickListener();
        Sj sj2 = uk.f;
        if (onItemClickListener != null) {
            if (view == null || i < 0) {
                view = sj2.A.isShowing() ? sj2.d.getSelectedView() : null;
                i = !sj2.A.isShowing() ? -1 : sj2.d.getSelectedItemPosition();
                j = !sj2.A.isShowing() ? Long.MIN_VALUE : sj2.d.getSelectedItemId();
            }
            onItemClickListener.onItemClick(sj2.d, view, i, j);
        }
        sj2.dismiss();
    }
}
