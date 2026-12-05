package javax.microedition.m3g;

import com.arthenica.mobileffmpeg.Config;
import defpackage.V0;
import defpackage.Yt;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.io.InputConnection;
import javax.microedition.lcdui.Image;
import javax.microedition.pki.CertificateException;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Loader {
    private static final int AVG_HEADER_SEC_LENGTH = 64;
    private static final int AVG_XREF_SEC_LENGTH = 128;
    private static final int INVALID_HEADER_TYPE = -1;
    static final byte[] JPEG_FILE_IDENTIFIER;
    static final int JPEG_INVALID_COLOUR_FORMAT = -1;
    static final int JPEG_JFIF = 1246120262;
    static final int JPEG_SOFn_DELTA = 7;
    private static final int JPEG_TYPE = 2;
    static final byte[] M3G_FILE_IDENTIFIER;
    private static final int M3G_TYPE = 0;
    private static final int MAX_IDENTIFIER_LENGTH;
    static final byte[] PNG_FILE_IDENTIFIER;
    static final int PNG_IDAT = 1229209940;
    static final int PNG_IHDR = 1229472850;
    private static final int PNG_TYPE = 1;
    static final int PNG_tRNS = 1951551059;
    long handle;
    private int iBytesRead;
    private Vector iFileHistory;
    private Interface iInterface;
    private Vector iLoadedObjects;
    private String iParentResourceName;
    private String iResourceName;
    private byte[] iStreamData;
    private int iStreamOffset;
    private int iTotalFileSize;

    public class CountedInputStream extends InputStream {
        private int iCounter;
        private InputStream iStream;

        public CountedInputStream(InputStream inputStream) {
            this.iStream = inputStream;
            resetCounter();
        }

        @Override // java.io.InputStream
        public int available() {
            return this.iStream.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            try {
                this.iStream.close();
            } catch (IOException unused) {
            }
        }

        public int getCounter() {
            return this.iCounter;
        }

        @Override // java.io.InputStream
        public int read() {
            this.iCounter++;
            return this.iStream.read();
        }

        public void resetCounter() {
            this.iCounter = 0;
        }
    }

    public class PeekInputStream extends InputStream {
        private int iBuffered;
        private int iCounter;
        private int[] iPeekBuffer;
        private InputStream iStream;

        public PeekInputStream(InputStream inputStream, int i) {
            this.iStream = inputStream;
            this.iPeekBuffer = new int[i];
        }

        @Override // java.io.InputStream
        public int available() {
            int i = this.iCounter;
            int i2 = this.iBuffered;
            if (i >= i2) {
                return this.iStream.available();
            }
            return this.iStream.available() + (i2 - i);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            try {
                this.iStream.close();
            } catch (IOException unused) {
            }
        }

        public void increasePeekBuffer(int i) {
            int[] iArr = this.iPeekBuffer;
            int[] iArr2 = new int[iArr.length + i];
            System.arraycopy(iArr, 0, iArr2, 0, this.iBuffered);
            this.iPeekBuffer = iArr2;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int i = this.iCounter;
            if (i < this.iBuffered) {
                int[] iArr = this.iPeekBuffer;
                this.iCounter = i + 1;
                return iArr[i];
            }
            int i2 = this.iStream.read();
            int i3 = this.iBuffered;
            int[] iArr2 = this.iPeekBuffer;
            if (i3 < iArr2.length) {
                iArr2[i3] = i2;
                this.iBuffered = i3 + 1;
            }
            this.iCounter++;
            return i2;
        }

        public void rewind() throws IOException {
            if (this.iCounter > this.iBuffered) {
                throw new IOException("Peek buffer overrun.");
            }
            this.iCounter = 0;
        }
    }

    static {
        byte[] bArr = {-85, 74, 83, 82, 49, 56, 52, -69, CertificateException.UNSUPPORTED_PUBLIC_KEY_TYPE, 10, 26, 10};
        M3G_FILE_IDENTIFIER = bArr;
        PNG_FILE_IDENTIFIER = new byte[]{-119, 80, 78, 71, CertificateException.UNSUPPORTED_PUBLIC_KEY_TYPE, 10, 26, 10};
        JPEG_FILE_IDENTIFIER = new byte[]{-1, -40};
        MAX_IDENTIFIER_LENGTH = bArr.length;
    }

    private Loader() {
        this.iLoadedObjects = new Vector();
        this.iFileHistory = new Vector();
        this.iResourceName = null;
        this.iParentResourceName = null;
        this.iTotalFileSize = 0;
        this.iBytesRead = M3G_FILE_IDENTIFIER.length;
        this.iStreamData = null;
        this.iStreamOffset = 0;
        this.iInterface = Interface.getInstance();
    }

    private static native long _ctor(long j);

    private static native int _decodeData(long j, int i, byte[] bArr);

    private static native int _getLoadedObjects(long j, long[] jArr);

    private static native int _getNumUserParameters(long j, int i);

    private static native int _getObjectsWithUserParameters(long j, long[] jArr);

    private static native int _getUserParameter(long j, int i, int i2, byte[] bArr);

    private static native boolean _inflate(byte[] bArr, byte[] bArr2);

    private static native void _setExternalReferences(long j, long[] jArr);

    private Object3D[] buildImage2D(int i) {
        InputStream byteArrayInputStream;
        if (this.iStreamData == null) {
            byteArrayInputStream = getInputStream(this.iResourceName);
        } else {
            byte[] bArr = this.iStreamData;
            int i2 = this.iStreamOffset;
            byteArrayInputStream = new ByteArrayInputStream(bArr, i2, bArr.length - i2);
        }
        try {
            Image2D image2D = new Image2D(i, Image.createImage(byteArrayInputStream));
            try {
                byteArrayInputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new Object3D[]{image2D};
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            throw th;
        }
    }

    private void doFinalize() {
        registeredFinalize();
    }

    private Object3D[] doLoad(InputStream inputStream, int i) throws IOException {
        if (i == 0) {
            return loadM3G(inputStream);
        }
        if (i == 1) {
            return loadPNG(inputStream);
        }
        if (i == 2) {
            return loadJPEG(inputStream);
        }
        throw new IOException("File not recognized.");
    }

    private InputStream getHttpInputStream(String str) throws IOException {
        String headerField;
        InputConnection inputConnection = (InputConnection) Connector.open(str);
        if ((inputConnection instanceof HttpConnection) && (headerField = ((HttpConnection) inputConnection).getHeaderField("Content-Type")) != null && !headerField.equals("application/m3g") && !headerField.equals("image/png") && !headerField.equals("image/jpeg")) {
            throw new IOException(V0.r("Wrong MIME type: ", headerField, "."));
        }
        try {
            return inputConnection.openInputStream();
        } finally {
            try {
                inputConnection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private int getIdentifierType(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[MAX_IDENTIFIER_LENGTH];
        inputStream.read(bArr);
        return getIdentifierType(bArr, 0);
    }

    private InputStream getInputStream(String str) {
        if (str.indexOf(58) != -1) {
            return getHttpInputStream(str);
        }
        if (str.charAt(0) == '/' || this.iParentResourceName == null) {
            return ContextHolder.getResourceAsStream(null, str);
        }
        StringBuilder sb = new StringBuilder();
        String str2 = this.iParentResourceName;
        sb.append(str2.substring(0, str2.lastIndexOf(47) + 1));
        sb.append(str);
        String string = sb.toString();
        return string.charAt(0) == '/' ? ContextHolder.getResourceAsStream(null, string) : getHttpInputStream(string);
    }

    private boolean inFileHistory(String str) {
        for (int i = 0; i < this.iFileHistory.size(); i++) {
            if (this.iFileHistory.elementAt(i).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static Object3D[] load(String str) throws IOException {
        str.getClass();
        try {
            return new Loader().loadFromStream(str);
        } catch (IOException e) {
            throw e;
        } catch (SecurityException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new IOException("Load error " + e3);
        }
    }

    private void loadExternalRefs(InputStream inputStream) throws IOException {
        int i;
        CountedInputStream countedInputStream;
        int i2 = readByte(inputStream);
        if (i2 != -1) {
            int i3 = this.iTotalFileSize;
            if (i3 == 0 || this.iBytesRead < i3) {
                int uInt32 = readUInt32(inputStream);
                this.iBytesRead += uInt32;
                if ((inputStream instanceof PeekInputStream) && uInt32 > 128) {
                    ((PeekInputStream) inputStream).increasePeekBuffer(uInt32 - 128);
                }
                int uInt33 = readUInt32(inputStream);
                if (i2 == 0) {
                    countedInputStream = new CountedInputStream(inputStream);
                    if (uInt33 != uInt32 - 13) {
                        throw new IOException(Yt.d(new StringBuilder("Section length mismatch ["), this.iResourceName, "]."));
                    }
                } else {
                    if (i2 != 1) {
                        throw new IOException(Yt.d(new StringBuilder("Unrecognized compression scheme ["), this.iResourceName, "]."));
                    }
                    if (uInt33 == 0 && uInt32 - 13 == 0) {
                        countedInputStream = new CountedInputStream(null);
                    } else {
                        if (uInt33 <= 0 || (i = uInt32 - 13) <= 0) {
                            throw new IOException(Yt.d(new StringBuilder("Section length mismatch ["), this.iResourceName, "]."));
                        }
                        byte[] bArr = new byte[i];
                        inputStream.read(bArr);
                        byte[] bArr2 = new byte[uInt33];
                        if (!_inflate(bArr, bArr2)) {
                            throw new IOException("Decompression error.");
                        }
                        countedInputStream = new CountedInputStream(new ByteArrayInputStream(bArr2));
                    }
                }
                countedInputStream.resetCounter();
                while (countedInputStream.getCounter() < uInt33) {
                    this.iLoadedObjects.addElement(loadObject(countedInputStream));
                }
                if (countedInputStream.getCounter() != uInt33) {
                    throw new IOException(Yt.d(new StringBuilder("Section length mismatch ["), this.iResourceName, "]."));
                }
                readUInt32(inputStream);
            }
        }
    }

    private Object3D[] loadFromByteArray(byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("Resource byte array is null.");
        }
        int identifierType = getIdentifierType(bArr, i);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, i, bArr.length - i);
        this.iStreamData = bArr;
        this.iStreamOffset = i;
        this.iResourceName = "ByteArray";
        try {
            return doLoad(byteArrayInputStream, identifierType);
        } finally {
            try {
                byteArrayInputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private Object3D[] loadFromStream(String str) throws IOException {
        str.getClass();
        if (inFileHistory(str)) {
            throw new IOException("Reference loop detected.");
        }
        this.iResourceName = str;
        this.iFileHistory.addElement(str);
        PeekInputStream peekInputStream = new PeekInputStream(getInputStream(str), MAX_IDENTIFIER_LENGTH);
        int identifierType = getIdentifierType(peekInputStream);
        peekInputStream.rewind();
        this.iStreamData = null;
        this.iStreamOffset = 0;
        try {
            Object3D[] object3DArrDoLoad = doLoad(peekInputStream, identifierType);
            try {
                peekInputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.iFileHistory.removeElement(str);
            return object3DArrDoLoad;
        } catch (Throwable th) {
            try {
                peekInputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a A[Catch: Exception -> 0x0038, FALL_THROUGH, TryCatch #1 {Exception -> 0x0038, blocks: (B:3:0x000e, B:6:0x0017, B:10:0x0021, B:11:0x0024, B:12:0x0027, B:13:0x002a, B:14:0x002d, B:17:0x003a, B:22:0x004c, B:23:0x0053, B:25:0x0057, B:27:0x0064, B:30:0x006d, B:31:0x0074), top: B:41:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:44:0x004c A[SYNTHETIC] */
    private Object3D[] loadJPEG(InputStream inputStream) throws IOException {
        int unsignedByte;
        int unsignedByte2;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        dataInputStream.skip(JPEG_FILE_IDENTIFIER.length);
        int i = -1;
        while (true) {
            try {
                if (dataInputStream.readUnsignedByte() == 255) {
                    do {
                        unsignedByte = dataInputStream.readUnsignedByte();
                    } while (unsignedByte == 255);
                    if (unsignedByte != 224) {
                        switch (unsignedByte) {
                            default:
                                switch (unsignedByte) {
                                    default:
                                        switch (unsignedByte) {
                                            default:
                                                switch (unsignedByte) {
                                                    case 205:
                                                    case 206:
                                                    case 207:
                                                        break;
                                                    default:
                                                        dataInputStream.skip(dataInputStream.readUnsignedShort() - 2);
                                                        break;
                                                }
                                            case 201:
                                            case 202:
                                            case 203:
                                                dataInputStream.skip(7L);
                                                unsignedByte2 = dataInputStream.readUnsignedByte();
                                                if (unsignedByte2 == 1) {
                                                    i = 97;
                                                } else {
                                                    if (unsignedByte2 != 3) {
                                                        throw new IOException("Unknown JPG format.");
                                                    }
                                                    i = 99;
                                                }
                                                break;
                                        }
                                    case 197:
                                    case 198:
                                    case 199:
                                        dataInputStream.skip(7L);
                                        unsignedByte2 = dataInputStream.readUnsignedByte();
                                        if (unsignedByte2 == 1) {
                                            i = 97;
                                        } else {
                                            if (unsignedByte2 != 3) {
                                                throw new IOException("Unknown JPG format.");
                                            }
                                            i = 99;
                                        }
                                        break;
                                }
                            case 192:
                            case 193:
                            case 194:
                            case 195:
                                dataInputStream.skip(7L);
                                unsignedByte2 = dataInputStream.readUnsignedByte();
                                if (unsignedByte2 == 1) {
                                    i = 97;
                                } else {
                                    if (unsignedByte2 != 3) {
                                        throw new IOException("Unknown JPG format.");
                                    }
                                    i = 99;
                                }
                                break;
                        }
                    } else {
                        int unsignedShort = dataInputStream.readUnsignedShort();
                        if (JPEG_JFIF != dataInputStream.readInt()) {
                            throw new IOException("Not a valid JPG file.");
                        }
                        dataInputStream.skip(unsignedShort - 6);
                    }
                    if (i != -1) {
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            dataInputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return buildImage2D(i);
    }

    private Object3D[] loadM3G(InputStream inputStream) throws IOException {
        inputStream.skip(M3G_FILE_IDENTIFIER.length);
        boolean z = inputStream instanceof PeekInputStream;
        if (z) {
            ((PeekInputStream) inputStream).increasePeekBuffer(64);
        }
        readByte(inputStream);
        int uInt32 = readUInt32(inputStream);
        if (z && uInt32 > 64) {
            ((PeekInputStream) inputStream).increasePeekBuffer(uInt32 - 64);
        }
        readUInt32(inputStream);
        readByte(inputStream);
        readUInt32(inputStream);
        readByte(inputStream);
        readByte(inputStream);
        boolean z2 = readBoolean(inputStream);
        this.iTotalFileSize = readUInt32(inputStream);
        readUInt32(inputStream);
        readString(inputStream);
        readUInt32(inputStream);
        this.handle = _ctor(Interface.getHandle());
        Interface.register(this);
        if (z2) {
            if (z) {
                ((PeekInputStream) inputStream).increasePeekBuffer(128);
            }
            loadExternalRefs(inputStream);
            if (this.iLoadedObjects.size() <= 0) {
                throw new IOException(Yt.d(new StringBuilder("No external sections ["), this.iResourceName, "]."));
            }
            int size = this.iLoadedObjects.size();
            long[] jArr = new long[size];
            for (int i = 0; i < size; i++) {
                jArr[i] = ((Object3D) this.iLoadedObjects.elementAt(i)).handle;
            }
            _setExternalReferences(this.handle, jArr);
        }
        if (z) {
            ((PeekInputStream) inputStream).rewind();
        } else if (inputStream.markSupported()) {
            inputStream.reset();
        }
        int iAvailable = inputStream.available();
        if (iAvailable == 0) {
            iAvailable = 2048;
        }
        int i2 = 0;
        while (true) {
            int i3 = this.iTotalFileSize;
            if (i2 >= i3) {
                break;
            }
            if (i2 + iAvailable > i3) {
                iAvailable = i3 - i2;
            }
            byte[] bArr = new byte[iAvailable];
            if (inputStream.read(bArr) == -1) {
                break;
            }
            i2 += iAvailable;
            iAvailable = _decodeData(this.handle, 0, bArr);
            if (iAvailable > 0 && inputStream.available() > iAvailable) {
                iAvailable = inputStream.available();
            }
        }
        if (iAvailable != 0 || i2 != this.iTotalFileSize) {
            throw new IOException(Yt.d(new StringBuilder("Invalid file length ["), this.iResourceName, "]."));
        }
        int i_getLoadedObjects = _getLoadedObjects(this.handle, null);
        if (i_getLoadedObjects <= 0) {
            return null;
        }
        long[] jArr2 = new long[i_getLoadedObjects];
        _getLoadedObjects(this.handle, jArr2);
        Object3D[] object3DArr = new Object3D[i_getLoadedObjects];
        for (int i4 = 0; i4 < i_getLoadedObjects; i4++) {
            object3DArr[i4] = Interface.getObjectInstance(jArr2[i4]);
        }
        setUserObjects();
        return object3DArr;
    }

    private Object3D loadObject(CountedInputStream countedInputStream) throws IOException {
        int i = readByte(countedInputStream);
        int counter = countedInputStream.getCounter() + readUInt32(countedInputStream);
        if (i != 255) {
            throw new IOException(Yt.d(new StringBuilder("Invalid external section ["), this.iResourceName, "]."));
        }
        Object3D object3D = new Loader(this.iFileHistory, this.iResourceName).loadFromStream(readString(countedInputStream))[0];
        if (counter == countedInputStream.getCounter()) {
            return object3D;
        }
        throw new IOException(Yt.d(new StringBuilder("Object length mismatch ["), this.iResourceName, "]."));
    }

    private Object3D[] loadPNG(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        dataInputStream.skip(PNG_FILE_IDENTIFIER.length);
        int i = 99;
        while (true) {
            try {
                int i2 = dataInputStream.readInt();
                int i3 = dataInputStream.readInt();
                if (i3 == PNG_IHDR) {
                    dataInputStream.skip(9L);
                    int unsignedByte = dataInputStream.readUnsignedByte();
                    i2 -= 10;
                    if (unsignedByte == 0) {
                        i = 97;
                    } else if (unsignedByte == 6) {
                        i = 100;
                    } else if (unsignedByte == 2 || unsignedByte == 3) {
                        i = 99;
                    } else if (unsignedByte == 4) {
                        i = 98;
                    }
                }
                if (i3 == PNG_tRNS) {
                    if (i == 97) {
                        i = 98;
                    } else if (i == 99) {
                        i = 100;
                    }
                }
                if (i3 == PNG_IDAT) {
                    break;
                }
                dataInputStream.skip(i2 + 4);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            dataInputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return buildImage2D(i);
    }

    private static boolean parseIdentifier(byte[] bArr, int i, byte[] bArr2) {
        if (bArr.length - i < bArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static boolean readBoolean(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i == 0) {
            return false;
        }
        if (i == 1) {
            return true;
        }
        throw new IOException("Malformed boolean.");
    }

    private static final int readByte(InputStream inputStream) {
        return inputStream.read();
    }

    private static String readString(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = inputStream.read();
            if (i == 0) {
                return sb.toString();
            }
            if ((i & 128) == 0) {
                sb.append((char) (i & Config.RETURN_CODE_CANCEL));
            } else if ((i & 224) == 192) {
                int i2 = inputStream.read();
                if ((i2 & 192) != 128) {
                    throw new IOException("Invalid UTF-8 string.");
                }
                sb.append((char) (((i & 31) << 6) | (i2 & 63)));
            } else {
                if ((i & Texture2D.WRAP_CLAMP) != 224) {
                    throw new IOException("Invalid UTF-8 string.");
                }
                int i3 = inputStream.read();
                int i4 = inputStream.read();
                if ((i3 & 192) != 128 || (i4 & 192) != 128) {
                    throw new IOException("Invalid UTF-8 string.");
                }
                sb.append((char) (((i & 15) << 12) | ((i3 & 63) << 6) | (i4 & 63)));
            }
        }
    }

    private static final int readUInt32(InputStream inputStream) {
        return inputStream.read() + (inputStream.read() << 8) + (inputStream.read() << 16) + (inputStream.read() << 24);
    }

    private void registeredFinalize() {
        long j = this.handle;
        if (j != 0) {
            Platform.finalizeObject(j, this.iInterface);
            Interface.deregister(this, this.iInterface);
            this.iInterface = null;
            this.handle = 0L;
        }
    }

    private void setUserObjects() throws IOException {
        long[] jArr;
        int i_getObjectsWithUserParameters = _getObjectsWithUserParameters(this.handle, null);
        if (i_getObjectsWithUserParameters > 0) {
            jArr = new long[i_getObjectsWithUserParameters];
            _getObjectsWithUserParameters(this.handle, jArr);
        } else {
            jArr = null;
        }
        for (int i = 0; i < i_getObjectsWithUserParameters; i++) {
            int i_getNumUserParameters = _getNumUserParameters(this.handle, i);
            if (i_getNumUserParameters > 0) {
                Hashtable hashtable = new Hashtable();
                for (int i2 = 0; i2 < i_getNumUserParameters; i2++) {
                    byte[] bArr = new byte[_getUserParameter(this.handle, i, i2, null)];
                    if (hashtable.put(new Integer(_getUserParameter(this.handle, i, i2, bArr)), bArr) != null) {
                        throw new IOException(Yt.d(new StringBuilder("Duplicate id in user data ["), this.iResourceName, "]."));
                    }
                }
                Interface.getObjectInstance(jArr[i]).setUserObject(hashtable);
            }
        }
    }

    public void finalize() {
        doFinalize();
    }

    private static int getIdentifierType(byte[] bArr, int i) {
        if (parseIdentifier(bArr, i, JPEG_FILE_IDENTIFIER)) {
            return 2;
        }
        if (parseIdentifier(bArr, i, PNG_FILE_IDENTIFIER)) {
            return 1;
        }
        return parseIdentifier(bArr, i, M3G_FILE_IDENTIFIER) ? 0 : -1;
    }

    public static Object3D[] load(byte[] bArr, int i) throws IOException {
        bArr.getClass();
        if (i >= 0 && i < bArr.length) {
            try {
                return new Loader().loadFromByteArray(bArr, i);
            } catch (IOException e) {
                throw e;
            } catch (SecurityException e2) {
                throw e2;
            } catch (Exception e3) {
                throw new IOException("Load error " + e3);
            }
        }
        throw new IndexOutOfBoundsException();
    }

    private Loader(Vector vector, String str) {
        this.iLoadedObjects = new Vector();
        this.iFileHistory = new Vector();
        this.iResourceName = null;
        this.iParentResourceName = null;
        this.iTotalFileSize = 0;
        this.iBytesRead = M3G_FILE_IDENTIFIER.length;
        this.iStreamData = null;
        this.iStreamOffset = 0;
        this.iParentResourceName = str;
        this.iFileHistory = vector;
        this.iInterface = Interface.getInstance();
    }
}
