package org.acra.interaction;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import defpackage.Bi;
import defpackage.C0101b;
import defpackage.C0185dc;
import defpackage.C0505mb;
import defpackage.Ja;
import java.io.File;
import javax.microedition.pim.RepeatRule;
import org.acra.plugins.HasConfigPlugin;

/* JADX INFO: compiled from: DialogInteraction.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DialogInteraction extends HasConfigPlugin implements ReportInteraction {
    public static final a Companion = new a();
    public static final String EXTRA_REPORT_CONFIG = "REPORT_CONFIG";
    public static final String EXTRA_REPORT_FILE = "REPORT_FILE";

    /* JADX INFO: compiled from: DialogInteraction.kt */
    public static final class a {
    }

    public DialogInteraction() {
        super(C0185dc.class);
    }

    private Intent createCrashReportDialogIntent(Context context, Ja ja, File file) {
        C0101b c0101b = C0101b.a;
        Intent intent = new Intent(context, ((C0185dc) C0505mb.v(ja)).c);
        intent.putExtra(EXTRA_REPORT_FILE, file);
        intent.putExtra(EXTRA_REPORT_CONFIG, ja);
        return intent;
    }

    @Override // org.acra.interaction.ReportInteraction
    public boolean performInteraction(Context context, Ja ja, File file) {
        SharedPreferences defaultSharedPreferences;
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportFile", file);
        String str = ja.b;
        if ("".equals(str)) {
            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            Bi.d("{\n            @Suppress(…rences(context)\n        }", defaultSharedPreferences);
        } else {
            defaultSharedPreferences = context.getSharedPreferences(str, 0);
            Bi.d("{\n            context.ge…t.MODE_PRIVATE)\n        }", defaultSharedPreferences);
        }
        if (defaultSharedPreferences.getBoolean("acra.alwaysaccept", false)) {
            return true;
        }
        C0101b c0101b = C0101b.a;
        Intent intentCreateCrashReportDialogIntent = createCrashReportDialogIntent(context, ja, file);
        intentCreateCrashReportDialogIntent.setFlags(RepeatRule.DECEMBER);
        context.startActivity(intentCreateCrashReportDialogIntent);
        return false;
    }
}
