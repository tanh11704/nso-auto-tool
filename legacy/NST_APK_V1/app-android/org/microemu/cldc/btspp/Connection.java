package org.microemu.cldc.btspp;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import defpackage.RunnableC0459l1;
import java.io.IOException;
import java.io.OutputStream;
import javax.bluetooth.UUID;
import javax.microedition.io.StreamConnection;
import javax.microedition.io.StreamConnectionNotifier;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connection implements ConnectionImplementation, StreamConnectionNotifier {
    private BluetoothServerSocket serverSocket = null;
    private BluetoothServerSocket nameServerSocket = null;
    public BluetoothSocket socket = null;
    public UUID connUuid = null;
    private boolean skipAfterWrite = false;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openConnection$0(String str) {
        try {
            byte[] bArr = new byte[256];
            byte[] bytes = str.getBytes();
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            OutputStream outputStream = this.nameServerSocket.accept().getOutputStream();
            outputStream.write(0);
            outputStream.write(bArr);
            outputStream.flush();
            this.nameServerSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // javax.microedition.io.StreamConnectionNotifier
    public StreamConnection acceptAndOpen() throws IOException {
        BluetoothServerSocket bluetoothServerSocket = this.serverSocket;
        if (bluetoothServerSocket == null) {
            throw new IOException();
        }
        BluetoothSocket bluetoothSocketAccept = bluetoothServerSocket.accept();
        this.socket = bluetoothSocketAccept;
        return new SPPConnectionImpl(bluetoothSocketAccept, this.skipAfterWrite);
    }

    @Override // javax.microedition.io.Connection
    public void close() throws IOException {
        BluetoothServerSocket bluetoothServerSocket = this.serverSocket;
        if (bluetoothServerSocket != null) {
            bluetoothServerSocket.close();
        }
        BluetoothServerSocket bluetoothServerSocket2 = this.nameServerSocket;
        if (bluetoothServerSocket2 != null) {
            bluetoothServerSocket2.close();
        }
    }

    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String str, int i, boolean z) {
        if (str == null) {
            throw new IllegalArgumentException("URL is null");
        }
        System.out.println("***** Connection URL: ".concat(str));
        int iLastIndexOf = str.lastIndexOf(58);
        if (iLastIndexOf == -1) {
            throw new IllegalArgumentException("Port missing");
        }
        String strSubstring = str.substring(8, iLastIndexOf);
        int iIndexOf = str.indexOf(";");
        String[] strArrSplit = str.substring(iIndexOf + 1).split(";");
        String strSubstring2 = "";
        boolean z2 = false;
        boolean z3 = false;
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            if (strArrSplit[i2].startsWith("authenticate=")) {
                String str2 = strArrSplit[i2];
                z2 = Boolean.parseBoolean(str2.substring(str2.indexOf("=") + 1));
            }
            if (strArrSplit[i2].startsWith("encrypt=")) {
                String str3 = strArrSplit[i2];
                z3 = Boolean.parseBoolean(str3.substring(str3.indexOf("=") + 1));
            }
            if (strArrSplit[i2].startsWith("name=")) {
                String str4 = strArrSplit[i2];
                strSubstring2 = str4.substring(str4.indexOf("=") + 1);
            }
            if (strArrSplit[i2].startsWith("skipAfterWrite=")) {
                String str5 = strArrSplit[i2];
                this.skipAfterWrite = Boolean.parseBoolean(str5.substring(str5.indexOf("=") + 1));
            }
        }
        if (iIndexOf == -1) {
            iIndexOf = str.length() - 1;
        }
        boolean z4 = z2 && z3;
        UUID uuid = new UUID(str.substring(iLastIndexOf + 1, iIndexOf), false);
        this.connUuid = uuid;
        java.util.UUID uuid2 = uuid.uuid;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter.isDiscovering()) {
            defaultAdapter.cancelDiscovery();
        }
        if (strSubstring.equals("localhost")) {
            this.nameServerSocket = defaultAdapter.listenUsingInsecureRfcommWithServiceRecord(strSubstring2, new UUID(4354L).uuid);
            new Thread(new RunnableC0459l1(this, 7, strSubstring2)).start();
            if (z4) {
                this.serverSocket = defaultAdapter.listenUsingRfcommWithServiceRecord(strSubstring2, uuid2);
            } else {
                this.serverSocket = defaultAdapter.listenUsingInsecureRfcommWithServiceRecord(strSubstring2, uuid2);
            }
            return this;
        }
        StringBuilder sb = new StringBuilder(strSubstring);
        for (int i3 = 2; i3 < sb.length(); i3 += 3) {
            sb.insert(i3, ':');
        }
        BluetoothDevice remoteDevice = defaultAdapter.getRemoteDevice(sb.toString());
        if (z4) {
            this.socket = remoteDevice.createRfcommSocketToServiceRecord(uuid2);
        } else {
            this.socket = remoteDevice.createInsecureRfcommSocketToServiceRecord(uuid2);
        }
        try {
            this.socket.connect();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new SPPConnectionImpl(this.socket, false);
    }
}
