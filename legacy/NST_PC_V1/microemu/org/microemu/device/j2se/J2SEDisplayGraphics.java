package org.microemu.device.j2se;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.util.HashMap;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.DisplayGraphics;
import org.microemu.device.MutableImage;

public class J2SEDisplayGraphics extends Graphics implements DisplayGraphics {
   private static HashMap a = new HashMap();
   private Graphics2D b;
   private MutableImage c;
   private int d = 0;
   private Rectangle e;
   private Font f = Font.getDefaultFont();
   private java.awt.image.RGBImageFilter g = null;

   public J2SEDisplayGraphics(Graphics2D var1, MutableImage var2) {
      this.b = var1;
      this.c = var2;
      this.e = var1.getClipBounds();
      Device var4;
      J2SEFontManager var6;
      J2SEFont var3 = (J2SEFont)(var6 = (J2SEFontManager)(var4 = DeviceFactory.getDevice()).getFontManager()).a(this.f);
      this.b.setFont(var3.getFont());
      if (var6.getAntialiasing()) {
         this.b.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      } else {
         this.b.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
      }

      J2SEDeviceDisplay var5;
      if ((var5 = (J2SEDeviceDisplay)var4.getDeviceDisplay()).isColor()) {
         if (var5.a.getRed() != 255 || var5.a.getGreen() != 255 || var5.a.getBlue() != 255 || var5.b.getRed() != 0 || var5.b.getGreen() != 0 || var5.b.getBlue() != 0) {
            this.g = new RGBImageFilter();
            return;
         }
      } else {
         if (var5.numColors() == 2) {
            this.g = new BWImageFilter();
            return;
         }

         this.g = new GrayImageFilter();
      }

   }

   public MutableImage getImage() {
      return this.c;
   }

   public int getColor() {
      return this.d;
   }

   public void setColor(int var1) {
      this.d = var1;
      Color var2;
      if ((var2 = (Color)a.get(var1)) == null) {
         if (this.g != null) {
            var2 = new Color(this.g.filterRGB(0, 0, this.d));
         } else {
            var2 = new Color(var1);
         }

         a.put(var1, var2);
      }

      this.b.setColor(var2);
   }

   public Font getFont() {
      return this.f;
   }

   public void setFont(Font var1) {
      this.f = var1;
      J2SEFont var2 = (J2SEFont)((J2SEFontManager)DeviceFactory.getDevice().getFontManager()).a(this.f);
      this.b.setFont(var2.getFont());
   }

   public void clipRect(int var1, int var2, int var3, int var4) {
      this.b.clipRect(var1, var2, var3, var4);
      this.e = this.b.getClipBounds();
   }

   public void setClip(int var1, int var2, int var3, int var4) {
      this.b.setClip(var1, var2, var3, var4);
      this.e.x = var1;
      this.e.y = var2;
      this.e.width = var3;
      this.e.height = var4;
   }

   public int getClipX() {
      return this.e.x;
   }

   public int getClipY() {
      return this.e.y;
   }

   public int getClipHeight() {
      return this.e.height;
   }

   public int getClipWidth() {
      return this.e.width;
   }

