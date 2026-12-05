import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.TextBox;
import nso.GameMidlet;

public final class cn implements cb {
   public boolean d;
   private String R = "";
   private int h;
   public static cj b;
   // $FF: synthetic field
   private static String $s_j5iGNj;
   // $FF: synthetic field
   private static int $op_DwPR8w;
   public String E = "";
   // $FF: synthetic field
   private static String $s_Rd2Dkc;
   private int k;
   // $FF: synthetic field
   private static int[] $np_h7Oa1o;
   private static String[] be;
   // $FF: synthetic field
   private static String $s_v2aoGf;
   // $FF: synthetic field
   private static String $s_FgE8Wc;
   // $FF: synthetic field
   private static String $s_geFii4;
   // $FF: synthetic field
   private static String $s_LCua8q;
   private static int hO;
   private static final int[] aF;
   // $FF: synthetic field
   private static String $s_cgj09W;
   private int g;
   private int f;
   public static boolean h;
   private int bP;
   // $FF: synthetic field
   private static String $s_5FvCJ8;
   public boolean dD;
   // $FF: synthetic field
   private static String $s_stOSbf;
   private Command r;
   // $FF: synthetic field
   private static String $s_DOs0Kn;
   public bZ ax;
   public int a;
   public String z = "";
   // $FF: synthetic field
   private static String $s_BYigem;
   public int ca;
   // $FF: synthetic field
   private static String $s_uLDCEM;
   // $FF: synthetic field
   private static String $s_PZ9BfR;
   private int j;
   // $FF: synthetic field
   private static String $s_T5Xxkw;
   private static String[] i;
   // $FF: synthetic field
   private static String $s_QoIdd4;
   // $FF: synthetic field
   private static String $s_Dcro1D;
   // $FF: synthetic field
   private static String $s_LeJKny;
   private int hE;
   // $FF: synthetic field
   private static String $s_A6dQDr;
   private int hN;
   // $FF: synthetic field
   private static String $s_go5L7E;
   public int bR;
   public String w;
   public static GameMidlet b;
   private static int ce;
   private int e;
   // $FF: synthetic field
   private static String $s_aUY5kg;
   public int E;
   private String T = "";
   private static int bY;
   // $FF: synthetic field
   private static String $s_jnSEva;
   private int i;
   // $FF: synthetic field
   private static String $s_zLrImL;
   private String S = "";

   public cn() {
      this.e = $np_h7Oa1o[1];
      this.f = $np_h7Oa1o[1];
      this.g = $np_h7Oa1o[12];
      this.bP = $np_h7Oa1o[1];
      this.hE = $np_h7Oa1o[13];
      this.h = $np_h7Oa1o[1];
      this.i = $np_h7Oa1o[1];
      this.j = $np_h7Oa1o[14];
      this.k = $np_h7Oa1o[1];
      this.hN = $np_h7Oa1o[1];
      this.w = "";
      this.R = "";
      bY = aK.o.r() + $np_h7Oa1o[5];
      this.ax = new bZ(bM.ar, this, $np_h7Oa1o[15], (Object)null);
      if (bG.f($s_geFii4) == $np_h7Oa1o[5]) {
         h = (boolean)$np_h7Oa1o[5];
      }

   }

