package org.acra.collector;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.DropBoxManager;
import android.preference.PreferenceManager;
import defpackage.Bi;
import defpackage.C0101b;
import defpackage.C0239ev;
import defpackage.C0467l9;
import defpackage.C0641q3;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import javax.microedition.io.HttpConnection;
import org.acra.ReportField;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DropBoxCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DropBoxCollector extends BaseReportFieldCollector {
    public static final a Companion = new a();
    private static final String[] SYSTEM_TAGS = {"system_app_anr", "system_app_wtf", "system_app_crash", "system_server_anr", "system_server_wtf", "system_server_crash", "BATTERY_DISCHARGE_INFO", "SYSTEM_RECOVERY_LOG", "SYSTEM_BOOT", "SYSTEM_LAST_KMSG", "APANIC_CONSOLE", "APANIC_THREADS", "SYSTEM_RESTART", "SYSTEM_TOMBSTONE", "data_app_strictmode"};
    private final SimpleDateFormat dateFormat;

    /* JADX INFO: compiled from: DropBoxCollector.kt */
    public static final class a {
    }

    public DropBoxCollector() {
        super(ReportField.DROPBOX);
        this.dateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.getDefault());
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    @SuppressLint({"MissingPermission"})
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) throws C0239ev {
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        Object systemService = context.getSystemService("dropbox");
        if (systemService == null) {
            throw new C0239ev("Unable to load SystemService dropbox");
        }
        DropBoxManager dropBoxManager = (DropBoxManager) systemService;
        Calendar calendar = Calendar.getInstance();
        calendar.roll(12, -ja.e);
        long timeInMillis = calendar.getTimeInMillis();
        this.dateFormat.format(calendar.getTime());
        ArrayList<String> arrayList = new ArrayList();
        if (ja.c) {
            String[] strArr = SYSTEM_TAGS;
            Bi.e("elements", strArr);
            arrayList.addAll(C0641q3.A(strArr));
        }
        List listV = C0467l9.V(ja.d);
        if (!listV.isEmpty()) {
            arrayList.addAll(listV);
        }
        if (!arrayList.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            for (String str : arrayList) {
                StringBuilder sb = new StringBuilder();
                DropBoxManager.Entry nextEntry = dropBoxManager.getNextEntry(str, timeInMillis);
                if (nextEntry == null) {
                    sb.append("Nothing.\n");
                } else {
                    while (nextEntry != null) {
                        long timeMillis = nextEntry.getTimeMillis();
                        calendar.setTimeInMillis(timeMillis);
                        sb.append('@');
                        sb.append(this.dateFormat.format(calendar.getTime()));
                        sb.append('\n');
                        String text = nextEntry.getText(HttpConnection.HTTP_INTERNAL_ERROR);
                        if (text != null) {
                            sb.append("Text: ");
                            sb.append(text);
                            sb.append('\n');
                        } else {
                            sb.append("Not Text!\n");
                        }
                        nextEntry.close();
                        nextEntry = dropBoxManager.getNextEntry(str, timeMillis);
                    }
                    try {
                        jSONObject.put(str, sb.toString());
                    } catch (JSONException e) {
                        C0101b.c.z(C0101b.b, "Failed to collect data for tag " + str, e);
                    }
                }
            }
            ua.j(ReportField.DROPBOX, jSONObject);
        }
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector
    public Collector.Order getOrder() {
        return Collector.Order.FIRST;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    @Override // org.acra.collector.BaseReportFieldCollector
    public boolean shouldCollect(Context context, Ja ja, ReportField reportField, Eq eq) {
        SharedPreferences defaultSharedPreferences;
        boolean z;
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("collect", reportField);
        Bi.e("reportBuilder", eq);
        if (!super.shouldCollect(context, ja, reportField, eq)) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 16) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                z = false;
            } else {
                try {
                    if (packageManager.checkPermission("android.permission.READ_LOGS", context.getPackageName()) == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (Exception unused) {
                }
            }
            if (!z) {
                return false;
            }
        }
        String str = ja.b;
        if ("".equals(str)) {
            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            Bi.d("{\n            @Suppress(…rences(context)\n        }", defaultSharedPreferences);
        } else {
            defaultSharedPreferences = context.getSharedPreferences(str, 0);
            Bi.d("{\n            context.ge…t.MODE_PRIVATE)\n        }", defaultSharedPreferences);
        }
        return defaultSharedPreferences.getBoolean("acra.syslog.enable", true);
    }
}
