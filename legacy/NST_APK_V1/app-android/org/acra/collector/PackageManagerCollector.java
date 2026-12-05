package org.acra.collector;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import defpackage.Bi;
import defpackage.C0101b;
import defpackage.C0754t9;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import org.acra.ReportField;

/* JADX INFO: compiled from: PackageManagerCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class PackageManagerCollector extends BaseReportFieldCollector {

    /* JADX INFO: compiled from: PackageManagerCollector.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReportField.values().length];
            iArr[ReportField.APP_VERSION_NAME.ordinal()] = 1;
            iArr[ReportField.APP_VERSION_CODE.ordinal()] = 2;
            a = iArr;
        }
    }

    public PackageManagerCollector() {
        super(ReportField.APP_VERSION_NAME, ReportField.APP_VERSION_CODE);
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) throws C0754t9 {
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo = null;
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                C0101b.c.y(C0101b.b, "Failed to find PackageInfo for current App : " + context.getPackageName());
            } catch (Exception unused2) {
            }
        }
        if (packageInfo == null) {
            throw new C0754t9();
        }
        int i = a.a[reportField.ordinal()];
        if (i == 1) {
            ua.i(ReportField.APP_VERSION_NAME, packageInfo.versionName);
            return;
        }
        if (i != 2) {
            throw new IllegalArgumentException();
        }
        ReportField reportField2 = ReportField.APP_VERSION_CODE;
        int i2 = packageInfo.versionCode;
        synchronized (ua) {
            Bi.e("key", reportField2);
            ua.b(i2, reportField2.toString());
        }
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }
}
