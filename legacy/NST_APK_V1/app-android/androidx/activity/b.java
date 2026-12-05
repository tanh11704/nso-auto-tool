package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;

/* JADX INFO: compiled from: ComponentActivity.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class b implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ IntentSender.SendIntentException c;
    public final /* synthetic */ ComponentActivity.b d;

    public b(ComponentActivity.b bVar, int i, IntentSender.SendIntentException sendIntentException) {
        this.d = bVar;
        this.b = i;
        this.c = sendIntentException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.c));
    }
}
