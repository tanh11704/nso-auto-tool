package defpackage;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* JADX INFO: renamed from: b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlertController.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RunnableC0103b1 implements Runnable {
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;
    public final /* synthetic */ AlertController d;

    public RunnableC0103b1(AlertController alertController, View view, View view2) {
        this.d = alertController;
        this.b = view;
        this.c = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertController.b(this.d.g, this.b, this.c);
    }
}
