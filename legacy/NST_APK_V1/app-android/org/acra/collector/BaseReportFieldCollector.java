package org.acra.collector;

import android.content.Context;
import defpackage.Bi;
import defpackage.C0718s9;
import defpackage.C0754t9;
import defpackage.Eq;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import org.acra.ReportField;

/* JADX INFO: compiled from: BaseReportFieldCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class BaseReportFieldCollector implements Collector {
    private final ReportField[] reportFields;

    public BaseReportFieldCollector(ReportField... reportFieldArr) {
        Bi.e("reportFields", reportFieldArr);
        this.reportFields = reportFieldArr;
    }

    @Override // org.acra.collector.Collector
    public void collect(Context context, Ja ja, Eq eq, Ua ua) throws C0754t9 {
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("crashReportData", ua);
        for (ReportField reportField : this.reportFields) {
            try {
                if (shouldCollect(context, ja, reportField, eq)) {
                    collect(reportField, context, ja, eq, ua);
                }
            } catch (Exception e) {
                ua.i(reportField, null);
                throw new C0754t9("Error while retrieving " + reportField.name() + " data:" + e.getMessage(), e);
            }
        }
    }

    public abstract void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua);

    @Override // org.acra.collector.Collector, defpackage.Eo
    public /* bridge */ /* synthetic */ boolean enabled(Ja ja) {
        V0.b(ja);
        return true;
    }

    @Override // org.acra.collector.Collector
    public /* synthetic */ Collector.Order getOrder() {
        return C0718s9.b(this);
    }

    public boolean shouldCollect(Context context, Ja ja, ReportField reportField, Eq eq) {
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("collect", reportField);
        Bi.e("reportBuilder", eq);
        return ja.g.contains(reportField);
    }
}
