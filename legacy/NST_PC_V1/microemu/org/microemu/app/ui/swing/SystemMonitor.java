package org.microemu.app.ui.swing;

import com.sun.jna.Function;
import com.sun.jna.Library;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.WString;
import com.sun.jna.ptr.PointerByReference;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Method;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

final class SystemMonitor {
   private static final int PDH_FMT_DOUBLE = 512;
   private static volatile double cachedCpu = (double)0.0F;
   private static volatile double cachedRam = (double)0.0F;
   private static long prevIdle;
   private static long prevKernel;
   private static long prevUser;
   private static boolean firstCpuSample = true;
   private static boolean jnaAvailable = false;
   private static Pointer pdhQuery;
   private static Pointer pdhCounter;
   private static Function pdhFnCollect;
   private static Function pdhFnGetValue;
   private static boolean pdhAvailable = false;
   private static boolean pdhIsUtility = false;
   private static Memory pdhValueBuf;
   private static Object osBean;
   private static Method jvmCpuMethod;
   private static Method jvmTotalMemMethod;
   private static Method jvmFreeMemMethod;
   private static final ScheduledExecutorService SCHEDULER;

   private SystemMonitor() {
   }

   static double getCpuUsage() {
      return cachedCpu;
   }

   static double getRamUsagePercent() {
      return cachedRam;
   }

   private static void initJvmFallback() {
      try {
         osBean = ManagementFactory.getOperatingSystemMXBean();
         Class var0 = Class.forName("com.sun.management.OperatingSystemMXBean");
         jvmCpuMethod = findMethod(var0, new String[]{"getCpuLoad", "getSystemCpuLoad"});
         jvmTotalMemMethod = findMethod(var0, new String[]{"getTotalMemorySize", "getTotalPhysicalMemorySize"});
         jvmFreeMemMethod = findMethod(var0, new String[]{"getFreeMemorySize", "getFreePhysicalMemorySize"});
      } catch (Throwable var1) {
      }

   }

   private static void initNative() {
      try {
         SystemMonitor.Kernel32Lib.INSTANCE.GetCurrentProcessId();
         jnaAvailable = true;
      } catch (Throwable var1) {
         return;
      }

      initPdh();
   }

   private static void initPdh() {
      try {
         NativeLibrary var0 = NativeLibrary.getInstance("pdh");
         Function var1 = var0.getFunction("PdhOpenQueryW");
         Function var2 = var0.getFunction("PdhCollectQueryData");
         Function var3 = var0.getFunction("PdhGetFormattedCounterValue");
         Function var4 = var0.getFunction("PdhCloseQuery");
         Function var5 = null;

         try {
            var5 = var0.getFunction("PdhAddEnglishCounterW");
         } catch (Throwable var19) {
         }

         Function var6 = var0.getFunction("PdhAddCounterW");
         PointerByReference var7 = new PointerByReference();
         int var8 = var1.invokeInt(new Object[]{null, 0L, var7});
         if (var8 != 0) {
            return;
         }

         Pointer var9 = var7.getValue();
         String[] var10 = new String[]{"\\Processor Information(_Total)\\% Processor Utility", "\\Processor Information(_Total)\\% Processor Performance"};
         Pointer var11 = null;
         String var12 = null;

         for(int var13 = 0; var13 < var10.length; ++var13) {
            PointerByReference var14 = new PointerByReference();
            WString var15 = new WString(var10[var13]);
            var8 = -1;
            if (var5 != null) {
               try {
                  var8 = var5.invokeInt(new Object[]{var9, var15, 0L, var14});
               } catch (Throwable var18) {
               }
            }

            if (var8 != 0) {
               try {
                  var8 = var6.invokeInt(new Object[]{var9, var15, 0L, var14});
               } catch (Throwable var17) {
               }
            }

            if (var8 == 0) {
               var11 = var14.getValue();
               var12 = var10[var13];
               break;
            }
         }

         if (var11 == null) {
            var4.invokeInt(new Object[]{var9});
            return;
         }

         var8 = var2.invokeInt(new Object[]{var9});
         if (var8 != 0) {
            var4.invokeInt(new Object[]{var9});
            return;
         }

         pdhFnCollect = var2;
         pdhFnGetValue = var3;
         pdhQuery = var9;
         pdhCounter = var11;
         pdhValueBuf = new Memory(24L);
         pdhIsUtility = var12 != null && var12.indexOf("Utility") >= 0;
         pdhAvailable = true;
      } catch (Throwable var20) {
      }

   }

   private static void doSample() {
      try {
         if (jnaAvailable) {
            sampleNativeCpu();
            sampleNativeRam();
         } else {
            sampleJvmCpu();
            sampleJvmRam();
         }
      } catch (Throwable var1) {
      }

   }

