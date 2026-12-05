import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.TextBox;
import nso.GameMidlet;

public final class cn implements cb {
   private static int ce;
   private String R = "";
   // $FF: synthetic field
   private static String $s_v2aoGf;
   public int a;
   // $FF: synthetic field
   private static String $s_FgE8Wc;
   private String T = "";
   // $FF: synthetic field
   private static String $s_PZ9BfR;
   private int hN;
   // $FF: synthetic field
   private static String $s_BYigem;
   // $FF: synthetic field
   private static String $s_DOs0Kn;
   // $FF: synthetic field
   private static String $s_geFii4;
   private int h;
   private int i;
   // $FF: synthetic field
   private static String $s_go5L7E;
   public static cj b;
   // $FF: synthetic field
   private static String $s_A6dQDr;
   // $FF: synthetic field
   private static String $s_QoIdd4;
   public boolean dD;
   public int E;
   public int bR;
   // $FF: synthetic field
   private static String $s_jnSEva;
   // $FF: synthetic field
   private static String $s_Rd2Dkc;
   public String w;
   private int bP;
   public boolean d;
   // $FF: synthetic field
   private static int[] $np_h7Oa1o;
   private int k;
   // $FF: synthetic field
   private static String $s_zLrImL;
   // $FF: synthetic field
   private static String $s_cgj09W;
   private static int bY;
   private int e;
   // $FF: synthetic field
   private static String $s_stOSbf;
   // $FF: synthetic field
   private static String $s_5FvCJ8;
   private int j;
   // $FF: synthetic field
   private static String $s_LeJKny;
   // $FF: synthetic field
   private static int $op_DwPR8w;
   private static String[] bf;
   public bZ ax;
   // $FF: synthetic field
   private static String $s_uLDCEM;
   private static final int[] aK;
   // $FF: synthetic field
   private static String $s_j5iGNj;
   // $FF: synthetic field
   private static String $s_Dcro1D;
   private static String[] j;
   private Command r;
   public String E = "";
   private int hE;
   // $FF: synthetic field
   private static String $s_aUY5kg;
   private String S = "";
   public static GameMidlet b;
   private static int hO;
   // $FF: synthetic field
   private static String $s_T5Xxkw;
   // $FF: synthetic field
   private static String $s_LCua8q;
   private int g;
   public int ca;
   public static boolean h;
   public String z = "";
   private int f;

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
      aK = var10000;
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
      j = var0;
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
      bf = var0;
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

