package org.microemu.cldc.datagram;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import javax.microedition.io.Datagram;

public class DatagramImpl implements Datagram {
   DatagramPacket a;
   private .bo b;
   private DataOutputStream c;
   private DataInputStream d;

   DatagramImpl(int var1) {
      if (var1 <= 0) {
         throw new IllegalArgumentException("Invalid size: " + var1);
      } else {
         this.a = new DatagramPacket(new byte[var1], var1);
         this.a();
      }
   }

   DatagramImpl(byte[] var1, int var2) {
      this.a = new DatagramPacket(var1, var2);
      this.a();
   }

   private void a() {
      this.b = new .bo(this);
      this.c = new DataOutputStream(this.b);
      this.d = new DataInputStream(new ByteArrayInputStream(this.a.getData()));
   }

   public String getAddress() {
      return this.a.getAddress().getCanonicalHostName() + ":" + this.a.getPort();
   }

   public byte[] getData() {
      return this.a.getData();
   }

   public int getLength() {
      return this.a.getLength();
   }

   public int getOffset() {
      return this.a.getOffset();
   }

   public void reset() {
      try {
         .bo var1;
         (var1 = this.b).b = var1.a;
         this.d.reset();
      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   public void setAddress(String var1) {
      if (var1 == null) {
         throw new NullPointerException("address cannot be null");
      } else {
         int var2;
         if ((var2 = var1.indexOf(58)) == -1) {
            throw new IllegalArgumentException("Missing port in address: " + var1);
         } else {
            String var3 = var1.substring(0, var2);
            var1 = var1.substring(var2 + 1);
            this.a.setAddress(InetAddress.getByName(var3));
            this.a.setPort(Integer.parseInt(var1));
         }
      }
   }

   public void setAddress(Datagram var1) {
      DatagramImpl var2;
      this.a.setAddress((var2 = (DatagramImpl)var1).a.getAddress());
      this.a.setPort((var2 = (DatagramImpl)var1).a.getPort());
   }

   public void setData(byte[] var1, int var2, int var3) {
      this.a.setData(var1, var2, var3);
   }

   public void setLength(int var1) {
      this.a.setLength(var1);
   }

   public boolean readBoolean() {
      return this.d.readBoolean();
   }

   public byte readByte() {
      return this.d.readByte();
   }

   public char readChar() {
      return this.d.readChar();
   }

   public double readDouble() {
      return this.d.readDouble();
   }

   public float readFloat() {
      return this.d.readFloat();
   }

   public void readFully(byte[] var1) {
      this.d.readFully(var1);
   }

   public void readFully(byte[] var1, int var2, int var3) {
      this.d.read(var1, var2, var3);
   }

   public int readInt() {
      return this.d.readInt();
   }

   public String readLine() {
      return this.d.readLine();
   }

   public long readLong() {
      return this.d.readLong();
   }

   public short readShort() {
      return this.d.readShort();
   }

   public String readUTF() {
      return this.d.readUTF();
   }

   public int readUnsignedByte() {
      return this.d.readUnsignedByte();
   }

   public int readUnsignedShort() {
      return this.d.readUnsignedShort();
   }

   public int skipBytes(int var1) {
      return this.d.skipBytes(var1);
   }

   public void write(int var1) {
      this.c.write(var1);
   }

   public void write(byte[] var1) {
      this.c.write(var1);
   }

   public void write(byte[] var1, int var2, int var3) {
      this.c.write(var1, var2, var3);
   }

   public void writeBoolean(boolean var1) {
      this.c.writeBoolean(var1);
   }

   public void writeByte(int var1) {
      this.c.writeByte(var1);
   }

   public void writeBytes(String var1) {
      this.c.writeBytes(var1);
   }

   public void writeChar(int var1) {
      this.c.writeChar(var1);
   }

   public void writeChars(String var1) {
      this.c.writeChars(var1);
   }

   public void writeDouble(double var1) {
      this.c.writeDouble(var1);
   }

   public void writeFloat(float var1) {
      this.c.writeFloat(var1);
   }

   public void writeInt(int var1) {
      this.c.writeInt(var1);
   }

   public void writeLong(long var1) {
      this.c.writeLong(var1);
   }

   public void writeShort(int var1) {
      this.c.writeShort(var1);
   }

   public void writeUTF(String var1) {
      this.c.writeUTF(var1);
   }

   public static DatagramPacket a(DatagramImpl var0) {
      return var0.a;
   }
}
