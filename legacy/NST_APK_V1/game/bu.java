import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import nso.GameMidlet;

public final class bu {
   private static String G;
   // $FF: synthetic field
   private static String $s_daKi16;
   private static String F;
   // $FF: synthetic field
   private static String $s_WeeFii;
   // $FF: synthetic field
   private static int[] $np_hqo30N;
   private static boolean cn;
   // $FF: synthetic field
   private static String $s_WoDbSP;
   // $FF: synthetic field
   private static String $s_bkb6wD;
   // $FF: synthetic field
   private static String $s_OGwngZ;
   // $FF: synthetic field
   private static String $s_YlOKci;
   // $FF: synthetic field
   private static String $s_2aeFmQ;
   private static boolean cp;
   private static boolean co;
   private static boolean cq;
   // $FF: synthetic field
   private static String $s_ISIsGW;
   // $FF: synthetic field
   private static String $s_zGmxvK;
   // $FF: synthetic field
   private static String $s_tGjSL2;
   // $FF: synthetic field
   private static String $s_uIidIU;
   // $FF: synthetic field
   private static String $s_Qa1WR6;
   // $FF: synthetic field
   private static String $s_46ls3b;
   // $FF: synthetic field
   private static String $s_2urccO;
   // $FF: synthetic field
   private static String $s_KIgQYb;
   // $FF: synthetic field
   private static String $s_ksLWfg;
   // $FF: synthetic field
   private static String $s_3DDw6X;
   private static int fm;
   // $FF: synthetic field
   private static String $s_SPnhTF;
   // $FF: synthetic field
   private static String $s_Un4rvt;
   // $FF: synthetic field
   private static String $s_AmQUnh;
   // $FF: synthetic field
   private static String $s_8i2RSn;
   // $FF: synthetic field
   private static int $op_UybNiP;
   private static int fn;

