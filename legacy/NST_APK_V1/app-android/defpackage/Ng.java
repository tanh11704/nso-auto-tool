package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ng {
    public final String a;
    public final String b;

    public Ng(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Ng.class != obj.getClass()) {
            return false;
        }
        Ng ng = (Ng) obj;
        return TextUtils.equals(this.a, ng.a) && TextUtils.equals(this.b, ng.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Header[name=");
        sb.append(this.a);
        sb.append(",value=");
        return Yt.d(sb, this.b, "]");
    }
}
