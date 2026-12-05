package org.microemu.midp.media.audio;

import javax.microedition.media.Control;
import javax.microedition.media.Manager;
import org.microemu.midp.media.BasicPlayer;
import org.microemu.midp.media.RunnableInterface;

public class PCTonePlayer extends BasicPlayer implements RunnableInterface {
   private PCToneControl a;
   private int b;
   private boolean c;
   private ToneInfo d;

   public PCTonePlayer() {
      try {
         this.a = new PCToneControl();
         this.setTimeBase(new .cc());
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public void close() {
   }

   public String getContentType() {
      return null;
   }

   public synchronized void start() {
      try {
         (new Thread(this)).start();
         super.start();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public synchronized void stop() {
      try {
         this.setRunning(false);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public Control getControl(String var1) {
      return var1.equals(CONTROL_TYPE) ? this.a : null;
   }

   public Control[] getControls() {
      return null;
   }

   public boolean isRunning() {
      return this.c;
   }

   public void setRunning(boolean var1) {
      this.c = var1;
   }

   private byte a() {
      return this.a.sequence[this.b++];
   }

   public void playBlock() {
      byte var1 = this.a();

      while(this.b < this.a.sequence.length && (var1 = this.a()) != -6) {
         if (var1 == -1) {
            Thread.sleep((long)this.d.getSleepDelay());
         } else if (var1 == -7) {
            this.a();
         } else {
            double var2;
            double var4 = (var2 = (double)(var1 - 69)) / (double)12.0F;
            double var6 = (double)440.0F * Math.pow((double)2.0F, var4);
            this.d.setFrequency((int)var6);
            Manager.playTone(this.d.getFrequency(), this.d.getLengthOfTime(), this.d.getVolume());
            Thread.sleep((long)(this.d.getLengthOfTime() + 20));
         }
      }

      if (var1 == -6) {
         this.a();
      }

   }

   public void run() {
      try {
         this.b = 0;
         this.d = new ToneInfo();
         this.setRunning(true);

         while(this.isRunning() && this.b < this.a.sequence.length) {
            byte var1;
            if ((var1 = this.a()) == -2) {
               this.a();
            } else if (var1 == -8) {
               this.d.setVolume(this.a());
            } else if (var1 == -3) {
               var1 = this.a();
               double var3 = (double)240.0F / ((double)0.015625F * (double)var1);
               this.d.setLengthOfTime((int)var3 / 16);
            } else if (var1 == -1) {
               this.d.setSleepDelay(this.a());
               Thread.sleep((long)this.d.getSleepDelay());
            } else if (var1 == -7 || var1 == -5) {
               this.playBlock();
            }
         }

         super.stop();
      } catch (Exception var5) {
      }
   }
}
