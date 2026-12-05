package org.microemu.device.ui;

public final class EventDispatcher$HideNotifyEvent extends EventDispatcher$Event {
   private Runnable b;

   public EventDispatcher$HideNotifyEvent(EventDispatcher var1, Runnable var2) {
      super(var1);
      this.b = var2;
   }

   public final void run() {
      this.b.run();
   }
}
