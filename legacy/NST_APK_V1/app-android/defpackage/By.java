package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: Volley.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class By implements C0578oc.c {
    public File a = null;
    public final /* synthetic */ Context b;

    public By(Context context) {
        this.b = context;
    }

    public final File a() {
        if (this.a == null) {
            this.a = new File(this.b.getCacheDir(), "volley");
        }
        return this.a;
    }
}
