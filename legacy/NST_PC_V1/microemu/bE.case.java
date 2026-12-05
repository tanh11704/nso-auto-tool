import org.microemu.cldc.file.FileSystemFileConnection;

public final class bE extends bL {
   private final FileSystemFileConnection a;

   public bE(FileSystemFileConnection var1) {
      super(var1, (byte)0);
      this.a = var1;
   }

   public final boolean a() {
      return FileSystemFileConnection.d(this.a).canWrite();
   }
}
