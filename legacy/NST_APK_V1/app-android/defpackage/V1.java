package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class V1 implements Hn, InterfaceC0827va, InterfaceC0804un, InterfaceC0784u3, Xs {
    public final /* synthetic */ int b;
    public Object c;

    public /* synthetic */ V1(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    public Go a(String str) {
        ArrayList<Go> arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = new ArrayList();
        for (Go go : arrayList) {
            if (go.a.equals(str)) {
                arrayList2.add(go);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        if (arrayList2.size() <= 1 || ((Go) arrayList2.get(0)).a()) {
            return (Go) V0.n(arrayList2, 1);
        }
        throw new Zo("unexpected multiple chunks id=".concat(str));
    }

    @Override // defpackage.InterfaceC0827va
    public void accept(Object obj) {
        this.c = (InterfaceC0865wc) obj;
    }

    @Override // defpackage.InterfaceC0784u3
    public Xj apply(Object obj) {
        return C0797ug.c(((InterfaceC0654qg) this.c).mo0apply(obj));
    }

    @Override // defpackage.Hn
    public Ty b(View view, Ty ty) {
        WindowInsets windowInsetsF;
        Ty.e bVar;
        int iD = ty.d();
        int iC0 = ((U1) this.c).c0(ty, null);
        if (iD != iC0) {
            int iB = ty.b();
            int iC = ty.c();
            int iA = ty.a();
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                bVar = new Ty.d(ty);
            } else if (i >= 29) {
                bVar = new Ty.c(ty);
            } else {
                bVar = i >= 20 ? new Ty.b(ty) : new Ty.e(ty);
            }
            bVar.g(C0476li.b(iB, iC0, iC, iA));
            ty = bVar.b();
        }
        AtomicInteger atomicInteger = Fx.a;
        if (Build.VERSION.SDK_INT < 21 || (windowInsetsF = ty.f()) == null) {
            return ty;
        }
        WindowInsets windowInsetsB = Fx.h.b(view, windowInsetsF);
        return !windowInsetsB.equals(windowInsetsF) ? Ty.g(view, windowInsetsB) : ty;
    }

    @Override // defpackage.Xs
    public void g(Ss.a aVar) {
        aVar.a(((Callable) this.c).call());
    }

    @Override // defpackage.InterfaceC0804un
    public Object k() {
        Type type = (Type) this.c;
        if (!(type instanceof ParameterizedType)) {
            throw new C0078aj("Invalid EnumMap type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        throw new C0078aj("Invalid EnumMap type: " + type.toString());
    }

    public String toString() {
        switch (this.b) {
            case 2:
                return "ChunkList: read: " + ((ArrayList) this.c).size();
            default:
                return super.toString();
        }
    }

    public V1(LinearLayout linearLayout, TextView textView, SeekBar seekBar) {
        this.b = 5;
        this.c = textView;
    }

    public V1(int i) {
        this.b = i;
        switch (i) {
            case 3:
                break;
            case 8:
                this.c = new ArrayDeque();
                break;
            case 9:
                this.c = (C0187de) Zb.a.b(C0187de.class);
                break;
            default:
                this.c = new ArrayList();
                break;
        }
    }

    public V1(ArrayList arrayList, Sq sq) {
        this.b = 1;
        this.c = sq;
    }
}
