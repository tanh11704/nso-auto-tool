package javax.microedition.lcdui;

public class ChoiceGroup extends Item implements Choice {
   public int choiceType;
   private .g[] items;
   private int numOfItems;
   private int fitPolicy;
   private int highlightedItemIndex;
   private List popupList;
   private static byte[] multiOff = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 10, 0, 0, 0, 11, 2, 3, 0, 0, 0, 59, 0, -12, -117, 0, 0, 0, 6, 80, 76, 84, 69, -1, -1, -1, -69, -69, -69, -57, 75, -33, -8, 0, 0, 0, 30, 73, 68, 65, 84, 120, -38, 99, 96, 96, 96, 96, 12, 101, -8, -51, -32, -64, 32, -64, -60, -64, -64, -128, 11, 51, -122, 50, -4, 6, 0, 63, 116, 3, 1, 53, -108, 39, -26, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
   private static byte[] multiOn = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 10, 0, 0, 0, 11, 2, 3, 0, 0, 0, 59, 0, -12, -117, 0, 0, 0, 12, 80, 76, 84, 69, -1, -1, -1, -69, -69, -69, 106, 106, 106, 2, 2, 2, 106, -103, 14, -47, 0, 0, 0, 53, 73, 68, 65, 84, 120, -38, 99, 96, 96, 124, -64, -16, -1, -77, 3, -45, 65, -111, 15, 76, 12, 108, 12, 76, 12, -4, 12, 76, 12, 18, 12, 76, -68, 127, 24, -104, 126, 45, 96, 96, -7, -11, -109, -127, -23, -65, 3, 3, -29, 127, -122, -113, 0, 5, 37, 12, -34, 1, -99, -83, 100, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
   private static byte[] radioOff = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 11, 0, 0, 0, 11, 2, 3, 0, 0, 0, -44, -62, -97, -75, 0, 0, 0, 9, 80, 76, 84, 69, -1, -1, -1, -69, -69, -69, 106, 106, 106, -44, 13, -1, -24, 0, 0, 0, 42, 73, 68, 65, 84, 120, -38, 99, 96, 90, -59, -64, 32, -63, 48, -127, 65, -127, 65, -127, 41, -127, -31, 5, 19, 3, 3, 3, 50, 102, 80, 96, 80, 96, -6, -63, 80, -64, -64, -76, -118, 1, 0, 113, 24, 5, 61, 73, -68, -100, 98, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
   private static byte[] radioOn = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 11, 0, 0, 0, 11, 2, 3, 0, 0, 0, -44, -62, -97, -75, 0, 0, 0, 12, 80, 76, 84, 69, -1, -1, -1, -69, -69, -69, 106, 106, 106, 2, 2, 2, 106, -103, 14, -47, 0, 0, 0, 50, 73, 68, 65, 84, 120, -38, 5, -63, 65, 13, 0, 32, 12, 4, -63, -19, -11, -117, 1, 18, 68, -100, 10, 52, 19, 94, 72, 64, 17, 101, -122, 44, -44, -29, 98, -52, 89, 77, -102, 40, 2, 85, -95, -73, -63, -104, -63, 37, -117, 15, -40, 119, 10, 41, 78, 26, -79, 59, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
   private static final Image imgMultiOff;
   private static final Image imgMultiOn;
   private static final Image imgRadioOff;
   private static final Image imgRadioOn;

   public ChoiceGroup(String var1, int var2) {
      this(var1, var2, true);
   }

   public ChoiceGroup(String var1, int var2, String[] var3, Image[] var4) {
      this(var1, var2, var3, var4, true);
   }

   ChoiceGroup(String var1, int var2, boolean var3) {
      super(var1);
      this.items = new .g[4];
      this.numOfItems = 0;
      this.highlightedItemIndex = -1;
      if (var3 && var2 != 4 && var2 != 2 && var2 != 1) {
         throw new IllegalArgumentException("Illegal choice type");
      } else {
         this.choiceType = var2;
         if (var2 == 4) {
            this.popupList = new List(var1, 3);
            this.popupList.setCommandListener(new .h(this));
         }

      }
   }

