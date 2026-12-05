package org.microemu.cldc.socket;

import java.io.IOException;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connection implements ConnectionImplementation {
    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String str, int i, boolean z) throws IOException {
        if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
            throw new IOException("No network");
        }
        int iLastIndexOf = str.lastIndexOf(58);
        if (iLastIndexOf == -1) {
            throw new IllegalArgumentException("Port missing");
        }
        String strSubstring = str.substring(iLastIndexOf + 1);
        int i2 = strSubstring.length() > 0 ? Integer.parseInt(strSubstring) : -1;
        String strSubstring2 = str.substring(9, iLastIndexOf);
        if (strSubstring2.length() <= 0) {
            return i2 == -1 ? new ServerSocketConnection() : new ServerSocketConnection(i2);
        }
        if (i2 != -1) {
            return new SocketConnection(strSubstring2, i2);
        }
        throw new IllegalArgumentException("Port missing");
    }

    public void close() {
    }
}
