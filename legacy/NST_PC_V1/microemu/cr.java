final class cr implements cq {
   cr a;
   private final co b;
   private final int c;
   private final int d;
   private final int e;
   private int f;
   private int g;
   private ci h;
   private ci i;
   private cj j;

   cr(co var1, int var2, String var3, String var4, String var5, Object var6) {
      if (var1.g == null) {
         var1.g = this;
      } else {
         var1.h.a = this;
      }

      var1.h = this;
      this.b = var1;
      this.c = var2;
      this.d = var1.a(var3);
      this.e = var1.a(var4);
      if (var5 != null) {
         this.f = var1.a(var5);
      }

      if (var6 != null) {
         this.g = var1.a(var6).a;
      }

   }

   public final ch a(String var1, boolean var2) {
      ck var3;
      (var3 = new ck()).b(this.b.a(var1)).b(0);
      ci var4 = new ci(this.b, true, var3, var3, 2);
      if (var2) {
         var4.a = this.h;
         this.h = var4;
      } else {
         var4.a = this.i;
         this.i = var4;
      }

      return var4;
   }

   public final void a(cj var1) {
      var1.b = this.j;
      this.j = var1;
   }

   final int a() {
      int var1 = 8;
      if (this.g != 0) {
         this.b.a("ConstantValue");
         var1 += 8;
      }

      if ((this.c & 4096) != 0 && (this.b.b & '\uffff') < 49) {
         this.b.a("Synthetic");
         var1 += 6;
      }

      if ((this.c & 131072) != 0) {
         this.b.a("Deprecated");
         var1 += 6;
      }

      if (this.f != 0) {
         this.b.a("Signature");
         var1 += 8;
      }

      if (this.h != null) {
         this.b.a("RuntimeVisibleAnnotations");
         var1 += 8 + this.h.b();
      }

      if (this.i != null) {
         this.b.a("RuntimeInvisibleAnnotations");
         var1 += 8 + this.i.b();
      }

      if (this.j != null) {
         var1 += this.j.a(this.b, (byte[])null, 0, -1, -1);
      }

      return var1;
   }

   final void a(ck var1) {
      var1.b(this.c).b(this.d).b(this.e);
      int var2 = 0;
      if (this.g != 0) {
         ++var2;
      }

      if ((this.c & 4096) != 0 && (this.b.b & '\uffff') < 49) {
         ++var2;
      }

      if ((this.c & 131072) != 0) {
         ++var2;
      }

      if (this.f != 0) {
         ++var2;
      }

      if (this.h != null) {
         ++var2;
      }

      if (this.i != null) {
         ++var2;
      }

      if (this.j != null) {
         var2 += this.j.a();
      }

      var1.b(var2);
      if (this.g != 0) {
         var1.b(this.b.a("ConstantValue"));
         var1.c(2).b(this.g);
      }

      if ((this.c & 4096) != 0 && (this.b.b & '\uffff') < 49) {
         var1.b(this.b.a("Synthetic")).c(0);
      }

      if ((this.c & 131072) != 0) {
         var1.b(this.b.a("Deprecated")).c(0);
      }

      if (this.f != 0) {
         var1.b(this.b.a("Signature"));
         var1.c(2).b(this.f);
      }

      if (this.h != null) {
         var1.b(this.b.a("RuntimeVisibleAnnotations"));
         this.h.a(var1);
      }

      if (this.i != null) {
         var1.b(this.b.a("RuntimeInvisibleAnnotations"));
         this.i.a(var1);
      }

      if (this.j != null) {
         this.j.a(this.b, (byte[])null, 0, -1, -1, var1);
      }

   }
}
