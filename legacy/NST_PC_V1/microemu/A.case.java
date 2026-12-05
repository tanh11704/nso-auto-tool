import java.io.OutputStream;

public class A {
   private int a;
   private int b;
   private byte[] c;
   private int d;
   private int e;
   private int f;
   private int g;
   private int h = 12;
   private int i;
   private int j = 4096;
   private int[] k = new int[5003];
   private int[] l = new int[5003];
   private int m = 5003;
   private int n = 0;
   private boolean o = false;
   private int p;
   private int q;
   private int r;
   private int s = 0;
   private int t = 0;
   private int[] u = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535};
   private int v;
   private byte[] w = new byte[256];

   public A(int var1, int var2, byte[] var3, int var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = Math.max(2, var4);
   }

   void a(byte var1, OutputStream var2) {
      this.w[this.v++] = var1;
      if (this.v >= 254) {
         this.c(var2);
      }

   }

   void a(OutputStream var1) {
      this.a(this.m);
      this.n = this.q + 2;
      this.o = true;
      this.b(this.q, var1);
   }

   void a(int var1) {
      for(int var2 = 0; var2 < var1; ++var2) {
         this.k[var2] = -1;
      }

   }

   void a(int var1, OutputStream var2) {
      this.p = var1;
      this.o = false;
      this.g = this.p;
      int var3 = this.g;
      this.i = (1 << var3) - 1;
      this.q = 1 << var1 - 1;
      this.r = this.q + 1;
      this.n = this.q + 2;
      this.v = 0;
      int var5 = this.a();
      int var8 = 0;

      for(int var9 = this.m; var9 < 65536; var9 <<= 1) {
         ++var8;
      }

      var8 = 8 - var8;
      int var7 = this.m;
      this.a(var7);
      this.b(this.q, var2);

      int var4;
      label42:
      while((var4 = this.a()) != -1) {
         var1 = (var4 << this.h) + var5;
         var3 = var4 << var8 ^ var5;
         if (this.k[var3] == var1) {
            var5 = this.l[var3];
         } else {
            if (this.k[var3] >= 0) {
               int var6 = var7 - var3;
               if (var3 == 0) {
                  var6 = 1;
               }

               do {
                  if ((var3 -= var6) < 0) {
                     var3 += var7;
                  }

                  if (this.k[var3] == var1) {
                     var5 = this.l[var3];
                     continue label42;
                  }
               } while(this.k[var3] >= 0);
            }

            this.b(var5, var2);
            var5 = var4;
            if (this.n < this.j) {
               this.l[var3] = this.n++;
               this.k[var3] = var1;
            } else {
               this.a(var2);
            }
         }
      }

      this.b(var5, var2);
      this.b(this.r, var2);
   }

   public void b(OutputStream var1) {
      var1.write(this.d);
      this.e = this.a * this.b;
      this.f = 0;
      this.a(this.d + 1, var1);
      var1.write(0);
   }

   void c(OutputStream var1) {
      if (this.v > 0) {
         var1.write(this.v);
         var1.write(this.w, 0, this.v);
         this.v = 0;
      }

   }

   private int a() {
      if (this.e == 0) {
         return -1;
      } else {
         --this.e;
         return this.c[this.f++] & 255;
      }
   }

   void b(int var1, OutputStream var2) {
      this.s &= this.u[this.t];
      if (this.t > 0) {
         this.s |= var1 << this.t;
      } else {
         this.s = var1;
      }

      for(this.t += this.g; this.t >= 8; this.t -= 8) {
         this.a((byte)this.s, var2);
         this.s >>= 8;
      }

      if (this.n > this.i || this.o) {
         if (this.o) {
            int var3 = this.g = this.p;
            this.i = (1 << var3) - 1;
            this.o = false;
         } else {
            ++this.g;
            if (this.g == this.h) {
               this.i = this.j;
            } else {
               int var4 = this.g;
               this.i = (1 << var4) - 1;
            }
         }
      }

      if (var1 == this.r) {
         while(this.t > 0) {
            this.a((byte)this.s, var2);
            this.s >>= 8;
            this.t -= 8;
         }

         this.c(var2);
      }

   }
}