   static {
      $init_xDWPSN();
      $npi_xbudSU();
      ce = $np_h7Oa1o[3];
      int[] var10000 = new int[$np_h7Oa1o[34]];
      var10000[$np_h7Oa1o[1]] = $np_h7Oa1o[35];
      var10000[$np_h7Oa1o[5]] = $np_h7Oa1o[29];
      var10000[$np_h7Oa1o[3]] = $np_h7Oa1o[36];
      var10000[$np_h7Oa1o[2]] = $np_h7Oa1o[37];
      var10000[$np_h7Oa1o[0]] = $np_h7Oa1o[38];
      var10000[$np_h7Oa1o[32]] = $np_h7Oa1o[0];
      var10000[$np_h7Oa1o[38]] = $np_h7Oa1o[3];
      aF = var10000;
      bY = $np_h7Oa1o[1];
      String[] var0 = new String[$np_h7Oa1o[18]];
      var0[$np_h7Oa1o[1]] = " 0";
      var0[$np_h7Oa1o[5]] = $s_LeJKny;
      var0[$np_h7Oa1o[3]] = $s_cgj09W;
      var0[$np_h7Oa1o[2]] = $s_stOSbf;
      var0[$np_h7Oa1o[0]] = $s_5FvCJ8;
      var0[$np_h7Oa1o[32]] = $s_LCua8q;
      var0[$np_h7Oa1o[38]] = $s_zLrImL;
      var0[$np_h7Oa1o[34]] = $s_A6dQDr;
      var0[$np_h7Oa1o[19]] = $s_aUY5kg;
      var0[$np_h7Oa1o[37]] = $s_jnSEva;
      var0[$np_h7Oa1o[14]] = "*";
      var0[$np_h7Oa1o[36]] = "#";
      i = var0;
      var0 = new String[$np_h7Oa1o[18]];
      var0[$np_h7Oa1o[1]] = "0";
      var0[$np_h7Oa1o[5]] = "1";
      var0[$np_h7Oa1o[3]] = $s_go5L7E;
      var0[$np_h7Oa1o[2]] = $s_j5iGNj;
      var0[$np_h7Oa1o[0]] = $s_PZ9BfR;
      var0[$np_h7Oa1o[32]] = $s_LCua8q;
      var0[$np_h7Oa1o[38]] = $s_Dcro1D;
      var0[$np_h7Oa1o[34]] = $s_A6dQDr;
      var0[$np_h7Oa1o[19]] = $s_FgE8Wc;
      var0[$np_h7Oa1o[37]] = $s_T5Xxkw;
      var0[$np_h7Oa1o[14]] = "0";
      var0[$np_h7Oa1o[36]] = "0";
      be = var0;
      var0 = new String[$np_h7Oa1o[0]];
      var0[$np_h7Oa1o[1]] = $s_BYigem;
      var0[$np_h7Oa1o[5]] = $s_QoIdd4;
      var0[$np_h7Oa1o[3]] = $s_uLDCEM;
      var0[$np_h7Oa1o[2]] = $s_DOs0Kn;
      hO = $np_h7Oa1o[36];
      int[][] var3 = new int[$np_h7Oa1o[39]][];
      int var10002 = $np_h7Oa1o[1];
      int[] var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[24];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[6];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[5];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[40];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[41];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[3];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[42];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[43];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[2];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[44];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[45];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[0];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[46];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[47];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[32];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[48];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[49];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[38];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[50];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[51];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[34];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[52];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[53];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[19];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[54];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[55];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[37];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[7];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[56];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[14];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[25];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[57];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[36];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[27];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[58];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[18];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[59];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[60];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[16];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[61];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[10];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[29];
      var10003 = new int[$np_h7Oa1o[2]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[62];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[63];
      var10003[$np_h7Oa1o[3]] = $np_h7Oa1o[11];
      var3[var10002] = var10003;
      var10002 = $np_h7Oa1o[30];
      var10003 = new int[$np_h7Oa1o[3]];
      var10003[$np_h7Oa1o[1]] = $np_h7Oa1o[64];
      var10003[$np_h7Oa1o[5]] = $np_h7Oa1o[65];
      var3[var10002] = var10003;
      int var10001 = $np_h7Oa1o[66];
      int[] var19 = new int[$np_h7Oa1o[3]];
      var19[$np_h7Oa1o[1]] = $np_h7Oa1o[67];
      var19[$np_h7Oa1o[5]] = $np_h7Oa1o[68];
      var3[var10001] = var19;
   }

   private void ij() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      if (this.k == $np_h7Oa1o[3]) {
         this.T = this.S;
      } else {
         this.T = this.R;
      }

      if (this.bP < 0 && aK.o.c(this.T) + this.bP < this.a - $np_h7Oa1o[0] - $np_h7Oa1o[16]) {
         this.bP = this.a - $np_h7Oa1o[14] - aK.o.c(this.T);
      }

      if (this.bP + aK.o.c(this.T.substring($np_h7Oa1o[1], this.e)) <= 0) {
         this.bP = -aK.o.c(this.T.substring($np_h7Oa1o[1], this.e));
         this.bP += $np_h7Oa1o[17];
      } else if (this.bP + aK.o.c(this.T.substring($np_h7Oa1o[1], this.e)) >= this.a - $np_h7Oa1o[18]) {
         this.bP = this.a - $np_h7Oa1o[14] - aK.o.c(this.T.substring($np_h7Oa1o[1], this.e)) - $np_h7Oa1o[19];
      }

      if (this.bP > 0) {
         this.bP = $np_h7Oa1o[1];
      }

   }

