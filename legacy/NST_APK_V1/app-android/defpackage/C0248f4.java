package defpackage;

import android.util.Range;
import android.util.Size;

/* JADX INFO: renamed from: f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_StreamSpec.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0248f4 extends Lt {
    public final Size b;
    public final Nc c;
    public final Range<Integer> d;
    public final W9 e;

    /* JADX INFO: renamed from: f4$a */
    /* JADX INFO: compiled from: AutoValue_StreamSpec.java */
    public static final class a extends Lt.a {
        public Size a;
        public final Nc b;
        public final Range<Integer> c;
        public W9 d;

        public a(Lt lt) {
            this.a = lt.d();
            this.b = lt.a();
            this.c = lt.b();
            this.d = lt.c();
        }

        public final C0248f4 a() {
            String strQ = this.a == null ? " resolution" : "";
            if (this.b == null) {
                strQ = strQ.concat(" dynamicRange");
            }
            if (this.c == null) {
                strQ = V0.q(strQ, " expectedFrameRateRange");
            }
            if (strQ.isEmpty()) {
                return new C0248f4(this.a, this.b, this.c, this.d);
            }
            throw new IllegalStateException("Missing required properties:".concat(strQ));
        }
    }

    public C0248f4(Size size, Nc nc, Range range, W9 w9) {
        this.b = size;
        this.c = nc;
        this.d = range;
        this.e = w9;
    }

    @Override // defpackage.Lt
    public final Nc a() {
        return this.c;
    }

    @Override // defpackage.Lt
    public final Range<Integer> b() {
        return this.d;
    }

    @Override // defpackage.Lt
    public final W9 c() {
        return this.e;
    }

    @Override // defpackage.Lt
    public final Size d() {
        return this.b;
    }

    @Override // defpackage.Lt
    public final a e() {
        return new a(this);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Lt)) {
            return false;
        }
        Lt lt = (Lt) obj;
        if (this.b.equals(lt.d()) && this.c.equals(lt.a()) && this.d.equals(lt.b())) {
            W9 w9 = this.e;
            if (w9 == null) {
                if (lt.c() == null) {
                    return true;
                }
            } else if (w9.equals(lt.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        W9 w9 = this.e;
        return iHashCode ^ (w9 == null ? 0 : w9.hashCode());
    }

    public final String toString() {
        return "StreamSpec{resolution=" + this.b + ", dynamicRange=" + this.c + ", expectedFrameRateRange=" + this.d + ", implementationOptions=" + this.e + "}";
    }
}
