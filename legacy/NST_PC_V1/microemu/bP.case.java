import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.SourceDataLine;

public class bP {
   protected byte[] a;
   private SourceDataLine b;
   private AudioInputStream c;
   private AudioFormat d;

   public bP(SourceDataLine var1, AudioInputStream var2, AudioFormat var3, int var4) {
      this.a = new byte[var4];
      this.a(var1);
      this.a(var2);
      this.a(var3);
   }

   public SourceDataLine a() {
      return this.b;
   }

   public void a(SourceDataLine var1) {
      this.b = var1;
   }

   public AudioInputStream b() {
      return this.c;
   }

   public void a(AudioInputStream var1) {
      this.c = var1;
   }

   public AudioFormat c() {
      return this.d;
   }

   public void a(AudioFormat var1) {
      this.d = var1;
   }
}
