package org.microemu.app.ui.noui;

import java.awt.Graphics;
import org.microemu.DisplayAccess;
import org.microemu.DisplayComponent;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEMutableImage;

public class NoUiDisplayComponent implements DisplayComponent {
   private J2SEMutableImage a = null;
   private DisplayRepaintListener b;

   public void addDisplayRepaintListener(DisplayRepaintListener var1) {
      this.b = var1;
   }

   public void removeDisplayRepaintListener(DisplayRepaintListener var1) {
      if (this.b == var1) {
         this.b = null;
      }

   }

   public MutableImage getDisplayImage() {
      return this.a;
   }

   public void repaintRequest(int var1, int var2, int var3, int var4) {
      MIDletAccess var5;
      if ((var5 = MIDletBridge.getMIDletAccess()) != null) {
         DisplayAccess var8;
         if ((var8 = var5.getDisplayAccess()) != null) {
            if (var8.getCurrent() != null) {
               Device var9;
               if ((var9 = DeviceFactory.getDevice()) != null) {
                  if (this.a == null) {
                     this.a = new J2SEMutableImage(var9.getDeviceDisplay().getFullWidth(), var9.getDeviceDisplay().getFullHeight());
                  }

                  Graphics var6 = this.a.getImage().getGraphics();
                  J2SEDeviceDisplay var10;
                  if (!(var10 = (J2SEDeviceDisplay)var9.getDeviceDisplay()).isFullScreenMode()) {
                     var10.paintControls(var6);
                  }

                  var10.paintDisplayable(var6, var1, var2, var3, var4);
                  J2SEMutableImage var7 = this.a;
                  if (this.b != null) {
                     this.b.repaintInvoked(var7);
                  }
               }

            }
         }
      }
   }
}
