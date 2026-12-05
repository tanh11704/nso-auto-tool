package org.microemu;

import java.io.InputStream;
import org.microemu.app.launcher.Launcher;

public interface MicroEmulator {
   RecordStoreManager getRecordStoreManager();

   Launcher getLauncher();

   String getAppProperty(String var1);

   InputStream getResourceAsStream(String var1);

   void notifyDestroyed(MIDletContext var1);

   void destroyMIDletContext(MIDletContext var1);

   int checkPermission(String var1);

   boolean platformRequest(String var1);
}
