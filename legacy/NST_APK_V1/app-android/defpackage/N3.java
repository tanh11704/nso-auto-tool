package defpackage;

/* JADX INFO: compiled from: AutoValue_CameraState.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class N3 extends AbstractC0968z7 {
    public final int a;
    public final AbstractC0968z7.a b;

    public N3(int i, O3 o3) {
        if (i == 0) {
            throw new NullPointerException("Null type");
        }
        this.a = i;
        this.b = o3;
    }

    @Override // defpackage.AbstractC0968z7
    public final AbstractC0968z7.a a() {
        return this.b;
    }

    @Override // defpackage.AbstractC0968z7
    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0968z7)) {
            return false;
        }
        AbstractC0968z7 abstractC0968z7 = (AbstractC0968z7) obj;
        if (P5.g(this.a, abstractC0968z7.b())) {
            AbstractC0968z7.a aVar = this.b;
            if (aVar == null) {
                if (abstractC0968z7.a() == null) {
                    return true;
                }
            } else if (aVar.equals(abstractC0968z7.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iS = (P5.s(this.a) ^ 1000003) * 1000003;
        AbstractC0968z7.a aVar = this.b;
        return iS ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CameraState{type=");
        int i = this.a;
        if (i == 1) {
            str = "PENDING_OPEN";
        } else if (i == 2) {
            str = "OPENING";
        } else if (i == 3) {
            str = "OPEN";
        } else if (i != 4) {
            str = i != 5 ? "null" : "CLOSED";
        } else {
            str = "CLOSING";
        }
        sb.append(str);
        sb.append(", error=");
        sb.append(this.b);
        sb.append("}");
        return sb.toString();
    }
}
