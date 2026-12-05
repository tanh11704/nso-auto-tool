import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.SourceDataLine;
import org.microemu.midp.media.RunnableInterface;

public class cd extends bP implements RunnableInterface {
   private boolean b;

   public cd(SourceDataLine var1, AudioInputStream var2, AudioFormat var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public synchronized boolean isRunning() {
      return this.b;
   }

   public synchronized void setRunning(boolean var1) {
      this.b = var1;
   }

   public void run() {
      try {
         this.setRunning(true);
         this.a().open(this.c());
         this.a().start();

         int var1;
         while((var1 = this.b().read(this.a, 0, this.a.length)) != -1) {
            if (var1 > 0) {
               this.a().write(this.a, 0, var1);
            }
         }

         this.a().drain();
         this.a().stop();
         this.a().close();
         this.setRunning(false);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }
}
