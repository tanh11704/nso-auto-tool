package org.microemu.cldc.socket;

import java.net.InetAddress;
import java.net.ServerSocket;
import javax.microedition.io.StreamConnection;

public class ServerSocketConnection implements javax.microedition.io.ServerSocketConnection {
   private ServerSocket a;

   public ServerSocketConnection(int var1) {
      this.a = new ServerSocket(var1);
   }

   public String getLocalAddress() {
      return InetAddress.getLocalHost().getHostAddress();
   }

   public int getLocalPort() {
      return this.a.getLocalPort();
   }

   public StreamConnection acceptAndOpen() {
      return new SocketConnection(this.a.accept());
   }

   public void close() {
      this.a.close();
   }
}
