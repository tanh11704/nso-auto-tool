import java.io.IOException;
import java.util.Iterator;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.app.Common;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.ui.Message;
import org.microemu.app.util.MIDletThread;
import org.microemu.log.Logger;
import org.microemu.util.JadMidletEntry;

public final class I extends Thread {
   // $FF: synthetic field
   private Common a;
   // $FF: synthetic field
   private String b;
   // $FF: synthetic field
   private boolean c;
   // $FF: synthetic field
   private Common d;

   public I(Common var1, String var2, Common var3, String var4, boolean var5) {
      this.d = var1;
      this.a = var3;
      this.b = var4;
      this.c = var5;
      super(var2);
   }

   public final void run() {
      boolean var1 = true;

      while(true) {
         this.a.jad.clear();
         Logger.debug("AutoTests open jad", this.b);

         try {
            this.a.jad = Common.a(this.b);
         } catch (IOException var9) {
            if (var1) {
               Logger.debug((Throwable)var9);
            } else {
               Logger.debug("AutoTests no more tests");
            }
            break;
         }

         var1 = false;
         Iterator var2;
         if (!(var2 = this.a.jad.getMidletEntries().iterator()).hasNext()) {
            Message.error("MIDlet Suite has no entries");
            break;
         }

         String var11 = ((JadMidletEntry)var2.next()).getClassName();
         boolean var3 = true;

         while(true) {
            MIDletClassLoader var4 = Common.a(this.d, true);
            String var5;
            if ((var5 = this.d.saveJar2TmpFile(this.b, var3)) == null) {
               Logger.debug("AutoTests no new jar");
               break;
            }

            var3 = false;

            try {
               this.d.loadJar(this.b, var5, var4);
               var12 = var4.loadClass(var11);
            } catch (ClassNotFoundException var8) {
               Logger.debug((Throwable)var8);
               break;
            }

            Logger.debug("AutoTests start class", var11);
            MIDletContext var13 = Common.a(this.d, var12, MIDletBridge.getMIDletAccess());
            if (MIDletBridge.getMIDletContext() == var13) {
               synchronized(Common.a(this.d)) {
                  try {
                     Common.a(this.d).wait();
                  } catch (InterruptedException var6) {
                     return;
                  }
               }
            }

            while(MIDletThread.hasRunningThreads(var13)) {
               try {
                  Thread.sleep(100L);
               } catch (InterruptedException var10) {
                  break;
               }
            }

            Logger.debug("AutoTests ends");
         }
      }

      if (this.c) {
         System.exit(0);
      }

   }
}