   static {
      $init_KjQqdD();
      $npi_Yw1xWC();
      F = "";
      G = "";
      fm = $np_hqo30N[0];
      fn = $np_hqo30N[4];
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

   // $FF: synthetic method
   private static String $d_8QKfHn5Y(byte[] var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{90, -13, 88, -13, 120, 127, -7, -96, 102, -95, 51, 100, 81, 125, -22, -19};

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

   public static void a(bV var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (!ay()) {
         if (var0 != null && a.a == var0) {
            if (var0.bg != null) {
               int var1;
               if ((var1 = a(var0.bg)) < 0) {
                  cq = (boolean)$np_hqo30N[0];
                  System.out.println($s_zGmxvK);
               } else {
                  cq = (boolean)$np_hqo30N[0];

                  try {
                     var0.bT = var1;
                     System.out.println($s_8i2RSn + var1 + $s_tGjSL2 + var0.bg[var1] + "\"");
                     var0.a($np_hqo30N[2], (Object)null);
                  } catch (Throwable var3) {
                     System.out.println($s_Qa1WR6 + var3.getClass().getName());
                  }
               }
            }
         }
      }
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

   private static void cH() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      if (!cn) {
         a(q(), o());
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

   // $FF: synthetic method
   private static void $init_KjQqdD() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      $s_ISIsGW = $d_8QKfHn5Y(new byte[]{62, 102, 35, 40, 4, 73, 42, -71, 61});
      $s_WoDbSP = $d_8QKfHn5Y(new byte[]{-119, 95, 86, 35, 0, 80, 42, 39, -53, 39, 112, 64, 67, -24, 49, 91});
      $s_uIidIU = $d_8QKfHn5Y(new byte[]{70, 10, 114, 119, 12, 39, 105, 54, -42, 61, 112, 5, -4, -89, -102, -55, 89, -122, -46, -55, 3, 84, 120, 19, 15});
      $s_YlOKci = $d_8QKfHn5Y(new byte[]{-113, 45, 34, 25, 51, 77, 109, 49, -81, 19, 92});
      $s_bkb6wD = $d_8QKfHn5Y(new byte[]{-119, 88, 45, 35, 53, 4, 105, -33});
      $s_Un4rvt = $d_8QKfHn5Y(new byte[]{70, 10, 114, 119, 12, 39, 86, 44, -61, -20, -67, 25, -122, -34, -126, -16, -19, -116, 97, -50, 14, 14, 1, 93, -4, -36, -22, -11});
      $s_zGmxvK = $d_8QKfHn5Y(new byte[]{70, 10, 114, 119, 12, 39, 105, 32, -59, 61, -117, 7, -7, -34, -124, -57, -20, -70, 97, -57, 14, 119, 4, 91, -101, 18, -96, -33, 126, 98, -13, -40, -53, -115, -10, -3, -44, -121, -52, -113, -71, 85, -48, -83, 46, 79, 35, 105, 65, 26, -65, -30, -89, -88, -82, 5, -109});
      $s_8i2RSn = $d_8QKfHn5Y(new byte[]{70, 10, 114, 119, 12, 39, 105, 54, -42, 61, 112, 18, -123, -81, -111, -97, -21, -75, -96, -16, 113, 29, 57, 71, -38, 9, 108, -42, 9, 41, 0, -125});
      $s_tGjSL2 = $d_8QKfHn5Y(new byte[]{-119, 89, 84, 32, 108, 25, 72, 66});
      $s_Qa1WR6 = $d_8QKfHn5Y(new byte[]{70, 10, 114, 119, 12, 39, 86, 44, -61, -20, -67, 25, -122, -34, -126, -16, -19, -116, 97, -57, 9, 6, 4, -109, -120, 20, 103, -41, -67, 96, -78, -93, -57, -115, 67, 88});
      $s_AmQUnh = $d_8QKfHn5Y(new byte[]{54, 101, 46, 32, 6, 39, 110, 44, -59, -20, -76, 12, -4, -93, -61, -114, -104, -72, -94, -80, 5, 31, 14, -74, 50});
      $s_2aeFmQ = $d_8QKfHn5Y(new byte[]{122, 106, 82, 23, 127, 75, 66, 55, -118, 33, -72, 6, -125, -89, -61, -62, -22, -3, -91, -13, 15, 14, 122, -42, 41});
      $s_3DDw6X = $d_8QKfHn5Y(new byte[]{77, 92, 47, 27, 65, 77, 28});
      $s_daKi16 = $d_8QKfHn5Y(new byte[]{-119, 88, 80, 29, 65, 91, 81, 45, -62, -20, -76, 16, -125, -89, -61, -121, -98, -70, -33, -126, 4, 26, 61, 65, -50, 12, 103, -46, 8, 58, -92, -98, -22, -8, -12, -60, -41, -4, -8, 74, -50, 39});
      $s_WeeFii = $d_8QKfHn5Y(new byte[]{-119, 104, 46, 82, 50, 86, 42, 48, -57, 62, -118, 28, -1, -34, -100, -57, -22, -113, -90, -126, 9, 6, 10, -109, -114, 27, -78, -110});
      $s_2urccO = $d_8QKfHn5Y(new byte[]{52, 102, 35, 96, 50, 83, 91, 55, 21, -110});
      $s_KIgQYb = $d_8QKfHn5Y(new byte[]{122, 106, 82, 23, 127, 75, 66, 55, 56, 116});
      $s_46ls3b = $d_8QKfHn5Y(new byte[]{92, 121, 119, 97, 105, 9, 114});
      $s_OGwngZ = $d_8QKfHn5Y(new byte[]{70, 10, 114, 119, 12, 39, 94, 34, -42, -20, -73, 12, -7, -81, -61, -53, -22, -76, -40, -16, 91, 119, 84, -64});
      $s_SPnhTF = $d_8QKfHn5Y(new byte[]{-119, 30, 127, 82, 6, 80, 93, -29, -33, 47, -126, 81, -119, -99, -111, -58, 89, -113, -39, -59, 1, 119, 14, 82, -125, -81, -3});
      $s_ksLWfg = $d_8QKfHn5Y(new byte[]{-87, -51, -79, -75, -95, -57, -49, 64, 29, -116, 16, -78, 40, 102, 35, 127, 121, 29, 2, 35, -46, -42, -33, 12, 117, 125, -64, 97, -99, 20, 19, 47, 9, -127, 17, 82, 65, -102, 106, 35, 10, -18, -80, 17, -49, -34, -61, -33, -98, -1, 98, 67, 100, 62});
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

   static boolean ay() {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      return (boolean)(!cq && cp && co && !bA.cs ? $np_hqo30N[3] : $np_hqo30N[0]);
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

   static boolean l(int var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      return (boolean)(fn > 0 && fn <= var0 ? $np_hqo30N[0] : $np_hqo30N[3]);
   }

   private static void F(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      co = (boolean)$np_hqo30N[3];
      System.out.println($s_OGwngZ + var0 + $s_SPnhTF);
   }

   private static String c(String var0) {
      if ($op_UybNiP != $op_UybNiP) {
         int var10000 = $op_UybNiP;
      }

      return var0 != null && var0.length() > 0 && var0.charAt($np_hqo30N[3]) == $np_hqo30N[10] ? var0.substring($np_hqo30N[0]) : var0;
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
}
