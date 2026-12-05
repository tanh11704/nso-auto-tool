package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: v8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Charsets.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0825v8 {
    public static final Charset a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        Bi.d("forName(\"UTF-8\")", charsetForName);
        a = charsetForName;
        Bi.d("forName(\"UTF-16\")", Charset.forName("UTF-16"));
        Bi.d("forName(\"UTF-16BE\")", Charset.forName("UTF-16BE"));
        Bi.d("forName(\"UTF-16LE\")", Charset.forName("UTF-16LE"));
        Bi.d("forName(\"US-ASCII\")", Charset.forName("US-ASCII"));
        Bi.d("forName(\"ISO-8859-1\")", Charset.forName("ISO-8859-1"));
    }
}
