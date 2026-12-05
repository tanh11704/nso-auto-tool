package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.opengl.Matrix;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.util.Base64;
import android.view.View;
import android.view.ViewParent;
import com.android.dx.command.dexer.Main;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: mf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FontsContractCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0509mf implements InterfaceC0452ku.c {
    public static volatile boolean a;
    public static volatile boolean b;
    public static C0509mf c;
    public static Nx d;
    public static Field e;
    public static boolean f;
    public static Method g;
    public static boolean h;
    public static Method i;
    public static boolean j;
    public static Field k;
    public static boolean l;

    public static void D(View view, C0551nl c0551nl) {
        C0150cd c0150cd = c0551nl.b.b;
        if (c0150cd == null || !c0150cd.a) {
            return;
        }
        float fG = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fG += Fx.g((View) parent);
        }
        C0551nl.b bVar = c0551nl.b;
        if (bVar.m != fG) {
            bVar.m = fG;
            c0551nl.q();
        }
    }

    public static void I(File file, File file2, String str) throws IOException {
        pz pzVar = new pz(file);
        C0759te c0759teA = pzVar.a(str);
        if (c0759teA == null) {
            throw new IOException("Entry '" + str + "' not found in zip: " + file);
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(pzVar.o(c0759teA));
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2), 8096);
            try {
                byte[] bArr = new byte[8096];
                while (true) {
                    int i2 = bufferedInputStream.read(bArr);
                    if (i2 == -1) {
                        bufferedOutputStream.close();
                        bufferedInputStream.close();
                        return;
                    }
                    bufferedOutputStream.write(bArr, 0, i2);
                }
            } catch (Throwable th) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th4) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                } catch (Exception unused2) {
                }
            }
            throw th3;
        }
    }

    public static Class J(Class cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        return cls == Void.TYPE ? Void.class : cls;
    }

    public static void b(StringBuilder sb, Object obj, Uf uf) {
        if (uf != null) {
            sb.append((CharSequence) uf.d(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static void c(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void d(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void e(int i2, int i3, int i4, String str) {
        if (i2 < i3) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too low)");
        }
        if (i2 <= i4) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too high)");
    }

    public static void f(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void g(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    public static int h(Context context, String str) {
        int iA;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        int i2 = Build.VERSION.SDK_INT;
        String strD = i2 >= 23 ? P2.d(str) : null;
        if (strD != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int iMyUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            int iC = 1;
            if (iMyUid2 == iMyUid && C0876wn.a(packageName2, packageName)) {
                if (i2 >= 29) {
                    AppOpsManager appOpsManagerC = Q2.c(context);
                    iA = Q2.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                    if (iA == 0) {
                        iA = Q2.a(appOpsManagerC, strD, iMyUid, Q2.b(context));
                    }
                } else if (i2 >= 23) {
                    iC = P2.c(Y.f(P2.a(context, C0102b0.j())), strD, packageName);
                }
                if (iA != 0) {
                    return -2;
                }
            } else if (i2 >= 23) {
                iC = P2.c(Y.f(P2.a(context, C0102b0.j())), strD, packageName);
            }
            iA = iC;
            if (iA != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static void i(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static int j(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    public static void l(File file, File file2) throws IOException {
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.isDirectory() && !parentFile.mkdirs()) {
            throw new IOException("Can't create directory: " + parentFile);
        }
        try {
            Main.main(new String[]{"--no-optimize", "--core-library", "--output=" + file2.getAbsolutePath(), file.getAbsolutePath()});
        } catch (IOException e2) {
            throw e2;
        } catch (Throwable th) {
            throw new IOException("DEX conversion failed", th);
        }
    }

    public static C0548ni m(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new C0736sr() : new C0219eb();
        }
        return new C0736sr();
    }

    public static final C0271fr.a n(Throwable th) {
        Bi.e("exception", th);
        return new C0271fr.a(th);
    }

    public static String o(byte[] bArr, boolean z, Charset charset) {
        if (charset != null) {
            return new String(bArr, charset);
        }
        return z ? new String(bArr, Ai.a) : new String(bArr, Ai.b);
    }

    public static final void p(File file) {
        if (file.delete()) {
            return;
        }
        C0101b.c.y(C0101b.b, "Could not delete file: " + file);
    }

    public static Serializable q(String str) {
        if (str != null) {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(Base64.decode(str, 0)));
                try {
                    Object object = objectInputStream.readObject();
                    if (Ja.class.isInstance(object)) {
                        Serializable serializable = (Serializable) Ja.class.cast(object);
                        C0548ni.l(objectInputStream, null);
                        return serializable;
                    }
                    C0548ni.l(objectInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0548ni.l(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            } catch (ClassNotFoundException e3) {
                e3.printStackTrace();
            }
        }
        return null;
    }

    public static C0759te r(rz rzVar, String str) throws oz {
        if (rzVar == null) {
            throw new oz(P5.l("zip model is null, cannot determine file header with exact match for fileName: ", str));
        }
        if (str == null || str.trim().length() <= 0) {
            throw new oz(P5.l("file name is null, cannot determine file header with exact match for fileName: ", str));
        }
        C0646q8 c0646q8 = rzVar.b;
        if (c0646q8 == null) {
            throw new oz(P5.l("central directory is null, cannot determine file header with exact match for fileName: ", str));
        }
        List list = (List) c0646q8.c;
        if (list == null) {
            throw new oz(P5.l("file Headers are null, cannot determine file header with exact match for fileName: ", str));
        }
        if (list.size() == 0) {
            return null;
        }
        for (C0759te c0759te : (List) rzVar.b.c) {
            String str2 = c0759te.j;
            if (str2 != null && str2.trim().length() > 0 && str.equalsIgnoreCase(str2)) {
                return c0759te;
            }
        }
        return null;
    }

    public static final Class s(InterfaceC0441kj interfaceC0441kj) {
        Bi.e("<this>", interfaceC0441kj);
        Class<?> clsA = ((V8) interfaceC0441kj).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static SimpleDateFormat u(int i2, int i3) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            str = "EEEE, MMMM d, yyyy";
        } else if (i2 == 1) {
            str = "MMMM d, yyyy";
        } else if (i2 == 2) {
            str = "MMM d, yyyy";
        } else {
            if (i2 != 3) {
                throw new IllegalArgumentException(Yt.c(i2, "Unknown DateFormat style: "));
            }
            str = "M/d/yy";
        }
        sb.append(str);
        sb.append(" ");
        if (i3 == 0 || i3 == 1) {
            str2 = "h:mm:ss a z";
        } else if (i3 == 2) {
            str2 = "h:mm:ss a";
        } else {
            if (i3 != 3) {
                throw new IllegalArgumentException(Yt.c(i3, "Unknown DateFormat style: "));
            }
            str2 = "h:mm a";
        }
        sb.append(str2);
        return new SimpleDateFormat(sb.toString(), Locale.US);
    }

    public static void v(float[] fArr, float f2) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, f2, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public static void w(float[] fArr) {
        Matrix.translateM(fArr, 0, 0.0f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.0f, -0.5f, 0.0f);
    }

    public static Ol x(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    Ol ol = new Ol();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    ol.b = byteBufferDuplicate;
                    ol.a = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    ol.c = i7;
                    ol.d = ol.b.getShort(i7);
                    return ol;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final String y(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i2 = reader.read(cArr);
        while (i2 >= 0) {
            stringWriter.write(cArr, 0, i2);
            i2 = reader.read(cArr);
        }
        String string = stringWriter.toString();
        Bi.d("buffer.toString()", string);
        return string;
    }

    public void C(View view, int i2, int i3, int i4, int i5) {
        if (!j) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
                i = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            j = true;
        }
        Method method = i;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2.getCause());
            }
        }
    }

    public void E(View view, float f2) {
        Float f3 = (Float) view.getTag(2131296760);
        if (f3 != null) {
            view.setAlpha(f3.floatValue() * f2);
        } else {
            view.setAlpha(f2);
        }
    }

    public void F(int i2, View view) {
        if (!l) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                k = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            l = true;
        }
        Field field = k;
        if (field != null) {
            try {
                k.setInt(view, i2 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void G(View view, android.graphics.Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            G(view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        android.graphics.Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    public void H(View view, android.graphics.Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            H(view2, matrix);
            matrix.postTranslate(view2.getScrollX(), view2.getScrollY());
        }
        matrix.postTranslate(-view.getLeft(), -view.getTop());
        android.graphics.Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        android.graphics.Matrix matrix3 = new android.graphics.Matrix();
        if (matrix2.invert(matrix3)) {
            matrix.postConcat(matrix3);
        }
    }

    @Override // defpackage.InterfaceC0452ku.c
    public InterfaceC0452ku a(InterfaceC0452ku.b bVar) {
        return new Mf(bVar.a, bVar.b, bVar.c);
    }

    public void k(View view) {
        if (view.getVisibility() == 0) {
            view.setTag(2131296760, null);
        }
    }

    public float t(View view) {
        Float f2 = (Float) view.getTag(2131296760);
        return f2 != null ? view.getAlpha() / f2.floatValue() : view.getAlpha();
    }

    public void z(View view) {
        if (view.getTag(2131296760) == null) {
            view.setTag(2131296760, Float.valueOf(view.getAlpha()));
        }
    }

    public void A(boolean z) {
    }

    public void B(boolean z) {
    }
}
