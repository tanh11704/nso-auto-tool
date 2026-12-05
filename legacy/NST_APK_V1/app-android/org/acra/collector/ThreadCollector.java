package org.acra.collector;

import android.content.Context;
import defpackage.Bi;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import org.acra.ReportField;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ThreadCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ThreadCollector extends BaseReportFieldCollector {
    public ThreadCollector() {
        super(ReportField.THREAD_DETAILS);
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) throws JSONException {
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        Thread thread = eq.b;
        if (thread == null) {
            ua.i(ReportField.THREAD_DETAILS, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", thread.getId());
        jSONObject.put("name", thread.getName());
        jSONObject.put("priority", thread.getPriority());
        ThreadGroup threadGroup = thread.getThreadGroup();
        if (threadGroup != null) {
            jSONObject.put("groupName", threadGroup);
        }
        ua.j(ReportField.THREAD_DETAILS, jSONObject);
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }

    @Override // org.acra.collector.BaseReportFieldCollector, org.acra.collector.Collector
    public Collector.Order getOrder() {
        return Collector.Order.LATE;
    }
}
