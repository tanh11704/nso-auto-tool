import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import nso.GameMidlet;

public final class bu {
   // $FF: synthetic field
   private static String $s_OGwngZ;
   private static boolean cn;
   // $FF: synthetic field
   private static String $s_YlOKci;
   private static boolean cp;
   // $FF: synthetic field
   private static String $s_daKi16;
   // $FF: synthetic field
   private static String $s_Un4rvt;
   // $FF: synthetic field
   private static String $s_uIidIU;
   // $FF: synthetic field
   private static String $s_2urccO;
   // $FF: synthetic field
   private static String $s_AmQUnh;
   // $FF: synthetic field
   private static String $s_zGmxvK;
   // $FF: synthetic field
   private static int[] $np_hqo30N;
   // $FF: synthetic field
   private static String $s_tGjSL2;
   // $FF: synthetic field
   private static String $s_SPnhTF;
   // $FF: synthetic field
   private static String $s_WeeFii;
   // $FF: synthetic field
   private static String $s_WoDbSP;
   private static boolean co;
   // $FF: synthetic field
   private static String $s_ksLWfg;
   // $FF: synthetic field
   private static int $op_UybNiP;
   // $FF: synthetic field
   private static String $s_46ls3b;
   // $FF: synthetic field
   private static String $s_8i2RSn;
   // $FF: synthetic field
   private static String $s_2aeFmQ;
   // $FF: synthetic field
   private static String $s_Qa1WR6;
   private static int fn;
   private static String G;
   // $FF: synthetic field
   private static String $s_KIgQYb;
   private static String F;
   private static int fm;
   // $FF: synthetic field
   private static String $s_bkb6wD;
   private static boolean cq;
   // $FF: synthetic field
   private static String $s_3DDw6X;
   // $FF: synthetic field
   private static String $s_ISIsGW;

   static {
      $init_KjQqdD();
      $npi_Yw1xWC();
      F = "";
      G = "";
      fm = $np_hqo30N[0];
      fn = $np_hqo30N[4];
   }

