package org.microemu.midp.media.audio;

public class ToneInfo {
   private int a;
   private int b;
   private int c;
   private int d;

   public ToneInfo() {
      this.setVolume(100);
   }

   public int getSleepDelay() {
      return this.a;
   }

   public void setSleepDelay(int var1) {
      this.a = var1;
   }

   public int getFrequency() {
      return this.b;
   }

   public void setFrequency(int var1) {
      this.b = var1;
   }

   public int getLengthOfTime() {
      return this.c;
   }

   public void setLengthOfTime(int var1) {
      this.c = var1;
   }

   public int getVolume() {
      return this.d;
   }

   public void setVolume(int var1) {
      this.d = var1;
   }

   public String toString() {
      return "Frequency: " + this.getFrequency() + " LengthOfTime: " + this.getLengthOfTime() + " SleepDelay: " + this.getSleepDelay() + " Volume: " + this.getVolume();
   }
}
