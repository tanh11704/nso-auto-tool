package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import com.arthenica.mobileffmpeg.Config;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.EnumSet;

/* JADX INFO: renamed from: q8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CentralDirectory.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0646q8 implements InterfaceC0804un, Rx.b, InterfaceC0224eg, InterfaceC0649qb, Kx {
    public final /* synthetic */ int b;
    public Object c;

    public /* synthetic */ C0646q8(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // Rx.b
    public Ox a(Class cls) {
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    @Override // defpackage.InterfaceC0224eg, defpackage.InterfaceC0654qg
    /* JADX INFO: renamed from: apply */
    public Object mo0apply(Object obj) {
        return (AbstractC0730sl) this.c;
    }

    @Override // defpackage.Kx
    public void b(View view) {
        ((ViewGroupOverlay) this.c).add(view);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // Rx.b
    public Ox c(Class cls, Dm dm) {
        Ox ox = null;
        for (Px px : (Px[]) this.c) {
            if (Bi.a(px.a, cls)) {
                Object objD = px.b.d(dm);
                ox = objD instanceof Ox ? (Ox) objD : null;
            }
        }
        if (ox != null) {
            return ox;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }

    @Override // defpackage.InterfaceC0649qb
    public int d(int i, int i2, byte[] bArr) throws oz {
        if (i < 0 || i2 < 0) {
            throw new oz("one of the input parameters were null in standard decrypt data");
        }
        for (int i3 = i; i3 < i + i2; i3++) {
            int i4 = bArr[i3] & 255;
            mz mzVar = (mz) this.c;
            byte bA = (byte) ((i4 ^ mzVar.a()) & Config.RETURN_CODE_CANCEL);
            mzVar.b(bA);
            bArr[i3] = bA;
        }
        return i2;
    }

    @Override // defpackage.Kx
    public void e(View view) {
        ((ViewGroupOverlay) this.c).remove(view);
    }

    public File[] f() {
        File dir = ((Context) this.c).getDir("ACRA-approved", 0);
        Bi.d("context.getDir(APPROVED_…ME, Context.MODE_PRIVATE)", dir);
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null) {
            return new File[0];
        }
        Object[] array = C0641q3.D(fileArrListFiles, new Jq()).toArray(new File[0]);
        if (array != null) {
            return (File[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // defpackage.InterfaceC0804un
    public Object k() {
        switch (this.b) {
            case 1:
                Constructor constructor = (Constructor) this.c;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e) {
                    throw new AssertionError(e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException("Failed to invoke " + constructor + " with no args", e2);
                } catch (InvocationTargetException e3) {
                    throw new RuntimeException("Failed to invoke " + constructor + " with no args", e3.getTargetException());
                }
            default:
                Type type = (Type) this.c;
                if (!(type instanceof ParameterizedType)) {
                    throw new C0078aj("Invalid EnumSet type: " + type.toString());
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new C0078aj("Invalid EnumSet type: " + type.toString());
        }
    }

    public C0646q8(int i) {
        this.b = i;
        switch (i) {
            case 3:
                this.c = (C0294ge) Zb.a.b(C0294ge.class);
                break;
            case 6:
                this.c = (C0187de) Zb.a.b(C0187de.class);
                break;
            default:
                this.c = new ArrayList();
                break;
        }
    }

    public C0646q8(Context context) {
        this.b = 8;
        Bi.e("context", context);
        this.c = context;
    }

    public C0646q8(char[] cArr, long j, long j2, byte[] bArr) throws oz {
        byte bA;
        this.b = 10;
        mz mzVar = new mz();
        this.c = mzVar;
        if (cArr != null && cArr.length > 0) {
            int[] iArr = mzVar.a;
            iArr[0] = 305419896;
            iArr[1] = 591751049;
            iArr[2] = 878082192;
            for (byte b : Vi.b(cArr)) {
                mzVar.b((byte) (b & 255));
            }
            byte b2 = bArr[0];
            int i = 0;
            while (i < 12) {
                i++;
                if (i == 12 && (bA = (byte) (mzVar.a() ^ b2)) != ((byte) (j >> 24)) && bA != ((byte) (j2 >> 8))) {
                    throw new oz("Wrong password!", 0);
                }
                mzVar.b((byte) (mzVar.a() ^ b2));
                if (i != 12) {
                    b2 = bArr[i];
                }
            }
            return;
        }
        throw new oz("Wrong password!", 0);
    }

    public C0646q8(ViewGroup viewGroup) {
        this.b = 11;
        this.c = viewGroup.getOverlay();
    }

    public C0646q8(Px[] pxArr) {
        this.b = 5;
        Bi.e("initializers", pxArr);
        this.c = pxArr;
    }
}
