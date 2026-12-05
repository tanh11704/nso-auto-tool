import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public final class bx {
   private ByteArrayInputStream b = null;
   // $FF: synthetic field
   private static int $op_fGHLoJ;
   private DataOutputStream a = null;
   private ByteArrayOutputStream a = null;
   private DataInputStream b = null;
   public byte C;

   public bx(byte var1) {
      this.C = var1;
      this.a = new ByteArrayOutputStream();
      this.a = new DataOutputStream(this.a);
   }

   public bx(byte var1, byte[] var2) {
      this.C = var1;
      this.b = new ByteArrayInputStream(var2);
      this.b = new DataInputStream(this.b);
      B.a(var1, var2);
   }

   public final void cL() {
      if ($op_fGHLoJ != $op_fGHLoJ) {
         int var10000 = $op_fGHLoJ;
      }

      try {
         if (this.b != null) {
            this.b.close();
         }

         if (this.a != null) {
            this.a.close();
         }
      } catch (IOException var1) {
      }
   }

   public final DataInputStream a() {
      if ($op_fGHLoJ != $op_fGHLoJ) {
         int var10000 = $op_fGHLoJ;
      }

      return this.b;
   }

   public final DataOutputStream a() {
      if ($op_fGHLoJ != $op_fGHLoJ) {
         int var10000 = $op_fGHLoJ;
      }

      return this.a;
   }

   public final byte[] a() {
      if ($op_fGHLoJ != $op_fGHLoJ) {
         int var10000 = $op_fGHLoJ;
      }

      return this.a.toByteArray();
   }
}
