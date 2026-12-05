public final class co {
   // $FF: synthetic field
   private static String $s_Ki9GKc;
   // $FF: synthetic field
   private static int[] $np_WgP9i2;
   private byte S;
   // $FF: synthetic field
   private static String $s_kuY7tA;
   public short a;
   public long ak;
   // $FF: synthetic field
   private static int $op_u1IE3m;
   public short b;
   public String n;
   public boolean b;

   public co(short var1, short var2, long var3, String var5, byte var6) {
      this.ak = System.currentTimeMillis() + var3 * 1000L;
      this.n = var5;
      this.b = var1;
      this.a = var2;
      this.S = var6;
      if (this.S == 0) {
         this.ak = var3;
      }

   }

   static {
      $init_oB1ltI();
      $npi_m7cY30();
   }

   // $FF: synthetic method
   private static void $npi_m7cY30() {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      String var0 = $s_kuY7tA;
      int var1 = var0.length() / 4;
      $np_WgP9i2 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_WgP9i2[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private static String f(int var0) {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      int var1 = var0 % $np_WgP9i2[5];
      int var3;
      int var2 = (var3 = var0 / $np_WgP9i2[5]) % $np_WgP9i2[5];
      if ((var0 = var3 / $np_WgP9i2[5]) > 0) {
         return var0 + ":" + var2;
      } else if (var2 > 0) {
         return var2 + ":" + var1;
      } else {
         return var1 < 0 ? "0:".concat(String.valueOf(var1)) : String.valueOf(var1);
      }
   }

   public final void h(aK var1, int var2, int var3) {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      if (this.a == $np_WgP9i2[0]) {
         if (this.S != $np_WgP9i2[1]) {
            aJ.g.a(var1, this.n, var2 + $np_WgP9i2[1], var3 + $np_WgP9i2[1], $np_WgP9i2[1]);
            aJ.i.a(var1, this.n, var2, var3, $np_WgP9i2[1]);
         } else {
            int var7;
            if ((var7 = (int)((this.ak - System.currentTimeMillis()) / 1000L)) > 0) {
               aJ.g.a(var1, this.n + $s_Ki9GKc + f(var7), var2 - $np_WgP9i2[2], var3 + $np_WgP9i2[1], $np_WgP9i2[1]);
               aJ.i.a(var1, this.n + $s_Ki9GKc + f(var7), var2 - $np_WgP9i2[3], var3, $np_WgP9i2[1]);
            }
         }
      } else {
         aD var4;
         if ((var4 = (aD)aI.c.get(String.valueOf(this.b))) == null) {
            var4 = new aD();
            aI.c.put(String.valueOf(this.b), var4);
            var4.j = bG.a(bF.a(String.valueOf(this.b)));
            if (var4.j == null) {
               var4.f = System.currentTimeMillis();
               bJ.a().af(this.b);
            }
         } else if (var4.j == null && System.currentTimeMillis() - var4.f > 60000L) {
            var4.f = System.currentTimeMillis();
            bJ.a().af(this.b);
         }

         if (var4 != null && var4.j != null) {
            if (this.S == 0) {
               int var8 = aJ.g.b(this.n + $s_Ki9GKc);
               var1.a(var4.j, var2 - var8 - (var4.j.getWidth() << $np_WgP9i2[1]), var3 + aK.b(var4.j) / $np_WgP9i2[3], $np_WgP9i2[4]);
               aJ.g.a(var1, this.n, var2 - var8 - (var4.j.getWidth() << $np_WgP9i2[1]) + $np_WgP9i2[1] + aK.a(var4.j), var3 + $np_WgP9i2[1] + aK.b(var4.j) / $np_WgP9i2[3], $np_WgP9i2[4]);
               aJ.i.a(var1, this.n, var2 - var8 - (var4.j.getWidth() << $np_WgP9i2[1]) + aK.a(var4.j), var3 + aK.b(var4.j) / $np_WgP9i2[3], $np_WgP9i2[4]);
               return;
            }

            if (this.S == $np_WgP9i2[1]) {
               int var5 = (int)((this.ak - System.currentTimeMillis()) / 1000L);
               int var6 = aJ.g.b(f(var5) + ":");
               var1.a(var4.j, var2 - var6 - (var4.j.getWidth() << $np_WgP9i2[1]), var3 + aK.b(var4.j) / $np_WgP9i2[3], $np_WgP9i2[4]);
               aJ.g.a(var1, $s_Ki9GKc + f(var5), var2 - var6 - (var4.j.getWidth() << $np_WgP9i2[1]) + $np_WgP9i2[1] + aK.a(var4.j), var3 + $np_WgP9i2[1] + aK.b(var4.j) / $np_WgP9i2[3], $np_WgP9i2[4]);
               aJ.i.a(var1, $s_Ki9GKc + f(var5), var2 - var6 - (var4.j.getWidth() << $np_WgP9i2[1]) + aK.a(var4.j), var3 + aK.b(var4.j) / $np_WgP9i2[3], $np_WgP9i2[4]);
            }
         }

      }
   }

   // $FF: synthetic method
   private static void $init_oB1ltI() {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      $s_Ki9GKc = $d_t1BNbwZX(new byte[]{103, 121, -20, 127, 70});
      $s_kuY7tA = $d_t1BNbwZX(new byte[]{-54, -12, 11, -126, -123, 121, -60, -46, -63, -28, 123, 68, -125, 28, 35, 115, 87, 99, 60, 21, 104, -10, -39, -29, -111, -44, -85, -45, 26, 54});
   }

   // $FF: synthetic method
   private static String $d_t1BNbwZX(byte[] var0) {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{101, 76, -102, -30, 15, -112, 119, -57, 4, 11, -14, -83, -40, -80, 5, 99};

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

   public final void il() {
      if ($op_u1IE3m != $op_u1IE3m) {
         int var10000 = $op_u1IE3m;
      }

      if (this.S == $np_WgP9i2[1] && System.currentTimeMillis() - this.ak >= 0L) {
         this.b = (boolean)$np_WgP9i2[1];
      }

   }
}
