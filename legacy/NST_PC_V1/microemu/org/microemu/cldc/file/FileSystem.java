package org.microemu.cldc.file;

import java.util.Map;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.log.Logger;
import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.ImplementationInitialization;

public class FileSystem implements ImplementationInitialization {
   public static final String detectionProperty = "microedition.io.file.FileConnection.version";
   public static final String fsRootConfigProperty = "fsRoot";
   public static final String fsSingleConfigProperty = "fsSingle";
   private FileSystemConnectorImpl a;
   private static Class b;
   private static Class c;

   public void registerImplementation(Map var1) {
      String var2 = (String)var1.get("fsRoot");
      String var3 = (String)var1.get("fsSingle");
      this.a = new FileSystemConnectorImpl(var2);
      ImplFactory.registerGCF("file", this.a);
      ImplFactory.register(b == null ? (b = a("org.microemu.cldc.file.FileSystemRegistryDelegate")) : b, (Object)(new FileSystemRegistryImpl(var2, var3)));
      MIDletSystemProperties.setProperty("microedition.io.file.FileConnection.version", "1.0");
   }

   protected static void unregisterImplementation(FileSystemConnectorImpl var0) {
      MIDletSystemProperties.clearProperty("microedition.io.file.FileConnection.version");
      ImplFactory.unregistedGCF("file", var0);
      ImplFactory.unregister(b == null ? (b = a("org.microemu.cldc.file.FileSystemRegistryDelegate")) : b, c == null ? (c = a("org.microemu.cldc.file.FileSystemRegistryImpl")) : c);
   }

   public void notifyMIDletStart() {
   }

   public void notifyMIDletDestroyed() {
      FileSystemConnectorImpl var1;
      if ((var1 = this.a).a.size() > 0) {
         Logger.warn("Still has " + var1.a.size() + " open file connections");
      }

   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
