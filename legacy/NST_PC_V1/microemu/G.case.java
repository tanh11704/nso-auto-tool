import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;

public class G {
   public Hashtable a;
   public Vector b;
   public String c;
   public String d;
   private Hashtable e;
   private boolean f;
   private boolean g;
   private char h;
   private Reader i;
   private int j;

   public G() {
      this(new Hashtable(), false, true, true);
   }

   private G(boolean var1, boolean var2) {
      this(new Hashtable(), true, true, false);
   }

   private G(Hashtable var1, boolean var2, boolean var3, boolean var4) {
      this.g = var2;
      this.f = var4;
      this.c = null;
      this.d = "";
      this.a = new Hashtable();
      this.b = new Vector();
      this.e = var1;
      Enumeration var5 = this.e.keys();

      while(var5.hasMoreElements()) {
         Object var6 = var5.nextElement();
         Object var7;
         if ((var7 = this.e.get(var6)) instanceof String) {
            char[] var8 = ((String)var7).toCharArray();
            this.e.put(var6, var8);
         }
      }

      if (var3) {
         this.e.put("amp", new char[]{'&'});
         this.e.put("quot", new char[]{'"'});
         this.e.put("apos", new char[]{'\''});
         this.e.put("lt", new char[]{'<'});
         this.e.put("gt", new char[]{'>'});
      }

   }

   public final void a(G var1) {
      this.b.addElement(var1);
   }

   public final G a(String var1) {
      G var2;
      (var2 = new G(true, false)).c = var1;
      this.a(var2);
      return var2;
   }

   public final G a(String var1, String var2) {
      G var4;
      (var4 = this.a(var1)).d = var2;
      return var4;
   }

   public final void a(String var1, Object var2) {
      if (this.f) {
         var1 = var1.toUpperCase();
      }

      this.a.put(var1, var2.toString());
   }

