package javax.microedition.io;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface SocketConnection extends StreamConnection {
    public static final byte DELAY = 0;
    public static final byte KEEPALIVE = 2;
    public static final byte LINGER = 1;
    public static final byte RCVBUF = 3;
    public static final byte SNDBUF = 4;

    String getAddress();

    String getLocalAddress();

    int getLocalPort();

    int getPort();

    int getSocketOption(byte b);

    void setSocketOption(byte b, int i);
}
