package org.microemu.device.j2se;

import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;
import org.microemu.device.impl.Font;
import org.microemu.device.impl.FontManagerImpl;

public class J2SEFontManager implements FontManagerImpl {
   private static String a = "SansSerif";
   private static String b = "Monospaced";
   private static String c = "SansSerif";
   private static int d = 9;
   private static int e = 11;
   private static int f = 13;
   private Hashtable g = new Hashtable();
   private boolean h;

   final Font a(javax.microedition.lcdui.Font var1) {
      int var2 = 0 | var1.getFace() | var1.getStyle() | var1.getSize();
      Object var3;
      if ((var3 = (Font)this.g.get(var2)) == null) {
         String var6 = null;
         if (var1.getFace() == 0) {
            var6 = a;
         } else if (var1.getFace() == 32) {
            var6 = b;
         } else if (var1.getFace() == 64) {
            var6 = c;
         }

         String var4 = ",";
         var1.getStyle();
         if (false) {
            var4 = var4 + "plain,";
         }

         if ((var1.getStyle() & 1) != 0) {
            var4 = var4 + "bold,";
         }

         if ((var1.getStyle() & 2) != 0) {
            var4 = var4 + "italic,";
         }

         if ((var1.getStyle() & 2) != 0) {
            var4 = var4 + "underlined,";
         }

         var4 = var4.substring(0, var4.length() - 1);
         int var5 = 0;
         if (var1.getSize() == 8) {
            var5 = d;
         } else if (var1.getSize() == 0) {
            var5 = e;
         } else if (var1.getSize() == 16) {
            var5 = f;
         }

         var3 = new J2SESystemFont(var6, var4, var5, this.h);
         this.g.put(var2, var3);
      }

      return (Font)var3;
   }

   public void init() {
      this.g.clear();
   }

   public int charWidth(javax.microedition.lcdui.Font var1, char var2) {
      return this.a(var1).charWidth(var2);
   }

   public int charsWidth(javax.microedition.lcdui.Font var1, char[] var2, int var3, int var4) {
      return this.a(var1).charsWidth(var2, var3, var4);
   }

   public int getBaselinePosition(javax.microedition.lcdui.Font var1) {
      return this.a(var1).getBaselinePosition();
   }

   public int getHeight(javax.microedition.lcdui.Font var1) {
      return this.a(var1).getHeight();
   }

   public int stringWidth(javax.microedition.lcdui.Font var1, String var2) {
      return this.a(var1).stringWidth(var2);
   }

   public boolean getAntialiasing() {
      return this.h;
   }

   public void setAntialiasing(boolean var1) {
      this.h = var1;
      Enumeration var2 = this.g.elements();

      while(var2.hasMoreElements()) {
         ((J2SEFont)var2.nextElement()).setAntialiasing(var1);
      }

   }

   public void setFont(String var1, String var2, String var3, Font var4) {
      int var5 = 0;
      if (var1.equalsIgnoreCase("system")) {
         var5 = 0;
      } else if (var1.equalsIgnoreCase("monospace")) {
         var5 = 32;
      } else if (var1.equalsIgnoreCase("proportional")) {
         var5 = 64;
      }

      if ((var1 = var2.toLowerCase()).indexOf("plain") != -1) {
         var5 = var5;
      }

      if (var1.indexOf("bold") != -1) {
         var5 |= 1;
      }

      if (var1.indexOf("italic") != -1) {
         var5 |= 2;
      }

      if (var1.indexOf("underlined") != -1) {
         var5 |= 4;
      }

      if (var3.equalsIgnoreCase("small")) {
         var5 |= 8;
      } else if (var3.equalsIgnoreCase("medium")) {
         var5 = var5;
      } else if (var3.equalsIgnoreCase("large")) {
         var5 |= 16;
      }

      this.g.put(var5, var4);
   }

   public Font createSystemFont(String var1, String var2, int var3, boolean var4) {
      return new J2SESystemFont(var1, var2, var3, var4);
   }

   public Font createTrueTypeFont(URL var1, String var2, int var3, boolean var4) {
      return new J2SETrueTypeFont(var1, var2, var3, var4);
   }
}
