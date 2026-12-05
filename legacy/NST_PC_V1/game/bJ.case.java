public final class bJ {
   // $FF: synthetic field
   private static int $op_vH1Bga;
   // $FF: synthetic field
   private static int[] $np_8rz5z0;
   // $FF: synthetic field
   private static String $s_ZnBs5u;

   static {
      $init_T8GSvD();
      $npi_Q0hjRj();
   }

   // $FF: synthetic method
   private static void $npi_Q0hjRj() {
      if ($op_vH1Bga != $op_vH1Bga) {
         int var10000 = $op_vH1Bga;
      }

      String var0 = $s_ZnBs5u;
      int var1 = var0.length() / 4;
      $np_8rz5z0 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_8rz5z0[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_T8GSvD() {
      if ($op_vH1Bga != $op_vH1Bga) {
         int var10000 = $op_vH1Bga;
      }

      $s_ZnBs5u = $d_LP8zRHVc(new byte[]{127, -90, -125, -105, -95, -29, -123, 81, 111, -126, 71, -107, 76, -20, -102, 84, 98, 55, 48, 13, -44, -16, -106, 96, 63, -78, -105, -109, -68, 60, -86, -32, 18, 71, 96, 61, 4, 0, 102, -77, -128, -60});
   }

   public final void z(by var1) {
      if ($op_vH1Bga != $op_vH1Bga) {
         int var10000 = $op_vH1Bga;
      }

      try {
         switch (var1.a().readByte()) {
            case 0:
               by var26 = var1;

               try {
                  int var22 = var26.a().readInt();
                  aM var27;
                  if (aM.f().cq == var22) {
                     var27 = aM.f();
                  } else {
                     var27 = bP.a(var22);
                  }

                  if (var27 != null) {
                     var27.f = new aT[$np_8rz5z0[0]];

                     for(int var28 = $np_8rz5z0[1]; var28 < var27.f.length; ++var28) {
                        short var29;
                        if ((var29 = var26.a().readShort()) >= 0) {
                           var27.f[var28] = new aT();
                           var27.f[var28].eQ = var28;
                           var27.f[var28].eZ = $np_8rz5z0[2];
                           var27.f[var28].a = aX.a(var29);
                           var27.f[var28].eT = var26.a().readByte();
                           var27.f[var28].aD = var26.a().readLong();
                           var27.f[var28].eS = var26.a().readByte();
                           byte var30 = var26.a().readByte();
                           var27.f[var28].F = new cu();

                           for(int var25 = $np_8rz5z0[1]; var25 < var30; ++var25) {
                              var27.f[var28].F.addElement(new aU(var26.a().readUnsignedByte(), var26.a().readInt()));
                           }
                        }
                     }
                  }

                  return;
               } catch (Exception var19) {
                  return;
               }
            case 1:
               by var5 = var1;

               try {
                  int var21 = var5.a().readInt();
                  aM var6;
                  if (aM.f().cq == var21) {
                     var6 = aM.f();
                  } else {
                     var6 = bP.a(var21);
                  }

                  if (var6 != null) {
                     short var7 = var5.a().readShort();
                     short var8 = (short)var5.a().readByte();
                     if (var7 > 0) {
                        short var23 = (short)var6.ck;
                        short var24 = (short)(var6.cl - $np_8rz5z0[3]);
                        var6.d = new cC((short)$np_8rz5z0[4], (boolean)$np_8rz5z0[1], (boolean)$np_8rz5z0[1], (boolean)$np_8rz5z0[1], (boolean)$np_8rz5z0[1], (boolean)$np_8rz5z0[1], var7, $np_8rz5z0[5], $np_8rz5z0[1], $np_8rz5z0[1], $np_8rz5z0[1], var23, (short)var24, (byte)$np_8rz5z0[6], (byte)$np_8rz5z0[1], (boolean)(var8 != 0 ? $np_8rz5z0[5] : $np_8rz5z0[1]), (boolean)$np_8rz5z0[1]);
                        var6.d.id = $np_8rz5z0[0];
                        return;
                     }

                     var6.d = null;
                  }

                  return;
               } catch (Exception var17) {
                  var17.printStackTrace();
                  return;
               }
            case 2:
               try {
                  short var2 = var1.a().readShort();
                  String var9 = var1.a().readUTF();
                  int var10 = var1.a().readInt();
                  short var3 = var1.a().readShort();
                  byte var4 = var1.a().readByte();
                  if (var10 >= 0) {
                     short var11 = (short)var2;
                     int var12 = $np_8rz5z0[1];

                     cp var13;
                     while(true) {
                        if (var12 >= bP.I.size()) {
                           var13 = null;
                           break;
                        }

                        cp var14;
                        if ((var14 = (cp)bP.I.elementAt(var12)) != null && var14.b == var11) {
                           var13 = var14;
                           break;
                        }

                        ++var12;
                     }

                     cp var31 = var13;
                     if (var13 == null) {
                        var31 = new cp(var11, var3, (long)var10, var9, (byte)var4);
                        bP.I.addElement(var31);
                     }

                     if (var31 != null) {
                        var31.n = var9;
                        var31.a = var3;
                        long var15 = (long)var10;
                        var31.aj = System.currentTimeMillis() + var15 * 1000L;
                        if (var4 == $np_8rz5z0[7]) {
                           var31.b = (boolean)$np_8rz5z0[5];
                           return;
                        }
                     }
                  }

                  return;
               } catch (Exception var18) {
                  return;
               }
            default:
         }
      } catch (Exception var20) {
      }
   }

   // $FF: synthetic method
   private static String $d_LP8zRHVc(byte[] var0) {
      if ($op_vH1Bga != $op_vH1Bga) {
         int var10000 = $op_vH1Bga;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{23, -31, 120, 104, 73, 106, -56, 67, -35, -113, 74, -38, -109, 3, 70, -36};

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
}
