package javax.microedition.lcdui;

import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.CommandUI;

public class Command {
   public static final int SCREEN = 1;
   public static final int BACK = 2;
   public static final int CANCEL = 3;
   public static final int OK = 4;
   public static final int HELP = 5;
   public static final int STOP = 6;
   public static final int EXIT = 7;
   public static final int ITEM = 8;
   private Command originalCommand;
   private Item focusedItem;
   private Command itemCommand;
   String label;
   int commandType;
   int priority;
   CommandUI ui;

   public Command(String var1, int var2, int var3) {
      this.label = var1;
      this.commandType = var2;
      this.priority = var3;
      this.ui = DeviceFactory.getDevice().getUIFactory().createCommandUI(this);
   }

   public Command(String var1, String var2, int var3, int var4) {
      this(var1, var3, var4);
   }

   public int getCommandType() {
      return this.commandType;
   }

   public String getLabel() {
      return this.label;
   }

   public String getLongLabel() {
      return this.label;
   }

   public int getPriority() {
      return this.priority;
   }

   public void setImage(Image var1) {
      this.ui.setImage(var1);
   }

   public Item getFocusedItem() {
      if (this.isRegularCommand()) {
         throw new IllegalStateException();
      } else {
         return this.focusedItem;
      }
   }

   Command getItemCommand(Item var1) {
      if (!this.isRegularCommand()) {
         throw new IllegalStateException();
      } else if (var1 == null) {
         throw new NullPointerException();
      } else {
         if (this.itemCommand == null) {
            this.itemCommand = new Command(this.getLabel(), 8, this.getPriority());
            this.itemCommand.originalCommand = this;
         }

         this.itemCommand.focusedItem = var1;
         return this.itemCommand;
      }
   }

   public Command getOriginalCommand() {
      if (this.isRegularCommand()) {
         throw new IllegalStateException();
      } else {
         return this.originalCommand;
      }
   }

   public boolean isRegularCommand() {
      return this.originalCommand == null;
   }
}
