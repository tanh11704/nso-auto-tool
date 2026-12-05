package defpackage;

/* JADX INFO: compiled from: PngChunk.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Go {
    public final String a;
    public final Dh b;
    public J8 c;

    public Go(String str, Dh dh) {
        this.a = str;
        this.b = dh;
        byte[] bArr = I8.a;
        Character.isUpperCase(str.charAt(0));
        Character.isUpperCase(str.charAt(1));
        Character.isUpperCase(str.charAt(3));
    }

    public abstract boolean a();

    public abstract void b(J8 j8);

    public final String toString() {
        StringBuilder sb = new StringBuilder("chunk id= ");
        sb.append(this.a);
        sb.append(" (len=");
        J8 j8 = this.c;
        sb.append(j8 != null ? j8.a : -1);
        sb.append(" offset=");
        J8 j9 = this.c;
        sb.append(j9 != null ? j9.e : -1L);
        sb.append(")");
        return sb.toString();
    }
}
