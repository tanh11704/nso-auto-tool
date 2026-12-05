public final class aN {
   public static cx j;
   public static cx f;
   public static cx d;
   // $FF: synthetic field
   private static String $s_cuL9of;
   public int bU;
   public static cx c;
   private static cx h;
   public int bZ;
   public static cx g;
   public static cx b;
   // $FF: synthetic field
   private static int[] $np_PhHTXP;
   public static cx e;
   // $FF: synthetic field
   private static int $op_zm7GSA;
   public cx i = new cx();
   public int bV;

   public aN() {
      this.bU = $np_PhHTXP[0];
      this.bZ = $np_PhHTXP[0];
   }

   static {
      $init_T74TCl();
      $npi_Dp0sQf();
      b = new cx();
      c = new cx();
      d = new cx();
      e = new cx();
      f = new cx();
      g = new cx();
      h = new cx();
      j = new cx();
   }

   // $FF: synthetic method
   private static String $d_gMNSCrn7(byte[] var0) {
      if ($op_zm7GSA != $op_zm7GSA) {
         int var10000 = $op_zm7GSA;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{42, -79, -59, 18, -93, 49, 63, -3, -15, -107, -99, 112, -102, -35, -67, -61};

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

   public static void f(by var0) {
      if ($op_zm7GSA != $op_zm7GSA) {
         int var10000 = $op_zm7GSA;
      }

      try {
         d.d.clear();
         b.d.clear();
         c.d.clear();
         g.d.clear();
         e.d.clear();
         f.d.clear();
         j.d.clear();
         int var1 = var0.a().readUnsignedByte();

         for(int var2 = $np_PhHTXP[0]; var2 < var1; ++var2) {
            byte var3 = var0.a().readByte();
            short var4 = var0.a().readShort();
            short var5 = var0.a().readShort();
            aN var6;
            (var6 = new aN()).bV = var5;

            for(int var36 = $np_PhHTXP[0]; var36 < var3 - $np_PhHTXP[1]; var36 += 3) {
               short var7 = var0.a().readShort();
               short var8 = var0.a().readShort();
               short var9 = var0.a().readShort();
               aN var10;
               (var10 = new aN()).bU = var8;
               var10.bZ = var9;
               var6.i.a(String.valueOf(var7), var10);
            }

            b.a(String.valueOf(var4), var6);
         }

         for(int var19 = $np_PhHTXP[0]; var19 < var1; ++var19) {
            byte var25 = var0.a().readByte();
            short var29 = var0.a().readShort();
            short var11 = var0.a().readShort();
            aN var43;
            (var43 = new aN()).bV = var11;

            for(int var37 = $np_PhHTXP[0]; var37 < var25 - $np_PhHTXP[1]; var37 += 3) {
               short var48 = var0.a().readShort();
               short var53 = var0.a().readShort();
               short var59 = var0.a().readShort();
               aN var64;
               (var64 = new aN()).bU = var53;
               var64.bZ = var59;
               var43.i.a(String.valueOf(var48), var64);
            }

            c.a(String.valueOf(var29), var43);
         }

         for(int var20 = $np_PhHTXP[0]; var20 < var1; ++var20) {
            byte var26 = var0.a().readByte();
            short var30 = var0.a().readShort();
            short var69 = var0.a().readShort();
            aN var44;
            (var44 = new aN()).bV = var69;

            for(int var38 = $np_PhHTXP[0]; var38 < var26 - $np_PhHTXP[1]; var38 += 3) {
               short var49 = var0.a().readShort();
               short var54 = var0.a().readShort();
               short var60 = var0.a().readShort();
               aN var65;
               (var65 = new aN()).bU = var54;
               var65.bZ = var60;
               var44.i.a(String.valueOf(var49), var65);
            }

            d.a(String.valueOf(var30), var44);
         }

         var1 = var0.a().readUnsignedByte();

         for(int var21 = $np_PhHTXP[0]; var21 < var1; var21 += 2) {
            short var27 = var0.a().readShort();
            short var31 = var0.a().readShort();
            aN var12;
            (var12 = new aN()).bV = var31;
            h.a(String.valueOf(var27), var12);
         }

         var1 = var0.a().readUnsignedByte();

         for(int var22 = $np_PhHTXP[0]; var22 < var1; ++var22) {
            byte var73 = var0.a().readByte();
            short var32 = var0.a().readShort();
            short var70 = var0.a().readShort();
            aN var45;
            (var45 = new aN()).bV = var70;

            for(int var39 = $np_PhHTXP[0]; var39 < var73 - $np_PhHTXP[1]; var39 += 3) {
               short var50 = var0.a().readShort();
               short var55 = var0.a().readShort();
               short var61 = var0.a().readShort();
               aN var66;
               (var66 = new aN()).bU = var55;
               var66.bZ = var61;
               var45.i.a(String.valueOf(var50), var66);
            }

            e.a(String.valueOf(var32), var45);
         }

         for(int var23 = $np_PhHTXP[0]; var23 < var1; ++var23) {
            byte var74 = var0.a().readByte();
            short var33 = var0.a().readShort();
            short var71 = var0.a().readShort();
            aN var46;
            (var46 = new aN()).bV = var71;

            for(int var40 = $np_PhHTXP[0]; var40 < var74 - $np_PhHTXP[1]; var40 += 3) {
               short var51 = var0.a().readShort();
               short var56 = var0.a().readShort();
               short var62 = var0.a().readShort();
               aN var67;
               (var67 = new aN()).bU = var56;
               var67.bZ = var62;
               var46.i.a(String.valueOf(var51), var67);
            }

            f.a(String.valueOf(var33), var46);
         }

         for(int var24 = $np_PhHTXP[0]; var24 < var1; ++var24) {
            byte var75 = var0.a().readByte();
            short var34 = var0.a().readShort();
            short var72 = var0.a().readShort();
            aN var47;
            (var47 = new aN()).bV = var72;

            for(int var41 = $np_PhHTXP[0]; var41 < var75 - $np_PhHTXP[1]; var41 += 3) {
               short var52 = var0.a().readShort();
               short var57 = var0.a().readShort();
               short var63 = var0.a().readShort();
               aN var68;
               (var68 = new aN()).bU = var57;
               var68.bZ = var63;
               var47.i.a(String.valueOf(var52), var68);
            }

            g.a(String.valueOf(var34), var47);
         }

         byte var13 = var0.a().readByte();

         for(int var28 = $np_PhHTXP[0]; var28 < var13; ++var28) {
            short var35 = var0.a().readShort();
            int[][] var14 = new int[$np_PhHTXP[2]][];

            for(int var42 = $np_PhHTXP[0]; var42 < $np_PhHTXP[2]; ++var42) {
               byte var15 = var0.a().readByte();
               var14[var42] = new int[var15];

               for(int var58 = $np_PhHTXP[0]; var58 < var15; ++var58) {
                  var14[var42][var58] = var0.a().readShort();
               }
            }

            j.a(String.valueOf(var35), var14);
         }

      } catch (Exception var16) {
      }
   }

   // $FF: synthetic method
   private static void $npi_Dp0sQf() {
      if ($op_zm7GSA != $op_zm7GSA) {
         int var10000 = $op_zm7GSA;
      }

      String var0 = $s_cuL9of;
      int var1 = var0.length() / 4;
      $np_PhHTXP = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_PhHTXP[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_T74TCl() {
      if ($op_zm7GSA != $op_zm7GSA) {
         int var10000 = $op_zm7GSA;
      }

      $s_cuL9of = $d_gMNSCrn7(new byte[]{56, 33, 110, -60, 84, 79, -84, 7, -23, 37, -118, -45, 47, 8});
   }
}
