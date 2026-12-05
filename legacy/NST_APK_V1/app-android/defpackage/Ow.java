package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: TypefaceCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ow {
    public static final Ww a;
    public static final C0873wk<String, Typeface> b;

    /* JADX INFO: compiled from: TypefaceCompat.java */
    public static class a extends C0509mf {
        public final Yq.f m;

        public a(Yq.f fVar) {
            this.m = fVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new Tw();
        } else if (i >= 28) {
            a = new Sw();
        } else if (i >= 26) {
            a = new Rw();
        } else if (i >= 24) {
            Method method = Qw.d;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                a = new Qw();
            } else if (i >= 21) {
                a = new Pw();
            } else {
                a = new Ww();
            }
        } else if (i >= 21) {
            a = new Pw();
        } else {
            a = new Ww();
        }
        b = new C0873wk<>(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    public static Typeface a(Context context, C0401jf.b bVar, Resources resources, int i, String str, int i2, int i3, Yq.f fVar, boolean z) {
        Typeface typefaceA;
        Typeface typefaceCreate;
        int i4 = 20;
        if (bVar instanceof C0401jf.e) {
            C0401jf.e eVar = (C0401jf.e) bVar;
            String str2 = eVar.d;
            typefaceA = null;
            boolean z2 = false;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (fVar != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0459l1(fVar, i4, typefaceCreate));
                }
                return typefaceCreate;
            }
            if (!z ? fVar == null : eVar.c == 0) {
                z2 = true;
            }
            int i5 = z ? eVar.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            a aVar = new a(fVar);
            C0364ic c0364ic = eVar.a;
            C0678r5 c0678r5 = new C0678r5(aVar, handler);
            if (z2) {
                C0873wk<String, Typeface> c0873wk = Cif.a;
                String str3 = ((String) c0364ic.f) + "-" + i3;
                Typeface typefaceA2 = Cif.a.a(str3);
                if (typefaceA2 != null) {
                    handler.post(new RunnableC0427k5(aVar, typefaceA2));
                    typefaceA = typefaceA2;
                } else if (i5 == -1) {
                    Cif.a aVarA = Cif.a(str3, context, c0364ic, i3);
                    c0678r5.a(aVarA);
                    typefaceA = aVarA.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    Cif.a aVar2 = (Cif.a) Cif.b.submit(new CallableC0223ef(str3, context, c0364ic, i3)).get(i5, TimeUnit.MILLISECONDS);
                                    c0678r5.a(aVar2);
                                    typefaceA = aVar2.a;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused2) {
                        c0678r5.b.post(new RunnableC0643q5(c0678r5.a, -3));
                    }
                }
            } else {
                C0873wk<String, Typeface> c0873wk2 = Cif.a;
                String str4 = ((String) c0364ic.f) + "-" + i3;
                Typeface typefaceA3 = Cif.a.a(str4);
                if (typefaceA3 != null) {
                    handler.post(new RunnableC0427k5(aVar, typefaceA3));
                    typefaceA = typefaceA3;
                } else {
                    C0259ff c0259ff = new C0259ff(c0678r5);
                    synchronized (Cif.c) {
                        try {
                            Ms<String, ArrayList<InterfaceC0863wa<Cif.a>>> ms = Cif.d;
                            ArrayList<InterfaceC0863wa<Cif.a>> orDefault = ms.getOrDefault(str4, null);
                            if (orDefault != null) {
                                orDefault.add(c0259ff);
                            } else {
                                ArrayList<InterfaceC0863wa<Cif.a>> arrayList = new ArrayList<>();
                                arrayList.add(c0259ff);
                                ms.put(str4, arrayList);
                                Cif.b.execute(new Qq(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new CallableC0295gf(str4, context, c0364ic, i3), new C0331hf(str4)));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            typefaceA = a.a(context, (C0401jf.c) bVar, resources, i3);
            if (fVar != null) {
                if (typefaceA != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0459l1(fVar, i4, typefaceA));
                } else {
                    fVar.a(-3);
                }
            }
        }
        if (typefaceA != null) {
            b.b(b(resources, i, str, i2, i3), typefaceA);
        }
        return typefaceA;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
