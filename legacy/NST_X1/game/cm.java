import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.TextBox;
import nso.GameMidlet;

public final class cm implements ca {
   public static boolean h;
   // $FF: synthetic field
   private static String $s_NbDbGq;
   private static String[] bf;
   private static int hO;
   // $FF: synthetic field
   private static String $s_c1KsFs;
   private int h;
   private int e;
   private static String[] j;
   private String T = "";
   public boolean dF;
   private String S = "";
   // $FF: synthetic field
   private static String $s_fetA9p;
   public static GameMidlet b;
   private int hE;
   // $FF: synthetic field
   private static String $s_bgDvJZ;
   public String E = "";
   public int a;
   // $FF: synthetic field
   private static String $s_Ycbk0R;
   private int hN;
   private static int bY;
   // $FF: synthetic field
   private static String $s_cQb4Ao;
   // $FF: synthetic field
   private static String $s_nVOsQY;
   // $FF: synthetic field
   private static String $s_oN80NV;
   // $FF: synthetic field
   private static String $s_3tfIWT;
   private Command q;
   public int ca;
   // $FF: synthetic field
   private static int $op_FUV1Qj;
   // $FF: synthetic field
   private static String $s_cWfhFa;
   public String w;
   // $FF: synthetic field
   private static String $s_9XHuVD;
   // $FF: synthetic field
   private static String $s_xNK1ZK;
   private int f;
   public static ci b;
   // $FF: synthetic field
   private static String $s_ewW8rj;
   public int E;
   private int k;
   // $FF: synthetic field
   private static String $s_hQ8BVg;
   public int bR;
   // $FF: synthetic field
   private static String $s_K9Blzg;
   private int g;
   public bY ax;
   public boolean d;
   private int i;
   // $FF: synthetic field
   private static String $s_B32Adn;
   // $FF: synthetic field
   private static String $s_bAfaf7;
   private String R = "";
   private static int ce;
   private int bP;
   // $FF: synthetic field
   private static String $s_CMSCJR;
   // $FF: synthetic field
   private static String $s_qh3O1U;
   // $FF: synthetic field
   private static String $s_YnMgvY;
   // $FF: synthetic field
   private static String $s_IjUIiK;
   // $FF: synthetic field
   private static int[] $np_LyysoA;
   // $FF: synthetic field
   private static String $s_MndcCb;
   public String z = "";
   private static final int[] aK;
   private int j;

   public cm() {
      this.e = $np_LyysoA[1];
      this.f = $np_LyysoA[1];
      this.g = $np_LyysoA[12];
      this.bP = $np_LyysoA[1];
      this.hE = $np_LyysoA[13];
      this.h = $np_LyysoA[1];
      this.i = $np_LyysoA[1];
      this.j = $np_LyysoA[14];
      this.k = $np_LyysoA[1];
      this.hN = $np_LyysoA[1];
      this.w = "";
      this.R = "";
      bY = aJ.o.v() + $np_LyysoA[5];
      this.ax = new bY(bL.ar, this, $np_LyysoA[15], (Object)null);
      if (bF.e($s_qh3O1U) == $np_LyysoA[5]) {
         h = (boolean)$np_LyysoA[5];
      }

   }

