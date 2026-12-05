package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: ZipException.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class oz extends IOException {
    public oz(String str) {
        super(str);
    }

    public oz(IOException iOException) {
        super(iOException);
    }

    public oz(IOException iOException, int i) {
        super("Zip headers not found. Probably not a zip file or a corrupted zip file", iOException);
    }

    public oz(String str, int i) {
        super(str);
    }

    public oz(String str, Throwable th) {
        super(str, th);
    }
}
