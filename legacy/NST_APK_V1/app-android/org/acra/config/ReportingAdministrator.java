package org.acra.config;

import android.content.Context;
import defpackage.C0764tj;
import defpackage.Eo;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;

/* JADX INFO: compiled from: ReportingAdministrator.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ReportingAdministrator extends Eo {
    @Override // defpackage.Eo
    /* bridge */ /* synthetic */ boolean enabled(Ja ja);

    void notifyReportDropped(Context context, Ja ja);

    boolean shouldFinishActivity(Context context, Ja ja, C0764tj c0764tj);

    boolean shouldKillApplication(Context context, Ja ja, Eq eq, Ua ua);

    boolean shouldSendReport(Context context, Ja ja, Ua ua);

    boolean shouldStartCollecting(Context context, Ja ja, Eq eq);
}
