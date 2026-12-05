package javax.microedition.media;

import java.io.InputStream;
import javax.microedition.media.protocol.SourceStream;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class InternalSourceStream extends InputStream {
    private static final int BUFFER_SIZE = 1024;
    private byte[] buffer = new byte[1024];
    private SourceStream sourceStream;

    public InternalSourceStream(SourceStream sourceStream) {
        this.sourceStream = sourceStream;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.sourceStream.read(this.buffer, 0, 1) == -1) {
            return -1;
        }
        return this.buffer[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return this.sourceStream.read(bArr, i, i2);
    }
}
