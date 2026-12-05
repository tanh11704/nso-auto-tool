package org.microemu;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.media.Player;
import javax.microedition.midlet.MIDlet;
import org.microemu.app.launcher.Launcher;

public class MIDletBridge {
   private static ThreadLocal a = new ThreadLocal();
   private static Map b = new WeakHashMap();
   private static MicroEmulator c = null;
   private static MIDlet d = null;
   private static Map e = new WeakHashMap();
   private static ArrayList f = new ArrayList();

   public static void setMicroEmulator(MicroEmulator var0) {
      c = var0;
   }

   public static MicroEmulator getMicroEmulator() {
      return c;
   }

   public static void setThreadMIDletContext(MIDletContext var0) {
      a.set(var0);
   }

   public static void registerMIDletAccess(MIDletAccess var0) {
      MIDletContext var1;
      if ((var1 = (MIDletContext)a.get()) == null) {
         setThreadMIDletContext(var1 = new MIDletContext());
      }

      var1.setMIDletAccess(var0);
      registerMIDletContext(var1);
   }

   public static void registerMIDletContext(MIDletContext var0) {
      b.put(var0.getMIDlet(), var0);
   }

   public static MIDletContext getMIDletContext(MIDlet var0) {
      return (MIDletContext)b.get(var0);
   }

   public static MIDletContext getMIDletContext() {
      MIDletContext var0;
      return (var0 = (MIDletContext)a.get()) != null ? var0 : getMIDletContext(d);
   }

   public static void setCurrentMIDlet(MIDlet var0) {
      d = var0;
   }

   public static MIDlet getCurrentMIDlet() {
      MIDletContext var0;
      return (var0 = getMIDletContext()) == null ? null : var0.getMIDlet();
   }

   public static MIDletAccess getMIDletAccess() {
      MIDletContext var0;
      return (var0 = getMIDletContext()) == null ? null : var0.getMIDletAccess();
   }

   public static MIDletAccess getMIDletAccess(MIDlet var0) {
      return getMIDletContext(var0).getMIDletAccess();
   }

   public static RecordStoreManager getRecordStoreManager() {
      return c.getRecordStoreManager();
   }

   public static String getAppProperty(String var0) {
      return c.getAppProperty(var0);
   }

   public static InputStream getResourceAsStream(Class var0, String var1) {
      return c.getResourceAsStream(var1);
   }

   public static void notifyDestroyed() {
      MIDletContext var0 = getMIDletContext();
      c.notifyDestroyed(var0);
      destroyMIDletContext(var0);
   }

   public static void destroyMIDletContext(MIDletContext var0) {
      if (var0 != null) {
         c.destroyMIDletContext(var0);

         for(int var1 = f.size() - 1; var1 >= 0; --var1) {
            ((Player)f.get(var1)).close();
         }

         f.clear();
         if (b.containsValue(var0)) {
            Iterator var3 = b.entrySet().iterator();

            while(var3.hasNext()) {
               Map.Entry var2;
               if ((var2 = (Map.Entry)var3.next()).getValue() == var0) {
                  b.remove(var2.getKey());
                  return;
               }
            }
         }

      }
   }

   public static int checkPermission(String var0) {
      return c.checkPermission(var0);
   }

   public static boolean platformRequest(String var0) {
      return c.platformRequest(var0);
   }

   public static void clear() {
      d = null;
      Iterator var0 = b.entrySet().iterator();

      while(var0.hasNext()) {
         Map.Entry var1;
         if (((MIDletContext)(var1 = (Map.Entry)var0.next()).getValue()).getMIDlet() instanceof Launcher) {
            b.clear();
            b.put(var1.getKey(), var1.getValue());
            return;
         }
      }

      b.clear();
   }

   public static GameCanvasKeyAccess getGameCanvasKeyAccess(GameCanvas var0) {
      return (GameCanvasKeyAccess)e.get(var0);
   }

   public static void registerGameCanvasKeyAccess(GameCanvas var0, GameCanvasKeyAccess var1) {
      e.put(var0, var1);
   }

   public static void addMediaPlayer(Player var0) {
      f.add(var0);
   }

   public static void removeMediaPlayer(Player var0) {
      f.remove(var0);
   }
}