   // $FF: synthetic method
   private static void $init_xDWPSN() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      $s_v2aoGf = $d_HFBkAKf6(new byte[]{-120, 34, 30, 50, 123, 30, 26, -102});
      $s_geFii4 = $d_HFBkAKf6(new byte[]{90, 12, 23, 65, 106, -21, 47, 24});
      $s_LeJKny = $d_HFBkAKf6(new byte[]{-107, -39, 48, 22, -65, 17, 120, -76, -54, -69, -103, -113, -84, 37, -104, 66, 87, 22, -34, -38, -117, 8, -27, -37, -128, -51, 112, 93, 46, -118, -7, -64, 32, 124, -127, -32, 90, -95});
      $s_cgj09W = $d_HFBkAKf6(new byte[]{-86, 35, 21, 1, 29, -45, -50, 54, -100, 17, 47, 36, 38, -2, 104, -36, -40, -77, 99, 89, 11, -61, -95, 95, -52, 33, -11, -106, -17, 100, 103, 99, -74, -31, -43, 80, -60, 1, -120, -68, 44, 24, -76, -108, -60, 69, -125, -68, 113, 60, -78, -56, 31});
      $s_stOSbf = $d_HFBkAKf6(new byte[]{-81, 30, 22, 2, 26, -61, -50, 45, 126, 7, -19, 61, 30, -2, 104, 48, -6, -101, 91, 66, 4, -61, -95, 103, -52, 34, -99, -106, -18, -116, 103, 98, -18, 2, 13, -66, 77, 97, 8});
      $s_5FvCJ8 = $d_HFBkAKf6(new byte[]{-84, 29, 27, 3, 29, -33, -50, 34, -100, 18, 69, 35, 44, -2, 105, -30, 79, 94, 56});
      $s_LCua8q = $d_HFBkAKf6(new byte[]{81, 24, 28, 12, -50, 74});
      $s_zLrImL = $d_HFBkAKf6(new byte[]{86, 23, 97, 13, 29, -91, -50, 36, -100, 18, 59, 36, 24, -2, 105, -32, -40, -127, 99, 90, 127, -61, -90, 75, -52, 34, -31, -106, -18, -112, 103, 98, -62, 31, -13, 80, -59, 109, -120, -77, 56, 24, -73, -72, -60, 68, -9, -68, 112, 16, -74, 10, -29});
      $s_A6dQDr = $d_HFBkAKf6(new byte[]{91, 18, 98, 66, -87, 96, 117});
      $s_aUY5kg = $d_HFBkAKf6(new byte[]{95, 14, 102, 15, 29, -84, -50, 29, -100, 18, 35, 34, 44, -2, 105, -40, -35, -123, 99, 90, 7, -61, -90, 83, -52, 34, -55, -106, -18, 120, 103, 98, -70, 109, -3, -39});
      $s_jnSEva = $d_HFBkAKf6(new byte[]{92, 13, 107, 73, -89, -75, -12, -11, 70, 10, -19, 60, 26, -2, 105, 52, -6, -104, 87, -40, -44, -120});
      $s_go5L7E = $d_HFBkAKf6(new byte[]{-86, 35, 21, 1, -108, 16});
      $s_j5iGNj = $d_HFBkAKf6(new byte[]{-81, 30, 22, 2, -4, -50});
      $s_PZ9BfR = $d_HFBkAKf6(new byte[]{-84, 29, 27, 3, 101, -116});
      $s_Dcro1D = $d_HFBkAKf6(new byte[]{86, 23, 97, 13, 55, 8});
      $s_FgE8Wc = $d_HFBkAKf6(new byte[]{95, 14, 102, 15, -128, -61});
      $s_T5Xxkw = $d_HFBkAKf6(new byte[]{92, 13, 107, 73, -89, 78, -73});
      $s_BYigem = $d_HFBkAKf6(new byte[]{-86, 35, 21, 120, 98});
      $s_QoIdd4 = $d_HFBkAKf6(new byte[]{-118, 35, 21, 0, 66});
      $s_uLDCEM = $d_HFBkAKf6(new byte[]{-118, -61, 53, -4, 66});
      $s_DOs0Kn = $d_HFBkAKf6(new byte[]{-102, -45, 37, -66, 50});
      $s_Rd2Dkc = $d_HFBkAKf6(new byte[]{-53, -123, -16, -45, -34, 114, 11, -42, -69, 95, -54, 100, 69, -33, -74, 123, 27, 82, 0, 7, -18, 34, 91, -91, -21, 111, 26, 103, -75, 15, -122, -28, 107, 37, 80, -16, 62, -46, -85, -36, -37, 63, 106, 102, -27, 63, 86, 83, -69, -11, 99, 34, -70, 69, 58, -101, -54, -118, 98, -41, -43, 111, 38, -109, -117, -59, -75, -46, 118, -78, -53, 22, 104, -97, -118, 39, -19, -97, -10, -67, -25, -107, -64, -57, -90, -91, -38, 59, 106, -22, 27, 52, 45, -49, -58, 109, -24, -103, 16, -9, -2, 63, 107, -74, -101, -34, 42, -121, -91, 31, -106, 29, 123, 107, 32, 39, 14, -100, -69, -122, -53, -22, 122, -41, -107, -44, 102, -51, 75, 119, 112, 87, 94, -63, -117, 86, 59, 42, 74, -25, -59, 82, 54, -69, 65, 19, 42, -63, -124, -94, -37, 38, 98, -17, -102, 55, -57, -113, 6, -83, -48, -91, -48, -73, -73, 82, 43, -10, 81, -65, -22, 71, -108, -65, -42, 93, 106, 117, -32, -25, -117, 2, 123, -58, -3, 79, 58, -105, -23, -17, -90, 13, 88, 69, 48, 23, 75, 50, 75, -106, -113, 31, 10, -89, 73, 31, 118, 61, 14, 21, 64, 71, 105, -30, -101, 102, 81, 47, 90, -9, 63, 79, 70, -19, -4, -27, -112, 119, 61, -110, -21, 54, 99, -1, -86, 7, -25, 127, 22, -99, -122, -75, -96, -89, 76, -62, 59, 6, 75, -55, 117, 87, 21, -81, -57, 77, -53, -123, 99, -41, -34, 114, 74, -42, -69, 95, -118, 103, 69, -33, 47, 125, 27, 85, 46, 7, -18, 34, -22, -90, -21, 111, 106, -73, -75, 15, -86, 45, 107, 37, -68, 74, 102});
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
               if (var1 == this.hE && this.h < aK[ce]) {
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
                     var2 = j;
                  } else {
                     var2 = bf;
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
                     this.h = aK[ce];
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
                     this.h = aK[ce];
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

   // $FF: synthetic method
   private static String $d_HFBkAKf6(byte[] var0) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{24, 59, -47, -45, -96, -110, -95, 45, 35, -5, -77, -16, -12, -28, -110, 74};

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

   public final void aJ(int var1) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      this.k = var1;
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

   public final String w() {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      return this.R;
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

   public final void aI(int var1) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      this.g = var1;
   }

   public static boolean a(char var0) {
      if ($op_DwPR8w != $op_DwPR8w) {
         int var10000 = $op_DwPR8w;
      }

      return (boolean)((var0 < $np_h7Oa1o[6] || var0 > $np_h7Oa1o[7]) && (var0 < $np_h7Oa1o[8] || var0 > $np_h7Oa1o[9]) && (var0 < $np_h7Oa1o[10] || var0 > $np_h7Oa1o[11]) ? $np_h7Oa1o[1] : $np_h7Oa1o[5]);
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
}
