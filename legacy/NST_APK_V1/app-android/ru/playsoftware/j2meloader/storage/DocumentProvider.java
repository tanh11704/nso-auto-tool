package ru.playsoftware.j2meloader.storage;

import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.Point;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsProvider;
import android.webkit.MimeTypeMap;
import defpackage.Be;
import defpackage.P5;
import defpackage.X9;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.microedition.media.control.MetaDataControl;
import javax.microedition.pim.RepeatRule;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DocumentProvider extends DocumentsProvider {
    public static final String[] c = {"root_id", "mime_types", "flags", "icon", MetaDataControl.TITLE_KEY, "summary", "document_id", "available_bytes"};
    public static final String[] d = {"document_id", "mime_type", "_display_name", "last_modified", "flags", "_size"};
    public File b;

    public static File a(String str) throws FileNotFoundException {
        File file = new File(str);
        if (file.exists()) {
            return file;
        }
        throw new FileNotFoundException(P5.l("Missing file for ", str));
    }

    public static String b(File file) {
        if (file.isDirectory()) {
            return "vnd.android.document/directory";
        }
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(iLastIndexOf + 1));
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        return "application/octet-stream";
    }

    public static void c(MatrixCursor matrixCursor, String str, File file) throws FileNotFoundException {
        int i;
        if (str == null) {
            str = file.getAbsolutePath();
        } else {
            file = a(str);
        }
        if (file.canWrite()) {
            int i2 = file.canWrite() ? 8 : 2;
            i = i2 | 4;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 21) {
                i = i2 | 68;
            }
            if (i3 >= 24) {
                i |= 384;
            }
        } else {
            i = 0;
        }
        String name = file.getName();
        String strB = b(file);
        if (strB.startsWith("image/")) {
            i |= 1;
        }
        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
        rowBuilderNewRow.add("document_id", str);
        rowBuilderNewRow.add("_display_name", name);
        rowBuilderNewRow.add("_size", Long.valueOf(file.length()));
        rowBuilderNewRow.add("mime_type", strB);
        rowBuilderNewRow.add("last_modified", Long.valueOf(file.lastModified()));
        rowBuilderNewRow.add("flags", Integer.valueOf(i));
        rowBuilderNewRow.add("icon", 2131689473);
    }

    @Override // android.provider.DocumentsProvider
    public final String copyDocument(String str, String str2) throws FileNotFoundException {
        File fileA = a(str2);
        File fileA2 = a(str);
        File file = new File(fileA.getPath(), fileA2.getName());
        try {
            Be.b(fileA2, file);
            return file.getAbsolutePath();
        } catch (IOException e) {
            StringBuilder sbN = P5.n("Failed to copy document: ", str, ". ");
            sbN.append(e.getMessage());
            throw new FileNotFoundException(sbN.toString());
        }
    }

    @Override // android.provider.DocumentsProvider
    public final String createDocument(String str, String str2, String str3) throws FileNotFoundException {
        File file = new File(a(str).getPath(), str3);
        try {
            if (str2.equals("vnd.android.document/directory") ? file.mkdir() : file.createNewFile()) {
                return file.getAbsolutePath();
            }
            throw new FileNotFoundException("Failed to create document with name " + str3 + " and documentId " + str);
        } catch (IOException unused) {
            throw new FileNotFoundException("Failed to create document with name " + str3 + " and documentId " + str);
        }
    }

    @Override // android.provider.DocumentsProvider
    public final void deleteDocument(String str) throws FileNotFoundException {
        File fileA = a(str);
        if (!(fileA.isDirectory() ? Be.d(fileA) : fileA.delete())) {
            throw new FileNotFoundException(P5.l("Failed to delete document with id ", str));
        }
    }

    @Override // android.provider.DocumentsProvider
    public final String getDocumentType(String str) {
        return b(a(str));
    }

    @Override // android.provider.DocumentsProvider
    public final boolean isChildDocument(String str, String str2) {
        try {
            File fileA = a(str);
            File parentFile = a(str2).getParentFile();
            return parentFile == null || parentFile.equals(fileA);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // android.provider.DocumentsProvider
    public final String moveDocument(String str, String str2, String str3) throws FileNotFoundException {
        try {
            if (isChildDocument(str2, str)) {
                String strCopyDocument = copyDocument(str, str3);
                removeDocument(str, str2);
                return strCopyDocument;
            }
            throw new FileNotFoundException("Failed to copy document with id " + str + ". Parent is not: " + str2);
        } catch (FileNotFoundException unused) {
            throw new FileNotFoundException(P5.l("Failed to move document ", str));
        }
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        this.b = new File(X9.b);
        return true;
    }

    @Override // android.provider.DocumentsProvider
    public final ParcelFileDescriptor openDocument(String str, String str2, CancellationSignal cancellationSignal) {
        return ParcelFileDescriptor.open(a(str), ParcelFileDescriptor.parseMode(str2));
    }

    @Override // android.provider.DocumentsProvider
    public final AssetFileDescriptor openDocumentThumbnail(String str, Point point, CancellationSignal cancellationSignal) throws FileNotFoundException {
        File fileA = a(str);
        return new AssetFileDescriptor(ParcelFileDescriptor.open(fileA, RepeatRule.DECEMBER), 0L, fileA.length());
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryChildDocuments(String str, String[] strArr, String str2) throws FileNotFoundException {
        if (strArr == null) {
            strArr = d;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        for (File file : a(str).listFiles()) {
            c(matrixCursor, null, file);
        }
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryDocument(String str, String[] strArr) throws FileNotFoundException {
        if (strArr == null) {
            strArr = d;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        c(matrixCursor, str, null);
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final Cursor queryRoots(String[] strArr) {
        if (strArr == null) {
            strArr = c;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
        rowBuilderNewRow.add("root_id", this.b.getAbsolutePath());
        rowBuilderNewRow.add("summary", null);
        if (Build.VERSION.SDK_INT < 21) {
            rowBuilderNewRow.add("flags", 1);
        } else {
            rowBuilderNewRow.add("flags", 17);
        }
        rowBuilderNewRow.add(MetaDataControl.TITLE_KEY, getContext().getString(2131820650));
        rowBuilderNewRow.add("document_id", this.b.getAbsolutePath());
        rowBuilderNewRow.add("mime_types", "*/*");
        rowBuilderNewRow.add("available_bytes", Long.valueOf(this.b.getFreeSpace()));
        rowBuilderNewRow.add("icon", 2131689473);
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public final String renameDocument(String str, String str2) throws FileNotFoundException {
        if (str2 == null) {
            throw new FileNotFoundException("Failed to rename document, new name is null");
        }
        File fileA = a(str);
        File parentFile = fileA.getParentFile();
        if (parentFile == null) {
            throw new FileNotFoundException("Failed to rename document. File has no parent.");
        }
        File file = new File(parentFile.getPath(), str2);
        try {
            if (fileA.renameTo(file)) {
                return file.getAbsolutePath();
            }
            throw new FileNotFoundException("Failed to rename document. Renamed failed.");
        } catch (Exception e) {
            throw new FileNotFoundException("Failed to rename document. Error: " + e.getMessage());
        }
    }
}
