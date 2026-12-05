package javax.obex;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ServerRequestHandler {
    private long connectionID = -1;

    public final HeaderSet createHeaderSet() {
        return null;
    }

    public long getConnectionID() {
        return this.connectionID;
    }

    public int onConnect(HeaderSet headerSet, HeaderSet headerSet2) {
        return 160;
    }

    public int onDelete(HeaderSet headerSet, HeaderSet headerSet2) {
        return 209;
    }

    public int onGet(Operation operation) {
        return 209;
    }

    public int onPut(Operation operation) {
        return 209;
    }

    public int onSetPath(HeaderSet headerSet, HeaderSet headerSet2, boolean z, boolean z2) {
        return 209;
    }

    public void setConnectionID(long j) {
        if (j == -1 || (j >= 0 && j <= 4294967295L)) {
            this.connectionID = j;
        } else {
            throw new IllegalArgumentException("Invalid connectionID " + j);
        }
    }

    public void onAuthenticationFailure(byte[] bArr) {
    }

    public void onDisconnect(HeaderSet headerSet, HeaderSet headerSet2) {
    }
}