   private static void sampleNativeCpu() {
      FILETIME var0 = new FILETIME();
      FILETIME var1 = new FILETIME();
      FILETIME var2 = new FILETIME();
      if (SystemMonitor.Kernel32Lib.INSTANCE.GetSystemTimes(var0, var1, var2)) {
         long var3 = var0.toLong();
         long var5 = var1.toLong();
         long var7 = var2.toLong();
         if (firstCpuSample) {
            prevIdle = var3;
            prevKernel = var5;
            prevUser = var7;
            firstCpuSample = false;
         } else {
            long var9 = var3 - prevIdle;
            long var11 = var5 - prevKernel + (var7 - prevUser);
            prevIdle = var3;
            prevKernel = var5;
            prevUser = var7;
            if (var11 > 0L) {
               double var13 = (double)100.0F * ((double)1.0F - (double)var9 / (double)var11);
               if (pdhAvailable) {
                  double var15 = readPdhDouble();
                  if (var15 > (double)0.0F) {
                     cachedCpu = clamp(pdhIsUtility ? var15 : var13 * var15 / (double)100.0F);
                     return;
                  }
               }

               cachedCpu = clamp(var13);
            }
         }
      }
   }

   private static double readPdhDouble() {
      try {
         int var0 = pdhFnCollect.invokeInt(new Object[]{pdhQuery});
         if (var0 != 0) {
            return (double)0.0F;
         } else {
            pdhValueBuf.clear();
            var0 = pdhFnGetValue.invokeInt(new Object[]{pdhCounter, 512, null, pdhValueBuf});
            if (var0 != 0) {
               return (double)0.0F;
            } else {
               return pdhValueBuf.getInt(0L) != 0 ? (double)0.0F : pdhValueBuf.getDouble(8L);
            }
         }
      } catch (Throwable var1) {
         return (double)0.0F;
      }
   }

   private static void sampleNativeRam() {
      MEMORYSTATUSEX var0 = new MEMORYSTATUSEX();
      if (SystemMonitor.Kernel32Lib.INSTANCE.GlobalMemoryStatusEx(var0)) {
         if (var0.ullTotalPhys > 0L) {
            cachedRam = clamp((double)(var0.ullTotalPhys - var0.ullAvailPhys) / (double)var0.ullTotalPhys * (double)100.0F);
         }
      }
   }

   private static void sampleJvmCpu() {
      if (osBean != null && jvmCpuMethod != null) {
         try {
            double var0 = (Double)jvmCpuMethod.invoke(osBean);
            if (var0 >= (double)0.0F) {
               cachedCpu = clamp(var0 * (double)100.0F);
            }
         } catch (Throwable var2) {
         }

      }
   }

   private static void sampleJvmRam() {
      if (osBean != null && jvmTotalMemMethod != null && jvmFreeMemMethod != null) {
         try {
            long var0 = (Long)jvmTotalMemMethod.invoke(osBean);
            long var2 = (Long)jvmFreeMemMethod.invoke(osBean);
            if (var0 > 0L) {
               cachedRam = clamp((double)(var0 - var2) / (double)var0 * (double)100.0F);
            }
         } catch (Throwable var4) {
         }

      }
   }

   private static double clamp(double var0) {
      return Math.max((double)0.0F, Math.min((double)100.0F, var0));
   }

   private static Method findMethod(Class var0, String[] var1) {
      for(int var2 = 0; var2 < var1.length; ++var2) {
         try {
            return var0.getMethod(var1[var2]);
         }
      }

      return null;
   }

   static {
      initJvmFallback();
      initNative();
      SCHEDULER = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
         public Thread newThread(Runnable var1) {
            Thread var2 = new Thread(var1, "NST-SystemMonitor");
            var2.setDaemon(true);
            return var2;
         }
      });
      SCHEDULER.scheduleAtFixedRate(new Runnable() {
         public void run() {
            SystemMonitor.doSample();
         }
      }, 0L, 250L, TimeUnit.MILLISECONDS);
   }

   interface Kernel32Lib extends Library {
      Kernel32Lib INSTANCE = (Kernel32Lib)Native.load("kernel32", Kernel32Lib.class);

      int GetCurrentProcessId();

      boolean GetSystemTimes(FILETIME var1, FILETIME var2, FILETIME var3);

      boolean GlobalMemoryStatusEx(MEMORYSTATUSEX var1);
   }

   @Structure.FieldOrder({"dwLowDateTime", "dwHighDateTime"})
   public static class FILETIME extends Structure {
      public int dwLowDateTime;
      public int dwHighDateTime;

      public long toLong() {
         return (long)this.dwHighDateTime << 32 | (long)this.dwLowDateTime & 4294967295L;
      }
   }

   @Structure.FieldOrder({"dwLength", "dwMemoryLoad", "ullTotalPhys", "ullAvailPhys", "ullTotalPageFile", "ullAvailPageFile", "ullTotalVirtual", "ullAvailVirtual", "ullAvailExtendedVirtual"})
   public static class MEMORYSTATUSEX extends Structure {
      public int dwLength = this.size();
      public int dwMemoryLoad;
      public long ullTotalPhys;
      public long ullAvailPhys;
      public long ullTotalPageFile;
      public long ullAvailPageFile;
      public long ullTotalVirtual;
      public long ullAvailVirtual;
      public long ullAvailExtendedVirtual;
   }
}
