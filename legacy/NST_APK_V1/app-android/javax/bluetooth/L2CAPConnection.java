package javax.bluetooth;

import javax.microedition.io.Connection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface L2CAPConnection extends Connection {
    public static final int DEFAULT_MTU = 672;
    public static final int MINIMUM_MTU = 48;

    int getReceiveMTU();

    int getTransmitMTU();

    boolean ready();

    int receive(byte[] bArr);

    void send(byte[] bArr);
}
