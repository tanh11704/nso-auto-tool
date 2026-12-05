package org.microemu.app.util;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.WeakHashMap;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.log.Logger;

public class MIDletTimer extends Timer implements Runnable {
   private static Map b = new WeakHashMap();
   private String c;
   private MIDletContext d;
   List a;
   private boolean e;
   private MIDletThread f;

   public MIDletTimer() {
      StackTraceElement[] var1 = (new Throwable()).getStackTrace();
      this.c = var1[1].getClassName() + "." + var1[1].getMethodName();
      this.a = new ArrayList();
      this.e = false;
      this.f = new MIDletThread(this);
      this.f.start();
   }

   public void schedule(TimerTask var1, Date var2) {
      a(this);
      this.a(var1, var2.getTime(), -1L);
   }

   public void schedule(TimerTask var1, Date var2, long var3) {
      a(this);
      this.a(var1, var2.getTime(), var3);
   }

   public void schedule(TimerTask var1, long var2) {
      a(this);
      this.a(var1, System.currentTimeMillis() + var2, -1L);
   }

   public void schedule(TimerTask var1, long var2, long var4) {
      a(this);
      this.a(var1, System.currentTimeMillis() + var2, var4);
   }

   public void scheduleAtFixedRate(TimerTask var1, Date var2, long var3) {
      a(this);
      this.a(var1, var2.getTime(), var3);
   }

   public void scheduleAtFixedRate(TimerTask var1, long var2, long var4) {
      a(this);
      this.a(var1, System.currentTimeMillis() + var2, var4);
   }

   public void cancel() {
      Map var2;
      if (this.d != null && (var2 = (Map)b.get(this.d)) != null) {
         var2.remove(this);
      }

      this.e = true;
   }

   public void run() {
      while(!this.e) {
         MIDletTimerTask var1 = null;
         long var2 = Long.MAX_VALUE;
         synchronized(this.a) {
            Iterator var5 = this.a.iterator();

            while(var5.hasNext()) {
               MIDletTimerTask var6;
               if ((var6 = (MIDletTimerTask)var5.next()).b > System.currentTimeMillis()) {
                  if (var6.b < var2) {
                     var2 = var6.b;
                  }
               } else if (var1 == null) {
                  var1 = var6;
               } else if (var6.b < var1.b) {
                  if (var1.b < var2) {
                     var2 = var1.b;
                  }

                  var1 = var6;
               } else if (var6.b < var2) {
                  var2 = var6.b;
               }
            }

            if (var1 != null) {
               if (var1.c > 0L) {
                  var1.d = true;
               }

               this.a.remove(var1);
            }
         }

         if (var1 != null) {
            try {
               var1.run();
               synchronized(this.a) {
                  if (var1.c > 0L) {
                     var1.b = System.currentTimeMillis() + var1.c;
                     this.a.add(var1);
                     if (var1.b < var2) {
                        var2 = var1.b;
                     }
                  }
               }
            } catch (Throwable var10) {
               Logger.debug("MIDletTimerTask throws", var10);
            }
         }

         synchronized(this.a) {
            try {
               if (var2 == Long.MAX_VALUE) {
                  this.a.wait();
               } else {
                  long var12;
                  if ((var12 = var2 - System.currentTimeMillis()) > 0L) {
                     this.a.wait(var12);
                  }
               }
            } catch (InterruptedException var7) {
            }
         }
      }

   }

   private void a(TimerTask var1, long var2, long var4) {
      synchronized(this.a) {
         ((MIDletTimerTask)var1).a = this;
         ((MIDletTimerTask)var1).b = var2;
         ((MIDletTimerTask)var1).c = var4;
         this.a.add(var1);
         this.a.notify();
      }
   }

   private static void a(MIDletTimer var0) {
      if (var0.d == null) {
         var0.d = MIDletBridge.getMIDletContext();
      }

      if (var0.d == null) {
         Logger.error("Creating Timer with no MIDlet context", new Throwable());
      } else {
         Object var1;
         if ((var1 = (Map)b.get(var0.d)) == null) {
            var1 = new HashMap();
            b.put(var0.d, var1);
         }

         ((Map)var1).put(var0, var0.d);
      }
   }

   public static void contextDestroyed(MIDletContext var0) {
      if (var0 != null) {
         Map var1;
         if ((var1 = (Map)b.get(var0)) != null) {
            Iterator var3 = var1.keySet().iterator();

            while(var3.hasNext()) {
               Object var2;
               if ((var2 = var3.next()) != null) {
                  if (var2 instanceof MIDletTimer) {
                     MIDletTimer var4 = (MIDletTimer)var2;
                     Logger.warn("MIDlet timer created from [" + var4.c + "] still running");
                     var4.e = true;
                  } else {
                     Logger.debug("unrecognized Object [" + var2.getClass().getName() + "]");
                  }
               }
            }

            b.remove(var0);
         }

      }
   }
}
