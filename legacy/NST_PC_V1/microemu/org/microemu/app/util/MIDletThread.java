package org.microemu.app.util;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.log.Logger;
import org.microemu.util.ThreadUtils;

public class MIDletThread extends Thread {
   public static int graceTerminationPeriod = 5000;
   private static boolean a = false;
   private static Map b = new WeakHashMap();
   private static int c;
   private String d;
   private static Class e;

   private static synchronized int a() {
      return c++;
   }

   public MIDletThread() {
      super("MIDletThread-" + a());
      a(this);
   }

   public MIDletThread(Runnable var1) {
      super(var1, "MIDletThread-" + a());
      a(this);
   }

   public MIDletThread(Runnable var1, String var2) {
      super(var1, "MIDletThread-" + var2);
      a(this);
   }

   public MIDletThread(String var1) {
      super("MIDletThread-" + var1);
      a(this);
   }

   private static void a(MIDletThread var0) {
      MIDletContext var1;
      if ((var1 = MIDletBridge.getMIDletContext()) == null) {
         Logger.error("Creating thread with no MIDlet context", new Throwable());
      } else {
         var0.d = ThreadUtils.getCallLocation((e == null ? (e = a("org.microemu.app.util.MIDletThread")) : e).getName());
         Object var2;
         if ((var2 = (Map)b.get(var1)) == null) {
            var2 = new WeakHashMap();
            b.put(var1, var2);
         }

         ((Map)var2).put(var0, var1);
      }
   }

   public void run() {
      try {
         super.run();
      } catch (Throwable var2) {
         Logger.debug("MIDletThread throws", var2);
      }
   }

   public static void contextDestroyed(MIDletContext var0) {
      if (var0 != null) {
         Map var1;
         if ((var1 = (Map)b.remove(var0)) != null && var1.size() != 0) {
            a = true;
            (new .bj("MIDletThreadsTerminator", var1)).start();
         }

         MIDletTimer.contextDestroyed(var0);
      }
   }

   public static boolean hasRunningThreads(MIDletContext var0) {
      return a;
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   public static void a(Map var0) {
      long var2 = System.currentTimeMillis() + (long)graceTerminationPeriod;
      Iterator var1 = var0.keySet().iterator();

      while(var1.hasNext()) {
         Object var4;
         if ((var4 = var1.next()) != null) {
            if (var4 instanceof MIDletThread) {
               MIDletThread var6;
               if ((var6 = (MIDletThread)var4).isAlive()) {
                  Logger.info("wait thread [" + var6.getName() + "] end");

                  while(var2 > System.currentTimeMillis() && var6.isAlive()) {
                     try {
                        var6.join(700L);
                     } catch (InterruptedException var5) {
                        break;
                     }
                  }

                  if (var6.isAlive()) {
                     Logger.warn("MIDlet thread [" + var6.getName() + "] still running" + ThreadUtils.getTreadStackTrace(var6));
                     if (var6.d != null) {
                        Logger.info("this thread [" + var6.getName() + "] was created from " + var6.d);
                     }

                     var6.interrupt();
                  }
               }
            } else {
               Logger.debug("unrecognized Object [" + var4.getClass().getName() + "]");
            }
         }
      }

      Logger.debug("all " + var0.size() + " thread(s) finished");
      a = false;
   }
}
