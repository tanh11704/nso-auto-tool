package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallableReference.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0571o5 implements InterfaceC0405jj, Serializable {
    public transient InterfaceC0405jj b;
    public final Object c;
    public final Class d;
    public final String e;
    public final String f;
    public final boolean g;

    /* JADX INFO: renamed from: o5$a */
    /* JADX INFO: compiled from: CallableReference.java */
    public static class a implements Serializable {
        public static final a b = new a();
    }

    public AbstractC0571o5(Object obj, Class cls, String str, String str2, boolean z) {
        this.c = obj;
        this.d = cls;
        this.e = str;
        this.f = str2;
        this.g = z;
    }

    public abstract InterfaceC0405jj a();

    public final V8 e() {
        V8 x8;
        Class cls = this.d;
        if (cls == null) {
            return null;
        }
        if (this.g) {
            C0915xq.a.getClass();
            x8 = new C0482lo(cls);
        } else {
            C0915xq.a.getClass();
            x8 = new X8(cls);
        }
        return x8;
    }
}
