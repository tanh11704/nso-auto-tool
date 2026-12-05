package defpackage;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: ActivityResultContract.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class K0<I, O> {

    /* JADX INFO: compiled from: ActivityResultContract.kt */
    public static final class a<T> {
        public final T a;

        public a(T t) {
            this.a = t;
        }
    }

    public abstract Intent a(Context context, I i);

    public a<O> b(Context context, I i) {
        Bi.e("context", context);
        return null;
    }

    public abstract Object c(Intent intent, int i);
}
