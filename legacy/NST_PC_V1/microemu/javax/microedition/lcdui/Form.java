package javax.microedition.lcdui;

import java.util.Vector;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.FormUI;

public class Form extends Screen {
   public Item[] items;
   int numOfItems;
   int focusItemIndex;
   ItemStateListener itemStateListener;

   public Form(String var1) {
      super(var1);
      this.items = new Item[4];
      this.numOfItems = 0;
      this.itemStateListener = null;
      super.setUI(DeviceFactory.getDevice().getUIFactory().createFormUI(this));
      this.focusItemIndex = -2;
   }

   public Form(String var1, Item[] var2) {
      this(var1);
      if (var2 != null) {
         this.items = new Item[var2.length];
         System.arraycopy(var2, 0, this.items, 0, var2.length);
         this.numOfItems = this.items.length;

         for(int var3 = 0; var3 < this.numOfItems; ++var3) {
            this.verifyItem(this.items[var3]);
         }
      }

   }

   public int append(Item var1) {
      this.verifyItem(var1);
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).append(var1);
      }

      if (this.numOfItems + 1 >= this.items.length) {
         Item[] var2 = new Item[this.numOfItems + 4];
         System.arraycopy(this.items, 0, var2, 0, this.numOfItems);
         this.items = var2;
      }

      this.items[this.numOfItems] = var1;
      ++this.numOfItems;
      this.repaint();
      return this.numOfItems - 1;
   }

   public int append(Image var1) {
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).append((Item)(new ImageItem((String)null, var1, 0, (String)null)));
      }

      return this.append((Item)(new ImageItem((String)null, var1, 0, (String)null)));
   }

   public int append(String var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
            ((FormUI)this.ui).append((Item)(new StringItem((String)null, var1)));
         }

         return this.append((Item)(new StringItem((String)null, var1)));
      }
   }

   public void delete(int var1) {
      this.verifyItemNum(var1);
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).delete(var1);
      }

      this.items[var1].setOwner((Screen)null);
      System.arraycopy(this.items, var1 + 1, this.items, var1, this.numOfItems - var1 - 1);
      --this.numOfItems;
      this.repaint();
   }

   public void deleteAll() {
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).deleteAll();
      }

      for(int var1 = 0; var1 < this.numOfItems; ++var1) {
         this.items[var1].setOwner((Screen)null);
      }

      this.numOfItems = 0;
      this.repaint();
   }

   public Item get(int var1) {
      this.verifyItemNum(var1);
      return this.items[var1];
   }

   public int getHeight() {
      return super.getHeight();
   }

   public int getWidth() {
      return super.getWidth();
   }

   public void insert(int var1, Item var2) {
      if (var1 != this.numOfItems) {
         this.verifyItemNum(var1);
      }

      this.verifyItem(var2);
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).insert(var1, var2);
      }

      if (this.numOfItems + 1 == this.items.length) {
         Item[] var3 = new Item[this.numOfItems + 4];
         System.arraycopy(this.items, 0, var3, 0, this.numOfItems);
         this.items = var3;
      }

      Item[] var10002 = this.items;
      System.arraycopy(var10002, var1, var10002, var1 + 1, this.numOfItems - var1);
      this.items[var1] = var2;
      this.items[var1].setOwner(this);
      ++this.numOfItems;
      this.repaint();
   }

   public void set(int var1, Item var2) {
      this.verifyItemNum(var1);
      this.verifyItem(var2);
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidFormUI")) {
         ((FormUI)this.ui).set(var1, var2);
      }

      this.items[var1].setOwner((Screen)null);
      this.items[var1] = var2;
      this.items[var1].setOwner(this);
      this.repaint();
   }

   public void setItemStateListener(ItemStateListener var1) {
      this.itemStateListener = var1;
   }

   public int size() {
      return this.numOfItems;
   }

   int paintContent(Graphics var1) {
      int var2 = 0;

      for(int var4 = 0; var4 < this.numOfItems; ++var4) {
         int var3 = this.items[var4].paint(var1);
         var1.translate(0, var3);
         var2 += var3;
      }

      var1.translate(0, -var2);
      return var2;
   }

   void fireItemStateListener(Item var1) {
      if (this.itemStateListener != null) {
         this.itemStateListener.itemStateChanged(var1);
      }

   }

   public void fireItemStateListener() {
      if (this.focusItemIndex >= 0 && this.focusItemIndex < this.items.length) {
         this.fireItemStateListener(this.items[this.focusItemIndex]);
      }

   }

   void hideNotify() {
      super.hideNotify();

      for(int var1 = 0; var1 < this.numOfItems; ++var1) {
         if (this.items[var1].isFocusable() && this.items[var1].hasFocus()) {
            this.items[var1].setFocus(false);
            this.focusItemIndex = -2;
            return;
         }
      }

   }

   void keyPressed(int var1) {
      if (this.focusItemIndex != -1) {
         if (Display.getGameAction(var1) == 8) {
            this.items[this.focusItemIndex].select();
            this.fireItemStateListener();
         } else {
            this.items[this.focusItemIndex].keyPressed(var1);
         }
      }

      super.keyPressed(var1);
   }

   void showNotify() {
      super.showNotify();
      if (this.focusItemIndex == -2) {
         this.focusItemIndex = -1;

         for(int var1 = 0; var1 < this.numOfItems; ++var1) {
            if (this.items[var1].isFocusable()) {
               this.items[var1].setFocus(true);
               this.focusItemIndex = var1;
               break;
            }
         }
      }

      if (this.focusItemIndex >= 0) {
         int var3;
         int var2 = (var3 = this.getHeightToItem(this.focusItemIndex)) + this.items[this.focusItemIndex].getHeight();
         if (this.viewPortY > var3) {
            this.viewPortY = var3;
         } else {
            if (this.viewPortY + this.viewPortHeight < var2) {
               this.viewPortY = var2 - this.viewPortHeight;
            }

         }
      }
   }

   int traverse(int var1, int var2, int var3) {
      if (this.numOfItems == 0) {
         return 0;
      } else {
         if (var1 == 1) {
            int var6 = this.getTopVisibleIndex(var2);
            int var5;
            int var7;
            if (this.focusItemIndex == -1) {
               var5 = var6;
               var7 = this.getHeightToItem(var6);
               var7 = this.items[var6].traverse(var1, var2 - var7, var3 - var7, false);
            } else {
               var5 = this.focusItemIndex;
               var7 = this.getHeightToItem(var5);
               var7 = this.items[var5].traverse(var1, var2 - var7, var3 - var7, true);
            }

            if (var7 != Integer.MAX_VALUE) {
               if (this.focusItemIndex == -1 && this.items[var5].isFocusable()) {
                  this.items[var5].setFocus(true);
                  this.focusItemIndex = var5;
               }

               return var7;
            }

            if (var5 > 0) {
               --var5;

               while(var5 >= var6) {
                  if (this.items[var5].isFocusable()) {
                     if (this.focusItemIndex != -1) {
                        this.items[this.focusItemIndex].setFocus(false);
                     }

                     this.items[var5].setFocus(true);
                     this.focusItemIndex = var5;
                     var7 = this.getHeightToItem(var5);
                     if ((var7 = this.items[var5].traverse(var1, var2 - var7, var3 - var7, false)) == Integer.MAX_VALUE) {
                        return 0;
                     }

                     return var7;
                  }

                  --var5;
               }

               var7 = this.getHeightToItem(var6);
               if ((var7 = this.items[var6].traverse(var1, var2 - var7, var3 - var7, false)) != Integer.MAX_VALUE) {
                  var6 = this.getTopVisibleIndex(var3 + var7);
                  if (this.focusItemIndex != -1 && this.focusItemIndex > var6) {
                     this.items[this.focusItemIndex].setFocus(false);
                     this.focusItemIndex = -1;
                  }

                  return var7;
               }
            }
         }

         if (var1 == 6) {
            int var23 = this.getBottomVisibleIndex(var3);
            int var14;
            int var21;
            if (this.focusItemIndex == -1) {
               var21 = var23;
               var14 = this.getHeightToItem(var23);
               var14 = this.items[var23].traverse(var1, var2 - var14, var3 - var14, false);
            } else {
               var21 = this.focusItemIndex;
               var14 = this.getHeightToItem(var21);
               var14 = this.items[var21].traverse(var1, var2 - var14, var3 - var14, true);
            }

            if (var14 != Integer.MAX_VALUE) {
               if (this.focusItemIndex == -1 && this.items[var21].isFocusable()) {
                  this.items[var21].setFocus(true);
                  this.focusItemIndex = var21;
               }

               return var14;
            }

            if (var21 < this.numOfItems - 1) {
               ++var21;

               while(var21 <= var23) {
                  if (this.items[var21].isFocusable()) {
                     if (this.focusItemIndex != -1) {
                        this.items[this.focusItemIndex].setFocus(false);
                     }

                     this.items[var21].setFocus(true);
                     this.focusItemIndex = var21;
                     var14 = this.getHeightToItem(var21);
                     if ((var14 = this.items[var21].traverse(var1, var2 - var14, var3 - var14, false)) == Integer.MAX_VALUE) {
                        return 0;
                     }

                     return var14;
                  }

                  ++var21;
               }

               var14 = this.getHeightToItem(var23);
               if ((var14 = this.items[var23].traverse(var1, var2 - var14, var3 - var14, false)) != Integer.MAX_VALUE) {
                  var23 = this.getTopVisibleIndex(var2 + var14);
                  if (this.focusItemIndex != -1 && this.focusItemIndex < var23) {
                     this.items[this.focusItemIndex].setFocus(false);
                     this.focusItemIndex = -1;
                  }

                  return var14;
               }
            }
         }

         return 0;
      }
   }

   private int getTopVisibleIndex(int var1) {
      int var2 = 0;

      for(int var3 = 0; var3 < this.numOfItems; ++var3) {
         if ((var2 += this.items[var3].getHeight()) >= var1) {
            return var3;
         }
      }

      return this.numOfItems - 1;
   }

   private int getBottomVisibleIndex(int var1) {
      int var2 = 0;

      for(int var3 = 0; var3 < this.numOfItems; ++var3) {
         if ((var2 += this.items[var3].getHeight()) > var1) {
            return var3;
         }
      }

      return this.numOfItems - 1;
   }

   private int getHeightToItem(int var1) {
      int var2 = 0;

      for(int var3 = 0; var3 < var1; ++var3) {
         var2 += this.items[var3].getHeight();
      }

      return var2;
   }

   private void verifyItem(Item var1) {
      if (var1 == null) {
         throw new NullPointerException("item is null");
      } else if (var1.getOwner() != null) {
         throw new IllegalStateException("item is already owned");
      } else {
         var1.setOwner(this);
      }
   }

   private void verifyItemNum(int var1) {
      if (var1 < 0 || var1 >= this.numOfItems) {
         throw new IndexOutOfBoundsException("item number is outside range of Form");
      }
   }

   Vector getCommands() {
      Vector var1 = super.getCommands();
      if (this.focusItemIndex < 0) {
         return var1;
      } else {
         Item var2;
         Vector var3;
         if ((var3 = (var2 = this.items[this.focusItemIndex]).commands).isEmpty()) {
            return var1;
         } else {
            Vector var4 = new Vector();

            for(int var5 = 0; var5 < var1.size(); ++var5) {
               var4.add(var1.elementAt(var5));
            }

            for(int var7 = 0; var7 < var3.size(); ++var7) {
               Command var6 = ((Command)var3.elementAt(var7)).getItemCommand(var2);
               var4.add(var6);
            }

            return var4;
         }
      }
   }
}
