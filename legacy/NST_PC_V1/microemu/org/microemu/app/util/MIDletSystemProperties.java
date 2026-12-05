package org.microemu.app.util;

import java.security.AccessControlContext;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import org.microemu.device.Device;
import org.microemu.log.Logger;

public class MIDletSystemProperties {
   public static boolean applyToJavaSystemProperties = true;
   private static final Map a = new HashMap();
   private static final Map b = new HashMap();
   private static Map c;
   private static List d;
   private static boolean e = true;
   private static boolean f = false;
   private static AccessControlContext g;

   private static void a() {
      if (!f) {
         f = true;
         setProperty("microedition.platform", "NST");
         setProperty("microedition.encoding", getSystemProperty("file.encoding"));
      }
   }

   public static void initContext() {
      g = AccessController.getContext();
   }

   public static String getProperty(String var0) {
      a();
      if (a.containsKey(var0)) {
         return (String)a.get(var0);
      } else {
         String var10000 = var0.equals("microedition.locale") ? Locale.getDefault().getLanguage() : null;
         String var1 = var10000;
         if (var10000 != null) {
            return var1;
         } else {
            try {
               return getSystemProperty(var0);
            } catch (SecurityException var2) {
               return null;
            }
         }
      }
   }

   public static String getSystemProperty(String var0) {
      try {
         return g != null ? a(var0) : System.getProperty(var0);
      } catch (SecurityException var1) {
         return null;
      }
   }

   private static String a(String var0) {
      try {
         return (String)AccessController.doPrivileged(new .bi(var0), g);
      } catch (Throwable var1) {
         return null;
      }
   }

   public static Set getPropertiesSet() {
      a();
      return a.entrySet();
   }

   public static String setProperty(String var0, String var1) {
      a();
      if (applyToJavaSystemProperties) {
         try {
            if (var1 == null) {
               System.getProperties().remove(var0);
            } else {
               System.setProperty(var0, var1);
            }
         } catch (SecurityException var3) {
            if (e) {
               e = false;
               Logger.error("Cannot update Java System.Properties", (Throwable)var3);
               Logger.debug("Continue ME2 operations with no updates to system Properties");
            }
         }
      }

      return (String)a.put(var0, var1);
   }

   public static String clearProperty(String var0) {
      if (applyToJavaSystemProperties) {
         try {
            System.getProperties().remove(var0);
         } catch (SecurityException var2) {
            if (e) {
               e = false;
               Logger.error("Cannot update Java System.Properties", (Throwable)var2);
            }
         }
      }

      return (String)a.remove(var0);
   }

   public static void setProperties(Map var0) {
      a();
      Iterator var2 = var0.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var1;
         setProperty((String)(var1 = (Map.Entry)var2.next()).getKey(), (String)var1.getValue());
      }

   }

   public static int getPermission(String var0) {
      Integer var1;
      return (var1 = (Integer)b.get(var0)) == null ? -1 : var1;
   }

   public static void setPermission(String var0, int var1) {
      b.put(var0, var1);
   }

   public static void setDevice(Device var0) {
      a();
      if (d != null) {
         Iterator var1 = d.iterator();

         while(var1.hasNext()) {
            clearProperty((String)var1.next());
         }
      }

      if (c != null) {
         Iterator var4 = c.entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var2;
            setProperty((String)(var2 = (Map.Entry)var4.next()).getKey(), (String)var2.getValue());
         }
      }

      d = new Vector();
      c = new HashMap();

      Map.Entry var6;
      for(Iterator var5 = var0.getSystemProperties().entrySet().iterator(); var5.hasNext(); setProperty(var3, (String)var6.getValue())) {
         var3 = (String)(var6 = (Map.Entry)var5.next()).getKey();
         if (a.containsKey(var3)) {
            c.put(var3, a.get(var3));
         } else {
            d.add(var3);
         }
      }

   }
}
