package org.microemu.device.j2se;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

public class J2SESystemFont implements J2SEFont {
   private static final Graphics2D a = (Graphics2D)(new BufferedImage(1, 1, 2)).getGraphics();
   private String b;
   private String c;
   private int d;
   private boolean e;
   private boolean f;
   private FontMetrics g;

   public J2SESystemFont(String var1, String var2, int var3, boolean var4) {
      this.b = var1;
      this.c = var2.toLowerCase();
      this.d = var3;
      this.e = var4;
      this.f = false;
   }

   public void setAntialiasing(boolean var1) {
      if (this.e != var1) {
         this.e = var1;
         this.f = false;
      }

   }

   public int charWidth(char var1) {
      this.a();
      return this.g.charWidth(var1);
   }

   public int charsWidth(char[] var1, int var2, int var3) {
      this.a();
      return this.g.charsWidth(var1, var2, var3);
   }

   public int getBaselinePosition() {
      this.a();
      return this.g.getAscent();
   }

   public int getHeight() {
      this.a();
      return this.g.getHeight();
   }

   public int stringWidth(String var1) {
      this.a();
      return this.g.stringWidth(var1);
   }

   public Font getFont() {
      this.a();
      return this.g.getFont();
   }

   private synchronized void a() {
      if (!this.f) {
         int var1 = 0;
         if (this.c.indexOf("plain") != -1) {
            var1 = 0;
         }

         if (this.c.indexOf("bold") != -1) {
            var1 = 1;
         }

         if (this.c.indexOf("italic") != -1) {
            var1 |= 2;
         }

         this.c.indexOf("underlined");
         if (this.e) {
            a.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         } else {
            a.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
         }

         this.g = a.getFontMetrics(new Font(this.b, var1, this.d));
         this.f = true;
      }

   }
}
