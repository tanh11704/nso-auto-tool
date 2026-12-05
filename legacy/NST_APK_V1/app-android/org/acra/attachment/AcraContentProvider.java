package org.acra.attachment;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import defpackage.Bi;
import defpackage.C0101b;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import javax.microedition.pim.RepeatRule;
import org.acra.file.Directory;

/* JADX INFO: compiled from: AcraContentProvider.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class AcraContentProvider extends ContentProvider {
    public static final String[] c = {"_display_name", "_size"};
    public String b;

    public final File a(Uri uri) {
        if (!"content".equals(uri.getScheme()) || !Bi.a(this.b, uri.getAuthority())) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        Bi.d("uri.pathSegments", pathSegments);
        ArrayList arrayList = new ArrayList(pathSegments);
        if (arrayList.size() < 2) {
            return null;
        }
        Object objRemove = arrayList.remove(0);
        Bi.d("segments.removeAt(0)", objRemove);
        String upperCase = ((String) objRemove).toUpperCase(Locale.ROOT);
        Bi.d("this as java.lang.String).toUpperCase(Locale.ROOT)", upperCase);
        try {
            Directory directoryValueOf = Directory.valueOf(upperCase);
            Context context = getContext();
            Bi.b(context);
            String strJoin = TextUtils.join(File.separator, arrayList);
            Bi.d("join(File.separator, segments)", strJoin);
            return directoryValueOf.getFile(context, strJoin);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        Bi.e("uri", uri);
        throw new UnsupportedOperationException("No delete supported");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        String mimeTypeFromExtension;
        Bi.e("uri", uri);
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (fileExtensionFromUrl != null) {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
            Bi.d("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase);
            mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
            if (mimeTypeFromExtension == null && "json".equals(fileExtensionFromUrl)) {
                mimeTypeFromExtension = "application/json";
            }
        } else {
            mimeTypeFromExtension = null;
        }
        return mimeTypeFromExtension == null ? "application/octet-stream" : mimeTypeFromExtension;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        Bi.e("uri", uri);
        throw new UnsupportedOperationException("No insert supported");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        Bi.b(context);
        this.b = context.getPackageName() + ".acra";
        C0101b c0101b = C0101b.a;
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        Bi.e("uri", uri);
        Bi.e("mode", str);
        File fileA = a(uri);
        if (fileA != null) {
            if (!fileA.exists()) {
                fileA = null;
            }
            if (fileA != null) {
                C0101b c0101b = C0101b.a;
                ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(fileA, RepeatRule.DECEMBER);
                Bi.d("open(file, ParcelFileDescriptor.MODE_READ_ONLY)", parcelFileDescriptorOpen);
                return parcelFileDescriptorOpen;
            }
        }
        throw new FileNotFoundException("File represented by uri " + uri + " could not be found");
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Bi.e("uri", uri);
        C0101b c0101b = C0101b.a;
        File fileA = a(uri);
        if (fileA == null) {
            return null;
        }
        if (strArr == null) {
            strArr = c;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        while (true) {
            if (!(i < strArr.length)) {
                break;
            }
            int i2 = i + 1;
            try {
                String str3 = strArr[i];
                if (Bi.a(str3, "_display_name")) {
                    linkedHashMap.put("_display_name", fileA.getName());
                } else if (Bi.a(str3, "_size")) {
                    linkedHashMap.put("_size", Long.valueOf(fileA.length()));
                }
                i = i2;
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new NoSuchElementException(e.getMessage());
            }
        }
        Object[] array = linkedHashMap.keySet().toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        MatrixCursor matrixCursor = new MatrixCursor((String[]) array, 1);
        matrixCursor.addRow(linkedHashMap.values());
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Bi.e("uri", uri);
        throw new UnsupportedOperationException("No update supported");
    }
}
