import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;

public class y {
   public static boolean ab;
   // $FF: synthetic field
   private static String $s_gFpYdR;
   // $FF: synthetic field
   private static String $s_pH47qe;
   // $FF: synthetic field
   private static String $s_OggfJ8;
   // $FF: synthetic field
   private static int[] $np_XAIXIi;
   // $FF: synthetic field
   private static int $op_v8xdRq;
   // $FF: synthetic field
   private static String $s_7fQCLh;

   static {
      $init_IzaBa1();
      $npi_qc5VVQ();
      ab = (boolean)$np_XAIXIi[0];
   }

   public static int a(String var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      try {
         return Integer.parseInt(var0);
      } catch (Exception var1) {
         return $np_XAIXIi[2];
      }
   }

   // $FF: synthetic method
   private static String $d_jx0M79hh(byte[] var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{59, -1, 97, -84, -14, -31, 53, -87, 28, 121, -46, 5, 20, -121, 117, -113};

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

   public static void ap() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      ByteArrayOutputStream var0 = new ByteArrayOutputStream();
      DataOutputStream var1 = new DataOutputStream(var0);

      try {
         var1.writeBoolean(aM.bq);
         var1.writeInt(aM.dn);
         var1.writeBoolean(aM.br);
         var1.writeInt(aM.do);
         var1.writeBoolean(aM.bs);
         var1.writeInt(aM.dp);
         var1.writeBoolean(aM.bt);
         var1.writeBoolean(aM.bR);
         var1.writeBoolean(aM.bP);
         var1.writeInt(aM.eC);
         var1.writeBoolean(aM.bQ);
         var1.writeInt(aM.eD);
         var1.writeBoolean(aM.bS);
         var1.writeInt(aM.eE);
         var1.writeBoolean(aM.bT);
         var1.writeInt(aM.eF);
         var1.writeBoolean(aM.bU);
         var1.writeBoolean(aM.bV);
         var1.writeBoolean(aM.bW);
         var1.writeBoolean(aM.bO);
         var1.writeBoolean(aM.bN);
         var1.writeBoolean(aM.bX);
         var1.writeBoolean(aM.bK);
         var1.writeBoolean(aM.bM);
         var1.writeBoolean(aM.bG);
         var1.writeBoolean(aM.bH);
         var1.writeBoolean(aM.bI);
         var1.writeBoolean(aM.bJ);
         var1.writeBoolean(aM.bL);
         int var2 = $np_XAIXIi[0];

         for(int var3 = $np_XAIXIi[0]; var3 < B.b.length; ++var3) {
            if (B.b[var3] >= 0) {
               ++var2;
            }
         }

         var1.writeInt(var2);

         for(int var6 = $np_XAIXIi[0]; var6 < B.b.length; ++var6) {
            if (B.b[var6] >= 0) {
               var1.writeShort(B.b[var6]);
            }
         }

         var2 = $np_XAIXIi[0];

         for(int var7 = $np_XAIXIi[0]; var7 < B.c.length; ++var7) {
            if (B.c[var7] >= 0) {
               ++var2;
            }
         }

         var1.writeInt(var2);

         for(int var8 = $np_XAIXIi[0]; var8 < B.c.length; ++var8) {
            if (B.c[var8] >= 0) {
               var1.writeShort(B.c[var8]);
            }
         }

         var1.writeBoolean(aM.cb);
         var1.writeBoolean(aM.cc);
         var1.writeBoolean(aM.bF);
         var1.writeBoolean(aM.cd);
         var1.writeBoolean(aM.bY);
         var1.writeBoolean(aM.bZ);
         var1.writeBoolean(aM.ca);
         var1.flush();
         var0.flush();
         bG.a($s_OggfJ8, var0.toByteArray());
      } catch (Exception var4) {
      }
   }

