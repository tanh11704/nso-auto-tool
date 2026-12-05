package org.acra.sender;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.Bi;
import defpackage.C0101b;
import defpackage.C0509mf;
import defpackage.D6;
import defpackage.Ja;

/* JADX INFO: compiled from: LegacySenderService.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class LegacySenderService extends Service {
    public static final /* synthetic */ int b = 0;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Bi.e("intent", intent);
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Bi.e("intent", intent);
        if (!intent.hasExtra("acraConfig")) {
            C0101b c0101b = C0101b.a;
            return 3;
        }
        Ja ja = (Ja) C0509mf.q(intent.getStringExtra("acraConfig"));
        if (ja == null) {
            return 3;
        }
        new Thread(new D6(this, ja, intent, 4)).start();
        return 3;
    }
}
