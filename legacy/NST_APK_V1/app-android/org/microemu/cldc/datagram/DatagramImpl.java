package org.microemu.cldc.datagram;

import defpackage.Yt;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.nio.BufferOverflowException;
import javax.microedition.io.Datagram;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DatagramImpl implements Datagram {
    private DataInputStream dis;
    private DataOutputStream dos;
    private BufferOutputStream os;
    private DatagramPacket packet;

    public class BufferOutputStream extends OutputStream {
        private int offset;
        private int originalOffset;

        public BufferOutputStream() {
            int offset = DatagramImpl.this.packet.getOffset();
            this.originalOffset = offset;
            this.offset = offset;
        }

        public void reset() {
            this.offset = this.originalOffset;
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            byte[] data = DatagramImpl.this.packet.getData();
            int i2 = this.offset;
            if (i2 > data.length - 1) {
                throw new BufferOverflowException();
            }
            this.offset = i2 + 1;
            data[i2] = (byte) i;
        }
    }

    public DatagramImpl(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(Yt.c(i, "Invalid size: "));
        }
        this.packet = new DatagramPacket(new byte[i], i);
        initialiseInOut();
    }

    private void initialiseInOut() {
        this.os = new BufferOutputStream();
        this.dos = new DataOutputStream(this.os);
        this.dis = new DataInputStream(new ByteArrayInputStream(this.packet.getData()));
    }

    @Override // javax.microedition.io.Datagram
    public String getAddress() {
        return Connection.PROTOCOL + this.packet.getAddress().getCanonicalHostName() + ":" + this.packet.getPort();
    }

    @Override // javax.microedition.io.Datagram
    public byte[] getData() {
        return this.packet.getData();
    }

    public DatagramPacket getDatagramPacket() {
        return this.packet;
    }

    @Override // javax.microedition.io.Datagram
    public int getLength() {
        return this.packet.getLength();
    }

    @Override // javax.microedition.io.Datagram
    public int getOffset() {
        return this.packet.getOffset();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        return this.dis.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() {
        return this.dis.readByte();
    }

    @Override // java.io.DataInput
    public char readChar() {
        return this.dis.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return this.dis.readDouble();
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return this.dis.readFloat();
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.dis.readFully(bArr);
    }

    @Override // java.io.DataInput
    public int readInt() {
        return this.dis.readInt();
    }

    @Override // java.io.DataInput
    public String readLine() {
        return this.dis.readLine();
    }

    @Override // java.io.DataInput
    public long readLong() {
        return this.dis.readLong();
    }

    @Override // java.io.DataInput
    public short readShort() {
        return this.dis.readShort();
    }

    @Override // java.io.DataInput
    public String readUTF() {
        return this.dis.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        return this.dis.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() {
        return this.dis.readUnsignedShort();
    }

    @Override // javax.microedition.io.Datagram
    public void reset() {
        try {
            this.os.reset();
            this.dis.reset();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // javax.microedition.io.Datagram
    public void setAddress(String str) {
        if (str == null) {
            throw new NullPointerException("address cannot be null");
        }
        if (!str.startsWith(Connection.PROTOCOL)) {
            throw new IllegalArgumentException("Invalid Protocol ".concat(str));
        }
        String strSubstring = str.substring(11);
        int iIndexOf = strSubstring.indexOf(58);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Missing port in address: ".concat(str));
        }
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        String strSubstring3 = strSubstring.substring(iIndexOf + 1);
        this.packet.setAddress(InetAddress.getByName(strSubstring2));
        this.packet.setPort(Integer.parseInt(strSubstring3));
    }

    @Override // javax.microedition.io.Datagram
    public void setData(byte[] bArr, int i, int i2) {
        this.packet.setData(bArr, i, i2);
    }

    @Override // javax.microedition.io.Datagram
    public void setLength(int i) {
        this.packet.setLength(i);
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) {
        return this.dis.skipBytes(i);
    }

    @Override // java.io.DataOutput
    public void write(int i) throws IOException {
        this.dos.write(i);
    }

    @Override // java.io.DataOutput
    public void writeBoolean(boolean z) throws IOException {
        this.dos.writeBoolean(z);
    }

    @Override // java.io.DataOutput
    public void writeByte(int i) throws IOException {
        this.dos.writeByte(i);
    }

    @Override // java.io.DataOutput
    public void writeBytes(String str) throws IOException {
        this.dos.writeBytes(str);
    }

    @Override // java.io.DataOutput
    public void writeChar(int i) throws IOException {
        this.dos.writeChar(i);
    }

    @Override // java.io.DataOutput
    public void writeChars(String str) throws IOException {
        this.dos.writeChars(str);
    }

    @Override // java.io.DataOutput
    public void writeDouble(double d) throws IOException {
        this.dos.writeDouble(d);
    }

    @Override // java.io.DataOutput
    public void writeFloat(float f) throws IOException {
        this.dos.writeFloat(f);
    }

    @Override // java.io.DataOutput
    public void writeInt(int i) throws IOException {
        this.dos.writeInt(i);
    }

    @Override // java.io.DataOutput
    public void writeLong(long j) throws IOException {
        this.dos.writeLong(j);
    }

    @Override // java.io.DataOutput
    public void writeShort(int i) throws IOException {
        this.dos.writeShort(i);
    }

    @Override // java.io.DataOutput
    public void writeUTF(String str) throws IOException {
        this.dos.writeUTF(str);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.dis.read(bArr, i, i2);
    }

    @Override // java.io.DataOutput
    public void write(byte[] bArr) throws IOException {
        this.dos.write(bArr);
    }

    @Override // java.io.DataOutput
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.dos.write(bArr, i, i2);
    }

    public DatagramImpl(byte[] bArr, int i) {
        this.packet = new DatagramPacket(bArr, i);
        initialiseInOut();
    }

    @Override // javax.microedition.io.Datagram
    public void setAddress(Datagram datagram) {
        DatagramImpl datagramImpl = (DatagramImpl) datagram;
        this.packet.setAddress(datagramImpl.getDatagramPacket().getAddress());
        this.packet.setPort(datagramImpl.getDatagramPacket().getPort());
    }
}
