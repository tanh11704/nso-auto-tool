package org.microemu.microedition.io;

public interface PushRegistryDelegate {
   void registerConnection(String var1, String var2, String var3);

   boolean unregisterConnection(String var1);

   String[] listConnections(boolean var1);

   String getMIDlet(String var1);

   String getFilter(String var1);

   long registerAlarm(String var1, long var2);
}
