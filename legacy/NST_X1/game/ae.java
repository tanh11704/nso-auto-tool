public final class ae {
   // $FF: synthetic field
   private static String $s_NGqWDO;
   // $FF: synthetic field
   private static int $op_zeKZid;
   public String n;
   public int E;
   // $FF: synthetic field
   private static String $s_pgZvnG;
   // $FF: synthetic field
   private static int[] $np_badAI6;
   public ct l = new ct();

   public ae(String var1, int var2) {
      this.n = var1;
      this.E = var2;
   }

   static {
      $init_4htDef();
      $npi_ijgWH5();
   }

   private void bL() {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      while(this.l.size() > $np_badAI6[3]) {
         this.l.removeElementAt($np_badAI6[1]);
      }

   }

   // $FF: synthetic method
   private static void $init_4htDef() {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      $s_NGqWDO = $d_TL0szeWi(new byte[]{40, 47, -37, 122, 16});
      $s_pgZvnG = $d_TL0szeWi(new byte[]{-51, 28, -101, 57, 1, -102, 114, -116, -14, 27, 124, 4, 122, 47, -41, 38, -49, 74, 111});
   }

   public final void d(String var1, String var2) {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      int var3 = $np_badAI6[0];
      if (bO.dz && ac.a().a() == this && bO.fM == this.l.size() - $np_badAI6[1]) {
         var3 = $np_badAI6[1];
      }

      this.l.addElement($s_NGqWDO.concat(String.valueOf(var1)));
      ct var4 = aJ.i.a(var2, $np_badAI6[2]);

      for(int var5 = $np_badAI6[0]; var5 < var4.size(); ++var5) {
         this.l.addElement("c0" + var4.elementAt(var5));
      }

      if (var3 != 0) {
         bO.a().fe();
      }

      this.bL();
   }

   // $FF: synthetic method
   private static String $d_TL0szeWi(byte[] var0) {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-47, 4, -123, 28, -8, -29, 56, 46, 2, -21, 21, -104, 40, 4, -126, -51};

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
   private static void $npi_ijgWH5() {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      String var0 = $s_pgZvnG;
      int var1 = var0.length() / 4;
      $np_badAI6 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_badAI6[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void C(String var1) {
      if ($op_zeKZid != $op_zeKZid) {
         int var10000 = $op_zeKZid;
      }

      int var2 = $np_badAI6[0];
      if (bO.dz && ac.a().a() == this && bO.fM == this.l.size() - $np_badAI6[1]) {
         var2 = $np_badAI6[1];
      }

      ct var3 = aJ.i.a(var1, $np_badAI6[2]);

      for(int var4 = $np_badAI6[0]; var4 < var3.size(); ++var4) {
         this.l.addElement(var3.elementAt(var4));
      }

      if (var2 != 0) {
         bO.a().fe();
      }

      this.bL();
   }
}
