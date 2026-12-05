public final class cp {
   public boolean b;
   public short b;
   public long aj;
   // $FF: synthetic field
   private static int[] $np_IzBJxX;
   // $FF: synthetic field
   private static String $s_o5n7oo;
   public short a;
   // $FF: synthetic field
   private static String $s_7hcIDL;
   // $FF: synthetic field
   private static int $op_a6ovgk;
   private byte S;
   public String n;

   public cp(short var1, short var2, long var3, String var5, byte var6) {
      this.aj = System.currentTimeMillis() + var3 * 1000L;
      this.n = var5;
      this.b = var1;
      this.a = var2;
      this.S = var6;
      if (this.S == 0) {
         this.aj = var3;
      }

   }

   static {
      $init_NhJWlX();
      $npi_9b6npZ();
   }

   public final void h(aL var1, int var2, int var3) {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      if (this.a == $np_IzBJxX[0]) {
         if (this.S != $np_IzBJxX[1]) {
            aK.g.a(var1, this.n, var2 + $np_IzBJxX[1], var3 + $np_IzBJxX[1], $np_IzBJxX[1]);
            aK.i.a(var1, this.n, var2, var3, $np_IzBJxX[1]);
         } else {
            int var7;
            if ((var7 = (int)((this.aj - System.currentTimeMillis()) / 1000L)) > 0) {
               aK.g.a(var1, this.n + $s_7hcIDL + f(var7), var2 - $np_IzBJxX[2], var3 + $np_IzBJxX[1], $np_IzBJxX[1]);
               aK.i.a(var1, this.n + $s_7hcIDL + f(var7), var2 - $np_IzBJxX[3], var3, $np_IzBJxX[1]);
            }
         }
      } else {
         aE var4;
         if ((var4 = (aE)aJ.c.get(String.valueOf(this.b))) == null) {
            var4 = new aE();
            aJ.c.put(String.valueOf(this.b), var4);
            var4.j = bH.a(bG.a(String.valueOf(this.b)));
            if (var4.j == null) {
               var4.f = System.currentTimeMillis();
               bK.a().ae(this.b);
            }
         } else if (var4.j == null && System.currentTimeMillis() - var4.f > 60000L) {
            var4.f = System.currentTimeMillis();
            bK.a().ae(this.b);
         }

         if (var4 != null && var4.j != null) {
            if (this.S == 0) {
               int var8 = aK.g.c(this.n + $s_7hcIDL);
               var1.a(var4.j, var2 - var8 - (var4.j.getWidth() << $np_IzBJxX[1]), var3 + aL.b(var4.j) / $np_IzBJxX[3], $np_IzBJxX[4]);
               aK.g.a(var1, this.n, var2 - var8 - (var4.j.getWidth() << $np_IzBJxX[1]) + $np_IzBJxX[1] + aL.a(var4.j), var3 + $np_IzBJxX[1] + aL.b(var4.j) / $np_IzBJxX[3], $np_IzBJxX[4]);
               aK.i.a(var1, this.n, var2 - var8 - (var4.j.getWidth() << $np_IzBJxX[1]) + aL.a(var4.j), var3 + aL.b(var4.j) / $np_IzBJxX[3], $np_IzBJxX[4]);
               return;
            }

            if (this.S == $np_IzBJxX[1]) {
               int var5 = (int)((this.aj - System.currentTimeMillis()) / 1000L);
               int var6 = aK.g.c(f(var5) + ":");
               var1.a(var4.j, var2 - var6 - (var4.j.getWidth() << $np_IzBJxX[1]), var3 + aL.b(var4.j) / $np_IzBJxX[3], $np_IzBJxX[4]);
               aK.g.a(var1, $s_7hcIDL + f(var5), var2 - var6 - (var4.j.getWidth() << $np_IzBJxX[1]) + $np_IzBJxX[1] + aL.a(var4.j), var3 + $np_IzBJxX[1] + aL.b(var4.j) / $np_IzBJxX[3], $np_IzBJxX[4]);
               aK.i.a(var1, $s_7hcIDL + f(var5), var2 - var6 - (var4.j.getWidth() << $np_IzBJxX[1]) + aL.a(var4.j), var3 + aL.b(var4.j) / $np_IzBJxX[3], $np_IzBJxX[4]);
            }
         }

      }
   }

   // $FF: synthetic method
   private static String $d_vcaCtPBd(byte[] var0) {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{117, -21, -1, -104, 11, 102, -73, -64, -121, -8, 39, 99, -80, -66, 24, -103};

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

   public final void im() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      if (this.S == $np_IzBJxX[1] && System.currentTimeMillis() - this.aj >= 0L) {
         this.b = (boolean)$np_IzBJxX[1];
      }

   }

   // $FF: synthetic method
   private static void $npi_9b6npZ() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      String var0 = $s_o5n7oo;
      int var1 = var0.length() / 4;
      $np_IzBJxX = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_IzBJxX[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private static String f(int var0) {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      int var1 = var0 % $np_IzBJxX[5];
      int var3;
      int var2 = (var3 = var0 / $np_IzBJxX[5]) % $np_IzBJxX[5];
      if ((var0 = var3 / $np_IzBJxX[5]) > 0) {
         return var0 + ":" + var2;
      } else if (var2 > 0) {
         return var2 + ":" + var1;
      } else {
         return var1 < 0 ? "0:".concat(String.valueOf(var1)) : String.valueOf(var1);
      }
   }

   // $FF: synthetic method
   private static void $init_NhJWlX() {
      if ($op_a6ovgk != $op_a6ovgk) {
         int var10000 = $op_a6ovgk;
      }

      $s_7hcIDL = $d_vcaCtPBd(new byte[]{13, 15, -18, 127, 70});
      $s_o5n7oo = $d_vcaCtPBd(new byte[]{-96, -128, 51, -9, 99, -45, -118, 47, -116, 114, 93, -98, -20, 15, -56, -19, 61, 17, -2, -20, -106, -64, 23, -32, -36, 66, -115, -75, 26, 54});
   }
}
