package javax.microedition.lcdui;

import java.util.Vector;
import org.microemu.device.DeviceFactory;

public abstract class Item {
   static final int OUTOFITEM = Integer.MAX_VALUE;
   public static final int LAYOUT_DEFAULT = 0;
   public static final int LAYOUT_LEFT = 1;
   public static final int LAYOUT_RIGHT = 2;
   public static final int LAYOUT_CENTER = 3;
   public static final int LAYOUT_TOP = 16;
   public static final int LAYOUT_BOTTOM = 32;
   public static final int LAYOUT_VCENTER = 48;
   public static final int LAYOUT_NEWLINE_BEFORE = 256;
   public static final int LAYOUT_NEWLINE_AFTER = 512;
   public static final int LAYOUT_SHRINK = 1024;
   public static final int LAYOUT_EXPAND = 2048;
   public static final int LAYOUT_VSHRINK = 4096;
   public static final int LAYOUT_VEXPAND = 8192;
   public static final int LAYOUT_2 = 16384;
   public static final int PLAIN = 0;
   public static final int HYPERLINK = 1;
   public static final int BUTTON = 2;
   .w labelComponent;
   public Screen owner = null;
   private boolean focus = false;
   int layout;
   Vector commands;
   Command defaultCommand;
   ItemCommandListener commandListener;
   private int prefWidth;
   private int prefHeight;

   public Item(String var1) {
      this.labelComponent = new .w(var1);
      this.commands = new Vector();
   }

   public void addCommand(Command var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         if (!this.commands.contains(var1)) {
            boolean var2 = false;

            for(int var3 = 0; var3 < this.commands.size(); ++var3) {
               if (var1.getPriority() < ((Command)this.commands.elementAt(var3)).getPriority()) {
                  this.commands.insertElementAt(var1, var3);
                  var2 = true;
                  break;
               }
            }

            if (!var2) {
               this.commands.addElement(var1);
            }

            this.repaintOwner();
         }

      }
   }

   public String getLabel() {
      return this.labelComponent.a;
   }

   public int getLayout() {
      return this.layout;
   }

   public int getMinimumHeight() {
      return this.labelComponent != null ? this.labelComponent.b() : 0;
   }

   public int getMinimumWidth() {
      return this.getMaximumWidth();
   }

   public int getPreferredHeight() {
      int var1 = this.prefHeight;
      int var2 = this.getMinimumHeight();
      int var3 = this.getMaximumHeight();
      if (var1 == -1) {
         return var2;
      } else {
         if (var1 < var2) {
            var1 = var2;
         } else if (var1 > var3) {
            var1 = var3;
         }

         return var1;
      }
   }

   public int getPreferredWidth() {
      int var1 = this.prefWidth;
      int var2 = this.getMinimumWidth();
      int var3 = this.getMaximumWidth();
      if (var1 == -1) {
         return var3;
      } else {
         if (var1 < var2) {
            var1 = var2;
         } else if (var1 > var3) {
            var1 = var3;
         }

         return var1;
      }
   }

   public void notifyStateChanged() {
      Screen var1;
      if ((var1 = this.getOwner()) != null && var1 instanceof Form) {
         Form var2;
         (var2 = (Form)var1).fireItemStateListener(this);
      }

   }

   public void removeCommand(Command var1) {
      this.commands.removeElement(var1);
      if (this.defaultCommand == var1) {
         this.defaultCommand = null;
      }

      this.repaintOwner();
   }

   public void setDefaultCommand(Command var1) {
      this.defaultCommand = var1;
      if (var1 != null) {
         if (this.commands.contains(var1)) {
            this.addCommand(var1);
         } else {
            this.repaintOwner();
         }
      } else {
         this.repaintOwner();
      }
   }

   public void setItemCommandListener(ItemCommandListener var1) {
      this.commandListener = var1;
   }

   public void setLabel(String var1) {
      this.labelComponent.a(var1);
      this.repaint();
   }

   public void setLayout(int var1) {
      if (((var1 & 1024) == 0 || (var1 & 2048) == 0) && ((var1 & 4096) == 0 || (var1 & 8192) == 0)) {
         this.layout = var1;
         this.repaint();
      } else {
         throw new IllegalArgumentException("Bad combination of layout policies");
      }
   }

   public void setPreferredSize(int var1, int var2) {
      if (var1 >= -1 && var2 >= -1) {
         this.prefWidth = var1;
         this.prefHeight = var2;
         this.repaint();
      } else {
         throw new IllegalArgumentException();
      }
   }

   void repaintOwner() {
      Screen var1;
      if ((var1 = this.getOwner()) != null) {
         var1.repaint();
      }

   }

   protected int getHeight() {
      return this.labelComponent.b();
   }

   boolean isFocusable() {
      return false;
   }

   void keyPressed(int var1) {
   }

   protected abstract int paint(Graphics var1);

   void paintContent(Graphics var1) {
      this.labelComponent.a(var1);
   }

   public void repaint() {
      if (this.owner != null) {
         this.owner.repaint();
      }

   }

   boolean hasFocus() {
      return this.focus;
   }

   void setFocus(boolean var1) {
      this.focus = var1;
   }

   public Screen getOwner() {
      return this.owner;
   }

   void setOwner(Screen var1) {
      this.owner = var1;
      if (var1 == null) {
         this.setFocus(false);
      }

   }

   boolean select() {
      if (this.defaultCommand != null && this.commandListener != null) {
         this.commandListener.commandAction(this.defaultCommand, this);
         return true;
      } else {
         return false;
      }
   }

   int traverse(int var1, int var2, int var3, boolean var4) {
      return 0;
   }

   int getMaximumHeight() {
      return this.owner != null ? this.owner.getHeight() * 10 : DeviceFactory.getDevice().getDeviceDisplay().getHeight() * 10;
   }

   int getMaximumWidth() {
      return this.owner != null ? this.owner.getWidth() - 3 : DeviceFactory.getDevice().getDeviceDisplay().getWidth() - 3;
   }

   public ItemCommandListener getItemCommandListener() {
      return this.commandListener;
   }
}
