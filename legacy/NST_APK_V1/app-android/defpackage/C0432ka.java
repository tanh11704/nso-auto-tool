package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: ka, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstantDynamic.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0432ka {
    public final String a;
    public final String b;
    public final Dg c;
    public final Object[] d;

    public C0432ka(String str, String str2, Dg dg, Object... objArr) {
        this.a = str;
        this.b = str2;
        this.c = dg;
        this.d = objArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0432ka)) {
            return false;
        }
        C0432ka c0432ka = (C0432ka) obj;
        return this.a.equals(c0432ka.a) && this.b.equals(c0432ka.b) && this.c.equals(c0432ka.c) && Arrays.equals(this.d, c0432ka.d);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ Integer.rotateLeft(this.b.hashCode(), 8)) ^ Integer.rotateLeft(this.c.hashCode(), 16)) ^ Integer.rotateLeft(Arrays.hashCode(this.d), 24);
    }

    public final String toString() {
        return this.a + " : " + this.b + " " + String.valueOf(this.c) + " " + Arrays.toString(this.d);
    }
}
