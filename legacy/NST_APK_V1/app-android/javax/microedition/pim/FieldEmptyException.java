package javax.microedition.pim;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class FieldEmptyException extends RuntimeException {
    private final int field;

    public FieldEmptyException() {
        this.field = 0;
    }

    public int getField() {
        return this.field;
    }

    public FieldEmptyException(String str) {
        super(str);
        this.field = 0;
    }

    public FieldEmptyException(String str, int i) {
        super(str);
        this.field = i;
    }
}
