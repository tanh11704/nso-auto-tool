package defpackage;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Proxy;
import org.acra.ErrorReporter;

/* JADX INFO: renamed from: b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ACRA.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0101b {
    public static final C0101b a = new C0101b();
    public static final String b = C0101b.class.getSimpleName();
    public static final C0548ni c = new C0548ni(11);
    public static ErrorReporter d;

    static {
        Xt.a.getClass();
        d = (ErrorReporter) Proxy.newProxyInstance(Xt.class.getClassLoader(), new Class[]{ErrorReporter.class}, new Wt());
    }

    public static final boolean a() {
        String string;
        a.getClass();
        try {
            String strA = new Ht(new File("/proc/self/cmdline")).a();
            int length = strA.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                char cCharAt = strA.charAt(!z ? i : length);
                boolean z2 = cCharAt < ' ' || cCharAt == ' ';
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            string = strA.subSequence(i, length + 1).toString();
        } catch (IOException unused) {
            string = null;
        }
        return string != null && string.endsWith(":acra");
    }
}
