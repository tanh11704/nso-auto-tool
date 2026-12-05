package javax.microedition.media;

import java.io.InputStream;
import org.microemu.MIDletBridge;
import org.microemu.midp.media.audio.PCTone;

public final class Manager {
   public static final String TONE_DEVICE_LOCATOR = "device://tone";
   private static final PCTone pcTone = new PCTone();

   public static String[] getSupportedContentTypes(String var0) {
      return new String[0];
   }

   public static String[] getSupportedProtocols(String var0) {
      return new String[0];
   }

   public static Player createPlayer(String var0) {
      return null;
   }

   public static Player createPlayer(InputStream var0, String var1) {
      if (!var1.equals("audio/x-wav") && !var1.equals("audio/basic") && !var1.equals("audio/mpeg")) {
         if (var1.equals("audio/midi")) {
            .C var3;
            (var3 = new .C()).a(var0);
            MIDletBridge.addMediaPlayer(var3);
            return var3;
         } else {
            return null;
         }
      } else {
         .E var2;
         (var2 = new .E()).a(var0, var1);
         MIDletBridge.addMediaPlayer(var2);
         return var2;
      }
   }

   public static synchronized void playTone(int var0, int var1, int var2) {
      pcTone.play((double)var0, (double)var1, (double)var2);
   }
}
