package defpackage;

import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: Handler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Eg {
    public final C0621pj a;
    public final C0621pj b;
    public final C0621pj c;
    public final int d;
    public final String e;
    public Eg f;

    public Eg(C0621pj c0621pj, C0621pj c0621pj2, C0621pj c0621pj3, int i, String str) {
        this.a = c0621pj;
        this.b = c0621pj2;
        this.c = c0621pj3;
        this.d = i;
        this.e = str;
    }

    public static Eg a(Eg eg, C0621pj c0621pj, C0621pj c0621pj2) {
        if (eg == null) {
            return null;
        }
        Eg egA = a(eg.f, c0621pj, c0621pj2);
        eg.f = egA;
        C0621pj c0621pj3 = eg.a;
        int i = c0621pj3.d;
        C0621pj c0621pj4 = eg.b;
        int i2 = c0621pj4.d;
        int i3 = c0621pj.d;
        int i4 = c0621pj2 == null ? ReverbSourceControl.DISCONNECT : c0621pj2.d;
        if (i3 >= i2 || i4 <= i) {
            return eg;
        }
        if (i3 <= i) {
            return i4 >= i2 ? egA : new Eg(eg, c0621pj2, c0621pj4);
        }
        if (i4 >= i2) {
            return new Eg(eg, c0621pj3, c0621pj);
        }
        eg.f = new Eg(eg, c0621pj2, c0621pj4);
        return new Eg(eg, c0621pj3, c0621pj);
    }

    public Eg(Eg eg, C0621pj c0621pj, C0621pj c0621pj2) {
        this(c0621pj, c0621pj2, eg.c, eg.d, eg.e);
        this.f = eg.f;
    }
}
