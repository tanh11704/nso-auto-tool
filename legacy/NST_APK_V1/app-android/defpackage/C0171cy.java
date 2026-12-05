package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: cy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0171cy {
    public Interpolator c;
    public InterfaceC0206dy d;
    public boolean e;
    public long b = -1;
    public final a f = new a();
    public final ArrayList<C0099ay> a = new ArrayList<>();

    /* JADX INFO: renamed from: cy$a */
    /* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
    public class a extends C0242ey {
        public boolean a = false;
        public int b = 0;

        public a() {
        }

        @Override // defpackage.InterfaceC0206dy
        public final void b(View view) {
            int i = this.b + 1;
            this.b = i;
            C0171cy c0171cy = C0171cy.this;
            if (i == c0171cy.a.size()) {
                InterfaceC0206dy interfaceC0206dy = c0171cy.d;
                if (interfaceC0206dy != null) {
                    interfaceC0206dy.b(null);
                }
                this.b = 0;
                this.a = false;
                c0171cy.e = false;
            }
        }

        @Override // defpackage.C0242ey, defpackage.InterfaceC0206dy
        public final void c(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            InterfaceC0206dy interfaceC0206dy = C0171cy.this.d;
            if (interfaceC0206dy != null) {
                interfaceC0206dy.c(null);
            }
        }
    }

    public final void a() {
        if (this.e) {
            Iterator<C0099ay> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.e = false;
        }
    }

    public final void b() {
        View view;
        if (this.e) {
            return;
        }
        for (C0099ay c0099ay : this.a) {
            long j = this.b;
            if (j >= 0) {
                c0099ay.c(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = c0099ay.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.d != null) {
                c0099ay.d(this.f);
            }
            View view2 = c0099ay.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}
