package defpackage;

import android.graphics.Insets;

/* JADX INFO: renamed from: li, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Insets.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0476li {
    public static final C0476li e = new C0476li(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: li$a */
    /* JADX INFO: compiled from: Insets.java */
    public static class a {
        public static Insets a(int i, int i2, int i3, int i4) {
            return Insets.of(i, i2, i3, i4);
        }
    }

    public C0476li(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static C0476li a(C0476li c0476li, C0476li c0476li2) {
        return b(Math.max(c0476li.a, c0476li2.a), Math.max(c0476li.b, c0476li2.b), Math.max(c0476li.c, c0476li2.c), Math.max(c0476li.d, c0476li2.d));
    }

    public static C0476li b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new C0476li(i, i2, i3, i4);
    }

    public static C0476li c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return a.a(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0476li.class != obj.getClass()) {
            return false;
        }
        C0476li c0476li = (C0476li) obj;
        return this.d == c0476li.d && this.a == c0476li.a && this.c == c0476li.c && this.b == c0476li.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
