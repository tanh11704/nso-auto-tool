final class ci implements ch {
   private final co b;
   private int c;
   private final boolean d;
   private final ck e;
   private final ck f;
   private final int g;
   ci a;
   private ci h;

   ci(co var1, boolean var2, ck var3, ck var4, int var5) {
      this.b = var1;
      this.d = var2;
      this.e = var3;
      this.f = var4;
      this.g = var5;
   }

   public final void a(String var1, Object var2) {
      ++this.c;
      if (this.d) {
         this.e.b(this.b.a(var1));
      }

      if (var2 instanceof String) {
         this.e.b(115, this.b.a((String)var2));
      } else if (var2 instanceof Byte) {
         this.e.b(66, this.b.a((Byte)var2).a);
      } else if (var2 instanceof Boolean) {
         int var12 = (Boolean)var2 ? 1 : 0;
         this.e.b(90, this.b.a(var12).a);
      } else if (var2 instanceof Character) {
         this.e.b(67, this.b.a((Character)var2).a);
      } else if (var2 instanceof Short) {
         this.e.b(83, this.b.a((Short)var2).a);
      } else if (var2 instanceof cA) {
         this.e.b(99, this.b.a(((cA)var2).b()));
      } else if (var2 instanceof byte[]) {
         byte[] var11 = (byte[])var2;
         this.e.b(91, var11.length);

         for(int var20 = 0; var20 < var11.length; ++var20) {
            this.e.b(66, this.b.a(var11[var20]).a);
         }

      } else if (var2 instanceof boolean[]) {
         boolean[] var10 = (boolean[])var2;
         this.e.b(91, var10.length);

         for(int var19 = 0; var19 < var10.length; ++var19) {
            this.e.b(90, this.b.a(var10[var19] ? 1 : 0).a);
         }

      } else if (var2 instanceof short[]) {
         short[] var9 = (short[])var2;
         this.e.b(91, var9.length);

         for(int var18 = 0; var18 < var9.length; ++var18) {
            this.e.b(83, this.b.a(var9[var18]).a);
         }

      } else if (var2 instanceof char[]) {
         char[] var8 = (char[])var2;
         this.e.b(91, var8.length);

         for(int var17 = 0; var17 < var8.length; ++var17) {
            this.e.b(67, this.b.a(var8[var17]).a);
         }

      } else if (var2 instanceof int[]) {
         int[] var7 = (int[])var2;
         this.e.b(91, var7.length);

         for(int var16 = 0; var16 < var7.length; ++var16) {
            this.e.b(73, this.b.a(var7[var16]).a);
         }

      } else if (var2 instanceof long[]) {
         long[] var6 = (long[])var2;
         this.e.b(91, var6.length);

         for(int var15 = 0; var15 < var6.length; ++var15) {
            this.e.b(74, this.b.a(var6[var15]).a);
         }

      } else if (var2 instanceof float[]) {
         float[] var5 = (float[])var2;
         this.e.b(91, var5.length);

         for(int var14 = 0; var14 < var5.length; ++var14) {
            this.e.b(70, this.b.a(var5[var14]).a);
         }

      } else if (!(var2 instanceof double[])) {
         cu var4 = this.b.a(var2);
         this.e.b(".s.IFJDCS".charAt(var4.b), var4.a);
      } else {
         double[] var3 = (double[])var2;
         this.e.b(91, var3.length);

         for(int var13 = 0; var13 < var3.length; ++var13) {
            this.e.b(68, this.b.a(var3[var13]).a);
         }

      }
   }

   public final void a(String var1, String var2, String var3) {
      ++this.c;
      if (this.d) {
         this.e.b(this.b.a(var1));
      }

      this.e.b(101, this.b.a(var2)).b(this.b.a(var3));
   }

   public final ch a(String var1, String var2) {
      ++this.c;
      if (this.d) {
         this.e.b(this.b.a(var1));
      }

      this.e.b(64, this.b.a(var2)).b(0);
      return new ci(this.b, true, this.e, this.e, this.e.b - 2);
   }

   public final ch a(String var1) {
      ++this.c;
      if (this.d) {
         this.e.b(this.b.a(var1));
      }

      this.e.b(91, 0);
      return new ci(this.b, false, this.e, this.e, this.e.b - 2);
   }

   public final void a() {
      if (this.f != null) {
         byte[] var1;
         (var1 = this.f.a)[this.g] = (byte)(this.c >>> 8);
         var1[this.g + 1] = (byte)this.c;
      }

   }

   final int b() {
      int var1 = 0;

      for(ci var2 = this; var2 != null; var2 = var2.a) {
         var1 += var2.e.b;
      }

      return var1;
   }

   final void a(ck var1) {
      int var2 = 0;
      int var3 = 2;
      ci var4 = this;

      ci var5;
      for(var5 = null; var4 != null; var4 = var4.a) {
         ++var2;
         var3 += var4.e.b;
         var4.a();
         var4.h = var5;
         var5 = var4;
      }

      var1.c(var3);
      var1.b(var2);

      for(ci var6 = var5; var6 != null; var6 = var6.h) {
         var1.a(var6.e.a, 0, var6.e.b);
      }

   }

   static void a(ci[] var0, int var1, ck var2) {
      int var3 = 1 + 2 * (var0.length - var1);

      for(int var4 = var1; var4 < var0.length; ++var4) {
         var3 += var0[var4] == null ? 0 : var0[var4].b();
      }

      var2.c(var3).a(var0.length - var1);

      for(int var9 = var1; var9 < var0.length; ++var9) {
         ci var6 = var0[var9];
         ci var8 = null;

         int var5;
         for(var5 = 0; var6 != null; var6 = var6.a) {
            ++var5;
            var6.a();
            var6.h = var8;
            var8 = var6;
         }

         var2.b(var5);

         for(ci var7 = var8; var7 != null; var7 = var7.h) {
            var2.a(var7.e.a, 0, var7.e.b);
         }
      }

   }
}
