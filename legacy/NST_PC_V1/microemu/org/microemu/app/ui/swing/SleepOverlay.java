package org.microemu.app.ui.swing;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;
import javax.swing.JComponent;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;

public class SleepOverlay {
   private static final Font FONT = new Font("Tahoma", 1, 10);
   private static final Color COL_GOLD = new Color(255, 215, 0);
   private static final Color COL_RED = new Color(255, 110, 110);
   private static final Color COL_BG = new Color(0, 0, 0, 210);
   private static final int LINE_H = 14;
   private static volatile WeakReference targetRef;
   private static volatile Thread daemonThread;
   private static volatile ClassLoader midletCL;

   public static void register(JComponent var0) {
      targetRef = new WeakReference(var0);
      startDaemon();
   }

   public static void paint(Graphics var0, int var1, int var2) {
      if (isSleepingReflect()) {
         var0.setColor(COL_BG);
         var0.fillRect(0, 0, var1, var2);
         List var3 = buildLines();
         Graphics2D var4 = (Graphics2D)var0;
         var4.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var4.setFont(FONT);
         FontMetrics var5 = var4.getFontMetrics();
         int var6 = var3.size() * 14;
         int var7 = (var2 - var6) / 2;

         for(int var8 = 0; var8 < var3.size(); ++var8) {
            String[] var9 = (String[])var3.get(var8);
            if (var9 != null && var9.length != 0) {
               int var10 = 0;

               for(int var11 = 0; var11 < var9.length; ++var11) {
                  var10 += var5.stringWidth(var9[var11]);
               }

               int var14 = (var1 - var10) / 2;
               int var12 = var7 + var8 * 14 + 14;

               for(int var13 = 0; var13 < var9.length; ++var13) {
                  var4.setColor(var13 % 2 == 0 ? COL_GOLD : COL_RED);
                  var4.drawString(var9[var13], var14, var12);
                  var14 += var5.stringWidth(var9[var13]);
               }
            }
         }

      }
   }

   private static void startDaemon() {
      if (daemonThread == null || !daemonThread.isAlive()) {
         daemonThread = new Thread(new Runnable() {
            public void run() {
               while(true) {
                  try {
                     Thread.sleep(500L);
                  } catch (InterruptedException var3) {
                     return;
                  }

                  if (SleepOverlay.isSleepingReflect()) {
                     WeakReference var1 = SleepOverlay.targetRef;
                     if (var1 != null) {
                        JComponent var2 = (JComponent)var1.get();
                        if (var2 != null) {
                           var2.repaint();
                        }
                     }
                  }
               }
            }
         });
         daemonThread.setDaemon(true);
         daemonThread.setName("SleepOverlay-daemon");
         daemonThread.start();
      }
   }

   private static ClassLoader getCL() {
      ClassLoader var0 = getPreviousDisplayableCL();
      if (canUseBridge(var0)) {
         rememberCL(var0);
         return var0;
      } else {
         try {
            MIDlet var1 = MIDletBridge.getCurrentMIDlet();
            if (var1 != null) {
               var0 = var1.getClass().getClassLoader();
               if (canUseBridge(var0)) {
                  rememberCL(var0);
                  return var0;
               }
            }
         } catch (Throwable var2) {
         }

         var0 = getCurrentDisplayableCL();
         if (canUseBridge(var0)) {
            rememberCL(var0);
            return var0;
         } else {
            var0 = midletCL;
            if (canUseBridge(var0)) {
               return var0;
            } else {
               var0 = Thread.currentThread().getContextClassLoader();
               if (canUseBridge(var0)) {
                  rememberCL(var0);
                  return var0;
               } else {
                  var0 = SleepOverlay.class.getClassLoader();
                  if (canUseBridge(var0)) {
                     rememberCL(var0);
                     return var0;
                  } else {
                     return null;
                  }
               }
            }
         }
      }
   }

   private static ClassLoader getPreviousDisplayableCL() {
      try {
         Displayable var0 = getCurrentDisplayable();
         if (var0 == null) {
            return null;
         }

         for(Class var1 = var0.getClass(); var1 != null && var1 != Object.class; var1 = var1.getSuperclass()) {
            try {
               Field var2 = var1.getDeclaredField("a");
               var2.setAccessible(true);
               Object var3 = var2.get(var0);
               if (var3 != null) {
                  return var3.getClass().getClassLoader();
               }
               break;
            }
         }
      } catch (Throwable var5) {
      }

      return null;
   }

