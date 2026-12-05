package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: renamed from: su, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SupportedSurfaceCombination.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0739su {
    public final String g;
    public final InterfaceC0750t5 h;
    public final K6 i;
    public final C0646q8 j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public C0534n4 q;
    public final C0829vc s;
    public final Pc v;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final C0509mf t = new C0509mf();
    public final V1 u = new V1(9);

    /* JADX INFO: renamed from: su$a */
    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    public static class a {
        public static Size[] a(StreamConfigurationMap streamConfigurationMap, int i) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i);
        }
    }

    /* JADX INFO: renamed from: su$b */
    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    public static abstract class b {
        public abstract int a();

        public abstract int b();
    }

    public C0739su(Context context, String str, C0645q7 c0645q7, InterfaceC0750t5 interfaceC0750t5) throws D7 {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object objSingletonList;
        long[] jArr;
        boolean z = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        str.getClass();
        this.g = str;
        interfaceC0750t5.getClass();
        this.h = interfaceC0750t5;
        this.j = new C0646q8(3);
        this.s = C0829vc.b(context);
        try {
            K6 k6B = c0645q7.b(str);
            this.i = k6B;
            Integer num = (Integer) k6B.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.k = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) k6B.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 3) {
                        this.l = true;
                    } else if (i == 6) {
                        this.m = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i == 16) {
                        this.p = true;
                    }
                }
            }
            Pc pc = new Pc(this.i);
            this.v = pc;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            C0775tu c0775tu = new C0775tu();
            C0775tu c0775tuA = Yt.a(1, 6, c0775tu, arrayList4, c0775tu);
            C0775tu c0775tuA2 = Yt.a(3, 6, c0775tuA, arrayList4, c0775tuA);
            C0775tu c0775tuA3 = Yt.a(2, 6, c0775tuA2, arrayList4, c0775tuA2);
            Wn.j(1, 3, c0775tuA3, 3, 6);
            C0775tu c0775tuB = Yt.b(arrayList4, c0775tuA3);
            Wn.j(2, 3, c0775tuB, 3, 6);
            C0775tu c0775tuB2 = Yt.b(arrayList4, c0775tuB);
            Wn.j(1, 3, c0775tuB2, 1, 3);
            C0775tu c0775tuB3 = Yt.b(arrayList4, c0775tuB2);
            Wn.j(1, 3, c0775tuB3, 2, 3);
            C0775tu c0775tuB4 = Yt.b(arrayList4, c0775tuB3);
            Wn.j(1, 3, c0775tuB4, 2, 3);
            c0775tuB4.a(AbstractC0811uu.a(3, 6));
            arrayList4.add(c0775tuB4);
            arrayList3.addAll(arrayList4);
            int i2 = this.k;
            if (i2 == 0 || i2 == 1 || i2 == 3) {
                ArrayList arrayList5 = new ArrayList();
                C0775tu c0775tu2 = new C0775tu();
                Wn.j(1, 3, c0775tu2, 1, 5);
                C0775tu c0775tuB5 = Yt.b(arrayList5, c0775tu2);
                Wn.j(1, 3, c0775tuB5, 2, 5);
                C0775tu c0775tuB6 = Yt.b(arrayList5, c0775tuB5);
                Wn.j(2, 3, c0775tuB6, 2, 5);
                C0775tu c0775tuB7 = Yt.b(arrayList5, c0775tuB6);
                Wn.j(1, 3, c0775tuB7, 1, 5);
                C0775tu c0775tuA4 = Yt.a(3, 5, c0775tuB7, arrayList5, c0775tuB7);
                Wn.j(1, 3, c0775tuA4, 2, 5);
                C0775tu c0775tuA5 = Yt.a(3, 5, c0775tuA4, arrayList5, c0775tuA4);
                Wn.j(2, 3, c0775tuA5, 2, 3);
                c0775tuA5.a(AbstractC0811uu.a(3, 6));
                arrayList5.add(c0775tuA5);
                arrayList3.addAll(arrayList5);
            }
            if (i2 == 1 || i2 == 3) {
                ArrayList arrayList6 = new ArrayList();
                C0775tu c0775tu3 = new C0775tu();
                Wn.j(1, 3, c0775tu3, 1, 6);
                C0775tu c0775tuB8 = Yt.b(arrayList6, c0775tu3);
                Wn.j(1, 3, c0775tuB8, 2, 6);
                C0775tu c0775tuB9 = Yt.b(arrayList6, c0775tuB8);
                Wn.j(2, 3, c0775tuB9, 2, 6);
                C0775tu c0775tuB10 = Yt.b(arrayList6, c0775tuB9);
                Wn.j(1, 3, c0775tuB10, 1, 3);
                C0775tu c0775tuA6 = Yt.a(3, 6, c0775tuB10, arrayList6, c0775tuB10);
                Wn.j(2, 1, c0775tuA6, 1, 3);
                C0775tu c0775tuA7 = Yt.a(2, 6, c0775tuA6, arrayList6, c0775tuA6);
                Wn.j(2, 1, c0775tuA7, 2, 3);
                c0775tuA7.a(AbstractC0811uu.a(2, 6));
                arrayList6.add(c0775tuA7);
                arrayList3.addAll(arrayList6);
            }
            if (this.l) {
                ArrayList arrayList7 = new ArrayList();
                C0775tu c0775tu4 = new C0775tu();
                C0775tu c0775tuA8 = Yt.a(4, 6, c0775tu4, arrayList7, c0775tu4);
                Wn.j(1, 3, c0775tuA8, 4, 6);
                C0775tu c0775tuB11 = Yt.b(arrayList7, c0775tuA8);
                Wn.j(2, 3, c0775tuB11, 4, 6);
                C0775tu c0775tuB12 = Yt.b(arrayList7, c0775tuB11);
                Wn.j(1, 3, c0775tuB12, 1, 3);
                C0775tu c0775tuA9 = Yt.a(4, 6, c0775tuB12, arrayList7, c0775tuB12);
                Wn.j(1, 3, c0775tuA9, 2, 3);
                C0775tu c0775tuA10 = Yt.a(4, 6, c0775tuA9, arrayList7, c0775tuA9);
                Wn.j(2, 3, c0775tuA10, 2, 3);
                C0775tu c0775tuA11 = Yt.a(4, 6, c0775tuA10, arrayList7, c0775tuA10);
                Wn.j(1, 3, c0775tuA11, 3, 6);
                C0775tu c0775tuA12 = Yt.a(4, 6, c0775tuA11, arrayList7, c0775tuA11);
                Wn.j(2, 3, c0775tuA12, 3, 6);
                c0775tuA12.a(AbstractC0811uu.a(4, 6));
                arrayList7.add(c0775tuA12);
                arrayList3.addAll(arrayList7);
            }
            if (this.m && i2 == 0) {
                ArrayList arrayList8 = new ArrayList();
                C0775tu c0775tu5 = new C0775tu();
                Wn.j(1, 3, c0775tu5, 1, 6);
                C0775tu c0775tuB13 = Yt.b(arrayList8, c0775tu5);
                Wn.j(1, 3, c0775tuB13, 2, 6);
                C0775tu c0775tuB14 = Yt.b(arrayList8, c0775tuB13);
                Wn.j(2, 3, c0775tuB14, 2, 6);
                arrayList8.add(c0775tuB14);
                arrayList3.addAll(arrayList8);
            }
            if (i2 == 3) {
                ArrayList arrayList9 = new ArrayList();
                C0775tu c0775tu6 = new C0775tu();
                Wn.j(1, 3, c0775tu6, 1, 1);
                Wn.j(2, 6, c0775tu6, 4, 6);
                C0775tu c0775tuB15 = Yt.b(arrayList9, c0775tu6);
                Wn.j(1, 3, c0775tuB15, 1, 1);
                Wn.j(3, 6, c0775tuB15, 4, 6);
                arrayList9.add(c0775tuB15);
                arrayList3.addAll(arrayList9);
            }
            ArrayList arrayList10 = this.a;
            arrayList10.addAll(arrayList3);
            if (((C0294ge) this.j.c) == null) {
                objSingletonList = new ArrayList();
            } else {
                C0775tu c0775tu7 = C0294ge.a;
                String str2 = Build.DEVICE;
                boolean z2 = "heroqltevzw".equalsIgnoreCase(str2) || "heroqltetmo".equalsIgnoreCase(str2);
                C0775tu c0775tu8 = C0294ge.a;
                if (z2) {
                    arrayList2 = new ArrayList();
                    if (this.g.equals("1")) {
                        objSingletonList = arrayList2;
                        arrayList2.add(c0775tu8);
                        objSingletonList = arrayList2;
                    }
                } else {
                    String str3 = Build.BRAND;
                    if (!"samsung".equalsIgnoreCase(str3) ? false : C0294ge.d.contains(Build.MODEL.toUpperCase(Locale.US))) {
                        arrayList = new ArrayList();
                        if (i2 == 0) {
                            objSingletonList = arrayList;
                            arrayList.add(c0775tu8);
                            arrayList.add(C0294ge.b);
                            objSingletonList = arrayList;
                        }
                    } else {
                        objSingletonList = !"google".equalsIgnoreCase(str3) ? false : C0294ge.e.contains(Build.MODEL.toUpperCase(Locale.US)) ? Collections.singletonList(C0294ge.c) : Collections.emptyList();
                    }
                }
            }
            objSingletonList = arrayList;
            objSingletonList = arrayList2;
            arrayList10.addAll(objSingletonList);
            if (this.p) {
                ArrayList arrayList11 = new ArrayList();
                C0775tu c0775tu9 = new C0775tu();
                Wn.j(2, 7, c0775tu9, 1, 3);
                C0775tu c0775tuA13 = Yt.a(1, 5, c0775tu9, arrayList11, c0775tu9);
                Wn.j(3, 7, c0775tuA13, 1, 3);
                C0775tu c0775tuA14 = Yt.a(1, 5, c0775tuA13, arrayList11, c0775tuA13);
                Wn.j(4, 7, c0775tuA14, 1, 3);
                C0775tu c0775tuA15 = Yt.a(1, 5, c0775tuA14, arrayList11, c0775tuA14);
                Wn.j(2, 7, c0775tuA15, 1, 3);
                C0775tu c0775tuA16 = Yt.a(3, 6, c0775tuA15, arrayList11, c0775tuA15);
                Wn.j(3, 7, c0775tuA16, 1, 3);
                C0775tu c0775tuA17 = Yt.a(3, 6, c0775tuA16, arrayList11, c0775tuA16);
                Wn.j(4, 7, c0775tuA17, 1, 3);
                C0775tu c0775tuA18 = Yt.a(3, 6, c0775tuA17, arrayList11, c0775tuA17);
                Wn.j(2, 7, c0775tuA18, 1, 3);
                C0775tu c0775tuA19 = Yt.a(2, 6, c0775tuA18, arrayList11, c0775tuA18);
                Wn.j(3, 7, c0775tuA19, 1, 3);
                C0775tu c0775tuA20 = Yt.a(2, 6, c0775tuA19, arrayList11, c0775tuA19);
                Wn.j(4, 7, c0775tuA20, 1, 3);
                C0775tu c0775tuA21 = Yt.a(2, 6, c0775tuA20, arrayList11, c0775tuA20);
                Wn.j(2, 7, c0775tuA21, 1, 3);
                C0775tu c0775tuA22 = Yt.a(4, 6, c0775tuA21, arrayList11, c0775tuA21);
                Wn.j(3, 7, c0775tuA22, 1, 3);
                C0775tu c0775tuA23 = Yt.a(4, 6, c0775tuA22, arrayList11, c0775tuA22);
                Wn.j(4, 7, c0775tuA23, 1, 3);
                c0775tuA23.a(AbstractC0811uu.a(4, 6));
                arrayList11.add(c0775tuA23);
                this.b.addAll(arrayList11);
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.n = zHasSystemFeature;
            if (zHasSystemFeature) {
                ArrayList arrayList12 = new ArrayList();
                C0775tu c0775tu10 = new C0775tu();
                C0775tu c0775tuA24 = Yt.a(2, 4, c0775tu10, arrayList12, c0775tu10);
                C0775tu c0775tuA25 = Yt.a(1, 4, c0775tuA24, arrayList12, c0775tuA24);
                C0775tu c0775tuA26 = Yt.a(3, 4, c0775tuA25, arrayList12, c0775tuA25);
                Wn.j(2, 2, c0775tuA26, 3, 4);
                C0775tu c0775tuB16 = Yt.b(arrayList12, c0775tuA26);
                Wn.j(1, 2, c0775tuB16, 3, 4);
                C0775tu c0775tuB17 = Yt.b(arrayList12, c0775tuB16);
                Wn.j(2, 2, c0775tuB17, 2, 4);
                C0775tu c0775tuB18 = Yt.b(arrayList12, c0775tuB17);
                Wn.j(2, 2, c0775tuB18, 1, 4);
                C0775tu c0775tuB19 = Yt.b(arrayList12, c0775tuB18);
                Wn.j(1, 2, c0775tuB19, 2, 4);
                C0775tu c0775tuB20 = Yt.b(arrayList12, c0775tuB19);
                Wn.j(1, 2, c0775tuB20, 1, 4);
                arrayList12.add(c0775tuB20);
                this.c.addAll(arrayList12);
            }
            if (pc.c) {
                ArrayList arrayList13 = new ArrayList();
                C0775tu c0775tu11 = new C0775tu();
                C0775tu c0775tuA27 = Yt.a(1, 6, c0775tu11, arrayList13, c0775tu11);
                C0775tu c0775tuA28 = Yt.a(2, 6, c0775tuA27, arrayList13, c0775tuA27);
                Wn.j(1, 3, c0775tuA28, 3, 6);
                C0775tu c0775tuB21 = Yt.b(arrayList13, c0775tuA28);
                Wn.j(1, 3, c0775tuB21, 2, 6);
                C0775tu c0775tuB22 = Yt.b(arrayList13, c0775tuB21);
                Wn.j(2, 3, c0775tuB22, 2, 6);
                C0775tu c0775tuB23 = Yt.b(arrayList13, c0775tuB22);
                Wn.j(1, 3, c0775tuB23, 1, 5);
                C0775tu c0775tuB24 = Yt.b(arrayList13, c0775tuB23);
                Wn.j(1, 3, c0775tuB24, 1, 5);
                C0775tu c0775tuA29 = Yt.a(2, 5, c0775tuB24, arrayList13, c0775tuB24);
                Wn.j(1, 3, c0775tuA29, 1, 5);
                c0775tuA29.a(AbstractC0811uu.a(3, 5));
                arrayList13.add(c0775tuA29);
                this.e.addAll(arrayList13);
            }
            K6 k6 = this.i;
            S3 s3 = Mt.a;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 33 && (jArr = (long[]) k6.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) != null && jArr.length != 0) {
                z = true;
            }
            this.o = z;
            if (z && i3 >= 33) {
                ArrayList arrayList14 = new ArrayList();
                C0775tu c0775tu12 = new C0775tu();
                c0775tu12.a(new C0320h4(1, 4, 4L));
                C0775tu c0775tuB25 = Yt.b(arrayList14, c0775tu12);
                c0775tuB25.a(new C0320h4(2, 4, 4L));
                C0775tu c0775tuB26 = Yt.b(arrayList14, c0775tuB25);
                c0775tuB26.a(new C0320h4(1, 5, 3L));
                C0775tu c0775tuB27 = Yt.b(arrayList14, c0775tuB26);
                c0775tuB27.a(new C0320h4(2, 5, 3L));
                C0775tu c0775tuB28 = Yt.b(arrayList14, c0775tuB27);
                c0775tuB28.a(new C0320h4(3, 6, 2L));
                C0775tu c0775tuB29 = Yt.b(arrayList14, c0775tuB28);
                c0775tuB29.a(new C0320h4(2, 6, 2L));
                C0775tu c0775tuB30 = Yt.b(arrayList14, c0775tuB29);
                c0775tuB30.a(new C0320h4(1, 3, 1L));
                c0775tuB30.a(new C0320h4(3, 6, 2L));
                C0775tu c0775tuB31 = Yt.b(arrayList14, c0775tuB30);
                c0775tuB31.a(new C0320h4(1, 3, 1L));
                c0775tuB31.a(new C0320h4(2, 6, 2L));
                C0775tu c0775tuB32 = Yt.b(arrayList14, c0775tuB31);
                c0775tuB32.a(new C0320h4(1, 3, 1L));
                c0775tuB32.a(new C0320h4(1, 5, 3L));
                C0775tu c0775tuB33 = Yt.b(arrayList14, c0775tuB32);
                c0775tuB33.a(new C0320h4(1, 3, 1L));
                c0775tuB33.a(new C0320h4(2, 5, 3L));
                C0775tu c0775tuB34 = Yt.b(arrayList14, c0775tuB33);
                c0775tuB34.a(new C0320h4(1, 3, 1L));
                c0775tuB34.a(new C0320h4(2, 3, 1L));
                C0775tu c0775tuB35 = Yt.b(arrayList14, c0775tuB34);
                c0775tuB35.a(new C0320h4(1, 3, 1L));
                c0775tuB35.a(new C0320h4(1, 5, 3L));
                c0775tuB35.a(new C0320h4(3, 5, 2L));
                C0775tu c0775tuB36 = Yt.b(arrayList14, c0775tuB35);
                c0775tuB36.a(new C0320h4(1, 3, 1L));
                c0775tuB36.a(new C0320h4(2, 5, 3L));
                c0775tuB36.a(new C0320h4(3, 5, 2L));
                C0775tu c0775tuB37 = Yt.b(arrayList14, c0775tuB36);
                c0775tuB37.a(new C0320h4(1, 3, 1L));
                c0775tuB37.a(new C0320h4(2, 3, 1L));
                c0775tuB37.a(new C0320h4(3, 6, 2L));
                arrayList14.add(c0775tuB37);
                this.f.addAll(arrayList14);
            }
            b();
        } catch (C0500m6 e) {
            throw C0505mb.o(e);
        }
    }

    public static Size c(StreamConfigurationMap streamConfigurationMap, int i, boolean z) {
        Size[] sizeArrA;
        Size[] outputSizes = i == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        C0898x9 c0898x9 = new C0898x9(false);
        Size sizeJ = C0946yl.j(Collections.max(Arrays.asList(outputSizes), c0898x9));
        Size sizeJ2 = C0131bt.a;
        if (Build.VERSION.SDK_INT >= 23 && z && (sizeArrA = a.a(streamConfigurationMap, i)) != null && sizeArrA.length > 0) {
            sizeJ2 = C0946yl.j(Collections.max(Arrays.asList(sizeArrA), c0898x9));
        }
        return C0946yl.j(Collections.max(Arrays.asList(sizeJ, sizeJ2), c0898x9));
    }

    public static int e(Range<Integer> range, Range<Integer> range2) {
        C0509mf.i("Ranges must not intersect", (range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true);
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int f(Range<Integer> range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public final boolean a(C0284g4 c0284g4, List list) {
        List list2;
        HashMap map = this.d;
        if (map.containsKey(c0284g4)) {
            list2 = (List) map.get(c0284g4);
        } else {
            ArrayList arrayList = new ArrayList();
            int i = c0284g4.a;
            int i2 = c0284g4.b;
            if (i2 == 8) {
                if (i != 1) {
                    ArrayList arrayList2 = this.a;
                    if (i != 2) {
                        arrayList.addAll(arrayList2);
                    } else {
                        arrayList.addAll(this.b);
                        arrayList.addAll(arrayList2);
                    }
                } else {
                    arrayList = this.c;
                }
            } else if (i2 == 10 && i == 0) {
                arrayList.addAll(this.e);
            }
            map.put(c0284g4, arrayList);
            list2 = arrayList;
        }
        Iterator it = list2.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z = ((C0775tu) it.next()).c(list) != null;
            if (z) {
                break;
            }
        }
        return z;
    }

    public final void b() {
        Size size;
        Size size2;
        Size sizeD = this.s.d();
        try {
            int i = Integer.parseInt(this.g);
            InterfaceC0750t5 interfaceC0750t5 = this.h;
            CamcorderProfile camcorderProfileA = null;
            CamcorderProfile camcorderProfileA2 = interfaceC0750t5.b(i, 1) ? interfaceC0750t5.a(i, 1) : null;
            if (camcorderProfileA2 != null) {
                size2 = new Size(camcorderProfileA2.videoFrameWidth, camcorderProfileA2.videoFrameHeight);
            } else {
                size = C0131bt.c;
                if (interfaceC0750t5.b(i, 10)) {
                    camcorderProfileA = interfaceC0750t5.a(i, 10);
                } else if (interfaceC0750t5.b(i, 8)) {
                    camcorderProfileA = interfaceC0750t5.a(i, 8);
                } else if (interfaceC0750t5.b(i, 12)) {
                    camcorderProfileA = interfaceC0750t5.a(i, 12);
                } else if (interfaceC0750t5.b(i, 6)) {
                    camcorderProfileA = interfaceC0750t5.a(i, 6);
                } else if (interfaceC0750t5.b(i, 5)) {
                    camcorderProfileA = interfaceC0750t5.a(i, 5);
                } else if (interfaceC0750t5.b(i, 4)) {
                    camcorderProfileA = interfaceC0750t5.a(i, 4);
                }
                if (camcorderProfileA != null) {
                    size = new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight);
                }
                size2 = size;
            }
        } catch (NumberFormatException unused) {
            Size[] outputSizes = this.i.b().a.a.getOutputSizes(MediaRecorder.class);
            if (outputSizes != null) {
                Arrays.sort(outputSizes, new C0898x9(true));
                int length = outputSizes.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        size = C0131bt.c;
                        break;
                    }
                    Size size3 = outputSizes[i2];
                    int width = size3.getWidth();
                    Size size4 = C0131bt.e;
                    if (width <= size4.getWidth() && size3.getHeight() <= size4.getHeight()) {
                        size = size3;
                        break;
                    }
                    i2++;
                }
            } else {
                size = C0131bt.c;
            }
        }
        this.q = new C0534n4(C0131bt.b, new HashMap(), sizeD, new HashMap(), size2, new HashMap(), new HashMap());
    }

    public final List d(C0284g4 c0284g4, List list) {
        List<AbstractC0811uu> listC;
        S3 s3 = Mt.a;
        if (c0284g4.a == 0 && c0284g4.b == 8) {
            for (C0775tu c0775tu : this.f) {
                if (c0775tu.a.size() == list.size() && (listC = c0775tu.c(list)) != null) {
                    return listC;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:380:0x0959  */
    /* JADX WARN: Code duplicated, block: B:466:0x0b16  */
    /* JADX WARN: Code duplicated, block: B:497:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:503:0x0be3  */
    /* JADX WARN: Code duplicated, block: B:50:0x0157  */
    /* JADX WARN: Code duplicated, block: B:510:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:514:0x0c09  */
    /* JADX WARN: Code duplicated, block: B:517:0x0c13  */
    /* JADX WARN: Code duplicated, block: B:523:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:525:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:526:0x0c51  */
    /* JADX WARN: Code duplicated, block: B:531:0x0c62  */
    /* JADX WARN: Code duplicated, block: B:537:0x0c99  */
    /* JADX WARN: Code duplicated, block: B:539:0x0caf  */
    /* JADX WARN: Code duplicated, block: B:541:0x0cc3  */
    /* JADX WARN: Code duplicated, block: B:544:0x0cce  */
    /* JADX WARN: Code duplicated, block: B:546:0x0cda  */
    /* JADX WARN: Code duplicated, block: B:548:0x0cf4  */
    /* JADX WARN: Code duplicated, block: B:598:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:660:0x0d08 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x0bdd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x0bfa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x0bf4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x0bd9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x0bf1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x0c01 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x0c21 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x0c84 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x0c5c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x0242  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [su] */
    /* JADX WARN: Type inference failed for: r3v75, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v76, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v78 */
    /* JADX WARN: Type inference failed for: r41v0, types: [java.util.HashMap] */
    public final Pair g(int i, ArrayList arrayList, HashMap map) {
        int i2;
        int i3;
        boolean z;
        String str;
        HashMap map2;
        HashMap map3;
        HashMap map4;
        HashMap map5;
        ArrayList arrayList2;
        int i4;
        String str2;
        HashMap map6;
        Range<Integer> range;
        HashMap map7;
        HashMap map8;
        String str3;
        List list;
        List list2;
        List list3;
        Range<Integer> range2;
        HashMap map9;
        boolean z2;
        boolean z3;
        Iterator it;
        Iterator it2;
        Lt lt;
        C0322h6 c0322h6A;
        AbstractC0928y3 abstractC0928y3;
        C0322h6 c0322h6A2;
        HashMap map10;
        S3 s3;
        Long l;
        int i5;
        long jD;
        HashMap map11;
        HashMap map12;
        InterfaceC0527mx interfaceC0527mx;
        Lt lt2;
        C0322h6 c0322h6A3;
        AbstractC0928y3 abstractC0928y4;
        C0322h6 c0322h6A4;
        Range<Integer> range3;
        List list4;
        int i6;
        int i7;
        int i8;
        String str4;
        HashMap map13;
        int i9;
        int i10;
        ArrayList arrayList3;
        String str5;
        long[] jArr;
        Rational rational;
        int i11;
        Size sizeA;
        ?? arrayList4;
        Iterator it3;
        ArrayList arrayList5;
        Nc ncC;
        Iterator it4;
        Nc nc;
        Nc ncA;
        C0829vc c0829vc = this.s;
        c0829vc.b = c0829vc.a();
        if (this.q == null) {
            b();
        } else {
            Size sizeD = this.s.d();
            C0534n4 c0534n4 = this.q;
            this.q = new C0534n4(c0534n4.a, c0534n4.b, sizeD, c0534n4.d, c0534n4.e, c0534n4.f, c0534n4.g);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList6.add(((AbstractC0928y3) it5.next()).f());
        }
        ArrayList<InterfaceC0527mx> arrayList7 = new ArrayList(map.keySet());
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        Iterator it6 = arrayList7.iterator();
        while (it6.hasNext()) {
            int iV = ((InterfaceC0527mx) it6.next()).v();
            if (!arrayList9.contains(Integer.valueOf(iV))) {
                arrayList9.add(Integer.valueOf(iV));
            }
        }
        Collections.sort(arrayList9);
        Collections.reverse(arrayList9);
        Iterator it7 = arrayList9.iterator();
        while (it7.hasNext()) {
            int iIntValue = ((Integer) it7.next()).intValue();
            for (InterfaceC0527mx interfaceC0527mx2 : arrayList7) {
                if (iIntValue == interfaceC0527mx2.v()) {
                    arrayList8.add(Integer.valueOf(arrayList7.indexOf(interfaceC0527mx2)));
                }
            }
        }
        Pc pc = this.v;
        pc.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it8 = arrayList.iterator();
        while (it8.hasNext()) {
            linkedHashSet.add(((AbstractC0928y3) it8.next()).b());
        }
        Qc qc = pc.b;
        Set<Nc> setC = qc.a.c();
        HashSet hashSet = new HashSet(setC);
        Iterator it9 = linkedHashSet.iterator();
        while (it9.hasNext()) {
            Pc.d(hashSet, (Nc) it9.next(), qc);
        }
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        Iterator it10 = arrayList8.iterator();
        while (it10.hasNext()) {
            InterfaceC0527mx interfaceC0527mx3 = (InterfaceC0527mx) arrayList7.get(((Integer) it10.next()).intValue());
            Iterator it11 = it10;
            Nc ncI = interfaceC0527mx3.i();
            ArrayList arrayList13 = arrayList8;
            Nc nc2 = Nc.c;
            if (ncI == nc2 || ncI.equals(nc2)) {
                arrayList12.add(interfaceC0527mx3);
            } else {
                int i12 = ncI.a;
                if (i12 != 2) {
                    int i13 = ncI.b;
                    if ((i12 == 0 || i13 != 0) && (i12 != 0 || i13 == 0)) {
                        arrayList10.add(interfaceC0527mx3);
                    } else {
                        arrayList11.add(interfaceC0527mx3);
                    }
                } else {
                    arrayList11.add(interfaceC0527mx3);
                }
            }
            it10 = it11;
            arrayList8 = arrayList13;
        }
        ArrayList arrayList14 = arrayList8;
        HashMap map14 = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList15 = new ArrayList();
        arrayList15.addAll(arrayList10);
        arrayList15.addAll(arrayList11);
        arrayList15.addAll(arrayList12);
        Iterator it12 = arrayList15.iterator();
        while (it12.hasNext()) {
            InterfaceC0527mx interfaceC0527mx4 = (InterfaceC0527mx) it12.next();
            Nc ncI2 = interfaceC0527mx4.i();
            interfaceC0527mx4.l();
            if (!ncI2.b()) {
                Nc nc3 = Nc.d;
                int i14 = ncI2.a;
                it3 = it12;
                int i15 = ncI2.b;
                arrayList5 = arrayList6;
                if (i14 == 1 && i15 == 0) {
                    if (!hashSet.contains(nc3)) {
                        ncC = null;
                        break;
                    }
                    ncC = nc3;
                } else {
                    ncC = Pc.c(ncI2, linkedHashSet, hashSet);
                    if (ncC == null) {
                        ncC = Pc.c(ncI2, linkedHashSet2, hashSet);
                        if (ncC != null) {
                            ncI2.toString();
                            ncC.toString();
                            C0622pk.a("DynamicRangeResolver");
                        } else if (Pc.b(ncI2, nc3, hashSet)) {
                            ncI2.toString();
                            nc3.toString();
                            C0622pk.a("DynamicRangeResolver");
                            ncC = nc3;
                        } else if (i14 == 2 && (i15 == 10 || i15 == 0)) {
                            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                            if (Build.VERSION.SDK_INT >= 33) {
                                ncA = Pc.a.a(pc.a);
                                if (ncA != null) {
                                    linkedHashSet3.add(ncA);
                                }
                            } else {
                                ncA = null;
                            }
                            linkedHashSet3.add(Nc.e);
                            ncC = Pc.c(ncI2, linkedHashSet3, hashSet);
                            if (ncC == null) {
                                it4 = hashSet.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        ncC = null;
                                        break;
                                    }
                                    nc = (Nc) it4.next();
                                    Iterator it13 = it4;
                                    C0509mf.i("Candidate dynamic range must be fully specified.", nc.b());
                                    if (!nc.equals(nc3)) {
                                        ncI2.toString();
                                        nc.toString();
                                        C0622pk.a("DynamicRangeResolver");
                                        ncC = nc;
                                        break;
                                    }
                                    it4 = it13;
                                }
                            } else {
                                if (ncC != ncA) {
                                    ncC.equals(ncA);
                                }
                                ncI2.toString();
                                ncC.toString();
                                C0622pk.a("DynamicRangeResolver");
                            }
                        } else {
                            it4 = hashSet.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    ncC = null;
                                    break;
                                }
                                nc = (Nc) it4.next();
                                Iterator it14 = it4;
                                C0509mf.i("Candidate dynamic range must be fully specified.", nc.b());
                                if (!nc.equals(nc3) && Pc.a(ncI2, nc)) {
                                    ncI2.toString();
                                    nc.toString();
                                    C0622pk.a("DynamicRangeResolver");
                                    ncC = nc;
                                    break;
                                }
                                it4 = it14;
                            }
                        }
                    } else {
                        ncI2.toString();
                        ncC.toString();
                        C0622pk.a("DynamicRangeResolver");
                    }
                }
            } else {
                if (!hashSet.contains(ncI2)) {
                    arrayList5 = arrayList6;
                    it3 = it12;
                    ncC = null;
                    break;
                }
                arrayList5 = arrayList6;
                it3 = it12;
                ncC = ncI2;
            }
            if (ncC == null) {
                throw new IllegalArgumentException("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  " + interfaceC0527mx4.l() + "\nRequested dynamic range:\n  " + ncI2 + "\nSupported dynamic ranges:\n  " + TextUtils.join("\n  ", setC) + "\nConstrained set of concurrent dynamic ranges:\n  " + TextUtils.join("\n  ", hashSet));
            }
            Pc.d(hashSet, ncC, qc);
            map14.put(interfaceC0527mx4, ncC);
            if (!linkedHashSet.contains(ncC)) {
                linkedHashSet2.add(ncC);
            }
            it12 = it3;
            arrayList6 = arrayList5;
        }
        ArrayList arrayList16 = arrayList6;
        Iterator it15 = map14.values().iterator();
        while (true) {
            if (!it15.hasNext()) {
                i2 = 10;
                i3 = 8;
                break;
            }
            i2 = 10;
            if (((Nc) it15.next()).b == 10) {
                i3 = 10;
                break;
            }
        }
        C0284g4 c0284g4 = new C0284g4(i, i3);
        if (i != 0 && i3 == i2) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.g + ". Ten bit dynamic range is not currently supported in " + (i != 1 ? i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA") + " camera mode.");
        }
        Iterator it16 = arrayList7.iterator();
        while (it16.hasNext()) {
            int iT = ((InterfaceC0527mx) it16.next()).t();
            arrayList16.add(AbstractC0811uu.e(i, iT, new Size(640, 480), j(iT)));
        }
        S3 s4 = Mt.a;
        Iterator it17 = arrayList.iterator();
        while (true) {
            if (!it17.hasNext()) {
                Iterator it18 = arrayList7.iterator();
                while (true) {
                    if (!it18.hasNext()) {
                        z = false;
                        break;
                    }
                    InterfaceC0527mx interfaceC0527mx5 = (InterfaceC0527mx) it18.next();
                    if (Mt.c(interfaceC0527mx5, interfaceC0527mx5.d())) {
                    }
                }
            } else {
                AbstractC0928y3 abstractC0928y5 = (AbstractC0928y3) it17.next();
                if (Mt.c(abstractC0928y5.d(), abstractC0928y5.a().get(0))) {
                }
            }
            z = true;
            break;
        }
        List listD = (!this.o || z) ? null : d(c0284g4, arrayList16);
        boolean zA = a(c0284g4, arrayList16);
        String str6 = ".  May be attempting to bind too many use cases. Existing surfaces: ";
        String str7 = " New configs: ";
        if (listD == null && !zA) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.g + ".  May be attempting to bind too many use cases. Existing surfaces: " + arrayList + " New configs: " + arrayList7);
        }
        Iterator it19 = arrayList.iterator();
        Range<Integer> rangeIntersect = null;
        int i16 = ReverbSourceControl.DISCONNECT;
        while (it19.hasNext()) {
            AbstractC0928y3 abstractC0928y6 = (AbstractC0928y3) it19.next();
            Range<Integer> rangeG = abstractC0928y6.g();
            if (rangeIntersect == null) {
                rangeIntersect = rangeG;
            } else if (rangeG != null) {
                try {
                    rangeIntersect = rangeIntersect.intersect(rangeG);
                } catch (IllegalArgumentException unused) {
                }
            }
            i16 = i(i16, abstractC0928y6.c(), abstractC0928y6.e());
        }
        ArrayList arrayList17 = new ArrayList();
        Iterator it20 = arrayList14.iterator();
        while (it20.hasNext()) {
            InterfaceC0527mx interfaceC0527mx6 = (InterfaceC0527mx) arrayList7.get(((Integer) it20.next()).intValue());
            List<Size> list5 = (List) map.get(interfaceC0527mx6);
            int iT2 = interfaceC0527mx6.t();
            Range<Integer> range4 = rangeIntersect;
            this.t.getClass();
            Iterator it21 = it20;
            char c = (((C0160cn) Zb.a.b(C0160cn.class)) == null && ((C0712s3) C0505mb.r(this.i).b(C0712s3.class)) == null) ? (char) 3 : (char) 2;
            if (c == 0) {
                rational = C0748t3.a;
            } else if (c == 1) {
                rational = C0748t3.c;
            } else if (c != 2) {
                rational = null;
            } else {
                Size sizeJ = C0946yl.j(j(256).b().get(256));
                rational = new Rational(sizeJ.getWidth(), sizeJ.getHeight());
            }
            if (rational != null) {
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                for (Size size : list5) {
                    if (C0748t3.a(size, rational)) {
                        arrayList18.add(size);
                    } else {
                        arrayList19.add(size);
                    }
                }
                arrayList19.addAll(0, arrayList18);
                list5 = arrayList19;
            }
            if (iT2 == 35) {
                i11 = 2;
            } else if (iT2 == 256) {
                i11 = 3;
            } else {
                i11 = iT2 == 32 ? 4 : 1;
            }
            if (((C0187de) this.u.c) == null || (sizeA = C0187de.a(i11)) == null) {
                arrayList4 = list5;
            } else {
                arrayList4 = new ArrayList();
                arrayList4.add(sizeA);
                for (Size size2 : list5) {
                    if (!size2.equals(sizeA)) {
                        arrayList4.add(size2);
                    }
                }
            }
            arrayList17.add(arrayList4);
            i16 = i16;
            rangeIntersect = range4;
            it20 = it21;
        }
        Range<Integer> range5 = rangeIntersect;
        int i17 = i16;
        Iterator it22 = arrayList17.iterator();
        int size3 = 1;
        while (it22.hasNext()) {
            size3 *= ((List) it22.next()).size();
        }
        if (size3 == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList20 = new ArrayList();
        for (int i18 = 0; i18 < size3; i18++) {
            arrayList20.add(new ArrayList());
        }
        int size4 = size3 / ((List) arrayList17.get(0)).size();
        int i19 = size3;
        int i20 = 0;
        while (i20 < arrayList17.size()) {
            List list6 = (List) arrayList17.get(i20);
            String str8 = str7;
            int i21 = 0;
            while (i21 < size3) {
                ((List) arrayList20.get(i21)).add((Size) list6.get((i21 % i19) / size4));
                i21++;
                size3 = size3;
                i19 = i19;
            }
            int i22 = size3;
            int i23 = i19;
            if (i20 < arrayList17.size() - 1) {
                i19 = size4;
                size4 /= ((List) arrayList17.get(i20 + 1)).size();
            } else {
                i19 = i23;
            }
            i20++;
            size3 = i22;
            str7 = str8;
        }
        String str9 = str7;
        Iterator it23 = arrayList14.iterator();
        Range<Integer> range6 = range5;
        while (it23.hasNext()) {
            Range<Integer> rangeS = ((InterfaceC0527mx) arrayList7.get(((Integer) it23.next()).intValue())).s();
            if (range6 != null) {
                if (rangeS != null) {
                    try {
                        rangeS = range6.intersect(rangeS);
                    } catch (IllegalArgumentException unused2) {
                    }
                }
            }
            range6 = rangeS;
        }
        HashMap map15 = new HashMap();
        HashMap map16 = new HashMap();
        HashMap map17 = new HashMap();
        HashMap map18 = new HashMap();
        String str10 = "SurfaceConfig does not map to any use case";
        if (listD != null) {
            Iterator it24 = arrayList20.iterator();
            loop21: while (true) {
                if (!it24.hasNext()) {
                    str = str10;
                    map3 = map16;
                    map4 = map15;
                    map5 = map14;
                    arrayList3 = arrayList7;
                    arrayList2 = arrayList20;
                    i4 = i17;
                    str2 = str9;
                    map6 = map18;
                    range = range6;
                    str5 = str6;
                    map2 = map17;
                    break;
                }
                str = str10;
                HashMap map19 = map18;
                i4 = i17;
                HashMap map20 = map17;
                ArrayList arrayList21 = arrayList7;
                map3 = map16;
                map5 = map14;
                map4 = map15;
                arrayList2 = arrayList20;
                str2 = str9;
                range = range6;
                arrayList3 = arrayList7;
                str5 = str6;
                List listD2 = d(c0284g4, (List) h(i, arrayList, (List) it24.next(), arrayList21, arrayList14, i4, map20, map19).first);
                if (listD2 != null) {
                    int i24 = 0;
                    while (true) {
                        if (i24 < listD2.size()) {
                            long jD2 = ((AbstractC0811uu) listD2.get(i24)).d();
                            map2 = map20;
                            boolean zContainsKey = map2.containsKey(Integer.valueOf(i24));
                            InterfaceC0563nx.b bVar = InterfaceC0563nx.b.STREAM_SHARING;
                            if (zContainsKey) {
                                AbstractC0928y3 abstractC0928y7 = (AbstractC0928y3) map2.get(Integer.valueOf(i24));
                                if (abstractC0928y7.a().size() == 1) {
                                    bVar = abstractC0928y7.a().get(0);
                                }
                                if (Mt.b(bVar, jD2, abstractC0928y7.a())) {
                                    map6 = map19;
                                    i24++;
                                    listD2 = listD2;
                                    map19 = map6;
                                    map20 = map2;
                                } else {
                                    map6 = map19;
                                    listD = null;
                                }
                            } else {
                                map6 = map19;
                                if (!map6.containsKey(Integer.valueOf(i24))) {
                                    throw new AssertionError(str);
                                }
                                InterfaceC0527mx interfaceC0527mx7 = (InterfaceC0527mx) map6.get(Integer.valueOf(i24));
                                if (!Mt.b(interfaceC0527mx7.d(), jD2, interfaceC0527mx7.d() == bVar ? (List) ((Zn) ((Kt) interfaceC0527mx7).r()).j(Kt.F) : Collections.emptyList())) {
                                    listD = null;
                                }
                                i24++;
                                listD2 = listD2;
                                map19 = map6;
                                map20 = map2;
                            }
                        } else {
                            map6 = map19;
                            map2 = map20;
                            listD = listD2;
                        }
                    }
                } else {
                    map6 = map19;
                    map2 = map20;
                    listD = listD2;
                }
                if (listD != null) {
                    K6 k6 = this.i;
                    if (Build.VERSION.SDK_INT >= 33 && (jArr = (long[]) k6.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) != null && jArr.length != 0) {
                        HashSet hashSet2 = new HashSet();
                        for (long j : jArr) {
                            hashSet2.add(Long.valueOf(j));
                        }
                        Iterator it25 = listD.iterator();
                        do {
                            if (!it25.hasNext()) {
                                break loop21;
                            }
                        } while (hashSet2.contains(Long.valueOf(((AbstractC0811uu) it25.next()).d())));
                    }
                    listD = null;
                }
                map2.clear();
                map6.clear();
                map18 = map6;
                map17 = map2;
                str10 = str;
                str6 = str5;
                range6 = range;
                i17 = i4;
                map14 = map5;
                arrayList7 = arrayList3;
                map16 = map3;
                map15 = map4;
                str9 = str2;
                arrayList20 = arrayList2;
            }
            if (listD == null && !zA) {
                throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.g + str5 + arrayList + str2 + arrayList3);
            }
            arrayList7 = arrayList3;
        } else {
            str = "SurfaceConfig does not map to any use case";
            map2 = map17;
            map3 = map16;
            map4 = map15;
            map5 = map14;
            arrayList2 = arrayList20;
            i4 = i17;
            str2 = str9;
            map6 = map18;
            range = range6;
        }
        List list7 = listD;
        Iterator it26 = arrayList2.iterator();
        int i25 = ReverbSourceControl.DISCONNECT;
        int iIntValue2 = ReverbSourceControl.DISCONNECT;
        boolean z4 = false;
        boolean z5 = false;
        List list8 = null;
        List list9 = null;
        while (true) {
            if (!it26.hasNext()) {
                map7 = map6;
                map8 = map2;
                str3 = str2;
                list = list7;
                list2 = list8;
                list3 = list9;
                break;
            }
            List list10 = (List) it26.next();
            int i26 = i25;
            map7 = map6;
            int i27 = iIntValue2;
            str3 = str2;
            list = list7;
            map8 = map2;
            Pair pairH = h(i, arrayList, list10, arrayList7, arrayList14, i4, null, null);
            List list11 = (List) pairH.first;
            iIntValue2 = ((Integer) pairH.second).intValue();
            int i28 = i4;
            boolean z6 = range == null || i28 <= iIntValue2 || iIntValue2 >= ((Integer) range.getLower()).intValue();
            if (z4 || !a(c0284g4, list11)) {
                i9 = i27;
            } else {
                i9 = i27;
                if (i9 == Integer.MAX_VALUE || i9 < iIntValue2) {
                    i9 = iIntValue2;
                    list8 = list10;
                }
                if (z6) {
                    if (z5) {
                        list3 = list9;
                        list2 = list10;
                        i25 = i26;
                        break;
                    }
                    i9 = iIntValue2;
                    list8 = list10;
                    z4 = true;
                }
            }
            if (list == null || z5 || d(c0284g4, list11) == null) {
                i10 = i26;
            } else {
                i10 = i26;
                if (i10 == Integer.MAX_VALUE || i10 < iIntValue2) {
                    i10 = iIntValue2;
                    list9 = list10;
                }
                if (!z6) {
                    continue;
                } else {
                    if (z4) {
                        i25 = iIntValue2;
                        list2 = list8;
                        list3 = list10;
                        iIntValue2 = i9;
                        break;
                    }
                    i10 = iIntValue2;
                    list9 = list10;
                    z5 = true;
                }
            }
            iIntValue2 = i9;
            i4 = i28;
            map2 = map8;
            list7 = list;
            map6 = map7;
            str2 = str3;
            i25 = i10;
        }
        if (list2 == null) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.g + " and Hardware level: " + this.k + ". May be the specified resolution is too large and not supported. Existing surfaces: " + arrayList + str3 + arrayList7);
        }
        if (range != null) {
            Range<Integer>[] rangeArr = (Range[]) this.i.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            if (rangeArr == null) {
                range3 = Lt.a;
                list3 = list3;
                iIntValue2 = iIntValue2;
                str = str;
                map8 = map8;
            } else {
                Range range7 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), iIntValue2)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), iIntValue2)));
                Range<Integer> range8 = Lt.a;
                int length = rangeArr.length;
                int i29 = 0;
                int iF = 0;
                while (i29 < length) {
                    Range<Integer> range9 = rangeArr[i29];
                    Range<Integer>[] rangeArr2 = rangeArr;
                    if (iIntValue2 >= ((Integer) range9.getLower()).intValue()) {
                        if (range8.equals(Lt.a)) {
                            range8 = range9;
                        }
                        if (range9.equals(range7)) {
                            range8 = range9;
                            break;
                        }
                        try {
                            int iF2 = f(range9.intersect(range7));
                            if (iF == 0) {
                                list4 = list3;
                                iF = iF2;
                                i6 = iIntValue2;
                                i7 = length;
                                i8 = i29;
                                str4 = str;
                                map13 = map8;
                            } else {
                                if (iF2 >= iF) {
                                    str4 = str;
                                    map13 = map8;
                                    double dF = f(range8.intersect(range7));
                                    try {
                                        list4 = list3;
                                        double dF2 = f(range9.intersect(range7));
                                        i7 = length;
                                        try {
                                            i6 = iIntValue2;
                                            double dF3 = f(range9);
                                            Double.isNaN(dF2);
                                            Double.isNaN(dF3);
                                            double d = dF2 / dF3;
                                            try {
                                                i8 = i29;
                                                double dF4 = f(range8);
                                                Double.isNaN(dF);
                                                Double.isNaN(dF4);
                                                double d2 = dF / dF4;
                                                if (dF2 > dF) {
                                                    if (d >= 0.5d || d >= d2) {
                                                        range8 = range9;
                                                    }
                                                } else if (dF2 == dF) {
                                                    if (d > d2 || (d == d2 && ((Integer) range9.getLower()).intValue() > ((Integer) range8.getLower()).intValue())) {
                                                        range8 = range9;
                                                    }
                                                } else if (d2 < 0.5d && d > d2) {
                                                    range8 = range9;
                                                }
                                                try {
                                                    iF = f(range7.intersect(range8));
                                                } catch (IllegalArgumentException unused3) {
                                                    if (iF == 0 && (e(range9, range7) < e(range8, range7) || (e(range9, range7) == e(range8, range7) && (((Integer) range9.getLower()).intValue() > ((Integer) range8.getUpper()).intValue() || f(range9) < f(range8))))) {
                                                    }
                                                    i29 = i8 + 1;
                                                    rangeArr = rangeArr2;
                                                    length = i7;
                                                    str = str4;
                                                    map8 = map13;
                                                    list3 = list4;
                                                    iIntValue2 = i6;
                                                }
                                            } catch (IllegalArgumentException unused4) {
                                                i8 = i29;
                                                if (iF == 0) {
                                                    range8 = range9;
                                                }
                                                i29 = i8 + 1;
                                                rangeArr = rangeArr2;
                                                length = i7;
                                                str = str4;
                                                map8 = map13;
                                                list3 = list4;
                                                iIntValue2 = i6;
                                            }
                                        } catch (IllegalArgumentException unused5) {
                                            i6 = iIntValue2;
                                        }
                                    } catch (IllegalArgumentException unused6) {
                                        list4 = list3;
                                        i6 = iIntValue2;
                                        i7 = length;
                                    }
                                } else {
                                    list4 = list3;
                                    i6 = iIntValue2;
                                    i7 = length;
                                    i8 = i29;
                                    str4 = str;
                                    map13 = map8;
                                }
                                range9 = range8;
                            }
                        } catch (IllegalArgumentException unused7) {
                            list4 = list3;
                            i6 = iIntValue2;
                            i7 = length;
                            i8 = i29;
                            str4 = str;
                            map13 = map8;
                        }
                        range8 = range9;
                    } else {
                        list4 = list3;
                        i6 = iIntValue2;
                        i7 = length;
                        i8 = i29;
                        str4 = str;
                        map13 = map8;
                    }
                    i29 = i8 + 1;
                    rangeArr = rangeArr2;
                    length = i7;
                    str = str4;
                    map8 = map13;
                    list3 = list4;
                    iIntValue2 = i6;
                }
                range3 = range8;
            }
            range2 = range3;
        } else {
            list3 = list3;
            iIntValue2 = iIntValue2;
            str = str;
            map8 = map8;
            range2 = null;
        }
        for (InterfaceC0527mx interfaceC0527mx8 : arrayList7) {
            ArrayList arrayList22 = arrayList14;
            Size size5 = (Size) list2.get(arrayList22.indexOf(Integer.valueOf(arrayList7.indexOf(interfaceC0527mx8))));
            Range<Integer> range10 = Lt.a;
            if (size5 == null) {
                throw new NullPointerException("Null resolution");
            }
            Range<Integer> range11 = Lt.a;
            if (range11 == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            HashMap map21 = map5;
            Nc nc4 = (Nc) map21.get(interfaceC0527mx8);
            nc4.getClass();
            Hm hmL = Hm.L();
            S3 s5 = C0322h6.G;
            if (interfaceC0527mx8.C(s5)) {
                hmL.O(s5, (Long) interfaceC0527mx8.j(s5));
            }
            S3 s6 = InterfaceC0527mx.A;
            if (interfaceC0527mx8.C(s6)) {
                hmL.O(s6, (Boolean) interfaceC0527mx8.j(s6));
            }
            S3 s7 = C0726sh.F;
            if (interfaceC0527mx8.C(s7)) {
                hmL.O(s7, (Integer) interfaceC0527mx8.j(s7));
            }
            S3 s8 = Fh.d;
            if (interfaceC0527mx8.C(s8)) {
                hmL.O(s8, (Integer) interfaceC0527mx8.j(s8));
            }
            C0322h6 c0322h6 = new C0322h6(hmL);
            if (range2 != null) {
                range11 = range2;
            }
            C0248f4 c0248f4 = new C0248f4(size5, nc4, range11, c0322h6);
            HashMap map22 = map3;
            map22.put(interfaceC0527mx8, c0248f4);
            map3 = map22;
            arrayList14 = arrayList22;
            map5 = map21;
        }
        HashMap map23 = map3;
        if (list == null || iIntValue2 != i25 || list2.size() != list3.size()) {
            map9 = map4;
            break;
        }
        int i30 = 0;
        while (true) {
            if (i30 >= list2.size()) {
                K6 k7 = this.i;
                if (Build.VERSION.SDK_INT >= 33) {
                    ArrayList<InterfaceC0527mx> arrayList23 = new ArrayList(map23.keySet());
                    Iterator it27 = arrayList.iterator();
                    while (it27.hasNext()) {
                        ((AbstractC0928y3) it27.next()).d().getClass();
                    }
                    Iterator it28 = arrayList23.iterator();
                    while (it28.hasNext()) {
                        Lt lt3 = (Lt) map23.get((InterfaceC0527mx) it28.next());
                        lt3.getClass();
                        lt3.c().getClass();
                    }
                    long[] jArr2 = (long[]) k7.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
                    if (jArr2 != null && jArr2.length != 0) {
                        HashSet hashSet3 = new HashSet();
                        for (long j2 : jArr2) {
                            hashSet3.add(Long.valueOf(j2));
                        }
                        HashSet hashSet4 = new HashSet();
                        Iterator it29 = arrayList.iterator();
                        if (it29.hasNext()) {
                            AbstractC0928y3 abstractC0928y8 = (AbstractC0928y3) it29.next();
                            W9 w9D = abstractC0928y8.d();
                            S3 s9 = C0322h6.G;
                            if (w9D.C(s9) && ((Long) abstractC0928y8.d().j(s9)).longValue() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                                z3 = true;
                            }
                            for (InterfaceC0527mx interfaceC0527mx9 : arrayList23) {
                                s3 = C0322h6.G;
                                if (!interfaceC0527mx9.C(s3)) {
                                    l = (Long) interfaceC0527mx9.j(s3);
                                    if (l.longValue() == 0) {
                                        if (!z3) {
                                            throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                        }
                                        hashSet4.add(l);
                                        z2 = true;
                                    } else if (z2) {
                                        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                    }
                                } else if (z2) {
                                    throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                }
                                z3 = true;
                            }
                            if (z3) {
                                it = hashSet4.iterator();
                                do {
                                    if (it.hasNext()) {
                                        it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            abstractC0928y3 = (AbstractC0928y3) it2.next();
                                            W9 w9D2 = abstractC0928y3.d();
                                            c0322h6A2 = Mt.a(w9D2, ((Long) w9D2.j(C0322h6.G)).longValue());
                                            if (c0322h6A2 != null) {
                                                map10 = map4;
                                                map10.put(abstractC0928y3, abstractC0928y3.h(c0322h6A2));
                                            } else {
                                                map10 = map4;
                                            }
                                            map4 = map10;
                                        }
                                        map9 = map4;
                                        for (InterfaceC0527mx interfaceC0527mx10 : arrayList23) {
                                            lt = (Lt) map23.get(interfaceC0527mx10);
                                            W9 w9C = lt.c();
                                            c0322h6A = Mt.a(w9C, ((Long) w9C.j(C0322h6.G)).longValue());
                                            if (c0322h6A != null) {
                                                C0248f4.a aVarE = lt.e();
                                                aVarE.d = c0322h6A;
                                                map23.put(interfaceC0527mx10, aVarE.a());
                                            }
                                        }
                                        break;
                                    }
                                } while (hashSet3.contains((Long) it.next()));
                                map9 = map4;
                                i5 = 0;
                                while (i5 < list.size()) {
                                    jD = ((AbstractC0811uu) list.get(i5)).d();
                                    map11 = map8;
                                    if (map11.containsKey(Integer.valueOf(i5))) {
                                        abstractC0928y4 = (AbstractC0928y3) map11.get(Integer.valueOf(i5));
                                        c0322h6A4 = Mt.a(abstractC0928y4.d(), jD);
                                        if (c0322h6A4 != null) {
                                            map9.put(abstractC0928y4, abstractC0928y4.h(c0322h6A4));
                                        }
                                        map12 = map7;
                                    } else {
                                        map12 = map7;
                                        if (map12.containsKey(Integer.valueOf(i5))) {
                                            throw new AssertionError(str);
                                        }
                                        interfaceC0527mx = (InterfaceC0527mx) map12.get(Integer.valueOf(i5));
                                        lt2 = (Lt) map23.get(interfaceC0527mx);
                                        c0322h6A3 = Mt.a(lt2.c(), jD);
                                        if (c0322h6A3 != null) {
                                            C0248f4.a aVarE2 = lt2.e();
                                            aVarE2.d = c0322h6A3;
                                            map23.put(interfaceC0527mx, aVarE2.a());
                                        }
                                    }
                                    i5++;
                                    map8 = map11;
                                    map7 = map12;
                                }
                                break;
                                break;
                            }
                            map9 = map4;
                            i5 = 0;
                            while (i5 < list.size()) {
                                jD = ((AbstractC0811uu) list.get(i5)).d();
                                map11 = map8;
                                if (map11.containsKey(Integer.valueOf(i5))) {
                                    abstractC0928y4 = (AbstractC0928y3) map11.get(Integer.valueOf(i5));
                                    c0322h6A4 = Mt.a(abstractC0928y4.d(), jD);
                                    if (c0322h6A4 != null) {
                                        map9.put(abstractC0928y4, abstractC0928y4.h(c0322h6A4));
                                    }
                                    map12 = map7;
                                } else {
                                    map12 = map7;
                                    if (map12.containsKey(Integer.valueOf(i5))) {
                                        throw new AssertionError(str);
                                    }
                                    interfaceC0527mx = (InterfaceC0527mx) map12.get(Integer.valueOf(i5));
                                    lt2 = (Lt) map23.get(interfaceC0527mx);
                                    c0322h6A3 = Mt.a(lt2.c(), jD);
                                    if (c0322h6A3 != null) {
                                        C0248f4.a aVarE3 = lt2.e();
                                        aVarE3.d = c0322h6A3;
                                        map23.put(interfaceC0527mx, aVarE3.a());
                                    }
                                }
                                i5++;
                                map8 = map11;
                                map7 = map12;
                            }
                            break;
                            break;
                        }
                        z2 = false;
                        z3 = false;
                        while (r9.hasNext()) {
                            s3 = C0322h6.G;
                            if (!interfaceC0527mx9.C(s3)) {
                                l = (Long) interfaceC0527mx9.j(s3);
                                if (l.longValue() == 0) {
                                    if (!z3) {
                                        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                    }
                                    hashSet4.add(l);
                                    z2 = true;
                                } else if (z2) {
                                    throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                }
                            } else if (z2) {
                                throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                            }
                            z3 = true;
                        }
                        if (z3) {
                            map9 = map4;
                            i5 = 0;
                            while (i5 < list.size()) {
                                jD = ((AbstractC0811uu) list.get(i5)).d();
                                map11 = map8;
                                if (map11.containsKey(Integer.valueOf(i5))) {
                                    abstractC0928y4 = (AbstractC0928y3) map11.get(Integer.valueOf(i5));
                                    c0322h6A4 = Mt.a(abstractC0928y4.d(), jD);
                                    if (c0322h6A4 != null) {
                                        map9.put(abstractC0928y4, abstractC0928y4.h(c0322h6A4));
                                    }
                                    map12 = map7;
                                } else {
                                    map12 = map7;
                                    if (map12.containsKey(Integer.valueOf(i5))) {
                                        throw new AssertionError(str);
                                    }
                                    interfaceC0527mx = (InterfaceC0527mx) map12.get(Integer.valueOf(i5));
                                    lt2 = (Lt) map23.get(interfaceC0527mx);
                                    c0322h6A3 = Mt.a(lt2.c(), jD);
                                    if (c0322h6A3 != null) {
                                        C0248f4.a aVarE4 = lt2.e();
                                        aVarE4.d = c0322h6A3;
                                        map23.put(interfaceC0527mx, aVarE4.a());
                                    }
                                }
                                i5++;
                                map8 = map11;
                                map7 = map12;
                            }
                            break;
                            break;
                        }
                        it = hashSet4.iterator();
                        do {
                            if (it.hasNext()) {
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    abstractC0928y3 = (AbstractC0928y3) it2.next();
                                    W9 w9D3 = abstractC0928y3.d();
                                    c0322h6A2 = Mt.a(w9D3, ((Long) w9D3.j(C0322h6.G)).longValue());
                                    if (c0322h6A2 != null) {
                                        map10 = map4;
                                        map10.put(abstractC0928y3, abstractC0928y3.h(c0322h6A2));
                                    } else {
                                        map10 = map4;
                                    }
                                    map4 = map10;
                                }
                                map9 = map4;
                                while (r0.hasNext()) {
                                    lt = (Lt) map23.get(interfaceC0527mx10);
                                    W9 w9C2 = lt.c();
                                    c0322h6A = Mt.a(w9C2, ((Long) w9C2.j(C0322h6.G)).longValue());
                                    if (c0322h6A != null) {
                                        C0248f4.a aVarE5 = lt.e();
                                        aVarE5.d = c0322h6A;
                                        map23.put(interfaceC0527mx10, aVarE5.a());
                                    }
                                }
                                break;
                                break;
                            }
                        } while (hashSet3.contains((Long) it.next()));
                        map9 = map4;
                        i5 = 0;
                        while (i5 < list.size()) {
                            jD = ((AbstractC0811uu) list.get(i5)).d();
                            map11 = map8;
                            if (map11.containsKey(Integer.valueOf(i5))) {
                                abstractC0928y4 = (AbstractC0928y3) map11.get(Integer.valueOf(i5));
                                c0322h6A4 = Mt.a(abstractC0928y4.d(), jD);
                                if (c0322h6A4 != null) {
                                    map9.put(abstractC0928y4, abstractC0928y4.h(c0322h6A4));
                                }
                                map12 = map7;
                            } else {
                                map12 = map7;
                                if (map12.containsKey(Integer.valueOf(i5))) {
                                    throw new AssertionError(str);
                                }
                                interfaceC0527mx = (InterfaceC0527mx) map12.get(Integer.valueOf(i5));
                                lt2 = (Lt) map23.get(interfaceC0527mx);
                                c0322h6A3 = Mt.a(lt2.c(), jD);
                                if (c0322h6A3 != null) {
                                    C0248f4.a aVarE6 = lt2.e();
                                    aVarE6.d = c0322h6A3;
                                    map23.put(interfaceC0527mx, aVarE6.a());
                                }
                            }
                            i5++;
                            map8 = map11;
                            map7 = map12;
                        }
                        break;
                        break;
                    }
                    map9 = map4;
                    i5 = 0;
                    while (i5 < list.size()) {
                        jD = ((AbstractC0811uu) list.get(i5)).d();
                        map11 = map8;
                        if (map11.containsKey(Integer.valueOf(i5))) {
                            abstractC0928y4 = (AbstractC0928y3) map11.get(Integer.valueOf(i5));
                            c0322h6A4 = Mt.a(abstractC0928y4.d(), jD);
                            if (c0322h6A4 != null) {
                                map9.put(abstractC0928y4, abstractC0928y4.h(c0322h6A4));
                            }
                            map12 = map7;
                        } else {
                            map12 = map7;
                            if (map12.containsKey(Integer.valueOf(i5))) {
                                throw new AssertionError(str);
                            }
                            interfaceC0527mx = (InterfaceC0527mx) map12.get(Integer.valueOf(i5));
                            lt2 = (Lt) map23.get(interfaceC0527mx);
                            c0322h6A3 = Mt.a(lt2.c(), jD);
                            if (c0322h6A3 != null) {
                                C0248f4.a aVarE7 = lt2.e();
                                aVarE7.d = c0322h6A3;
                                map23.put(interfaceC0527mx, aVarE7.a());
                            }
                        }
                        i5++;
                        map8 = map11;
                        map7 = map12;
                    }
                    break;
                    break;
                }
                map9 = map4;
                i5 = 0;
                while (i5 < list.size()) {
                    jD = ((AbstractC0811uu) list.get(i5)).d();
                    map11 = map8;
                    if (map11.containsKey(Integer.valueOf(i5))) {
                        abstractC0928y4 = (AbstractC0928y3) map11.get(Integer.valueOf(i5));
                        c0322h6A4 = Mt.a(abstractC0928y4.d(), jD);
                        if (c0322h6A4 != null) {
                            map9.put(abstractC0928y4, abstractC0928y4.h(c0322h6A4));
                        }
                        map12 = map7;
                    } else {
                        map12 = map7;
                        if (map12.containsKey(Integer.valueOf(i5))) {
                            throw new AssertionError(str);
                        }
                        interfaceC0527mx = (InterfaceC0527mx) map12.get(Integer.valueOf(i5));
                        lt2 = (Lt) map23.get(interfaceC0527mx);
                        c0322h6A3 = Mt.a(lt2.c(), jD);
                        if (c0322h6A3 != null) {
                            C0248f4.a aVarE8 = lt2.e();
                            aVarE8.d = c0322h6A3;
                            map23.put(interfaceC0527mx, aVarE8.a());
                        }
                    }
                    i5++;
                    map8 = map11;
                    map7 = map12;
                }
                break;
            }
            List list12 = list3;
            if (!((Size) list2.get(i30)).equals(list12.get(i30))) {
                map9 = map4;
                break;
            }
            i30++;
            list3 = list12;
        }
        return new Pair(map23, map9);
    }

    public final Pair h(int i, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i2, HashMap map, HashMap map2) {
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC0928y3 abstractC0928y3 = (AbstractC0928y3) it.next();
            arrayList4.add(abstractC0928y3.f());
            if (map != null) {
                map.put(Integer.valueOf(arrayList4.size() - 1), abstractC0928y3);
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            Size sizeJ = C0946yl.j(list.get(i3));
            InterfaceC0527mx interfaceC0527mx = (InterfaceC0527mx) arrayList2.get(((Integer) arrayList3.get(i3)).intValue());
            int iT = interfaceC0527mx.t();
            arrayList4.add(AbstractC0811uu.e(i, iT, sizeJ, j(iT)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList4.size() - 1), interfaceC0527mx);
            }
            i2 = i(i2, interfaceC0527mx.t(), sizeJ);
        }
        return new Pair(arrayList4, Integer.valueOf(i2));
    }

    public final int i(int i, int i2, Size size) {
        int i3;
        try {
            double outputMinFrameDuration = C0946yl.i(this.i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i2, size);
            Double.isNaN(outputMinFrameDuration);
            i3 = (int) (1.0E9d / outputMinFrameDuration);
        } catch (Exception unused) {
            i3 = 0;
        }
        return Math.min(i, i3);
    }

    public final C0534n4 j(int i) {
        StreamConfigurationMap streamConfigurationMapI;
        ArrayList arrayList = this.r;
        if (!arrayList.contains(Integer.valueOf(i))) {
            k(this.q.b, C0131bt.d, i);
            k(this.q.d, C0131bt.f, i);
            Map<Integer, Size> map = this.q.f;
            K6 k6 = this.i;
            Size sizeC = c(k6.b().a.a, i, true);
            if (sizeC != null) {
                map.put(Integer.valueOf(i), sizeC);
            }
            Map<Integer, Size> map2 = this.q.g;
            if (Build.VERSION.SDK_INT >= 31 && this.p && (streamConfigurationMapI = C0946yl.i(k6.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION))) != null) {
                map2.put(Integer.valueOf(i), c(streamConfigurationMapI, i, true));
            }
            arrayList.add(Integer.valueOf(i));
        }
        return this.q;
    }

    public final void k(Map<Integer, Size> map, Size size, int i) {
        if (this.n) {
            Size sizeC = c(this.i.b().a.a, i, false);
            Integer numValueOf = Integer.valueOf(i);
            if (sizeC != null) {
                size = C0946yl.j(Collections.min(Arrays.asList(size, sizeC), new C0898x9(false)));
            }
            map.put(numValueOf, size);
        }
    }
}
