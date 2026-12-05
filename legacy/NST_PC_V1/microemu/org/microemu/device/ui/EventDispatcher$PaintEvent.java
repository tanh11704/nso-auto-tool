package org.microemu.device.ui;

import org.microemu.device.DeviceFactory;

public final class EventDispatcher$PaintEvent extends EventDispatcher$Event {
   private int b = -1;
   private int c = -1;
   private int d = -1;
   private int e = -1;

   public EventDispatcher$PaintEvent(EventDispatcher var1, int var2, int var3, int var4, int var5) {
      super(var1);
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
   }

   public final void run() {
      DeviceFactory.getDevice().getDeviceDisplay().repaint(this.b, this.c, this.d, this.e);
   }

   public final void merge(EventDispatcher$PaintEvent var1) {
      int var2 = this.b + this.d;
      int var3 = this.c + this.e;
      this.b = Math.min(this.b, var1.b);
      var2 = Math.max(var2, var1.b + var1.d);
      this.c = Math.min(this.c, var1.c);
      var3 = Math.max(var3, var1.c + var1.e);
      this.d = var2 - this.b;
      this.e = var3 - this.c;
   }
}
