package javax.microedition.pim;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class UnsupportedFieldException extends RuntimeException {
    private final int field;

    public UnsupportedFieldException() {
        this.field = 0;
    }

    public int getField() {
        return this.field;
    }

    public UnsupportedFieldException(String str) {
        super(str);
        this.field = 0;
    }

    public UnsupportedFieldException(String str, int i) {
        super(str);
        this.field = i;
    }
}
