package defpackage;

import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: InternalZipConstants.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ai {
    public static final Charset a;
    public static final Charset b;

    static {
        String str = File.separator;
        Charset charsetForName = Charset.forName("UTF-8");
        a = charsetForName;
        b = charsetForName;
    }
}