   static {
      $init_eVFfgi();
      $npi_N3KNqz();
      ce = $np_LyysoA[3];
      int[] var10000 = new int[$np_LyysoA[34]];
      var10000[$np_LyysoA[1]] = $np_LyysoA[35];
      var10000[$np_LyysoA[5]] = $np_LyysoA[29];
      var10000[$np_LyysoA[3]] = $np_LyysoA[36];
      var10000[$np_LyysoA[2]] = $np_LyysoA[37];
      var10000[$np_LyysoA[0]] = $np_LyysoA[38];
      var10000[$np_LyysoA[32]] = $np_LyysoA[0];
      var10000[$np_LyysoA[38]] = $np_LyysoA[3];
      aK = var10000;
      bY = $np_LyysoA[1];
      String[] var0 = new String[$np_LyysoA[18]];
      var0[$np_LyysoA[1]] = " 0";
      var0[$np_LyysoA[5]] = $s_cQb4Ao;
      var0[$np_LyysoA[3]] = $s_B32Adn;
      var0[$np_LyysoA[2]] = $s_K9Blzg;
      var0[$np_LyysoA[0]] = $s_bAfaf7;
      var0[$np_LyysoA[32]] = $s_NbDbGq;
      var0[$np_LyysoA[38]] = $s_xNK1ZK;
      var0[$np_LyysoA[34]] = $s_hQ8BVg;
      var0[$np_LyysoA[19]] = $s_ewW8rj;
      var0[$np_LyysoA[37]] = $s_oN80NV;
      var0[$np_LyysoA[14]] = "*";
      var0[$np_LyysoA[36]] = "#";
      j = var0;
      var0 = new String[$np_LyysoA[18]];
      var0[$np_LyysoA[1]] = "0";
      var0[$np_LyysoA[5]] = "1";
      var0[$np_LyysoA[3]] = $s_c1KsFs;
      var0[$np_LyysoA[2]] = $s_nVOsQY;
      var0[$np_LyysoA[0]] = $s_bgDvJZ;
      var0[$np_LyysoA[32]] = $s_NbDbGq;
      var0[$np_LyysoA[38]] = $s_CMSCJR;
      var0[$np_LyysoA[34]] = $s_hQ8BVg;
      var0[$np_LyysoA[19]] = $s_MndcCb;
      var0[$np_LyysoA[37]] = $s_Ycbk0R;
      var0[$np_LyysoA[14]] = "0";
      var0[$np_LyysoA[36]] = "0";
      bf = var0;
      var0 = new String[$np_LyysoA[0]];
      var0[$np_LyysoA[1]] = $s_YnMgvY;
      var0[$np_LyysoA[5]] = $s_IjUIiK;
      var0[$np_LyysoA[3]] = $s_fetA9p;
      var0[$np_LyysoA[2]] = $s_cWfhFa;
      hO = $np_LyysoA[36];
      int[][] var3 = new int[$np_LyysoA[39]][];
      int var10002 = $np_LyysoA[1];
      int[] var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[24];
      var10003[$np_LyysoA[5]] = $np_LyysoA[6];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[5];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[40];
      var10003[$np_LyysoA[5]] = $np_LyysoA[41];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[3];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[42];
      var10003[$np_LyysoA[5]] = $np_LyysoA[43];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[2];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[44];
      var10003[$np_LyysoA[5]] = $np_LyysoA[45];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[0];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[46];
      var10003[$np_LyysoA[5]] = $np_LyysoA[47];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[32];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[48];
      var10003[$np_LyysoA[5]] = $np_LyysoA[49];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[38];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[50];
      var10003[$np_LyysoA[5]] = $np_LyysoA[51];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[34];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[52];
      var10003[$np_LyysoA[5]] = $np_LyysoA[53];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[19];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[54];
      var10003[$np_LyysoA[5]] = $np_LyysoA[55];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[37];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[7];
      var10003[$np_LyysoA[5]] = $np_LyysoA[56];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[14];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[25];
      var10003[$np_LyysoA[5]] = $np_LyysoA[57];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[36];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[27];
      var10003[$np_LyysoA[5]] = $np_LyysoA[58];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[18];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[59];
      var10003[$np_LyysoA[5]] = $np_LyysoA[60];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[16];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[61];
      var10003[$np_LyysoA[5]] = $np_LyysoA[10];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[29];
      var10003 = new int[$np_LyysoA[2]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[62];
      var10003[$np_LyysoA[5]] = $np_LyysoA[63];
      var10003[$np_LyysoA[3]] = $np_LyysoA[11];
      var3[var10002] = var10003;
      var10002 = $np_LyysoA[30];
      var10003 = new int[$np_LyysoA[3]];
      var10003[$np_LyysoA[1]] = $np_LyysoA[64];
      var10003[$np_LyysoA[5]] = $np_LyysoA[65];
      var3[var10002] = var10003;
      int var10001 = $np_LyysoA[66];
      int[] var19 = new int[$np_LyysoA[3]];
      var19[$np_LyysoA[1]] = $np_LyysoA[67];
      var19[$np_LyysoA[5]] = $np_LyysoA[68];
      var3[var10001] = var19;
   }

   public final void au(aK var1) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      boolean var2 = this.d;
      if (this.k == $np_LyysoA[3]) {
         this.T = this.S;
      } else {
         this.T = this.R;
      }

      if (this.T.equals("")) {
         this.T = this.E;
      }

      aE.a(var1, var2, this.E, this.bR, this.a, $np_LyysoA[0] + this.bP + this.E, this.bR + (this.ca - aJ.o.v()) / $np_LyysoA[3], this.T);
      var1.v($np_LyysoA[1]);
      if (this.d && this.h == 0 && (this.j > 0 || this.f / $np_LyysoA[32] % $np_LyysoA[3] == 0)) {
         var1.v($np_LyysoA[33]);
         var1.f($np_LyysoA[32] + this.bP + this.E + aJ.o.b(this.T.substring($np_LyysoA[1], this.e)) - $np_LyysoA[5], this.bR + (this.ca - bY) / $np_LyysoA[3] + $np_LyysoA[5], $np_LyysoA[5], bY);
      }

   }

