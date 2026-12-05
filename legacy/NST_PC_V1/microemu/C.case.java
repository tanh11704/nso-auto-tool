import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Vector;
import javax.microedition.media.Control;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MetaEventListener;
import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Receiver;
import javax.sound.midi.Sequence;
import javax.sound.midi.Sequencer;
import javax.sound.midi.Synthesizer;
import javax.sound.midi.Transmitter;
import org.microemu.MIDletBridge;

public final class C implements Player, MetaEventListener {
   private int a;
   private Sequence b = null;
   private Sequencer c = null;
   private Vector d = null;
   private int e = 1;

   public final boolean a(InputStream var1) {
      try {
         this.c = MidiSystem.getSequencer();
         this.c.open();
         Synthesizer var2;
         (var2 = MidiSystem.getSynthesizer()).open();
         Transmitter var3 = this.c.getTransmitter();
         Receiver var8 = var2.getReceiver();
         var3.setReceiver(var8);
         this.b = MidiSystem.getSequence(var1);
         this.c.setSequence(this.b);
         this.a = 100;
      } catch (UnsatisfiedLinkError var4) {
         var4.printStackTrace();
      } catch (IOException var5) {
         var5.printStackTrace();
      } catch (MidiUnavailableException var6) {
         var6.printStackTrace();
      } catch (InvalidMidiDataException var7) {
         var7.printStackTrace();
      }

      return false;
   }

   public final void addPlayerListener(PlayerListener var1) {
      if (this.d == null) {
         this.d = new Vector();
      }

      this.d.add(var1);
   }

   public final void close() {
      if (this.a != 0) {
         MIDletBridge.removeMediaPlayer(this);
         if (this.c != null) {
            this.c.close();
         }

         this.a = 0;
      }
   }

   public final void deallocate() {
      this.a = 200;
   }

   public final String getContentType() {
      return "audio/midi";
   }

   public final long getDuration() {
      return 0L;
   }

   public final long getMediaTime() {
      return this.c != null ? this.c.getMicrosecondPosition() : 0L;
   }

   public final int getState() {
      return this.a;
   }

   public final void prefetch() {
      this.a = 300;
   }

   public final void realize() {
      this.a = 200;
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
      this.e = var1;
   }

   public final long setMediaTime(long var1) {
      if (this.c != null) {
         this.c.setMicrosecondPosition(var1);
      }

      return var1;
   }

   public final void start() {
      if (this.c != null) {
         this.c.addMetaEventListener(this);
         this.c.start();
      }

      this.a = 400;
   }

   public final void stop() {
      if (this.c != null) {
         this.c.stop();
      }

      this.a = 300;
   }

   public final Control getControl(String var1) {
      return var1.equals("VolumeControl") ? new D(this) : null;
   }

   public final Control[] getControls() {
      return null;
   }

   public final void meta(MetaMessage var1) {
      if (var1.getType() == 47) {
         if (this.e > 0) {
            --this.e;
         }

         if (this.e > 0 || this.e == -1) {
            this.c.setMicrosecondPosition(0L);

            try {
               this.start();
               return;
            } catch (MediaException var3) {
               var3.printStackTrace();
               return;
            }
         }

         this.close();
         if (this.d != null) {
            Iterator var4 = this.d.iterator();

            while(var4.hasNext()) {
               ((PlayerListener)var4.next()).playerUpdate(this, "endOfMedia", (Object)null);
            }
         }
      }

   }
}
