package javax.microedition.media.protocol;

import javax.microedition.media.Controllable;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface SourceStream extends Controllable {
    public static final int NOT_SEEKABLE = 0;
    public static final int RANDOM_ACCESSIBLE = 2;
    public static final int SEEKABLE_TO_START = 1;

    ContentDescriptor getContentDescriptor();

    long getContentLength();

    int getSeekType();

    int getTransferSize();

    int read(byte[] bArr, int i, int i2);

    long seek(long j);

    long tell();
}
