package org.microemu.cldc.datagram;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import javax.microedition.io.Datagram;
import javax.microedition.io.DatagramConnection;
import javax.microedition.io.UDPDatagramConnection;
import org.microemu.microedition.io.ConnectionImplementation;

public class Connection implements DatagramConnection, UDPDatagramConnection, ConnectionImplementation {
   public static final String PROTOCOL = "datagram://";
   private DatagramSocket a;
   private String b;

   public void close() {
      this.a.close();
   }

   public int getMaximumLength() {
      return Math.min(this.a.getReceiveBufferSize(), this.a.getSendBufferSize());
   }

   public int getNominalLength() {
      return this.getMaximumLength();
   }

   public void send(Datagram var1) {
      DatagramImpl var2;
      this.a.send((var2 = (DatagramImpl)var1).a);
   }

   public void receive(Datagram var1) {
      DatagramImpl var2;
      this.a.receive((var2 = (DatagramImpl)var1).a);
   }

   public Datagram newDatagram(int var1) {
      return this.newDatagram(var1, this.b);
   }

   public Datagram newDatagram(int var1, String var2) {
      DatagramImpl var3;
      (var3 = new DatagramImpl(var1)).setAddress(var2);
      return var3;
   }

   public Datagram newDatagram(byte[] var1, int var2) {
      return this.newDatagram(var1, var2, this.b);
   }

   public Datagram newDatagram(byte[] var1, int var2, String var3) {
      DatagramImpl var4;
      (var4 = new DatagramImpl(var1, var2)).setAddress(var3);
      return var4;
   }

   public String getLocalAddress() {
      InetAddress var1;
      if (this.a.getInetAddress() == null) {
         var1 = InetAddress.getLocalHost();
      } else {
         var1 = this.a.getLocalAddress();
      }

      return var1.getHostAddress();
   }

   public int getLocalPort() {
      return this.a.getLocalPort();
   }

   public javax.microedition.io.Connection openConnection(String var1, int var2, boolean var3) {
      if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
         throw new IOException("No network");
      } else if (!var1.startsWith("datagram://")) {
         throw new IOException("Invalid Protocol " + var1);
      } else {
         this.b = var1.substring(11);
         if ((var2 = this.b.indexOf(58)) == -1) {
            throw new IOException("port missing");
         } else {
            int var4 = Integer.parseInt(this.b.substring(var2 + 1));
            if (var2 == 0) {
               this.a = new DatagramSocket(var4);
            } else {
               String var6 = this.b.substring(0, var2);
               this.a = new DatagramSocket();
               this.a.connect(InetAddress.getByName(var6), var4);
            }

            return this;
         }
      }
   }
}
