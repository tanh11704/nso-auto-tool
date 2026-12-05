import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class Q {
   // $FF: synthetic field
   private static String $s_dbZiRE;
   // $FF: synthetic field
   private static String $s_vIiX1m;
   private static cu j;
   // $FF: synthetic field
   private static int $op_WGNIcY;
   // $FF: synthetic field
   private static int[] $np_LSH6bu;

   static {
      $init_RnhYV5();
      $npi_E58Zhb();
      (j = new cu()).removeAllElements();

      try {
         byte[] var0;
         if ((var0 = bG.a($s_dbZiRE)) != null) {
            ByteArrayInputStream var1 = new ByteArrayInputStream(var0);
            DataInputStream var2;
            int var3 = (var2 = new DataInputStream(var1)).readInt();

            for(int var4 = $np_LSH6bu[0]; var4 < var3; ++var4) {
               j.addElement(var2.readUTF());
            }

            var2.close();
            var1.close();
         }

      } catch (Exception var5) {
         var5.printStackTrace();
      }
   }

   public static int b(String var0) {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      for(int var1 = $np_LSH6bu[0]; var1 < j.size(); ++var1) {
         String var2;
         int var3;
         if ((var2 = (String)j.elementAt(var1)).startsWith(var0 + ":") && (var3 = var2.indexOf(":")) >= 0 && var3 < var2.length() - $np_LSH6bu[1]) {
            try {
               return Integer.parseInt(var2.substring(var3 + $np_LSH6bu[1]));
            } catch (Exception var4) {
               return $np_LSH6bu[2];
            }
         }
      }

      return $np_LSH6bu[2];
   }

   public static void bw() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      j.removeAllElements();
      bv();
   }

   // $FF: synthetic method
   private static void $npi_E58Zhb() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      String var0 = $s_vIiX1m;
      int var1 = var0.length() / 4;
      $np_LSH6bu = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_LSH6bu[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_RnhYV5() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      $s_dbZiRE = $d_XE0Z8GIq(new byte[]{-96, 108, 33, -20, -36, 42, -1, 85, 83, -128});
      $s_vIiX1m = $d_XE0Z8GIq(new byte[]{-50, -124, 82, 63, 104, -29, 0, -120, -120, 30, 40, 49, 23, -7});
   }

   private static void bv() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      ByteArrayOutputStream var0 = new ByteArrayOutputStream();
      DataOutputStream var1 = new DataOutputStream(var0);

      try {
         var1.writeInt(j.size());

         for(int var2 = $np_LSH6bu[0]; var2 < j.size(); ++var2) {
            var1.writeUTF((String)j.elementAt(var2));
         }

         var1.flush();
         var0.flush();
         bG.a($s_dbZiRE, var0.toByteArray());
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public static cu a() {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      cu var0 = new cu();

      for(int var1 = $np_LSH6bu[0]; var1 < j.size(); ++var1) {
         int var2;
         String var3;
         var3 = (var2 = (var3 = (String)j.elementAt(var1)).indexOf(":")) >= 0 ? var3.substring($np_LSH6bu[0], var2) : var3;
         var0.addElement(var1 + $np_LSH6bu[1] + ". " + var3);
      }

      return var0;
   }

   // $FF: synthetic method
   private static String $d_XE0Z8GIq(byte[] var0) {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-115, -37, -109, 67, 54, 116, -42, -28, 91, -8, 82, -69, -25, -104, 96, 106};

      for(int var3 = 0; var3 < var1; ++var3) {
         int var4 = var0[var3] & 255;
         var4 ^= var3 * 13 & 255;
         var4 ^= var7[var3 * 7 + 3 & 15] & 255;
         var4 = var4 - (var7[var3 & 15] & 255) & 255;
         var2[var3] = (byte)var4;
      }

      int var5 = 0;

      for(int var9 = 0; var9 < var1; ++var9) {
         var5 = var5 * 31 + (var2[var9] & 255) & '\uffff';
      }

      int var6 = (var0[var1] & 255) << 8 | var0[var1 + 1] & 255;
      if (var5 != var6) {
         return "";
      } else {
         try {
            return new String(var2, 0, var1, "UTF-8");
         } catch (Exception var8) {
            return "";
         }
      }
   }

   public static void w(String var0) {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      for(int var1 = $np_LSH6bu[0]; var1 < j.size(); ++var1) {
         String var2;
         if ((var2 = (String)j.elementAt(var1)).startsWith(var0 + ":") || var2.equals(var0)) {
            j.removeElementAt(var1);
            bv();
            return;
         }
      }

   }

   public static void b(String var0, int var1) {
      if ($op_WGNIcY != $op_WGNIcY) {
         int var10000 = $op_WGNIcY;
      }

      w(var0);
      j.addElement(var0 + ":" + var1);
      bv();
   }
}
