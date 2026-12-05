package org.acra.collector;

import android.content.Context;
import defpackage.Ja;

/* JADX INFO: compiled from: ApplicationStartupCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ApplicationStartupCollector extends Collector {
    void collectApplicationStartUp(Context context, Ja ja);

    @Override // org.acra.collector.Collector, defpackage.Eo
    /* bridge */ /* synthetic */ boolean enabled(Ja ja);
}
