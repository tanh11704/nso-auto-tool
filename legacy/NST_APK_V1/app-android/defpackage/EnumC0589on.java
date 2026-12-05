package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: on, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationLite.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public enum EnumC0589on {
    COMPLETE;

    /* JADX INFO: renamed from: on$a */
    /* JADX INFO: compiled from: NotificationLite.java */
    public static final class a implements Serializable {
    }

    /* JADX INFO: renamed from: on$b */
    /* JADX INFO: compiled from: NotificationLite.java */
    public static final class b implements Serializable {
        public final Throwable b;

        public b(Throwable th) {
            this.b = th;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return C0840vn.a(this.b, ((b) obj).b);
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return "NotificationLite.Error[" + this.b + "]";
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
