import org.microemu.applet.CookieRecordStoreManager;

public final class bk {
   public String[] a;

   public bk(CookieRecordStoreManager var1) {
   }

   public bk(CookieRecordStoreManager var1, char[] var2) {
      this.a = new String[var2.length / 3072 + 1];
      System.out.println("CookieContent(before): " + this.a.length);
      int var5 = 0;

      for(int var3 = 0; var3 < this.a.length; ++var3) {
         int var4 = 3072;
         if (var5 + 3072 > var2.length) {
            var4 = var2.length - var5;
         }

         System.out.println("CookieContent: " + var3 + "," + var5 + "," + var4);
         this.a[var3] = new String(var2, var5, var4);
         var5 += var4;
      }

   }

   public final void a(int var1, String var2) {
      if (this.a == null) {
         this.a = new String[var1 + 1];
      } else if (this.a.length <= var1) {
         String[] var3 = new String[var1 + 1];
         System.arraycopy(this.a, 0, var3, 0, this.a.length);
         this.a = var3;
      }

      System.out.println("setPart: " + var1 + "," + this.a.length);
      this.a[var1] = var2;
   }

   public final String[] a() {
      System.out.println("getParts: " + this.a);
      return this.a;
   }
}
