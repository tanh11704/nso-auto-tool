package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import defpackage.C0972zb;
import defpackage.ComponentCallbacksC0760tf;
import defpackage.O7;
import defpackage.V0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class g extends m {

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    public static class a extends b {
        public final boolean c;
        public boolean d;
        public h.a e;

        public a(m.d dVar, O7 o7, boolean z) {
            super(dVar, o7);
            this.d = false;
            this.c = z;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0026  */
        /* JADX WARN: Code duplicated, block: B:69:0x00b9 A[Catch: RuntimeException -> 0x00bf, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x00bf, blocks: (B:67:0x00b3, B:69:0x00b9), top: B:80:0x00b3 }] */
        public final h.a b(Context context) {
            int i;
            h.a aVar;
            Animator animatorLoadAnimator;
            int i2;
            if (this.d) {
                return this.e;
            }
            m.d dVar = this.a;
            ComponentCallbacksC0760tf componentCallbacksC0760tf = dVar.c;
            boolean z = dVar.a == m.d.c.VISIBLE;
            boolean z2 = this.c;
            ComponentCallbacksC0760tf.c cVar = componentCallbacksC0760tf.K;
            int i3 = cVar == null ? 0 : cVar.f;
            if (z2) {
                if (z) {
                    if (cVar == null) {
                        i = 0;
                    } else {
                        i = cVar.d;
                    }
                } else if (cVar == null) {
                    i = 0;
                } else {
                    i = cVar.e;
                }
            } else if (z) {
                if (cVar == null) {
                    i = 0;
                } else {
                    i = cVar.b;
                }
            } else if (cVar == null) {
                i = 0;
            } else {
                i = cVar.c;
            }
            componentCallbacksC0760tf.b0(0, 0, 0, 0);
            ViewGroup viewGroup = componentCallbacksC0760tf.G;
            h.a aVar2 = null;
            if (viewGroup != null && viewGroup.getTag(2131296965) != null) {
                componentCallbacksC0760tf.G.setTag(2131296965, null);
            }
            ViewGroup viewGroup2 = componentCallbacksC0760tf.G;
            if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
                if (i == 0 && i3 != 0) {
                    if (i3 == 4097) {
                        i2 = z ? 2130837511 : 2130837512;
                    } else if (i3 == 4099) {
                        i2 = z ? 2130837509 : 2130837510;
                    } else if (i3 != 8194) {
                        i = -1;
                    } else {
                        i2 = z ? 2130837507 : 2130837508;
                    }
                    i = i2;
                }
                if (i != 0) {
                    boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(i));
                    if (zEquals) {
                        try {
                            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
                            if (animationLoadAnimation != null) {
                                aVar = new h.a(animationLoadAnimation);
                                aVar2 = aVar;
                            }
                        } catch (Resources.NotFoundException e) {
                            throw e;
                        } catch (RuntimeException unused) {
                            try {
                                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                                if (animatorLoadAnimator != null) {
                                    aVar = new h.a(animatorLoadAnimator);
                                    aVar2 = aVar;
                                }
                            } catch (RuntimeException e2) {
                                if (zEquals) {
                                    throw e2;
                                }
                                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i);
                                if (animationLoadAnimation2 != null) {
                                    aVar2 = new h.a(animationLoadAnimation2);
                                }
                            }
                        }
                    } else {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                        if (animatorLoadAnimator != null) {
                            aVar = new h.a(animatorLoadAnimator);
                            aVar2 = aVar;
                        }
                    }
                }
            }
            this.e = aVar2;
            this.d = true;
            return aVar2;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    public static class b {
        public final m.d a;
        public final O7 b;

        public b(m.d dVar, O7 o7) {
            this.a = dVar;
            this.b = o7;
        }

        public final void a() {
            m.d dVar = this.a;
            HashSet<O7> hashSet = dVar.e;
            if (hashSet.remove(this.b) && hashSet.isEmpty()) {
                dVar.b();
            }
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    public static class c extends b {
        public c(m.d dVar, O7 o7, boolean z, boolean z2) {
            super(dVar, o7);
            m.d.c cVar = dVar.a;
            m.d.c cVar2 = m.d.c.VISIBLE;
            ComponentCallbacksC0760tf componentCallbacksC0760tf = dVar.c;
            if (cVar == cVar2) {
                if (z) {
                    componentCallbacksC0760tf.getClass();
                } else {
                    componentCallbacksC0760tf.getClass();
                }
                if (z) {
                    componentCallbacksC0760tf.getClass();
                } else {
                    componentCallbacksC0760tf.getClass();
                }
            } else if (z) {
                componentCallbacksC0760tf.getClass();
            } else {
                componentCallbacksC0760tf.getClass();
            }
            if (z2) {
                if (z) {
                    componentCallbacksC0760tf.getClass();
                } else {
                    componentCallbacksC0760tf.getClass();
                }
            }
        }
    }

    public g(ViewGroup viewGroup) {
        super(viewGroup);
    }

    @Override // androidx.fragment.app.m
    public final void b(ArrayList arrayList, boolean z) {
        m.d.c cVar;
        Iterator it = arrayList.iterator();
        m.d dVar = null;
        m.d dVar2 = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            cVar = m.d.c.VISIBLE;
            if (!zHasNext) {
                break;
            }
            m.d dVar3 = (m.d) it.next();
            m.d.c cVarC = m.d.c.c(dVar3.c.H);
            int iOrdinal = dVar3.a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2 || iOrdinal == 3) {
                    }
                } else if (cVarC != cVar) {
                    dVar2 = dVar3;
                }
            }
            if (cVarC == cVar && dVar == null) {
                dVar = dVar3;
            }
        }
        ArrayList<a> arrayList2 = new ArrayList();
        ArrayList<c> arrayList3 = new ArrayList();
        ArrayList<m.d> arrayList4 = new ArrayList(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m.d dVar4 = (m.d) it2.next();
            O7 o7 = new O7();
            dVar4.d();
            HashSet<O7> hashSet = dVar4.e;
            hashSet.add(o7);
            arrayList2.add(new a(dVar4, o7, z));
            O7 o8 = new O7();
            dVar4.d();
            hashSet.add(o8);
            arrayList3.add(new c(dVar4, o8, z, !z ? dVar4 != dVar2 : dVar4 != dVar));
            dVar4.d.add(new androidx.fragment.app.c(this, arrayList4, dVar4));
        }
        HashMap map = new HashMap();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            m.d dVar5 = ((c) it3.next()).a;
            m.d.c.c(dVar5.c.H);
            m.d.c cVar2 = dVar5.a;
        }
        for (c cVar3 : arrayList3) {
            map.put(cVar3.a, Boolean.FALSE);
            cVar3.a();
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        ViewGroup viewGroup = this.a;
        Context context = viewGroup.getContext();
        ArrayList<a> arrayList5 = new ArrayList();
        boolean z2 = false;
        for (a aVar : arrayList2) {
            m.d dVar6 = aVar.a;
            m.d.c cVarC2 = m.d.c.c(dVar6.c.H);
            m.d.c cVar4 = dVar6.a;
            if (cVarC2 == cVar4 || !(cVarC2 == cVar || cVar4 == cVar)) {
                aVar.a();
            } else {
                h.a aVarB = aVar.b(context);
                if (aVarB == null) {
                    aVar.a();
                } else {
                    Animator animator = aVarB.b;
                    if (animator == null) {
                        arrayList5.add(aVar);
                    } else {
                        m.d dVar7 = aVar.a;
                        ComponentCallbacksC0760tf componentCallbacksC0760tf = dVar7.c;
                        if (Boolean.TRUE.equals(map.get(dVar7))) {
                            if (Log.isLoggable("FragmentManager", 2)) {
                                V0.u(componentCallbacksC0760tf);
                            }
                            aVar.a();
                        } else {
                            boolean z3 = dVar7.a == m.d.c.GONE;
                            if (z3) {
                                arrayList4.remove(dVar7);
                            }
                            View view = componentCallbacksC0760tf.H;
                            viewGroup.startViewTransition(view);
                            animator.addListener(new d(viewGroup, view, z3, dVar7, aVar));
                            animator.setTarget(view);
                            animator.start();
                            aVar.b.b(new C0972zb(animator));
                            z2 = true;
                        }
                    }
                }
            }
        }
        for (a aVar2 : arrayList5) {
            m.d dVar8 = aVar2.a;
            ComponentCallbacksC0760tf componentCallbacksC0760tf2 = dVar8.c;
            if (zContainsValue) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    V0.u(componentCallbacksC0760tf2);
                }
                aVar2.a();
            } else if (z2) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    V0.u(componentCallbacksC0760tf2);
                }
                aVar2.a();
            } else {
                View view2 = componentCallbacksC0760tf2.H;
                h.a aVarB2 = aVar2.b(context);
                aVarB2.getClass();
                Animation animation = aVarB2.a;
                animation.getClass();
                if (dVar8.a != m.d.c.REMOVED) {
                    view2.startAnimation(animation);
                    aVar2.a();
                } else {
                    viewGroup.startViewTransition(view2);
                    h.b bVar = new h.b(animation, viewGroup, view2);
                    bVar.setAnimationListener(new e(view2, viewGroup, aVar2));
                    view2.startAnimation(bVar);
                }
                aVar2.b.b(new f(view2, viewGroup, aVar2));
            }
        }
        for (m.d dVar9 : arrayList4) {
            dVar9.a.a(dVar9.c.H);
        }
        arrayList4.clear();
    }
}
