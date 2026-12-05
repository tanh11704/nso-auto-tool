package org.acra.startup;

import android.content.Context;
import defpackage.Dq;
import defpackage.Eo;
import defpackage.Ja;
import java.util.List;

/* JADX INFO: compiled from: StartupProcessor.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface StartupProcessor extends Eo {
    @Override // defpackage.Eo
    /* bridge */ /* synthetic */ boolean enabled(Ja ja);

    void processReports(Context context, Ja ja, List<Dq> list);
}
