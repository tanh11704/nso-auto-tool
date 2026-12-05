package ru.playsoftware.j2meloader.crashes;

import android.content.Context;
import defpackage.Ja;
import defpackage.K1;
import defpackage.Kq;
import org.acra.sender.ReportSenderFactory;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AppCenterSenderFactory implements ReportSenderFactory {
    @Override // org.acra.sender.ReportSenderFactory
    public Kq create(Context context, Ja ja) {
        return new K1();
    }

    @Override // org.acra.sender.ReportSenderFactory, defpackage.Eo
    public boolean enabled(Ja ja) {
        return true;
    }
}
