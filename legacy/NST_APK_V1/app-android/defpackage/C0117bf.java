package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: bf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FocusMeteringControl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0117bf {
    public static final MeteringRectangle[] i = new MeteringRectangle[0];
    public final F5 a;
    public volatile boolean b = false;
    public int c = 1;
    public Ye d = null;
    public MeteringRectangle[] e;
    public MeteringRectangle[] f;
    public MeteringRectangle[] g;
    public C0607p5.a<Void> h;

    public C0117bf(F5 f5, ScheduledExecutorService scheduledExecutorService, Executor executor, C0270fq c0270fq) {
        MeteringRectangle[] meteringRectangleArr = i;
        this.e = meteringRectangleArr;
        this.f = meteringRectangleArr;
        this.g = meteringRectangleArr;
        this.h = null;
        this.a = f5;
    }

    public void a(C0322h6.a aVar) {
        aVar.c(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(this.a.l(this.c != 3 ? 4 : 3)));
        if (this.e.length != 0) {
            aVar.c(CaptureRequest.CONTROL_AF_REGIONS, this.e);
        }
        if (this.f.length != 0) {
            aVar.c(CaptureRequest.CONTROL_AE_REGIONS, this.f);
        }
        if (this.g.length != 0) {
            aVar.c(CaptureRequest.CONTROL_AWB_REGIONS, this.g);
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.b) {
            W7.a aVar = new W7.a();
            aVar.f = true;
            aVar.c = this.c;
            Hm hmL = Hm.L();
            if (z) {
                hmL.O(C0322h6.K(CaptureRequest.CONTROL_AF_TRIGGER), 2);
            }
            if (Build.VERSION.SDK_INT >= 23 && z2) {
                hmL.O(C0322h6.K(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 2);
            }
            aVar.c(new C0322h6(Zn.K(hmL)));
            this.a.p(Collections.singletonList(aVar.d()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [F5$c, Ye] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void c(C0607p5.a<Void> aVar) {
        Ye ye = this.d;
        F5 f5 = this.a;
        f5.b.a.remove(ye);
        C0607p5.a<Void> aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.b(new Q6("Cancelled by another cancelFocusAndMetering()"));
            this.h = null;
        }
        f5.b.a.remove(null);
        this.h = aVar;
        if (d()) {
            b(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = i;
        this.e = meteringRectangleArr;
        this.f = meteringRectangleArr;
        this.g = meteringRectangleArr;
        final long jQ = f5.q();
        if (this.h != null) {
            final int iL = f5.l(this.c != 3 ? 4 : 3);
            ?? r0 = new F5.c() { // from class: Ye
                @Override // F5.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    C0117bf c0117bf = this.a;
                    c0117bf.getClass();
                    if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != iL || !F5.n(totalCaptureResult, jQ)) {
                        return false;
                    }
                    C0607p5.a<Void> aVar3 = c0117bf.h;
                    if (aVar3 != null) {
                        aVar3.a(null);
                        c0117bf.h = null;
                    }
                    return true;
                }
            };
            this.d = r0;
            f5.h(r0);
        }
    }

    public final boolean d() {
        return this.e.length > 0;
    }
}
