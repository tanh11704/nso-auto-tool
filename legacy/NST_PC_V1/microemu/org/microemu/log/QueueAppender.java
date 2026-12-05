package org.microemu.log;

import java.util.LinkedList;
import java.util.List;

public class QueueAppender implements LoggerAppender {
   private int a;
   private List b = new LinkedList();

   public QueueAppender(int var1) {
      this.a = var1;
   }

   public void append(LoggingEvent var1) {
      this.b.add(var1);
      if (this.b.size() > this.a) {
         this.b.remove(0);
      }

   }

   public LoggingEvent poll() {
      return this.b.size() == 0 ? null : (LoggingEvent)this.b.remove(0);
   }
}
