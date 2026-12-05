package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.logging.Logger;

/* JADX INFO: compiled from: PngHelperInternal.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Vo {
    public static final Charset a;
    public static final Charset b;

    /* JADX INFO: compiled from: PngHelperInternal.java */
    public static class a extends ThreadLocal<Boolean> {
        @Override // java.lang.ThreadLocal
        public final /* bridge */ /* synthetic */ Boolean initialValue() {
            return Boolean.FALSE;
        }
    }

    static {
        Logger.getLogger(Vo.class.getName());
        a = Charset.forName("ISO-8859-1");
        b = Charset.forName("UTF-8");
        new a();
    }

    public static int a(ByteArrayInputStream byteArrayInputStream) {
        try {
            return byteArrayInputStream.read();
        } catch (IOException e) {
            throw new C0090ap("error reading byte", e);
        }
    }

    public static int b(int i, byte[] bArr) {
        return bArr[i] & 255;
    }

    public static int c(int i, byte[] bArr) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    public static int d(ByteArrayInputStream byteArrayInputStream) {
        try {
            int i = byteArrayInputStream.read();
            int i2 = byteArrayInputStream.read();
            int i3 = byteArrayInputStream.read();
            int i4 = byteArrayInputStream.read();
            if (i == -1 || i2 == -1 || i3 == -1 || i4 == -1) {
                return -1;
            }
            return (i << 24) | (i2 << 16) | ((i3 << 8) + i4);
        } catch (IOException e) {
            throw new C0090ap("error reading Int4", e);
        }
    }

    public static final int e(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
