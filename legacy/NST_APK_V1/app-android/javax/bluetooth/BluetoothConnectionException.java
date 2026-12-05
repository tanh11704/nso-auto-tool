package javax.bluetooth;

import java.io.IOException;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class BluetoothConnectionException extends IOException {
    public static final int FAILED_NOINFO = 4;
    public static final int NO_RESOURCES = 3;
    public static final int SECURITY_BLOCK = 2;
    public static final int TIMEOUT = 5;
    public static final int UNACCEPTABLE_PARAMS = 6;
    public static final int UNKNOWN_PSM = 1;
    private static final long serialVersionUID = 1;
    private int errorCode;

    public BluetoothConnectionException(int i) {
        if (i < 1 || i > 6) {
            throw new IllegalArgumentException();
        }
        this.errorCode = i;
    }

    public int getStatus() {
        return this.errorCode;
    }

    public BluetoothConnectionException(int i, String str) {
        super(str);
        if (i >= 1 && i <= 6) {
            this.errorCode = i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
