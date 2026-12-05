package defpackage;

import android.os.Build;
import android.util.Size;
import android.view.Surface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: go, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0304go implements C0089ao.a {
    public final Object a;

    /* JADX INFO: renamed from: go$a */
    /* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
    public static final class a {
        public final List<Surface> a;
        public final Size b;
        public final int c;
        public final int d;
        public String e;
        public boolean f = false;
        public long g = 1;

        public a(Surface surface) {
            Size sizeJ;
            int iIntValue;
            int iIntValue2 = 0;
            this.a = Collections.singletonList(surface);
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("getSurfaceSize", Surface.class);
                declaredMethod.setAccessible(true);
                sizeJ = C0946yl.j(declaredMethod.invoke(null, surface));
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                C0622pk.c("OutputConfigCompat", "Unable to retrieve surface size.", e);
                sizeJ = null;
            }
            this.b = sizeJ;
            try {
                Method declaredMethod2 = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("detectSurfaceType", Surface.class);
                if (Build.VERSION.SDK_INT < 22) {
                    declaredMethod2.setAccessible(true);
                }
                iIntValue2 = ((Integer) declaredMethod2.invoke(null, surface)).intValue();
            } catch (ClassNotFoundException e2) {
                e = e2;
                C0622pk.c("OutputConfigCompat", "Unable to retrieve surface format.", e);
            } catch (IllegalAccessException e3) {
                e = e3;
                C0622pk.c("OutputConfigCompat", "Unable to retrieve surface format.", e);
            } catch (NoSuchMethodException e4) {
                e = e4;
                C0622pk.c("OutputConfigCompat", "Unable to retrieve surface format.", e);
            } catch (InvocationTargetException e5) {
                e = e5;
                C0622pk.c("OutputConfigCompat", "Unable to retrieve surface format.", e);
            }
            this.c = iIntValue2;
            try {
                iIntValue = ((Integer) Surface.class.getDeclaredMethod("getGenerationId", null).invoke(surface, null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e6) {
                C0622pk.c("OutputConfigCompat", "Unable to retrieve surface generation id.", e6);
                iIntValue = -1;
            }
            this.d = iIntValue;
        }

        public final boolean equals(Object obj) {
            String str;
            String str2;
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.b.equals(aVar.b) || this.c != aVar.c || this.d != aVar.d || this.f != aVar.f || this.g != aVar.g || ((str = this.e) != (str2 = aVar.e) && (str == null || !str.equals(str2)))) {
                return false;
            }
            List<Surface> list = this.a;
            int size = list.size();
            List<Surface> list2 = aVar.a;
            int iMin = Math.min(size, list2.size());
            for (int i = 0; i < iMin; i++) {
                if (list.get(i) != list2.get(i)) {
                    return false;
                }
            }
            return true;
        }

        public final int hashCode() {
            int iHashCode = this.a.hashCode() ^ 31;
            int i = this.d ^ ((iHashCode << 5) - iHashCode);
            int iHashCode2 = this.b.hashCode() ^ ((i << 5) - i);
            int i2 = this.c ^ ((iHashCode2 << 5) - iHashCode2);
            int i3 = (this.f ? 1 : 0) ^ ((i2 << 5) - i2);
            int i4 = (i3 << 5) - i3;
            String str = this.e;
            int iHashCode3 = (str == null ? 0 : str.hashCode()) ^ i4;
            int i5 = (iHashCode3 << 5) - iHashCode3;
            long j = this.g;
            return ((int) (j ^ (j >>> 32))) ^ i5;
        }
    }

    public C0304go(Surface surface) {
        this.a = new a(surface);
    }

    @Override // defpackage.C0089ao.a
    public Surface a() {
        List<Surface> list = ((a) this.a).a;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    @Override // defpackage.C0089ao.a
    public void c(Surface surface) {
        if (a() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!i()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    @Override // defpackage.C0089ao.a
    public void d(long j) {
        ((a) this.a).g = j;
    }

    @Override // defpackage.C0089ao.a
    public String e() {
        return ((a) this.a).e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0304go)) {
            return false;
        }
        Object obj2 = ((C0304go) obj).a;
        Object obj3 = this.a;
        return obj3 == obj2 || (obj3 != null && obj3.equals(obj2));
    }

    @Override // defpackage.C0089ao.a
    public void f() {
        ((a) this.a).f = true;
    }

    @Override // defpackage.C0089ao.a
    public Object g() {
        return null;
    }

    @Override // defpackage.C0089ao.a
    public void h(String str) {
        ((a) this.a).e = str;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public boolean i() {
        return ((a) this.a).f;
    }

    public C0304go(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.C0089ao.a
    public void b(long j) {
    }
}