   public void drawArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b.drawArc(var1, var2, var3, var4, var5, var6);
   }

   public void drawImage(Image var1, int var2, int var3, int var4) {
      int var5 = var2;
      int var6 = var3;
      if (var4 == 0) {
         var4 = 20;
      }

      if ((var4 & 8) != 0) {
         var5 = var2 - var1.getWidth();
      } else if ((var4 & 1) != 0) {
         var5 = var2 - var1.getWidth() / 2;
      }

      if ((var4 & 32) != 0) {
         var6 = var3 - var1.getHeight();
      } else if ((var4 & 2) != 0) {
         var6 = var3 - var1.getHeight() / 2;
      }

      if (var1.isMutable()) {
         this.b.drawImage(((J2SEMutableImage)var1).getImage(), var5, var6, (ImageObserver)null);
      } else {
         this.b.drawImage(((J2SEImmutableImage)var1).getImage(), var5, var6, (ImageObserver)null);
      }
   }

   public void drawLine(int var1, int var2, int var3, int var4) {
      this.b.drawLine(var1, var2, var3, var4);
   }

   public void drawRect(int var1, int var2, int var3, int var4) {
      this.drawLine(var1, var2, var1 + var3, var2);
      this.drawLine(var1 + var3, var2, var1 + var3, var2 + var4);
      this.drawLine(var1 + var3, var2 + var4, var1, var2 + var4);
      this.drawLine(var1, var2 + var4, var1, var2);
   }

   public void drawRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b.drawRoundRect(var1, var2, var3, var4, var5, var6);
   }

   public void drawString(String var1, int var2, int var3, int var4) {
      int var5 = var2;
      int var6 = var3;
      if (var4 == 0) {
         var4 = 20;
      }

      if ((var4 & 16) != 0) {
         var6 = var3 + this.b.getFontMetrics().getAscent();
      } else if ((var4 & 32) != 0) {
         var6 = var3 - this.b.getFontMetrics().getDescent();
      }

      if ((var4 & 1) != 0) {
         var5 = var2 - this.b.getFontMetrics().stringWidth(var1) / 2;
      } else if ((var4 & 8) != 0) {
         var5 = var2 - this.b.getFontMetrics().stringWidth(var1);
      }

      this.b.drawString(var1, var5, var6);
      if ((this.f.getStyle() & 4) != 0) {
         this.b.drawLine(var5, var6 + 1, var5 + this.b.getFontMetrics().stringWidth(var1), var6 + 1);
      }

   }

   public void fillArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b.fillArc(var1, var2, var3, var4, var5, var6);
   }

   public void fillRect(int var1, int var2, int var3, int var4) {
      this.b.fillRect(var1, var2, var3, var4);
   }

   public void fillRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b.fillRoundRect(var1, var2, var3, var4, var5, var6);
   }

   public void translate(int var1, int var2) {
      super.translate(var1, var2);
      this.b.translate(var1, var2);
      Rectangle var10000 = this.e;
      var10000.x -= var1;
      var10000 = this.e;
      var10000.y -= var2;
   }

   public void drawRegion(Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (var2 + var4 <= var1.getWidth() && var3 + var5 <= var1.getHeight() && var4 >= 0 && var5 >= 0 && var2 >= 0 && var3 >= 0) {
         if (var1.isMutable() && var1.getGraphics() == this) {
            throw new IllegalArgumentException("Image is source and target");
         } else {
            java.awt.Image var13;
            if (var1.isMutable()) {
               var13 = ((J2SEMutableImage)var1).getImage();
            } else {
               var13 = ((J2SEImmutableImage)var1).getImage();
            }

            AffineTransform var10 = new AffineTransform();
            int var11 = var4;
            int var12 = var5;
            switch (var6) {
               case 0:
                  break;
               case 1:
                  var10.translate((double)var4, (double)0.0F);
                  var10.scale((double)-1.0F, (double)1.0F);
                  var10.translate((double)var4, (double)var5);
                  var10.rotate(Math.PI);
                  break;
               case 2:
                  var10.translate((double)var4, (double)0.0F);
                  var10.scale((double)-1.0F, (double)1.0F);
                  break;
               case 3:
                  var10.translate((double)var4, (double)var5);
                  var10.rotate(Math.PI);
                  break;
               case 4:
                  var10.rotate((Math.PI * 1.5D));
                  var10.scale((double)-1.0F, (double)1.0F);
                  var11 = var5;
                  var12 = var4;
                  break;
               case 5:
                  var10.translate((double)var5, (double)0.0F);
                  var10.rotate((Math.PI / 2D));
                  var11 = var5;
                  var12 = var4;
                  break;
               case 6:
                  var10.translate((double)0.0F, (double)var4);
                  var10.rotate((Math.PI * 1.5D));
                  var11 = var5;
                  var12 = var4;
                  break;
               case 7:
                  var10.translate((double)var5, (double)0.0F);
                  var10.rotate((Math.PI / 2D));
                  var10.translate((double)var4, (double)0.0F);
                  var10.scale((double)-1.0F, (double)1.0F);
                  var11 = var5;
                  var12 = var4;
                  break;
               default:
                  throw new IllegalArgumentException("Bad transform");
            }

            var6 = 0;
            if (var9 == 0) {
               var9 = 20;
            }

            if ((var9 & 127) != var9 || (var9 & 64) != 0) {
               var6 = 1;
            }

            label77: {
               if ((var9 & 16) != 0) {
                  if ((var9 & 34) == 0) {
                     break label77;
                  }
               } else if ((var9 & 32) != 0) {
                  if ((var9 & 2) == 0) {
                     var8 -= var12 - 1;
                     break label77;
                  }
               } else if ((var9 & 2) != 0) {
                  var8 -= var12 - 1 >>> 1;
                  break label77;
               }

               var6 = 1;
            }

            label69: {
               if ((var9 & 4) != 0) {
                  if ((var9 & 9) == 0) {
                     break label69;
                  }
               } else if ((var9 & 8) != 0) {
                  if ((var9 & 1) == 0) {
                     var7 -= var11 - 1;
                     break label69;
                  }
               } else if ((var9 & 1) != 0) {
                  var7 -= var11 - 1 >>> 1;
                  break label69;
               }

               var6 = 1;
            }

            if (var6) {
               throw new IllegalArgumentException("Bad Anchor");
            } else {
               AffineTransform var15 = this.b.getTransform();
               this.b.translate(var7, var8);
               this.b.transform(var10);
               this.b.drawImage(var13, 0, 0, var4, var5, var2, var3, var2 + var4, var3 + var5, (ImageObserver)null);
               this.b.setTransform(var15);
            }
         }
      } else {
         throw new IllegalArgumentException("Area out of Image");
      }
   }

   public void drawRGB(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var6 != 0 && var7 != 0) {
         int var9 = var1.length;
         if (var6 >= 0 && var7 >= 0 && var2 >= 0 && var2 < var9 && (var3 >= 0 || var3 * (var7 - 1) >= 0) && (var3 < 0 || var3 * (var7 - 1) + var6 - 1 < var9)) {
            BufferedImage var13 = (BufferedImage)((J2SEMutableImage)this.c).getImage();
            if (var8) {
               var13.setRGB(var4, var5, var6, var7, var1, var2, var3);
            } else {
               int[] var12 = new int[var6 * var7];

               for(int var10 = 0; var10 < var7; ++var10) {
                  for(int var11 = 0; var11 < var6; ++var11) {
                     var12[var10 * var6 + var11] = var1[var2 + var11] | -16777216;
                  }

                  var2 += var3;
               }

               var13.setRGB(var4, var5, var6, var7, var12, 0, var6);
            }
         } else {
            throw new ArrayIndexOutOfBoundsException();
         }
      }
   }

   public void fillTriangle(int var1, int var2, int var3, int var4, int var5, int var6) {
      int[] var7 = new int[3];
      int[] var8 = new int[3];
      var7[0] = var1;
      var7[1] = var3;
      var7[2] = var5;
      var8[0] = var2;
      var8[1] = var4;
      var8[2] = var6;
      this.b.fillPolygon(var7, var8, 3);
   }

   public void copyArea(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var3 > 0 && var4 > 0) {
         boolean var8 = false;
         if ((var7 & 127) != var7 || (var7 & 64) != 0) {
            var8 = true;
         }

         label47: {
            if ((var7 & 16) != 0) {
               if ((var7 & 34) == 0) {
                  break label47;
               }
            } else if ((var7 & 32) != 0) {
               if ((var7 & 2) == 0) {
                  var6 -= var4 - 1;
                  break label47;
               }
            } else if ((var7 & 2) != 0) {
               var6 -= var4 - 1 >>> 1;
               break label47;
            }

            var8 = true;
         }

         label39: {
            if ((var7 & 4) != 0) {
               if ((var7 & 9) == 0) {
                  break label39;
               }
            } else if ((var7 & 8) != 0) {
               if ((var7 & 1) == 0) {
                  var5 -= var3;
                  break label39;
               }
            } else if ((var7 & 1) != 0) {
               var5 -= var3 - 1 >>> 1;
               break label39;
            }

            var8 = true;
         }

         if (var8) {
            throw new IllegalArgumentException("Bad Anchor");
         } else {
            this.b.copyArea(var1, var2, var3, var4, var5 - var1, var6 - var2);
         }
      }
   }

   public Graphics2D getGraphics() {
      return this.b;
   }
}
