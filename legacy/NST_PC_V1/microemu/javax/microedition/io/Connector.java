package javax.microedition.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import org.microemu.microedition.ImplFactory;

public class Connector {
   public static final int READ = 1;
   public static final int WRITE = 2;
   public static final int READ_WRITE = 3;

   private Connector() {
   }

   public static Connection open(String var0) {
      return ImplFactory.getCGFImplementation(var0).open(var0);
   }

   public static Connection open(String var0, int var1) {
      return ImplFactory.getCGFImplementation(var0).open(var0, var1);
   }

   public static Connection open(String var0, int var1, boolean var2) {
      return ImplFactory.getCGFImplementation(var0).open(var0, var1, var2);
   }

   public static DataInputStream openDataInputStream(String var0) {
      return ImplFactory.getCGFImplementation(var0).openDataInputStream(var0);
   }

   public static DataOutputStream openDataOutputStream(String var0) {
      return ImplFactory.getCGFImplementation(var0).openDataOutputStream(var0);
   }

   public static InputStream openInputStream(String var0) {
      return ImplFactory.getCGFImplementation(var0).openInputStream(var0);
   }

   public static OutputStream openOutputStream(String var0) {
      return ImplFactory.getCGFImplementation(var0).openOutputStream(var0);
   }
}
