package org.acra.collector;

import android.content.Context;
import android.content.pm.FeatureInfo;
import defpackage.Bi;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import org.acra.ReportField;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DeviceFeaturesCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DeviceFeaturesCollector extends BaseReportFieldCollector {
    public DeviceFeaturesCollector() {
        super(ReportField.DEVICE_FEATURES);
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) throws JSONException {
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        JSONObject jSONObject = new JSONObject();
        FeatureInfo[] systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures();
        Bi.d("pm.systemAvailableFeatures", systemAvailableFeatures);
        for (FeatureInfo featureInfo : systemAvailableFeatures) {
            String str = featureInfo.name;
            if (str != null) {
                jSONObject.put(str, true);
            } else {
                jSONObject.put("glEsVersion", featureInfo.getGlEsVersion());
            }
        }
        ua.j(ReportField.DEVICE_FEATURES, jSONObject);
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }
}
