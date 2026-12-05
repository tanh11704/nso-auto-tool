import java.io.OutputStream;
import org.microemu.log.Logger;

public class bh extends OutputStream {
   private boolean a;
   private StringBuffer b = new StringBuffer();

   public bh(boolean var1) {
      this.a = var1;
   }

   public void flush() {
      if (this.b.length() > 0) {
         this.write(10);
      }

   }

   public void write(int var1) {
      if (var1 != 10 && var1 != 13) {
         this.b.append((char)var1);
      } else if (this.b.length() > 0) {
         if (this.a) {
            Logger.error(this.b.toString());
         } else {
            Logger.info(this.b.toString());
         }

         this.b = new StringBuffer();
         return;
      }

   }
}
