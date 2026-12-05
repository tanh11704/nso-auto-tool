package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentSkipListMap;
import javax.wireless.messaging.MessageConnection;

/* JADX INFO: renamed from: mb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DebugStrings.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C0505mb implements InterfaceC0574o8, InterfaceC0804un {
    public static final Object c = new Object();
    public static final float[][] d = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] e = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] f = {95.047f, 100.0f, 108.883f};
    public static final float[][] g = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final Object[] h = new Object[0];
    public static final C0755ta i;
    public static final C0755ta j;
    public static final C0755ta k;
    public static final C0755ta l;
    public static final C0755ta m;
    public static final C0615pd n;
    public static final C0505mb o;
    public static final C0505mb p;
    public final /* synthetic */ int b;

    static {
        int i2 = 2;
        i = new C0755ta("COMPLETING_ALREADY", i2);
        j = new C0755ta("COMPLETING_WAITING_CHILDREN", i2);
        k = new C0755ta("COMPLETING_RETRY", i2);
        l = new C0755ta("TOO_LATE_TO_CANCEL", i2);
        m = new C0755ta("SEALED", i2);
        new C0615pd(false);
        n = new C0615pd(true);
        o = new C0505mb(5);
        p = new C0505mb(6);
    }

    public /* synthetic */ C0505mb(int i2) {
        this.b = i2;
    }

    public static boolean A(byte b, int i2) {
        return ((1 << i2) & ((long) b)) != 0;
    }

    public static boolean B(EditText editText) {
        return editText.getInputType() != 0;
    }

    public static float C(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static List D(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        Bi.d("singletonList(element)", listSingletonList);
        return listSingletonList;
    }

    public static Jg E() {
        if (Ek.a != null) {
            return Ek.a;
        }
        synchronized (Ek.class) {
            try {
                if (Ek.a == null) {
                    Ek.a = new Jg(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Ek.a;
    }

    public static void F(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof Yy) {
                editorInfo.hintText = ((Yy) parent).a();
                return;
            }
        }
    }

    public static void G(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Animator animator = (Animator) arrayList.get(i2);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static final Cursor H(AbstractC0485lr abstractC0485lr, InterfaceC0524mu interfaceC0524mu) {
        Bi.e("db", abstractC0485lr);
        return abstractC0485lr.m(interfaceC0524mu, null);
    }

    public static String I(File file) {
        Charset charset = C0825v8.a;
        Bi.e("<this>", file);
        Bi.e("charset", charset);
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strY = C0509mf.y(inputStreamReader);
            C0548ni.l(inputStreamReader, null);
            return strY;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0548ni.l(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static void J(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final Object[] K(Collection collection) {
        Bi.e("collection", collection);
        int size = collection.size();
        Object[] objArr = h;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                Bi.d("copyOf(result, newSize)", objArrCopyOf);
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i3);
                Bi.d("copyOf(result, size)", objArrCopyOf2);
                return objArrCopyOf2;
            }
            i2 = i3;
        }
    }

    public static final Object[] L(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        Bi.e("collection", collection);
        objArr.getClass();
        int size = collection.size();
        int i2 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            Bi.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", objNewInstance);
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                Bi.d("copyOf(result, newSize)", objArrCopyOf);
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i3] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i3);
                Bi.d("copyOf(result, size)", objArrCopyOf2);
                return objArrCopyOf2;
            }
            i2 = i3;
        }
    }

    public static byte[] M(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public static final String N(Ha ha) {
        Object objN;
        try {
            objN = ha + '@' + u(ha);
        } catch (Throwable th) {
            objN = C0509mf.n(th);
        }
        if (C0271fr.a(objN) != null) {
            objN = ((Object) ha.getClass().getName()) + '@' + u(ha);
        }
        return (String) objN;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0025 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0026  */
    public static final C0135bx O(Ga ga, Ma ma) {
        C0135bx c0135bx;
        if (!(ga instanceof Sa) || ma.get(C0170cx.b) == null) {
            return null;
        }
        Sa saB = (Sa) ga;
        while (!(saB instanceof C0650qc) && (saB = saB.b()) != null) {
            if (saB instanceof C0135bx) {
                c0135bx = (C0135bx) saB;
                if (c0135bx == null) {
                    return c0135bx;
                }
                throw null;
            }
        }
        c0135bx = null;
        if (c0135bx == null) {
            return c0135bx;
        }
        throw null;
    }

    public static void P(File file, String str) {
        Charset charset = C0825v8.a;
        Bi.e("<this>", file);
        Bi.e(MessageConnection.TEXT_MESSAGE, str);
        Bi.e("charset", charset);
        byte[] bytes = str.getBytes(charset);
        Bi.d("this as java.lang.String).getBytes(charset)", bytes);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bytes);
            C0548ni.l(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0548ni.l(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static float Q() {
        double d2 = 50.0f;
        Double.isNaN(d2);
        return ((float) Math.pow((d2 + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    public static D7 o(C0500m6 c0500m6) {
        int i2 = c0500m6.b;
        if (i2 == 1 || i2 != 2) {
        }
        return new D7(c0500m6);
    }

    public static ExecutorC0470lc p() {
        if (ExecutorC0470lc.b != null) {
            return ExecutorC0470lc.b;
        }
        synchronized (ExecutorC0470lc.class) {
            try {
                if (ExecutorC0470lc.b == null) {
                    ExecutorC0470lc.b = new ExecutorC0470lc();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ExecutorC0470lc.b;
    }

    public static final InterfaceC0254fa q(Ja ja, Class cls) {
        Bi.e("<this>", ja);
        Bi.e("c", cls);
        C0101b c0101b = C0101b.a;
        for (InterfaceC0254fa interfaceC0254fa : ja.A) {
            C0101b c0101b2 = C0101b.a;
            if (cls.isAssignableFrom(interfaceC0254fa.getClass())) {
                return interfaceC0254fa;
            }
        }
        return null;
    }

    public static C0270fq r(K6 k6) {
        ArrayList arrayList = new ArrayList();
        Integer num = (Integer) k6.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null && num.intValue() == 2) {
            arrayList.add(new T0(k6));
        }
        Integer num2 = (Integer) k6.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num2 != null && num2.intValue() == 2 && Build.VERSION.SDK_INT == 21) {
            arrayList.add(new C0712s3());
        }
        HashSet hashSet = Ui.a;
        String str = Build.DEVICE;
        Locale locale = Locale.US;
        if (hashSet.contains(str.toLowerCase(locale))) {
            arrayList.add(new Ui());
        }
        Integer num3 = (Integer) k6.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num3 != null && num3.intValue() == 2) {
            arrayList.add(new C0786u5(k6));
        }
        List<String> list = Bh.a;
        String str2 = Build.MODEL;
        if (Bh.a.contains(str2.toUpperCase(locale)) && ((Integer) k6.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            arrayList.add(new Bh());
        }
        List<String> list2 = C0824v7.a;
        if (C0824v7.a.contains(str2.toUpperCase(locale)) && ((Integer) k6.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            arrayList.add(new C0824v7());
        }
        String str3 = Build.BRAND;
        if (("motorola".equalsIgnoreCase(str3) && "MotoG3".equalsIgnoreCase(str2)) || (("samsung".equalsIgnoreCase(str3) && "SM-G532F".equalsIgnoreCase(str2)) || ("samsung".equalsIgnoreCase(str3) && "SM-J700F".equalsIgnoreCase(str2)))) {
            arrayList.add(new iz());
        }
        Iterator<String> it = Ge.a.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith(it.next())) {
                if (((Integer) k6.a(CameraCharacteristics.LENS_FACING)).intValue() != 1) {
                    break;
                }
                arrayList.add(new Ge());
                break;
            }
        }
        if (Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) k6.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            arrayList.add(new W0());
        }
        Integer num4 = (Integer) k6.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num4 != null && num4.intValue() == 2) {
            arrayList.add(new C0362ia());
        }
        Integer num5 = (Integer) k6.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num5 != null && num5.intValue() == 2) {
            arrayList.add(new C0591op());
        }
        Integer num6 = (Integer) k6.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num6 != null && num6.intValue() == 2) {
            arrayList.add(new C0394j8());
        }
        List<String> list3 = C0870wh.a;
        String str4 = Build.MODEL;
        Locale locale2 = Locale.US;
        boolean z = C0870wh.b.contains(str4.toLowerCase(locale2)) && ((Integer) k6.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
        boolean zContains = C0870wh.a.contains(str4.toLowerCase(locale2));
        if (z || zContains) {
            arrayList.add(new C0870wh());
        }
        List<String> list4 = Ch.a;
        if (Ch.a.contains(str4.toLowerCase(locale2)) && ((Integer) k6.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            arrayList.add(new Ch());
        }
        List<String> list5 = C0834vh.a;
        if (C0834vh.a.contains(str4.toLowerCase(locale2)) && ((Integer) k6.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            arrayList.add(new C0834vh());
        }
        return new C0270fq(arrayList);
    }

    public static final int s(Cursor cursor, String str) {
        Bi.e("c", cursor);
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        int i2 = -1;
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        Bi.d("columnNames", columnNames);
        String strConcat = ".".concat(str);
        String str2 = "." + str + '`';
        int length = columnNames.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            String str3 = columnNames[i3];
            int i5 = i4 + 1;
            if (str3.length() >= str.length() + 2) {
                Bi.e("suffix", strConcat);
                if (!str3.endsWith(strConcat)) {
                    if (str3.charAt(0) == '`') {
                        Bi.e("suffix", str2);
                        if (str3.endsWith(str2)) {
                        }
                    } else {
                        continue;
                    }
                }
                i2 = i4;
                break;
            }
            i3++;
            i4 = i5;
        }
        return i2;
    }

    public static final int t(Cursor cursor, String str) {
        String strC;
        Bi.e("c", cursor);
        int iS = s(cursor, str);
        if (iS >= 0) {
            return iS;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            Bi.d("c.columnNames", columnNames);
            strC = C0641q3.C(columnNames);
        } catch (Exception unused) {
            strC = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + strC);
    }

    public static final String u(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final InterfaceC0254fa v(Ja ja) {
        Bi.e("<this>", ja);
        InterfaceC0254fa interfaceC0254faQ = q(ja, C0185dc.class);
        if (interfaceC0254faQ != null) {
            return interfaceC0254faQ;
        }
        throw new IllegalArgumentException(C0185dc.class.getName().concat(" is no registered configuration"));
    }

    public static final void w(Ma ma, Throwable th) {
        try {
            Oa oa = (Oa) ma.get(Oa.a.b);
            if (oa == null) {
                Pa.a(ma, th);
            } else {
                oa.handleException(ma, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                C0548ni.b(runtimeException, th);
                th = runtimeException;
            }
            Pa.a(ma, th);
        }
    }

    public static int x(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f;
        return C0826v9.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static Ga y(Ga ga) {
        Bi.e("<this>", ga);
        Ha ha = ga instanceof Ha ? (Ha) ga : null;
        if (ha == null || (ga = ha.b) != null) {
            return ga;
        }
        ha.getClass();
        Bi.b(null);
        throw null;
    }

    public static Hi z() {
        if (Hi.c != null) {
            return Hi.c;
        }
        synchronized (Hi.class) {
            try {
                if (Hi.c == null) {
                    Hi.c = new Hi();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Hi.c;
    }

    @Override // defpackage.InterfaceC0574o8
    public float a() {
        throw null;
    }

    @Override // defpackage.InterfaceC0574o8
    public void b() {
        throw null;
    }

    @Override // defpackage.InterfaceC0574o8
    public void c() {
        int i2 = C0593or.a;
    }

    @Override // defpackage.InterfaceC0574o8
    public float d() {
        throw null;
    }

    @Override // defpackage.InterfaceC0574o8
    public float e() {
        throw null;
    }

    @Override // defpackage.InterfaceC0574o8
    public void g(float f2) {
        throw null;
    }

    @Override // defpackage.InterfaceC0574o8
    public float h() {
        throw null;
    }

    @Override // defpackage.InterfaceC0574o8
    public void i(float f2) {
        throw null;
    }

    @Override // defpackage.InterfaceC0574o8
    public void j(float f2) {
        throw null;
    }

    @Override // defpackage.InterfaceC0804un
    public Object k() {
        switch (this.b) {
            case 17:
                return new ConcurrentSkipListMap();
            case 18:
                return new TreeMap();
            case 19:
                return new Hj();
            default:
                return new ArrayDeque();
        }
    }

    @Override // defpackage.InterfaceC0574o8
    public float l() {
        throw null;
    }

    @Override // defpackage.InterfaceC0574o8
    public void m(ColorStateList colorStateList) {
        throw null;
    }

    @Override // defpackage.InterfaceC0574o8
    public ColorStateList n() {
        throw null;
    }

    public String toString() {
        switch (this.b) {
            case 6:
                return "kotlin.Unit";
            default:
                return super.toString();
        }
    }

    public C0505mb() {
        this.b = 14;
        new RectF();
    }

    @Override // defpackage.InterfaceC0574o8
    public void f() {
    }
}
