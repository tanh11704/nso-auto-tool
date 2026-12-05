package org.microemu.microedition.io;

import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.microedition.Implementation;

public class PushRegistryImpl implements Implementation, PushRegistryDelegate {
   public String getFilter(String var1) {
      return null;
   }

   public String getMIDlet(String var1) {
      return null;
   }

   public String[] listConnections(boolean var1) {
      return new String[0];
   }

   public long registerAlarm(String var1, long var2) {
      throw new ConnectionNotFoundException();
   }

   public void registerConnection(String var1, String var2, String var3) {
   }

   public boolean unregisterConnection(String var1) {
      return false;
   }
}
