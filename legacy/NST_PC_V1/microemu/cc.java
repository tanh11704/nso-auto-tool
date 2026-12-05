import org.microemu.midp.media.TimeBase;

public final class cc implements TimeBase {
   private static long a = System.currentTimeMillis();

   public final long getTime() {
      return System.currentTimeMillis() - a;
   }
}
