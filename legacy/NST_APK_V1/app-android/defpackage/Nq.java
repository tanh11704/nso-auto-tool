package defpackage;

import android.content.Context;
import org.acra.config.ReportingAdministrator;

/* JADX INFO: compiled from: ReportingAdministrator.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Nq {
    public static /* bridge */ /* synthetic */ boolean a(ReportingAdministrator reportingAdministrator, Ja ja) {
        V0.b(ja);
        return true;
    }

    public static void b(ReportingAdministrator reportingAdministrator, Context context, Ja ja) {
        Bi.e("context", context);
        Bi.e("config", ja);
    }

    public static boolean c(ReportingAdministrator reportingAdministrator, Context context, Ja ja, C0764tj c0764tj) {
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("lastActivityManager", c0764tj);
        return true;
    }

    public static boolean d(ReportingAdministrator reportingAdministrator, Context context, Ja ja, Eq eq, Ua ua) {
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        return true;
    }

    public static boolean e(ReportingAdministrator reportingAdministrator, Context context, Ja ja, Ua ua) {
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("crashReportData", ua);
        return true;
    }

    public static boolean f(ReportingAdministrator reportingAdministrator, Context context, Ja ja, Eq eq) {
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        return true;
    }
}
