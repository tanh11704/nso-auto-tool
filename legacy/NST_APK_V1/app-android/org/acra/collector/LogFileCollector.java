package org.acra.collector;

import android.content.Context;
import defpackage.Bi;
import defpackage.Eq;
import defpackage.Ht;
import defpackage.Ja;
import defpackage.Ua;
import defpackage.V0;
import org.acra.ReportField;

/* JADX INFO: compiled from: LogFileCollector.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class LogFileCollector extends BaseReportFieldCollector {
    public LogFileCollector() {
        super(ReportField.APPLICATION_LOG);
    }

    @Override // org.acra.collector.BaseReportFieldCollector
    public void collect(ReportField reportField, Context context, Ja ja, Eq eq, Ua ua) {
        Bi.e("reportField", reportField);
        Bi.e("context", context);
        Bi.e("config", ja);
        Bi.e("reportBuilder", eq);
        Bi.e("target", ua);
        ReportField reportField2 = ReportField.APPLICATION_LOG;
        Ht ht = new Ht(ja.s.getFile(context, ja.q));
        ht.b = ja.r;
        ua.i(reportField2, ht.a());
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
