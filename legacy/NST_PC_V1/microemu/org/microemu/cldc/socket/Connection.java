package org.microemu.cldc.socket;

import java.io.IOException;
import org.microemu.cldc.ClosedConnection;

public class Connection implements ClosedConnection {
   public javax.microedition.io.Connection open(String var1) {
      try {
         if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
            throw new IOException("No network");
         } else {
            int var2 = var1.lastIndexOf(58);
            int var3 = Integer.parseInt(var1.substring(var2 + 1));
            String var4 = var1.substring(9, var2);
            return (javax.microedition.io.Connection)(var4.length() > 0 ? new SocketConnection(ProxySupport.connect(var4, var3)) : new ServerSocketConnection(var3));
         }
      } catch (IOException var5) {
         throw ProxySupport.sneaky(var5);
      }
   }

   public void close() {
   }
}