   public final boolean m(int var1) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      if (var1 != $np_h7Oa1o[19] && var1 != $np_h7Oa1o[20] && var1 != $np_h7Oa1o[21]) {
         if (var1 >= $np_h7Oa1o[8] && var1 <= $np_h7Oa1o[11] && !h) {
            h = (boolean)$np_h7Oa1o[5];
            bG.c($s_geFii4, $np_h7Oa1o[5]);
         }

         if (h) {
            if (var1 == $np_h7Oa1o[22]) {
               if (var1 == this.hE && this.h < aF[ce]) {
                  this.R = this.R.substring($np_h7Oa1o[1], this.e - $np_h7Oa1o[5]) + $np_h7Oa1o[23];
                  this.T = this.R;
                  this.ik();
                  this.ij();
                  this.hE = $np_h7Oa1o[13];
                  return (boolean)$np_h7Oa1o[1];
               }

               this.hE = $np_h7Oa1o[22];
            }

            if (var1 >= $np_h7Oa1o[24]) {
               this.aH(var1);
               return (boolean)$np_h7Oa1o[1];
            }
         }

         if (var1 == hO) {
            this.hN += $np_h7Oa1o[5];
            if (this.hN > $np_h7Oa1o[2]) {
               this.hN = $np_h7Oa1o[1];
            }

            this.h = $np_h7Oa1o[5];
            this.hE = var1;
            return (boolean)$np_h7Oa1o[1];
         } else {
            if (var1 == $np_h7Oa1o[25]) {
               var1 = $np_h7Oa1o[26];
            }

            if (var1 == $np_h7Oa1o[27]) {
               var1 = $np_h7Oa1o[28];
            }

            if (var1 >= $np_h7Oa1o[6] && var1 <= $np_h7Oa1o[28]) {
               if (this.k != 0 && this.k != $np_h7Oa1o[3] && this.k != $np_h7Oa1o[2]) {
                  if (this.k == $np_h7Oa1o[5]) {
                     this.aH(var1);
                     this.h = $np_h7Oa1o[5];
                  }
               } else {
                  String[] var2;
                  if (this.k != $np_h7Oa1o[3] && this.k != $np_h7Oa1o[2]) {
                     var2 = i;
                  } else {
                     var2 = be;
                  }

                  if (var1 == this.hE) {
                     this.i = (this.i + $np_h7Oa1o[5]) % var2[var1 - $np_h7Oa1o[6]].length();
                     char var3 = var2[var1 - $np_h7Oa1o[6]].charAt(this.i);
                     if (this.hN == 0) {
                        var3 = Character.toLowerCase(var3);
                     } else if (this.hN == $np_h7Oa1o[5]) {
                        var3 = Character.toUpperCase(var3);
                     } else if (this.hN == $np_h7Oa1o[3]) {
                        var3 = Character.toUpperCase(var3);
                     } else {
                        var3 = var2[var1 - $np_h7Oa1o[6]].charAt(var2[var1 - $np_h7Oa1o[6]].length() - $np_h7Oa1o[5]);
                     }

                     String var4 = this.R.substring($np_h7Oa1o[1], this.e - $np_h7Oa1o[5]) + var3;
                     if (this.e < this.R.length()) {
                        var4 = var4 + this.R.substring(this.e, this.R.length());
                     }

                     this.R = var4;
                     this.h = aF[ce];
                     this.ik();
                  } else if (this.R.length() < this.g) {
                     if (this.hN == $np_h7Oa1o[5] && this.hE != $np_h7Oa1o[13]) {
                        this.hN = $np_h7Oa1o[1];
                     }

                     this.i = $np_h7Oa1o[1];
                     char var6 = var2[var1 - $np_h7Oa1o[6]].charAt(this.i);
                     if (this.hN == 0) {
                        var6 = Character.toLowerCase(var6);
                     } else if (this.hN == $np_h7Oa1o[5]) {
                        var6 = Character.toUpperCase(var6);
                     } else if (this.hN == $np_h7Oa1o[3]) {
                        var6 = Character.toUpperCase(var6);
                     } else {
                        var6 = var2[var1 - $np_h7Oa1o[6]].charAt(var2[var1 - $np_h7Oa1o[6]].length() - $np_h7Oa1o[5]);
                     }

                     String var8 = this.R.substring($np_h7Oa1o[1], this.e) + var6;
                     if (this.e < this.R.length()) {
                        var8 = var8 + this.R.substring(this.e, this.R.length());
                     }

                     this.R = var8;
                     this.h = aF[ce];
                     this.e += $np_h7Oa1o[5];
                     this.ik();
                     this.ij();
                  }

                  this.hE = var1;
               }
            } else {
               this.i = $np_h7Oa1o[1];
               this.hE = $np_h7Oa1o[13];
               if (var1 == $np_h7Oa1o[29]) {
                  if (this.e > 0) {
                     this.e -= $np_h7Oa1o[5];
                     this.ij();
                     this.j = $np_h7Oa1o[14];
                     return (boolean)$np_h7Oa1o[1];
                  }
               } else if (var1 == $np_h7Oa1o[30]) {
                  if (this.e < this.R.length()) {
                     this.e += $np_h7Oa1o[5];
                     this.ij();
                     this.j = $np_h7Oa1o[14];
                     return (boolean)$np_h7Oa1o[1];
                  }
               } else {
                  if (var1 == $np_h7Oa1o[31]) {
                     this.ii();
                     return (boolean)$np_h7Oa1o[1];
                  }

                  this.hE = var1;
               }
            }

            return (boolean)$np_h7Oa1o[5];
         }
      } else {
         this.ii();
         return (boolean)$np_h7Oa1o[5];
      }
   }

   // $FF: synthetic method
   private static void $init_xDWPSN() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      $s_v2aoGf = $d_HFBkAKf6(new byte[]{87, -21, 42, 76, 32, 3, 26, -102});
      $s_geFii4 = $d_HFBkAKf6(new byte[]{-127, -3, 61, 95, 17, -4, 47, 24});
      $s_LeJKny = $d_HFBkAKf6(new byte[]{60, 54, -40, 104, -20, 22, -16, 60, 115, -60, -23, -47, -64, 104, 76, 51, -98, -41, 42, -60, -48, 25, 117, 79, 45, -70, 48, 31, -122, -5, -93, 53, -17, -115, 75, -2, 90, -95});
      $s_cgj09W = $d_HFBkAKf6(new byte[]{113, -24, 63, 31, 66, -44, 98, -94, -95, 110, 103, 116, 94, -41, 60, -71, 7, 120, 73, 71, 80, -60, 57, -53, -15, 94, -67, 70, 71, -55, 37, -112, 29, 46, -65, 46, -85, 102, 32, 36, -111, 103, -4, -28, 56, 8, -39, 89, -72, -51, 126, -56, 31});
      $s_stOSbf = $d_HFBkAKf6(new byte[]{118, -17, 34, 28, 65, -28, 98, -75, -97, 64, 37, 127, -74, -41, 60, -59, 33, 80, -95, 60, 107, -60, 57, -13, -15, 93, 85, 70, 70, -31, 37, -109, 53, -53, -9, 64, 50, 97, 8});
      $s_5FvCJ8 = $d_HFBkAKf6(new byte[]{123, -14, 33, 29, 66, -64, 98, -74, -95, 109, -115, 117, 64, -41, 51, -109, -106, 94, 56});
      $s_LCua8q = $d_HFBkAKf6(new byte[]{120, -15, 36, 18, -50, 74});
      $s_zLrImL = $d_HFBkAKf6(new byte[]{125, -12, 43, 19, 66, -70, 98, -116, -95, 109, -117, 116, 76, -41, 51, -107, 7, 110, 73, 68, 76, -60, 58, -33, -15, 93, -95, 70, 70, -35, 37, -109, 9, 44, -39, 46, -86, 114, 32, 39, -123, 103, -1, -8, 56, 9, 53, 89, -65, -39, 66, 10, -29});
      $s_A6dQDr = $d_HFBkAKf6(new byte[]{-126, -5, 46, 92, -42, 96, 117});
      $s_aUY5kg = $d_HFBkAKf6(new byte[]{-122, -1, 18, 17, 66, -67, 98, -123, -95, 109, 99, 114, 64, -41, 51, -67, 4, 106, 73, 68, 84, -60, 58, -57, -15, 93, -71, 70, 70, 53, 37, -109, 97, -94, -3, -39});
      $s_jnSEva = $d_HFBkAKf6(new byte[]{-117, -62, 17, 87, -44, -86, 100, 125, -121, 117, 37, 124, -78, -41, 51, -63, 33, 81, -99, -58, -44, -120});
      $s_go5L7E = $d_HFBkAKf6(new byte[]{113, -24, 63, 31, -108, 16});
      $s_j5iGNj = $d_HFBkAKf6(new byte[]{118, -17, 34, 28, -4, -50});
      $s_PZ9BfR = $d_HFBkAKf6(new byte[]{123, -14, 33, 29, 101, -116});
      $s_Dcro1D = $d_HFBkAKf6(new byte[]{125, -12, 43, 19, 55, 8});
      $s_FgE8Wc = $d_HFBkAKf6(new byte[]{-122, -1, 18, 17, -128, -61});
      $s_T5Xxkw = $d_HFBkAKf6(new byte[]{-117, -62, 17, 87, -44, 78, -73});
      $s_BYigem = $d_HFBkAKf6(new byte[]{113, -24, 63, 120, 98});
      $s_QoIdd4 = $d_HFBkAKf6(new byte[]{81, -24, 63, 0, 66});
      $s_uLDCEM = $d_HFBkAKf6(new byte[]{81, 8, -33, -4, 66});
      $s_DOs0Kn = $d_HFBkAKf6(new byte[]{65, 56, -17, -66, 50});
      $s_Rd2Dkc = $d_HFBkAKf6(new byte[]{18, 74, -104, 45, -115, 119, -89, 66, 66, 40, 26, -76, -7, -74, 118, 24, -62, -101, 104, -7, -67, 39, -9, 45, 18, 24, -54, 25, 9, 102, 70, 17, -78, -22, 56, -114, 109, -41, 7, 68, 34, 72, -70, -74, 89, 86, -106, 32, 98, 58, 9, 92, -63, 90, -106, 15, 51, -11, 34, -119, 105, 6, -26, -32, 82, 10, -33, -84, 37, -73, 103, -126, -107, -24, 90, -7, -127, -10, 54, -58, 14, 90, -88, 57, -11, -70, 118, -81, -109, -107, 75, 100, -127, -90, 6, 22, 55, 54, 120, 9, -83, 32, -57, 34, 98, -87, -6, 89, 25, -74, 86, 102, -94, -128, 72, -39, 93, -115, 23, 18, 50, -107, -86, 9, 41, -103, -90, -74, -110, -44, 24, -87, 13, -26, 39, -62, -62, 85, -102, 57, 121, 51, -10, 88, -24, -40, 22, -65, -21, -89, 119, -78, -117, -104, 74, -23, -97, -26, -58, -42, 63, 106, -72, 73, -28, 87, -121, 98, -68, -56, 58, -103, -56, -42, 22, 38, -79, -70, -120, 25, -48, 7, -41, 82, 64, 56, -22, 73, 61, -122, 102, 118, -121, -118, 88, -23, -16, 55, -25, 2, 78, 104, -38, 121, -3, 118, -74, 70, -43, -38, 40, -71, 54, -25, 55, -14, -100, 88, -118, 41, -105, 38, -122, -106, 43, 42, -8, -119, 98, -105, 71, -94, -86, -120, 122, -39, 95, 22, -42, -26, 109, 122, -56, 89, 19, -57, -105, -110, -78, -74, -67, -119, -87, -58, 5, 54, 18, 74, 41, 41, -115, 119, -26, 66, 66, 40, -38, -71, -7, -74, -3, 6, -62, -102, 26, -7, -67, 39, 102, 50, 18, 24, -38, 105, 9, 102, 114, 86, -78, -22, -124, 74, 102});
   }

   public static boolean a(char var0) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      return (boolean)((var0 < $np_h7Oa1o[6] || var0 > $np_h7Oa1o[7]) && (var0 < $np_h7Oa1o[8] || var0 > $np_h7Oa1o[9]) && (var0 < $np_h7Oa1o[10] || var0 > $np_h7Oa1o[11]) ? $np_h7Oa1o[1] : $np_h7Oa1o[5]);
   }

   public final void aI(int var1) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      this.g = var1;
   }

   public final void a(int var1, Object var2) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      switch (var1) {
         case 1000:
            this.ii();
         default:
      }
   }

   public final void aJ(int var1) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      this.k = var1;
   }

   public final void at(aL var1) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      var1.g($np_h7Oa1o[1], $np_h7Oa1o[1], a.h, a.i);
      boolean var2 = this.d;
      if (this.k == $np_h7Oa1o[3]) {
         this.T = this.S;
      } else {
         this.T = this.R;
      }

      if (this.T.equals("")) {
         this.T = this.E;
      }

      aF.a(var1, var2, this.E, this.bR, this.a, this.ca, $np_h7Oa1o[0] + this.bP + this.E, this.bR + (this.ca - aK.o.r()) / $np_h7Oa1o[3], this.T);
      var1.g(this.E + $np_h7Oa1o[2], this.bR + $np_h7Oa1o[5], this.a - $np_h7Oa1o[0], this.ca - $np_h7Oa1o[0]);
      var1.u($np_h7Oa1o[1]);
      if (this.d && this.h == 0 && (this.j > 0 || this.f / $np_h7Oa1o[32] % $np_h7Oa1o[3] == 0)) {
         var1.u($np_h7Oa1o[33]);
         var1.f($np_h7Oa1o[32] + this.bP + this.E + aK.o.c(this.T.substring($np_h7Oa1o[1], this.e)) - $np_h7Oa1o[5], this.bR + (this.ca - bY) / $np_h7Oa1o[3] + $np_h7Oa1o[5], $np_h7Oa1o[5], bY);
      }

   }

   public final void ih() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      this.r = new Command(bM.aS, $np_h7Oa1o[0], $np_h7Oa1o[1]);
      TextBox var1;
      (var1 = new TextBox(this.w, "", this.g, $np_h7Oa1o[1])).addCommand(this.r);
      var1.addCommand(new Command($s_v2aoGf, $np_h7Oa1o[2], $np_h7Oa1o[1]));
      var1.setCommandListener(new co(this, var1));

      try {
         if (this.k == $np_h7Oa1o[3]) {
            var1.setConstraints($np_h7Oa1o[4]);
         } else if (this.k == $np_h7Oa1o[5]) {
            var1.setConstraints($np_h7Oa1o[3]);
         } else {
            var1.setConstraints($np_h7Oa1o[1]);
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      var1.setString(this.R);
      var1.setMaxSize(this.g);
      Display.getDisplay(b).setCurrent(var1);
   }

   public final void il() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      this.f += $np_h7Oa1o[5];
      if (this.h > 0) {
         this.h -= $np_h7Oa1o[5];
         if (this.h == 0) {
            this.i = $np_h7Oa1o[1];
            if (this.hN == $np_h7Oa1o[5] && this.hE != hO) {
               this.hN = $np_h7Oa1o[1];
            }

            this.hE = $np_h7Oa1o[13];
            this.ik();
         }
      }

      if (this.j > 0) {
         this.j -= $np_h7Oa1o[5];
      }

      if (a.n) {
         if (a.a == bU.b) {
            if (bU.b == null) {
               bU.b = new bU();
            }

            int var1 = bU.b.c.bR;
            if (!a.b(this.E, this.bR - var1, this.a, this.ca)) {
               this.d = (boolean)$np_h7Oa1o[1];
               return;
            }

            this.ih();
            return;
         }

         if (a.b(this.E, this.bR, this.a, this.ca)) {
            this.ih();
            return;
         }

         this.d = (boolean)$np_h7Oa1o[1];
      }

   }

   private void ik() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      if (this.k == $np_h7Oa1o[3]) {
         this.S = "";

         for(int var1 = $np_h7Oa1o[1]; var1 < this.R.length(); ++var1) {
            this.S = this.S + "*";
         }

         if (this.h > 0 && this.e > 0) {
            this.S = this.S.substring($np_h7Oa1o[1], this.e - $np_h7Oa1o[5]) + this.R.charAt(this.e - $np_h7Oa1o[5]) + this.S.substring(this.e, this.S.length());
         }
      }

   }

   public final void ii() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      if (this.e > 0 && this.R.length() > 0) {
         this.R = this.R.substring($np_h7Oa1o[1], this.e - $np_h7Oa1o[5]) + this.R.substring(this.e, this.R.length());
         this.e -= $np_h7Oa1o[5];
         this.ij();
         this.ik();
      }

   }

   public final void ah(String var1) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      if (var1 != null) {
         this.hE = $np_h7Oa1o[13];
         this.h = $np_h7Oa1o[1];
         this.i = $np_h7Oa1o[1];
         this.R = var1;
         this.T = var1;
         this.ik();
         this.e = var1.length();
         this.ij();
      }

   }

   public final String w() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      return this.R;
   }

   private void aH(int var1) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      if ((this.k != $np_h7Oa1o[3] && this.k != $np_h7Oa1o[2] || var1 >= $np_h7Oa1o[6] && var1 <= $np_h7Oa1o[7] || var1 >= $np_h7Oa1o[8] && var1 <= $np_h7Oa1o[9] || var1 >= $np_h7Oa1o[10] && var1 <= $np_h7Oa1o[11]) && this.R.length() < this.g) {
         String var2 = this.R.substring($np_h7Oa1o[1], this.e) + (char)var1;
         if (this.e < this.R.length()) {
            var2 = var2 + this.R.substring(this.e, this.R.length());
         }

         this.R = var2;
         this.e += $np_h7Oa1o[5];
         this.ik();
         this.ij();
      }

   }

   // $FF: synthetic method
   private static void $npi_xbudSU() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      String var0 = $s_Rd2Dkc;
      int var1 = var0.length() / 4;
      $np_h7Oa1o = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_h7Oa1o[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void au(aL var1) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      boolean var2 = this.d;
      if (this.k == $np_h7Oa1o[3]) {
         this.T = this.S;
      } else {
         this.T = this.R;
      }

      if (this.T.equals("")) {
         this.T = this.E;
      }

      aF.a(var1, var2, this.E, this.bR, this.a, $np_h7Oa1o[0] + this.bP + this.E, this.bR + (this.ca - aK.o.r()) / $np_h7Oa1o[3], this.T);
      var1.u($np_h7Oa1o[1]);
      if (this.d && this.h == 0 && (this.j > 0 || this.f / $np_h7Oa1o[32] % $np_h7Oa1o[3] == 0)) {
         var1.u($np_h7Oa1o[33]);
         var1.f($np_h7Oa1o[32] + this.bP + this.E + aK.o.c(this.T.substring($np_h7Oa1o[1], this.e)) - $np_h7Oa1o[5], this.bR + (this.ca - bY) / $np_h7Oa1o[3] + $np_h7Oa1o[5], $np_h7Oa1o[5], bY);
      }

   }

   // $FF: synthetic method
   private static String $d_HFBkAKf6(byte[] var0) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-111, -88, 42, -125, 54, 13, 59, 47, -115, 119, -17, -89, 74, -46, -51, -113};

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
