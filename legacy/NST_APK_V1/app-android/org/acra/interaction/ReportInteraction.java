package org.acra.interaction;

import android.content.Context;
import defpackage.Eo;
import defpackage.Ja;
import java.io.File;

/* JADX INFO: compiled from: ReportInteraction.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ReportInteraction extends Eo {
    @Override // defpackage.Eo
    /* bridge */ /* synthetic */ boolean enabled(Ja ja);

    boolean performInteraction(Context context, Ja ja, File file);
}
