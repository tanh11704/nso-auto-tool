public final class ck {
   byte[] a;
   int b;

   public ck() {
      this.a = new byte[64];
   }

   public ck(int var1) {
      this.a = new byte[var1];
   }

   public final ck a(int var1) {
      int var2;
      if ((var2 = this.b) + 1 > this.a.length) {
         this.d(1);
      }

      this.a[var2++] = (byte)var1;
      this.b = var2;
      return this;
   }

   final ck a(int var1, int var2) {
      int var3;
      if ((var3 = this.b) + 2 > this.a.length) {
         this.d(2);
      }

      byte[] var4;
      (var4 = this.a)[var3++] = (byte)var1;
      var4[var3++] = (byte)var2;
      this.b = var3;
      return this;
   }

   public final ck b(int var1) {
      int var2;
      if ((var2 = this.b) + 2 > this.a.length) {
         this.d(2);
      }

      byte[] var3;
      (var3 = this.a)[var2++] = (byte)(var1 >>> 8);
      var3[var2++] = (byte)var1;
      this.b = var2;
      return this;
   }

   final ck b(int var1, int var2) {
      int var3;
      if ((var3 = this.b) + 3 > this.a.length) {
         this.d(3);
      }

      byte[] var4;
      (var4 = this.a)[var3++] = (byte)var1;
      var4[var3++] = (byte)(var2 >>> 8);
      var4[var3++] = (byte)var2;
      this.b = var3;
      return this;
   }

   public final ck c(int var1) {
      int var2;
      if ((var2 = this.b) + 4 > this.a.length) {
         this.d(4);
      }

      byte[] var3;
      (var3 = this.a)[var2++] = (byte)(var1 >>> 24);
      var3[var2++] = (byte)(var1 >>> 16);
      var3[var2++] = (byte)(var1 >>> 8);
      var3[var2++] = (byte)var1;
      this.b = var2;
      return this;
   }

   public final ck a(long var1) {
      int var3;
      if ((var3 = this.b) + 8 > this.a.length) {
         this.d(8);
      }

      byte[] var4 = this.a;
      int var5 = (int)(var1 >>> 32);
      var4[var3++] = (byte)(var5 >>> 24);
      var4[var3++] = (byte)(var5 >>> 16);
      var4[var3++] = (byte)(var5 >>> 8);
      var4[var3++] = (byte)var5;
      var5 = (int)var1;
      var4[var3++] = (byte)(var5 >>> 24);
      var4[var3++] = (byte)(var5 >>> 16);
      var4[var3++] = (byte)(var5 >>> 8);
      var4[var3++] = (byte)var5;
      this.b = var3;
      return this;
   }

   public final ck a(String var1) {
      int var2 = var1.length();
      if (this.b + 2 + var2 > this.a.length) {
         this.d(var2 + 2);
      }

      int var3 = this.b;
      byte[] var4;
      (var4 = this.a)[var3++] = (byte)(var2 >>> 8);
      var4[var3++] = (byte)var2;

      for(int var5 = 0; var5 < var2; ++var5) {
         char var6;
         if ((var6 = var1.charAt(var5)) <= 0 || var6 > 127) {
            int var7 = var5;

            for(int var8 = var5; var8 < var2; ++var8) {
               if ((var6 = var1.charAt(var8)) > 0 && var6 <= 127) {
                  ++var7;
               } else if (var6 > 2047) {
                  var7 += 3;
               } else {
                  var7 += 2;
               }
            }

            var4[this.b] = (byte)(var7 >>> 8);
            var4[this.b + 1] = (byte)var7;
            if (this.b + 2 + var7 > var4.length) {
               this.b = var3;
               this.d(var7 + 2);
               var4 = this.a;
            }

            for(int var16 = var5; var16 < var2; ++var16) {
               if ((var6 = var1.charAt(var16)) > 0 && var6 <= 127) {
                  var4[var3++] = (byte)var6;
               } else if (var6 > 2047) {
                  var4[var3++] = (byte)(224 | var6 >> 12 & 15);
                  var4[var3++] = (byte)(128 | var6 >> 6 & 63);
                  var4[var3++] = (byte)(128 | var6 & 63);
               } else {
                  var4[var3++] = (byte)(192 | var6 >> 6 & 31);
                  var4[var3++] = (byte)(128 | var6 & 63);
               }
            }
            break;
         }

         var4[var3++] = (byte)var6;
      }

      this.b = var3;
      return this;
   }

   public final ck a(byte[] var1, int var2, int var3) {
      if (this.b + var3 > this.a.length) {
         this.d(var3);
      }

      if (var1 != null) {
         System.arraycopy(var1, var2, this.a, this.b, var3);
      }

      this.b += var3;
      return this;
   }

   private void d(int var1) {
      int var2 = 2 * this.a.length;
      var1 = this.b + var1;
      byte[] var4 = new byte[var2 > var1 ? var2 : var1];
      System.arraycopy(this.a, 0, var4, 0, this.b);
      this.a = var4;
   }
}
