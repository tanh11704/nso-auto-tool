package androidx.fragment.app;

import android.util.Log;
import defpackage.Af;
import defpackage.C0586ok;
import defpackage.ComponentCallbacksC0760tf;
import defpackage.V0;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: BackStackRecord.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class a extends l implements i.l {
    public final i q;
    public boolean r;
    public int s;

    public a(i iVar) {
        iVar.z();
        Af<?> af = iVar.p;
        if (af != null) {
            af.d.getClassLoader();
        }
        this.s = -1;
        this.q = iVar;
    }

    @Override // androidx.fragment.app.i.l
    public final boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        i iVar = this.q;
        if (iVar.d == null) {
            iVar.d = new ArrayList<>();
        }
        iVar.d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.l
    public final void c(int i, ComponentCallbacksC0760tf componentCallbacksC0760tf, String str, int i2) {
        Class<?> cls = componentCallbacksC0760tf.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = componentCallbacksC0760tf.y;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + componentCallbacksC0760tf + ": was " + componentCallbacksC0760tf.y + " now " + str);
            }
            componentCallbacksC0760tf.y = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + componentCallbacksC0760tf + " with tag " + str + " to container view with no id");
            }
            int i3 = componentCallbacksC0760tf.w;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + componentCallbacksC0760tf + ": was " + componentCallbacksC0760tf.w + " now " + i);
            }
            componentCallbacksC0760tf.w = i;
            componentCallbacksC0760tf.x = i;
        }
        b(new l.a(i2, componentCallbacksC0760tf));
        componentCallbacksC0760tf.s = this.q;
    }

    public final void e(int i) {
        if (this.g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
            }
            ArrayList<l.a> arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                l.a aVar = arrayList.get(i2);
                ComponentCallbacksC0760tf componentCallbacksC0760tf = aVar.b;
                if (componentCallbacksC0760tf != null) {
                    componentCallbacksC0760tf.r += i;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        V0.u(aVar.b);
                        int i3 = aVar.b.r;
                    }
                }
            }
        }
    }

    public final int f(boolean z) {
        if (this.r) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new C0586ok());
            g(printWriter, "  ", true);
            printWriter.close();
        }
        this.r = true;
        boolean z2 = this.g;
        i iVar = this.q;
        if (z2) {
            this.s = iVar.i.getAndIncrement();
        } else {
            this.s = -1;
        }
        iVar.q(this, z);
        return this.s;
    }

    public final void g(PrintWriter printWriter, String str, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        ArrayList<l.a> arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            l.a aVar = arrayList.get(i);
            switch (aVar.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.b);
            if (z) {
                if (aVar.c != 0 || aVar.d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.d));
                }
                if (aVar.e != 0 || aVar.f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f));
                }
            }
        }
    }

    public final void h() {
        ArrayList<l.a> arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            l.a aVar = arrayList.get(i);
            ComponentCallbacksC0760tf componentCallbacksC0760tf = aVar.b;
            if (componentCallbacksC0760tf != null) {
                if (componentCallbacksC0760tf.K != null) {
                    componentCallbacksC0760tf.f().a = false;
                }
                int i2 = this.f;
                if (componentCallbacksC0760tf.K != null || i2 != 0) {
                    componentCallbacksC0760tf.f();
                    componentCallbacksC0760tf.K.f = i2;
                }
                componentCallbacksC0760tf.f();
                componentCallbacksC0760tf.K.getClass();
            }
            int i3 = aVar.a;
            i iVar = this.q;
            switch (i3) {
                case 1:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.O(componentCallbacksC0760tf, false);
                    iVar.a(componentCallbacksC0760tf);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.a);
                case 3:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.J(componentCallbacksC0760tf);
                    break;
                case 4:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.B(componentCallbacksC0760tf);
                    break;
                case 5:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.O(componentCallbacksC0760tf, false);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        V0.u(componentCallbacksC0760tf);
                    }
                    if (componentCallbacksC0760tf.z) {
                        componentCallbacksC0760tf.z = false;
                        componentCallbacksC0760tf.L = !componentCallbacksC0760tf.L;
                    }
                    break;
                case 6:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.g(componentCallbacksC0760tf);
                    break;
                case 7:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.O(componentCallbacksC0760tf, false);
                    iVar.c(componentCallbacksC0760tf);
                    break;
                case 8:
                    iVar.Q(componentCallbacksC0760tf);
                    break;
                case 9:
                    iVar.Q(null);
                    break;
                case 10:
                    iVar.P(componentCallbacksC0760tf, aVar.h);
                    break;
            }
        }
    }

    public final void i() {
        ArrayList<l.a> arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            l.a aVar = arrayList.get(size);
            ComponentCallbacksC0760tf componentCallbacksC0760tf = aVar.b;
            if (componentCallbacksC0760tf != null) {
                if (componentCallbacksC0760tf.K != null) {
                    componentCallbacksC0760tf.f().a = true;
                }
                int i = this.f;
                int i2 = i != 4097 ? i != 4099 ? i != 8194 ? 0 : 4097 : 4099 : 8194;
                if (componentCallbacksC0760tf.K != null || i2 != 0) {
                    componentCallbacksC0760tf.f();
                    componentCallbacksC0760tf.K.f = i2;
                }
                componentCallbacksC0760tf.f();
                componentCallbacksC0760tf.K.getClass();
            }
            int i3 = aVar.a;
            i iVar = this.q;
            switch (i3) {
                case 1:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.O(componentCallbacksC0760tf, true);
                    iVar.J(componentCallbacksC0760tf);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.a);
                case 3:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.a(componentCallbacksC0760tf);
                    break;
                case 4:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.getClass();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        V0.u(componentCallbacksC0760tf);
                    }
                    if (componentCallbacksC0760tf.z) {
                        componentCallbacksC0760tf.z = false;
                        componentCallbacksC0760tf.L = !componentCallbacksC0760tf.L;
                    }
                    break;
                case 5:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.O(componentCallbacksC0760tf, true);
                    iVar.B(componentCallbacksC0760tf);
                    break;
                case 6:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.c(componentCallbacksC0760tf);
                    break;
                case 7:
                    componentCallbacksC0760tf.b0(aVar.c, aVar.d, aVar.e, aVar.f);
                    iVar.O(componentCallbacksC0760tf, true);
                    iVar.g(componentCallbacksC0760tf);
                    break;
                case 8:
                    iVar.Q(null);
                    break;
                case 9:
                    iVar.Q(componentCallbacksC0760tf);
                    break;
                case 10:
                    iVar.P(componentCallbacksC0760tf, aVar.g);
                    break;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.i != null) {
            sb.append(" ");
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }
}
