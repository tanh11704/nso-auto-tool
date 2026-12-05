import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Vector;
import javax.microedition.media.Control;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.AudioFormat.Encoding;
import javax.sound.sampled.LineEvent.Type;
import org.microemu.MIDletBridge;

public final class E implements Player, LineListener {
   private AudioInputStream a = null;
   private AudioInputStream b = null;
   private Clip c = null;
   private Vector d = null;
   private String e = null;
   private static Class f;

   public final boolean a(InputStream var1, String var2) {
      this.e = var2;

      try {
         this.a = AudioSystem.getAudioInputStream(new BufferedInputStream(var1));
         AudioFormat var7;
         if ((var7 = this.a.getFormat()).getEncoding() != Encoding.PCM_SIGNED) {
            var7 = this.a.getFormat();
            var7 = new AudioFormat(Encoding.PCM_SIGNED, var7.getSampleRate(), 16, var7.getChannels(), var7.getChannels() << 1, var7.getSampleRate(), false);
            this.b = AudioSystem.getAudioInputStream(var7, this.a);
            int var12 = (int)this.b.getFrameLength();
            int var3 = var7.getFrameSize();
            DataLine.Info var10 = new DataLine.Info(f == null ? (f = a("javax.sound.sampled.Clip")) : f, var7, var12 * var3);
            this.c = (Clip)AudioSystem.getLine(var10);
            this.c.open(this.b);
         } else {
            DataLine.Info var11 = new DataLine.Info(f == null ? (f = a("javax.sound.sampled.Clip")) : f, var7, -1);
            this.c = (Clip)AudioSystem.getLine(var11);
            this.c.open(this.a);
         }

         return true;
      } catch (UnsupportedAudioFileException var4) {
         var4.printStackTrace();
         return false;
      } catch (IOException var5) {
         var5.printStackTrace();
         return false;
      } catch (LineUnavailableException var6) {
         var6.printStackTrace();
         return false;
      }
   }

   public final void addPlayerListener(PlayerListener var1) {
      if (this.d == null) {
         this.d = new Vector();
      }

      this.d.add(var1);
   }

   public final void close() {
      MIDletBridge.removeMediaPlayer(this);
      if (this.c != null) {
         this.c.flush();
         this.c.close();
      }

      try {
         if (this.b != null) {
            this.b.close();
         }

         if (this.a != null) {
            this.a.close();
         }

      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   public final void deallocate() {
      if (this.c != null) {
         this.c.flush();
      }

   }

   public final String getContentType() {
      return this.e;
   }

   public final long getDuration() {
      return 0L;
   }

   public final long getMediaTime() {
      return this.c != null ? this.c.getMicrosecondPosition() : 0L;
   }

   public final int getState() {
      return 0;
   }

   public final void prefetch() {
   }

   public final void realize() {
   }

   public final void removePlayerListener(PlayerListener var1) {
      if (this.d != null) {
         Iterator var2 = this.d.iterator();

         while(var2.hasNext()) {
            PlayerListener var3;
            if ((var3 = (PlayerListener)var2.next()) == var1) {
               this.d.remove(var3);
               return;
            }
         }

      }
   }

   public final void setLoopCount(int var1) {
      if (this.c != null) {
         this.c.loop(var1);
      }

   }

   public final long setMediaTime(long var1) {
      if (this.c != null) {
         this.c.setMicrosecondPosition(var1);
      }

      return 0L;
   }

   public final void start() {
      if (this.c != null) {
         this.c.addLineListener(this);
         this.c.start();
      }

   }

   public final void stop() {
      if (this.c != null) {
         this.c.stop();
      }

   }

   public final Control getControl(String var1) {
      return null;
   }

   public final Control[] getControls() {
      return null;
   }

   public final void update(LineEvent var1) {
      if (var1.getType().equals(Type.STOP)) {
         this.close();
         if (this.d != null) {
            Iterator var3 = this.d.iterator();

            while(var3.hasNext()) {
               ((PlayerListener)var3.next()).playerUpdate(this, "endOfMedia", (Object)null);
            }
         }
      }

   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
