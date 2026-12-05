import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public final class by {
   private DataInputStream b = null;
   public byte C;
   // $FF: synthetic field
   private static int $op_dBxAmd;
   private ByteArrayInputStream b = null;
   private ByteArrayOutputStream a = null;
   private DataOutputStream a = null;

   public by(byte var1) {
      this.C = var1;
      this.a = new ByteArrayOutputStream();
      this.a = new DataOutputStream(this.a);
   }

   public by(byte var1, byte[] var2) {
      this.C = var1;
      this.b = new ByteArrayInputStream(var2);
      this.b = new DataInputStream(this.b);
      B.a(var1, var2);
   }

   public final byte[] a() {
      if ($op_dBxAmd != $op_dBxAmd) {
         int var10000 = $op_dBxAmd;
      }

      return this.a.toByteArray();
   }

   public final void cM() {
      if ($op_dBxAmd != $op_dBxAmd) {
         int var10000 = $op_dBxAmd;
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
      if ($op_dBxAmd != $op_dBxAmd) {
         int var10000 = $op_dBxAmd;
      }

      return this.b;
   }

   public final DataOutputStream a() {
      if ($op_dBxAmd != $op_dBxAmd) {
         int var10000 = $op_dBxAmd;
      }

      return this.a;
   }
}
