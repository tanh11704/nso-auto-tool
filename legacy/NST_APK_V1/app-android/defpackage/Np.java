package defpackage;

/* JADX INFO: compiled from: PropertyReference.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Np extends AbstractC0571o5 implements InterfaceC0513mj {
    public final boolean h;

    public Np(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.h = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Np) {
            Np np = (Np) obj;
            return e().equals(np.e()) && this.e.equals(np.e) && this.f.equals(np.f) && Bi.a(this.c, np.c);
        }
        if (obj instanceof InterfaceC0513mj) {
            return obj.equals(f());
        }
        return false;
    }

    public final InterfaceC0405jj f() {
        if (this.h) {
            return this;
        }
        InterfaceC0405jj interfaceC0405jj = this.b;
        if (interfaceC0405jj != null) {
            return interfaceC0405jj;
        }
        InterfaceC0405jj interfaceC0405jjA = a();
        this.b = interfaceC0405jjA;
        return interfaceC0405jjA;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + (e().hashCode() * 31)) * 31);
    }

    public final String toString() {
        InterfaceC0405jj interfaceC0405jjF = f();
        return interfaceC0405jjF != this ? interfaceC0405jjF.toString() : Yt.d(new StringBuilder("property "), this.e, " (Kotlin reflection is not available)");
    }

    public Np() {
        super(AbstractC0571o5.a.b, null, null, null, false);
        this.h = false;
    }
}
