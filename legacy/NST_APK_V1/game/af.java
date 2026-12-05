public final class af {
   public String n;
   // $FF: synthetic field
   private static int[] $np_qIisOq;
   // $FF: synthetic field
   private static String $s_1jYgok;
   public cu m = new cu();
   // $FF: synthetic field
   private static String $s_Au3zdM;
   // $FF: synthetic field
   private static int $op_On751Y;
   public int E;

   public af(String var1, int var2) {
      this.n = var1;
      this.E = var2;
   }

   static {
      $init_WjYd39();
      $npi_QL25cB();
   }

   private void bM() {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      while(this.m.size() > $np_qIisOq[3]) {
         this.m.removeElementAt($np_qIisOq[1]);
      }

   }

   // $FF: synthetic method
   private static void $init_WjYd39() {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      $s_Au3zdM = $d_6Qu3qmVM(new byte[]{-54, -115, 45, 122, 16});
      $s_1jYgok = $d_6Qu3qmVM(new byte[]{103, 64, 109, 66, -85, 32, -28, -128, -63, 0, -51, 122, 125, -32, 52, -59, 69, 74, 111});
   }

   public final void d(String var1, String var2) {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      int var3 = $np_qIisOq[0];
      if (bP.dx && ad.a().a() == this && bP.fM == this.m.size() - $np_qIisOq[1]) {
         var3 = $np_qIisOq[1];
      }

      this.m.addElement($s_Au3zdM.concat(String.valueOf(var1)));
      cu var4 = aK.i.a(var2, $np_qIisOq[2]);

      for(int var5 = $np_qIisOq[0]; var5 < var4.size(); ++var5) {
         this.m.addElement("c0" + var4.elementAt(var5));
      }

      if (var3 != 0) {
         bP.a().ff();
      }

      this.bM();
   }

   // $FF: synthetic method
   private static String $d_6Qu3qmVM(byte[] var0) {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{101, 125, 10, 2, 13, 56, 89, -43, 103, 127, 48, -50, -108, -13, -70, -110};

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
   private static void $npi_QL25cB() {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      String var0 = $s_1jYgok;
      int var1 = var0.length() / 4;
      $np_qIisOq = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_qIisOq[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void C(String var1) {
      if ($op_On751Y != $op_On751Y) {
         int var10000 = $op_On751Y;
      }

      int var2 = $np_qIisOq[0];
      if (bP.dx && ad.a().a() == this && bP.fM == this.m.size() - $np_qIisOq[1]) {
         var2 = $np_qIisOq[1];
      }

      cu var3 = aK.i.a(var1, $np_qIisOq[2]);

      for(int var4 = $np_qIisOq[0]; var4 < var3.size(); ++var4) {
         this.m.addElement(var3.elementAt(var4));
      }

      if (var2 != 0) {
         bP.a().ff();
      }

      this.bM();
   }
}
