package org.microemu.device.ui;

public class EventDispatcher implements Runnable {
   public static final String EVENT_DISPATCHER_NAME = "event-thread";
   public static int maxFps = -1;
   private volatile boolean a = false;
   private EventDispatcher$Event b = null;
   private EventDispatcher$Event c = null;
   private EventDispatcher$PaintEvent d = null;
   private EventDispatcher$PointerEvent e = null;
   private Object f = new Object();
   private long g = 0L;

   public void run() {
      while(!this.a) {
         EventDispatcher$Event var1 = null;
         synchronized(this) {
            if (this.b != null) {
               var1 = this.b;
               long var3;
               if (maxFps > 0 && var1 instanceof EventDispatcher$PaintEvent && (var3 = System.currentTimeMillis() - this.g) < (long)(1000 / maxFps)) {
                  var1 = null;

                  try {
                     this.wait((long)(1000 / maxFps) - var3);
                  } catch (InterruptedException var7) {
                  }
               }

               if (var1 != null) {
                  this.b = var1.a;
                  if (this.b == null) {
                     this.c = null;
                  }

                  if (var1 instanceof EventDispatcher$PointerEvent && EventDispatcher$PointerEvent.a((EventDispatcher$PointerEvent)var1) == 2) {
                     this.e = null;
                  }
               }
            } else {
               try {
                  this.wait();
               } catch (InterruptedException var6) {
               }
            }
         }

         if (var1 != null) {
            if (var1 instanceof EventDispatcher$PaintEvent) {
               synchronized(this.f) {
                  this.d = null;
                  this.g = System.currentTimeMillis();
                  this.post(var1);
                  this.f.notifyAll();
               }
            } else {
               this.post(var1);
            }
         }
      }

   }

   public final void cancel() {
      this.a = true;
      synchronized(this) {
         this.notify();
      }
   }

   public void put(EventDispatcher$Event var1) {
      synchronized(this) {
         if (var1 instanceof EventDispatcher$PaintEvent && this.d != null) {
            this.d.merge((EventDispatcher$PaintEvent)var1);
         } else if (var1 instanceof EventDispatcher$PointerEvent && this.e != null && EventDispatcher$PointerEvent.a((EventDispatcher$PointerEvent)var1) == 2) {
            EventDispatcher$PointerEvent.a(this.e, EventDispatcher$PointerEvent.b((EventDispatcher$PointerEvent)var1));
            EventDispatcher$PointerEvent.b(this.e, EventDispatcher$PointerEvent.c((EventDispatcher$PointerEvent)var1));
         } else {
            if (var1 instanceof EventDispatcher$PaintEvent) {
               this.d = (EventDispatcher$PaintEvent)var1;
            }

            if (var1 instanceof EventDispatcher$PointerEvent && EventDispatcher$PointerEvent.a((EventDispatcher$PointerEvent)var1) == 2) {
               this.e = (EventDispatcher$PointerEvent)var1;
            }

            if (this.c != null) {
               this.c.a = var1;
            }

            this.c = var1;
            if (this.b == null) {
               this.b = var1;
            }

            this.notify();
         }

      }
   }

   public void put(Runnable var1) {
      this.put((EventDispatcher$Event)(new .bW(this, var1)));
   }

   public void serviceRepaints() {
      synchronized(this.f) {
         synchronized(this) {
            if (this.d == null) {
               return;
            }
         }

         try {
            this.f.wait();
         } catch (InterruptedException var4) {
         }

      }
   }

   protected void post(EventDispatcher$Event var1) {
      var1.run();
   }
}
