public class cj {
   public final String a;
   private byte[] c;
   cj b;

   protected cj(String var1) {
      this.a = var1;
   }

   protected final cj a(cm var1, int var2, int var3) {
      cj var4;
      (var4 = new cj(this.a)).c = new byte[var3];
      System.arraycopy(var1.a, var2, var4.c, 0, var3);
      return var4;
   }

   private ck b() {
      ck var1;
      (var1 = new ck()).a = this.c;
      var1.b = this.c.length;
      return var1;
   }

   final int a() {
      int var1 = 0;

      for(cj var2 = this; var2 != null; var2 = var2.b) {
         ++var1;
      }

      return var1;
   }

   final int a(co var1, byte[] var2, int var3, int var4, int var5) {
      cj var6 = this;

      for(var3 = 0; var6 != null; var6 = var6.b) {
         var1.a(var6.a);
         var3 += var6.b().b + 6;
      }

      return var3;
   }

   final void a(co var1, byte[] var2, int var3, int var4, int var5, ck var6) {
      for(cj var7 = this; var7 != null; var7 = var7.b) {
         ck var8 = var7.b();
         var6.b(var1.a(var7.a)).c(var8.b);
         var6.a(var8.a, 0, var8.b);
      }

   }
}
