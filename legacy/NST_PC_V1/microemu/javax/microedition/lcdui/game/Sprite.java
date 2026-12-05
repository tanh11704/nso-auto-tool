package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Sprite extends Layer {
   public static final int TRANS_NONE = 0;
   public static final int TRANS_ROT90 = 5;
   public static final int TRANS_ROT180 = 3;
   public static final int TRANS_ROT270 = 6;
   public static final int TRANS_MIRROR = 2;
   public static final int TRANS_MIRROR_ROT90 = 7;
   public static final int TRANS_MIRROR_ROT180 = 1;
   public static final int TRANS_MIRROR_ROT270 = 4;
   private int frame;
   private int[] sequence;
   private int refX;
   private int refY;
   private int cols;
   private int rows;
   private int transform;
   private Image img;
   private int collX;
   private int collY;
   private int collWidth;
   private int collHeight;
   private int[] rgbData;
   private int[] rgbDataAux;

   public Sprite(Image var1) {
      this(var1, var1.getWidth(), var1.getHeight());
   }

   public Sprite(Image var1, int var2, int var3) {
      super(0, 0, var2, var3, true);
      if (var1.getWidth() % var2 == 0 && var1.getHeight() % var3 == 0) {
         this.img = var1;
         this.cols = var1.getWidth() / var2;
         this.rows = var1.getHeight() / var3;
         this.collX = this.collY = 0;
         this.collWidth = var2;
         this.collHeight = var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Sprite(Sprite var1) {
      super(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight(), var1.isVisible());
      this.frame = var1.frame;
      this.sequence = var1.sequence;
      this.refX = var1.refX;
      this.refY = var1.refY;
      this.cols = var1.cols;
      this.rows = var1.rows;
      this.transform = var1.transform;
      this.img = var1.img;
      this.collX = var1.collX;
      this.collY = var1.collY;
      this.collWidth = var1.collWidth;
      this.collHeight = var1.collHeight;
   }

   public final boolean collidesWith(Image var1, int var2, int var3, boolean var4) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      } else if (!this.isVisible()) {
         return false;
      } else {
         return var4 ? this.collidesWithPixelLevel(var1, var2, var3) : this.collidesWith(var1, var2, var3);
      }
   }

   public final boolean collidesWith(TiledLayer var1, boolean var2) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (!this.isVisible()) {
         return false;
      } else if (var1.isVisible() && this.isVisible()) {
         return var2 ? this.collidesWithPixelLevel(var1, 0, 0) : this.collidesWith(var1, 0, 0);
      } else {
         return false;
      }
   }

   public final boolean collidesWith(Sprite var1, boolean var2) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.isVisible() && this.isVisible()) {
         return var2 ? this.collidesWithPixelLevel(var1, 0, 0) : this.collidesWith(var1, 0, 0);
      } else {
         return false;
      }
   }

   public void defineReferencePixel(int var1, int var2) {
      this.refX = var1;
      this.refY = var2;
   }

   public int getRefPixelX() {
      return this.getX() + this.refX;
   }

   public int getRefPixelY() {
      return this.getY() + this.refY;
   }

   public void setRefPixelPosition(int var1, int var2) {
      int var4 = this.getWidth();
      int var5 = this.getHeight();
      int var3;
      switch (this.transform) {
         case 0:
            var3 = this.refX;
            var4 = this.refY;
            break;
         case 1:
            var3 = var4 - this.refX;
            var4 = var5 - this.refY;
            break;
         case 2:
            var3 = var4 - this.refX;
            var4 = this.refY;
            break;
         case 3:
            var3 = this.refX;
            var4 = var5 - this.refY;
            break;
         case 4:
            var3 = var5 - this.refY;
            var4 = this.refX;
            break;
         case 5:
            var3 = var5 - this.refY;
            var4 -= this.refX;
            break;
         case 6:
            var3 = this.refY;
            var4 = this.refX;
            break;
         case 7:
            var3 = this.refY;
            var4 -= this.refX;
            break;
         default:
            return;
      }

      this.setPosition(var1 - var3, var2 - var4);
   }

   public void defineCollisionRectangle(int var1, int var2, int var3, int var4) {
      if (var3 >= 0 && var4 >= 0) {
         this.collX = var1;
         this.collY = var2;
         this.collWidth = var3;
         this.collHeight = var4;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setFrameSequence(int[] var1) {
      if (var1 == null) {
         this.sequence = null;
      } else {
         int var2 = this.rows * this.cols - 1;
         int var3;
         if ((var3 = var1.length) == 0) {
            throw new IllegalArgumentException();
         } else {
            for(int var4 = 0; var4 < var3; ++var4) {
               int var5;
               if ((var5 = var1[var4]) > var2 || var5 < 0) {
                  throw new ArrayIndexOutOfBoundsException();
               }
            }

            this.sequence = var1;
            this.frame = 0;
         }
      }
   }

   public final int getFrame() {
      return this.frame;
   }

   public int getFrameSequenceLength() {
      return this.sequence == null ? this.rows * this.cols : this.sequence.length;
   }

   public void setFrame(int var1) {
      int var2 = this.sequence == null ? this.rows * this.cols : this.sequence.length;
      if (var1 >= 0 && var1 < var2) {
         this.frame = var1;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void nextFrame() {
      if (this.frame == (this.sequence == null ? this.rows * this.cols : this.sequence.length) - 1) {
         this.frame = 0;
      } else {
         ++this.frame;
      }
   }

   public void prevFrame() {
      if (this.frame == 0) {
         this.frame = (this.sequence == null ? this.rows * this.cols : this.sequence.length) - 1;
      } else {
         --this.frame;
      }
   }

   public void setImage(Image var1, int var2, int var3) {
      synchronized(this) {
         int var5 = this.getWidth();
         int var6 = this.getHeight();
         int var7 = var1.getWidth();
         int var8 = var1.getHeight();
         this.setSize(var2, var3);
         if (var1.getWidth() % var2 == 0 && var1.getHeight() % var3 == 0) {
            this.img = var1;
            int var9 = this.cols * this.rows;
            this.cols = var1.getWidth() / var2;
            this.rows = var1.getHeight() / var3;
            if (this.rows * this.cols < var9) {
               this.sequence = null;
               this.frame = 0;
            }

            if (var2 != this.getWidth() || var3 != this.getHeight()) {
               this.defineCollisionRectangle(0, 0, var2, var3);
               this.rgbData = this.rgbDataAux = null;
               if (this.transform != 0) {
                  int var11;
                  switch (this.transform) {
                     case 1:
                        var11 = var7 - var5;
                        var2 = var8 - var6;
                        break;
                     case 2:
                        var11 = var7 - var5;
                        var2 = 0;
                        break;
                     case 3:
                        var11 = 0;
                        var2 = var8 - var6;
                        break;
                     case 4:
                        var11 = var8 - var6;
                        var2 = 0;
                        break;
                     case 5:
                        var11 = var8 - var6;
                        var2 = var7 - var5;
                        break;
                     case 6:
                        var11 = 0;
                        var2 = 0;
                        break;
                     case 7:
                        var11 = 0;
                        var2 = var7 - var5;
                        break;
                     default:
                        return;
                  }

                  this.move(var11, var2);
               }
            }

         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   public final void paint(Graphics var1) {
      if (this.isVisible()) {
         int var2 = this.sequence == null ? this.frame : this.sequence[this.frame];
         int var3 = this.getWidth();
         int var4 = this.getHeight();
         int var5 = var3 * (var2 % this.cols);
         var2 = var4 * (var2 / this.cols);
         var1.drawRegion(this.img, var5, var2, var3, var4, this.transform, this.getX(), this.getY(), 20);
      }
   }

   public int getRawFrameCount() {
      return this.cols * this.rows;
   }

   public void setTransform(int var1) {
      if (this.transform != var1) {
         int var2 = this.getWidth();
         int var3 = this.getHeight();
         int var4 = this.transform;
         int var5;
         int var6;
         switch (var1) {
            case 0:
               var5 = this.refX;
               var6 = this.refY;
               break;
            case 1:
               var5 = var2 - this.refX;
               var6 = var3 - this.refY;
               break;
            case 2:
               var5 = var2 - this.refX;
               var6 = this.refY;
               break;
            case 3:
               var5 = this.refX;
               var6 = var3 - this.refY;
               break;
            case 4:
               var5 = var3 - this.refY;
               var6 = this.refX;
               break;
            case 5:
               var5 = var3 - this.refY;
               var6 = var2 - this.refX;
               break;
            case 6:
               var5 = this.refY;
               var6 = this.refX;
               break;
            case 7:
               var5 = this.refY;
               var6 = var2 - this.refX;
               break;
            default:
               throw new IllegalArgumentException();
         }

         switch (var4) {
            case 0:
               var4 = this.refX;
               var2 = this.refY;
               break;
            case 1:
               var4 = var2 - this.refX;
               var2 = var3 - this.refY;
               break;
            case 2:
               var4 = var2 - this.refX;
               var2 = this.refY;
               break;
            case 3:
               var4 = this.refX;
               var2 = var3 - this.refY;
               break;
            case 4:
               var4 = var3 - this.refY;
               var2 = this.refX;
               break;
            case 5:
               var4 = var3 - this.refY;
               var2 -= this.refX;
               break;
            case 6:
               var4 = this.refY;
               var2 = this.refX;
               break;
            case 7:
               var4 = this.refY;
               var2 -= this.refX;
               break;
            default:
               return;
         }

         this.move(var4 - var5, var2 - var6);
         this.transform = var1;
      }
   }

   private synchronized boolean collidesWith(Object var1, int var2, int var3) {
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      Sprite var10 = this;
      boolean var11 = true;

      while(var11) {
         int var16 = var10.collX;
         int var13 = var10.collY;
         int var17 = var10.collWidth;
         int var18 = var10.collHeight;
         if (var17 == 0 || var18 == 0) {
            return false;
         }

         int var12;
         int var14;
         int var15;
         switch (var10.transform) {
            case 0:
               var12 = var10.getX() + var16;
               var13 = var10.getY() + var13;
               var14 = var17;
               var15 = var18;
               break;
            case 1:
               var12 = var10.getX() + var16;
               var13 = var10.getY() + (var10.getHeight() - var13 - 1) - var18;
               var14 = var17;
               var15 = var18;
               break;
            case 2:
               var12 = var10.getX() + (var10.getWidth() - var16 - 1) - var17;
               var13 = var10.getY() + var13;
               var14 = var17;
               var15 = var18;
               break;
            case 3:
               var12 = var10.getX() + (var10.getWidth() - var16 - 1) - var17;
               var13 = var10.getY() + (var10.getHeight() - var13 - 1) - var18;
               var14 = var17;
               var15 = var18;
               break;
            case 4:
               var12 = var10.getX() + var13;
               var13 = var10.getY() + var16;
               var14 = var18;
               var15 = var17;
               break;
            case 5:
               var12 = var10.getX() + (var10.getHeight() - var13 - 1) - var18;
               var13 = var10.getY() + var16;
               var14 = var18;
               var15 = var17;
               break;
            case 6:
               var12 = var10.getX() + var13;
               var13 = var10.getY() + (var10.getWidth() - var16 - 1) - var17;
               var14 = var18;
               var15 = var17;
               break;
            case 7:
               var12 = var10.getX() + (var10.getHeight() - var13 - 1) - var18;
               var13 = var10.getY() + (var10.getWidth() - var16 - 1) - var17;
               var14 = var18;
               var15 = var17;
               break;
            default:
               return false;
         }

         if (var1 != var10) {
            var4 = var12;
            var5 = var13;
            var6 = var14;
            var7 = var15;
            if (var1 instanceof Sprite) {
               var10 = (Sprite)var1;
            } else if (var1 instanceof TiledLayer) {
               var11 = false;
               TiledLayer var25;
               var2 = (var25 = (TiledLayer)var1).getX();
               var3 = var25.getY();
               var8 = var25.getWidth();
               var9 = var25.getHeight();
            } else {
               var11 = false;
               Image var26;
               var8 = (var26 = (Image)var1).getWidth();
               var9 = var26.getHeight();
            }
         } else {
            var11 = false;
            var2 = var12;
            var3 = var13;
            var8 = var14;
            var9 = var15;
         }
      }

      if (var4 > var2 && var4 >= var2 + var8) {
         return false;
      } else if (var4 < var2 && var4 + var6 <= var2) {
         return false;
      } else if (var5 > var3 && var5 >= var3 + var9) {
         return false;
      } else if (var5 < var3 && var5 + var7 <= var3) {
         return false;
      } else if (!(var1 instanceof TiledLayer)) {
         return true;
      } else {
         TiledLayer var28 = (TiledLayer)var1;
         int var30;
         int var32;
         if (var2 > var4) {
            var30 = var2;
            var32 = (var2 + var8 < var4 + var6 ? var2 + var8 : var4 + var6) - var2;
         } else {
            var30 = var4;
            var32 = (var4 + var6 < var2 + var8 ? var4 + var6 : var2 + var8) - var4;
         }

         int var31;
         int var33;
         if (var3 > var5) {
            var31 = var3;
            var33 = (var3 + var9 < var5 + var7 ? var3 + var9 : var5 + var7) - var3;
         } else {
            var31 = var5;
            var33 = (var5 + var7 < var3 + var9 ? var5 + var7 : var3 + var9) - var5;
         }

         int var34 = var28.getCellWidth();
         int var35 = var28.getCellHeight();
         var9 = (var30 - var2) / var34;
         int var19 = (var31 - var3) / var35;
         var2 = (var30 - var2 + var32 - 1) / var34;
         var3 = (var31 - var3 + var33 - 1) / var35;

         for(int var20 = var19; var20 <= var3; ++var20) {
            for(int var23 = var9; var23 <= var2; ++var23) {
               if ((var5 = var28.getCell(var23, var20)) < 0) {
                  var5 = var28.getAnimatedTile(var5);
               }

               if (var5 != 0) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private synchronized boolean collidesWithPixelLevel(Object var1, int var2, int var3) {
      boolean var4 = true;
      Sprite var5 = this;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      int var11 = 0;

      while(var4) {
         if (var5.collX >= var5.getWidth() || var5.collX + var5.collWidth <= 0 || var5.collY >= var5.getHeight() || var5.collY + var5.collHeight <= 0) {
            return false;
         }

         int var12 = var5.collX >= 0 ? var5.collX : 0;
         int var13 = var5.collY >= 0 ? var5.collY : 0;
         int var14 = var5.collX + var5.collWidth < var5.getWidth() ? var5.collX + var5.collWidth - var12 : var5.getWidth() - var12;
         int var15 = var5.collY + var5.collHeight < var5.getHeight() ? var5.collY + var5.collHeight - var13 : var5.getHeight() - var13;
         int var16;
         int var17;
         int var18;
         int var19;
         switch (var5.transform) {
            case 0:
               var16 = var5.getX() + var12;
               var17 = var5.getY() + var13;
               var18 = var14;
               var19 = var15;
               break;
            case 1:
               var16 = var5.getX() + var12;
               var17 = var5.getY() + (var5.getHeight() - var13 - 1) - var15;
               var18 = var14;
               var19 = var15;
               break;
            case 2:
               var16 = var5.getX() + (var5.getWidth() - var12 - 1) - var14;
               var17 = var5.getY() + var13;
               var18 = var14;
               var19 = var15;
               break;
            case 3:
               var16 = var5.getX() + (var5.getWidth() - var12 - 1) - var14;
               var17 = var5.getY() + (var5.getHeight() - var13 - 1) - var15;
               var18 = var14;
               var19 = var15;
               break;
            case 4:
               var16 = var5.getX() + var13;
               var17 = var5.getY() + var12;
               var18 = var15;
               var19 = var14;
               break;
            case 5:
               var16 = var5.getX() + (var5.getHeight() - var13) - var15;
               var17 = var5.getY() + var12;
               var18 = var15;
               var19 = var14;
               break;
            case 6:
               var16 = var5.getX() + var13;
               var17 = var5.getY() + (var5.getWidth() - var12) - var14;
               var18 = var15;
               var19 = var14;
               break;
            case 7:
               var16 = var5.getX() + (var5.getHeight() - var13) - var15;
               var17 = var5.getY() + (var5.getWidth() - var12) - var14;
               var18 = var15;
               var19 = var14;
               break;
            default:
               return false;
         }

         if (var1 != var5) {
            var6 = var16;
            var7 = var17;
            var8 = var18;
            var9 = var19;
            if (var1 instanceof Sprite) {
               var5 = (Sprite)var1;
            } else if (var1 instanceof TiledLayer) {
               var4 = false;
               TiledLayer var48;
               var2 = (var48 = (TiledLayer)var1).getX();
               var3 = var48.getY();
               var10 = var48.getWidth();
               var11 = var48.getHeight();
            } else {
               var4 = false;
               Image var49;
               var10 = (var49 = (Image)var1).getWidth();
               var11 = var49.getHeight();
            }
         } else {
            var4 = false;
            var2 = var16;
            var3 = var17;
            var10 = var18;
            var11 = var19;
         }
      }

      if (var6 > var2 && var6 >= var2 + var10) {
         return false;
      } else if (var6 < var2 && var6 + var8 <= var2) {
         return false;
      } else if (var7 > var3 && var7 >= var3 + var11) {
         return false;
      } else if (var7 < var3 && var7 + var9 <= var3) {
         return false;
      } else {
         int var51;
         int var53;
         if (var2 > var6) {
            var51 = var2;
            var53 = (var2 + var10 < var6 + var8 ? var2 + var10 : var6 + var8) - var2;
         } else {
            var51 = var6;
            var53 = (var6 + var8 < var2 + var10 ? var6 + var8 : var2 + var10) - var6;
         }

         int var52;
         int var54;
         if (var3 > var7) {
            var52 = var3;
            var54 = (var3 + var11 < var7 + var9 ? var3 + var11 : var7 + var9) - var3;
         } else {
            var52 = var7;
            var54 = (var7 + var9 < var3 + var11 ? var7 + var9 : var3 + var11) - var7;
         }

         int var55 = 0;
         int var56 = 0;
         int var57 = 0;
         int var58 = 0;
         var11 = 0;
         var6 = 0;
         var7 = this.sequence == null ? this.frame : this.sequence[this.frame];
         var8 = this.getWidth();
         var9 = this.getHeight();
         var10 = var8 * (var7 % this.rows);
         var7 = var9 * (var7 / this.rows);
         if (this.rgbData == null) {
            this.rgbData = new int[var8 * var9];
            this.rgbDataAux = new int[var8 * var9];
         }

         var5 = this;
         var4 = true;
         int[] var20 = this.rgbData;

         while(var4) {
            int var21;
            int var22;
            int var23;
            switch (var5.transform) {
               case 0:
                  var5.img.getRGB(var20, 0, var53, var10 + var51 - var5.getX(), var7 + var52 - var5.getY(), var53, var54);
                  var21 = 0;
                  var22 = 1;
                  var23 = 0;
                  break;
               case 1:
                  var5.img.getRGB(var20, 0, var53, var10 + var51 - var5.getX(), var7 + var9 - (var52 - var5.getY()) - var54 - 1, var53, var54);
                  var21 = (var54 - 1) * var53;
                  var22 = 1;
                  var23 = -(var53 << 1);
                  break;
               case 2:
                  var5.img.getRGB(var20, 0, var53, var10 + var8 - (var51 - var5.getX()) - var53 - 1, var7 + var52 - var5.getY(), var53, var54);
                  var21 = var53 - 1;
                  var22 = -1;
                  var23 = var53 << 1;
                  break;
               case 3:
                  var5.img.getRGB(var20, 0, var53, var10 + var8 - (var51 - var5.getX()) - var53 - 1, var7 + var9 - (var52 - var5.getY()) - var54 - 1, var53, var54);
                  var21 = var54 * var53 - 1;
                  var22 = -1;
                  var23 = 0;
                  break;
               case 4:
                  var5.img.getRGB(var20, 0, var54, var10 + var52 - var5.getY(), var7 + var51 - var5.getX(), var54, var53);
                  var21 = 0;
                  var22 = var54;
                  var23 = -(var54 * var53) + 1;
                  break;
               case 5:
                  var5.img.getRGB(var20, 0, var54, var10 + var52 - var5.getY(), var7 + var9 - (var51 - var5.getX()) - var53, var54, var53);
                  var21 = (var53 - 1) * var54;
                  var22 = -var54;
                  var23 = var54 * var53 + 1;
                  break;
               case 6:
                  var5.img.getRGB(var20, 0, var54, var10 + var8 - (var52 - var5.getY()) - var54, var7 + var51 - var5.getX(), var54, var53);
                  var21 = var54 - 1;
                  var22 = var54;
                  var23 = -(var54 * var53) - 1;
                  break;
               case 7:
                  var5.img.getRGB(var20, 0, var54, var10 + var8 - (var52 - var5.getY()) - var54, var7 + var9 - (var51 - var5.getX()) - var53, var54, var53);
                  var21 = var54 * var53 - 1;
                  var22 = -var54;
                  var23 = var54 * var53 - 1;
                  break;
               default:
                  return false;
            }

            if (var1 == var5) {
               var4 = false;
               var6 = var21;
               var11 = var23;
               var58 = var22;
            } else {
               var57 = var21;
               var56 = var23;
               var55 = var22;
               if (var1 instanceof Sprite) {
                  var5 = (Sprite)var1;
                  var20 = this.rgbDataAux;
                  var7 = var5.sequence == null ? var5.frame : var5.sequence[var5.frame];
                  var8 = var5.getWidth();
                  var9 = var5.getHeight();
                  var10 = var8 * (var7 % var5.rows);
                  var7 = var9 * (var7 / var5.rows);
               } else if (!(var1 instanceof TiledLayer)) {
                  var4 = false;
                  Image var65;
                  (var65 = (Image)var1).getRGB(this.rgbDataAux, 0, var53, var51 - var2, var52 - var3, var53, var54);
                  var6 = 0;
                  var58 = 1;
                  var11 = 0;
               } else {
                  var4 = false;
                  TiledLayer var24;
                  Image var59 = (var24 = (TiledLayer)var1).img;
                  var6 = 0;
                  var58 = 1;
                  var11 = 0;
                  var22 = var24.getCellWidth();
                  var23 = var24.getCellHeight();
                  int var25 = (var51 - var2) / var22;
                  int var26 = (var52 - var3) / var23;
                  int var27 = (var51 - var2 + var53 - 1) / var22;
                  int var28 = (var52 - var3 + var54 - 1) / var23;

                  for(int var29 = var26; var29 <= var28; ++var29) {
                     for(int var30 = var25; var30 <= var27; ++var30) {
                        int var31;
                        if ((var31 = var24.getCell(var30, var29)) < 0) {
                           var31 = var24.getAnimatedTile(var31);
                        }

                        int var32 = var30 == var25 ? (var51 - var2) % var22 : 0;
                        int var33 = var29 == var26 ? (var52 - var3) % var23 : 0;
                        int var34 = var30 == var27 ? (var51 + var53 - var2 - 1) % var22 : var22 - 1;
                        int var35 = var29 == var28 ? (var52 + var54 - var3 - 1) % var23 : var23 - 1;
                        int var36 = (var29 - var26) * var23 * var53 + (var30 - var25) * var22 - (var30 == var25 ? 0 : (var51 - var2) % var22) - (var29 == var26 ? 0 : (var52 - var3) % var23) * var53;
                        if (var31 != 0) {
                           --var31;
                           int var69 = var59.getWidth() / var24.getCellWidth();
                           int var70 = var22 * (var31 % var69);
                           var31 = var31 / var69 * var23;
                           var59.getRGB(this.rgbDataAux, var36, var53, var70 + var32, var31 + var33, var34 - var32 + 1, var35 - var33 + 1);
                        } else {
                           for(int var37 = var33; var37 <= var35; var36 += var53 - (var34 - var32 + 1)) {
                              for(int var38 = var32; var38 <= var34; ++var36) {
                                 this.rgbDataAux[var36] = 0;
                                 ++var38;
                              }

                              ++var37;
                           }
                        }
                     }
                  }
               }
            }
         }

         for(int var60 = 0; var60 < var54; var6 += var11) {
            for(int var62 = 0; var62 < var53; var6 += var58) {
               int var64 = this.rgbData[var57];
               int var66 = this.rgbDataAux[var6];
               if ((var64 & var66) >> 24 == -1) {
                  return true;
               }

               ++var62;
               var57 += var55;
            }

            ++var60;
            var57 += var56;
         }

         return false;
      }
   }
}