   public final G b(String var1) {
      Enumeration var2 = this.b.elements();

      while(var2.hasMoreElements()) {
         G var3;
         if ((var3 = (G)var2.nextElement()).c.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public final G c(String var1) {
      G var2;
      if ((var2 = this.b(var1)) == null) {
         var2 = this.a(var1);
      }

      return var2;
   }

   public final int d(String var1) {
      int var2 = 0;
      Enumeration var3 = this.b.elements();

      while(var3.hasMoreElements()) {
         if (((G)var3.nextElement()).c.equals(var1)) {
            ++var2;
         }
      }

      return var2;
   }

   public final G b(String var1, String var2) {
      Enumeration var3 = this.b.elements();

      while(var3.hasMoreElements()) {
         G var4;
         G var10000 = var4 = (G)var3.nextElement();
         String var5 = "name";
         var5 = var10000.d(var5, (String)null);
         if (var4.c.equals(var1) && (var2 == var5 || var2.equals(var5))) {
            return var4;
         }
      }

      return null;
   }

   public final G a(String var1, Map var2) {
      Enumeration var3 = this.b.elements();

      label31:
      while(var3.hasMoreElements()) {
         G var4;
         if ((var4 = (G)var3.nextElement()).c.equals(var1)) {
            for(Map.Entry var6 : var2.entrySet()) {
               String var8 = (String)var6.getKey();
               String var7 = var4.d(var8, (String)null);
               if (var6.getValue() == null) {
                  if (var7 != null) {
                     continue label31;
                  }
               } else if (!var6.getValue().equals(var7)) {
                  continue label31;
               }
            }

            return var4;
         }
      }

      return null;
   }

   public final int a(String var1, int var2) {
      G var4;
      if ((var4 = this.b(var1)) == null) {
         return var2;
      } else {
         try {
            return Integer.parseInt(var4.d);
         } catch (NumberFormatException var3) {
            return var2;
         }
      }
   }

   public final String c(String var1, String var2) {
      G var3;
      if ((var3 = this.b(var1)) == null) {
         return var2;
      } else {
         String var4;
         return (var4 = var3.d) != null && var4.length() != 0 ? var4 : var2;
      }
   }

   public final Object b(String var1, Object var2) {
      if (this.f) {
         var1 = var1.toUpperCase();
      }

      Object var3;
      if ((var3 = this.a.get(var1)) == null) {
         var3 = var2;
      }

      return var3;
   }

   public final Map a(String[] var1) {
      HashMap var2 = new HashMap();

      for(int var3 = 0; var3 < var1.length; ++var3) {
         String var5;
         var2.put(var5 = var1[var3], this.d(var5, (String)null));
      }

      return var2;
   }

   public final String d(String var1, String var2) {
      return (String)this.b(var1, (Object)var2);
   }

   public final int b(String var1, int var2) {
      if (this.f) {
         var1 = var1.toUpperCase();
      }

      String var3;
      if ((var3 = (String)this.a.get(var1)) == null) {
         return var2;
      } else {
         try {
            return Integer.parseInt(var3);
         } catch (NumberFormatException var4) {
            throw this.e(var1, var3);
         }
      }
   }

   public final boolean a(String var1, boolean var2) {
      boolean var5 = var2;
      String var4 = "false";
      String var3 = "true";
      String var7 = var1;
      if (this.f) {
         var7 = var1.toUpperCase();
      }

      Object var6;
      if ((var6 = this.a.get(var7)) == null) {
         return var5;
      } else if (var6.equals(var3)) {
         return true;
      } else if (var6.equals(var4)) {
         return false;
      } else {
         throw this.e(var7, (String)var6);
      }
   }

   public final void a(Reader var1, int var2) {
      this.h = 0;
      this.i = var1;
      this.j = 1;

      while(this.b() == '<') {
         char var3;
         if ((var3 = this.d()) != '!' && var3 != '?') {
            this.h = var3;
            this.c(this);
            return;
         }

         this.a(0);
      }

      throw this.g("<");
   }

   public final void b(G var1) {
      this.b.removeElement(var1);
   }

   public final void e(String var1) {
      if (this.f) {
         var1 = var1.toUpperCase();
      }

      this.a.remove(var1);
   }

   private G a() {
      return new G(this.e, this.g, false, this.f);
   }

   public String toString() {
      try {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         OutputStreamWriter var2 = new OutputStreamWriter(var1);
         this.a((Writer)var2);
         var2.flush();
         return new String(var1.toByteArray());
      } catch (IOException var3) {
         return super.toString();
      }
   }

   public final void a(Writer var1) {
      this.b((Writer)var1, 0);
   }

   private static void a(Writer var0, int var1) {
      for(int var2 = 0; var2 < var1; ++var2) {
         var0.write(9);
      }

   }

   private void b(Writer var1, int var2) {
      if (this.c == null) {
         a(var1, this.d);
      } else {
         a(var1, var2);
         var1.write(60);
         var1.write(this.c);
         if (!this.a.isEmpty()) {
            Enumeration var3 = this.a.keys();

            while(var3.hasMoreElements()) {
               var1.write(32);
               String var4 = (String)var3.nextElement();
               String var5 = (String)this.a.get(var4);
               var1.write(var4);
               var1.write(61);
               var1.write(34);
               a(var1, var5);
               var1.write(34);
            }
         }

         if (this.d != null && this.d.length() > 0) {
            var1.write(62);
            a(var1, this.d);
            var1.write(60);
            var1.write(47);
            var1.write(this.c);
            var1.write(62);
            var1.write(10);
         } else if (this.b.isEmpty()) {
            var1.write(47);
            var1.write(62);
            var1.write(10);
         } else {
            var1.write(62);
            var1.write(10);
            Enumeration var6 = this.b.elements();

            while(var6.hasMoreElements()) {
               ((G)var6.nextElement()).b(var1, var2 + 1);
            }

            a(var1, var2);
            var1.write(60);
            var1.write(47);
            var1.write(this.c);
            var1.write(62);
            var1.write(10);
         }
      }
   }

   private static void a(Writer var0, String var1) {
      for(int var2 = 0; var2 < var1.length(); ++var2) {
         char var3;
         switch (var3 = var1.charAt(var2)) {
            case '"':
               var0.write(38);
               var0.write(113);
               var0.write(117);
               var0.write(111);
               var0.write(116);
               var0.write(59);
               break;
            case '&':
               var0.write(38);
               var0.write(97);
               var0.write(109);
               var0.write(112);
               var0.write(59);
               break;
            case '\'':
               var0.write(38);
               var0.write(97);
               var0.write(112);
               var0.write(111);
               var0.write(115);
               var0.write(59);
               break;
            case '<':
               var0.write(38);
               var0.write(108);
               var0.write(116);
               var0.write(59);
               break;
            case '>':
               var0.write(38);
               var0.write(103);
               var0.write(116);
               var0.write(59);
               break;
            default:
               if (var3 >= ' ' && var3 <= '~') {
                  var0.write(var3);
               } else {
                  var0.write(38);
                  var0.write(35);
                  var0.write(120);
                  var0.write(Integer.toString(var3, 16));
                  var0.write(59);
               }
         }
      }

   }

   private void a(StringBuffer var1) {
      char var2;
      while((var2 = this.d()) >= 'A' && var2 <= 'Z' || var2 >= 'a' && var2 <= 'z' || var2 >= '0' && var2 <= '9' || var2 == '_' || var2 == '.' || var2 == ':' || var2 == '-' || var2 > '~') {
         var1.append(var2);
      }

      this.h = var2;
   }

   private char b() {
      while(true) {
         char var1;
         switch (var1 = this.d()) {
            case '\t':
            case '\n':
            case '\r':
            case ' ':
               break;
            default:
               return var1;
         }
      }
   }

   private char b(StringBuffer var1) {
      while(true) {
         char var2;
         switch (var2 = this.d()) {
            case '\t':
            case '\n':
            case ' ':
               var1.append(var2);
            case '\r':
               break;
            default:
               return var2;
         }
      }
   }

   private void c(StringBuffer var1) {
      char var2;
      if ((var2 = this.d()) != '\'' && var2 != '"') {
         throw this.g("' or \"");
      } else {
         char var3;
         while((var3 = this.d()) != var2) {
            if (var3 == '&') {
               this.f(var1);
            } else {
               var1.append(var3);
            }
         }

      }
   }

   private void d(StringBuffer var1) {
      while(true) {
         char var2;
         if ((var2 = this.d()) == '<') {
            if ((var2 = this.d()) != '!') {
               this.h = var2;
               return;
            }

            this.e(var1);
         } else if (var2 == '&') {
            this.f(var1);
         } else {
            var1.append(var2);
         }
      }
   }

   private boolean e(StringBuffer var1) {
      char var2;
      if ((var2 = this.d()) != '[') {
         this.h = var2;
         this.a(0);
         return false;
      } else if (!this.f("CDATA[")) {
         this.a(1);
         return false;
      } else {
         label56:
         while(true) {
            int var3 = 0;

            while(var3 < 3) {
               switch (var2 = this.d()) {
                  case '>':
                     if (var3 >= 2) {
                        var3 = 3;
                        break;
                     }

                     for(int var4 = 0; var4 < var3; ++var4) {
                        var1.append(']');
                     }

                     var3 = 0;
                     var1.append('>');
                     break;
                  case ']':
                     if (var3 >= 2) {
                        var1.append(']');
                        var1.append(']');
                        continue label56;
                     }

                     ++var3;
                     break;
                  default:
                     for(int var6 = 0; var6 < var3; ++var6) {
                        var1.append(']');
                     }

                     var1.append(var2);
                     continue label56;
               }
            }

            return true;
         }
      }
   }

   private void c() {
      int var1 = 2;

      while(var1 > 0) {
         if (this.d() == '-') {
            --var1;
         } else {
            var1 = 2;
         }
      }

      if (this.d() != '>') {
         throw this.g(">");
      }
   }

   private void a(int var1) {
      int var2 = 1;
      char var3 = 0;
      if (var1 == 0) {
         char var4;
         if ((var4 = this.d()) == '[') {
            ++var1;
         } else if (var4 == '-') {
            if ((var4 = this.d()) == '[') {
               ++var1;
            } else if (var4 == ']') {
               --var1;
            } else if (var4 == '-') {
               this.c();
               return;
            }
         }
      }

      while(var2 > 0) {
         char var6 = this.d();
         if (var3 == 0) {
            if (var6 != '"' && var6 != '\'') {
               if (var1 <= 0) {
                  if (var6 == '<') {
                     ++var2;
                  } else if (var6 == '>') {
                     --var2;
                  }
               }
            } else {
               var3 = var6;
            }

            if (var6 == '[') {
               ++var1;
            } else if (var6 == ']') {
               --var1;
            }
         } else if (var6 == var3) {
            var3 = 0;
         }
      }

   }

   private boolean f(String var1) {
      int var2 = var1.length();

      for(int var3 = 0; var3 < var2; ++var3) {
         if (this.d() != var1.charAt(var3)) {
            return false;
         }
      }

      return true;
   }

   private char d() {
      if (this.h != 0) {
         char var2 = this.h;
         this.h = 0;
         return var2;
      } else {
         int var1;
         if ((var1 = this.i.read()) < 0) {
            throw this.e();
         } else if (var1 == 10) {
            ++this.j;
            return '\n';
         } else {
            return (char)var1;
         }
      }
   }

   private void c(G var1) {
      StringBuffer var2 = new StringBuffer();
      this.a(var2);
      String var3 = var2.toString();
      var1.c = var3;

      char var4;
      for(var4 = this.b(); var4 != '>' && var4 != '/'; var4 = this.b()) {
         var2.setLength(0);
         this.h = var4;
         this.a(var2);
         String var5 = var2.toString();
         if (this.b() != '=') {
            throw this.g("=");
         }

         char var7 = this.b();
         this.h = var7;
         var2.setLength(0);
         this.c(var2);
         var1.a((String)var5, (Object)var2);
      }

      if (var4 == '/') {
         if (this.d() != '>') {
            throw this.g(">");
         }
      } else {
         var2.setLength(0);
         if ((var4 = this.b(var2)) != '<') {
            this.h = var4;
            this.d(var2);
         } else {
            while(true) {
               if ((var4 = this.d()) != '!') {
                  var2.setLength(0);
                  break;
               }

               if (this.e(var2)) {
                  this.d(var2);
                  break;
               }

               if ((var4 = this.b(var2)) != '<') {
                  this.h = var4;
                  this.d(var2);
                  break;
               }
            }
         }

         if (var2.length() != 0) {
            if (this.g) {
               String var10 = var2.toString().trim();
               var1.d = var10;
            } else {
               String var11 = var2.toString();
               var1.d = var11;
            }
         } else {
            while(var4 != '/') {
               if (var4 == '!') {
                  if (this.d() != '-') {
                     throw this.g("Comment or Element");
                  }

                  if (this.d() != '-') {
                     throw this.g("Comment or Element");
                  }

                  this.c();
               } else {
                  this.h = var4;
                  G var9 = this.a();
                  this.c(var9);
                  var1.a(var9);
               }

               if (this.b() != '<') {
                  throw this.g("<");
               }

               var4 = this.d();
            }

            this.h = var4;
         }

         if (this.d() != '/') {
            throw this.g("/");
         } else {
            char var12 = this.b();
            this.h = var12;
            if (!this.f(var3)) {
               throw this.g(var3);
            } else if (this.b() != '>') {
               throw this.g(">");
            }
         }
      }
   }

   private void f(StringBuffer var1) {
      StringBuffer var3 = new StringBuffer();

      char var2;
      while((var2 = this.d()) != ';') {
         var3.append(var2);
      }

      String var7;
      if ((var7 = var3.toString()).charAt(0) == '#') {
         try {
            if (var7.charAt(1) == 'x') {
               var2 = (char)Integer.parseInt(var7.substring(2), 16);
            } else {
               var2 = (char)Integer.parseInt(var7.substring(1), 10);
            }
         } catch (NumberFormatException var4) {
            throw this.h(var7);
         }

         var1.append(var2);
      } else {
         char[] var5;
         if ((var5 = (char[])this.e.get(var7)) == null) {
            throw this.h(var7);
         } else {
            var1.append(var5);
         }
      }
   }

   private H e(String var1, String var2) {
      var1 = "Attribute \"" + var1 + "\" does not contain a valid value (\"" + var2 + "\")";
      return new H(this.c, this.j, var1);
   }

   private H e() {
      String var1 = "Unexpected end of data reached";
      return new H(this.c, this.j, var1);
   }

   private H g(String var1) {
      var1 = "Expected: " + var1;
      return new H(this.c, this.j, var1);
   }

   private H h(String var1) {
      var1 = "Unknown or invalid entity: &" + var1 + ";";
      return new H(this.c, this.j, var1);
   }
}