   private static ClassLoader getCurrentDisplayableCL() {
      try {
         Displayable var0 = getCurrentDisplayable();
         return var0 != null ? var0.getClass().getClassLoader() : null;
      } catch (Throwable var1) {
         return null;
      }
   }

   private static Displayable getCurrentDisplayable() {
      try {
         MIDletAccess var0 = MIDletBridge.getMIDletAccess();
         if (var0 == null) {
            return null;
         } else {
            DisplayAccess var1 = var0.getDisplayAccess();
            return var1 == null ? null : var1.getCurrent();
         }
      } catch (Throwable var2) {
         return null;
      }
   }

   private static boolean canUseBridge(ClassLoader var0) {
      if (var0 == null) {
         return false;
      } else {
         try {
            var0.loadClass("SleepOverlayBridge");
            return true;
         } catch (Throwable var2) {
            return false;
         }
      }
   }

   private static void rememberCL(ClassLoader var0) {
      if (var0 != null) {
         if (var0 != midletCL) {
            midletCL = var0;
         }

      }
   }

   private static boolean isSleepingReflect() {
      try {
         MIDletAccess var0 = MIDletBridge.getMIDletAccess();
         if (var0 == null) {
            return false;
         } else {
            DisplayAccess var1 = var0.getDisplayAccess();
            if (var1 == null) {
               return false;
            } else {
               Displayable var2 = var1.getCurrent();
               if (var2 == null) {
                  return false;
               } else {
                  String var3 = var2.getClass().getName();
                  return "a".equals(var3) || var3.startsWith("C0000");
               }
            }
         }
      } catch (Throwable var4) {
         return false;
      }
   }

   private static List buildLines() {
      ArrayList var0 = new ArrayList();

      try {
         List var1 = buildLinesFromBridge();
         if (var1 != null) {
            patchCpuLineFromMicro(var1);
            return var1;
         }

         if (bridgeOnlyMode()) {
            var0.add(new String[]{"NST - SLEEP"});
            return var0;
         }

         ClassLoader var2 = getCL();
         if (var2 == null) {
            var0.add(new String[]{"NST - SLEEP"});
            return var0;
         }

         Class var3 = var2.loadClass("Code");
         Class var4 = var2.loadClass("Char");
         Object var5 = var3.getField("mode").get((Object)null);
         if (var5 != null) {
            String var6 = null;

            try {
               var6 = var5.toString();
            } catch (Throwable var37) {
            }

            if (var6 == null || var6.isEmpty()) {
               var6 = var5.getClass().getSimpleName();
            }

            var0.add(new String[]{var6});
         }

         Object var41 = var4.getMethod("getMyChar").invoke((Object)null);
         if (var41 == null) {
            var0.add(new String[]{"NST - SLEEP"});
            return var0;
         }

         String var7 = (String)var4.getField("cName").get(var41);
         int var8 = var4.getField("cLevel").getInt(var41);
         long var9 = var4.getField("ae").getLong(var41);
         long var11 = var4.getField("cExpDown").getLong(var41);
         long var13 = var4.getField("yen").getLong(var41);
         long var15 = var4.getField("cEXP").getLong(var41);
         long[] var17 = null;

         try {
            var17 = (long[])var2.loadClass("GameScr").getField("exps").get((Object)null);
         } catch (Throwable var36) {
         }

         long var18 = var17 != null && var8 >= 0 && var8 < var17.length && var17[var8] > 0L ? var17[var8] : 1L;
         long var20 = var11 > 0L ? var11 : var9;
         float var22 = (float)(var20 * 10000L / var18) / 100.0F;
         var0.add(new String[]{"Nick: ", var7 + " Lv" + var8 + " (" + String.format("%.2f%%)", var22)});

         try {
            Class var23 = var2.loadClass("TileMap");
            String var24 = (String)var23.getField("mapName").get((Object)null);
            int var25 = var23.getField("zoneID").getInt((Object)null);
            if (var24 != null && !var24.isEmpty()) {
               var0.add(new String[]{"Map: ", var24 + " - ", "Khu ", String.valueOf(var25)});
            }
         } catch (Throwable var35) {
         }

         var0.add(new String[]{"Yên: ", fmt(var13)});
         var0.add(new String[0]);
         if (var5 != null) {
            try {
               Class var42;
               for(var42 = var5.getClass(); var42 != null && var42 != Object.class; var42 = var42.getSuperclass()) {
                  try {
                     var42.getField("time_start_auto");
                     break;
                  }
               }

               if (var42 != null && var42 != Object.class) {
                  long var43 = var42.getField("time_start_auto").getLong(var5);
                  long var26 = var42.getField("yen_before").getLong(var5);
                  long var28 = var42.getField("level_before").getLong(var5);
                  long var30 = (System.currentTimeMillis() - var43) / 1000L;
                  if (var30 > 30L) {
                     long var32 = (var13 - var26) * 3600L / var30;
                     float var34 = (float)((var15 - var28) * 3600L / var30 * 10000L / var18) / 100.0F;
                     var0.add(new String[]{"Yên/h: ", fmt(var32)});
                     var0.add(new String[]{"EXP/h: ", String.format("%.2f%%", var34)});
                     var0.add(new String[0]);
                  }
               }
            } catch (Throwable var39) {
            }
         }

         var0.add(new String[]{"RAM: ", String.format("%.1f%%", SystemMonitor.getRamUsagePercent())});
         var0.add(new String[]{"CPU: ", String.format("%.1f%%", SystemMonitor.getCpuUsage())});
      } catch (Throwable var40) {
         var0.add(new String[]{"NST - SLEEP"});
      }

      return var0;
   }

