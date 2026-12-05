package javax.bluetooth;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class UUID {
    private static final String SHORT_UUID_BASE = "00001000800000805F9B34FB";
    public java.util.UUID uuid;

    public UUID(java.util.UUID uuid) {
        this.uuid = uuid;
    }

    private static String JSRToJavaString(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.insert(8, '-');
        sb.insert(13, '-');
        sb.insert(18, '-');
        sb.insert(23, '-');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof UUID)) {
            return false;
        }
        return this.uuid.equals(((UUID) obj).uuid);
    }

    public int hashCode() {
        return this.uuid.hashCode();
    }

    public String toString() {
        return this.uuid.toString().replaceAll("-", "").toUpperCase().replaceFirst("^0+(?!$)", "");
    }

    public UUID(long j) {
        this(Long.toHexString(j), true);
        if (j < 0 || j > 4294967295L) {
            throw new IllegalArgumentException("uuidValue is not in the range [0, 2^32 -1]");
        }
    }

    public UUID(String str, boolean z) {
        if (str != null) {
            int length = str.length();
            if (length == 0) {
                throw new IllegalArgumentException("UUID value is empty");
            }
            if (!z) {
                if (length <= 32) {
                    this.uuid = java.util.UUID.fromString(JSRToJavaString("00000000000000000000000000000000".substring(length) + str));
                    return;
                }
                throw new IllegalArgumentException("UUID value is too long");
            }
            if (length <= 8) {
                this.uuid = java.util.UUID.fromString(JSRToJavaString("00000000".substring(length) + str + SHORT_UUID_BASE));
                return;
            }
            throw new IllegalArgumentException("UUID value is too long");
        }
        throw new NullPointerException("UUID value is null");
    }
}
