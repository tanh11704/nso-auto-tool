import java.io.IOException;

final class by implements Runnable {
   // $FF: synthetic field
   private static String $s_Jz8WTP;
   // $FF: synthetic field
   private static int $op_dBxAmd;
   private bC b;
   // $FF: synthetic field
   private static int[] $np_eILYDt;

   by(bC var1) {
      this.b = var1;
   }

   static {
      $init_njO9RM();
      $npi_hIfkwQ();
   }

   // $FF: synthetic method
   private static void $npi_hIfkwQ() {
      if ($op_dBxAmd != $op_dBxAmd) {
         int var10000 = $op_dBxAmd;
      }

      String var0 = $s_Jz8WTP;
      int var1 = var0.length() / 4;
      $np_eILYDt = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_eILYDt[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void run() {
      if ($op_dBxAmd != $op_dBxAmd) {
         int var10000 = $op_dBxAmd;
      }

      while(true) {
         try {
            if (!this.b.aF()) {
               break;
            }

            by var1 = this;
            byte var2 = this.b.c.readByte();
            if (this.b.co) {
               var2 = bC.a(this.b, var2);
            }

            int var3;
            if (var2 == $np_eILYDt[0]) {
               var2 = this.b.c.readByte();
               if (this.b.co) {
                  var2 = bC.a(this.b, var2);
               }

               byte var4 = bC.a(this.b, this.b.c.readByte());
               byte var5 = bC.a(this.b, this.b.c.readByte());
               byte var6 = bC.a(this.b, this.b.c.readByte());
               byte var7 = bC.a(this.b, this.b.c.readByte());
               var3 = (var4 & $np_eILYDt[1]) << $np_eILYDt[2] | (var5 & $np_eILYDt[1]) << $np_eILYDt[3] | (var6 & $np_eILYDt[1]) << $np_eILYDt[4] | var7 & $np_eILYDt[1];
            } else if (this.b.co) {
               byte var12 = this.b.c.readByte();
               byte var13 = this.b.c.readByte();
               var3 = (bC.a(this.b, var12) & $np_eILYDt[1]) << $np_eILYDt[4] | bC.a(this.b, (byte)var13) & $np_eILYDt[1];
            } else {
               var3 = this.b.c.readUnsignedShort();
            }

            byte[] var8 = new byte[var3];
            int var14 = $np_eILYDt[5];
            int var15 = $np_eILYDt[5];

            while(var14 != $np_eILYDt[6] && var15 < var3) {
               if ((var14 = var1.b.c.read(var8, var15, var3 - var15)) > 0) {
                  var15 += var14;
                  bC var17 = var1.b;
                  var17.bV += var15 + $np_eILYDt[7];
               }
            }

            if (var1.b.co) {
               for(int var16 = $np_eILYDt[5]; var16 < var8.length; ++var16) {
                  var8[var16] = bC.a(var1.b, var8[var16]);
               }
            }

            bx var9 = new bx(var2, var8);

            try {
               if (var9.C == $np_eILYDt[8]) {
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
            if (System.currentTimeMillis() - this.b.aJ > 500L) {
               bG var18 = this.b.a;
               bz.cM();
            } else {
               this.b.a.cX();
            }
         }

         if (this.b.a != null) {
            bC.a(this.b);
         }
      }

   }

   // $FF: synthetic method
   private static void $init_njO9RM() {
      if ($op_dBxAmd != $op_dBxAmd) {
         int var10000 = $op_dBxAmd;
      }

      $s_Jz8WTP = $d_4gIgUyX3(new byte[]{55, 89, -44, 84, 0, -78, 71, -27, -7, -126, -23, -123, 0, 27, -14, -9, 82, 74, -31, -59, 125, 45, -44, 53, -95, -78, 57, 22, 15, -76, -123, 100, -117, -3, 112, -72, -36, -35, 36, -27, -106, -83, -120, 37, -96, -124, 85, -108, 101, -22, -127, -91, -18, -111, 39});
   }

   // $FF: synthetic method
   private static String $d_4gIgUyX3(byte[] var0) {
      if ($op_dBxAmd != $op_dBxAmd) {
         int var10000 = $op_dBxAmd;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-83, 10, 1, 71, 93, -88, -108, 67, 117, -10, -99, -28, 32, 94, -20, 20};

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

   private void g(bx var1) {
      if ($op_dBxAmd != $op_dBxAmd) {
         int var10000 = $op_dBxAmd;
      }

      try {
         byte var2 = var1.a().readByte();
         this.b.l = new byte[var2];

         for(int var3 = $np_eILYDt[5]; var3 < var2; ++var3) {
            this.b.l[var3] = var1.a().readByte();
         }

         for(int var5 = $np_eILYDt[5]; var5 < this.b.l.length - $np_eILYDt[9]; ++var5) {
            byte[] var6 = this.b.l;
            int var10001 = var5 + $np_eILYDt[9];
            var6[var10001] ^= this.b.l[var5];
         }

         this.b.co = (boolean)$np_eILYDt[9];
      } catch (IOException var4) {
         var4.printStackTrace();
      }
   }
}
