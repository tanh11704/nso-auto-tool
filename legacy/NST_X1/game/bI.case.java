public final class bI {
   // $FF: synthetic field
   private static int[] $np_qFRFGh;
   // $FF: synthetic field
   private static String $s_fPufOM;
   // $FF: synthetic field
   private static int $op_jU3IDi;

   static {
      $init_kgbYJY();
      $npi_egWRJd();
   }

   // $FF: synthetic method
   private static void $init_kgbYJY() {
      if ($op_jU3IDi != $op_jU3IDi) {
         int var10000 = $op_jU3IDi;
      }

      $s_fPufOM = $d_7T9BmDZV(new byte[]{-118, 76, -103, 92, 94, -8, -100, -91, -107, 93, 104, 79, 67, -55, -67, -96, 23, 93, -82, 54, 43, 107, -15, 20, -59, 109, -72, -87, -77, 25, -115, -36, 103, 45, -2, 6, -5, -101, 1, -57, -128, -60});
   }

   // $FF: synthetic method
   private static String $d_7T9BmDZV(byte[] var0) {
      if ($op_jU3IDi != $op_jU3IDi) {
         int var10000 = $op_jU3IDi;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-11, 33, -94, 127, 121, -122, 63, -121, -1, -118, 96, 2, 88, -19, -115, 19};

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

   public final void z(bx var1) {
      if ($op_jU3IDi != $op_jU3IDi) {
         int var10000 = $op_jU3IDi;
      }

      try {
         switch (var1.a().readByte()) {
            case 0:
               bx var26 = var1;

               try {
                  int var22 = var26.a().readInt();
                  aL var27;
                  if (aL.f().cq == var22) {
                     var27 = aL.f();
                  } else {
                     var27 = bO.a(var22);
                  }

                  if (var27 != null) {
                     var27.f = new aS[$np_qFRFGh[0]];

                     for(int var28 = $np_qFRFGh[1]; var28 < var27.f.length; ++var28) {
                        short var29;
                        if ((var29 = var26.a().readShort()) >= 0) {
                           var27.f[var28] = new aS();
                           var27.f[var28].eQ = var28;
                           var27.f[var28].eZ = $np_qFRFGh[2];
                           var27.f[var28].a = aW.a(var29);
                           var27.f[var28].eT = var26.a().readByte();
                           var27.f[var28].aE = var26.a().readLong();
                           var27.f[var28].eS = var26.a().readByte();
                           byte var30 = var26.a().readByte();
                           var27.f[var28].E = new ct();

                           for(int var25 = $np_qFRFGh[1]; var25 < var30; ++var25) {
                              var27.f[var28].E.addElement(new aT(var26.a().readUnsignedByte(), var26.a().readInt()));
                           }
                        }
                     }
                  }

                  return;
               } catch (Exception var19) {
                  return;
               }
            case 1:
               bx var5 = var1;

               try {
                  int var21 = var5.a().readInt();
                  aL var6;
                  if (aL.f().cq == var21) {
                     var6 = aL.f();
                  } else {
                     var6 = bO.a(var21);
                  }

                  if (var6 != null) {
                     short var7 = var5.a().readShort();
                     short var8 = (short)var5.a().readByte();
                     if (var7 > 0) {
                        short var23 = (short)var6.ck;
                        short var24 = (short)(var6.cl - $np_qFRFGh[3]);
                        var6.d = new cB((short)$np_qFRFGh[4], (boolean)$np_qFRFGh[1], (boolean)$np_qFRFGh[1], (boolean)$np_qFRFGh[1], (boolean)$np_qFRFGh[1], (boolean)$np_qFRFGh[1], var7, $np_qFRFGh[5], $np_qFRFGh[1], $np_qFRFGh[1], $np_qFRFGh[1], var23, (short)var24, (byte)$np_qFRFGh[6], (byte)$np_qFRFGh[1], (boolean)(var8 != 0 ? $np_qFRFGh[5] : $np_qFRFGh[1]), (boolean)$np_qFRFGh[1]);
                        var6.d.id = $np_qFRFGh[0];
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
                     int var12 = $np_qFRFGh[1];

                     co var13;
                     while(true) {
                        if (var12 >= bO.H.size()) {
                           var13 = null;
                           break;
                        }

                        co var14;
                        if ((var14 = (co)bO.H.elementAt(var12)) != null && var14.b == var11) {
                           var13 = var14;
                           break;
                        }

                        ++var12;
                     }

                     co var31 = var13;
                     if (var13 == null) {
                        var31 = new co(var11, var3, (long)var10, var9, (byte)var4);
                        bO.H.addElement(var31);
                     }

                     if (var31 != null) {
                        var31.n = var9;
                        var31.a = var3;
                        long var15 = (long)var10;
                        var31.ak = System.currentTimeMillis() + var15 * 1000L;
                        if (var4 == $np_qFRFGh[7]) {
                           var31.b = (boolean)$np_qFRFGh[5];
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
   private static void $npi_egWRJd() {
      if ($op_jU3IDi != $op_jU3IDi) {
         int var10000 = $op_jU3IDi;
      }

      String var0 = $s_fPufOM;
      int var1 = var0.length() / 4;
      $np_qFRFGh = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_qFRFGh[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }
}