   ChoiceGroup(String var1, int var2, String[] var3, Image[] var4, boolean var5) {
      this(var1, var2, var5);

      for(int var6 = 0; var6 < var3.length; ++var6) {
         if (var4 == null) {
            this.append(var3[var6], (Image)null);
         } else {
            this.append(var3[var6], var4[var6]);
         }
      }

   }

   public int append(String var1, Image var2) {
      this.insert(this.numOfItems, var1, var2);
      return this.numOfItems - 1;
   }

   public void delete(int var1) {
      if (var1 >= 0 && var1 < this.numOfItems) {
         if ((1 == this.choiceType || 4 == this.choiceType) && this.items[var1].a && this.numOfItems > 1) {
            this.items[var1 != 0 ? 0 : 1].a(true);
         }

         if (var1 != this.numOfItems - 1) {
            System.arraycopy(this.items, var1 + 1, this.items, var1, this.numOfItems - var1 - 1);
         }

         --this.numOfItems;
         this.items[this.numOfItems] = null;
         if (this.highlightedItemIndex > var1) {
            --this.highlightedItemIndex;
         }

         if (this.highlightedItemIndex >= this.numOfItems) {
            this.highlightedItemIndex = this.numOfItems - 1;
         }

         if (this.choiceType == 4) {
            this.popupList.delete(var1);
         }

         this.repaint();
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void deleteAll() {
      for(int var1 = 0; var1 < this.numOfItems; ++var1) {
         this.items[var1] = null;
      }

      this.numOfItems = 0;
      this.highlightedItemIndex = -1;
      if (this.choiceType == 4) {
         this.popupList.deleteAll();
      }

      this.repaint();
   }

   public int getFitPolicy() {
      return this.fitPolicy;
   }

   public Font getFont(int var1) {
      if (var1 >= 0 && var1 < this.numOfItems) {
         return this.items[var1].b;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public Image getImage(int var1) {
      if (var1 >= 0 && var1 < this.numOfItems) {
         return this.items[var1].c;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getSelectedFlags(boolean[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < this.numOfItems) {
         throw new IllegalArgumentException();
      } else {
         int var2 = 0;

         for(int var3 = 0; var3 < var1.length; ++var3) {
            var1[var3] = var3 < this.numOfItems ? this.items[var3].a : false;
            if (var1[var3]) {
               ++var2;
            }
         }

         return var2;
      }
   }

   public int getSelectedIndex() {
      switch (this.choiceType) {
         case 1:
         case 4:
            for(int var1 = 0; var1 < this.numOfItems; ++var1) {
               if (this.items[var1].a) {
                  return var1;
               }
            }
         case 2:
         default:
            return -1;
         case 3:
            return this.highlightedItemIndex;
      }
   }

   public String getString(int var1) {
      if (var1 >= 0 && var1 < this.numOfItems) {
         return this.items[var1].d.a;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void insert(int var1, String var2, Image var3) {
      if (var1 >= 0 && var1 <= this.numOfItems) {
         if (var2 == null) {
            throw new NullPointerException();
         } else {
            if (this.choiceType == 4) {
               this.popupList.insert(var1, var2, var3);
            }

            if (this.numOfItems == this.items.length) {
               .g[] var4 = new .g[this.numOfItems + 4];
               System.arraycopy(this.items, 0, var4, 0, this.numOfItems);
               this.items = var4;
            }

            .g[] var10002 = this.items;
            System.arraycopy(var10002, var1, var10002, var1 + 1, this.numOfItems - var1);
            this.items[var1] = new .g(this, (String)null, var3, var2);
            ++this.numOfItems;
            if (this.numOfItems == 1) {
               this.highlightedItemIndex = 0;
               if (1 == this.choiceType || 4 == this.choiceType) {
                  this.setSelectedIndex(0, true);
               }
            }

            this.repaint();
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public boolean isSelected(int var1) {
      if (var1 >= 0 && var1 < this.numOfItems) {
         return this.items[var1].a;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void set(int var1, String var2, Image var3) {
      if (var1 >= 0 && var1 < this.numOfItems) {
         if (var3 != null && var3.isMutable()) {
            throw new IllegalArgumentException();
         } else if (var2 == null) {
            throw new NullPointerException();
         } else {
            this.items[var1].a(var2);
            this.items[var1].a(var3);
            if (this.choiceType == 4) {
               this.popupList.set(var1, var2, var3);
            }

            this.repaint();
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void setFitPolicy(int var1) {
      if (var1 != 0 && var1 != 1 && var1 != 2) {
         throw new IllegalArgumentException("Bad Policy");
      } else {
         this.fitPolicy = var1;
         if (this.choiceType == 4) {
            this.popupList.setFitPolicy(var1);
         }

      }
   }

   public void setFont(int var1, Font var2) {
      if (var1 >= 0 && var1 < this.numOfItems) {
         .g var3 = this.items[var1];
         if (var2 == null) {
            throw new NullPointerException();
         } else {
            if (var2.getHeight() == var3.b.getHeight()) {
               var3.b = var2;
            }

            if (this.choiceType == 4) {
               this.popupList.setFont(var1, var2);
            }

         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void setSelectedFlags(boolean[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < this.numOfItems) {
         throw new NullPointerException();
      } else if (this.numOfItems != 0) {
         if (this.choiceType == 2) {
            for(int var4 = 0; var4 < this.numOfItems; ++var4) {
               this.setSelectedIndex(var4, var1[var4]);
            }

         } else {
            int var2 = -1;

            for(int var3 = 0; var3 < this.numOfItems; ++var3) {
               if (var1[var3]) {
                  this.setSelectedIndex(var3, true);
                  var2 = var3;
                  break;
               }
            }

            if (var2 == -1) {
               this.setSelectedIndex(0, true);
            }

            if (this.choiceType == 4) {
               this.popupList.setSelectedFlags(var1);
            }

         }
      }
   }

   public void setSelectedIndex(int var1, boolean var2) {
      if (var1 >= 0 && var1 < this.numOfItems) {
         this.highlightedItemIndex = var1;
         if ((this.choiceType == 1 || this.choiceType == 4) && var2) {
            for(int var3 = 0; var3 < this.numOfItems; ++var3) {
               this.items[var3].a(var1 == var3);
            }

            if (this.choiceType == 4) {
               this.popupList.setSelectedIndex(var1, true);
            }

            this.repaint();
         } else if (this.choiceType == 2) {
            this.items[var1].a(var2);
            this.repaint();
         } else {
            if (this.choiceType == 3 && var2) {
               this.items[var1].a(var2);
               this.repaint();
            }

         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int size() {
      return this.numOfItems;
   }

   boolean isFocusable() {
      return true;
   }

   int getHeight() {
      int var1 = 0;
      if (this.choiceType == 4) {
         if (this.highlightedItemIndex != -1) {
            var1 = 0 + this.items[this.highlightedItemIndex].getHeight();
         }
      } else {
         for(int var2 = 0; var2 < this.numOfItems; ++var2) {
            var1 += this.items[var2].getHeight();
         }
      }

      return super.getHeight() + var1;
   }

   int getItemIndexAt(int var1, int var2) {
      super.getHeight();
      var1 = 0;

      for(int var3 = 0; var3 < this.numOfItems; ++var3) {
         var1 += this.items[var3].getHeight();
         if (var2 < var1) {
            return var3;
         }
      }

      return -1;
   }

   int getHeightToItem(int var1) {
      int var2 = 0;

      for(int var3 = 0; var3 < var1; ++var3) {
         var2 += this.items[var3].getHeight();
      }

      return var2;
   }

   int getItemHeight(int var1) {
      return this.items[var1].getHeight();
   }

   int paint(Graphics var1) {
      super.paintContent(var1);
      var1.translate(0, super.getHeight());
      int var2 = 0;
      if (this.choiceType == 4) {
         int var3;
         if ((var3 = this.getSelectedIndex()) != -1) {
            this.items[var3].b(this.hasFocus());
            this.items[var3].paint(var1);
         }

         var1.translate(0, -super.getHeight());
      } else {
         for(int var4 = 0; var4 < this.numOfItems; ++var4) {
            this.items[var4].b(var4 == this.highlightedItemIndex && this.hasFocus());
            this.items[var4].paint(var1);
            var1.translate(0, this.items[var4].getHeight());
            var2 += this.items[var4].getHeight();
         }

         var1.translate(0, -var2);
         var1.translate(0, -super.getHeight());
      }

      return this.getHeight();
   }

   boolean select() {
      if (this.numOfItems == 0) {
         return false;
      } else {
         if (this.choiceType == 4) {
            this.getOwner().currentDisplay.setCurrent(this.popupList);
         } else {
            this.setSelectedIndex(this.highlightedItemIndex, !this.items[this.highlightedItemIndex].a);
         }

         return true;
      }
   }

   int traverse(int var1, int var2, int var3, boolean var4) {
      if (this.choiceType == 4) {
         if (var1 == 1) {
            if (var2 > 0) {
               return -var2;
            }

            return Integer.MAX_VALUE;
         }

         if (var1 == 6) {
            if (var4) {
               return Integer.MAX_VALUE;
            }

            int var8 = super.getHeight();
            int var10;
            if ((var10 = this.getSelectedIndex()) != -1) {
               var8 += this.items[var10].getHeight();
            }

            if (var8 > var3) {
               return var8 - var3;
            }

            this.repaint();
         }
      } else {
         if (var1 == 1) {
            if (this.highlightedItemIndex <= 0) {
               if (var2 > 0) {
                  return -var2;
               }

               return Integer.MAX_VALUE;
            }

            if (var4) {
               --this.highlightedItemIndex;
            }

            int var5 = super.getHeight();

            for(int var6 = 0; var6 < this.highlightedItemIndex; ++var6) {
               var5 += this.items[var6].getHeight();
            }

            if (var5 < var2) {
               return var5 - var2;
            }

            this.repaint();
         }

         if (var1 == 6) {
            if ((var4 || this.highlightedItemIndex >= this.numOfItems) && (!var4 || this.highlightedItemIndex >= this.numOfItems - 1)) {
               return Integer.MAX_VALUE;
            }

            if (var4) {
               ++this.highlightedItemIndex;
            }

            int var7 = super.getHeight();

            for(int var9 = 0; var9 <= this.highlightedItemIndex; ++var9) {
               var7 += this.items[var9].getHeight();
            }

            if (var7 > var3) {
               return var7 - var3;
            }

            this.repaint();
         }
      }

      return 0;
   }

   public void repaint() {
      if (this.choiceType == 4) {
         this.popupList.repaint();
      }

      super.repaint();
   }

   public static Image access$000() {
      return imgRadioOn;
   }

   public static Image access$100() {
      return imgRadioOff;
   }

   public static Image access$200() {
      return imgMultiOn;
   }

   public static Image access$300() {
      return imgMultiOff;
   }

   static {
      imgMultiOff = Image.createImage(multiOff, 0, multiOff.length);
      imgMultiOn = Image.createImage(multiOn, 0, multiOn.length);
      imgRadioOff = Image.createImage(radioOff, 0, radioOff.length);
      imgRadioOn = Image.createImage(radioOn, 0, radioOn.length);
   }
}
