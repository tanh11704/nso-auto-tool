import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import nso.GameMidlet;

public final class bt {
   // $FF: synthetic field
   private static String $s_RD5XGu;
   // $FF: synthetic field
   private static String $s_S1Iuxy;
   // $FF: synthetic field
   private static int[] $np_GEI7d9;
   private static String G;
   private static boolean cs;
   // $FF: synthetic field
   private static String $s_YDID6e;
   private static String F;
   private static int fn;
   // $FF: synthetic field
   private static String $s_fUYsBU;
   // $FF: synthetic field
   private static String $s_hnecM9;
   // $FF: synthetic field
   private static String $s_xuNXo2;
   // $FF: synthetic field
   private static String $s_RZiMjr;
   private static boolean cp;
   // $FF: synthetic field
   private static String $s_IBTjeW;
   // $FF: synthetic field
   private static String $s_lUBGEf;
   private static int fm;
   // $FF: synthetic field
   private static int $op_4H1wwg;
   // $FF: synthetic field
   private static String $s_YtRihV;
   // $FF: synthetic field
   private static String $s_B4YghW;
   // $FF: synthetic field
   private static String $s_Emd8jg;
   // $FF: synthetic field
   private static String $s_8gU2R7;
   // $FF: synthetic field
   private static String $s_wSLUVO;
   private static boolean cr;
   // $FF: synthetic field
   private static String $s_8jJ6ej;
   private static boolean cq;
   // $FF: synthetic field
   private static String $s_zccjJv;
   // $FF: synthetic field
   private static String $s_vQVh1o;
   // $FF: synthetic field
   private static String $s_6aotTa;
   // $FF: synthetic field
   private static String $s_vDV8bD;
   // $FF: synthetic field
   private static String $s_eaJI0r;
   // $FF: synthetic field
   private static String $s_JPItVr;

   static {
      $init_uKye7F();
      $npi_2lZH05();
      F = "";
      G = "";
      fm = $np_GEI7d9[0];
      fn = $np_GEI7d9[4];
   }

   static boolean az() {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      return (boolean)(!cs && cr && cq && !bz.cu ? $np_GEI7d9[3] : $np_GEI7d9[0]);
   }

   public static void a(bV var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      if (!cr) {
         cG();
         if (cq) {
            if (var0 != null && a.a == var0) {
               if (GameMidlet.a != null && GameMidlet.a.length != 0) {
                  if (!n(GameMidlet.a.length)) {
                     F($s_zccjJv + fn + $s_JPItVr + GameMidlet.a.length);
                  } else {
                     cr = (boolean)$np_GEI7d9[0];

                     try {
                        bV.aG(fn - $np_GEI7d9[0]);
                        bV.L = F;
                        bV.o = G;
                        System.out.println($s_YtRihV + F + $s_lUBGEf + fn + $s_hnecM9 + fm);
                        var0.a($np_GEI7d9[1], (Object)null);
                     } catch (Throwable var2) {
                        System.out.println($s_eaJI0r + var2.getClass().getName());
                     }
                  }
               }
            }
         }
      }
   }

