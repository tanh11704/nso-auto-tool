package org.microemu.cldc.btspp;

import android.bluetooth.BluetoothSocket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.StreamConnection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SPPConnectionImpl implements StreamConnection {
    private BTInputStream btin = null;
    private BTOutputStream btout = null;
    private boolean skipAfterWrite;
    public BluetoothSocket socket;

    public static class BTInputStream extends InputStream {
        private InputStream is;

        public BTInputStream(InputStream inputStream) {
            this.is = inputStream;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.is.available();
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.is.mark(i);
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return this.is.markSupported();
        }

        @Override // java.io.InputStream
        public int read() {
            return this.is.read();
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            this.is.reset();
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            return this.is.skip(j);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) {
            return this.is.read(bArr);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return this.is.read(bArr, i, i2);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public SPPConnectionImpl(BluetoothSocket bluetoothSocket, boolean z) {
        this.socket = bluetoothSocket;
        this.skipAfterWrite = z;
    }

    @Override // javax.microedition.io.Connection
    public void close() throws IOException {
        BluetoothSocket bluetoothSocket = this.socket;
        if (bluetoothSocket != null) {
            bluetoothSocket.close();
        }
    }

    @Override // javax.microedition.io.InputConnection
    public DataInputStream openDataInputStream() throws IOException {
        if (this.socket != null) {
            return new DataInputStream(openInputStream());
        }
        throw new IOException("socket is null");
    }

    @Override // javax.microedition.io.OutputConnection
    public DataOutputStream openDataOutputStream() throws IOException {
        if (this.socket != null) {
            return new DataOutputStream(openOutputStream());
        }
        throw new IOException("socket is null");
    }

    @Override // javax.microedition.io.InputConnection
    public InputStream openInputStream() throws IOException {
        BTInputStream bTInputStream = this.btin;
        if (bTInputStream != null) {
            return bTInputStream;
        }
        if (this.socket == null) {
            throw new IOException("socket is null");
        }
        BTInputStream bTInputStream2 = new BTInputStream(this.socket.getInputStream());
        this.btin = bTInputStream2;
        return bTInputStream2;
    }

    @Override // javax.microedition.io.OutputConnection
    public OutputStream openOutputStream() throws IOException {
        BTOutputStream bTOutputStream = this.btout;
        if (bTOutputStream != null) {
            return bTOutputStream;
        }
        if (this.socket == null) {
            throw new IOException("socket is null");
        }
        BTOutputStream bTOutputStream2 = new BTOutputStream(this.socket.getOutputStream(), this.skipAfterWrite ? this.socket.getInputStream() : null);
        this.btout = bTOutputStream2;
        return bTOutputStream2;
    }

    public static class BTOutputStream extends OutputStream {
        public InputStream is;
        private OutputStream os;

        public BTOutputStream(OutputStream outputStream, InputStream inputStream) {
            this.os = outputStream;
            this.is = inputStream;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.os.flush();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.os.flush();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.os.write(bArr);
            InputStream inputStream = this.is;
            if (inputStream != null) {
                inputStream.skip(bArr.length);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.os.write(bArr, i, i2);
            InputStream inputStream = this.is;
            if (inputStream != null) {
                inputStream.skip(i2);
            }
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.os.write(i);
            InputStream inputStream = this.is;
            if (inputStream != null) {
                inputStream.skip(1L);
            }
        }
    }
}
