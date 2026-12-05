package defpackage;

import android.content.Context;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: ResourceCursorAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Wq extends AbstractC0113bb {
    public final int i;
    public final int j;
    public final LayoutInflater k;

    @Deprecated
    public Wq(Context context, int i) {
        super(context);
        this.j = i;
        this.i = i;
        this.k = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