   // $FF: synthetic method
   private static void $npi_2lZH05() {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      String var0 = $s_8gU2R7;
      int var1 = var0.length() / 4;
      $np_GEI7d9 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_GEI7d9[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   static boolean n(int var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      return (boolean)(fn > 0 && fn <= var0 ? $np_GEI7d9[0] : $np_GEI7d9[3]);
   }

   public static void a(bU var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      if (!az()) {
         if (var0 != null && a.a == var0) {
            if (var0.bh != null) {
               int var1;
               if ((var1 = a(var0.bh)) < 0) {
                  cs = (boolean)$np_GEI7d9[0];
                  System.out.println($s_vDV8bD);
               } else {
                  cs = (boolean)$np_GEI7d9[0];

                  try {
                     var0.bT = var1;
                     System.out.println($s_Emd8jg + var1 + $s_xuNXo2 + var0.bh[var1] + "\"");
                     var0.a($np_GEI7d9[2], (Object)null);
                  } catch (Throwable var3) {
                     System.out.println($s_RZiMjr + var3.getClass().getName());
                  }
               }
            }
         }
      }
   }

   static int c(String var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      if (var0 == null) {
         return $np_GEI7d9[0];
      } else {
         String var1;
         if ((var1 = var0.trim()).length() == 0) {
            return $np_GEI7d9[0];
         } else {
            int var2;
            try {
               var2 = Integer.parseInt(var1);
            } catch (Exception var3) {
               return $np_GEI7d9[0];
            }

            return var2 <= 0 ? $np_GEI7d9[0] : var2;
         }
      }
   }

   static String[] a(String var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      if (var0 == null) {
         return null;
      } else {
         int var1;
         if ((var1 = var0.indexOf($np_GEI7d9[6])) < 0) {
            return null;
         } else {
            int var2;
            if ((var2 = var0.indexOf($np_GEI7d9[6], var1 + $np_GEI7d9[0])) < 0) {
               return null;
            } else if (var0.indexOf($np_GEI7d9[6], var2 + $np_GEI7d9[0]) >= 0) {
               return null;
            } else {
               String var3 = var0.substring($np_GEI7d9[3], var1).trim();
               String var4 = var0.substring(var1 + $np_GEI7d9[0], var2).trim();
               String var5 = var0.substring(var2 + $np_GEI7d9[0]).trim();
               if (var3.length() != 0 && var4.length() != 0 && var5.length() != 0) {
                  String[] var6 = new String[$np_GEI7d9[7]];
                  var6[$np_GEI7d9[3]] = var3;
                  var6[$np_GEI7d9[0]] = var4;
                  var6[$np_GEI7d9[8]] = var5;
                  return var6;
               } else {
                  return null;
               }
            }
         }
      }
   }

   static int d(String var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      if (var0 == null) {
         return $np_GEI7d9[4];
      } else {
         int var1;
         try {
            var1 = Integer.parseInt(var0.trim());
         } catch (Exception var2) {
            return $np_GEI7d9[4];
         }

         return var1 <= 0 ? $np_GEI7d9[4] : var1;
      }
   }

   static boolean a(String var0, String var1) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      cp = (boolean)$np_GEI7d9[0];
      cq = (boolean)$np_GEI7d9[3];
      F = "";
      G = "";
      fn = $np_GEI7d9[4];
      fm = c(var1);
      if (var0 == null) {
         F($s_RD5XGu);
         return (boolean)$np_GEI7d9[3];
      } else {
         String var2;
         if ((var2 = a(c(var0), fm)) == null) {
            F($s_YDID6e + fm);
            return (boolean)$np_GEI7d9[3];
         } else {
            String[] var3;
            if ((var3 = a(var2)) == null) {
               F($s_wSLUVO + fm + $s_S1Iuxy);
               return (boolean)$np_GEI7d9[3];
            } else {
               int var4;
               if ((var4 = d(var3[$np_GEI7d9[8]])) < 0) {
                  F($s_wSLUVO + fm + $s_B4YghW);
                  return (boolean)$np_GEI7d9[3];
               } else {
                  F = var3[$np_GEI7d9[3]];
                  G = var3[$np_GEI7d9[0]];
                  fn = var4;
                  cq = (boolean)$np_GEI7d9[0];
                  return (boolean)$np_GEI7d9[0];
               }
            }
         }
      }
   }

   private static void cG() {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      if (!cp) {
         a(q(), o());
      }
   }

   static String a(String var0, int var1) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      if (var0 != null && var1 > 0) {
         int var2 = $np_GEI7d9[3];
         int var3 = $np_GEI7d9[3];
         int var4 = var0.length();

         for(int var5 = $np_GEI7d9[3]; var5 <= var4; ++var5) {
            if (var5 >= var4 || var0.charAt(var5) == $np_GEI7d9[5]) {
               String var6 = var0.substring(var3, var5).trim();
               var3 = var5 + $np_GEI7d9[0];
               if (var6.length() != 0) {
                  ++var2;
                  if (var2 == var1) {
                     return var6;
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static String o() {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      String var0;
      if ((var0 = p()) != null && var0.trim().length() > 0) {
         return var0;
      } else {
         try {
            return System.getProperty($s_6aotTa);
         } catch (Throwable var1) {
            return null;
         }
      }
   }

   static int a(String[] var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      if (var0 == null) {
         return $np_GEI7d9[4];
      } else {
         for(int var1 = $np_GEI7d9[3]; var1 < var0.length; ++var1) {
            if (var0[var1] != null) {
               return var1;
            }
         }

         return $np_GEI7d9[4];
      }
   }

   private static String p() {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      try {
         return GameMidlet.a == null ? null : GameMidlet.a.getAppProperty($s_6aotTa);
      } catch (Throwable var0) {
         return null;
      }
   }

   private static String c(String var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      return var0 != null && var0.length() > 0 && var0.charAt($np_GEI7d9[3]) == $np_GEI7d9[10] ? var0.substring($np_GEI7d9[0]) : var0;
   }

   // $FF: synthetic method
   private static String $d_ZlfZXmmS(byte[] var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-61, -109, 27, 110, 44, -33, 115, -28, -15, 77, 98, 53, 10, 70, 23, 126};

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

   private static String q() {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      InputStream var0 = null;

      try {
         if ((var0 = "".getClass().getResourceAsStream($s_IBTjeW)) != null) {
            ByteArrayOutputStream var1 = new ByteArrayOutputStream();
            byte[] var2 = new byte[$np_GEI7d9[9]];

            int var3;
            while((var3 = var0.read(var2)) > 0) {
               var1.write(var2, $np_GEI7d9[3], var3);
            }

            String var4 = new String(var1.toByteArray(), $s_fUYsBU);
            return var4;
         }
      } catch (Throwable var13) {
         return null;
      } finally {
         try {
            if (var0 != null) {
               var0.close();
            }
         } catch (Throwable var12) {
         }

      }

      return null;
   }

   private static void F(String var0) {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      cq = (boolean)$np_GEI7d9[3];
      System.out.println($s_vQVh1o + var0 + $s_8jJ6ej);
   }

   // $FF: synthetic method
   private static void $init_uKye7F() {
      if ($op_4H1wwg != $op_4H1wwg) {
         int var10000 = $op_4H1wwg;
      }

      $s_zccjJv = $d_ZlfZXmmS(new byte[]{88, -105, 4, 50, -37, 99, -101, -71, 61});
      $s_JPItVr = $d_ZlfZXmmS(new byte[]{-115, 110, 11, 11, -57, 122, -101, 63, 15, -40, 77, 42, 64, -54, 49, 91});
      $s_YtRihV = $d_ZlfZXmmS(new byte[]{112, -69, -41, 103, -61, -51, -36, 46, 56, -46, 77, -19, 1, 19, -23, 37, 93, -73, -9, -43, -28, 126, -51, 19, 15});
      $s_lUBGEf = $d_ZlfZXmmS(new byte[]{-117, -36, 7, 5, -44, 103, -48, 33, 115, 19, 92});
      $s_hnecM9 = $d_ZlfZXmmS(new byte[]{-115, 105, 14, 11, -22, 46, 105, -33});
      $s_eaJI0r = $d_ZlfZXmmS(new byte[]{112, -69, -41, 103, -61, -51, -41, 36, 7, 3, 2, -47, 11, -40, 17, 58, -119, -67, 66, -36, -31, 36, -124, 85, 38, 51, -22, -11});
      $s_vDV8bD = $d_ZlfZXmmS(new byte[]{112, -69, -41, 103, -61, -51, -36, 48, 9, -46, 24, -17, 6, -40, 19, 47, -122, 75, 66, -41, -31, -99, -71, 75, 95, -27, -99, 55, -29, -44, 110, 50, -49, 124, -85, -31, 11, 109, 113, -121, 93, -54, -19, 69, -77, -21, -66, -123, 53, -21, -112, -24, 120, -126, 31, 5, -109});
      $s_Emd8jg = $d_ZlfZXmmS(new byte[]{112, -69, -41, 103, -61, -51, -36, 46, 56, -46, 77, -44, 10, 11, -20, 87, -113, 68, 5, -38, 54, 55, -116, 95, 28, -98, -47, 56, -10, -19, 0, -125});
      $s_xuNXo2 = $d_ZlfZXmmS(new byte[]{-115, 104, 9, 10, 35, 51, 72, 66});
      $s_RZiMjr = $d_ZlfZXmmS(new byte[]{112, -69, -41, 103, -61, -51, -41, 36, 7, 3, 2, -47, 11, -40, 17, 58, -119, -67, 66, -41, -18, 44, -71, 3, 82, -21, -36, 63, -94, -46, 33, 107, 51, 124, 67, 88});
      $s_RD5XGu = $d_ZlfZXmmS(new byte[]{64, -108, 3, 10, -39, -51, -33, 36, 9, 3, 9, -26, 1, 23, 94, 100, -102, 73, 7, -102, -38, 53, -65, -74, 50});
      $s_YDID6e = $d_ZlfZXmmS(new byte[]{-100, -101, -9, 7, 16, 97, -29, 47, 76, -42, 5, -24, 0, 19, 94, 40, -116, 12, 6, -37, -32, 36, -53, -42, 41});
      $s_wSLUVO = $d_ZlfZXmmS(new byte[]{73, 109, 0, 3, 6, 77, 28});
      $s_S1Iuxy = $d_ZlfZXmmS(new byte[]{-115, 105, -11, 1, 6, 113, -44, 37, 4, 3, 9, -38, 0, 19, 94, 111, -104, 75, -16, -120, -37, 48, -128, 81, 16, -29, -36, 52, -11, 28, -45, 116, -20, -55, -87, -42, 8, -42, 77, -38, -50, 39});
      $s_B4YghW = $d_ZlfZXmmS(new byte[]{-115, -103, 3, 88, -43, 124, -101, 32, 11, -47, 23, -42, 4, -40, -21, 47, -116, -66, -5, -120, -18, 44, -69, 3, 80, -20, -78, -110});
      $s_6aotTa = $d_ZlfZXmmS(new byte[]{94, -105, 4, 74, -43, 121, -22, 47, 21, -110});
      $s_IBTjeW = $d_ZlfZXmmS(new byte[]{-100, -101, -9, 7, 16, 97, -29, 47, 56, 116});
      $s_fUYsBU = $d_ZlfZXmmS(new byte[]{118, -120, -24, 77, 46, 9, 114});
      $s_vQVh1o = $d_ZlfZXmmS(new byte[]{112, -69, -41, 103, -61, -51, -17, 50, 56, 3, 12, -26, 6, 11, 94, 35, -116, 69, -3, -38, 28, -99, 84, -64});
      $s_8jJ6ej = $d_ZlfZXmmS(new byte[]{-115, -81, -48, 88, -39, 122, -32, 115, 3, -64, 31, 25, 22, 25, -20, 44, 93, -66, -6, -55, -26, -99, -65, 66, 103, -81, -3});
      $s_8gU2R7 = $d_ZlfZXmmS(new byte[]{-83, -4, -110, -71, 102, -19, 126, -48, -63, 35, -83, 116, -75, 80, 126, -73, 125, 44, -89, 43, -107, -4, 110, -92, -71, 82, 125, -87, -126, 62, 78, -25, 13, 112, 50, 88, -122, 112, -37, 51, -52, 65, 13, -39, -44, 24, -98, 23, -104, 78, -57, 75, 100, 62});
   }
}
