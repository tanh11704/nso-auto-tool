package javax.microedition.io;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface DatagramConnection extends Connection {
    int getMaximumLength();

    int getNominalLength();

    Datagram newDatagram(int i);

    Datagram newDatagram(int i, String str);

    Datagram newDatagram(byte[] bArr, int i);

    Datagram newDatagram(byte[] bArr, int i, String str);

    void receive(Datagram datagram);

    void send(Datagram datagram);
}
