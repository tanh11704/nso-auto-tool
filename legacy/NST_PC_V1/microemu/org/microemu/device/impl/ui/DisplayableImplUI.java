package org.microemu.device.impl.ui;

import java.util.Vector;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.ui.CommandUI;
import org.microemu.device.ui.DisplayableUI;

public class DisplayableImplUI implements DisplayableUI {
   protected Displayable displayable;
   private Vector a = new Vector();

   public DisplayableImplUI(Displayable var1) {
      this.displayable = var1;
   }

   public void addCommandUI(CommandUI var1) {
      for(int var2 = 0; var2 < this.a.size(); ++var2) {
         if (var1 == (CommandUI)this.a.elementAt(var2)) {
            return;
         }
      }

      boolean var4 = false;

      for(int var3 = 0; var3 < this.a.size(); ++var3) {
         if (var1.getCommand().getPriority() < ((CommandUI)this.a.elementAt(var3)).getCommand().getPriority()) {
            this.a.insertElementAt(var1, var3);
            var4 = true;
            break;
         }
      }

      if (!var4) {
         this.a.addElement(var1);
      }

      if (this.displayable.isShown()) {
         this.a();
      }

   }

   public void removeCommandUI(CommandUI var1) {
      this.a.removeElement(var1);
      if (this.displayable.isShown()) {
         this.a();
      }

   }

   public void setCommandListener(CommandListener var1) {
   }

   public void hideNotify() {
   }

   public void showNotify() {
      this.a();
   }

   public void invalidate() {
   }

   public Vector getCommandsUI() {
      return this.a;
   }

   private void a() {
      CommandManager.getInstance().updateCommands(this.getCommandsUI());
      MIDletAccess var1;
      if ((var1 = MIDletBridge.getMIDletAccess()) != null) {
         DisplayAccess var2;
         if ((var2 = var1.getDisplayAccess()) != null) {
            var2.repaint();
         }
      }
   }
}
