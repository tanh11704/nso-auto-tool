package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface W9 {

    /* JADX INFO: compiled from: Config.java */
    public static abstract class a<T> {
        public static S3 a(Class cls, String str) {
            return new S3(str, cls, null);
        }

        public abstract String b();

        public abstract Object c();

        public abstract Class<T> d();
    }

    /* JADX INFO: compiled from: Config.java */
    public enum b {
        ALWAYS_OVERRIDE,
        REQUIRED,
        OPTIONAL
    }

    boolean C(a<?> aVar);

    void G(J1 j1);

    b I(a<?> aVar);

    <ValueT> ValueT a(a<ValueT> aVar, b bVar);

    Set<b> e(a<?> aVar);

    <ValueT> ValueT j(a<ValueT> aVar);

    <ValueT> ValueT q(a<ValueT> aVar, ValueT valuet);

    Set<a<?>> w();
}
