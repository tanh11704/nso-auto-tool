package javax.microedition.io;

import java.io.DataOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface OutputConnection extends Connection {
    DataOutputStream openDataOutputStream();

    OutputStream openOutputStream();
}
