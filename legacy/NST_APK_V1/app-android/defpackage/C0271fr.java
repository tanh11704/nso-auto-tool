package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: fr, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0271fr<T> implements Serializable {

    /* JADX INFO: renamed from: fr$a */
    /* JADX INFO: compiled from: Result.kt */
    public static final class a implements Serializable {
        public final Throwable b;

        public a(Throwable th) {
            Bi.e("exception", th);
            this.b = th;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                if (Bi.a(this.b, ((a) obj).b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return "Failure(" + this.b + ')';
        }
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).b;
        }
        return null;
    }
}
