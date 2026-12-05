package com.android.dx.cf.direct;

import com.android.dex.util.FileUtils;
import defpackage.C0646q8;
import defpackage.C0759te;
import defpackage.pz;
import defpackage.qz;
import defpackage.rz;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ClassPathOpener {
    public static final FileNameFilter acceptAll = new FileNameFilter() { // from class: com.android.dx.cf.direct.ClassPathOpener.1
        @Override // com.android.dx.cf.direct.ClassPathOpener.FileNameFilter
        public boolean accept(String str) {
            return true;
        }
    };
    private final Consumer consumer;
    private FileNameFilter filter;
    private final String pathname;
    private final boolean sort;

    public interface Consumer {
        void onException(Exception exc);

        void onProcessArchiveStart(File file);

        boolean processFileBytes(String str, long j, byte[] bArr);
    }

    public interface FileNameFilter {
        boolean accept(String str);
    }

    public ClassPathOpener(String str, boolean z, FileNameFilter fileNameFilter, Consumer consumer) {
        this.pathname = str;
        this.sort = z;
        this.consumer = consumer;
        this.filter = fileNameFilter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int compareClassNames(String str, String str2) {
        if (str == null) {
            return str2 == null ? 0 : -1;
        }
        if (str2 == null) {
            return 1;
        }
        return str.replace('$', '0').replace("package-info", "").compareTo(str2.replace('$', '0').replace("package-info", ""));
    }

    private boolean processArchive(File file) throws IOException {
        byte[] byteArray;
        C0646q8 c0646q8;
        ClassPathOpener classPathOpener = this;
        pz pzVar = new pz(file);
        pzVar.t();
        rz rzVar = pzVar.c;
        List<C0759te> listEmptyList = (rzVar == null || (c0646q8 = rzVar.b) == null) ? Collections.emptyList() : (List) c0646q8.c;
        if (classPathOpener.sort) {
            Collections.sort(listEmptyList, new Comparator<C0759te>() { // from class: com.android.dx.cf.direct.ClassPathOpener.3
                @Override // java.util.Comparator
                public int compare(C0759te c0759te, C0759te c0759te2) {
                    return ClassPathOpener.compareClassNames(c0759te.j, c0759te2.j);
                }
            });
        }
        classPathOpener.consumer.onProcessArchiveStart(file);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(40000);
        int i = 20000;
        byte[] bArr = new byte[20000];
        int i2 = 0;
        boolean zProcessFileBytes = false;
        for (C0759te c0759te : listEmptyList) {
            boolean z = c0759te.r;
            String str = c0759te.j;
            if (classPathOpener.filter.accept(str)) {
                if (z) {
                    byteArray = new byte[i2];
                } else {
                    qz qzVarO = pzVar.o(c0759te);
                    byteArrayOutputStream.reset();
                    while (true) {
                        int i3 = qzVarO.read(bArr, i2, i);
                        if (i3 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, i2, i3);
                    }
                    qzVarO.close();
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                Consumer consumer = classPathOpener.consumer;
                long j = c0759te.e;
                boolean z2 = zProcessFileBytes;
                int i4 = (int) (((j >> 21) & 15) - 1);
                int i5 = (int) (((j >> 25) & 127) + 1980);
                Calendar calendar = Calendar.getInstance();
                calendar.set(i5, i4, (int) ((j >> 16) & 31), (int) ((j >> 11) & 31), (int) ((j >> 5) & 63), (int) ((j << 1) & 62));
                calendar.set(14, 0);
                zProcessFileBytes = z2 | consumer.processFileBytes(str, calendar.getTime().getTime() + (j >> 32), byteArray);
            }
            classPathOpener = this;
            byteArrayOutputStream = byteArrayOutputStream;
            bArr = bArr;
            i = 20000;
            i2 = 0;
        }
        boolean z3 = zProcessFileBytes;
        pzVar.close();
        return z3;
    }

    private boolean processDirectory(File file, boolean z) {
        if (z) {
            file = new File(file, ".");
        }
        File[] fileArrListFiles = file.listFiles();
        if (this.sort) {
            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.android.dx.cf.direct.ClassPathOpener.2
                @Override // java.util.Comparator
                public int compare(File file2, File file3) {
                    return ClassPathOpener.compareClassNames(file2.getName(), file3.getName());
                }
            });
        }
        boolean zProcessOne = false;
        for (File file2 : fileArrListFiles) {
            zProcessOne |= processOne(file2, false);
        }
        return zProcessOne;
    }

    private boolean processOne(File file, boolean z) {
        try {
            if (file.isDirectory()) {
                return processDirectory(file, z);
            }
            String path = file.getPath();
            String lowerCase = file.getName().toLowerCase();
            if (!lowerCase.endsWith(".zip") && !lowerCase.endsWith(".jar") && !lowerCase.endsWith(".apk")) {
                if (!this.filter.accept(path)) {
                    return false;
                }
                return this.consumer.processFileBytes(path, file.lastModified(), FileUtils.readFile(file));
            }
            return processArchive(file);
        } catch (Exception e) {
            this.consumer.onException(e);
            return false;
        }
    }

    public boolean process() {
        return processOne(new File(this.pathname), true);
    }
}
