package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Be {
    public static void a(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                d(file2);
            } else {
                file2.delete();
            }
        }
    }

    public static void b(File file, File file2) {
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            FileChannel channel2 = new FileOutputStream(file2).getChannel();
            try {
                channel2.transferFrom(channel, 0L, channel.size());
                channel2.close();
                channel.close();
            } catch (Throwable th) {
                if (channel2 != null) {
                    try {
                        channel2.close();
                    } catch (Throwable th2) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        } catch (Exception unused) {
                        }
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (channel != null) {
                try {
                    channel.close();
                } catch (Throwable th4) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                    } catch (Exception unused2) {
                    }
                }
            }
            throw th3;
        }
    }

    public static void c(File file, File file2) {
        if (!file2.exists() && !file2.mkdirs()) {
            Log.e("Be", "copyFiles() failed create dir: " + file2);
            return;
        }
        File[] fileArrListFiles = file.listFiles((FilenameFilter) null);
        if (fileArrListFiles == null) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            File file4 = new File(file2, file3.getName());
            if (file3.isDirectory()) {
                c(file, file4);
            } else {
                try {
                    b(file3, file4);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static boolean d(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                d(file2);
            }
        }
        if (file.delete() || !file.exists()) {
            return true;
        }
        Log.w("Be", "Can't delete file: " + file);
        return false;
    }

    public static byte[] e(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            byte[] bArr = new byte[(int) file.length()];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            return bArr;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    public static File f(Context context, Uri uri) throws IOException {
        int i;
        File file;
        String path;
        if ("file".equals(uri.getScheme()) && (path = uri.getPath()) != null) {
            File file2 = new File(path);
            if (file2.exists()) {
                return file2;
            }
        }
        if ((context.getPackageName() + ".provider").equals(uri.getAuthority())) {
            try {
                File fileJ = Vi.j(uri);
                if (fileJ.isFile()) {
                    return fileJ;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        File file3 = new File(context.getCacheDir(), "installer");
        if (!file3.exists() && !file3.mkdirs()) {
            throw new IOException("Can't create directory: " + file3);
        }
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        try {
            byte[] bArr = new byte[1024];
            if (inputStreamOpenInputStream == null || (i = inputStreamOpenInputStream.read(bArr)) == -1) {
                throw new IOException("Can't read data from uri: " + uri);
            }
            byte b = bArr[0];
            if (b == 80 && bArr[1] == 75) {
                file = new File(file3, "tmp.jar");
            } else {
                file = (b == 75 && bArr[1] == 74 && bArr[2] == 88) ? new File(file3, "tmp.kjx") : new File(file3, "tmp.jad");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, i);
                while (true) {
                    int i2 = inputStreamOpenInputStream.read(bArr);
                    if (i2 <= 0) {
                        fileOutputStream.close();
                        inputStreamOpenInputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th4) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                    } catch (Exception unused2) {
                    }
                }
            }
            throw th3;
        }
    }

    public static String g(String str) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(str));
            try {
                byte[] bArr = new byte[dataInputStream.available()];
                dataInputStream.readFully(bArr);
                String str2 = new String(bArr);
                dataInputStream.close();
                return str2;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            Log.e("Be", "getText: " + str, e);
            return "";
        }
    }

    public static boolean h(File file) {
        if ((!file.isDirectory() && !file.mkdirs()) || !file.canWrite()) {
            return false;
        }
        new File(file, "/shaders/").mkdir();
        try {
            new File(file, ".nomedia").createNewFile();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public static boolean i() {
        return Build.VERSION.SDK_INT < 29 || Environment.isExternalStorageLegacy();
    }
}