   private void ii() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      if (this.k == $np_LyysoA[3]) {
         this.T = this.S;
      } else {
         this.T = this.R;
      }

      if (this.bP < 0 && aJ.o.b(this.T) + this.bP < this.a - $np_LyysoA[0] - $np_LyysoA[16]) {
         this.bP = this.a - $np_LyysoA[14] - aJ.o.b(this.T);
      }

      if (this.bP + aJ.o.b(this.T.substring($np_LyysoA[1], this.e)) <= 0) {
         this.bP = -aJ.o.b(this.T.substring($np_LyysoA[1], this.e));
         this.bP += $np_LyysoA[17];
      } else if (this.bP + aJ.o.b(this.T.substring($np_LyysoA[1], this.e)) >= this.a - $np_LyysoA[18]) {
         this.bP = this.a - $np_LyysoA[14] - aJ.o.b(this.T.substring($np_LyysoA[1], this.e)) - $np_LyysoA[19];
      }

      if (this.bP > 0) {
         this.bP = $np_LyysoA[1];
      }

   }

   public static boolean a(char var0) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      return (boolean)((var0 < $np_LyysoA[6] || var0 > $np_LyysoA[7]) && (var0 < $np_LyysoA[8] || var0 > $np_LyysoA[9]) && (var0 < $np_LyysoA[10] || var0 > $np_LyysoA[11]) ? $np_LyysoA[1] : $np_LyysoA[5]);
   }

   private void ij() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      if (this.k == $np_LyysoA[3]) {
         this.S = "";

         for(int var1 = $np_LyysoA[1]; var1 < this.R.length(); ++var1) {
            this.S = this.S + "*";
         }

         if (this.h > 0 && this.e > 0) {
            this.S = this.S.substring($np_LyysoA[1], this.e - $np_LyysoA[5]) + this.R.charAt(this.e - $np_LyysoA[5]) + this.S.substring(this.e, this.S.length());
         }
      }

   }

   public final void ah(String var1) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      if (var1 != null) {
         this.hE = $np_LyysoA[13];
         this.h = $np_LyysoA[1];
         this.i = $np_LyysoA[1];
         this.R = var1;
         this.T = var1;
         this.ij();
         this.e = var1.length();
         this.ii();
      }

   }

   // $FF: synthetic method
   private static String $d_nOGiQgAE(byte[] var0) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-52, 57, -65, -121, 80, 10, -103, 99, -34, 81, -99, -108, 31, -122, -72, -89};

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

   // $FF: synthetic method
   private static void $npi_N3KNqz() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      String var0 = $s_9XHuVD;
      int var1 = var0.length() / 4;
      $np_LyysoA = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_LyysoA[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final String w() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      return this.R;
   }

   public final void ih() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      if (this.e > 0 && this.R.length() > 0) {
         this.R = this.R.substring($np_LyysoA[1], this.e - $np_LyysoA[5]) + this.R.substring(this.e, this.R.length());
         this.e -= $np_LyysoA[5];
         this.ii();
         this.ij();
      }

   }

   public final void at(aK var1) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      var1.g($np_LyysoA[1], $np_LyysoA[1], a.h, a.i);
      boolean var2 = this.d;
      if (this.k == $np_LyysoA[3]) {
         this.T = this.S;
      } else {
         this.T = this.R;
      }

      if (this.T.equals("")) {
         this.T = this.E;
      }

      aE.a(var1, var2, this.E, this.bR, this.a, this.ca, $np_LyysoA[0] + this.bP + this.E, this.bR + (this.ca - aJ.o.v()) / $np_LyysoA[3], this.T);
      var1.g(this.E + $np_LyysoA[2], this.bR + $np_LyysoA[5], this.a - $np_LyysoA[0], this.ca - $np_LyysoA[0]);
      var1.v($np_LyysoA[1]);
      if (this.d && this.h == 0 && (this.j > 0 || this.f / $np_LyysoA[32] % $np_LyysoA[3] == 0)) {
         var1.v($np_LyysoA[33]);
         var1.f($np_LyysoA[32] + this.bP + this.E + aJ.o.b(this.T.substring($np_LyysoA[1], this.e)) - $np_LyysoA[5], this.bR + (this.ca - bY) / $np_LyysoA[3] + $np_LyysoA[5], $np_LyysoA[5], bY);
      }

   }

   public final void ig() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      this.q = new Command(bL.aS, $np_LyysoA[0], $np_LyysoA[1]);
      TextBox var1;
      (var1 = new TextBox(this.w, "", this.g, $np_LyysoA[1])).addCommand(this.q);
      var1.addCommand(new Command($s_3tfIWT, $np_LyysoA[2], $np_LyysoA[1]));
      var1.setCommandListener(new cn(this, var1));

      try {
         if (this.k == $np_LyysoA[3]) {
            var1.setConstraints($np_LyysoA[4]);
         } else if (this.k == $np_LyysoA[5]) {
            var1.setConstraints($np_LyysoA[3]);
         } else {
            var1.setConstraints($np_LyysoA[1]);
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      var1.setString(this.R);
      var1.setMaxSize(this.g);
      Display.getDisplay(b).setCurrent(var1);
   }

   private void aI(int var1) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      if ((this.k != $np_LyysoA[3] && this.k != $np_LyysoA[2] || var1 >= $np_LyysoA[6] && var1 <= $np_LyysoA[7] || var1 >= $np_LyysoA[8] && var1 <= $np_LyysoA[9] || var1 >= $np_LyysoA[10] && var1 <= $np_LyysoA[11]) && this.R.length() < this.g) {
         String var2 = this.R.substring($np_LyysoA[1], this.e) + (char)var1;
         if (this.e < this.R.length()) {
            var2 = var2 + this.R.substring(this.e, this.R.length());
         }

         this.R = var2;
         this.e += $np_LyysoA[5];
         this.ij();
         this.ii();
      }

   }

   public final void aJ(int var1) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      this.g = var1;
   }

   // $FF: synthetic method
   private static void $init_eVFfgi() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      $s_3tfIWT = $d_nOGiQgAE(new byte[]{-120, 10, 14, 19, 38, -82, 26, -102});
      $s_qh3O1U = $d_nOGiQgAE(new byte[]{-70, 32, 7, 0, 87, 91, 47, 24});
      $s_cQb4Ao = $d_nOGiQgAE(new byte[]{125, -11, -36, 63, -30, -79, 2, -114, -15, -65, 25, -1, -73, -47, 94, 14, 95, 54, 46, -21, -42, -72, -113, -3, -81, 85, -64, 45, -107, -62, -97, -120, 32, 80, 109, -95, 90, -95});
      $s_B32Adn = $d_nOGiQgAE(new byte[]{-86, 11, 1, 64, -128, 115, -108, 8, 67, -63, -109, 20, 61, 118, -50, -108, -40, -101, 115, 104, 86, 99, -53, 113, 19, -15, 69, -26, -42, -16, 21, -19, 94, -51, -63, 113, 121, -63, 18, -74, 19, -104, 36, -92, 95, -79, 49, -12, 113, 16, 66, -56, 31});
      $s_K9Blzg = $d_nOGiQgAE(new byte[]{-73, 14, 6, 67, -121, 67, -108, 7, 93, 51, -83, 13, 37, 118, -50, -72, -6, -77, -85, 99, 89, 99, -53, 89, 19, -10, 29, -26, -43, -56, 21, -18, 118, 42, -7, 23, -16, 97, 8});
      $s_bAfaf7 = $d_nOGiQgAE(new byte[]{-76, 49, 11, 66, -128, 111, -108, 4, 67, -58, -11, 27, 55, 118, -49, -18, 87, 94, 56});
      $s_NbDbGq = $d_nOGiQgAE(new byte[]{-79, 52, 8, 69, -50, 74});
      $s_xNK1ZK = $d_nOGiQgAE(new byte[]{-66, 55, 13, 68, -128, 101, -108, 30, 67, -58, -1, 20, 43, 118, -49, -24, -40, -83, 115, 107, 66, 99, -52, -115, 19, -10, 49, -26, -43, -36, 21, -18, 66, -49, -29, 113, 120, -35, 18, -75, -25, -104, 43, -48, 95, -80, 5, -12, 112, 60, 70, 10, -29});
      $s_hQ8BVg = $d_nOGiQgAE(new byte[]{-69, 58, 18, 3, 20, 96, 117});
      $s_ewW8rj = $d_nOGiQgAE(new byte[]{-57, 62, 22, 70, -128, 28, -108, 23, 67, -58, -105, 26, 55, 118, -49, -112, -59, -87, 115, 107, 90, 99, -52, 117, 19, -10, 73, -26, -43, -12, 21, -18, 90, 65, -3, -39});
      $s_oN80NV = $d_nOGiQgAE(new byte[]{-60, 33, 27, -8, 26, 21, -98, 79, 101, -50, -83, 12, 41, 118, -49, -68, -6, -76, -89, -23, -44, -120});
      $s_c1KsFs = $d_nOGiQgAE(new byte[]{-86, 11, 1, 64, -108, 16});
      $s_nVOsQY = $d_nOGiQgAE(new byte[]{-73, 14, 6, 67, -4, -50});
      $s_bgDvJZ = $d_nOGiQgAE(new byte[]{-76, 49, 11, 66, 101, -116});
      $s_CMSCJR = $d_nOGiQgAE(new byte[]{-66, 55, 13, 68, 55, 8});
      $s_MndcCb = $d_nOGiQgAE(new byte[]{-57, 62, 22, 70, -128, -61});
      $s_Ycbk0R = $d_nOGiQgAE(new byte[]{-60, 33, 27, -8, 26, 78, -73});
      $s_YnMgvY = $d_nOGiQgAE(new byte[]{-86, 11, 1, 120, 98});
      $s_IjUIiK = $d_nOGiQgAE(new byte[]{-118, 11, 1, 0, 66});
      $s_fetA9p = $d_nOGiQgAE(new byte[]{-118, -21, 33, -4, 66});
      $s_cWfhFa = $d_nOGiQgAE(new byte[]{122, -5, -47, -66, 50});
      $s_9XHuVD = $d_nOGiQgAE(new byte[]{75, -87, -100, 114, -61, -46, 81, 104, 34, -101, 78, -44, -32, -105, 4, 117, -101, 122, 108, -82, -13, -126, 1, 31, 114, -85, -98, 87, 16, 71, 52, 108, -21, 9, 60, -47, 35, 114, -15, 22, 66, -5, -18, 22, 64, 119, -28, 93, 59, -39, 115, 3, 7, -27, 96, -67, -47, 78, -10, -25, 112, 39, -108, -99, 11, -23, -95, -13, 43, 18, -111, -88, -41, 91, 14, -105, -8, -41, 68, -69, 79, -71, -84, 110, -69, 5, -128, 29, 113, 46, -97, 4, 24, -121, 116, 107, -24, -75, 124, 94, -29, -113, 49, 8, 2, 90, -82, 55, 0, -105, 36, 27, -5, 67, 76, -114, 19, 44, -31, 56, 82, -18, -2, 103, 48, 32, -44, -53, -53, 87, 28, -2, 67, 65, -47, -24, -94, 46, -50, 87, 96, 26, -124, 53, -95, 59, 58, -32, -39, 2, -127, -104, -55, 43, 30, -121, -66, -57, -76, -85, 112, -119, -68, 30, -86, -14, 113, 72, -8, 123, 110, -9, -17, -9, 100, 91, -118, 89, -116, 78, 22, -94, 33, 120, -36, -117, -66, 39, -100, -89, 20, 11, -72, 105, 92, -66, -10, -110, 17, 40, -82, -37, -114, 23, 92, 87, -60, 59, 22, 57, 44, -18, -12, 66, -63, -40, 120, -21, -34, 71, 38, 7, -12, -21, -28, -55, -4, -34, -96, 50, -79, -120, 74, 59, 46, -73, -2, 55, -92, -101, -82, -103, -52, 14, -47, 98, 97, -72, -46, 9, -59, -25, -80, -25, 53, 75, 75, -87, 19, 126, -61, -46, 16, 104, 34, -101, 14, -41, -32, -105, -115, 123, -101, 121, 62, -82, -13, -126, -112, 24, 114, -85, -82, 7, 16, 71, 104, 43, -21, 9, -88, 74, 102});
   }

   public final void aK(int var1) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      this.k = var1;
   }

   public final void a(int var1, Object var2) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      switch (var1) {
         case 1000:
            this.ih();
         default:
      }
   }

   public final void ik() {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      this.f += $np_LyysoA[5];
      if (this.h > 0) {
         this.h -= $np_LyysoA[5];
         if (this.h == 0) {
            this.i = $np_LyysoA[1];
            if (this.hN == $np_LyysoA[5] && this.hE != hO) {
               this.hN = $np_LyysoA[1];
            }

            this.hE = $np_LyysoA[13];
            this.ij();
         }
      }

      if (this.j > 0) {
         this.j -= $np_LyysoA[5];
      }

      if (a.n) {
         if (a.a == bT.b) {
            if (bT.b == null) {
               bT.b = new bT();
            }

            int var1 = bT.b.c.bR;
            if (!a.b(this.E, this.bR - var1, this.a, this.ca)) {
               this.d = (boolean)$np_LyysoA[1];
               return;
            }

            this.ig();
            return;
         }

         if (a.b(this.E, this.bR, this.a, this.ca)) {
            this.ig();
            return;
         }

         this.d = (boolean)$np_LyysoA[1];
      }

   }

   public final boolean o(int var1) {
      if ($op_FUV1Qj != $op_FUV1Qj) {
         int var10000 = $op_FUV1Qj;
      }

      if (var1 != $np_LyysoA[19] && var1 != $np_LyysoA[20] && var1 != $np_LyysoA[21]) {
         if (var1 >= $np_LyysoA[8] && var1 <= $np_LyysoA[11] && !h) {
            h = (boolean)$np_LyysoA[5];
            bF.b($s_qh3O1U, $np_LyysoA[5]);
         }

         if (h) {
            if (var1 == $np_LyysoA[22]) {
               if (var1 == this.hE && this.h < aK[ce]) {
                  this.R = this.R.substring($np_LyysoA[1], this.e - $np_LyysoA[5]) + $np_LyysoA[23];
                  this.T = this.R;
                  this.ij();
                  this.ii();
                  this.hE = $np_LyysoA[13];
                  return (boolean)$np_LyysoA[1];
               }

               this.hE = $np_LyysoA[22];
            }

            if (var1 >= $np_LyysoA[24]) {
               this.aI(var1);
               return (boolean)$np_LyysoA[1];
            }
         }

         if (var1 == hO) {
            this.hN += $np_LyysoA[5];
            if (this.hN > $np_LyysoA[2]) {
               this.hN = $np_LyysoA[1];
            }

            this.h = $np_LyysoA[5];
            this.hE = var1;
            return (boolean)$np_LyysoA[1];
         } else {
            if (var1 == $np_LyysoA[25]) {
               var1 = $np_LyysoA[26];
            }

            if (var1 == $np_LyysoA[27]) {
               var1 = $np_LyysoA[28];
            }

            if (var1 >= $np_LyysoA[6] && var1 <= $np_LyysoA[28]) {
               if (this.k != 0 && this.k != $np_LyysoA[3] && this.k != $np_LyysoA[2]) {
                  if (this.k == $np_LyysoA[5]) {
                     this.aI(var1);
                     this.h = $np_LyysoA[5];
                  }
               } else {
                  String[] var2;
                  if (this.k != $np_LyysoA[3] && this.k != $np_LyysoA[2]) {
                     var2 = j;
                  } else {
                     var2 = bf;
                  }

                  if (var1 == this.hE) {
                     this.i = (this.i + $np_LyysoA[5]) % var2[var1 - $np_LyysoA[6]].length();
                     char var3 = var2[var1 - $np_LyysoA[6]].charAt(this.i);
                     if (this.hN == 0) {
                        var3 = Character.toLowerCase(var3);
                     } else if (this.hN == $np_LyysoA[5]) {
                        var3 = Character.toUpperCase(var3);
                     } else if (this.hN == $np_LyysoA[3]) {
                        var3 = Character.toUpperCase(var3);
                     } else {
                        var3 = var2[var1 - $np_LyysoA[6]].charAt(var2[var1 - $np_LyysoA[6]].length() - $np_LyysoA[5]);
                     }

                     String var4 = this.R.substring($np_LyysoA[1], this.e - $np_LyysoA[5]) + var3;
                     if (this.e < this.R.length()) {
                        var4 = var4 + this.R.substring(this.e, this.R.length());
                     }

                     this.R = var4;
                     this.h = aK[ce];
                     this.ij();
                  } else if (this.R.length() < this.g) {
                     if (this.hN == $np_LyysoA[5] && this.hE != $np_LyysoA[13]) {
                        this.hN = $np_LyysoA[1];
                     }

                     this.i = $np_LyysoA[1];
                     char var6 = var2[var1 - $np_LyysoA[6]].charAt(this.i);
                     if (this.hN == 0) {
                        var6 = Character.toLowerCase(var6);
                     } else if (this.hN == $np_LyysoA[5]) {
                        var6 = Character.toUpperCase(var6);
                     } else if (this.hN == $np_LyysoA[3]) {
                        var6 = Character.toUpperCase(var6);
                     } else {
                        var6 = var2[var1 - $np_LyysoA[6]].charAt(var2[var1 - $np_LyysoA[6]].length() - $np_LyysoA[5]);
                     }

                     String var8 = this.R.substring($np_LyysoA[1], this.e) + var6;
                     if (this.e < this.R.length()) {
                        var8 = var8 + this.R.substring(this.e, this.R.length());
                     }

                     this.R = var8;
                     this.h = aK[ce];
                     this.e += $np_LyysoA[5];
                     this.ij();
                     this.ii();
                  }

                  this.hE = var1;
               }
            } else {
               this.i = $np_LyysoA[1];
               this.hE = $np_LyysoA[13];
               if (var1 == $np_LyysoA[29]) {
                  if (this.e > 0) {
                     this.e -= $np_LyysoA[5];
                     this.ii();
                     this.j = $np_LyysoA[14];
                     return (boolean)$np_LyysoA[1];
                  }
               } else if (var1 == $np_LyysoA[30]) {
                  if (this.e < this.R.length()) {
                     this.e += $np_LyysoA[5];
                     this.ii();
                     this.j = $np_LyysoA[14];
                     return (boolean)$np_LyysoA[1];
                  }
               } else {
                  if (var1 == $np_LyysoA[31]) {
                     this.ih();
                     return (boolean)$np_LyysoA[1];
                  }

                  this.hE = var1;
               }
            }

            return (boolean)$np_LyysoA[5];
         }
      } else {
         this.ih();
         return (boolean)$np_LyysoA[5];
      }
   }
}
