package org.microemu.microedition.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connection;
import org.microemu.microedition.Implementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ConnectorDelegate extends Implementation {
    Connection open(String str);

    Connection open(String str, int i);

    Connection open(String str, int i, boolean z);

    DataInputStream openDataInputStream(String str);

    DataOutputStream openDataOutputStream(String str);

    InputStream openInputStream(String str);

    OutputStream openOutputStream(String str);
}
