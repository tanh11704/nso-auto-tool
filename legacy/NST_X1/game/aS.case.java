import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import javax.microedition.lcdui.Image;

public final class aS {
   public int eN;
   private int eX;
   public long aH;
   public int eZ;
   // $FF: synthetic field
   private static int $op_UtkHge;
   public ct E;
   public boolean cm;
   public long aF;
   public int eO;
   public long aE;
   public boolean ci;
   public int eW;
   public int eV;
   // $FF: synthetic field
   private static int[] $np_GKfVsK;
   // $FF: synthetic field
   private static String $s_0oV0YO;
   public boolean ck;
   public int eU;
   public boolean cl;
   public aV a;
   public long aG;
   private int eP;
   public int eT;
   public int eS;
   public Image l;
   public int eR;
   public boolean cj;
   public ap h;
   // $FF: synthetic field
   private static String $s_n9f74d;
   public int fb;
   public int fa;
   public int eY;
   public int eQ;

   public aS() {
      this.cm = (boolean)$np_GKfVsK[0];
      this.fb = $np_GKfVsK[0];
      this.aH = 0L;
   }

   static {
      $init_snDSht();
      $npi_L7a8Bo();
   }

   public final String j() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      if (this.aE <= 0L) {
         return bL.cd;
      } else {
         Calendar var1;
         (var1 = Calendar.getInstance()).setTimeZone(TimeZone.getTimeZone($s_n9f74d));
         var1.setTime(new Date(this.aE));
         int var2 = var1.get($np_GKfVsK[8]);
         int var3 = var1.get($np_GKfVsK[9]);
         int var4 = var1.get($np_GKfVsK[25]);
         int var5 = var1.get($np_GKfVsK[29]) + $np_GKfVsK[1];
         int var6 = var1.get($np_GKfVsK[1]);
         return var4 + "/" + var5 + "/" + var6 + " " + var2 + "h" + var3 + "'";
      }
   }

   public final boolean ag() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.a.y >= 0 && this.a.y <= $np_GKfVsK[12] ? $np_GKfVsK[1] : $np_GKfVsK[0]);
   }

   public final boolean at() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.a.y != $np_GKfVsK[23] && this.a.y != $np_GKfVsK[25] && this.a.y != $np_GKfVsK[3] && this.a.y != $np_GKfVsK[5] ? $np_GKfVsK[0] : $np_GKfVsK[1]);
   }

   // $FF: synthetic method
   private static void $init_snDSht() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      $s_n9f74d = $d_bEe3eZ6z(new byte[]{-48, 63, -54, -105, -115, -58, 26});
      $s_0oV0YO = $d_bEe3eZ6z(new byte[]{107, -14, 102, -70, 84, 86, -115, 79, -91, -123, -15, -78, -33, -50, 5, -4, -69, 34, -106, 98, 100, 6, -35, 55, -11, -75, 33, 113, 47, 30, 53, -85, -53, 82, -58, 87, -76, -10, 45, -6, -59, -27, 81, 27, 127, 46, -27, 103, 27, -126, -10, 59, -60, -90, 125, -49, 21, 21, -127, -42, 79, 126, -107, 49, 43, -78, 38, -51, 20, -106, 77, -108, 101, 69, -79, -19, -97, -114, 69, 13, 123, -30, 86, -111, 36, 70, -99, -104, -75, 117, -31, -76, -17, -34, 117, -32, -117, 18, -122, 88, 14, 54, -19, 46, -104, -91, 17, 84, 88, -18, 37, -107, 58, 66, -74, 74, 98, -26, 61, 30, -41, -43, 65, 4, 3, 62, -43, 69, 48, 114, -26, 58, 41, -42, 13, -50, 1, 5, 113, 52, 63, 78, -123, 117, -29, -94, 22, -22, 50, -122, 93, -66, 49, 53, -95, -28, -16, -45, 74, -32, 8, -111, -127, 31, 117, 118, -83, 110, -121, -50, -22, 21});
   }

   public final boolean ak() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      if (this.al()) {
         return (boolean)$np_GKfVsK[1];
      } else {
         return (boolean)(!this.an() && !this.ao() && !this.ap() && !this.aq() ? $np_GKfVsK[0] : $np_GKfVsK[1]);
      }
   }

   public final aS a() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      aS var1;
      (var1 = new aS()).a = this.a;
      if (this.E != null) {
         var1.E = new ct();

         for(int var2 = $np_GKfVsK[0]; var2 < this.E.size(); ++var2) {
            aT var3;
            (var3 = new aT()).a = ((aT)this.E.elementAt(var2)).a;
            var3.E = ((aT)this.E.elementAt(var2)).E;
            var1.E.addElement(var3);
         }
      }

      var1.eO = this.eO;
      var1.eP = this.eP;
      var1.eQ = this.eQ;
      var1.eR = this.eR;
      var1.aE = this.aE;
      var1.ci = this.ci;
      var1.eS = this.eS;
      var1.eT = this.eT;
      var1.eU = this.eU;
      var1.eV = this.eV;
      var1.eW = this.eW;
      var1.eX = this.eX;
      var1.eY = this.eY;
      var1.eZ = this.eZ;
      var1.cl = this.cl;
      return var1;
   }

   public final boolean ap() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.eZ == $np_GKfVsK[34] ? $np_GKfVsK[1] : $np_GKfVsK[0]);
   }

   public final boolean al() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.eZ != $np_GKfVsK[15] && this.eZ != $np_GKfVsK[16] && this.eZ != $np_GKfVsK[17] && this.eZ != $np_GKfVsK[18] && this.eZ != $np_GKfVsK[19] && this.eZ != $np_GKfVsK[20] && this.eZ != $np_GKfVsK[21] && this.eZ != $np_GKfVsK[32] && this.eZ != $np_GKfVsK[33] && this.eZ != $np_GKfVsK[26] && this.eZ != $np_GKfVsK[22] && this.eZ != $np_GKfVsK[13] && this.eZ != $np_GKfVsK[14] && this.eZ != $np_GKfVsK[6] && this.eZ != $np_GKfVsK[29] && this.eZ != $np_GKfVsK[2] && this.eZ != $np_GKfVsK[4] && this.eZ != $np_GKfVsK[28] ? $np_GKfVsK[0] : $np_GKfVsK[1]);
   }

   public final aS c(int var1) {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      aS var2;
      (var2 = this.a()).ci = (boolean)$np_GKfVsK[1];
      int var3;
      if ((var3 = var1 - var2.eT) == 0) {
         return var2;
      } else {
         var2.eT = var1;
         if (var2.E != null) {
            for(int var5 = $np_GKfVsK[0]; var5 < var2.E.size(); ++var5) {
               aT var4;
               if ((var4 = (aT)var2.E.elementAt(var5)).a.E != $np_GKfVsK[2] && var4.a.E != $np_GKfVsK[3]) {
                  if (var4.a.E != $np_GKfVsK[4] && var4.a.E != $np_GKfVsK[5] && var4.a.E != $np_GKfVsK[6]) {
                     if (var4.a.E != $np_GKfVsK[7] && var4.a.E != $np_GKfVsK[8] && var4.a.E != $np_GKfVsK[9] && var4.a.E != $np_GKfVsK[10] && var4.a.E != $np_GKfVsK[11] && var4.a.E != $np_GKfVsK[12] && var4.a.E != $np_GKfVsK[13] && var4.a.E != $np_GKfVsK[14] && var4.a.E != $np_GKfVsK[15]) {
                        if (var4.a.E != $np_GKfVsK[16] && var4.a.E != $np_GKfVsK[17] && var4.a.E != $np_GKfVsK[18] && var4.a.E != $np_GKfVsK[19] && var4.a.E != $np_GKfVsK[20] && var4.a.E != $np_GKfVsK[21]) {
                           if (var4.a.E == $np_GKfVsK[22]) {
                              var4.E += var3 * $np_GKfVsK[23];
                           }
                        } else {
                           var4.E += var3 * $np_GKfVsK[24];
                        }
                     } else {
                        var4.E += var3 * $np_GKfVsK[25];
                     }
                  } else {
                     var4.E += var3 * $np_GKfVsK[7];
                  }
               } else {
                  var4.E += var3 * $np_GKfVsK[12];
               }
            }
         }

         return var2;
      }
   }

   public final boolean as() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.a.y != 0 && this.a.y != $np_GKfVsK[29] && this.a.y != $np_GKfVsK[30] && this.a.y != $np_GKfVsK[2] && this.a.y != $np_GKfVsK[4] ? $np_GKfVsK[0] : $np_GKfVsK[1]);
   }

   public final boolean av() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      if (this.E != null) {
         for(int var1 = $np_GKfVsK[0]; var1 < this.E.size(); ++var1) {
            if (((aT)this.E.elementAt(var1)).a.E == $np_GKfVsK[40]) {
               return (boolean)$np_GKfVsK[1];
            }
         }
      }

      return (boolean)$np_GKfVsK[0];
   }

   public final boolean an() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.eZ == $np_GKfVsK[11] ? $np_GKfVsK[1] : $np_GKfVsK[0]);
   }

   public final String k() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      if (this.aE <= 0L) {
         return bL.cd;
      } else if (this.aE / 1000L >= 2592000L) {
         return this.aE / 1000L / 2592000L + " " + bL.ei;
      } else if (this.aE / 1000L >= 604800L) {
         return this.aE / 1000L / 604800L + " " + bL.ej;
      } else if (this.aE / 1000L >= 86400L) {
         return this.aE / 1000L / 86400L + " " + bL.ek;
      } else if (this.aE / 1000L >= 3600L) {
         return this.aE / 1000L / 3600L + " " + bL.el;
      } else {
         return this.aE / 1000L >= 60L ? this.aE / 1000L / 60L + " " + bL.en : "";
      }
   }

   // $FF: synthetic method
   private static String $d_bEe3eZ6z(byte[] var0) {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-6, 80, 44, -111, 115, -109, -124, 102, 12, -36, -81, -63, 37, 71, 32, 19};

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

   public final boolean ah() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)($np_GKfVsK[26] <= this.a.y && this.a.y <= $np_GKfVsK[27] ? $np_GKfVsK[1] : $np_GKfVsK[0]);
   }

   public final int S() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      if (this.E != null) {
         for(int var1 = $np_GKfVsK[0]; var1 < this.E.size(); ++var1) {
            if (((aT)this.E.elementAt(var1)).a.E == $np_GKfVsK[38]) {
               return ((aT)this.E.elementAt(var1)).E;
            }
         }
      }

      return $np_GKfVsK[39];
   }

   public final boolean ar() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.R() == this.eT ? $np_GKfVsK[1] : $np_GKfVsK[0]);
   }

   public final boolean aj() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.eZ != $np_GKfVsK[25] && this.eZ != $np_GKfVsK[23] && this.eZ != $np_GKfVsK[30] && this.eZ != $np_GKfVsK[31] ? $np_GKfVsK[0] : $np_GKfVsK[1]);
   }

   public final boolean am() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.eZ != $np_GKfVsK[3] && this.eZ != $np_GKfVsK[5] ? $np_GKfVsK[0] : $np_GKfVsK[1]);
   }

   public final void cC() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      if (!this.ah()) {
         this.aE = 0L;
      }

   }

   public final boolean ai() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.a.y == $np_GKfVsK[28] ? $np_GKfVsK[1] : $np_GKfVsK[0]);
   }

   // $FF: synthetic method
   private static void $npi_L7a8Bo() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      String var0 = $s_0oV0YO;
      int var1 = var0.length() / 4;
      $np_GKfVsK = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_GKfVsK[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final int R() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      if (this.a.A > 0 && this.a.A < $np_GKfVsK[15]) {
         return $np_GKfVsK[30];
      } else if (this.a.A >= $np_GKfVsK[15] && this.a.A < $np_GKfVsK[35]) {
         return $np_GKfVsK[4];
      } else if (this.a.A >= $np_GKfVsK[35] && this.a.A < $np_GKfVsK[36]) {
         return $np_GKfVsK[9];
      } else {
         return this.a.A >= $np_GKfVsK[36] && this.a.A < $np_GKfVsK[37] ? $np_GKfVsK[11] : $np_GKfVsK[22];
      }
   }

   public final boolean ao() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.eZ == $np_GKfVsK[12] ? $np_GKfVsK[1] : $np_GKfVsK[0]);
   }

   public final boolean au() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.a.y == $np_GKfVsK[1] ? $np_GKfVsK[1] : $np_GKfVsK[0]);
   }

   public final boolean aq() {
      if ($op_UtkHge != $op_UtkHge) {
         int var10000 = $op_UtkHge;
      }

      return (boolean)(this.eZ == $np_GKfVsK[28] ? $np_GKfVsK[1] : $np_GKfVsK[0]);
   }
}
