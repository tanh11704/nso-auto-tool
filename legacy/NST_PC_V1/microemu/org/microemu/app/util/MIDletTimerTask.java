package org.microemu.app.util;

import java.util.TimerTask;

public abstract class MIDletTimerTask extends TimerTask {
   MIDletTimer a;
   long b = -1L;
   long c;
   boolean d = false;

   public boolean cancel() {
      if (this.a == null) {
         return false;
      } else {
         synchronized(this.a.a) {
            if (this.b == -1L) {
               return false;
            } else if (this.d) {
               return false;
            } else {
               this.a.a.remove(this);
               return true;
            }
         }
      }
   }

   public long scheduledExecutionTime() {
      return this.b;
   }
}
