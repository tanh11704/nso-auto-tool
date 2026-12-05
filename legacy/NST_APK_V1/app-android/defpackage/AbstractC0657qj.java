package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: qj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Lambda.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0657qj<R> implements Serializable {
    public AbstractC0657qj(int i) {
    }

    public final String toString() {
        C0915xq.a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        Bi.d("renderLambdaToString(this)", string);
        return string;
    }
}
