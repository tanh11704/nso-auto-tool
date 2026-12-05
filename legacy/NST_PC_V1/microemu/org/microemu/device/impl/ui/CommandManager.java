package org.microemu.device.impl.ui;

import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.ui.CommandUI;

public class CommandManager {
   public static final Command CMD_MENU = new Command("Menu", 7, 0);
   private static final Command a = new Command("Back", 2, 0);
   private static final Command b = new Command("Select", 4, 0);
   private static CommandManager c = new CommandManager();
   private List d = null;
   private Vector e;
   private Displayable f;
   private CommandListener g = new .bO(this);

   private CommandManager() {
   }

   private void b() {
      this.d = new List("Menu", 3);
      this.d.addCommand(a);
      this.d.addCommand(b);
      this.d.setCommandListener(this.g);
   }

   public static CommandManager getInstance() {
      return c;
   }

   public void commandAction(Command var1) {
      if (this.d == null) {
         this.b();
      }

      this.f = MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent();
      MIDletBridge.getMIDletAccess().getDisplayAccess().setCurrent(this.d);
   }

   public void updateCommands(Vector var1) {
      if (this.d == null) {
         this.b();
      }

      Vector var2 = DeviceFactory.getDevice().getSoftButtons();
      int var3 = 0;
      Enumeration var4 = var2.elements();

      while(var4.hasMoreElements()) {
         SoftButton var5;
         if ((var5 = (SoftButton)var4.nextElement()).getType() == 1) {
            var5.setCommand((Command)null);
            ++var3;
         }
      }

      if (var1 != null) {
         Vector var10 = new Vector();

         for(int var6 = 0; var6 < var1.size(); ++var6) {
            var10.addElement((Object)null);
         }

         var4 = var1.elements();

         while(var4.hasMoreElements()) {
            Command var11 = ((CommandUI)var4.nextElement()).getCommand();

            for(int var8 = 0; var8 < var10.size(); ++var8) {
               if (var10.elementAt(var8) == null) {
                  var10.setElementAt(var11, var8);
                  break;
               }

               if (var11.getPriority() < ((Command)var10.elementAt(var8)).getPriority()) {
                  for(int var7 = var10.size() - 1; var7 > var8; --var7) {
                     if (var10.elementAt(var7 - 1) != null) {
                        var10.setElementAt(var10.elementAt(var7 - 1), var7);
                     }
                  }
               }
            }
         }

         if (var10.size() <= var3) {
            a(var2, var10);
         } else {
            var10.insertElementAt(CMD_MENU, 0);
            a(var2, var10);

            while(this.d.size() > 0) {
               this.d.delete(0);
            }

            for(int var12 = 0; var12 < var10.size(); ++var12) {
               this.e = var10;
               this.d.append(((Command)var10.elementAt(var12)).getLabel(), (Image)null);
            }

         }
      }
   }

   private static void a(Vector var0, Vector var1) {
      for(int var2 = 0; var2 < var1.size(); ++var2) {
         Enumeration var3 = var0.elements();

         while(var3.hasMoreElements()) {
            SoftButton var4;
            if ((var4 = (SoftButton)var3.nextElement()).getType() == 1 && var4.getCommand() == null && var4.preferredCommandType((Command)var1.elementAt(var2))) {
               var4.setCommand((Command)var1.elementAt(var2));
               var1.removeElementAt(var2);
               --var2;
               break;
            }
         }
      }

      for(int var6 = 0; var6 < var1.size(); ++var6) {
         Enumeration var8 = var0.elements();

         while(var8.hasMoreElements()) {
            SoftButton var10;
            if ((var10 = (SoftButton)var8.nextElement()).getType() == 1 && var10.getCommand() == null) {
               var10.setCommand((Command)var1.elementAt(var6));
               var1.removeElementAt(var6);
               --var6;
               break;
            }
         }
      }

      Enumeration var7 = var0.elements();

      while(var7.hasMoreElements()) {
         SoftButton var9;
         if ((var9 = (SoftButton)var7.nextElement()).getType() == 1 && var9.getPaintable() == null && var9.getCommand() != null) {
            Enumeration var11 = var0.elements();

            while(var11.hasMoreElements()) {
               SoftButton var5;
               if ((var5 = (SoftButton)var11.nextElement()).getType() == 1 && var5.getPaintable() != null && var5.getCommand() == null) {
                  var5.setCommand(var9.getCommand());
                  break;
               }
            }
         }
      }

   }

   public static List a(CommandManager var0) {
      return var0.d;
   }

   public static void b(CommandManager var0) {
      var0.b();
   }

   public static Displayable c(CommandManager var0) {
      return var0.f;
   }

   public static Command a() {
      return b;
   }

   public static Vector d(CommandManager var0) {
      return var0.e;
   }
}
