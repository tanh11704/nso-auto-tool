package defpackage;

import android.location.Location;
import android.util.Log;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import ru.playsoftware.j2meloader.BuildConfig;

/* JADX INFO: compiled from: Exif.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Nd {
    public static final a b = new a();
    public static final b c = new b();
    public static final c d = new c();
    public static final List<String> e = Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    public static final List<String> f = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");
    public final Rd a;

    /* JADX INFO: compiled from: Exif.java */
    public class a extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        public final SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    public class b extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        public final SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    public class c extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        public final SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    public Nd(Rd rd) {
        this.a = rd;
    }

    public final void a(Nd nd) {
        ArrayList<String> arrayList = new ArrayList(e);
        arrayList.removeAll(f);
        for (String str : arrayList) {
            String strF = this.a.f(str);
            Rd rd = nd.a;
            String strF2 = rd.f(str);
            if (strF != null && strF != strF2 && !strF.equals(strF2)) {
                rd.A(str, strF);
            }
        }
    }

    public final int b() {
        switch (this.a.g(0, "Orientation")) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public final void c(int i) {
        int i2 = i % 90;
        Rd rd = this.a;
        if (i2 != 0) {
            Locale locale = Locale.US;
            C0622pk.g("Nd", "Can only rotate in right angles (eg. 0, 90, 180, 270). " + i + " is unsupported.");
            rd.A("Orientation", String.valueOf(0));
            return;
        }
        int i3 = i % BuildConfig.GAME_SCREEN_HEIGHT;
        int iG = rd.g(0, "Orientation");
        while (i3 < 0) {
            i3 += 90;
            switch (iG) {
                case 2:
                    iG = 5;
                    break;
                case 3:
                case 8:
                    iG = 6;
                    break;
                case 4:
                    iG = 7;
                    break;
                case 5:
                    iG = 4;
                    break;
                case 6:
                    iG = 1;
                    break;
                case 7:
                    iG = 2;
                    break;
                default:
                    iG = 8;
                    break;
            }
        }
        while (i3 > 0) {
            i3 -= 90;
            switch (iG) {
                case 2:
                    iG = 7;
                    break;
                case 3:
                    iG = 8;
                    break;
                case 4:
                    iG = 5;
                    break;
                case 5:
                    iG = 2;
                    break;
                case 6:
                    iG = 3;
                    break;
                case 7:
                    iG = 4;
                    break;
                case 8:
                    iG = 1;
                    break;
                default:
                    iG = 6;
                    break;
            }
        }
        rd.A("Orientation", String.valueOf(iG));
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [long] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v4, types: [android.location.Location] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object[]] */
    public final String toString() {
        double[] dArr;
        double d2;
        double dG;
        ?? r25;
        long time;
        ?? r12;
        long time2;
        Integer num;
        Integer num2;
        Integer num3;
        Boolean bool;
        byte b2;
        ?? r14;
        long time3;
        Locale locale = Locale.ENGLISH;
        Rd rd = this.a;
        Integer numValueOf = Integer.valueOf(rd.g(0, "ImageWidth"));
        Integer numValueOf2 = Integer.valueOf(rd.g(0, "ImageLength"));
        Integer numValueOf3 = Integer.valueOf(b());
        int iG = rd.g(0, "Orientation");
        Boolean boolValueOf = Boolean.valueOf(iG == 4 || iG == 5 || iG == 7);
        ?? ValueOf = Boolean.valueOf(rd.g(0, "Orientation") == 2);
        String strF = rd.f("GPSProcessingMethod");
        String strF2 = rd.f("GPSLatitude");
        String strF3 = rd.f("GPSLatitudeRef");
        String strF4 = rd.f("GPSLongitude");
        String strF5 = rd.f("GPSLongitudeRef");
        if (strF2 == null || strF3 == null || strF4 == null || strF5 == null) {
            dArr = null;
        } else {
            try {
                dArr = new double[]{Rd.d(strF2, strF3), Rd.d(strF4, strF5)};
            } catch (IllegalArgumentException unused) {
                Log.w("ExifInterface", "Latitude/longitude values are not parsable. ".concat("latValue=" + strF2 + ", latRef=" + strF3 + ", lngValue=" + strF4 + ", lngRef=" + strF5));
                dArr = null;
            }
        }
        Rd.c cVarH = rd.h("GPSAltitude");
        double dG2 = -1.0d;
        if (cVarH != null) {
            try {
                dG2 = cVarH.g(rd.g);
            } catch (NumberFormatException unused2) {
            }
        }
        int iG2 = rd.g(-1, "GPSAltitudeRef");
        if (dG2 < 0.0d || iG2 < 0) {
            d2 = 0.0d;
        } else {
            double d3 = iG2 == 1 ? -1 : 1;
            Double.isNaN(d3);
            d2 = dG2 * d3;
        }
        Rd.c cVarH2 = rd.h("GPSSpeed");
        if (cVarH2 == null) {
            dG = 0.0d;
        } else {
            try {
                dG = cVarH2.g(rd.g);
            } catch (NumberFormatException unused3) {
                dG = 0.0d;
            }
        }
        String strF6 = rd.f("GPSSpeedRef");
        if (strF6 == null) {
            strF6 = "K";
        }
        String strF7 = rd.f("GPSDateStamp");
        String strF8 = rd.f("GPSTimeStamp");
        c cVar = d;
        long j = -1;
        ?? r13 = ValueOf;
        if (strF7 == null && strF8 == null) {
            r25 = r13;
            r12 = -1;
        } else {
            try {
                if (strF8 == null) {
                    time2 = b.get().parse(strF7).getTime();
                } else if (strF7 == null) {
                    time2 = c.get().parse(strF8).getTime();
                } else {
                    r25 = ValueOf;
                    String str = strF7 + " " + strF8;
                    if (str == null) {
                        time = -1;
                    } else {
                        try {
                            time = cVar.get().parse(str).getTime();
                        } catch (ParseException unused4) {
                            time = -1;
                        }
                    }
                    r12 = time;
                }
                long j2 = time2;
                r25 = ValueOf;
                ValueOf = j2;
                r12 = ValueOf;
            } catch (ParseException unused5) {
                r13 = ValueOf;
                r25 = r13;
                r12 = -1;
            }
        }
        if (dArr == null) {
            bool = boolValueOf;
            num2 = numValueOf3;
            r14 = 0;
            num3 = numValueOf;
            num = numValueOf2;
        } else {
            if (strF == null) {
                strF = "Nd";
            }
            num = numValueOf2;
            num2 = numValueOf3;
            ?? location = new Location(strF);
            location.setLatitude(dArr[0]);
            num3 = numValueOf;
            bool = boolValueOf;
            location.setLongitude(dArr[1]);
            if (d2 != 0.0d) {
                location.setAltitude(d2);
            }
            if (dG != 0.0d) {
                int iHashCode = strF6.hashCode();
                if (iHashCode != 75) {
                    if (iHashCode != 77) {
                        if (iHashCode == 78 && strF6.equals("N")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                    } else if (strF6.equals("M")) {
                        b2 = 0;
                    } else {
                        b2 = -1;
                    }
                } else if (strF6.equals("K")) {
                    b2 = 2;
                } else {
                    b2 = -1;
                }
                if (b2 != 0) {
                    dG *= b2 != 1 ? 0.621371d : 1.15078d;
                }
                location.setSpeed((float) (dG / 2.23694d));
            }
            r14 = location;
            if (r12 != -1) {
                location.setTime(r12);
                r14 = location;
            }
        }
        String strF9 = rd.f("DateTimeOriginal");
        if (strF9 == null) {
            time3 = -1;
        } else {
            try {
                time3 = cVar.get().parse(strF9).getTime();
            } catch (ParseException unused6) {
                time3 = -1;
            }
        }
        if (time3 != -1) {
            String strF10 = rd.f("SubSecTimeOriginal");
            if (strF10 != null) {
                try {
                    long j3 = Long.parseLong(strF10);
                    while (j3 > 1000) {
                        j3 /= 10;
                    }
                    time3 += j3;
                } catch (NumberFormatException unused7) {
                }
            }
            j = time3;
        }
        return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", new Object[]{num3, num, num2, bool, r25, r14, Long.valueOf(j), rd.f("ImageDescription")});
    }
}
