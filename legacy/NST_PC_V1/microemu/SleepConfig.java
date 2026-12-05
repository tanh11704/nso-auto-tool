import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class SleepConfig {
   public static int timeoutMinutes = 5;
   private static final String SLEEP_FILE = ".microemulator/nst_sleep.txt";

   public static long getTimeoutMs() {
      return (long)timeoutMinutes * 60L * 1000L;
   }

   public static void save() {
      try {
         File var0 = new File(System.getProperty("user.home"), ".microemulator/nst_sleep.txt");
         FileWriter var1 = new FileWriter(var0);
         var1.write(String.valueOf(timeoutMinutes));
         var1.close();
      } catch (Exception var2) {
      }

   }

   public static void load() {
      try {
         File var0 = new File(System.getProperty("user.home"), ".microemulator/nst_sleep.txt");
         if (!var0.exists()) {
            return;
         }

         BufferedReader var1 = new BufferedReader(new FileReader(var0));
         String var2 = var1.readLine();
         var1.close();
         if (var2 != null) {
            int var3 = Integer.parseInt(var2.trim());
            if (var3 >= 1) {
               timeoutMinutes = var3;
            }
         }
      } catch (Exception var4) {
      }

   }
}
