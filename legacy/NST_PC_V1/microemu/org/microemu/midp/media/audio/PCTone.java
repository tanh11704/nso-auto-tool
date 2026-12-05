package org.microemu.midp.media.audio;

import java.io.ByteArrayInputStream;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.SourceDataLine;

public class PCTone {
   private static final AudioFormat a = new AudioFormat(16000.0F, 16, 1, true, true);
   private static final DataLine.Info b;
   private final byte[] c = new byte['切'];
   private static Class d;

   public void play(double var1, double var3, double var5) {
      try {
         ByteArrayInputStream var17 = new ByteArrayInputStream(this.c);
         AudioInputStream var18 = new AudioInputStream(var17, a, (long)('切' / a.getFrameSize()));
         SourceDataLine var6 = (SourceDataLine)AudioSystem.getLine(b);
         int var15 = (int)((double)16000.0F * (var3 / (double)1000.0F) / (double)2.0F);

         for(int var4 = 0; var4 < var15; ++var4) {
            double var12 = (double)var4 / (double)16000.0F;
            Math.sin(var1 * (Math.PI * 2D) * var12);
         }

         .cd var16 = PCToneRunnablePoolFactory.getInstance(var6, var18, a, 64000);
         (new Thread(var16)).start();
      } catch (Exception var14) {
         var14.printStackTrace();
      }
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      b = new DataLine.Info(d == null ? (d = a("javax.sound.sampled.SourceDataLine")) : d, a);
   }
}
