package defpackage;

import java.util.List;

/* JADX INFO: renamed from: e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0212e4 extends C0414js.e {
    public final Eb a;
    public final List<Eb> b;
    public final String c;
    public final int d;
    public final Nc e;

    /* JADX INFO: renamed from: e4$a */
    /* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
    public static final class a extends C0414js.e.a {
        public Eb a;
        public List<Eb> b;
        public String c;
        public Integer d;
        public Nc e;

        public final C0212e4 a() {
            String strQ = this.a == null ? " surface" : "";
            if (this.b == null) {
                strQ = strQ.concat(" sharedSurfaces");
            }
            if (this.d == null) {
                strQ = V0.q(strQ, " surfaceGroupId");
            }
            if (this.e == null) {
                strQ = V0.q(strQ, " dynamicRange");
            }
            if (strQ.isEmpty()) {
                return new C0212e4(this.a, this.b, this.c, this.d.intValue(), this.e);
            }
            throw new IllegalStateException("Missing required properties:".concat(strQ));
        }
    }

    public C0212e4(Eb eb, List list, String str, int i, Nc nc) {
        this.a = eb;
        this.b = list;
        this.c = str;
        this.d = i;
        this.e = nc;
    }

    @Override // defpackage.C0414js.e
    public final Nc b() {
        return this.e;
    }

    @Override // defpackage.C0414js.e
    public final String c() {
        return this.c;
    }

    @Override // defpackage.C0414js.e
    public final List<Eb> d() {
        return this.b;
    }

    @Override // defpackage.C0414js.e
    public final Eb e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0414js.e)) {
            return false;
        }
        C0414js.e eVar = (C0414js.e) obj;
        return this.a.equals(eVar.e()) && this.b.equals(eVar.d()) && ((str = this.c) != null ? str.equals(eVar.c()) : eVar.c() == null) && this.d == eVar.f() && this.e.equals(eVar.b());
    }

    @Override // defpackage.C0414js.e
    public final int f() {
        return this.d;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        return ((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode();
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=" + this.c + ", surfaceGroupId=" + this.d + ", dynamicRange=" + this.e + "}";
    }
}
