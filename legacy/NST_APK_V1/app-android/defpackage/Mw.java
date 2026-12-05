package defpackage;

/* JADX INFO: compiled from: TypePath.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Mw {
    public final byte[] a;
    public final int b;

    public Mw(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
    }

    public final String toString() {
        byte[] bArr = this.a;
        int i = this.b;
        byte b = bArr[i];
        StringBuilder sb = new StringBuilder(b * 2);
        for (int i2 = 0; i2 < b; i2++) {
            int i3 = i2 * 2;
            byte b2 = bArr[i3 + i + 1];
            if (b2 == 0) {
                sb.append('[');
            } else if (b2 == 1) {
                sb.append('.');
            } else if (b2 == 2) {
                sb.append('*');
            } else {
                if (b2 != 3) {
                    throw new AssertionError();
                }
                sb.append((int) bArr[i3 + i + 2]);
                sb.append(';');
            }
        }
        return sb.toString();
    }
}
