package defpackage;

/* JADX INFO: renamed from: h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0320h4 extends AbstractC0811uu {
    public final int a;
    public final int b;
    public final long c;

    public C0320h4(int i, int i2, long j) {
        if (i == 0) {
            throw new NullPointerException("Null configType");
        }
        this.a = i;
        if (i2 == 0) {
            throw new NullPointerException("Null configSize");
        }
        this.b = i2;
        this.c = j;
    }

    @Override // defpackage.AbstractC0811uu
    public final int b() {
        return this.b;
    }

    @Override // defpackage.AbstractC0811uu
    public final int c() {
        return this.a;
    }

    @Override // defpackage.AbstractC0811uu
    public final long d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0811uu)) {
            return false;
        }
        AbstractC0811uu abstractC0811uu = (AbstractC0811uu) obj;
        return P5.g(this.a, abstractC0811uu.c()) && P5.g(this.b, abstractC0811uu.b()) && this.c == abstractC0811uu.d();
    }

    public final int hashCode() {
        int iS = (((P5.s(this.a) ^ 1000003) * 1000003) ^ P5.s(this.b)) * 1000003;
        long j = this.c;
        return iS ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("SurfaceConfig{configType=");
        int i = this.a;
        if (i == 1) {
            str = "PRIV";
        } else if (i == 2) {
            str = "YUV";
        } else if (i != 3) {
            str = i != 4 ? "null" : "RAW";
        } else {
            str = "JPEG";
        }
        sb.append(str);
        sb.append(", configSize=");
        switch (this.b) {
            case 1:
                str2 = "VGA";
                break;
            case 2:
                str2 = "s720p";
                break;
            case 3:
                str2 = "PREVIEW";
                break;
            case 4:
                str2 = "s1440p";
                break;
            case 5:
                str2 = "RECORD";
                break;
            case 6:
                str2 = "MAXIMUM";
                break;
            case 7:
                str2 = "ULTRA_MAXIMUM";
                break;
            case 8:
                str2 = "NOT_SUPPORT";
                break;
            default:
                str2 = "null";
                break;
        }
        sb.append(str2);
        sb.append(", streamUseCase=");
        sb.append(this.c);
        sb.append("}");
        return sb.toString();
    }
}
