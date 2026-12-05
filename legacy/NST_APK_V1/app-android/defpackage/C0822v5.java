package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: v5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraCaptureResult.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0822v5 implements InterfaceC0751t6 {
    public final C0381iv a;
    public final CaptureResult b;

    public C0822v5(C0381iv c0381iv, CaptureResult captureResult) {
        this.a = c0381iv;
        this.b = captureResult;
    }

    @Override // defpackage.InterfaceC0751t6
    public final void a(Pd.a aVar) {
        String strValueOf;
        Integer num;
        P5.d(this, aVar);
        Rect rect = (Rect) this.b.get(CaptureResult.SCALER_CROP_REGION);
        ArrayList arrayList = aVar.a;
        if (rect != null) {
            aVar.c("ImageWidth", String.valueOf(rect.width()), arrayList);
            aVar.c("ImageLength", String.valueOf(rect.height()), arrayList);
        }
        try {
            Integer num2 = (Integer) this.b.get(CaptureResult.JPEG_ORIENTATION);
            if (num2 != null) {
                aVar.d(num2.intValue());
            }
        } catch (BufferUnderflowException unused) {
            C0622pk.g("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l = (Long) this.b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l != null) {
            double dLongValue = l.longValue();
            double nanos = TimeUnit.SECONDS.toNanos(1L);
            Double.isNaN(dLongValue);
            Double.isNaN(nanos);
            aVar.c("ExposureTime", String.valueOf(dLongValue / nanos), arrayList);
        }
        Float f = (Float) this.b.get(CaptureResult.LENS_APERTURE);
        if (f != null) {
            aVar.c("FNumber", String.valueOf(f.floatValue()), arrayList);
        }
        Integer numValueOf = (Integer) this.b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (Build.VERSION.SDK_INT >= 24 && (num = (Integer) this.b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num.intValue() / 100.0f)));
            }
            int iIntValue = numValueOf.intValue();
            aVar.c("SensitivityType", String.valueOf(3), arrayList);
            aVar.c("PhotographicSensitivity", String.valueOf(Math.min(65535, iIntValue)), arrayList);
        }
        Float f2 = (Float) this.b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f2 != null) {
            aVar.c("FocalLength", ((long) (f2.floatValue() * 1000.0f)) + "/1000", arrayList);
        }
        Integer num3 = (Integer) this.b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            int iS = P5.s(num3.intValue() == 0 ? 2 : 1);
            if (iS != 0) {
                strValueOf = iS != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            aVar.c("WhiteBalance", strValueOf, arrayList);
        }
    }

    @Override // defpackage.InterfaceC0751t6
    public final C0381iv b() {
        return this.a;
    }

    @Override // defpackage.InterfaceC0751t6
    public final EnumC0644q6 c() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AE_STATE);
        EnumC0644q6 enumC0644q6 = EnumC0644q6.UNKNOWN;
        if (num == null) {
            return enumC0644q6;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC0644q6.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return EnumC0644q6.CONVERGED;
            }
            if (iIntValue == 3) {
                return EnumC0644q6.LOCKED;
            }
            if (iIntValue == 4) {
                return EnumC0644q6.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                C0622pk.b("C2CameraCaptureResult", "Undefined ae state: " + num);
                return enumC0644q6;
            }
        }
        return EnumC0644q6.SEARCHING;
    }

    @Override // defpackage.InterfaceC0751t6
    public final EnumC0715s6 d() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AWB_STATE);
        EnumC0715s6 enumC0715s6 = EnumC0715s6.UNKNOWN;
        if (num == null) {
            return enumC0715s6;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC0715s6.INACTIVE;
        }
        if (iIntValue == 1) {
            return EnumC0715s6.METERING;
        }
        if (iIntValue == 2) {
            return EnumC0715s6.CONVERGED;
        }
        if (iIntValue == 3) {
            return EnumC0715s6.LOCKED;
        }
        C0622pk.b("C2CameraCaptureResult", "Undefined awb state: " + num);
        return enumC0715s6;
    }

    @Override // defpackage.InterfaceC0751t6
    public final int e() {
        Integer num = (Integer) this.b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return 1;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return 2;
        }
        if (iIntValue == 2) {
            return 3;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return 4;
        }
        C0622pk.b("C2CameraCaptureResult", "Undefined flash state: " + num);
        return 1;
    }

    @Override // defpackage.InterfaceC0751t6
    public final CaptureResult f() {
        return this.b;
    }

    @Override // defpackage.InterfaceC0751t6
    public final EnumC0679r6 g() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AF_STATE);
        EnumC0679r6 enumC0679r6 = EnumC0679r6.UNKNOWN;
        if (num == null) {
            return enumC0679r6;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC0679r6.INACTIVE;
            case 1:
            case 3:
                return EnumC0679r6.SCANNING;
            case 2:
                return EnumC0679r6.PASSIVE_FOCUSED;
            case 4:
                return EnumC0679r6.LOCKED_FOCUSED;
            case 5:
                return EnumC0679r6.LOCKED_NOT_FOCUSED;
            case 6:
                return EnumC0679r6.PASSIVE_NOT_FOCUSED;
            default:
                C0622pk.b("C2CameraCaptureResult", "Undefined af state: " + num);
                return enumC0679r6;
        }
    }

    @Override // defpackage.InterfaceC0751t6
    public final long getTimestamp() {
        Long l = (Long) this.b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    public final int h() {
        Integer num = (Integer) this.b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return 1;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return 3;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return 4;
            }
            if (iIntValue != 5) {
                C0622pk.b("C2CameraCaptureResult", "Undefined af mode: " + num);
                return 1;
            }
        }
        return 2;
    }
}
