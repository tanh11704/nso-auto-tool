import java.io.IOException;

final class bz implements Runnable {
   // $FF: synthetic field
   private static int[] $np_dGqDOU;
   private bD b;
   // $FF: synthetic field
   private static String $s_4FGPtU;
   // $FF: synthetic field
   private static int $op_lTm7FN;

   bz(bD var1) {
      this.b = var1;
   }

   static {
      $init_HijhIJ();
      $npi_2cJIfD();
   }

   // $FF: synthetic method
   private static void $init_HijhIJ() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      $s_4FGPtU = $d_6KzXB4Go(new byte[]{5, -12, 27, 28, -85, -94, -93, 103, 4, 14, -127, -110, 11, -84, -79, -109, -114, 99, 44, 15, 46, 51, 62, 119, 108, 62, 81, -115, 58, -79, 94, -122, -95, 80, -65, -8, 79, -61, -50, -89, 97, 43, 98, 50, -85, -127, -114, 118, 91, -61, 76, 111, -3, -111, 39});
   }

   // $FF: synthetic method
   private static String $d_6KzXB4Go(byte[] var0) {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{100, -44, 18, 34, 57, -105, -75, 101, -38, 105, 106, -74, 51, -107, -112, 99};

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

   // $FF: synthetic method
   private static void $npi_2cJIfD() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      String var0 = $s_4FGPtU;
      int var1 = var0.length() / 4;
      $np_dGqDOU = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_dGqDOU[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private void g(by var1) {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      try {
         byte var2 = var1.a().readByte();
         this.b.l = new byte[var2];

         for(int var3 = $np_dGqDOU[5]; var3 < var2; ++var3) {
            this.b.l[var3] = var1.a().readByte();
         }

         for(int var5 = $np_dGqDOU[5]; var5 < this.b.l.length - $np_dGqDOU[9]; ++var5) {
            byte[] var6 = this.b.l;
            int var10001 = var5 + $np_dGqDOU[9];
            var6[var10001] ^= this.b.l[var5];
         }

         this.b.cm = (boolean)$np_dGqDOU[9];
      } catch (IOException var4) {
         var4.printStackTrace();
      }
   }

   public final void run() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      while(true) {
         try {
            if (!this.b.aE()) {
               break;
            }

            bz var1 = this;
            byte var2 = this.b.c.readByte();
            if (this.b.cm) {
               var2 = bD.a(this.b, var2);
            }

            int var3;
            if (var2 == $np_dGqDOU[0]) {
               var2 = this.b.c.readByte();
               if (this.b.cm) {
                  var2 = bD.a(this.b, var2);
               }

               byte var4 = bD.a(this.b, this.b.c.readByte());
               byte var5 = bD.a(this.b, this.b.c.readByte());
               byte var6 = bD.a(this.b, this.b.c.readByte());
               byte var7 = bD.a(this.b, this.b.c.readByte());
               var3 = (var4 & $np_dGqDOU[1]) << $np_dGqDOU[2] | (var5 & $np_dGqDOU[1]) << $np_dGqDOU[3] | (var6 & $np_dGqDOU[1]) << $np_dGqDOU[4] | var7 & $np_dGqDOU[1];
            } else if (this.b.cm) {
               byte var12 = this.b.c.readByte();
               byte var13 = this.b.c.readByte();
               var3 = (bD.a(this.b, var12) & $np_dGqDOU[1]) << $np_dGqDOU[4] | bD.a(this.b, (byte)var13) & $np_dGqDOU[1];
            } else {
               var3 = this.b.c.readUnsignedShort();
            }

            byte[] var8 = new byte[var3];
            int var14 = $np_dGqDOU[5];
            int var15 = $np_dGqDOU[5];

            while(var14 != $np_dGqDOU[6] && var15 < var3) {
               if ((var14 = var1.b.c.read(var8, var15, var3 - var15)) > 0) {
                  var15 += var14;
                  bD var17 = var1.b;
                  var17.bV += var15 + $np_dGqDOU[7];
               }
            }

            if (var1.b.cm) {
               for(int var16 = $np_dGqDOU[5]; var16 < var8.length; ++var16) {
                  var8[var16] = bD.a(var1.b, var8[var16]);
               }
            }

            by var9 = new by(var2, var8);

            try {
               if (var9.C == $np_dGqDOU[8]) {
                  this.g(var9);
               } else {
                  this.b.a.l(var9);
               }
            } catch (Exception var10) {
               var10.printStackTrace();
            }
         } catch (Exception var11) {
            break;
         }
      }

      if (this.b.e) {
         if (this.b.a != null) {
            if (System.currentTimeMillis() - this.b.aI > 500L) {
               bH var18 = this.b.a;
               bA.cN();
            } else {
               this.b.a.cY();
            }
         }

         if (this.b.a != null) {
            bD.a(this.b);
         }
      }

   }
}
