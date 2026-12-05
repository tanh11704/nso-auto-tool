package defpackage;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Build;
import android.util.Rational;
import androidx.camera.core.c;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: ImageUtil.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ph {

    /* JADX INFO: compiled from: ImageUtil.java */
    public static final class a extends Exception {
        public a() {
            super("YuvImage failed to encode jpeg.");
        }
    }

    public static Rational a(int i, Rational rational) {
        return (i == 90 || i == 270) ? new Rational(rational.getDenominator(), rational.getNumerator()) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    public static byte[] b(c cVar, Rect rect, int i, int i2) throws a {
        if (cVar.getFormat() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + cVar.getFormat());
        }
        c.a aVar = cVar.f()[0];
        c.a aVar2 = cVar.f()[1];
        c.a aVar3 = cVar.f()[2];
        ByteBuffer byteBufferC = aVar.c();
        ByteBuffer byteBufferC2 = aVar2.c();
        ByteBuffer byteBufferC3 = aVar3.c();
        byteBufferC.rewind();
        byteBufferC2.rewind();
        byteBufferC3.rewind();
        int iRemaining = byteBufferC.remaining();
        byte[] bArr = new byte[((cVar.b() * cVar.c()) / 2) + iRemaining];
        int iC = 0;
        for (int i3 = 0; i3 < cVar.b(); i3++) {
            byteBufferC.get(bArr, iC, cVar.c());
            iC += cVar.c();
            byteBufferC.position(Math.min(iRemaining, aVar.a() + (byteBufferC.position() - cVar.c())));
        }
        int iB = cVar.b() / 2;
        int iC2 = cVar.c() / 2;
        int iA = aVar3.a();
        int iA2 = aVar2.a();
        int iB2 = aVar3.b();
        int iB3 = aVar2.b();
        byte[] bArr2 = new byte[iA];
        byte[] bArr3 = new byte[iA2];
        for (int i4 = 0; i4 < iB; i4++) {
            byteBufferC3.get(bArr2, 0, Math.min(iA, byteBufferC3.remaining()));
            byteBufferC2.get(bArr3, 0, Math.min(iA2, byteBufferC2.remaining()));
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < iC2; i7++) {
                int i8 = iC + 1;
                bArr[iC] = bArr2[i5];
                iC += 2;
                bArr[i8] = bArr3[i6];
                i5 += iB2;
                i6 += iB3;
            }
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, cVar.c(), cVar.b(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Td[] tdArr = Pd.c;
        Pd.a aVar4 = new Pd.a(ByteOrder.BIG_ENDIAN);
        String strValueOf = String.valueOf(1);
        ArrayList arrayList = aVar4.a;
        aVar4.c("Orientation", strValueOf, arrayList);
        aVar4.c("XResolution", "72/1", arrayList);
        aVar4.c("YResolution", "72/1", arrayList);
        aVar4.c("ResolutionUnit", String.valueOf(2), arrayList);
        aVar4.c("YCbCrPositioning", String.valueOf(1), arrayList);
        aVar4.c("Make", Build.MANUFACTURER, arrayList);
        aVar4.c("Model", Build.MODEL, arrayList);
        if (cVar.i() != null) {
            cVar.i().a(aVar4);
        }
        aVar4.d(i2);
        aVar4.c("ImageWidth", String.valueOf(cVar.c()), arrayList);
        aVar4.c("ImageLength", String.valueOf(cVar.b()), arrayList);
        ArrayList list = Collections.list(new Qd(aVar4));
        if (!((Map) list.get(1)).isEmpty()) {
            aVar4.b("ExposureProgram", String.valueOf(0), list);
            aVar4.b("ExifVersion", "0230", list);
            aVar4.b("ComponentsConfiguration", "1,2,3,0", list);
            aVar4.b("MeteringMode", String.valueOf(0), list);
            aVar4.b("LightSource", String.valueOf(0), list);
            aVar4.b("FlashpixVersion", "0100", list);
            aVar4.b("FocalPlaneResolutionUnit", String.valueOf(2), list);
            aVar4.b("FileSource", String.valueOf(3), list);
            aVar4.b("SceneType", String.valueOf(1), list);
            aVar4.b("CustomRendered", String.valueOf(0), list);
            aVar4.b("SceneCaptureType", String.valueOf(0), list);
            aVar4.b("Contrast", String.valueOf(0), list);
            aVar4.b("Saturation", String.valueOf(0), list);
            aVar4.b("Sharpness", String.valueOf(0), list);
        }
        if (!((Map) list.get(2)).isEmpty()) {
            aVar4.b("GPSVersionID", "2300", list);
            aVar4.b("GPSSpeedRef", "K", list);
            aVar4.b("GPSTrackRef", "T", list);
            aVar4.b("GPSImgDirectionRef", "T", list);
            aVar4.b("GPSDestBearingRef", "T", list);
            aVar4.b("GPSDestDistanceRef", "K", list);
        }
        if (yuvImage.compressToJpeg(rect == null ? new Rect(0, 0, cVar.c(), cVar.b()) : rect, i, new Sd(byteArrayOutputStream, new Pd(aVar4.b, list)))) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new a();
    }
}
