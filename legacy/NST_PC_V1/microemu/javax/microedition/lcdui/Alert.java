package javax.microedition.lcdui;

import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.AlertUI;

public class Alert extends Screen {
   public static final int FOREVER = -2;
   .v alertContent;
   AlertType type;
   public static final Command DISMISS_COMMAND = new Command("OK", 4, 0);
   public int time;
   public Gauge indicator;
   public static Displayable nextDisplayable;
   static CommandListener defaultListener = new .f();

   public Alert(String var1) {
      this(var1, (String)null, (Image)null, (AlertType)null);
   }

   public Alert(String var1, String var2, Image var3, AlertType var4) {
      super(var1);
      super.setUI(DeviceFactory.getDevice().getUIFactory().createAlertUI(this));
      this.setTimeout(this.getDefaultTimeout());
      this.setString(var2);
      this.setImage(var3);
      this.setType(var4);
      super.addCommand(DISMISS_COMMAND);
      super.setCommandListener(defaultListener);
   }

   public void addCommand(Command var1) {
      if (var1 != DISMISS_COMMAND) {
         super.addCommand(var1);
         super.removeCommand(DISMISS_COMMAND);
      }
   }

   public void removeCommand(Command var1) {
      if (var1 != DISMISS_COMMAND) {
         super.removeCommand(var1);
         if (this.getCommands().size() == 0) {
            super.addCommand(DISMISS_COMMAND);
         }

      }
   }

   public int getDefaultTimeout() {
      return -2;
   }

   public String getString() {
      return this.alertContent.d.a;
   }

   public int getTimeout() {
      return this.time;
   }

   public AlertType getType() {
      return this.type;
   }

   public void setType(AlertType var1) {
      this.type = var1;
      this.repaint();
   }

   public void setCommandListener(CommandListener var1) {
      if (var1 == null) {
         var1 = defaultListener;
      }

      super.setCommandListener(var1);
   }

   public Image getImage() {
      return this.alertContent.c;
   }

   public void setImage(Image var1) {
      if (this.alertContent == null) {
         this.alertContent = new .v((String)null, var1, (String)null);
      }

      if (var1 != null && var1.isMutable()) {
         var1 = Image.createImage(var1);
      }

      this.alertContent.a(var1);
      this.repaint();
   }

   public Gauge getIndicator() {
      return this.indicator;
   }

   public void setIndicator(Gauge var1) {
      if (var1 == null) {
         if (this.indicator != null) {
            this.indicator.setOwner((Screen)null);
         }

         this.indicator = null;
         this.repaint();
      } else if (var1.getLayout() == 0 && var1.getLabel() == null && var1.prefHeight == -1 && var1.prefWidth == -1 && var1.commandListener == null && !var1.isInteractive() && var1.getOwner() == null && var1.commands.isEmpty()) {
         var1.setOwner(this);
         this.indicator = var1;
         this.repaint();
      } else {
         throw new IllegalArgumentException("This gauge cannot be added to an Alert");
      }
   }

   public void setString(String var1) {
      if (this.ui.getClass().getName().equals("org.microemu.android.device.ui.AndroidAlertUI")) {
         ((AlertUI)this.ui).setString(var1);
      }

      if (this.alertContent == null) {
         this.alertContent = new .v((String)null, (Image)null, var1);
      }

      this.alertContent.a(var1);
      this.repaint();
   }

   public void setTimeout(int var1) {
      if (var1 != -2 && var1 <= 0) {
         throw new IllegalArgumentException();
      } else {
         if (var1 != -2 && this.getCommands().size() > 1) {
            var1 = -2;
         }

         this.time = var1;
      }
   }

   private int getContentHeight() {
      return this.alertContent.getHeight();
   }

   int paintContent(Graphics var1) {
      return this.alertContent.paint(var1);
   }

   void showNotify() {
      super.showNotify();
      this.viewPortY = 0;
   }

   int traverse(int var1, int var2, int var3) {
      Font var4 = Font.getDefaultFont();
      if (var1 == 1 && var2 != 0) {
         return -var4.getHeight();
      } else {
         return var1 == 6 && var3 < this.getContentHeight() ? var4.getHeight() : 0;
      }
   }
}
