package defpackage;

/* JADX INFO: compiled from: AutoValue_CameraState_StateError.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class O3 extends AbstractC0968z7.a {
    public final int a;
    public final Throwable b;

    public O3(int i, Throwable th) {
        this.a = i;
        this.b = th;
    }

    @Override // defpackage.AbstractC0968z7.a
    public final Throwable a() {
        return this.b;
    }

    @Override // defpackage.AbstractC0968z7.a
    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0968z7.a)) {
            return false;
        }
        AbstractC0968z7.a aVar = (AbstractC0968z7.a) obj;
        if (this.a == aVar.b()) {
            Throwable th = this.b;
            if (th == null) {
                if (aVar.a() == null) {
                    return true;
                }
            } else if (th.equals(aVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (this.a ^ 1000003) * 1000003;
        Throwable th = this.b;
        return i ^ (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "StateError{code=" + this.a + ", cause=" + this.b + "}";
    }
}
