package defpackage;

import androidx.emoji2.text.g;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: kd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmojiMetadata.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0435kd {
    public static final ThreadLocal<Nl> d = new ThreadLocal<>();
    public final int a;
    public final g b;
    public volatile int c = 0;

    public C0435kd(g gVar, int i) {
        this.b = gVar;
        this.a = i;
    }

    public final int a(int i) {
        Nl nlC = c();
        int iA = nlC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = nlC.b;
        int i2 = iA + nlC.a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final int b() {
        Nl nlC = c();
        int iA = nlC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i = iA + nlC.a;
        return nlC.b.getInt(nlC.b.getInt(i) + i);
    }

    public final Nl c() {
        ThreadLocal<Nl> threadLocal = d;
        Nl nl = threadLocal.get();
        if (nl == null) {
            nl = new Nl();
            threadLocal.set(nl);
        }
        Ol ol = this.b.a;
        int iA = ol.a(6);
        if (iA != 0) {
            int i = iA + ol.a;
            int i2 = (this.a * 4) + ol.b.getInt(i) + i + 4;
            int i3 = ol.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ol.b;
            nl.b = byteBuffer;
            if (byteBuffer != null) {
                nl.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                nl.c = i4;
                nl.d = nl.b.getShort(i4);
            } else {
                nl.a = 0;
                nl.c = 0;
                nl.d = 0;
            }
        }
        return nl;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        Nl nlC = c();
        int iA = nlC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? nlC.b.getInt(iA + nlC.a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i = 0; i < iB; i++) {
            sb.append(Integer.toHexString(a(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
