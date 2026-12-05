package org.microemu.midp.media.audio;

import java.util.EmptyStackException;
import java.util.Stack;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.SourceDataLine;

public class PCToneRunnablePoolFactory {
   private static Stack a = new Stack();

   private PCToneRunnablePoolFactory() {
   }

   public static synchronized .cd getInstance(SourceDataLine var0, AudioInputStream var1, AudioFormat var2, int var3) {
      try {
         .cd var4;
         (var4 = (.cd)a.pop()).a(var0);
         var4.a(var1);
         var4.a(var2);
         return var4;
      } catch (EmptyStackException var5) {
         return new .cd(var0, var1, var2, var3);
      }
   }

   public static synchronized void push(.cd var0) {
      a.push(var0);
   }
}