   private static void patchCpuLineFromMicro(List var0) {
      if (var0 != null) {
         String var1 = String.format("%.1f%%", SystemMonitor.getCpuUsage());

         for(int var2 = 0; var2 < var0.size(); ++var2) {
            Object var3 = var0.get(var2);
            if (var3 instanceof String[]) {
               String[] var4 = (String[])var3;
               if (var4.length > 0 && var4[0] != null && var4[0].startsWith("CPU:")) {
                  if (var4.length == 1) {
                     var0.set(var2, new String[]{"CPU: ", var1});
                  } else {
                     var4[1] = var1;
                  }

                  return;
               }
            }
         }

      }
   }

   private static String pkgPrefixFromCurrent() {
      try {
         MIDletAccess var0 = MIDletBridge.getMIDletAccess();
         if (var0 == null) {
            return "";
         } else {
            DisplayAccess var1 = var0.getDisplayAccess();
            if (var1 == null) {
               return "";
            } else {
               Displayable var2 = var1.getCurrent();
               if (var2 == null) {
                  return "";
               } else {
                  String var3 = var2.getClass().getName();
                  if ("a".equals(var3)) {
                     try {
                        Field var4 = var2.getClass().getDeclaredField("a");
                        var4.setAccessible(true);
                        Object var5 = var4.get(var2);
                        if (var5 != null) {
                           String var6 = var5.getClass().getName();
                           int var7 = var6.lastIndexOf(46);
                           return var7 > 0 ? var6.substring(0, var7) + "." : "";
                        }
                     } catch (Throwable var8) {
                     }
                  }

                  int var10 = var3.lastIndexOf(46);
                  return var10 > 0 ? var3.substring(0, var10) + "." : "";
               }
            }
         }
      } catch (Throwable var9) {
         return "";
      }
   }

   private static List buildLinesFromBridge() {
      try {
         ClassLoader var0 = getCL();
         if (var0 == null) {
            return null;
         } else {
            String var1 = pkgPrefixFromCurrent();

            Class var2;
            try {
               var2 = var0.loadClass(var1 + "SleepOverlayBridge");
            } catch (ClassNotFoundException var8) {
               var2 = var0.loadClass("SleepOverlayBridge");
            }

            Method var3 = var2.getMethod("buildLines");
            Object var4 = var3.invoke((Object)null);
            if (!(var4 instanceof String[][])) {
               return null;
            } else {
               String[][] var5 = (String[][])var4;
               if (var5 != null && var5.length != 0) {
                  ArrayList var6 = new ArrayList(var5.length);

                  for(int var7 = 0; var7 < var5.length; ++var7) {
                     var6.add(var5[var7] != null ? var5[var7] : new String[0]);
                  }

                  return var6;
               } else {
                  return null;
               }
            }
         }
      } catch (Throwable var9) {
         return null;
      }
   }

   private static boolean bridgeOnlyMode() {
      return true;
   }

   private static String fmt(long var0) {
      boolean var2 = var0 < 0L;
      String var3 = Long.toString(var2 ? -var0 : var0);
      StringBuilder var4 = new StringBuilder();
      int var5 = var3.length() % 3;
      if (var5 > 0) {
         var4.append(var3, 0, var5);
      }

      for(int var6 = var5; var6 < var3.length(); var6 += 3) {
         if (var4.length() > 0) {
            var4.append('.');
         }

         var4.append(var3, var6, var6 + 3);
      }

      return var2 ? "-" + var4 : var4.toString();
   }
}
