package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ef, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class CallableC0223ef implements Callable<Cif.a> {
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ C0364ic d;
    public final /* synthetic */ int e;

    public CallableC0223ef(String str, Context context, C0364ic c0364ic, int i) {
        this.b = str;
        this.c = context;
        this.d = c0364ic;
        this.e = i;
    }

    @Override // java.util.concurrent.Callable
    public final Cif.a call() {
        return Cif.a(this.b, this.c, this.d, this.e);
    }
}
