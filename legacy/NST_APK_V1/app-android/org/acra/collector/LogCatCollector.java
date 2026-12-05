package org.acra.collector;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.preference.PreferenceManager;
import defpackage.AbstractC0657qj;
import defpackage.Bi;
import defpackage.C0101b;
import defpackage.C0467l9;
import defpackage.Eq;
import defpackage.Ht;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.Uf;
import defpackage.V0;
import defpackage.Vt;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.acra.ReportField;

/* JADX INFO: compiled from: LogCatCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class LogCatCollector extends BaseReportFieldCollector {
    public static final a Companion = new a();
    private static final int READ_TIMEOUT = 3000;

    /* JADX INFO: compiled from: LogCatCollector.kt */
    public static final class a {
    }

    /* JADX INFO: compiled from: LogCatCollector.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReportField.values().length];
            iArr[ReportField.LOGCAT.ordinal()] = 1;
            iArr[ReportField.EVENTSLOG.ordinal()] = 2;
            iArr[ReportField.RADIOLOG.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LogCatCollector.kt */
    public static final class c extends AbstractC0657qj implements Uf<String, Boolean> {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.b = str;
        }

        @Override // defpackage.Uf
        public final Boolean d(String str) {
            String str2 = str;
            Bi.e("it", str2);
            return Boolean.valueOf(Vt.K(str2, this.b));
        }
    }

    public LogCatCollector() {
        super(ReportField.LOGCAT, ReportField.EVENTSLOG, ReportField.RADIOLOG);
    }

    private String collectLogCat(Ja ja, String str) throws IOException {
        String str2;
        int iMyPid = Process.myPid();
        if (Build.VERSION.SDK_INT >= 16 || !ja.k || iMyPid <= 0) {
            str2 = null;
        } else {
            str2 = iMyPid + "):";
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("logcat");
        if (str != null) {
            arrayList.add("-b");
            arrayList.add(str);
        }
        List listV = C0467l9.V(ja.f);
        int iIndexOf = listV.indexOf("-t");
        int i = -1;
        if (iIndexOf > -1 && iIndexOf < listV.size()) {
            i = Integer.parseInt((String) listV.get(iIndexOf + 1));
        }
        arrayList.addAll(listV);
        Process processStart = new ProcessBuilder(new String[0]).command(arrayList).redirectErrorStream(true).start();
        C0101b c0101b = C0101b.a;
        try {
            InputStream inputStream = processStart.getInputStream();
            Bi.d("process.inputStream", inputStream);
            return streamToString(ja, inputStream, str2 != null ? new c(str2) : null, i);
        } finally {
            processStart.destroy();
        }
    }

    private String streamToString(Ja ja, InputStream inputStream, Uf<? super String, Boolean> uf, int i) {
        Ht ht = new Ht(inputStream);
        ht.d = uf;
        ht.b = i;
        if (ja.l) {
            ht.c = READ_TIMEOUT;
        }
        return ht.a();
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) {
        String str;
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        int i = b.a[reportField.ordinal()];
        if (i == 1) {
            str = null;
        } else if (i == 2) {
            str = "events";
        } else {
            if (i != 3) {
                throw new IllegalArgumentException();
            }
            str = "radio";
        }
        ua.i(reportField, collectLogCat(ja, str));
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
