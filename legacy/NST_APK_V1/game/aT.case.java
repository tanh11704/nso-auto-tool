import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import javax.microedition.lcdui.Image;

public final class aT {
   public int eU;
   // $FF: synthetic field
   private static String $s_frZmA1;
   public boolean ci;
   public int eR;
   public aq h;
   public cu F;
   // $FF: synthetic field
   private static int $op_IQT0ta;
   public Image l;
   public boolean ch;
   public aW a;
   public boolean cj;
   public int eV;
   public boolean ck;
   public int eO;
   public int eW;
   public long aD;
   public long aE;
   private int eX;
   // $FF: synthetic field
   private static String $s_RvZeHa;
   public long aF;
   public int eT;
   public int fa;
   private int eP;
   public int eY;
   public int eZ;
   // $FF: synthetic field
   private static int[] $np_0iC2Q1;
   public long aG;
   public int fb;
   public boolean cg;
   public int eQ;
   public int eN;
   public int eS;

   public aT() {
      this.ck = (boolean)$np_0iC2Q1[0];
      this.fb = $np_0iC2Q1[0];
      this.aG = 0L;
   }

   static {
      $init_OJraoT();
      $npi_AqBgxc();
   }

   public final boolean aq() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.N() == this.eT ? $np_0iC2Q1[1] : $np_0iC2Q1[0]);
   }

   public final boolean an() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.eZ == $np_0iC2Q1[12] ? $np_0iC2Q1[1] : $np_0iC2Q1[0]);
   }

   public final boolean ai() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.eZ != $np_0iC2Q1[25] && this.eZ != $np_0iC2Q1[23] && this.eZ != $np_0iC2Q1[30] && this.eZ != $np_0iC2Q1[31] ? $np_0iC2Q1[0] : $np_0iC2Q1[1]);
   }

   public final boolean af() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.a.y >= 0 && this.a.y <= $np_0iC2Q1[12] ? $np_0iC2Q1[1] : $np_0iC2Q1[0]);
   }

   public final boolean ap() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.eZ == $np_0iC2Q1[28] ? $np_0iC2Q1[1] : $np_0iC2Q1[0]);
   }

   public final String k() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      if (this.aD <= 0L) {
         return bM.cd;
      } else if (this.aD / 1000L >= 2592000L) {
         return this.aD / 1000L / 2592000L + " " + bM.ei;
      } else if (this.aD / 1000L >= 604800L) {
         return this.aD / 1000L / 604800L + " " + bM.ej;
      } else if (this.aD / 1000L >= 86400L) {
         return this.aD / 1000L / 86400L + " " + bM.ek;
      } else if (this.aD / 1000L >= 3600L) {
         return this.aD / 1000L / 3600L + " " + bM.el;
      } else {
         return this.aD / 1000L >= 60L ? this.aD / 1000L / 60L + " " + bM.en : "";
      }
   }

   public final aT a() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      aT var1;
      (var1 = new aT()).a = this.a;
      if (this.F != null) {
         var1.F = new cu();

         for(int var2 = $np_0iC2Q1[0]; var2 < this.F.size(); ++var2) {
            aU var3;
            (var3 = new aU()).a = ((aU)this.F.elementAt(var2)).a;
            var3.E = ((aU)this.F.elementAt(var2)).E;
            var1.F.addElement(var3);
         }
      }

      var1.eO = this.eO;
      var1.eP = this.eP;
      var1.eQ = this.eQ;
      var1.eR = this.eR;
      var1.aD = this.aD;
      var1.cg = this.cg;
      var1.eS = this.eS;
      var1.eT = this.eT;
      var1.eU = this.eU;
      var1.eV = this.eV;
      var1.eW = this.eW;
      var1.eX = this.eX;
      var1.eY = this.eY;
      var1.eZ = this.eZ;
      var1.cj = this.cj;
      return var1;
   }

   public final int O() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      if (this.F != null) {
         for(int var1 = $np_0iC2Q1[0]; var1 < this.F.size(); ++var1) {
            if (((aU)this.F.elementAt(var1)).a.E == $np_0iC2Q1[38]) {
               return ((aU)this.F.elementAt(var1)).E;
            }
         }
      }

      return $np_0iC2Q1[39];
   }

   public final boolean ar() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.a.y != 0 && this.a.y != $np_0iC2Q1[29] && this.a.y != $np_0iC2Q1[30] && this.a.y != $np_0iC2Q1[2] && this.a.y != $np_0iC2Q1[4] ? $np_0iC2Q1[0] : $np_0iC2Q1[1]);
   }

   public final void cD() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      if (!this.ag()) {
         this.aD = 0L;
      }

   }

   // $FF: synthetic method
   private static String $d_jHikaNbL(byte[] var0) {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{64, 84, -5, -81, -46, 105, -113, -105, -52, 114, 97, 105, 97, 43, 111, -73};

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
   private static void $init_OJraoT() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      $s_frZmA1 = $d_jHikaNbL(new byte[]{40, -51, 1, 49, -118, -58, 26});
      $s_RvZeHa = $d_jHikaNbL(new byte[]{-17, 56, -75, 68, 81, -89, -22, 17, -51, -4, -111, -96, 106, -19, -80, 28, 63, -24, 69, -116, 97, -9, -70, 89, -99, -52, 65, 99, -102, 61, -128, 51, 79, -104, 21, -79, -79, 7, 74, -118, -83, -100, 49, 25, -54, 13, 80, -57, -97, 72, 37, -27, -63, 87, 26, -79, 125, 108, -31, -60, -6, 93, 32, -103, -81, 120, -11, 111, 17, 103, 42, -28, 13, 60, -47, 15, 42, -83, -16, -83, -1, 40, -123, 51, 33, -73, -6, 8, -35, 12, -127, -90, 90, -3, -64, 8, 15, -40, 85, -70, -53, -57, -118, 126, -16, -36, 113, 70, -107, -51, -112, 117, 126, -120, 101, -76, -89, 23, 90, 78, -65, -84, 33, 22, -66, 29, 96, -91, 72, -72, 53, -60, -18, 39, 106, -98, 105, 124, 17, 38, 10, 109, 48, -107, -105, 104, -59, 20, 55, 119, 58, -18, -39, 76, -63, -10, -51, 120, 65, 8, 112, 91, -44, -7, 114, -121, -54, 62, 111, 99, -22, 21});
   }

   public final boolean ah() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.a.y == $np_0iC2Q1[28] ? $np_0iC2Q1[1] : $np_0iC2Q1[0]);
   }

   public final String j() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      if (this.aD <= 0L) {
         return bM.cd;
      } else {
         Calendar var1;
         (var1 = Calendar.getInstance()).setTimeZone(TimeZone.getTimeZone($s_frZmA1));
         var1.setTime(new Date(this.aD));
         int var2 = var1.get($np_0iC2Q1[8]);
         int var3 = var1.get($np_0iC2Q1[9]);
         int var4 = var1.get($np_0iC2Q1[25]);
         int var5 = var1.get($np_0iC2Q1[29]) + $np_0iC2Q1[1];
         int var6 = var1.get($np_0iC2Q1[1]);
         return var4 + "/" + var5 + "/" + var6 + " " + var2 + "h" + var3 + "'";
      }
   }

   public final boolean ak() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.eZ != $np_0iC2Q1[15] && this.eZ != $np_0iC2Q1[16] && this.eZ != $np_0iC2Q1[17] && this.eZ != $np_0iC2Q1[18] && this.eZ != $np_0iC2Q1[19] && this.eZ != $np_0iC2Q1[20] && this.eZ != $np_0iC2Q1[21] && this.eZ != $np_0iC2Q1[32] && this.eZ != $np_0iC2Q1[33] && this.eZ != $np_0iC2Q1[26] && this.eZ != $np_0iC2Q1[22] && this.eZ != $np_0iC2Q1[13] && this.eZ != $np_0iC2Q1[14] && this.eZ != $np_0iC2Q1[6] && this.eZ != $np_0iC2Q1[29] && this.eZ != $np_0iC2Q1[2] && this.eZ != $np_0iC2Q1[4] && this.eZ != $np_0iC2Q1[28] ? $np_0iC2Q1[0] : $np_0iC2Q1[1]);
   }

   public final boolean at() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.a.y == $np_0iC2Q1[1] ? $np_0iC2Q1[1] : $np_0iC2Q1[0]);
   }

   public final boolean au() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      if (this.F != null) {
         for(int var1 = $np_0iC2Q1[0]; var1 < this.F.size(); ++var1) {
            if (((aU)this.F.elementAt(var1)).a.E == $np_0iC2Q1[40]) {
               return (boolean)$np_0iC2Q1[1];
            }
         }
      }

      return (boolean)$np_0iC2Q1[0];
   }

   public final boolean ag() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)($np_0iC2Q1[26] <= this.a.y && this.a.y <= $np_0iC2Q1[27] ? $np_0iC2Q1[1] : $np_0iC2Q1[0]);
   }

   public final boolean ao() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.eZ == $np_0iC2Q1[34] ? $np_0iC2Q1[1] : $np_0iC2Q1[0]);
   }

   public final int N() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      if (this.a.A > 0 && this.a.A < $np_0iC2Q1[15]) {
         return $np_0iC2Q1[30];
      } else if (this.a.A >= $np_0iC2Q1[15] && this.a.A < $np_0iC2Q1[35]) {
         return $np_0iC2Q1[4];
      } else if (this.a.A >= $np_0iC2Q1[35] && this.a.A < $np_0iC2Q1[36]) {
         return $np_0iC2Q1[9];
      } else {
         return this.a.A >= $np_0iC2Q1[36] && this.a.A < $np_0iC2Q1[37] ? $np_0iC2Q1[11] : $np_0iC2Q1[22];
      }
   }

   public final boolean aj() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      if (this.ak()) {
         return (boolean)$np_0iC2Q1[1];
      } else {
         return (boolean)(!this.am() && !this.an() && !this.ao() && !this.ap() ? $np_0iC2Q1[0] : $np_0iC2Q1[1]);
      }
   }

   public final boolean as() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.a.y != $np_0iC2Q1[23] && this.a.y != $np_0iC2Q1[25] && this.a.y != $np_0iC2Q1[3] && this.a.y != $np_0iC2Q1[5] ? $np_0iC2Q1[0] : $np_0iC2Q1[1]);
   }

   // $FF: synthetic method
   private static void $npi_AqBgxc() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      String var0 = $s_RvZeHa;
      int var1 = var0.length() / 4;
      $np_0iC2Q1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_0iC2Q1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final aT c(int var1) {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      aT var2;
      (var2 = this.a()).cg = (boolean)$np_0iC2Q1[1];
      int var3;
      if ((var3 = var1 - var2.eT) == 0) {
         return var2;
      } else {
         var2.eT = var1;
         if (var2.F != null) {
            for(int var5 = $np_0iC2Q1[0]; var5 < var2.F.size(); ++var5) {
               aU var4;
               if ((var4 = (aU)var2.F.elementAt(var5)).a.E != $np_0iC2Q1[2] && var4.a.E != $np_0iC2Q1[3]) {
                  if (var4.a.E != $np_0iC2Q1[4] && var4.a.E != $np_0iC2Q1[5] && var4.a.E != $np_0iC2Q1[6]) {
                     if (var4.a.E != $np_0iC2Q1[7] && var4.a.E != $np_0iC2Q1[8] && var4.a.E != $np_0iC2Q1[9] && var4.a.E != $np_0iC2Q1[10] && var4.a.E != $np_0iC2Q1[11] && var4.a.E != $np_0iC2Q1[12] && var4.a.E != $np_0iC2Q1[13] && var4.a.E != $np_0iC2Q1[14] && var4.a.E != $np_0iC2Q1[15]) {
                        if (var4.a.E != $np_0iC2Q1[16] && var4.a.E != $np_0iC2Q1[17] && var4.a.E != $np_0iC2Q1[18] && var4.a.E != $np_0iC2Q1[19] && var4.a.E != $np_0iC2Q1[20] && var4.a.E != $np_0iC2Q1[21]) {
                           if (var4.a.E == $np_0iC2Q1[22]) {
                              var4.E += var3 * $np_0iC2Q1[23];
                           }
                        } else {
                           var4.E += var3 * $np_0iC2Q1[24];
                        }
                     } else {
                        var4.E += var3 * $np_0iC2Q1[25];
                     }
                  } else {
                     var4.E += var3 * $np_0iC2Q1[7];
                  }
               } else {
                  var4.E += var3 * $np_0iC2Q1[12];
               }
            }
         }

         return var2;
      }
   }

   public final boolean al() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.eZ != $np_0iC2Q1[3] && this.eZ != $np_0iC2Q1[5] ? $np_0iC2Q1[0] : $np_0iC2Q1[1]);
   }

   public final boolean am() {
      if ($op_IQT0ta != $op_IQT0ta) {
         int var10000 = $op_IQT0ta;
      }

      return (boolean)(this.eZ == $np_0iC2Q1[11] ? $np_0iC2Q1[1] : $np_0iC2Q1[0]);
   }
}
