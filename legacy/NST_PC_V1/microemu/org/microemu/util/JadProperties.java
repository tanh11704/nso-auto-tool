package org.microemu.util;

import java.util.Iterator;
import java.util.Vector;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

public class JadProperties extends Manifest {
   private static String a = "MIDlet-";
   private Vector b = null;
   private String c = null;

   public void clear() {
      super.clear();
      this.b = null;
      this.c = null;
   }

   public String getSuiteName() {
      return this.getProperty("MIDlet-Name");
   }

   public String getVersion() {
      return this.getProperty("MIDlet-Version");
   }

   public String getVendor() {
      return this.getProperty("MIDlet-Vendor");
   }

   public String getProfile() {
      return this.getProperty("MicroEdition-Profile");
   }

   public String getConfiguration() {
      return this.getProperty("MicroEdition-Configuration");
   }

   public String getJarURL() {
      return this.c != null ? this.c : this.getProperty("MIDlet-Jar-URL");
   }

   public void setCorrectedJarURL(String var1) {
      this.c = var1;
   }

   public int getJarSize() {
      return Integer.parseInt(this.getProperty("MIDlet-Jar-Size"));
   }

   public Vector getMidletEntries() {
      if (this.b == null) {
         this.b = new Vector();
         Iterator var4 = super.getMainAttributes().keySet().iterator();

         while(var4.hasNext()) {
            Attributes.Name var1;
            if ((var1 = (Attributes.Name)var4.next()).toString().startsWith(a)) {
               try {
                  Integer.parseInt(var1.toString().substring(a.length()));
                  String var5;
                  int var3 = (var5 = this.getProperty(var1.toString())).indexOf(44);
                  String var7 = var5.substring(0, var3).trim();
                  String var2 = var5.substring(var3 + 1, var5.indexOf(44, var3 + 1)).trim();
                  String var8 = var5.substring(var5.indexOf(44, var3 + 1) + 1).trim();
                  this.b.addElement(new JadMidletEntry(var7, var2, var8));
               } catch (NumberFormatException var6) {
               }
            }
         }
      }

      return this.b;
   }

   public String getProperty(String var1, String var2) {
      Attributes var3 = super.getMainAttributes();
      String var4 = null;

      try {
         var4 = var3.getValue(var1);
      } catch (IllegalArgumentException var5) {
      }

      return var4 != null ? var4.trim() : var2;
   }

   public String getProperty(String var1) {
      return this.getProperty(var1, (String)null);
   }
}
