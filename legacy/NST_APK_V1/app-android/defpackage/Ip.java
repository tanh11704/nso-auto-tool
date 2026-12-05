package defpackage;

import java.io.File;

/* JADX INFO: compiled from: Profile.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ip implements Comparable<Ip> {
    public String b;

    public Ip(String str) {
        this.b = str;
    }

    public final boolean a() {
        return new File(X9.e, Yt.d(new StringBuilder(), this.b, "/config.xml")).exists();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Ip ip) {
        return this.b.toLowerCase().compareTo(ip.b.toLowerCase());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Ip) {
            return this.b.equals(((Ip) obj).b);
        }
        return false;
    }

    public final String toString() {
        return this.b;
    }
}
