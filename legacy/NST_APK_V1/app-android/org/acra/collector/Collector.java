package org.acra.collector;

import android.content.Context;
import defpackage.Eo;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;

/* JADX INFO: compiled from: Collector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Collector extends Eo {

    /* JADX INFO: compiled from: Collector.kt */
    public enum Order {
        FIRST,
        EARLY,
        NORMAL,
        LATE,
        LAST
    }

    void collect(Context context, Ja ja, Eq eq, Ua ua);

    @Override // defpackage.Eo
    /* bridge */ /* synthetic */ boolean enabled(Ja ja);

    Order getOrder();
}
