package org.microemu;

import javax.microedition.rms.RecordStore;
import org.microemu.util.ExtendedRecordListener;
import org.microemu.util.RecordStoreImpl;

public interface RecordStoreManager {
   String getName();

   void deleteRecordStore(String var1);

   RecordStore openRecordStore(String var1, boolean var2);

   String[] listRecordStores();

   void saveChanges(RecordStoreImpl var1);

   int getSizeAvailable(RecordStoreImpl var1);

   void init(MicroEmulator var1);

   void deleteStores();

   void setRecordListener(ExtendedRecordListener var1);

   void fireRecordStoreListener(int var1, String var2);
}
