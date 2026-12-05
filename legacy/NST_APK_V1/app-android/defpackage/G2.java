package defpackage;

/* JADX INFO: compiled from: AppItem.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class G2 {
    public int a;
    public String b;
    public String c;
    public final String d;
    public final String e;
    public final String f;

    public G2(String str, String str2, String str3, String str4) {
        this.f = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final String a() {
        if (this.b == null) {
            return null;
        }
        return X9.f + this.b;
    }

    public final String b() {
        return X9.f + this.f;
    }

    public final void c(String str) {
        if (str.length() > 0 && str.charAt(0) != '/') {
            str = "/".concat(str);
        }
        this.b = Yt.d(new StringBuilder(), this.f, str);
    }
}
