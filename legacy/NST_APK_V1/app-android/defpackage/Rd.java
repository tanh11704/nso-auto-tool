package defpackage;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.android.dex.DexFormat;
import com.arthenica.mobileffmpeg.Config;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import javax.microedition.io.HttpConnection;
import javax.microedition.m3g.AnimationTrack;
import javax.microedition.pki.CertificateException;

/* JADX INFO: compiled from: ExifInterface.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Rd {
    public static final byte[] A;
    public static final byte[] B;
    public static final byte[] C;
    public static final String[] D;
    public static final int[] E;
    public static final byte[] F;
    public static final d G;
    public static final d[][] H;
    public static final d[] I;
    public static final HashMap<Integer, d>[] J;
    public static final HashMap<String, d>[] K;
    public static final HashSet<String> L;
    public static final HashMap<Integer, Integer> M;
    public static final Charset N;
    public static final byte[] O;
    public static final byte[] P;
    public static final Pattern Q;
    public static final Pattern R;
    public static final Pattern S;
    public static final boolean n = Log.isLoggable("ExifInterface", 3);
    public static final int[] o;
    public static final int[] p;
    public static final byte[] q;
    public static final byte[] r;
    public static final byte[] s;
    public static final byte[] t;
    public static final byte[] u;
    public static final byte[] v;
    public static final byte[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;
    public final String a;
    public final FileDescriptor b;
    public final AssetManager.AssetInputStream c;
    public int d;
    public final HashMap<String, c>[] e;
    public final HashSet f;
    public ByteOrder g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public int m;

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class c {
        public final int a;
        public final int b;
        public final long c;
        public final byte[] d;

        public c(int i, int i2, byte[] bArr) {
            this(-1L, i, i2, bArr);
        }

        public static c a(String str) {
            byte[] bytes = str.concat(DexFormat.MAGIC_SUFFIX).getBytes(Rd.N);
            return new c(2, bytes.length, bytes);
        }

        public static c b(long j, ByteOrder byteOrder) {
            return c(new long[]{j}, byteOrder);
        }

        public static c c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[Rd.E[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j : jArr) {
                byteBufferWrap.putInt((int) j);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        public static c d(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[Rd.E[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.a);
                byteBufferWrap.putInt((int) eVar.b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        public static c e(int i, ByteOrder byteOrder) {
            return f(new int[]{i}, byteOrder);
        }

        public static c f(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[Rd.E[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putShort((short) i);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        public final double g(ByteOrder byteOrder) {
            Object objJ = j(byteOrder);
            if (objJ == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objJ instanceof String) {
                return Double.parseDouble((String) objJ);
            }
            if (objJ instanceof long[]) {
                long[] jArr = (long[]) objJ;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objJ instanceof int[]) {
                int[] iArr = (int[]) objJ;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objJ instanceof double[]) {
                double[] dArr = (double[]) objJ;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objJ instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objJ;
            if (eVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            e eVar = eVarArr[0];
            double d = eVar.a;
            double d2 = eVar.b;
            Double.isNaN(d);
            Double.isNaN(d2);
            return d / d2;
        }

        public final int h(ByteOrder byteOrder) throws Throwable {
            Object objJ = j(byteOrder);
            if (objJ == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objJ instanceof String) {
                return Integer.parseInt((String) objJ);
            }
            if (objJ instanceof long[]) {
                long[] jArr = (long[]) objJ;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objJ instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objJ;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public final String i(ByteOrder byteOrder) throws Throwable {
            Object objJ = j(byteOrder);
            if (objJ == null) {
                return null;
            }
            if (objJ instanceof String) {
                return (String) objJ;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objJ instanceof long[]) {
                long[] jArr = (long[]) objJ;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objJ instanceof int[]) {
                int[] iArr = (int[]) objJ;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objJ instanceof double[]) {
                double[] dArr = (double[]) objJ;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objJ instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objJ;
            while (i < eVarArr.length) {
                sb.append(eVarArr[i].a);
                sb.append('/');
                sb.append(eVarArr[i].b);
                i++;
                if (i != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Code duplicated, block: B:150:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 6, insn: 0x0032: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:51), block:B:17:0x0032 */
        /* JADX WARN: Type inference failed for: r15v23, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v24, types: [java.io.Serializable, long[]] */
        /* JADX WARN: Type inference failed for: r15v25, types: [Rd$e[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v26, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v27, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v28, types: [Rd$e[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v29, types: [double[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v30, types: [double[], java.io.Serializable] */
        public final Serializable j(ByteOrder byteOrder) throws Throwable {
            b bVar;
            InputStream inputStream;
            byte b;
            int length = 0;
            byte[] bArr = this.d;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(bArr);
                    try {
                        bVar.c = byteOrder;
                        int i = this.a;
                        int i2 = this.b;
                        switch (i) {
                            case 1:
                            case 6:
                                if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                    String str = new String(bArr, Rd.N);
                                    try {
                                        bVar.close();
                                        break;
                                    } catch (IOException e) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b + 48)});
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (i2 >= Rd.F.length) {
                                    int i3 = 0;
                                    while (true) {
                                        byte[] bArr2 = Rd.F;
                                        if (i3 >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (bArr[i3] == bArr2[i3]) {
                                            i3++;
                                        }
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                try {
                                    while (length < i2) {
                                        byte b2 = bArr[length];
                                        if (b2 == 0) {
                                            String string = sb.toString();
                                            bVar.close();
                                            return string;
                                        }
                                        if (b2 >= 32) {
                                            sb.append((char) b2);
                                        } else {
                                            sb.append('?');
                                        }
                                        length++;
                                    }
                                    bVar.close();
                                    break;
                                } catch (IOException e3) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                }
                                String string2 = sb.toString();
                                return string2;
                            case 3:
                                ?? r15 = new int[i2];
                                while (length < i2) {
                                    r15[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return r15;
                            case 4:
                                ?? r16 = new long[i2];
                                while (length < i2) {
                                    r16[length] = ((long) bVar.readInt()) & 4294967295L;
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                }
                                return r16;
                            case 5:
                                ?? r17 = new e[i2];
                                while (length < i2) {
                                    r17[length] = new e(((long) bVar.readInt()) & 4294967295L, ((long) bVar.readInt()) & 4294967295L);
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e6) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                }
                                return r17;
                            case 8:
                                ?? r18 = new int[i2];
                                while (length < i2) {
                                    r18[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return r18;
                            case 9:
                                ?? r19 = new int[i2];
                                while (length < i2) {
                                    r19[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                }
                                return r19;
                            case 10:
                                ?? r110 = new e[i2];
                                while (length < i2) {
                                    r110[length] = new e(bVar.readInt(), bVar.readInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                }
                                return r110;
                            case 11:
                                ?? r111 = new double[i2];
                                while (length < i2) {
                                    r111[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return r111;
                            case 12:
                                ?? r112 = new double[i2];
                                while (length < i2) {
                                    r112[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return r112;
                            default:
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return null;
                        }
                    } catch (IOException e13) {
                        e = e13;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e14) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e15) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                        }
                    }
                    throw th;
                }
            } catch (IOException e16) {
                e = e16;
                bVar = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("(");
            sb.append(Rd.D[this.a]);
            sb.append(", data length:");
            return P5.m(sb, this.d.length, ")");
        }

        public c(long j, int i, int i2, byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = j;
            this.d = bArr;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class e {
        public final long a;
        public final long b;

        public e(long j, long j2) {
            if (j2 == 0) {
                this.a = 0L;
                this.b = 1L;
            } else {
                this.a = j;
                this.b = j2;
            }
        }

        public final String toString() {
            return this.a + "/" + this.b;
        }
    }

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        o = new int[]{8, 8, 8};
        p = new int[]{8};
        q = new byte[]{-1, -40, -1};
        r = new byte[]{102, 116, 121, 112};
        s = new byte[]{109, 105, 102, 49};
        t = new byte[]{104, 101, 105, 99};
        u = new byte[]{79, 76, 89, 77, 80, 0};
        v = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        w = new byte[]{-119, 80, 78, 71, CertificateException.UNSUPPORTED_PUBLIC_KEY_TYPE, 10, 26, 10};
        x = new byte[]{101, 88, 73, 102};
        y = new byte[]{73, 72, 68, 82};
        z = new byte[]{73, 69, 78, 68};
        A = new byte[]{82, 73, 70, 70};
        B = new byte[]{87, 69, 66, 80};
        C = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        D = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        E = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        F = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", Config.RETURN_CODE_CANCEL, 4), new d(256, 3, 4, "ImageWidth"), new d(AnimationTrack.AMBIENT_COLOR, 3, 4, "ImageLength"), new d("BitsPerSample", AnimationTrack.COLOR, 3), new d("Compression", AnimationTrack.CROP, 3), new d("PhotometricInterpretation", AnimationTrack.EMISSIVE_COLOR, 3), new d("ImageDescription", 270, 2), new d("Make", AnimationTrack.SHININESS, 2), new d("Model", AnimationTrack.SPECULAR_COLOR, 2), new d(AnimationTrack.SPOT_ANGLE, 3, 4, "StripOffsets"), new d("Orientation", AnimationTrack.SPOT_EXPONENT, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", HttpConnection.HTTP_MOVED_PERM, 3), new d("Software", HttpConnection.HTTP_USE_PROXY, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d(40962, 3, 4, "PixelXDimension"), new d(40963, 3, 4, "PixelYDimension"), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d(2, 5, 10, "GPSLatitude"), new d("GPSLongitudeRef", 3, 2), new d(4, 5, 10, "GPSLongitude"), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", Config.RETURN_CODE_CANCEL, 4), new d(256, 3, 4, "ThumbnailImageWidth"), new d(AnimationTrack.AMBIENT_COLOR, 3, 4, "ThumbnailImageLength"), new d("BitsPerSample", AnimationTrack.COLOR, 3), new d("Compression", AnimationTrack.CROP, 3), new d("PhotometricInterpretation", AnimationTrack.EMISSIVE_COLOR, 3), new d("ImageDescription", 270, 2), new d("Make", AnimationTrack.SHININESS, 2), new d("Model", AnimationTrack.SPECULAR_COLOR, 2), new d(AnimationTrack.SPOT_ANGLE, 3, 4, "StripOffsets"), new d("ThumbnailOrientation", AnimationTrack.SPOT_EXPONENT, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", HttpConnection.HTTP_MOVED_PERM, 3), new d("Software", HttpConnection.HTTP_USE_PROXY, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        G = new d("StripOffsets", AnimationTrack.SPOT_ANGLE, 3);
        H = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", AnimationTrack.AMBIENT_COLOR, 4), new d("PreviewImageLength", AnimationTrack.COLOR, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        I = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        new d("JPEGInterchangeFormat", 513, 4);
        new d("JPEGInterchangeFormatLength", 514, 4);
        J = new HashMap[10];
        K = new HashMap[10];
        L = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        M = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        N = charsetForName;
        O = "Exif\u0000\u0000".getBytes(charsetForName);
        P = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            d[][] dVarArr6 = H;
            if (i >= dVarArr6.length) {
                HashMap<Integer, Integer> map = M;
                d[] dVarArr7 = I;
                map.put(Integer.valueOf(dVarArr7[0].a), 5);
                map.put(Integer.valueOf(dVarArr7[1].a), 1);
                map.put(Integer.valueOf(dVarArr7[2].a), 2);
                map.put(Integer.valueOf(dVarArr7[3].a), 3);
                map.put(Integer.valueOf(dVarArr7[4].a), 7);
                map.put(Integer.valueOf(dVarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Q = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                R = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                S = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            J[i] = new HashMap<>();
            K[i] = new HashMap<>();
            for (d dVar : dVarArr6[i]) {
                J[i].put(Integer.valueOf(dVar.a), dVar);
                K[i].put(dVar.b, dVar);
            }
            i++;
        }
    }

    public Rd(String str) throws Throwable {
        d[][] dVarArr = H;
        this.e = new HashMap[dVarArr.length];
        this.f = new HashSet(dVarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.c = null;
        this.a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                FileDescriptor fd = fileInputStream2.getFD();
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        Os.lseek(fd, 0L, OsConstants.SEEK_CUR);
                        this.b = fileInputStream2.getFD();
                    } catch (Exception unused) {
                        this.b = null;
                    }
                } else {
                    this.b = null;
                }
                u(fileInputStream2);
                c(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                c(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return sb.toString();
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static double d(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d3 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d4 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d3 / 60.0d) + d2;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d4;
            }
            return -d4;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] e(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static Pair<Integer, Integer> r(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairR = r(strArrSplit[0]);
            if (((Integer) pairR.first).intValue() == 2) {
                return pairR;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair<Integer, Integer> pairR2 = r(strArrSplit[i]);
                int iIntValue = (((Integer) pairR2.first).equals(pairR.first) || ((Integer) pairR2.second).equals(pairR.first)) ? ((Integer) pairR.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairR.second).intValue() == -1 || !(((Integer) pairR2.first).equals(pairR.second) || ((Integer) pairR2.second).equals(pairR.second))) ? -1 : ((Integer) pairR.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairR = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairR = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairR;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    if (j < 0 || j > 65535) {
                        return j < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                    }
                    return new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    public static ByteOrder x(b bVar) throws IOException {
        short s2 = bVar.readShort();
        if (s2 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s2));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0285 A[LOOP:6: B:100:0x0283->B:101:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x029b  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a7 A[LOOP:7: B:104:0x02a4->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e0 A[LOOP:8: B:109:0x02dd->B:111:0x02e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:116:0x0304 A[LOOP:9: B:114:0x0301->B:116:0x0304, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x031c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0327  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b9 A[LOOP:1: B:80:0x01b6->B:82:0x01b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x01d9 A[LOOP:2: B:84:0x01d7->B:85:0x01d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f9 A[LOOP:3: B:88:0x01f6->B:90:0x01f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x0239 A[LOOP:4: B:92:0x0237->B:93:0x0239, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x0264 A[LOOP:5: B:96:0x0261->B:98:0x0264, LOOP_END] */
    public final void A(String str, String str2) {
        d dVar;
        int[] iArr;
        int i;
        c cVar;
        String[] strArrSplit;
        int[] iArr2;
        int i2;
        String[] strArrSplit2;
        long[] jArr;
        int i3;
        int i4;
        String[] strArrSplit3;
        e[] eVarArr;
        int i5;
        String[] strArrSplit4;
        int length;
        int[] iArr3;
        int i6;
        ByteBuffer byteBufferWrap;
        int i7;
        String[] strArrSplit5;
        int length2;
        e[] eVarArr2;
        int i8;
        int i9;
        ByteBuffer byteBufferWrap2;
        int i10;
        String[] strArrSplit6;
        int length3;
        double[] dArr;
        int i11;
        ByteBuffer byteBufferWrap3;
        int i12;
        String str3 = str;
        String strReplaceAll = str2;
        char c2 = 0;
        int i13 = 1;
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = R.matcher(strReplaceAll).find();
            boolean zFind2 = S.matcher(strReplaceAll).find();
            if (str2.length() != 19 || (!zFind && !zFind2)) {
                Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i14 = 2;
        if (strReplaceAll != null && L.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = Q.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = new e((long) (Double.parseDouble(strReplaceAll) * 10000.0d), 10000L).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
            }
        }
        int i15 = 0;
        while (i15 < H.length) {
            if ((i15 != 4 || this.h) && (dVar = K[i15].get(str3)) != null) {
                HashMap<String, c>[] mapArr = this.e;
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairR = r(strReplaceAll);
                    int iIntValue = ((Integer) pairR.first).intValue();
                    int i16 = -1;
                    int i17 = dVar.c;
                    if (i17 != iIntValue && i17 != ((Integer) pairR.second).intValue()) {
                        int i18 = dVar.d;
                        if (i18 != -1 && (i18 == ((Integer) pairR.first).intValue() || i18 == ((Integer) pairR.second).intValue())) {
                            i17 = i18;
                        } else if (i17 != i13 && i17 != 7 && i17 != i14) {
                            if (n) {
                                String[] strArr = D;
                                String str4 = strArr[i17];
                                if (i18 != -1) {
                                    String str5 = strArr[i18];
                                }
                                String str6 = strArr[((Integer) pairR.first).intValue()];
                                if (((Integer) pairR.second).intValue() != -1) {
                                    String str7 = strArr[((Integer) pairR.second).intValue()];
                                }
                            }
                        }
                        iArr = E;
                        switch (i17) {
                            case 1:
                                HashMap<String, c> map = mapArr[i15];
                                i = 1;
                                if (strReplaceAll.length() == 1) {
                                    break;
                                }
                                byte[] bytes = strReplaceAll.getBytes(N);
                                cVar = new c(1, bytes.length, bytes);
                                map.put(str3, cVar);
                                continue;
                                continue;
                            case 2:
                            case 7:
                                mapArr[i15].put(str3, c.a(strReplaceAll));
                                break;
                            case 3:
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                for (i2 = 0; i2 < strArrSplit.length; i2++) {
                                    iArr2[i2] = Integer.parseInt(strArrSplit[i2]);
                                }
                                mapArr[i15].put(str3, c.f(iArr2, this.g));
                                break;
                            case 4:
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                for (i3 = 0; i3 < strArrSplit2.length; i3++) {
                                    jArr[i3] = Long.parseLong(strArrSplit2[i3]);
                                }
                                mapArr[i15].put(str3, c.c(jArr, this.g));
                                break;
                            case 5:
                                i4 = -1;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                eVarArr = new e[strArrSplit3.length];
                                i5 = 0;
                                while (i5 < strArrSplit3.length) {
                                    String[] strArrSplit7 = strArrSplit3[i5].split("/", i4);
                                    eVarArr[i5] = new e((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]));
                                    i5++;
                                    i4 = -1;
                                }
                                mapArr[i15].put(str3, c.d(eVarArr, this.g));
                                break;
                            case 9:
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                for (i6 = 0; i6 < strArrSplit4.length; i6++) {
                                    iArr3[i6] = Integer.parseInt(strArrSplit4[i6]);
                                }
                                HashMap<String, c> map2 = mapArr[i15];
                                ByteOrder byteOrder = this.g;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder);
                                for (i7 = 0; i7 < length; i7++) {
                                    byteBufferWrap.putInt(iArr3[i7]);
                                }
                                map2.put(str3, new c(9, length, byteBufferWrap.array()));
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                eVarArr2 = new e[length2];
                                i8 = 0;
                                while (i8 < strArrSplit5.length) {
                                    String[] strArrSplit8 = strArrSplit5[i8].split("/", i16);
                                    eVarArr2[i8] = new e((long) Double.parseDouble(strArrSplit8[c2]), (long) Double.parseDouble(strArrSplit8[i13]));
                                    i8++;
                                    length2 = length2;
                                    c2 = 0;
                                    i13 = 1;
                                    i16 = -1;
                                }
                                i9 = length2;
                                HashMap<String, c> map3 = mapArr[i15];
                                ByteOrder byteOrder2 = this.g;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * i9]);
                                byteBufferWrap2.order(byteOrder2);
                                for (i10 = 0; i10 < i9; i10++) {
                                    e eVar = eVarArr2[i10];
                                    byteBufferWrap2.putInt((int) eVar.a);
                                    byteBufferWrap2.putInt((int) eVar.b);
                                }
                                map3.put(str3, new c(10, i9, byteBufferWrap2.array()));
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                for (i11 = 0; i11 < strArrSplit6.length; i11 += i13) {
                                    dArr[i11] = Double.parseDouble(strArrSplit6[i11]);
                                }
                                HashMap<String, c> map4 = mapArr[i15];
                                ByteOrder byteOrder3 = this.g;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder3);
                                for (i12 = 0; i12 < length3; i12 += i13) {
                                    byteBufferWrap3.putDouble(dArr[i12]);
                                }
                                map4.put(str3, new c(12, length3, byteBufferWrap3.array()));
                                break;
                        }
                    } else {
                        iArr = E;
                        switch (i17) {
                            case 1:
                                HashMap<String, c> map5 = mapArr[i15];
                                i = 1;
                                if (strReplaceAll.length() == 1 || strReplaceAll.charAt(0) < '0' || strReplaceAll.charAt(0) > '1') {
                                    byte[] bytes2 = strReplaceAll.getBytes(N);
                                    cVar = new c(1, bytes2.length, bytes2);
                                } else {
                                    cVar = new c(1, 1, new byte[]{(byte) (strReplaceAll.charAt(0) - '0')});
                                }
                                map5.put(str3, cVar);
                                continue;
                                continue;
                            case 2:
                            case 7:
                                mapArr[i15].put(str3, c.a(strReplaceAll));
                                break;
                            case 3:
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i2 < strArrSplit.length) {
                                    iArr2[i2] = Integer.parseInt(strArrSplit[i2]);
                                }
                                mapArr[i15].put(str3, c.f(iArr2, this.g));
                                break;
                            case 4:
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i3 < strArrSplit2.length) {
                                    jArr[i3] = Long.parseLong(strArrSplit2[i3]);
                                }
                                mapArr[i15].put(str3, c.c(jArr, this.g));
                                break;
                            case 5:
                                i4 = -1;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                eVarArr = new e[strArrSplit3.length];
                                i5 = 0;
                                while (i5 < strArrSplit3.length) {
                                    String[] strArrSplit9 = strArrSplit3[i5].split("/", i4);
                                    eVarArr[i5] = new e((long) Double.parseDouble(strArrSplit9[0]), (long) Double.parseDouble(strArrSplit9[1]));
                                    i5++;
                                    i4 = -1;
                                }
                                mapArr[i15].put(str3, c.d(eVarArr, this.g));
                                break;
                            case 9:
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i6 < strArrSplit4.length) {
                                    iArr3[i6] = Integer.parseInt(strArrSplit4[i6]);
                                }
                                HashMap<String, c> map6 = mapArr[i15];
                                ByteOrder byteOrder4 = this.g;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder4);
                                while (i7 < length) {
                                    byteBufferWrap.putInt(iArr3[i7]);
                                }
                                map6.put(str3, new c(9, length, byteBufferWrap.array()));
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                eVarArr2 = new e[length2];
                                i8 = 0;
                                while (i8 < strArrSplit5.length) {
                                    String[] strArrSplit10 = strArrSplit5[i8].split("/", i16);
                                    eVarArr2[i8] = new e((long) Double.parseDouble(strArrSplit10[c2]), (long) Double.parseDouble(strArrSplit10[i13]));
                                    i8++;
                                    length2 = length2;
                                    c2 = 0;
                                    i13 = 1;
                                    i16 = -1;
                                }
                                i9 = length2;
                                HashMap<String, c> map7 = mapArr[i15];
                                ByteOrder byteOrder5 = this.g;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * i9]);
                                byteBufferWrap2.order(byteOrder5);
                                while (i10 < i9) {
                                    e eVar2 = eVarArr2[i10];
                                    byteBufferWrap2.putInt((int) eVar2.a);
                                    byteBufferWrap2.putInt((int) eVar2.b);
                                }
                                map7.put(str3, new c(10, i9, byteBufferWrap2.array()));
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i11 < strArrSplit6.length) {
                                    dArr[i11] = Double.parseDouble(strArrSplit6[i11]);
                                }
                                HashMap<String, c> map8 = mapArr[i15];
                                ByteOrder byteOrder6 = this.g;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder6);
                                while (i12 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i12]);
                                }
                                map8.put(str3, new c(12, length3, byteBufferWrap3.array()));
                                break;
                        }
                    }
                } else {
                    mapArr[i15].remove(str3);
                }
                i = 1;
            } else {
                i = 1;
            }
            i15 += i;
            c2 = 0;
            i13 = 1;
            i14 = 2;
        }
    }

    public final void B(b bVar) throws Throwable {
        c cVar;
        HashMap<String, c> map = this.e[4];
        c cVar2 = map.get("Compression");
        if (cVar2 == null) {
            s(bVar, map);
            return;
        }
        int iH = cVar2.h(this.g);
        if (iH != 1) {
            if (iH == 6) {
                s(bVar, map);
                return;
            } else if (iH != 7) {
                return;
            }
        }
        c cVar3 = map.get("BitsPerSample");
        if (cVar3 != null) {
            int[] iArr = (int[]) cVar3.j(this.g);
            int[] iArr2 = o;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.d != 3 || (cVar = map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iH2 = cVar.h(this.g);
                if ((iH2 != 1 || !Arrays.equals(iArr, p)) && (iH2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            c cVar4 = map.get("StripOffsets");
            c cVar5 = map.get("StripByteCounts");
            if (cVar4 == null || cVar5 == null) {
                return;
            }
            long[] jArrE = e(cVar4.j(this.g));
            long[] jArrE2 = e(cVar5.j(this.g));
            if (jArrE == null || jArrE.length == 0) {
                Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                return;
            }
            if (jArrE2 == null || jArrE2.length == 0) {
                Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                return;
            }
            if (jArrE.length != jArrE2.length) {
                Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                return;
            }
            long j = 0;
            for (long j2 : jArrE2) {
                j += j2;
            }
            byte[] bArr = new byte[(int) j];
            this.i = true;
            this.h = true;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < jArrE.length; i3++) {
                int i4 = (int) jArrE[i3];
                int i5 = (int) jArrE2[i3];
                if (i3 < jArrE.length - 1 && i4 + i5 != jArrE[i3 + 1]) {
                    this.i = false;
                }
                int i6 = i4 - i;
                if (i6 < 0) {
                    return;
                }
                long j3 = i6;
                if (bVar.skip(j3) != j3) {
                    return;
                }
                int i7 = i + i6;
                byte[] bArr2 = new byte[i5];
                if (bVar.read(bArr2) != i5) {
                    return;
                }
                i = i7 + i5;
                System.arraycopy(bArr2, 0, bArr, i2, i5);
                i2 += i5;
            }
            if (this.i) {
                long j4 = jArrE[0];
            }
        }
    }

    public final void C(int i, int i2) throws Throwable {
        HashMap<String, c>[] mapArr = this.e;
        if (mapArr[i].isEmpty() || mapArr[i2].isEmpty()) {
            return;
        }
        c cVar = mapArr[i].get("ImageLength");
        c cVar2 = mapArr[i].get("ImageWidth");
        c cVar3 = mapArr[i2].get("ImageLength");
        c cVar4 = mapArr[i2].get("ImageWidth");
        if (cVar == null || cVar2 == null || cVar3 == null || cVar4 == null) {
            return;
        }
        int iH = cVar.h(this.g);
        int iH2 = cVar2.h(this.g);
        int iH3 = cVar3.h(this.g);
        int iH4 = cVar4.h(this.g);
        if (iH >= iH3 || iH2 >= iH4) {
            return;
        }
        HashMap<String, c> map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void D(b bVar, int i) throws Throwable {
        c cVarE;
        c cVarE2;
        HashMap<String, c>[] mapArr = this.e;
        c cVar = mapArr[i].get("DefaultCropSize");
        c cVar2 = mapArr[i].get("SensorTopBorder");
        c cVar3 = mapArr[i].get("SensorLeftBorder");
        c cVar4 = mapArr[i].get("SensorBottomBorder");
        c cVar5 = mapArr[i].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.a == 5) {
                e[] eVarArr = (e[]) cVar.j(this.g);
                if (eVarArr == null || eVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                    return;
                } else {
                    cVarE = c.d(new e[]{eVarArr[0]}, this.g);
                    cVarE2 = c.d(new e[]{eVarArr[1]}, this.g);
                }
            } else {
                int[] iArr = (int[]) cVar.j(this.g);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                cVarE = c.e(iArr[0], this.g);
                cVarE2 = c.e(iArr[1], this.g);
            }
            mapArr[i].put("ImageWidth", cVarE);
            mapArr[i].put("ImageLength", cVarE2);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int iH = cVar2.h(this.g);
            int iH2 = cVar4.h(this.g);
            int iH3 = cVar5.h(this.g);
            int iH4 = cVar3.h(this.g);
            if (iH2 <= iH || iH3 <= iH4) {
                return;
            }
            c cVarE3 = c.e(iH2 - iH, this.g);
            c cVarE4 = c.e(iH3 - iH4, this.g);
            mapArr[i].put("ImageLength", cVarE3);
            mapArr[i].put("ImageWidth", cVarE4);
            return;
        }
        c cVar6 = mapArr[i].get("ImageLength");
        c cVar7 = mapArr[i].get("ImageWidth");
        if (cVar6 == null || cVar7 == null) {
            c cVar8 = mapArr[i].get("JPEGInterchangeFormat");
            c cVar9 = mapArr[i].get("JPEGInterchangeFormatLength");
            if (cVar8 == null || cVar9 == null) {
                return;
            }
            int iH5 = cVar8.h(this.g);
            int iH6 = cVar8.h(this.g);
            bVar.a(iH5);
            byte[] bArr = new byte[iH6];
            bVar.read(bArr);
            j(new b(bArr), iH5, i);
        }
    }

    public final void E() throws Throwable {
        C(0, 5);
        C(0, 4);
        C(5, 4);
        HashMap<String, c>[] mapArr = this.e;
        c cVar = mapArr[1].get("PixelXDimension");
        c cVar2 = mapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            mapArr[0].put("ImageWidth", cVar);
            mapArr[0].put("ImageLength", cVar2);
        }
        if (mapArr[4].isEmpty() && t(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        t(mapArr[4]);
    }

    public final void a() {
        String strF = f("DateTimeOriginal");
        HashMap<String, c>[] mapArr = this.e;
        if (strF != null && f("DateTime") == null) {
            mapArr[0].put("DateTime", c.a(strF));
        }
        if (f("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", c.b(0L, this.g));
        }
        if (f("ImageLength") == null) {
            mapArr[0].put("ImageLength", c.b(0L, this.g));
        }
        if (f("Orientation") == null) {
            mapArr[0].put("Orientation", c.b(0L, this.g));
        }
        if (f("LightSource") == null) {
            mapArr[1].put("LightSource", c.b(0L, this.g));
        }
    }

    public final String f(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarH = h(str);
        if (cVarH != null) {
            if (!L.contains(str)) {
                return cVarH.i(this.g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = cVarH.a;
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                e[] eVarArr = (e[]) cVarH.j(this.g);
                if (eVarArr == null || eVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                e eVar = eVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (eVar.a / eVar.b));
                e eVar2 = eVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (eVar2.a / eVar2.b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.a / eVar3.b)));
            }
            try {
                return Double.toString(cVarH.g(this.g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int g(int i, String str) {
        c cVarH = h(str);
        if (cVarH == null) {
            return i;
        }
        try {
            return cVarH.h(this.g);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public final c h(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < H.length; i++) {
            c cVar = this.e[i].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public final void i(b bVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new a(bVar));
            } else {
                FileDescriptor fileDescriptor = this.b;
                if (fileDescriptor != null) {
                    mediaMetadataRetriever.setDataSource(fileDescriptor);
                } else {
                    String str = this.a;
                    if (str == null) {
                        mediaMetadataRetriever.release();
                        return;
                    }
                    mediaMetadataRetriever.setDataSource(str);
                }
            }
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
            String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
            if ("yes".equals(strExtractMetadata6)) {
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(strExtractMetadata7)) {
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                strExtractMetadata = null;
                strExtractMetadata2 = null;
                strExtractMetadata3 = null;
            }
            HashMap<String, c>[] mapArr = this.e;
            if (strExtractMetadata != null) {
                mapArr[0].put("ImageWidth", c.e(Integer.parseInt(strExtractMetadata), this.g));
            }
            if (strExtractMetadata2 != null) {
                mapArr[0].put("ImageLength", c.e(Integer.parseInt(strExtractMetadata2), this.g));
            }
            if (strExtractMetadata3 != null) {
                int i2 = Integer.parseInt(strExtractMetadata3);
                if (i2 == 90) {
                    i = 6;
                } else if (i2 != 180) {
                    i = i2 != 270 ? 1 : 8;
                } else {
                    i = 3;
                }
                mapArr[0].put("Orientation", c.e(i, this.g));
            }
            if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                int i3 = Integer.parseInt(strExtractMetadata4);
                int i4 = Integer.parseInt(strExtractMetadata5);
                if (i4 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                bVar.a(i3);
                byte[] bArr = new byte[6];
                if (bVar.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i5 = i3 + 6;
                int i6 = i4 - 6;
                if (!Arrays.equals(bArr, O)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i6];
                if (bVar.read(bArr2) != i6) {
                    throw new IOException("Can't read exif");
                }
                this.j = i5;
                y(0, bArr2);
            }
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0068 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f7 A[LOOP:2: B:62:0x00ed->B:67:0x00f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0109  */
    /* JADX WARN: Code duplicated, block: B:75:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0140 A[LOOP:0: B:7:0x0020->B:77:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x014b A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void j(Rd.b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Rd.j(Rd$b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x0131  */
    /* JADX WARN: Code duplicated, block: B:109:0x0137  */
    /* JADX WARN: Code duplicated, block: B:112:0x013f A[LOOP:2: B:107:0x0132->B:112:0x013f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x0148  */
    /* JADX WARN: Code duplicated, block: B:120:0x014e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0156 A[LOOP:3: B:118:0x0149->B:123:0x0156, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x015f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0169 A[LOOP:4: B:125:0x015a->B:130:0x0169, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x016f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0154 A[EDGE_INSN: B:158:0x0154->B:122:0x0154 BREAK  A[LOOP:3: B:118:0x0149->B:123:0x0156], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0154 A[EDGE_INSN: B:159:0x0154->B:122:0x0154 BREAK  A[LOOP:3: B:118:0x0149->B:123:0x0156], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x010d  */
    /* JADX WARN: Code duplicated, block: B:89:0x010f  */
    public final int k(BufferedInputStream bufferedInputStream) throws Throwable {
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        boolean z2;
        b bVar5;
        b bVar6;
        boolean z3;
        int i;
        byte[] bArr;
        boolean z4;
        int i2;
        byte[] bArr2;
        int i3;
        byte[] bArr3;
        boolean z5;
        b bVar7;
        short s2;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i4 = 0;
        while (true) {
            byte[] bArr5 = q;
            if (i4 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i4] != bArr5[i4]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i5 = 0; i5 < bytes.length; i5++) {
                    if (bArr4[i5] != bytes[i5]) {
                        try {
                            bVar2 = new b(bArr4);
                            try {
                                try {
                                    try {
                                        long j2 = bVar2.readInt();
                                        byte[] bArr6 = new byte[4];
                                        bVar2.read(bArr6);
                                        if (Arrays.equals(bArr6, r)) {
                                            if (j2 == 1) {
                                                j2 = bVar2.readLong();
                                                j = 16;
                                                if (j2 < 16) {
                                                }
                                            } else {
                                                j = 8;
                                            }
                                            long j3 = 5000;
                                            if (j2 > j3) {
                                                j2 = j3;
                                            }
                                            long j4 = j2 - j;
                                            if (j4 >= 8) {
                                                byte[] bArr7 = new byte[4];
                                                boolean z6 = false;
                                                boolean z7 = false;
                                                for (long j5 = 0; j5 < j4 / 4 && bVar2.read(bArr7) == 4; j5++) {
                                                    if (j5 != 1) {
                                                        if (Arrays.equals(bArr7, s)) {
                                                            z6 = true;
                                                        } else if (Arrays.equals(bArr7, t)) {
                                                            z7 = true;
                                                        }
                                                        if (z6 && z7) {
                                                            bVar2.close();
                                                            return 12;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception unused) {
                                        if (bVar2 != null) {
                                        }
                                        bVar4 = new b(bArr4);
                                        ByteOrder byteOrderX = x(bVar4);
                                        this.g = byteOrderX;
                                        bVar4.c = byteOrderX;
                                        s2 = bVar4.readShort();
                                        if (s2 != 20306) {
                                            z2 = true;
                                        } else {
                                            z2 = true;
                                        }
                                        bVar4.close();
                                        if (z2) {
                                            return 7;
                                        }
                                        try {
                                            bVar7 = new b(bArr4);
                                            try {
                                                ByteOrder byteOrderX2 = x(bVar7);
                                                this.g = byteOrderX2;
                                                bVar7.c = byteOrderX2;
                                                if (bVar7.readShort() == 85) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                bVar7.close();
                                            } catch (Exception unused2) {
                                                bVar6 = bVar7;
                                                if (bVar6 != null) {
                                                    bVar6.close();
                                                }
                                                z3 = false;
                                            } catch (Throwable th) {
                                                th = th;
                                                bVar5 = bVar7;
                                                if (bVar5 != null) {
                                                    bVar5.close();
                                                }
                                                throw th;
                                            }
                                        } catch (Exception unused3) {
                                            bVar6 = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bVar5 = null;
                                        }
                                        if (z3) {
                                            return 10;
                                        }
                                        i = 0;
                                        while (true) {
                                            bArr = w;
                                            if (i < bArr.length) {
                                                z4 = true;
                                                break;
                                            }
                                            if (bArr4[i] != bArr[i]) {
                                                z4 = false;
                                                break;
                                            }
                                            i++;
                                        }
                                        if (z4) {
                                            return 13;
                                        }
                                        i2 = 0;
                                        while (true) {
                                            bArr2 = A;
                                            if (i2 < bArr2.length) {
                                                i3 = 0;
                                                while (true) {
                                                    bArr3 = B;
                                                    if (i3 < bArr3.length) {
                                                        z5 = true;
                                                    } else {
                                                        if (bArr4[bArr2.length + i3 + 4] != bArr3[i3]) {
                                                            break;
                                                        }
                                                        i3++;
                                                    }
                                                    if (z5) {
                                                        return 14;
                                                    }
                                                    return 0;
                                                }
                                            }
                                            if (bArr4[i2] != bArr2[i2]) {
                                                break;
                                            }
                                            i2++;
                                        }
                                        z5 = false;
                                        if (z5) {
                                            return 14;
                                        }
                                        return 0;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bVar = bVar2;
                                        if (bVar != null) {
                                            bVar.close();
                                        }
                                        throw th;
                                    }
                                    ByteOrder byteOrderX3 = x(bVar4);
                                    this.g = byteOrderX3;
                                    bVar4.c = byteOrderX3;
                                    s2 = bVar4.readShort();
                                    if (s2 != 20306 || s2 == 21330) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    bVar4.close();
                                } catch (Exception unused4) {
                                    if (bVar4 != null) {
                                        bVar4.close();
                                    }
                                    z2 = false;
                                } catch (Throwable th4) {
                                    th = th4;
                                    bVar3 = bVar4;
                                    if (bVar3 != null) {
                                        bVar3.close();
                                    }
                                    throw th;
                                }
                                bVar4 = new b(bArr4);
                            } catch (Exception unused5) {
                                bVar4 = null;
                            } catch (Throwable th5) {
                                th = th5;
                                bVar3 = null;
                            }
                        } catch (Exception unused6) {
                            bVar2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            bVar = null;
                        }
                        bVar2.close();
                        if (z2) {
                            return 7;
                        }
                        bVar7 = new b(bArr4);
                        ByteOrder byteOrderX4 = x(bVar7);
                        this.g = byteOrderX4;
                        bVar7.c = byteOrderX4;
                        if (bVar7.readShort() == 85) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        bVar7.close();
                        if (z3) {
                            return 10;
                        }
                        i = 0;
                        while (true) {
                            bArr = w;
                            if (i < bArr.length) {
                                z4 = true;
                                break;
                            }
                            if (bArr4[i] != bArr[i]) {
                                z4 = false;
                                break;
                            }
                            i++;
                        }
                        if (z4) {
                            return 13;
                        }
                        i2 = 0;
                        while (true) {
                            bArr2 = A;
                            if (i2 < bArr2.length) {
                                i3 = 0;
                                while (true) {
                                    bArr3 = B;
                                    if (i3 < bArr3.length) {
                                        z5 = true;
                                    } else {
                                        if (bArr4[bArr2.length + i3 + 4] != bArr3[i3]) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    }
                                    if (z5) {
                                        return 14;
                                    }
                                    return 0;
                                }
                            }
                            if (bArr4[i2] != bArr2[i2]) {
                                break;
                                break;
                            }
                            i2++;
                        }
                        z5 = false;
                        if (z5) {
                            return 14;
                        }
                        return 0;
                    }
                }
                return 9;
            }
            i4++;
        }
    }

    public final void l(b bVar) throws Throwable {
        int i;
        int i2;
        o(bVar);
        HashMap<String, c>[] mapArr = this.e;
        c cVar = mapArr[1].get("MakerNote");
        if (cVar != null) {
            b bVar2 = new b(cVar.d);
            bVar2.c = this.g;
            byte[] bArr = u;
            byte[] bArr2 = new byte[bArr.length];
            bVar2.readFully(bArr2);
            bVar2.a(0L);
            byte[] bArr3 = v;
            byte[] bArr4 = new byte[bArr3.length];
            bVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                bVar2.a(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                bVar2.a(12L);
            }
            z(bVar2, 6);
            c cVar2 = mapArr[7].get("PreviewImageStart");
            c cVar3 = mapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", cVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = mapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.j(this.g);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                c cVarE = c.e(i5, this.g);
                c cVarE2 = c.e(i6, this.g);
                mapArr[0].put("ImageWidth", cVarE);
                mapArr[0].put("ImageLength", cVarE2);
            }
        }
    }

    public final void m(b bVar) throws Throwable {
        bVar.mark(0);
        bVar.c = ByteOrder.BIG_ENDIAN;
        byte[] bArr = w;
        bVar.skipBytes(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, y)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, z)) {
                    return;
                }
                if (Arrays.equals(bArr2, x)) {
                    byte[] bArr3 = new byte[i];
                    if (bVar.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr2));
                    }
                    int i3 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.j = i2;
                        y(0, bArr3);
                        E();
                        B(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                bVar.skipBytes(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void n(b bVar) throws Throwable {
        bVar.mark(0);
        bVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        bVar.a(i);
        bVar.read(bArr4);
        j(new b(bArr4), i, 5);
        bVar.a(i3);
        bVar.c = ByteOrder.BIG_ENDIAN;
        int i4 = bVar.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == G.a) {
                short s2 = bVar.readShort();
                short s3 = bVar.readShort();
                c cVarE = c.e(s2, this.g);
                c cVarE2 = c.e(s3, this.g);
                HashMap<String, c>[] mapArr = this.e;
                mapArr[0].put("ImageLength", cVarE);
                mapArr[0].put("ImageWidth", cVarE2);
                return;
            }
            bVar.skipBytes(unsignedShort2);
        }
    }

    public final void o(b bVar) throws Throwable {
        v(bVar, bVar.b.available());
        z(bVar, 0);
        D(bVar, 0);
        D(bVar, 5);
        D(bVar, 4);
        E();
        if (this.d == 8) {
            HashMap<String, c>[] mapArr = this.e;
            c cVar = mapArr[1].get("MakerNote");
            if (cVar != null) {
                b bVar2 = new b(cVar.d);
                bVar2.c = this.g;
                bVar2.a(6L);
                z(bVar2, 9);
                c cVar2 = mapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    mapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final void p(b bVar) throws Throwable {
        o(bVar);
        HashMap<String, c>[] mapArr = this.e;
        c cVar = mapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            j(new b(cVar.d), (int) cVar.c, 5);
        }
        c cVar2 = mapArr[0].get("ISO");
        c cVar3 = mapArr[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cVar2);
    }

    public final void q(b bVar) throws Throwable {
        bVar.mark(0);
        bVar.c = ByteOrder.LITTLE_ENDIAN;
        bVar.skipBytes(A.length);
        int i = bVar.readInt() + 8;
        int iSkipBytes = bVar.skipBytes(B.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = bVar.readInt();
                int i3 = iSkipBytes + 8;
                if (Arrays.equals(C, bArr)) {
                    byte[] bArr2 = new byte[i2];
                    if (bVar.read(bArr2) == i2) {
                        this.j = i3;
                        y(0, bArr2);
                        B(new b(bArr2));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                int i4 = i3 + i2;
                if (i4 == i) {
                    return;
                }
                if (i4 > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int iSkipBytes2 = bVar.skipBytes(i2);
                if (iSkipBytes2 != i2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                iSkipBytes = i3 + iSkipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void s(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iH = cVar.h(this.g);
        int iH2 = cVar2.h(this.g);
        if (this.d == 7) {
            iH += this.k;
        }
        int iMin = Math.min(iH2, bVar.d - iH);
        if (iH <= 0 || iMin <= 0) {
            return;
        }
        this.h = true;
        if (this.a == null && this.c == null && this.b == null) {
            bVar.skip(iH);
            bVar.read(new byte[iMin]);
        }
    }

    public final boolean t(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.h(this.g) <= 512 && cVar2.h(this.g) <= 512;
    }

    public final void u(InputStream inputStream) throws Throwable {
        boolean z2 = n;
        for (int i = 0; i < H.length; i++) {
            try {
                try {
                    this.e[i] = new HashMap<>();
                } catch (IOException e2) {
                    if (z2) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e2);
                    }
                    a();
                    if (!z2) {
                        return;
                    }
                }
            } catch (Throwable th) {
                a();
                if (z2) {
                    w();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.d = k(bufferedInputStream);
        b bVar = new b(bufferedInputStream);
        switch (this.d) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                o(bVar);
                break;
            case 4:
                j(bVar, 0, 0);
                a();
                if (z2) {
                    w();
                    return;
                }
                return;
            case 7:
                l(bVar);
                break;
            case 9:
                n(bVar);
                a();
                if (z2) {
                    w();
                    return;
                }
                return;
            case 10:
                p(bVar);
                a();
                if (z2) {
                    w();
                    return;
                }
                return;
            case 12:
                i(bVar);
                break;
            case 13:
                m(bVar);
                a();
                if (z2) {
                    w();
                    return;
                }
                return;
            case 14:
                q(bVar);
                a();
                if (z2) {
                    w();
                    return;
                }
                return;
        }
        bVar.a(this.j);
        B(bVar);
        a();
        if (!z2) {
            return;
        }
        w();
    }

    public final void v(b bVar, int i) throws IOException {
        ByteOrder byteOrderX = x(bVar);
        this.g = byteOrderX;
        bVar.c = byteOrderX;
        int unsignedShort = bVar.readUnsignedShort();
        int i2 = this.d;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i3 = bVar.readInt();
        if (i3 < 8 || i3 >= i) {
            throw new IOException(Yt.c(i3, "Invalid first Ifd offset: "));
        }
        int i4 = i3 - 8;
        if (i4 > 0 && bVar.skipBytes(i4) != i4) {
            throw new IOException(Yt.c(i4, "Couldn't jump to first Ifd: "));
        }
    }

    public final void w() throws Throwable {
        int i = 0;
        while (true) {
            HashMap<String, c>[] mapArr = this.e;
            if (i >= mapArr.length) {
                return;
            }
            mapArr[i].size();
            for (Map.Entry<String, c> entry : mapArr[i].entrySet()) {
                c value = entry.getValue();
                entry.getKey();
                value.toString();
                value.i(this.g);
            }
            i++;
        }
    }

    public final void y(int i, byte[] bArr) throws IOException {
        b bVar = new b(bArr);
        v(bVar, bArr.length);
        z(bVar, i);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:118:0x020b  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f4  */
    public final void z(b bVar, int i) throws IOException {
        boolean z2;
        HashMap<String, c>[] mapArr;
        int i2;
        long j;
        boolean z3;
        HashSet hashSet;
        short s2;
        int i3;
        HashSet hashSet2;
        int unsignedShort;
        long j2;
        int i4;
        int i5 = 5;
        Integer numValueOf = Integer.valueOf(bVar.e);
        HashSet hashSet3 = this.f;
        hashSet3.add(numValueOf);
        int i6 = bVar.e + 2;
        int i7 = bVar.d;
        if (i6 > i7) {
            return;
        }
        short s3 = bVar.readShort();
        if ((s3 * 12) + bVar.e > i7 || s3 <= 0) {
            return;
        }
        short s4 = 0;
        while (true) {
            z2 = n;
            mapArr = this.e;
            if (s4 >= s3) {
                break;
            }
            int unsignedShort2 = bVar.readUnsignedShort();
            int unsignedShort3 = bVar.readUnsignedShort();
            int i8 = bVar.readInt();
            int i9 = i7;
            long j3 = ((long) bVar.e) + 4;
            d dVar = J[i].get(Integer.valueOf(unsignedShort2));
            if (z2) {
                Integer numValueOf2 = Integer.valueOf(i);
                Integer numValueOf3 = Integer.valueOf(unsignedShort2);
                String str = dVar != null ? dVar.b : null;
                Integer numValueOf4 = Integer.valueOf(unsignedShort3);
                Integer numValueOf5 = Integer.valueOf(i8);
                Object[] objArr = new Object[i5];
                objArr[0] = numValueOf2;
                objArr[1] = numValueOf3;
                objArr[2] = str;
                objArr[3] = numValueOf4;
                objArr[4] = numValueOf5;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr);
            }
            if (dVar != null && unsignedShort3 > 0) {
                int[] iArr = E;
                if (unsignedShort3 < iArr.length) {
                    int i10 = dVar.c;
                    if (i10 != 7 && unsignedShort3 != 7 && i10 != unsignedShort3 && (i4 = dVar.d) != unsignedShort3 && (((i10 != 4 && i4 != 4) || unsignedShort3 != 3) && ((i10 != 9 && i4 != 9) || unsignedShort3 != 8))) {
                        if ((i10 != 12 && i4 != 12) || unsignedShort3 != 11) {
                            if (z2) {
                                String str2 = D[unsignedShort3];
                            }
                            i2 = unsignedShort3;
                            j = 0;
                            z3 = false;
                        }
                    }
                    if (unsignedShort3 == 7) {
                        unsignedShort3 = i10;
                    }
                    int i11 = unsignedShort3;
                    j = ((long) iArr[unsignedShort3]) * ((long) i8);
                    if (j < 0 || j > 2147483647L) {
                        i2 = i11;
                        z3 = false;
                    } else {
                        i2 = i11;
                        z3 = true;
                    }
                } else {
                    i2 = unsignedShort3;
                    j = 0;
                    z3 = false;
                }
            } else {
                i2 = unsignedShort3;
                j = 0;
                z3 = false;
            }
            if (z3) {
                if (j > 4) {
                    int i12 = bVar.readInt();
                    s2 = s4;
                    hashSet = hashSet3;
                    if (this.d == 7) {
                        if ("MakerNote".equals(dVar.b)) {
                            this.k = i12;
                        } else if (i == 6 && "ThumbnailImage".equals(dVar.b)) {
                            this.l = i12;
                            this.m = i8;
                            c cVarE = c.e(6, this.g);
                            c cVarB = c.b(this.l, this.g);
                            c cVarB2 = c.b(this.m, this.g);
                            mapArr[4].put("Compression", cVarE);
                            mapArr[4].put("JPEGInterchangeFormat", cVarB);
                            mapArr[4].put("JPEGInterchangeFormatLength", cVarB2);
                        }
                    }
                    long j4 = i12;
                    i3 = i9;
                    if (j4 + j <= i3) {
                        bVar.a(j4);
                    } else {
                        bVar.a(j3);
                        hashSet2 = hashSet;
                    }
                } else {
                    dVar = dVar;
                    hashSet = hashSet3;
                    s2 = s4;
                    z2 = z2;
                    i3 = i9;
                }
                Integer num = M.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            j2 = ((long) bVar.readInt()) & 4294967295L;
                        } else if (i2 == 8) {
                            unsignedShort = bVar.readShort();
                        } else if (i2 == 9 || i2 == 13) {
                            unsignedShort = bVar.readInt();
                        } else {
                            j2 = -1;
                        }
                        if (z2) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j2), dVar.b);
                        }
                        if (j2 > 0 || j2 >= i3) {
                            hashSet2 = hashSet;
                        } else {
                            hashSet2 = hashSet;
                            if (!hashSet2.contains(Integer.valueOf((int) j2))) {
                                bVar.a(j2);
                                z(bVar, num.intValue());
                            }
                        }
                        bVar.a(j3);
                    } else {
                        unsignedShort = bVar.readUnsignedShort();
                    }
                    j2 = unsignedShort;
                    if (z2) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(j2), dVar.b);
                    }
                    if (j2 > 0) {
                        hashSet2 = hashSet;
                    } else {
                        hashSet2 = hashSet;
                    }
                    bVar.a(j3);
                } else {
                    hashSet2 = hashSet;
                    d dVar2 = dVar;
                    int i13 = bVar.e + this.j;
                    byte[] bArr = new byte[(int) j];
                    bVar.readFully(bArr);
                    c cVar = new c(i13, i2, i8, bArr);
                    mapArr[i].put(dVar2.b, cVar);
                    String str3 = dVar2.b;
                    if ("DNGVersion".equals(str3)) {
                        this.d = 3;
                    }
                    if ((("Make".equals(str3) || "Model".equals(str3)) && cVar.i(this.g).contains("PENTAX")) || ("Compression".equals(str3) && cVar.h(this.g) == 65535)) {
                        this.d = 8;
                    }
                    if (bVar.e != j3) {
                        bVar.a(j3);
                    }
                }
                i7 = i3;
                hashSet3 = hashSet2;
                s3 = s3;
                s4 = (short) (s2 + 1);
                i5 = 5;
            } else {
                bVar.a(j3);
                hashSet2 = hashSet3;
                s2 = s4;
                i3 = i9;
            }
            i7 = i3;
            hashSet3 = hashSet2;
            s3 = s3;
            s4 = (short) (s2 + 1);
            i5 = 5;
        }
        int i14 = i7;
        HashSet hashSet4 = hashSet3;
        if (bVar.e + 4 <= i14) {
            int i15 = bVar.readInt();
            if (z2) {
                String.format("nextIfdOffset: %d", Integer.valueOf(i15));
            }
            long j5 = i15;
            if (j5 <= 0 || i15 >= i14 || hashSet4.contains(Integer.valueOf(i15))) {
                return;
            }
            bVar.a(j5);
            if (mapArr[4].isEmpty()) {
                z(bVar, 4);
            } else if (mapArr[5].isEmpty()) {
                z(bVar, 5);
            }
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class b extends InputStream implements DataInput {
        public static final ByteOrder f = ByteOrder.LITTLE_ENDIAN;
        public static final ByteOrder g = ByteOrder.BIG_ENDIAN;
        public final DataInputStream b;
        public ByteOrder c;
        public final int d;
        public int e;

        public b(InputStream inputStream) throws IOException {
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            this.c = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.b = dataInputStream;
            int iAvailable = dataInputStream.available();
            this.d = iAvailable;
            this.e = 0;
            dataInputStream.mark(iAvailable);
            this.c = byteOrder;
        }

        public final void a(long j) throws IOException {
            int i = this.e;
            if (i > j) {
                this.e = 0;
                DataInputStream dataInputStream = this.b;
                dataInputStream.reset();
                dataInputStream.mark(this.d);
            } else {
                j -= (long) i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.InputStream
        public final int available() {
            return this.b.available();
        }

        @Override // java.io.InputStream
        public final synchronized void mark(int i) {
            this.b.mark(i);
        }

        @Override // java.io.InputStream
        public final int read() {
            this.e++;
            return this.b.read();
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() {
            this.e++;
            return this.b.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() throws IOException {
            int i = this.e + 1;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int i2 = this.b.read();
            if (i2 >= 0) {
                return (byte) i2;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() {
            this.e += 2;
            return this.b.readChar();
        }

        @Override // java.io.DataInput
        public final double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public final float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.e + i2;
            this.e = i3;
            if (i3 > this.d) {
                throw new EOFException();
            }
            if (this.b.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public final int readInt() throws IOException {
            int i = this.e + 4;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            DataInputStream dataInputStream = this.b;
            int i2 = dataInputStream.read();
            int i3 = dataInputStream.read();
            int i4 = dataInputStream.read();
            int i5 = dataInputStream.read();
            if ((i2 | i3 | i4 | i5) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.c;
            if (byteOrder == f) {
                return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
            }
            if (byteOrder == g) {
                return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
            }
            throw new IOException("Invalid byte order: " + this.c);
        }

        @Override // java.io.DataInput
        public final String readLine() {
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() throws IOException {
            int i = this.e + 8;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            DataInputStream dataInputStream = this.b;
            int i2 = dataInputStream.read();
            int i3 = dataInputStream.read();
            int i4 = dataInputStream.read();
            int i5 = dataInputStream.read();
            int i6 = dataInputStream.read();
            int i7 = dataInputStream.read();
            int i8 = dataInputStream.read();
            int i9 = dataInputStream.read();
            if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.c;
            if (byteOrder == f) {
                return (((long) i9) << 56) + (((long) i8) << 48) + (((long) i7) << 40) + (((long) i6) << 32) + (((long) i5) << 24) + (((long) i4) << 16) + (((long) i3) << 8) + ((long) i2);
            }
            if (byteOrder == g) {
                return (((long) i2) << 56) + (((long) i3) << 48) + (((long) i4) << 40) + (((long) i5) << 32) + (((long) i6) << 24) + (((long) i7) << 16) + (((long) i8) << 8) + ((long) i9);
            }
            throw new IOException("Invalid byte order: " + this.c);
        }

        @Override // java.io.DataInput
        public final short readShort() throws IOException {
            int i = this.e + 2;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            DataInputStream dataInputStream = this.b;
            int i2 = dataInputStream.read();
            int i3 = dataInputStream.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.c;
            if (byteOrder == f) {
                return (short) ((i3 << 8) + i2);
            }
            if (byteOrder == g) {
                return (short) ((i2 << 8) + i3);
            }
            throw new IOException("Invalid byte order: " + this.c);
        }

        @Override // java.io.DataInput
        public final String readUTF() {
            this.e += 2;
            return this.b.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() {
            this.e++;
            return this.b.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() throws IOException {
            int i = this.e + 2;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            DataInputStream dataInputStream = this.b;
            int i2 = dataInputStream.read();
            int i3 = dataInputStream.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.c;
            if (byteOrder == f) {
                return (i3 << 8) + i2;
            }
            if (byteOrder == g) {
                return (i2 << 8) + i3;
            }
            throw new IOException("Invalid byte order: " + this.c);
        }

        @Override // java.io.DataInput
        public final int skipBytes(int i) {
            int iMin = Math.min(i, this.d - this.e);
            int iSkipBytes = 0;
            while (iSkipBytes < iMin) {
                iSkipBytes += this.b.skipBytes(iMin - iSkipBytes);
            }
            this.e += iSkipBytes;
            return iSkipBytes;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.b.read(bArr, i, i2);
            this.e += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) throws IOException {
            int length = this.e + bArr.length;
            this.e = length;
            if (length <= this.d) {
                if (this.b.read(bArr, 0, bArr.length) != bArr.length) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        public b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public static class d {
        public final int a;
        public final String b;
        public final int c;
        public final int d;

        public d(String str, int i, int i2) {
            this.b = str;
            this.a = i;
            this.c = i2;
            this.d = -1;
        }

        public d(int i, int i2, int i3, String str) {
            this.b = str;
            this.a = i;
            this.c = i2;
            this.d = i3;
        }
    }

    public Rd(ByteArrayInputStream byteArrayInputStream) throws Throwable {
        d[][] dVarArr = H;
        this.e = new HashMap[dVarArr.length];
        this.f = new HashSet(dVarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        this.a = null;
        this.c = null;
        this.b = null;
        u(byteArrayInputStream);
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    public class a extends MediaDataSource {
        public long b;
        public final /* synthetic */ b c;

        public a(b bVar) {
            this.c = bVar;
        }

        @Override // android.media.MediaDataSource
        public final long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public final int readAt(long j, byte[] bArr, int i, int i2) {
            if (i2 == 0) {
                return 0;
            }
            if (j < 0) {
                return -1;
            }
            try {
                long j2 = this.b;
                if (j2 != j) {
                    if (j2 >= 0 && j >= j2 + ((long) this.c.b.available())) {
                        return -1;
                    }
                    this.c.a(j);
                    this.b = j;
                }
                if (i2 > this.c.b.available()) {
                    i2 = this.c.b.available();
                }
                int i3 = this.c.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.b += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.b = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}
