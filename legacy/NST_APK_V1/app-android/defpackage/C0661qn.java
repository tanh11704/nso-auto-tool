package defpackage;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: renamed from: qn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NullSender.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0661qn implements Kq {
    @Override // defpackage.Kq
    public final void a(Context context, Ua ua, Bundle bundle) {
        Bi.e("context", context);
        Bi.e("extras", bundle);
        b(context, ua);
    }

    public final void b(Context context, Ua ua) {
        Bi.e("context", context);
        C0101b.c.y(C0101b.b, context.getPackageName() + " reports will NOT be sent - no valid ReportSender was found!");
    }
}