   // $FF: synthetic method
   private static void $npi_qc5VVQ() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      String var0 = $s_pH47qe;
      int var1 = var0.length() / 4;
      $np_XAIXIi = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_XAIXIi[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void aq() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      if (bG.a($s_OggfJ8) != null) {
         ByteArrayInputStream var0 = new ByteArrayInputStream(bG.a($s_OggfJ8));
         DataInputStream var1 = new DataInputStream(var0);

         try {
            aM.bq = var1.readBoolean();
            aM.dn = var1.readInt();
            aM.br = var1.readBoolean();
            aM.do = var1.readInt();
            aM.bs = var1.readBoolean();
            aM.dp = var1.readInt();
            aM.bt = var1.readBoolean();
            aM.bR = var1.readBoolean();
            aM.bP = var1.readBoolean();
            aM.eC = var1.readInt();
            aM.bQ = var1.readBoolean();
            aM.eD = var1.readInt();
            aM.bS = var1.readBoolean();
            aM.eE = var1.readInt();
            aM.bT = var1.readBoolean();
            aM.eF = var1.readInt();
            aM.bU = var1.readBoolean();
            aM.bV = var1.readBoolean();
            aM.bW = var1.readBoolean();
            aM.bO = var1.readBoolean();
            aM.bN = var1.readBoolean();
            aM.bX = var1.readBoolean();
            aM.bK = var1.readBoolean();
            aM.bM = var1.readBoolean();
            aM.bG = var1.readBoolean();
            aM.bH = var1.readBoolean();
            aM.bI = var1.readBoolean();
            aM.bJ = var1.readBoolean();
            aM.bL = var1.readBoolean();
            int var2 = var1.readInt();
            if (B.b.length < var2) {
               B.b = new short[$np_XAIXIi[3] * (var2 / $np_XAIXIi[3] + $np_XAIXIi[1])];
            }

            for(int var3 = $np_XAIXIi[0]; var3 < var2; ++var3) {
               B.b[var3] = var1.readShort();
            }

            var2 = var1.readInt();
            if (B.c.length < var2) {
               B.c = new short[$np_XAIXIi[3] * (var2 / $np_XAIXIi[3] + $np_XAIXIi[1])];
            }

            for(int var7 = $np_XAIXIi[0]; var7 < var2; ++var7) {
               B.c[var7] = var1.readShort();
            }

            aM.cb = var1.readBoolean();
            aM.cc = var1.readBoolean();
            aM.bF = var1.readBoolean();
            aM.cd = var1.readBoolean();
            aM.bY = var1.readBoolean();

            try {
               aM.bZ = var1.readBoolean();
               aM.ca = var1.readBoolean();
            } catch (EOFException var4) {
               aM.bZ = (boolean)$np_XAIXIi[0];
               aM.ca = (boolean)$np_XAIXIi[0];
            }

            var0.close();
            var1.close();
            return;
         } catch (Exception var5) {
         }
      }

   }

   public static boolean c(int var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      for(int var1 = $np_XAIXIi[0]; var1 < bP.S.size(); ++var1) {
         cA var2;
         if ((var2 = (cA)bP.S.elementAt(var1)) != null && var2.a.L == var0) {
            return (boolean)$np_XAIXIi[1];
         }
      }

      return (boolean)$np_XAIXIi[0];
   }

   public static aM a(String var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      for(int var1 = $np_XAIXIi[0]; var1 < bP.R.size(); ++var1) {
         aM var2;
         if ((var2 = (aM)bP.R.elementAt(var1)).s.equals(var0)) {
            return var2;
         }
      }

      return null;
   }

   public static boolean s() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      label27:
      for(int var0 = $np_XAIXIi[0]; var0 < B.g.size(); ++var0) {
         String var1 = (String)B.g.elementAt(var0);

         for(int var2 = $np_XAIXIi[0]; var2 < bP.L.size(); ++var2) {
            if (((bg)bP.L.elementAt(var2)).a.equals(var1)) {
               continue label27;
            }
         }

         return (boolean)$np_XAIXIi[0];
      }

      return (boolean)$np_XAIXIi[1];
   }

   public static boolean a(boolean var0, String var1, String var2) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      if (var0) {
         bG.c(var2, $np_XAIXIi[2]);
         B.m($s_gFpYdR.concat(String.valueOf(var1)));
      } else {
         bG.c(var2, $np_XAIXIi[1]);
         B.m($s_7fQCLh.concat(String.valueOf(var1)));
      }

      return (boolean)(!var0 ? $np_XAIXIi[1] : $np_XAIXIi[0]);
   }

   public static void c(aM var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      aM.f().b = null;
      aM.f().cv();
      aM.f().a = null;
      aM.f();
      aM.bE = (boolean)$np_XAIXIi[1];
      aM.f().f = var0;
   }

   public static void ao() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

   }

   public static void b(long var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      try {
         Thread.sleep(var0);
      } catch (Exception var2) {
      }
   }

   public static void ar() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      bP.e($np_XAIXIi[4], $np_XAIXIi[0], $np_XAIXIi[0]);
      b(2000L);
      if (bP.A != null) {
         for(int var0 = $np_XAIXIi[0]; var0 < bP.A.length; ++var0) {
            if (bP.A[var0].a.L == $np_XAIXIi[5]) {
               bK.a().b(bP.A[var0].eZ, bP.A[var0].eQ, $np_XAIXIi[1]);
               b(2000L);
               bP.a().ey();
            }
         }
      }

   }

   // $FF: synthetic method
   private static void $init_IzaBa1() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      $s_gFpYdR = $d_jx0M79hh(new byte[]{35, 63, -2, 96, -35, 117, -24, -82});
      $s_7fQCLh = $d_jx0M79hh(new byte[]{-47, 63, -2, 98, -35, 117, -91, -2});
      $s_OggfJ8 = $d_jx0M79hh(new byte[]{39, -72, 53, 33, -30, 64, 83, -76, -3, -10, -69, -40, -66, -32});
      $s_pH47qe = $d_jx0M79hh(new byte[]{-105, 32, -124, -105, 73, -107, -4, 3, -78, 44, 110, 112, -30, -102, 111, -103, 71, -16, 116, 93, 121, -59, -84, 26, 33, 93, -8, -84, 123, 96, -109});
   }
}
