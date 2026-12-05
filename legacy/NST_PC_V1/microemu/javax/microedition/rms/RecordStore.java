package javax.microedition.rms;

import org.microemu.MIDletBridge;

public class RecordStore {
   public static final int AUTHMODE_PRIVATE = 0;
   public static final int AUTHMODE_ANY = 1;

   public static void deleteRecordStore(String var0) {
      MIDletBridge.getRecordStoreManager().deleteRecordStore(var0);
   }

   public static String[] listRecordStores() {
      return MIDletBridge.getRecordStoreManager().listRecordStores();
   }

   public static RecordStore openRecordStore(String var0, boolean var1) {
      return MIDletBridge.getRecordStoreManager().openRecordStore(var0, var1);
   }

   public static RecordStore openRecordStore(String var0, boolean var1, int var2, boolean var3) {
      return openRecordStore(var0, var1);
   }

   public static RecordStore openRecordStore(String var0, String var1, String var2) {
      return openRecordStore(var0, false);
   }

   public void closeRecordStore() {
   }

   public String getName() {
      return null;
   }

   public int getVersion() {
      return -1;
   }

   public int getNumRecords() {
      return -1;
   }

   public int getSize() {
      return -1;
   }

   public int getSizeAvailable() {
      return -1;
   }

   public long getLastModified() {
      return -1L;
   }

   public void addRecordListener(RecordListener var1) {
   }

   public void removeRecordListener(RecordListener var1) {
   }

   public int getNextRecordID() {
      return -1;
   }

   public int addRecord(byte[] var1, int var2, int var3) {
      return -1;
   }

   public void deleteRecord(int var1) {
   }

   public int getRecordSize(int var1) {
      return -1;
   }

   public int getRecord(int var1, byte[] var2, int var3) {
      return -1;
   }

   public byte[] getRecord(int var1) {
      return null;
   }

   public void setMode(int var1, boolean var2) {
   }

   public void setRecord(int var1, byte[] var2, int var3, int var4) {
   }

   public RecordEnumeration enumerateRecords(RecordFilter var1, RecordComparator var2, boolean var3) {
      return null;
   }
}