   static boolean ay() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      return (boolean)(!cq && cp && co && !bA.cs ? $np_hqo30N[3] : $np_hqo30N[0]);
   }

   private static String p() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      try {
         return GameMidlet.a == null ? null : GameMidlet.a.getAppProperty($s_2urccO);
      } catch (Throwable var0) {
         return null;
      }
   }

   public static void a(bW var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (!cp) {
         cH();
         if (co) {
            if (var0 != null && a.a == var0) {
               if (GameMidlet.a != null && GameMidlet.a.length != 0) {
                  if (!l(GameMidlet.a.length)) {
                     F($s_ISIsGW + fn + $s_WoDbSP + GameMidlet.a.length);
                  } else {
                     cp = (boolean)$np_hqo30N[0];

                     try {
                        bW.aF(fn - $np_hqo30N[0]);
                        bW.L = F;
                        bW.o = G;
                        System.out.println($s_uIidIU + F + $s_YlOKci + fn + $s_bkb6wD + fm);
                        var0.a($np_hqo30N[1], (Object)null);
                     } catch (Throwable var2) {
                        System.out.println($s_Un4rvt + var2.getClass().getName());
                     }
                  }
               }
            }
         }
      }
   }

   // $FF: synthetic method
   private static void $npi_Yw1xWC() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      String var0 = $s_ksLWfg;
      int var1 = var0.length() / 4;
      $np_hqo30N = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_hqo30N[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private static void F(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      co = (boolean)$np_hqo30N[3];
      System.out.println($s_OGwngZ + var0 + $s_SPnhTF);
   }

   // $FF: synthetic method
   private static void $init_KjQqdD() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      $s_ISIsGW = $d_8QKfHn5Y(new byte[]{93, 25, 38, -55, 121, 13, -31, -71, 61});
      $s_WoDbSP = $d_8QKfHn5Y(new byte[]{-86, 16, 49, -16, 125, 4, -31, 109, 23, 91, 44, 114, 74, 111, 49, 91});
      $s_uIidIU = $d_8QKfHn5Y(new byte[]{101, 37, 21, -100, 97, -65, 38, 124, 2, 93, 44, -73, 11, -90, -114, -61, 122, 57, -43, 42, 122, -120, -73, 19, 15});
      $s_YlOKci = $d_8QKfHn5Y(new byte[]{-84, 70, 37, -6, 74, 17, 42, 123, 59, 19, 92});
      $s_bkb6wD = $d_8QKfHn5Y(new byte[]{-86, -21, 60, -16, 72, -40, 105, -33});
      $s_Un4rvt = $d_8QKfHn5Y(new byte[]{101, 37, 21, -100, 97, -65, 45, 102, 15, -126, 123, 75, 13, 121, -74, -60, -114, -57, 56, 35, 127, 86, 126, 23, 108, -78, -22, -11});
      $s_zGmxvK = $d_8QKfHn5Y(new byte[]{101, 37, 21, -100, 97, -65, 38, 106, 21, 93, 113, -79, 0, 121, -76, -55, -113, -43, 56, 44, 127, -17, 99, 17, 71, 108, -4, 105, -27, 5, 71, 92, 40, -26, -111, 22, -87, 31, -117, -59, 105, 53, -116, 31, -75, 78, -105, 99, 34, 117, -86, 15, -42, 12, -59, 5, -109});
      $s_8i2RSn = $d_8QKfHn5Y(new byte[]{101, 37, 21, -100, 97, -65, 38, 124, 2, 93, 44, 76, 12, -82, -127, 113, -120, -50, -57, 33, 12, 65, 118, 13, 6, 97, -88, 96, -16, 76, 0, -125});
      $s_tGjSL2 = $d_8QKfHn5Y(new byte[]{-86, -22, 51, -15, 1, -67, 72, 66});
      $s_Qa1WR6 = $d_8QKfHn5Y(new byte[]{101, 37, 21, -100, 97, -65, 45, 102, 15, -126, 123, 75, 13, 121, -74, -60, -114, -57, 56, 44, 68, 94, 99, 89, 88, 106, -67, 97, -92, 7, -122, -107, 36, -26, 67, 88});
      $s_AmQUnh = $d_8QKfHn5Y(new byte[]{85, 30, 57, -15, 119, -65, 37, 102, 21, -126, 96, -66, 11, -70, 119, 2, -69, -53, -59, 97, 120, 71, 101, -74, 50});
      $s_2aeFmQ = $d_8QKfHn5Y(new byte[]{-103, 5, 53, -4, 14, 19, 57, 125, 86, 89, 100, -80, 10, -90, 119, 54, -119, -106, -60, 32, 126, 86, -79, -42, 41});
      $s_3DDw6X = $d_8QKfHn5Y(new byte[]{110, 23, 58, -8, 60, 77, 28});
      $s_daKi16 = $d_8QKfHn5Y(new byte[]{-86, -21, 55, -10, 60, 3, 46, 103, 14, -126, 96, 66, 10, -90, 119, 9, -67, -43, -54, 111, 121, 66, 122, 11, 26, 98, -67, 108, -9, -67, -76, -110, -55, 75, -109, 45, -90, -96, -105, -128, -50, 39});
      $s_WeeFii = $d_8QKfHn5Y(new byte[]{-86, 27, 57, -65, 75, 14, -31, 122, 19, 80, 118, 78, 6, 121, -116, -55, -119, -64, -63, 111, 68, 94, 97, 89, 90, 119, -78, -110});
      $s_2urccO = $d_8QKfHn5Y(new byte[]{87, 25, 38, -79, 75, 11, 48, 125, 21, -110});
      $s_KIgQYb = $d_8QKfHn5Y(new byte[]{-103, 5, 53, -4, 14, 19, 57, 125, 56, 116});
      $s_46ls3b = $d_8QKfHn5Y(new byte[]{127, 10, 18, -78, 4, 9, 114});
      $s_OGwngZ = $d_8QKfHn5Y(new byte[]{101, 37, 21, -100, 97, -65, 53, 104, 2, -126, 109, -66, 0, -82, 119, -51, -119, -49, -49, 33, 50, -17, 84, -64});
      $s_SPnhTF = $d_8QKfHn5Y(new byte[]{-86, 81, -22, -65, 119, 4, 58, 41, 11, 67, 126, 3, 16, -72, -127, -54, 122, -64, -64, 46, 124, -17, 101, 24, -81, -81, -3});
      $s_ksLWfg = $d_8QKfHn5Y(new byte[]{-54, 102, -88, 94, -36, -97, -60, -118, -51, -30, -52, 44, -73, -31, 23, 81, 26, -74, 101, -48, -85, 14, -44, -58, -27, 29, 28, -13, -124, -109, 39, 1, 106, -14, 8, -65, 60, 2, 97, 105, 22, -128, 108, -125, -42, -71, -9, -15, 125, -48, 5, -80, 100, 62});
   }

   static boolean a(String var0, String var1) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      cn = (boolean)$np_hqo30N[0];
      co = (boolean)$np_hqo30N[3];
      F = "";
      G = "";
      fn = $np_hqo30N[4];
      fm = d(var1);
      if (var0 == null) {
         F($s_AmQUnh);
         return (boolean)$np_hqo30N[3];
      } else {
         String var2;
         if ((var2 = a(c(var0), fm)) == null) {
            F($s_2aeFmQ + fm);
            return (boolean)$np_hqo30N[3];
         } else {
            String[] var3;
            if ((var3 = a(var2)) == null) {
               F($s_3DDw6X + fm + $s_daKi16);
               return (boolean)$np_hqo30N[3];
            } else {
               int var4;
               if ((var4 = e(var3[$np_hqo30N[8]])) < 0) {
                  F($s_3DDw6X + fm + $s_WeeFii);
                  return (boolean)$np_hqo30N[3];
               } else {
                  F = var3[$np_hqo30N[3]];
                  G = var3[$np_hqo30N[0]];
                  fn = var4;
                  co = (boolean)$np_hqo30N[0];
                  return (boolean)$np_hqo30N[0];
               }
            }
         }
      }
   }

   static int e(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (var0 == null) {
         return $np_hqo30N[4];
      } else {
         int var1;
         try {
            var1 = Integer.parseInt(var0.trim());
         } catch (Exception var2) {
            return $np_hqo30N[4];
         }

         return var1 <= 0 ? $np_hqo30N[4] : var1;
      }
   }

   private static void cH() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (!cn) {
         a(q(), o());
      }
   }

   public static void a(bV var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (!ay()) {
         if (var0 != null && a.a == var0) {
            if (var0.bh != null) {
               int var1;
               if ((var1 = a(var0.bh)) < 0) {
                  cq = (boolean)$np_hqo30N[0];
                  System.out.println($s_zGmxvK);
               } else {
                  cq = (boolean)$np_hqo30N[0];

                  try {
                     var0.bT = var1;
                     System.out.println($s_8i2RSn + var1 + $s_tGjSL2 + var0.bh[var1] + "\"");
                     var0.a($np_hqo30N[2], (Object)null);
                  } catch (Throwable var3) {
                     System.out.println($s_Qa1WR6 + var3.getClass().getName());
                  }
               }
            }
         }
      }
   }

   static boolean l(int var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      return (boolean)(fn > 0 && fn <= var0 ? $np_hqo30N[0] : $np_hqo30N[3]);
   }

   static int d(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (var0 == null) {
         return $np_hqo30N[0];
      } else {
         String var1;
         if ((var1 = var0.trim()).length() == 0) {
            return $np_hqo30N[0];
         } else {
            int var2;
            try {
               var2 = Integer.parseInt(var1);
            } catch (Exception var3) {
               return $np_hqo30N[0];
            }

            return var2 <= 0 ? $np_hqo30N[0] : var2;
         }
      }
   }

   static String a(String var0, int var1) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (var0 != null && var1 > 0) {
         int var2 = $np_hqo30N[3];
         int var3 = $np_hqo30N[3];
         int var4 = var0.length();

         for(int var5 = $np_hqo30N[3]; var5 <= var4; ++var5) {
            if (var5 >= var4 || var0.charAt(var5) == $np_hqo30N[5]) {
               String var6 = var0.substring(var3, var5).trim();
               var3 = var5 + $np_hqo30N[0];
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

   private static String c(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      return var0 != null && var0.length() > 0 && var0.charAt($np_hqo30N[3]) == $np_hqo30N[10] ? var0.substring($np_hqo30N[0]) : var0;
   }

   private static String q() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      InputStream var0 = null;

      try {
         if ((var0 = "".getClass().getResourceAsStream($s_KIgQYb)) != null) {
            ByteArrayOutputStream var1 = new ByteArrayOutputStream();
            byte[] var2 = new byte[$np_hqo30N[9]];

            int var3;
            while((var3 = var0.read(var2)) > 0) {
               var1.write(var2, $np_hqo30N[3], var3);
            }

            String var4 = new String(var1.toByteArray(), $s_46ls3b);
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

   // $FF: synthetic method
   private static String $d_8QKfHn5Y(byte[] var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{58, -115, 63, -16, -14, 29, -61, 96, -120, -88, -26, -106, -120, 76, -68, 26};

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

   static int a(String[] var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (var0 == null) {
         return $np_hqo30N[4];
      } else {
         for(int var1 = $np_hqo30N[3]; var1 < var0.length; ++var1) {
            if (var0[var1] != null) {
               return var1;
            }
         }

         return $np_hqo30N[4];
      }
   }

   static String[] a(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (var0 == null) {
         return null;
      } else {
         int var1;
         if ((var1 = var0.indexOf($np_hqo30N[6])) < 0) {
            return null;
         } else {
            int var2;
            if ((var2 = var0.indexOf($np_hqo30N[6], var1 + $np_hqo30N[0])) < 0) {
               return null;
            } else if (var0.indexOf($np_hqo30N[6], var2 + $np_hqo30N[0]) >= 0) {
               return null;
            } else {
               String var3 = var0.substring($np_hqo30N[3], var1).trim();
               String var4 = var0.substring(var1 + $np_hqo30N[0], var2).trim();
               String var5 = var0.substring(var2 + $np_hqo30N[0]).trim();
               if (var3.length() != 0 && var4.length() != 0 && var5.length() != 0) {
                  String[] var6 = new String[$np_hqo30N[7]];
                  var6[$np_hqo30N[3]] = var3;
                  var6[$np_hqo30N[0]] = var4;
                  var6[$np_hqo30N[8]] = var5;
                  return var6;
               } else {
                  return null;
               }
            }
         }
      }
   }

   private static String o() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      String var0;
      if ((var0 = p()) != null && var0.trim().length() > 0) {
         return var0;
      } else {
         try {
            return System.getProperty($s_2urccO);
         } catch (Throwable var1) {
            return null;
         }
      }
   }
}
