package org.microemu.midp.media;

import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;

public abstract class BasicPlayer implements Player {
   public static String CONTROL_TYPE = "ToneControl";
   private int a;
   private int b;
   private TimeBase c;
   private Vector d;

   public BasicPlayer() {
      this.setListenersVector(new Vector());
      this.setLoopCount(0);
      this.setState(100);
   }

   public synchronized void addPlayerListener(PlayerListener var1) {
      this.getListenersVector().add(var1);
   }

   public void removePlayerListener(PlayerListener var1) {
      Enumeration var2 = this.getListenersVector().elements();

      while(var2.hasMoreElements()) {
         PlayerListener var3;
         if ((var3 = (PlayerListener)var2.nextElement()) == var1) {
            this.getListenersVector().remove(var3);
            return;
         }
      }

   }

   public int getState() {
      return this.a;
   }

   public synchronized void setState(int var1) {
      this.a = var1;
   }

   public long getDuration() {
      return 0L;
   }

   public long getMediaTime() {
      return 0L;
   }

   public TimeBase getTimeBase() {
      return this.c;
   }

   public synchronized void setTimeBase(TimeBase var1) {
      this.c = var1;
   }

   public void deallocate() {
   }

   public void prefetch() {
   }

   public void realize() {
   }

   public synchronized void setLoopCount(int var1) {
      this.b = var1;
   }

   protected int getLoopCount() {
      return this.b;
   }

   public synchronized long setMediaTime(long var1) {
      return 0L;
   }

   protected Vector getListenersVector() {
      return this.d;
   }

   protected synchronized void setListenersVector(Vector var1) {
      this.d = var1;
   }

   public synchronized void start() {
      this.setState(400);
   }

   public synchronized void stop() {
      this.setState(300);
   }
}
