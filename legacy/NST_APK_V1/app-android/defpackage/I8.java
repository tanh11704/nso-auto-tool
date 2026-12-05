package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.regex.Pattern;
import java.util.zip.InflaterInputStream;

/* JADX INFO: compiled from: ChunkHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class I8 {
    public static final byte[] a;
    public static final Pattern b;

    static {
        "IHDR".getBytes(Vo.a);
        "PLTE".getBytes(Vo.a);
        "IDAT".getBytes(Vo.a);
        "IEND".getBytes(Vo.a);
        a = new byte[4096];
        b = Pattern.compile("[a-zA-Z][a-zA-Z][A-Z][a-zA-Z]");
    }

    public static byte[] a(int i, int i2, byte[] bArr) {
        try {
            InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr, i, i2));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            synchronized (a) {
                while (true) {
                    try {
                        byte[] bArr2 = a;
                        int i3 = inflaterInputStream.read(bArr2);
                        if (i3 > 0) {
                            byteArrayOutputStream.write(bArr2, 0, i3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            inflaterInputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new Zo(e);
        }
    }

    public static String b(int i, int i2, byte[] bArr) {
        return new String(bArr, i, i2, Vo.a);
    }
}
