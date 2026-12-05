package org.microemu.app;

import com.sun.jna.Callback;
import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.win32.W32APIOptions;
import java.awt.Component;
import java.awt.Window;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.SwingUtilities;

public final class MerKeyHook {
   private static final int MER_MAGIC = 1296388683;
   private static final int WM_COPYDATA = 74;
   private static final int GWLP_WNDPROC = -4;
   private static final int ACT_DOWN = 0;
   private static final int ACT_UP = 1;
   private static final int ACT_PRESS = 2;
   private static final int ACT_SLEEP = 3;
   private static final int ACT_WAKE = 4;
   private static volatile boolean installed = false;
   private static Component target;
   private static Pointer oldWndProc;
   private static WndProcCallback callback;

   public static synchronized void installFromComponent(final Component var0) {
      if (!installed && var0 != null) {
         target = var0;
         Thread var1 = new Thread(new Runnable() {
            public void run() {
               for(int var1 = 0; var1 < 100 && !MerKeyHook.installed; ++var1) {
                  try {
                     Window var2 = SwingUtilities.getWindowAncestor(var0);
                     if (var2 != null && var2.isDisplayable()) {
                        MerKeyHook.doInstall(var2, var0);
                        if (MerKeyHook.installed) {
                           return;
                        }
                     }

                     Thread.sleep(200L);
                  } catch (Throwable var5) {
                     try {
                        Thread.sleep(200L);
                     } catch (Throwable var4) {
                     }
                  }
               }

            }
         }, "MerKeyHook-install");
         var1.setDaemon(true);
         var1.start();
      }
   }

   private static synchronized void doInstall(Window var0, Component var1) {
      if (!installed) {
         try {
            target = var1;
            Pointer var2 = Native.getWindowPointer(var0);
            if (var2 == null) {
               return;
            }

            callback = new WndProcCallback() {
               public long callback(Pointer var1, int var2, Pointer var3, Pointer var4) {
                  if (var2 == 74 && var4 != null) {
                     try {
                        int var5 = (int)var4.getLong(0L);
                        if (var5 == 1296388683) {
                           int var6 = var4.getInt(8L);
                           Pointer var7 = var4.getPointer(16L);
                           if (var7 != null && var6 >= 4) {
                              int var8 = var7.getInt(0L);
                              if (var8 == 3) {
                                 MerKeyHook.sleepNow();
                              } else if (var8 == 4) {
                                 MerKeyHook.wakeNow();
                              } else if (var6 >= 8) {
                                 int var9 = var7.getInt(4L);
                                 MerKeyHook.handleKey(var8, var9);
                              }
                           }

                           return 1L;
                        }
                     } catch (Throwable var10) {
                     }
                  }

                  return MerKeyHook.User32.INSTANCE.CallWindowProc(MerKeyHook.oldWndProc, var1, var2, var3, var4);
               }
            };
            oldWndProc = MerKeyHook.User32.INSTANCE.SetWindowLongPtr(var2, -4, callback);
            installed = oldWndProc != null;
         } catch (Throwable var3) {
            installed = false;
         }

      }
   }

   private static void handleKey(final int var0, final int var1) {
      final Component var2 = target;
      if (var2 != null) {
         SwingUtilities.invokeLater(new Runnable() {
            public void run() {
               try {
                  int var1x = MerKeyHook.vkToAwt(var1);
                  char var2x = MerKeyHook.awtCharFor(var1);
                  if (var0 == 0 || var0 == 2) {
                     MerKeyHook.fire(var2, 401, var1x, var2x);
                  }

                  if (var0 == 1 || var0 == 2) {
                     MerKeyHook.fire(var2, 402, var1x, var2x);
                  }
               } catch (Throwable var3) {
               }

            }
         });
      }
   }

   private static void sleepNow() {
      SwingUtilities.invokeLater(new Runnable() {
         public void run() {
            try {
               Object var1 = MerKeyHook.getCurrentDisplayable();
               if (var1 == null) {
                  return;
               }

               if (MerKeyHook.isSleepScreen(var1)) {
                  return;
               }

               ClassLoader var2 = MerKeyHook.class.getClassLoader();
               Class var3 = var2.loadClass("javax.microedition.lcdui.Displayable");
               Object var4 = var2.loadClass("a").getConstructor(var3).newInstance(var1);
               var4.getClass().getMethod("a").invoke(var4);
            } catch (Throwable var5) {
            }

         }
      });
   }

   private static void wakeNow() {
      SwingUtilities.invokeLater(new Runnable() {
         public void run() {
            try {
               Object var1 = MerKeyHook.getCurrentDisplayable();
               if (var1 == null || !MerKeyHook.isSleepScreen(var1)) {
                  return;
               }

               var1.getClass().getMethod("keyPressed", Integer.TYPE).invoke(var1, 0);
            } catch (Throwable var2) {
            }

         }
      });
   }

   private static Object getCurrentDisplayable() {
      try {
         ClassLoader var0 = MerKeyHook.class.getClassLoader();
         Object var1 = var0.loadClass("org.microemu.MIDletBridge").getMethod("getMIDletAccess").invoke((Object)null);
         if (var1 == null) {
            return null;
         } else {
            Object var2 = var1.getClass().getMethod("getDisplayAccess").invoke(var1);
            return var2 == null ? null : var2.getClass().getMethod("getCurrent").invoke(var2);
         }
      } catch (Throwable var3) {
         return null;
      }
   }

   private static boolean isSleepScreen(Object var0) {
      if (var0 == null) {
         return false;
      } else {
         String var1 = var0.getClass().getName();
         return "a".equals(var1) || var1.endsWith(".a") || var1.startsWith("C0000") || var1.startsWith("defpackage.C0000");
      }
   }

   private static void fire(Component var0, int var1, int var2, char var3) {
      long var4 = System.currentTimeMillis();
      KeyEvent var6 = new KeyEvent(var0, var1, var4, 0, var2, var3);
      if (var0 instanceof KeyListener) {
         KeyListener var7 = (KeyListener)var0;
         if (var1 == 401) {
            var7.keyPressed(var6);
         } else if (var1 == 402) {
            var7.keyReleased(var6);
         }
      } else {
         var0.dispatchEvent(var6);
      }

   }

   private static int vkToAwt(int var0) {
      switch (var0) {
         case 13:
            return 10;
         case 37:
            return 37;
         case 38:
            return 38;
         case 39:
            return 39;
         case 40:
            return 40;
         case 112:
            return 112;
         case 113:
            return 113;
         default:
            if (var0 >= 48 && var0 <= 57) {
               return var0;
            } else {
               return var0 >= 65 && var0 <= 90 ? var0 : var0;
            }
      }
   }

   private static char awtCharFor(int var0) {
      if (var0 >= 48 && var0 <= 57) {
         return (char)var0;
      } else if (var0 >= 65 && var0 <= 90) {
         return (char)(var0 + 32);
      } else if (var0 == 32) {
         return ' ';
      } else {
         return (char)(var0 == 8 ? '\b' : '\uffff');
      }
   }

   public interface User32 extends Library {
      User32 INSTANCE = (User32)Native.load("user32", User32.class, W32APIOptions.DEFAULT_OPTIONS);

      Pointer SetWindowLongPtr(Pointer var1, int var2, Callback var3);

      long CallWindowProc(Pointer var1, Pointer var2, int var3, Pointer var4, Pointer var5);

      long DefWindowProc(Pointer var1, int var2, Pointer var3, Pointer var4);
   }

   public interface WndProcCallback extends Callback {
      long callback(Pointer var1, int var2, Pointer var3, Pointer var4);
   }
}
