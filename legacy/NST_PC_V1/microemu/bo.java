import java.io.OutputStream;
import java.nio.BufferOverflowException;
import org.microemu.cldc.datagram.DatagramImpl;

public final class bo extends OutputStream {
   public int a;
   public int b;
   private final DatagramImpl c;

   public bo(DatagramImpl var1) {
      this.c = var1;
      this.a = DatagramImpl.a(var1).getOffset();
      this.b = this.a;
   }

   public final void write(int var1) {
      byte[] var2 = DatagramImpl.a(this.c).getData();
      if (this.b == var2.length - 1) {
         throw new BufferOverflowException();
      } else {
         var2[this.b++] = (byte)var1;
      }
   }
}
