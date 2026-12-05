package org.microemu.cldc.file;

import java.io.IOException;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connection implements ConnectionImplementation {
    public static final int CONNECTIONTYPE_SYSTEM_FS = 0;
    public static final String PROTOCOL = "file://";
    private static int connectionType;

    public static int getConnectionType() {
        return connectionType;
    }

    public static void setConnectionType(int i) {
        connectionType = i;
    }

    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String str, int i, boolean z) throws IOException {
        if (!str.startsWith(PROTOCOL)) {
            throw new IOException("Invalid Protocol ".concat(str));
        }
        if (connectionType == 0) {
            return new FileSystemFileConnection(str);
        }
        throw new IOException("Invalid connectionType configuration");
    }
}
