package org.microemu.device.j2se;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import org.microemu.log.Logger;

public class J2SETrueTypeFont implements J2SEFont {
   private static final Graphics2D a = (Graphics2D)(new BufferedImage(1, 1, 2)).getGraphics();
   private URL b;
   private String c;
   private int d;
   private boolean e;
   private boolean f;
   private FontMetrics g;

   public J2SETrueTypeFont(URL var1, String var2, int var3, boolean var4) {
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

         try {
            Font var2 = Font.createFont(0, this.b.openStream());
            this.g = a.getFontMetrics(var2.deriveFont(var1, (float)this.d));
            this.f = true;
            return;
         } catch (FontFormatException var3) {
            Logger.error((Throwable)var3);
            return;
         } catch (IOException var4) {
            Logger.error((Throwable)var4);
         }
      }

   }
}
