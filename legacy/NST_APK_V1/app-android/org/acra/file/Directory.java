package org.acra.file;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import defpackage.Bi;
import defpackage.C0684rb;
import defpackage.Vt;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: Directory.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public enum Directory {
    FILES_LEGACY { // from class: org.acra.file.Directory.f
        @Override // org.acra.file.Directory
        public final File getFile(Context context, String str) {
            Bi.e("context", context);
            Bi.e("fileName", str);
            return (Vt.T(str, "/") ? Directory.ROOT : Directory.FILES).getFile(context, str);
        }
    },
    FILES { // from class: org.acra.file.Directory.e
        @Override // org.acra.file.Directory
        public final File getFile(Context context, String str) {
            Bi.e("context", context);
            Bi.e("fileName", str);
            return new File(context.getFilesDir(), str);
        }
    },
    EXTERNAL_FILES { // from class: org.acra.file.Directory.c
        @Override // org.acra.file.Directory
        public final File getFile(Context context, String str) {
            Bi.e("context", context);
            Bi.e("fileName", str);
            return new File(context.getExternalFilesDir(null), str);
        }
    },
    CACHE { // from class: org.acra.file.Directory.a
        @Override // org.acra.file.Directory
        public final File getFile(Context context, String str) {
            Bi.e("context", context);
            Bi.e("fileName", str);
            return new File(context.getCacheDir(), str);
        }
    },
    EXTERNAL_CACHE { // from class: org.acra.file.Directory.b
        @Override // org.acra.file.Directory
        public final File getFile(Context context, String str) {
            Bi.e("context", context);
            Bi.e("fileName", str);
            return new File(context.getExternalCacheDir(), str);
        }
    },
    NO_BACKUP_FILES { // from class: org.acra.file.Directory.g
        @Override // org.acra.file.Directory
        public final File getFile(Context context, String str) {
            File file;
            Bi.e("context", context);
            Bi.e("fileName", str);
            if (Build.VERSION.SDK_INT >= 21) {
                file = context.getNoBackupFilesDir();
                Bi.d("{\n                contex…kupFilesDir\n            }", file);
            } else {
                file = new File(context.getApplicationInfo().dataDir, "no_backup");
            }
            return new File(file, str);
        }
    },
    EXTERNAL_STORAGE { // from class: org.acra.file.Directory.d
        @Override // org.acra.file.Directory
        public final File getFile(Context context, String str) {
            Bi.e("context", context);
            Bi.e("fileName", str);
            return new File(Environment.getExternalStorageDirectory(), str);
        }
    },
    ROOT { // from class: org.acra.file.Directory.h
        @Override // org.acra.file.Directory
        public final File getFile(Context context, String str) {
            Bi.e("context", context);
            Bi.e("fileName", str);
            String str2 = File.separator;
            Bi.d("separator", str2);
            List listS = Vt.S(str, new String[]{str2}, 2, 2);
            if (listS.size() == 1) {
                return new File(str);
            }
            File[] fileArrListRoots = File.listRoots();
            Bi.d("roots", fileArrListRoots);
            for (File file : fileArrListRoots) {
                Object obj = listS.get(0);
                String path = file.getPath();
                Bi.d("root.path", path);
                String str3 = File.separator;
                Bi.d("separator", str3);
                if (Bi.a(obj, Vt.R(path, str3))) {
                    return new File(file, (String) listS.get(1));
                }
            }
            return new File(fileArrListRoots[0], str);
        }
    };

    /* synthetic */ Directory(C0684rb c0684rb) {
        this();
    }

    public abstract File getFile(Context context, String str);
}
