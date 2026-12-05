package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: renamed from: x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RunnableC0891x2 implements Runnable {
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Typeface c;
    public final /* synthetic */ int d;

    public RunnableC0891x2(TextView textView, Typeface typeface, int i) {
        this.b = textView;
        this.c = typeface;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.setTypeface(this.c, this.d);
    }
}
