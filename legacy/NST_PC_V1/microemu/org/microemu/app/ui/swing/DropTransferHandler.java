package org.microemu.app.ui.swing;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.StringTokenizer;
import javax.swing.JComponent;
import javax.swing.TransferHandler;
import org.microemu.app.Common;
import org.microemu.app.ui.Message;
import org.microemu.app.util.IOUtils;
import org.microemu.log.Logger;

public class DropTransferHandler extends TransferHandler {
   private static DataFlavor a = new DataFlavor("text/uri-list;class=java.lang.String", (String)null);
   private static boolean b = false;
   private static Class c;

   public int getSourceActions(JComponent var1) {
      return 1;
   }

   public boolean canImport(JComponent var1, DataFlavor[] var2) {
      for(int var4 = 0; var4 < var2.length; ++var4) {
         Class var3;
         if ((var3 = var2[var4].getRepresentationClass()) != null && (c == null ? (c = b("java.net.URL")) : c).isAssignableFrom(var3)) {
            return true;
         }

         if (DataFlavor.javaFileListFlavor.equals(var2[var4])) {
            return true;
         }

         if (DataFlavor.stringFlavor.equals(var2[var4])) {
            return true;
         }

         if (a.equals(var2[var4])) {
            return true;
         }
      }

      return false;
   }

   public boolean importData(JComponent var1, Transferable var2) {
      DataFlavor[] var13 = var2.getTransferDataFlavors();

      for(int var3 = 0; var3 < var13.length; ++var3) {
         if (DataFlavor.javaFileListFlavor.equals(var13[var3])) {
            Logger.debug("importing", (Object)var13[var3]);

            try {
               List var20;
               if ((var20 = (List)var2.getTransferData(DataFlavor.javaFileListFlavor)).get(0) instanceof File) {
                  File var16;
                  if (Common.isMIDletUrlExtension((var16 = (File)var20.get(0)).getName())) {
                     Common.openMIDletUrlSafe(IOUtils.getCanonicalFileURL(var16));
                  } else {
                     Message.warn("Unable to open " + var16.getAbsolutePath() + ", Only JAD files are acepted");
                  }
               } else {
                  Logger.debug("Unknown object in list ", var20.get(0));
               }
            } catch (UnsupportedFlavorException var5) {
               Logger.debug((Throwable)var5);
            } catch (IOException var6) {
               Logger.debug((Throwable)var6);
            }

            return true;
         }

         if (DataFlavor.stringFlavor.equals(var13[var3])) {
            Object var4;
            try {
               var4 = var2.getTransferData(DataFlavor.stringFlavor);
            } catch (UnsupportedFlavorException var11) {
               continue;
            } catch (IOException var12) {
               continue;
            }

            if (var4 instanceof String) {
               Logger.debug("importing", (Object)var13[var3]);
               String var15;
               if (Common.isMIDletUrlExtension(var15 = a((String)var4))) {
                  Common.openMIDletUrlSafe(var15);
               } else {
                  Message.warn("Unable to open " + var15 + ", Only JAD files are acepted");
               }

               return true;
            }
         }

         if (a.equals(var13[var3])) {
            Object var19;
            try {
               var19 = var2.getTransferData(a);
            } catch (UnsupportedFlavorException var9) {
               continue;
            } catch (IOException var10) {
               continue;
            }

            if (var19 instanceof String) {
               Logger.debug("importing", (Object)var13[var3]);
               String var14;
               if (Common.isMIDletUrlExtension(var14 = a((String)var19))) {
                  Common.openMIDletUrlSafe(var14);
               } else {
                  Message.warn("Unable to open " + var14 + ", Only JAD files are acepted");
               }

               return true;
            }
         }
      }

      for(int var18 = 0; var18 < var13.length; ++var18) {
         Class var21;
         if ((var21 = var13[var18].getRepresentationClass()) != null && (c == null ? (c = b("java.net.URL")) : c).isAssignableFrom(var21)) {
            Logger.debug("importing", (Object)var13[var18]);

            try {
               String var17;
               if (Common.isMIDletUrlExtension(var17 = ((URL)var2.getTransferData(var13[var18])).toExternalForm())) {
                  Common.openMIDletUrlSafe(var17);
               } else {
                  Message.warn("Unable to open " + var17 + ", Only JAD url are acepted");
               }
            } catch (UnsupportedFlavorException var7) {
               Logger.debug((Throwable)var7);
            } catch (IOException var8) {
               Logger.debug((Throwable)var8);
            }

            return true;
         }
      }

      return false;
   }

   private static String a(String var0) {
      if (var0 == null) {
         return null;
      } else {
         StringTokenizer var1;
         return (var1 = new StringTokenizer(var0.trim(), "\n\r")).hasMoreTokens() ? var1.nextToken() : var0;
      }
   }

   private static Class b(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
