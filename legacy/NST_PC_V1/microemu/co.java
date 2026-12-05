public final class co implements cn {
   static final byte[] a;
   int b;
   int c = 1;
   private ck l = new ck();
   private cu[] m = new cu[256];
   private int n;
   private cu o;
   private cu p;
   final cu d;
   cu[] e;
   private short q;
   private int r;
   private int s;
   String f;
   private int t;
   private int u;
   private int v;
   private int[] w;
   private int x;
   private ck y;
   private int z;
   private int A;
   private ci B;
   private ci C;
   private cj D;
   private int E;
   private ck F;
   cr g;
   cr h;
   cy i;
   cy j;
   private final boolean G;
   private final boolean H;
   boolean k;

   public co(int var1) {
      this.n = (int)((double)0.75F * (double)this.m.length);
      this.o = new cu();
      this.p = new cu();
      this.d = new cu();
      this.G = (var1 & 1) != 0;
      this.H = (var1 & 2) != 0;
   }

   public final void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      this.b = var1;
      this.r = var2;
      this.s = this.c(var3);
      this.f = var3;
      if (var4 != null) {
         this.t = this.a(var4);
      }

      this.u = var5 == null ? 0 : this.c(var5);
      if (var6 != null && var6.length > 0) {
         this.v = var6.length;
         this.w = new int[this.v];

         for(int var7 = 0; var7 < this.v; ++var7) {
            this.w[var7] = this.c(var6[var7]);
         }
      }

   }

   public final void visitSource(String var1, String var2) {
      if (var1 != null) {
         this.x = this.a(var1);
      }

      if (var2 != null) {
         this.y = (new ck()).a(var2);
      }

   }

   public final void visitOuterClass(String var1, String var2, String var3) {
      this.z = this.c(var1);
      if (var2 != null && var3 != null) {
         this.A = this.a(var2, var3);
      }

   }

   public final ch visitAnnotation(String var1, boolean var2) {
      ck var3;
      (var3 = new ck()).b(this.a(var1)).b(0);
      ci var4 = new ci(this, true, var3, var3, 2);
      if (var2) {
         var4.a = this.B;
         this.B = var4;
      } else {
         var4.a = this.C;
         this.C = var4;
      }

      return var4;
   }

   public final void visitAttribute(cj var1) {
      var1.b = this.D;
      this.D = var1;
   }

   public final void visitInnerClass(String var1, String var2, String var3, int var4) {
      if (this.F == null) {
         this.F = new ck();
      }

      ++this.E;
      this.F.b(var1 == null ? 0 : this.c(var1));
      this.F.b(var2 == null ? 0 : this.c(var2));
      this.F.b(var3 == null ? 0 : this.a(var3));
      this.F.b(var4);
   }

   public final cq visitField(int var1, String var2, String var3, String var4, Object var5) {
      return new cr(this, var1, var2, var3, var4, var5);
   }

   public final cx visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      return new cy(this, var1, var2, var3, var4, var5, this.G, this.H);
   }

   public final void visitEnd() {
   }

   public final byte[] a() {
      while(true) {
         int var1 = 24 + 2 * this.v;
         int var2 = 0;

         for(cr var3 = this.g; var3 != null; var3 = var3.a) {
            ++var2;
            var1 += var3.a();
         }

         int var4 = 0;

         for(cy var8 = this.i; var8 != null; var8 = var8.a) {
            ++var4;
            var1 += var8.a();
         }

         int var5 = 0;
         if (this.t != 0) {
            ++var5;
            var1 += 8;
            this.a("Signature");
         }

         if (this.x != 0) {
            ++var5;
            var1 += 8;
            this.a("SourceFile");
         }

         if (this.y != null) {
            ++var5;
            var1 += this.y.b + 4;
            this.a("SourceDebugExtension");
         }

         if (this.z != 0) {
            ++var5;
            var1 += 10;
            this.a("EnclosingMethod");
         }

         if ((this.r & 131072) != 0) {
            ++var5;
            var1 += 6;
            this.a("Deprecated");
         }

         if ((this.r & 4096) != 0 && (this.b & '\uffff') < 49) {
            ++var5;
            var1 += 6;
            this.a("Synthetic");
         }

         if (this.F != null) {
            ++var5;
            var1 += 8 + this.F.b;
            this.a("InnerClasses");
         }

         if (this.B != null) {
            ++var5;
            var1 += 8 + this.B.b();
            this.a("RuntimeVisibleAnnotations");
         }

         if (this.C != null) {
            ++var5;
            var1 += 8 + this.C.b();
            this.a("RuntimeInvisibleAnnotations");
         }

         if (this.D != null) {
            var5 += this.D.a();
            var1 += this.D.a(this, (byte[])null, 0, -1, -1);
         }

         var1 += this.l.b;
         ck var7;
         (var7 = new ck(var1)).c(-889275714).c(this.b);
         var7.b(this.c).a(this.l.a, 0, this.l.b);
         var7.b(this.r).b(this.s).b(this.u);
         var7.b(this.v);

         for(int var9 = 0; var9 < this.v; ++var9) {
            var7.b(this.w[var9]);
         }

         var7.b(var2);

         for(cr var10 = this.g; var10 != null; var10 = var10.a) {
            var10.a(var7);
         }

         var7.b(var4);

         for(cy var11 = this.i; var11 != null; var11 = var11.a) {
            var11.a(var7);
         }

         var7.b(var5);
         if (this.t != 0) {
            var7.b(this.a("Signature")).c(2).b(this.t);
         }

         if (this.x != 0) {
            var7.b(this.a("SourceFile")).c(2).b(this.x);
         }

         if (this.y != null) {
            int var12 = this.y.b - 2;
            var7.b(this.a("SourceDebugExtension")).c(var12);
            var7.a(this.y.a, 2, var12);
         }

         if (this.z != 0) {
            var7.b(this.a("EnclosingMethod")).c(4);
            var7.b(this.z).b(this.A);
         }

         if ((this.r & 131072) != 0) {
            var7.b(this.a("Deprecated")).c(0);
         }

         if ((this.r & 4096) != 0 && (this.b & '\uffff') < 49) {
            var7.b(this.a("Synthetic")).c(0);
         }

         if (this.F != null) {
            var7.b(this.a("InnerClasses"));
            var7.c(this.F.b + 2).b(this.E);
            var7.a(this.F.a, 0, this.F.b);
         }

         if (this.B != null) {
            var7.b(this.a("RuntimeVisibleAnnotations"));
            this.B.a(var7);
         }

         if (this.C != null) {
            var7.b(this.a("RuntimeInvisibleAnnotations"));
            this.C.a(var7);
         }

         if (this.D != null) {
            this.D.a(this, (byte[])null, 0, -1, -1, var7);
         }

         if (!this.k) {
            return var7.a;
         }

         co var13 = new co(2);
         (new cm(var7.a)).a(var13, 4);
         this = var13;
      }
   }

   final cu a(Object var1) {
      if (var1 instanceof Integer) {
         int var11 = (Integer)var1;
         return this.a(var11);
      } else if (var1 instanceof Byte) {
         int var10 = ((Byte)var1).intValue();
         return this.a(var10);
      } else if (var1 instanceof Character) {
         char var9 = (Character)var1;
         return this.a(var9);
      } else if (var1 instanceof Short) {
         int var8 = ((Short)var1).intValue();
         return this.a(var8);
      } else if (var1 instanceof Boolean) {
         int var7 = (Boolean)var1 ? 1 : 0;
         return this.a(var7);
      } else if (var1 instanceof Float) {
         float var6 = (Float)var1;
         return this.a(var6);
      } else if (var1 instanceof Long) {
         long var12 = (Long)var1;
         return this.a(var12);
      } else if (var1 instanceof Double) {
         double var3 = (Double)var1;
         return this.a(var3);
      } else if (var1 instanceof String) {
         return this.e((String)var1);
      } else if (var1 instanceof cA) {
         var1 = var1;
         return this.b(var1.a == 10 ? var1.a() : var1.b());
      } else {
         throw new IllegalArgumentException("value " + var1);
      }
   }

   public final int a(String var1) {
      this.o.a(1, var1, (String)null, (String)null);
      cu var2;
      if ((var2 = this.a(this.o)) == null) {
         this.l.a(1).a(var1);
         var2 = new cu(this.c++, this.o);
         this.b(var2);
      }

      return var2.a;
   }

   final cu b(String var1) {
      this.p.a(7, var1, (String)null, (String)null);
      cu var2;
      if ((var2 = this.a(this.p)) == null) {
         this.l.b(7, this.a(var1));
         var2 = new cu(this.c++, this.p);
         this.b(var2);
      }

      return var2;
   }

   public final int c(String var1) {
      return this.b(var1).a;
   }

   final cu a(int var1) {
      this.o.a(var1);
      cu var2;
      if ((var2 = this.a(this.o)) == null) {
         this.l.a(3).c(var1);
         var2 = new cu(this.c++, this.o);
         this.b(var2);
      }

      return var2;
   }

   final cu a(float var1) {
      this.o.a(var1);
      cu var2;
      if ((var2 = this.a(this.o)) == null) {
         this.l.a(4).c(this.o.c);
         var2 = new cu(this.c++, this.o);
         this.b(var2);
      }

      return var2;
   }

   final cu a(long var1) {
      this.o.a(var1);
      cu var3;
      if ((var3 = this.a(this.o)) == null) {
         this.l.a(5).a(var1);
         var3 = new cu(this.c, this.o);
         this.b(var3);
         this.c += 2;
      }

      return var3;
   }

   final cu a(double var1) {
      this.o.a(var1);
      cu var3;
      if ((var3 = this.a(this.o)) == null) {
         this.l.a(6).a(this.o.d);
         var3 = new cu(this.c, this.o);
         this.b(var3);
         this.c += 2;
      }

      return var3;
   }

   private cu e(String var1) {
      this.p.a(8, var1, (String)null, (String)null);
      cu var2;
      if ((var2 = this.a(this.p)) == null) {
         this.l.b(8, this.a(var1));
         var2 = new cu(this.c++, this.p);
         this.b(var2);
      }

      return var2;
   }

   public final int a(String var1, String var2) {
      this.p.a(12, var1, var2, (String)null);
      cu var3;
      if ((var3 = this.a(this.p)) == null) {
         this.a(12, this.a(var1), this.a(var2));
         var3 = new cu(this.c++, this.p);
         this.b(var3);
      }

      return var3.a;
   }

   final int d(String var1) {
      this.o.a(13, var1, (String)null, (String)null);
      cu var2;
      if ((var2 = this.a(this.o)) == null) {
         var2 = this.b();
      }

      return var2.a;
   }

   final int a(String var1, int var2) {
      this.o.b = 14;
      this.o.c = var2;
      this.o.e = var1;
      this.o.h = Integer.MAX_VALUE & 14 + var1.hashCode() + var2;
      cu var3;
      if ((var3 = this.a(this.o)) == null) {
         var3 = this.b();
      }

      return var3.a;
   }

   private cu b() {
      ++this.q;
      cu var1 = new cu(this.q, this.o);
      this.b(var1);
      if (this.e == null) {
         this.e = new cu[16];
      }

      if (this.q == this.e.length) {
         cu[] var2 = new cu[2 * this.e.length];
         System.arraycopy(this.e, 0, var2, 0, this.e.length);
         this.e = var2;
      }

      this.e[this.q] = var1;
      return var1;
   }

   final int a(int var1, int var2) {
      this.p.b = 15;
      this.p.d = (long)var1 | (long)var2 << 32;
      this.p.h = Integer.MAX_VALUE & var1 + 15 + var2;
      cu var3;
      if ((var3 = this.a(this.p)) == null) {
         String var4 = this.e[var1].e;
         String var5 = this.e[var2].e;
         this.p.c = this.d(b(var4, var5));
         var3 = new cu(0, this.p);
         this.b(var3);
      }

      return var3.c;
   }

   private static String b(String var0, String var1) {
      Class var2;
      Class var3;
      try {
         var2 = Class.forName(var0.replace('/', '.'));
         var3 = Class.forName(var1.replace('/', '.'));
      } catch (Exception var4) {
         throw new RuntimeException(var4.toString());
      }

      if (var2.isAssignableFrom(var3)) {
         return var0;
      } else if (var3.isAssignableFrom(var2)) {
         return var1;
      } else if (!var2.isInterface() && !var3.isInterface()) {
         while(!(var2 = var2.getSuperclass()).isAssignableFrom(var3)) {
         }

         return var2.getName().replace('.', '/');
      } else {
         return "java/lang/Object";
      }
   }

   cu a(cu var1) {
      cu var2;
      for(var2 = this.m[var1.h % this.m.length]; var2 != null && !var1.a(var2); var2 = var2.i) {
      }

      return var2;
   }

   void b(cu var1) {
      if (this.c > this.n) {
         int var2;
         int var3;
         cu[] var4 = new cu[var3 = ((var2 = this.m.length) << 1) + 1];
         --var2;

         while(var2 >= 0) {
            cu var7;
            for(cu var5 = this.m[var2]; var5 != null; var5 = var7) {
               int var6 = var5.h % var3;
               var7 = var5.i;
               var5.i = var4[var6];
               var4[var6] = var5;
            }

            --var2;
         }

         this.m = var4;
         this.n = (int)((double)var3 * (double)0.75F);
      }

      int var9 = var1.h % this.m.length;
      var1.i = this.m[var9];
      this.m[var9] = var1;
   }

   void a(int var1, int var2, int var3) {
      this.l.b(var1, var2).b(var3);
   }

   static {
      byte[] var0 = new byte[220];
      String var1 = "AAAAAAAAAAAAAAAABCKLLDDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAADDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAMAAAAAAAAAAAAAAAAAAAAIIIIIIIIIIIIIIIIDNOAAAAAAGGGGGGGHAFBFAAFFAAQPIIJJIIIIIIIIIIIIIIIIII";

      for(int var2 = 0; var2 < 220; ++var2) {
         var0[var2] = (byte)(var1.charAt(var2) - 65);
      }

      a = var0;
   }
}
