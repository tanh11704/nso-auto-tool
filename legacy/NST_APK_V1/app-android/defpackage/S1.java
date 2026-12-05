package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class S1 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Context c;

    public /* synthetic */ S1(Context context, int i) {
        this.b = i;
        this.c = context;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    @Override // java.lang.Runnable
    public final void run() {
        C0228ek c0228ek;
        Object systemService;
        Context contextG;
        switch (this.b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 33) {
                    Context context = this.c;
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (C0107b5.a()) {
                            Iterator<WeakReference<T1>> it = T1.h.iterator();
                            while (true) {
                                Kk.a aVar = (Kk.a) it;
                                if (aVar.hasNext()) {
                                    T1 t1 = (T1) ((WeakReference) aVar.next()).get();
                                    if (t1 != null && (contextG = t1.g()) != null) {
                                        systemService = contextG.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                c0228ek = new C0228ek(new C0336hk(T1.b.a(systemService)));
                            } else {
                                c0228ek = C0228ek.b;
                            }
                        } else {
                            c0228ek = T1.d;
                            if (c0228ek == null) {
                                c0228ek = C0228ek.b;
                            }
                        }
                        if (c0228ek.a.isEmpty()) {
                            String strB = O2.b(context);
                            Object systemService2 = context.getSystemService("locale");
                            if (systemService2 != null) {
                                T1.b.b(systemService2, T1.a.a(strB));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                T1.g = true;
                break;
            default:
                Context context2 = this.c;
                I3.b = null;
                try {
                    Toast.makeText(context2, 2131820659, 1).show();
                    break;
                } catch (Exception unused) {
                }
                Fw.b().h(context2, new G3(0));
                break;
        }
    }
}
