public class cv {
   int a;
   int b;
   int c;
   private int j;
   private int[] k;
   int d;
   int e;
   cs f;
   cv g;
   cp h;
   cv i;

   final void a(ck var1, int var2, boolean var3) {
      if ((this.a & 2) == 0) {
         if (var3) {
            this.a(-1 - var2, var1.b);
            var1.c(-1);
         } else {
            this.a(var2, var1.b);
            var1.b(-1);
         }
      } else if (var3) {
         var1.c(this.c - var2);
      } else {
         var1.b(this.c - var2);
      }
   }

   private void a(int var1, int var2) {
      if (this.k == null) {
         this.k = new int[6];
      }

      if (this.j >= this.k.length) {
         int[] var3 = new int[this.k.length + 6];
         System.arraycopy(this.k, 0, var3, 0, this.k.length);
         this.k = var3;
      }

      this.k[this.j++] = var1;
      this.k[this.j++] = var2;
   }

   final boolean a(int var1, byte[] var2) {
      int var3 = 0;
      this.a |= 2;
      this.c = var1;
      int var4 = 0;

      while(var4 < this.j) {
         int var5 = this.k[var4++];
         int var6 = this.k[var4++];
         if (var5 >= 0) {
            if ((var5 = var1 - var5) < -32768 || var5 > 32767) {
               if ((var3 = var2[var6 - 1] & 255) <= 168) {
                  var2[var6 - 1] = (byte)(var3 + 49);
               } else {
                  var2[var6 - 1] = (byte)(var3 + 20);
               }

               var3 = 1;
            }

            var2[var6++] = (byte)(var5 >>> 8);
            var2[var6] = (byte)var5;
         } else {
            var5 = var1 + var5 + 1;
            var2[var6++] = (byte)(var5 >>> 24);
            var2[var6++] = (byte)(var5 >>> 16);
            var2[var6++] = (byte)(var5 >>> 8);
            var2[var6] = (byte)var5;
         }
      }

      return (boolean)var3;
   }

   final cv a() {
      return this.f == null ? this : this.f.b;
   }

   final void a(cv var1, long var2, int var4) {
      if (var1 != null) {
         if ((this.a & 1024) != 0) {
            return;
         }

         this.a |= 1024;
         if ((this.a & 256) != 0) {
            cv var7 = var1;
            cv var5 = this;
            int var8 = 0;

            boolean var10000;
            while(true) {
               if (var8 >= var5.k.length) {
                  var10000 = false;
                  break;
               }

               if ((var5.k[var8] & var7.k[var8]) != 0) {
                  var10000 = true;
                  break;
               }

               ++var8;
            }

            if (!var10000) {
               cp var9;
               (var9 = new cp()).a = this.d;
               var9.b = var1.h.b;
               var9.c = this.h;
               this.h = var9;
            }
         }
      } else {
         if ((this.a & 1024) != 0 ? (this.k[(int)(var2 >>> 32)] & (int)var2) != 0 : false) {
            return;
         }

         if ((this.a & 1024) == 0) {
            this.a |= 1024;
            this.k = new int[(var4 - 1) / 32 + 1];
         }

         int[] var11 = this.k;
         var11[(int)(var2 >>> 32)] |= (int)var2;
      }

      for(cp var10 = this.h; var10 != null; var10 = var10.c) {
         if ((this.a & 128) == 0 || var10 != this.h.c) {
            var10.b.a(var1, var2, var4);
         }
      }

   }

   public String toString() {
      return "L" + System.identityHashCode(this);
   }
}
