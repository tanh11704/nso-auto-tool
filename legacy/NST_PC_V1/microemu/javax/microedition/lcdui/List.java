package javax.microedition.lcdui;

import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.ListUI;

public class List extends Screen implements Choice {
   public static final Command SELECT_COMMAND = new Command("", 1, 0);
   ChoiceGroup choiceGroup;
   private Command selCommand;
   private int initialPressedItem;

   public List(String var1, int var2) {
      super(var1);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createListUI(this));
      if (var2 != 3 && var2 != 2 && var2 != 1) {
         throw new IllegalArgumentException("Illegal list type");
      } else {
         if (var2 == 3) {
            this.choiceGroup = new ChoiceGroup((String)null, 3, false);
         } else {
            this.choiceGroup = new ChoiceGroup((String)null, var2);
         }

         this.choiceGroup.setOwner(this);
         this.choiceGroup.setFocus(true);
         this.selCommand = SELECT_COMMAND;
         this.initialPressedItem = -1;
      }
   }

   public List(String var1, int var2, String[] var3, Image[] var4) {
      super(var1);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createListUI(this));
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI")) {
         for(int var5 = 0; var5 < var3.length; ++var5) {
            if (var4 == null) {
               this.append(var3[var5], (Image)null);
            } else {
               this.append(var3[var5], var4[var5]);
            }
         }

         this.choiceGroup = new ChoiceGroup((String)null, var2, var3, var4, false);
      } else if (var2 == 3) {
         this.choiceGroup = new ChoiceGroup((String)null, 3, var3, var4, false);

         for(int var6 = 0; var6 < this.size(); ++var6) {
            this.set(var6, this.getString(var6), (Image)null);
         }
      } else {
         this.choiceGroup = new ChoiceGroup((String)null, var2, var3, var4);
      }

      this.choiceGroup.setOwner(this);
      this.choiceGroup.setFocus(true);
      this.selCommand = SELECT_COMMAND;
      this.initialPressedItem = -1;
   }

   public int append(String var1, Image var2) {
      return this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI") ? ((ListUI)this.ui).append(var1, var2) : this.choiceGroup.append(var1, var2);
   }

   public void delete(int var1) {
      this.choiceGroup.delete(var1);
   }

   public void deleteAll() {
      this.choiceGroup.deleteAll();
   }

   public int getFitPolicy() {
      return this.choiceGroup.getFitPolicy();
   }

   public Font getFont(int var1) {
      return this.choiceGroup.getFont(var1);
   }

   public Image getImage(int var1) {
      return this.choiceGroup.getImage(var1);
   }

   public int getSelectedFlags(boolean[] var1) {
      return this.choiceGroup.getSelectedFlags(var1);
   }

   public int getSelectedIndex() {
      return this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI") ? ((ListUI)this.ui).getSelectedIndex() : this.choiceGroup.getSelectedIndex();
   }

   public String getString(int var1) {
      return this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI") ? ((ListUI)this.ui).getString(var1) : this.choiceGroup.getString(var1);
   }

   public void insert(int var1, String var2, Image var3) {
      this.choiceGroup.insert(var1, var2, var3);
   }

   public boolean isSelected(int var1) {
      return this.choiceGroup.isSelected(var1);
   }

   public void removeCommand(Command var1) {
      super.removeCommand(var1);
   }

   public void set(int var1, String var2, Image var3) {
      this.choiceGroup.set(var1, var2, var3);
   }

   public void setFitPolicy(int var1) {
      this.choiceGroup.setFitPolicy(var1);
   }

   public void setFont(int var1, Font var2) {
      this.choiceGroup.setFont(var1, var2);
   }

   public void setSelectCommand(Command var1) {
      this.selCommand = var1;
      ((ListUI)this.ui).setSelectCommand(var1);
   }

   public void setSelectedFlags(boolean[] var1) {
      this.choiceGroup.setSelectedFlags(var1);
   }

   public void setSelectedIndex(int var1, boolean var2) {
      this.choiceGroup.setSelectedIndex(var1, var2);
   }

   public void setTicker(Ticker var1) {
      super.setTicker(var1);
   }

   public void setTitle(String var1) {
      super.setTitle(var1);
   }

   void keyPressed(int var1) {
      if (Display.getGameAction(var1) == 8 && this.choiceGroup.select() && super.getCommandListener() != null && this.choiceGroup.choiceType == 3) {
         super.getCommandListener().commandAction(this.selCommand, this);
      } else {
         super.keyPressed(var1);
      }
   }

   void pointerPressed(int var1, int var2) {
      Ticker var3;
      if ((var3 = this.getTicker()) != null) {
         var2 -= var3.getHeight();
      }

      .w var7 = new .w(this.getTitle());
      var2 -= var7.b();
      --var2;
      if (var2 >= 0 && var2 < this.viewPortHeight && (var1 = this.choiceGroup.getItemIndexAt(var1, var2 + this.viewPortY)) != -1) {
         if (this.choiceGroup.choiceType == 2) {
            this.setSelectedIndex(var1, !this.isSelected(var1));
         } else {
            this.setSelectedIndex(var1, true);
         }

         this.initialPressedItem = var1;
      }

   }

   void pointerReleased(int var1, int var2) {
      Ticker var3;
      if ((var3 = this.getTicker()) != null) {
         var2 -= var3.getHeight();
      }

      .w var7 = new .w(this.getTitle());
      var2 -= var7.b();
      --var2;
      if (var2 >= 0 && var2 < this.viewPortHeight && this.choiceGroup.choiceType == 3 && (var1 = this.choiceGroup.getItemIndexAt(var1, var2 + this.viewPortY)) != -1 && var1 == this.initialPressedItem && super.getCommandListener() != null && this.choiceGroup.choiceType == 3) {
         super.getCommandListener().commandAction(SELECT_COMMAND, this);
      }

   }

   int paintContent(Graphics var1) {
      return this.choiceGroup.paint(var1);
   }

   public int size() {
      return this.choiceGroup.size();
   }

   void showNotify() {
      super.showNotify();
      if (!this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidListUI")) {
         int var1 = this.getSelectedIndex();
         int var2;
         int var3 = var2 = this.choiceGroup.getHeightToItem(var1);
         if (var1 >= 0) {
            var3 = var2 + this.choiceGroup.getItemHeight(var1);
         }

         if (this.viewPortY > var2) {
            this.viewPortY = var2;
            return;
         }

         if (this.viewPortY + this.viewPortHeight < var3) {
            this.viewPortY = var3 - this.viewPortHeight;
         }
      }

   }

   int traverse(int var1, int var2, int var3) {
      int var4;
      return (var4 = this.choiceGroup.traverse(var1, var2, var3, true)) == Integer.MAX_VALUE ? 0 : var4;
   }
}
