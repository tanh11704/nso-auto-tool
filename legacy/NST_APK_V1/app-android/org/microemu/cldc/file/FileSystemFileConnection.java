package org.microemu.cldc.file;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.core.content.FileProvider;
import defpackage.C0147ca;
import defpackage.P5;
import defpackage.X9;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Vector;
import java.util.regex.Pattern;
import javax.microedition.io.file.ConnectionClosedException;
import javax.microedition.io.file.FileConnection;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class FileSystemFileConnection implements FileConnection {
    private static final char DIR_SEP = '/';
    private static final String DIR_SEP_STR = "/";
    private static final String[] FC_ROOTS = {"c:/", "e:/", "0:/", "1:/", "fs/MyStuff/"};
    private static final String TAG = "FileSystemFileConnection";
    private File file;
    private final String host;
    private Throwable locationClosedFrom = null;
    private String name;
    private InputStream openedInputStream;
    private OutputStream openedOutputStream;
    private String path;
    private final String root;

    public FileSystemFileConnection(String str) throws IOException {
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        this.host = host;
        if (host == null) {
            throw new IOException(P5.l("Invalid connection specifier: ", str));
        }
        String path = uri.getPath();
        if (path == null || path.trim().length() == 0 || path.charAt(0) != '/') {
            throw new IOException(P5.l("Invalid connection specifier: ", str));
        }
        String strSubstring = path.substring(1);
        String root = getRoot(strSubstring);
        this.root = root;
        if (root == null) {
            throw new IllegalArgumentException(P5.l("Root is not specified: ", str));
        }
        String strSubstring2 = strSubstring.substring(root.length());
        String fsRoot = getFsRoot();
        if (strSubstring2.length() == 0) {
            this.file = new File(fsRoot);
            this.path = "";
            this.name = "";
            return;
        }
        this.file = new File(fsRoot, strSubstring2);
        int iLastIndexOf = strSubstring2.lastIndexOf(47, strSubstring2.length() - 2);
        if (iLastIndexOf == -1) {
            this.name = strSubstring2;
            this.path = "";
        } else {
            this.name = strSubstring2.substring(iLastIndexOf + 1);
            this.path = strSubstring2.substring(0, strSubstring2.length() - this.name.length());
        }
        if (this.name.endsWith(DIR_SEP_STR) || !this.file.isDirectory()) {
            return;
        }
        this.name += DIR_SEP;
    }

    private String getFsRoot() {
        return this.root.equalsIgnoreCase(FC_ROOTS[1]) ? X9.a() : X9.b();
    }

    private static String getRoot(String str) {
        for (String str2 : FC_ROOTS) {
            if (str.toLowerCase().startsWith(str2)) {
                return str2;
            }
        }
        int iIndexOf = str.indexOf(47);
        if (iIndexOf == -1) {
            return null;
        }
        Log.w(TAG, "getRoot: unknown root in path: ".concat(str));
        return str.substring(0, iIndexOf + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$listPrivileged$0(File file, File file2) {
        return file.getName().toLowerCase().compareTo(file2.getName().toLowerCase());
    }

    private Enumeration<String> listPrivileged(String str, boolean z) throws IOException {
        if (!this.file.isDirectory()) {
            throw new IOException("Not a directory " + this.file.getAbsolutePath());
        }
        File[] fileArrListFiles = this.file.listFiles(str == null ? null : new FilenameFilter(str) { // from class: org.microemu.cldc.file.FileSystemFileConnection.1
            private final Pattern pattern;
            final /* synthetic */ String val$filter;

            {
                this.val$filter = str;
                this.pattern = Pattern.compile(str.replaceAll("\\.", "\\\\.").replaceAll("\\*", ".*"));
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str2) {
                return this.pattern.matcher(str2).matches();
            }
        });
        Vector vector = new Vector();
        if (fileArrListFiles == null) {
            return vector.elements();
        }
        Arrays.sort(fileArrListFiles, new C0147ca(1));
        int i = 0;
        for (File file : fileArrListFiles) {
            if (z || !file.isHidden()) {
                String name = file.getName();
                if (file.isDirectory()) {
                    vector.add(i, name + DIR_SEP);
                    i++;
                } else {
                    vector.add(name);
                }
            }
        }
        return vector.elements();
    }

    public static Enumeration<String> listRoots() {
        Vector vector = new Vector();
        String[] strArr = FC_ROOTS;
        vector.add(strArr[0]);
        vector.add(strArr[1]);
        return vector.elements();
    }

    private void throwClosed() {
        if (this.file == null) {
            Throwable th = this.locationClosedFrom;
            if (th != null) {
                th.printStackTrace();
            }
            throw new ConnectionClosedException("Connection already closed");
        }
    }

    private void throwOpenDirectory() throws IOException {
        if (this.file.isDirectory()) {
            throw new IOException("Unable to open Stream on directory");
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public long availableSize() {
        throwClosed();
        return this.file.getFreeSpace();
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean canRead() {
        throwClosed();
        return this.file.canRead();
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean canWrite() {
        throwClosed();
        return this.file.canWrite();
    }

    @Override // javax.microedition.io.Connection
    public void close() {
        if (this.file != null) {
            Throwable th = new Throwable();
            this.locationClosedFrom = th;
            th.fillInStackTrace();
            this.file = null;
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public void create() throws IOException {
        throwClosed();
        if (this.name.endsWith(DIR_SEP_STR)) {
            throw new IOException("This method can't create directories");
        }
        if (this.file.exists()) {
            throw new IOException("File already exists  " + this.file.getAbsolutePath());
        }
        if (this.file.createNewFile()) {
            return;
        }
        throw new IOException("Can't create file: " + this.file.getAbsolutePath());
    }

    @Override // javax.microedition.io.file.FileConnection
    public void delete() throws IOException {
        throwClosed();
        InputStream inputStream = this.openedInputStream;
        if (inputStream != null) {
            inputStream.close();
            this.openedInputStream = null;
        }
        OutputStream outputStream = this.openedOutputStream;
        if (outputStream != null) {
            outputStream.close();
            this.openedOutputStream = null;
        }
        if (this.file.delete()) {
            return;
        }
        throw new IOException("Unable to delete " + this.file.getAbsolutePath());
    }

    @Override // javax.microedition.io.file.FileConnection
    public long directorySize(boolean z) throws IOException {
        throwClosed();
        if (this.file.isDirectory()) {
            return directorySize(this.file, z);
        }
        throw new IOException("Not a directory " + this.file.getAbsolutePath());
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean exists() {
        throwClosed();
        return this.file.exists();
    }

    @Override // javax.microedition.io.file.FileConnection
    public long fileSize() throws IOException {
        throwClosed();
        if (this.file.isFile()) {
            return this.file.length();
        }
        throw new IOException();
    }

    @Override // javax.microedition.io.file.FileConnection
    public String getName() {
        return this.name;
    }

    @Override // javax.microedition.io.file.FileConnection
    public String getPath() {
        return DIR_SEP_STR + this.root + this.path;
    }

    public Uri getURI() {
        Context appContext = ContextHolder.getAppContext();
        return FileProvider.a(appContext, appContext.getApplicationContext().getPackageName() + ".provider").b(this.file);
    }

    @Override // javax.microedition.io.file.FileConnection
    public String getURL() {
        try {
            return new URI("file", this.host, getPath() + getName(), null).toASCIIString();
        } catch (URISyntaxException e) {
            Log.e(TAG, "getURL: ", e);
            return Connection.PROTOCOL + this.host + DIR_SEP + getPath() + this.name;
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean isDirectory() {
        throwClosed();
        return this.file.isDirectory();
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean isHidden() {
        throwClosed();
        return this.file.isHidden();
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean isOpen() {
        return this.file != null;
    }

    @Override // javax.microedition.io.file.FileConnection
    public long lastModified() {
        throwClosed();
        return this.file.lastModified();
    }

    @Override // javax.microedition.io.file.FileConnection
    public Enumeration<String> list() {
        return list(null, false);
    }

    @Override // javax.microedition.io.file.FileConnection
    public void mkdir() throws IOException {
        throwClosed();
        if (this.file.exists()) {
            throw new IOException("File exists");
        }
        if (!this.file.mkdir()) {
            throw new IOException("Can't create directory " + this.file.getAbsolutePath());
        }
        if (this.name.endsWith(DIR_SEP_STR)) {
            return;
        }
        this.name += DIR_SEP;
    }

    @Override // javax.microedition.io.file.FileConnection, javax.microedition.io.InputConnection
    public DataInputStream openDataInputStream() {
        return new DataInputStream(openInputStream());
    }

    @Override // javax.microedition.io.file.FileConnection, javax.microedition.io.OutputConnection
    public DataOutputStream openDataOutputStream() {
        return new DataOutputStream(openOutputStream());
    }

    @Override // javax.microedition.io.file.FileConnection, javax.microedition.io.InputConnection
    public InputStream openInputStream() throws IOException {
        throwClosed();
        throwOpenDirectory();
        if (this.openedInputStream != null) {
            throw new IOException("InputStream already opened");
        }
        FileInputStream fileInputStream = new FileInputStream(this.file) { // from class: org.microemu.cldc.file.FileSystemFileConnection.2
            @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                FileSystemFileConnection.this.openedInputStream = null;
                super.close();
            }
        };
        this.openedInputStream = fileInputStream;
        return fileInputStream;
    }

    @Override // javax.microedition.io.file.FileConnection, javax.microedition.io.OutputConnection
    public OutputStream openOutputStream() throws IOException {
        throwClosed();
        throwOpenDirectory();
        if (this.openedOutputStream != null) {
            throw new IOException("OutputStream already opened");
        }
        FileOutputStream fileOutputStream = new FileOutputStream(this.file, false) { // from class: org.microemu.cldc.file.FileSystemFileConnection.3
            @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                FileSystemFileConnection.this.openedOutputStream = null;
                super.close();
            }
        };
        this.openedOutputStream = fileOutputStream;
        return fileOutputStream;
    }

    @Override // javax.microedition.io.file.FileConnection
    public void rename(String str) throws IOException {
        throwClosed();
        if (str.indexOf(47) != -1) {
            throw new IllegalArgumentException("Name contains path specification ".concat(str));
        }
        File file = new File(this.file.getParentFile(), str);
        if (this.file.renameTo(file)) {
            this.file = file;
            this.name = str;
        } else {
            throw new IOException("Unable to rename " + this.file.getAbsolutePath() + " to " + file.getAbsolutePath());
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public void setFileConnection(String str) throws IOException {
        String strSubstring;
        String strSubstring2;
        File parentFile;
        throwClosed();
        str.getClass();
        if (!isDirectory()) {
            throw new IOException("Current FileConnection is not a directory");
        }
        if ("..".equals(str)) {
            parentFile = this.file.getParentFile();
            if (parentFile == null || (this.path.isEmpty() && this.name.isEmpty())) {
                throw new IOException("Cannot set FileConnection to '..' from a file system root");
            }
            String str2 = this.path;
            int iLastIndexOf = str2.lastIndexOf(47, str2.length() - 2);
            if (iLastIndexOf == -1) {
                strSubstring2 = this.path;
                strSubstring = "";
            } else {
                strSubstring = this.path.substring(0, iLastIndexOf);
                strSubstring2 = this.path.substring(iLastIndexOf + 1);
            }
        } else {
            if (str.indexOf(47) != -1) {
                throw new IllegalArgumentException();
            }
            File file = new File(this.file, str);
            strSubstring = this.path + this.name;
            strSubstring2 = str;
            parentFile = file;
        }
        if (!parentFile.exists()) {
            throw new IllegalArgumentException();
        }
        this.file = parentFile;
        this.path = strSubstring;
        this.name = strSubstring2;
    }

    @Override // javax.microedition.io.file.FileConnection
    public void setHidden(boolean z) {
        throwClosed();
    }

    @Override // javax.microedition.io.file.FileConnection
    public void setReadable(boolean z) {
        throwClosed();
        this.file.setReadable(z);
    }

    @Override // javax.microedition.io.file.FileConnection
    public void setWritable(boolean z) {
        throwClosed();
        if (z) {
            this.file.setWritable(true);
        } else {
            this.file.setReadOnly();
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public long totalSize() {
        throwClosed();
        return this.file.getTotalSpace();
    }

    @Override // javax.microedition.io.file.FileConnection
    public void truncate(long j) throws IOException {
        throwClosed();
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.file, "rw");
        try {
            randomAccessFile.setLength(j);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public long usedSize() {
        try {
            return fileSize();
        } catch (IOException unused) {
            return -1L;
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public Enumeration<String> list(String str, boolean z) {
        throwClosed();
        return listPrivileged(str, z);
    }

    private static long directorySize(File file, boolean z) {
        File[] fileArrListFiles = file.listFiles();
        long length = 0;
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            if (z && file2.isDirectory()) {
                length += directorySize(file2, true);
            } else {
                length = file2.length() + length;
            }
        }
        return length;
    }

    @Override // javax.microedition.io.file.FileConnection
    public OutputStream openOutputStream(long j) throws IOException {
        throwClosed();
        throwOpenDirectory();
        if (this.openedOutputStream == null) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.file, "rw");
            randomAccessFile.seek(j);
            return new FileOutputStream(randomAccessFile.getFD()) { // from class: org.microemu.cldc.file.FileSystemFileConnection.4
                @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    FileSystemFileConnection.this.openedOutputStream = null;
                    super.close();
                }
            };
        }
        throw new IOException("OutputStream already opened");
    }
}
