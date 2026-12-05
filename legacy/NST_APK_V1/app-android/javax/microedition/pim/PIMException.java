package javax.microedition.pim;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class PIMException extends Exception {
    public static final int FEATURE_NOT_SUPPORTED = 0;
    public static final int GENERAL_ERROR = 1;
    public static final int LIST_CLOSED = 2;
    public static final int LIST_NOT_ACCESSIBLE = 3;
    public static final int MAX_CATEGORIES_EXCEEDED = 4;
    public static final int UNSUPPORTED_VERSION = 5;
    public static final int UPDATE_ERROR = 6;
    private final int reason;

    public PIMException() {
        this.reason = 0;
    }

    public int getReason() {
        return this.reason;
    }

    public PIMException(String str) {
        super(str);
        this.reason = 0;
    }

    public PIMException(String str, int i) {
        super(str);
        this.reason = i;
    }
}
