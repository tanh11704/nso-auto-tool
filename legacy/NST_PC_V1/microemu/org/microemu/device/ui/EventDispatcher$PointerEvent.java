package org.microemu.device.ui;

public final class EventDispatcher$PointerEvent extends EventDispatcher$Event {
   public static final short POINTER_PRESSED = 0;
   public static final short POINTER_RELEASED = 1;
   public static final short POINTER_DRAGGED = 2;
   private Runnable b;
   private short c;
   private int d;
   private int e;

   public EventDispatcher$PointerEvent(EventDispatcher var1, Runnable var2, short var3, int var4, int var5) {
      super(var1);
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
   }

   public final void run() {
      this.b.run();
   }

   static short a(EventDispatcher$PointerEvent var0) {
      return var0.c;
   }

   static int a(EventDispatcher$PointerEvent var0, int var1) {
      return var0.d = var1;
   }

   static int b(EventDispatcher$PointerEvent var0) {
      return var0.d;
   }

   static int b(EventDispatcher$PointerEvent var0, int var1) {
      return var0.e = var1;
   }

   static int c(EventDispatcher$PointerEvent var0) {
      return var0.e;
   }
}
