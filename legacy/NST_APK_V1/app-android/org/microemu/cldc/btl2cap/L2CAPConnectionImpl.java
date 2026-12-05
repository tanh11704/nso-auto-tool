package org.microemu.cldc.btl2cap;

import android.bluetooth.BluetoothSocket;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.bluetooth.L2CAPConnection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class L2CAPConnectionImpl implements L2CAPConnection {
    private InputStream is;
    private OutputStream os;
    public BluetoothSocket socket;

    public L2CAPConnectionImpl(BluetoothSocket bluetoothSocket) {
        this.socket = bluetoothSocket;
        this.os = bluetoothSocket.getOutputStream();
        this.is = bluetoothSocket.getInputStream();
    }

    @Override // javax.microedition.io.Connection
    public void close() throws IOException {
        BluetoothSocket bluetoothSocket = this.socket;
        if (bluetoothSocket != null) {
            bluetoothSocket.close();
        }
    }

    @Override // javax.bluetooth.L2CAPConnection
    public int getReceiveMTU() {
        return L2CAPConnection.DEFAULT_MTU;
    }

    @Override // javax.bluetooth.L2CAPConnection
    public int getTransmitMTU() {
        return L2CAPConnection.DEFAULT_MTU;
    }

    @Override // javax.bluetooth.L2CAPConnection
    public boolean ready() {
        return this.is.available() > 0;
    }

    @Override // javax.bluetooth.L2CAPConnection
    public int receive(byte[] bArr) {
        return this.is.read(bArr);
    }

    @Override // javax.bluetooth.L2CAPConnection
    public void send(byte[] bArr) throws IOException {
        this.os.write(bArr);
    }
}
