package org.microemu.cldc.resource;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.io.InputConnection;
import javax.microedition.util.ContextHolder;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connection implements InputConnection, ConnectionImplementation {
    private static final String PROTOCOL = "resource://";
    private static final String PROTOCOL2 = "resource:";
    private boolean isSiemensProtocol;
    private String path;
    private InputStream stream;

    public static class ResourceInputStream extends InputStream {
        private final InputStream inputStream;

        public ResourceInputStream(InputStream inputStream) {
            this.inputStream = inputStream;
        }

        @Override // java.io.InputStream
        public int read() {
            return this.inputStream.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.inputStream.read(bArr, i, i2);
            if (i3 == -1) {
                return 0;
            }
            return i3;
        }
    }

    @Override // javax.microedition.io.Connection
    public void close() throws IOException {
        InputStream inputStream = this.stream;
        if (inputStream != null) {
            inputStream.close();
            this.stream = null;
        }
    }

    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String str, int i, boolean z) {
        if (str.startsWith(PROTOCOL)) {
            this.path = str.substring(11);
            this.isSiemensProtocol = false;
        } else {
            this.path = str.substring(9);
            this.isSiemensProtocol = true;
        }
        return this;
    }

    @Override // javax.microedition.io.InputConnection
    public DataInputStream openDataInputStream() {
        return new DataInputStream(openInputStream());
    }

    @Override // javax.microedition.io.InputConnection
    public InputStream openInputStream() throws IOException {
        if (this.stream != null) {
            throw new IOException("InputStream already opened");
        }
        InputStream resourceAsStream = ContextHolder.getResourceAsStream(null, this.path);
        this.stream = resourceAsStream;
        if (resourceAsStream != null) {
            return this.isSiemensProtocol ? new ResourceInputStream(this.stream) : resourceAsStream;
        }
        throw new IOException("File not found");
    }
}
