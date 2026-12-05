package org.acra.collector;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.preference.PreferenceManager;
import android.telephony.TelephonyManager;
import defpackage.Bi;
import defpackage.C0239ev;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.P5;
import defpackage.Ua;
import defpackage.V0;
import org.acra.ReportField;

/* JADX INFO: compiled from: DeviceIdCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DeviceIdCollector extends BaseReportFieldCollector {
    public DeviceIdCollector() {
        super(ReportField.DEVICE_ID);
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    @SuppressLint({"MissingPermission", "HardwareIds"})
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) throws C0239ev {
        String deviceId;
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        if (Build.VERSION.SDK_INT <= 28) {
            Object systemService = context.getSystemService("phone");
            if (systemService == null) {
                throw new C0239ev(P5.l("Unable to load SystemService ", "phone"));
            }
            deviceId = ((TelephonyManager) systemService).getDeviceId();
        } else {
            deviceId = null;
        }
        ua.i(ReportField.DEVICE_ID, deviceId);
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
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
        String str = ja.b;
        if ("".equals(str)) {
            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            Bi.d("{\n            @Suppress(…rences(context)\n        }", defaultSharedPreferences);
        } else {
            defaultSharedPreferences = context.getSharedPreferences(str, 0);
            Bi.d("{\n            context.ge…t.MODE_PRIVATE)\n        }", defaultSharedPreferences);
        }
        if (!defaultSharedPreferences.getBoolean("acra.deviceid.enable", true)) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            z = false;
        } else {
            try {
                if (packageManager.checkPermission("android.permission.READ_PHONE_STATE", context.getPackageName()) == 0) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Exception unused) {
            }
        }
        return z;
    }
}
