package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class TiledLayer extends Layer {
   private final int rows;
   private final int cols;
   Image img;
   private int tileHeight;
   private int tileWidth;
   private int numStaticTiles;
   private int[][] tiles;
   int[] animatedTiles;
   int numAnimatedTiles;

   public TiledLayer(int var1, int var2, Image var3, int var4, int var5) {
      super(0, 0, var1 * var4, var2 * var5, true);
      if (var3 == null) {
         throw new NullPointerException();
      } else if (var1 > 0 && var2 > 0 && var5 > 0 && var4 > 0) {
         if (var3.getWidth() % var4 == 0 && var3.getHeight() % var5 == 0) {
            this.img = var3;
            this.cols = var1;
            this.rows = var2;
            this.tileWidth = var4;
            this.tileHeight = var5;
            this.numStaticTiles = var3.getWidth() / var4 * (var3.getHeight() / var5);
            this.tiles = new int[var2][var1];
            this.animatedTiles = new int[5];
            this.numAnimatedTiles = 0;
         } else {
            throw new IllegalArgumentException();
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int createAnimatedTile(int var1) {
      synchronized(this) {
         if (var1 >= 0 && var1 <= this.numStaticTiles) {
            if (this.numAnimatedTiles == this.animatedTiles.length) {
               int[] var3 = new int[this.numAnimatedTiles + 6];
               System.arraycopy(this.animatedTiles, 0, var3, 0, this.numAnimatedTiles);
               this.animatedTiles = var3;
            }

            this.animatedTiles[this.numAnimatedTiles] = var1;
            ++this.numAnimatedTiles;
            return -this.numAnimatedTiles;
         } else {
            throw new IndexOutOfBoundsException();
         }
      }
   }

   public int getAnimatedTile(int var1) {
      synchronized(this) {
         if ((var1 = -var1 - 1) >= 0 && var1 < this.numAnimatedTiles) {
            return this.animatedTiles[var1];
         } else {
            throw new IndexOutOfBoundsException();
         }
      }
   }

   public void setAnimatedTile(int var1, int var2) {
      synchronized(this) {
         if ((var1 = -var1 - 1) >= 0 && var1 < this.numAnimatedTiles) {
            if (var2 >= 0 && var2 <= this.numStaticTiles) {
               this.animatedTiles[var1] = var2;
            } else {
               throw new IndexOutOfBoundsException();
            }
         } else {
            throw new IndexOutOfBoundsException();
         }
      }
   }

   public int getCell(int var1, int var2) {
      return this.tiles[var2][var1];
   }

   public void setCell(int var1, int var2, int var3) {
      synchronized(this) {
         if (-var3 - 1 < this.numAnimatedTiles && var3 <= this.numStaticTiles) {
            this.tiles[var2][var1] = var3;
         } else {
            throw new IndexOutOfBoundsException();
         }
      }
   }

   public void setStaticTileSet(Image var1, int var2, int var3) {
      synchronized(this) {
         if (this.img == null) {
            throw new NullPointerException();
         } else if (var3 > 0 && var2 > 0) {
            if (this.img.getWidth() % var2 == 0 && this.img.getHeight() % var3 == 0) {
               int var4 = this.img.getWidth() / this.getCellWidth() * (this.img.getHeight() / this.getCellHeight());
               int var5 = this.cols * var2;
               int var6 = this.rows * var3;
               this.setSize(var5, var6);
               this.img = this.img;
               this.tileWidth = var2;
               this.tileHeight = var3;
               if (var4 >= this.numStaticTiles) {
                  this.numStaticTiles = var4;
               } else {
                  this.numStaticTiles = var4;
                  this.animatedTiles = new int[5];
                  this.numAnimatedTiles = 0;
                  this.fillCells(0, 0, this.getColumns(), this.getRows(), 0);
               }
            } else {
               throw new IllegalArgumentException();
            }
         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   public void fillCells(int var1, int var2, int var3, int var4, int var5) {
      synchronized(this) {
         if (var3 >= 0 && var4 >= 0) {
            if (var2 >= 0 && var1 >= 0 && var1 + var3 <= this.cols && var2 + var4 <= this.rows) {
               if (-var5 - 1 < this.numAnimatedTiles && var5 <= this.numStaticTiles) {
                  var4 = var2 + var4;
                  var3 = var1 + var3;

                  for(int var9 = var2; var9 < var4; ++var9) {
                     for(int var7 = var1; var7 < var3; ++var7) {
                        this.tiles[var9][var7] = var5;
                     }
                  }

               } else {
                  throw new IndexOutOfBoundsException();
               }
            } else {
               throw new IndexOutOfBoundsException();
            }
         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   public final int getColumns() {
      return this.cols;
   }

   public final int getRows() {
      return this.rows;
   }

   public final int getCellWidth() {
      return this.tileWidth;
   }

   public final int getCellHeight() {
      return this.tileHeight;
   }

   public final void paint(Graphics var1) {
      synchronized(this) {
         if (this.isVisible()) {
            int var3 = this.getX();
            int var4 = this.getY();
            int var5 = this.getColumns();
            int var6 = this.getRows();
            int var7 = this.getCellWidth();
            int var8 = this.getCellHeight();
            var1.getClipX();
            var1.getClipY();
            var1.getClipWidth();
            var1.getClipHeight();
            int var9 = var3;
            int var10 = this.img.getWidth() / var7;
            this.img.getHeight();

            for(int var11 = 0; var11 < var6; var4 += var8) {
               var3 = var9;

               for(int var12 = 0; var12 < var5; var3 += var7) {
                  int var13;
                  if ((var13 = this.getCell(var12, var11)) < 0) {
                     var13 = this.getAnimatedTile(var13);
                  }

                  if (var13 != 0) {
                     --var13;
                     int var14 = var7 * (var13 % var10);
                     var13 = var13 / var10 * var8;
                     var1.drawRegion(this.img, var14, var13, var7, var8, 0, var3, var4, 20);
                  }

                  ++var12;
               }

               ++var11;
            }

         }
      }
   }
}
