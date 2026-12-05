package defpackage;

import android.graphics.Path;
import android.graphics.Typeface;
import android.view.View;
import java.lang.reflect.Modifier;
import java.util.Map;

/* JADX INFO: renamed from: s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseHttpStack.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0713s4 {
    public static C0227ej.a b;

    public static void b(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: ".concat(cls.getName()));
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: ".concat(cls.getName()));
        }
    }

    public abstract Yg c(Oq oq, Map map);

    public abstract Path d(float f, float f2, float f3, float f4);

    public abstract Object e(Class cls);

    public abstract View f(int i);

    public abstract void g(int i);

    public abstract void h(Typeface typeface, boolean z);

    public abstract boolean i();

    public void j(C9 c9) {
        C0840vn.b("observer is null", c9);
        try {
            l(c9);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C0505mb.J(th);
            C0916xr.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public void k(Fn fn) {
        try {
            m(fn);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C0505mb.J(th);
            C0916xr.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void l(C9 c9);

    public abstract void m(Fn fn);

    public D9 n(Sr sr) {
        C0840vn.b("scheduler is null", sr);
        return new D9(this, sr);
    }
}
