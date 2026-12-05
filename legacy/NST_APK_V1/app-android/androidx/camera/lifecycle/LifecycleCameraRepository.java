package androidx.camera.lifecycle;

import androidx.lifecycle.c;
import androidx.lifecycle.f;
import defpackage.Bj;
import defpackage.C0509mf;
import defpackage.Cj;
import defpackage.F7;
import defpackage.G5;
import defpackage.T6;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class LifecycleCameraRepository {
    public final Object a = new Object();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final ArrayDeque<Cj> d = new ArrayDeque<>();
    public T6 e;

    public static class LifecycleCameraRepositoryObserver implements Bj {
        public final LifecycleCameraRepository a;
        public final Cj b;

        public LifecycleCameraRepositoryObserver(Cj cj, LifecycleCameraRepository lifecycleCameraRepository) {
            this.b = cj;
            this.a = lifecycleCameraRepository;
        }

        @f(c.b.ON_DESTROY)
        public void onDestroy(Cj cj) {
            LifecycleCameraRepository lifecycleCameraRepository = this.a;
            synchronized (lifecycleCameraRepository.a) {
                try {
                    LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverC = lifecycleCameraRepository.c(cj);
                    if (lifecycleCameraRepositoryObserverC == null) {
                        return;
                    }
                    lifecycleCameraRepository.h(cj);
                    Iterator it = ((Set) lifecycleCameraRepository.c.get(lifecycleCameraRepositoryObserverC)).iterator();
                    while (it.hasNext()) {
                        lifecycleCameraRepository.b.remove((a) it.next());
                    }
                    lifecycleCameraRepository.c.remove(lifecycleCameraRepositoryObserverC);
                    lifecycleCameraRepositoryObserverC.b.getLifecycle().c(lifecycleCameraRepositoryObserverC);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @f(c.b.ON_START)
        public void onStart(Cj cj) {
            this.a.g(cj);
        }

        @f(c.b.ON_STOP)
        public void onStop(Cj cj) {
            this.a.h(cj);
        }
    }

    public static abstract class a {
        public abstract F7.b a();

        public abstract Cj b();
    }

    public final void a(LifecycleCamera lifecycleCamera, List list, List list2, T6 t6) {
        synchronized (this.a) {
            C0509mf.d(!list2.isEmpty());
            this.e = t6;
            Cj cjM = lifecycleCamera.m();
            Set set = (Set) this.c.get(c(cjM));
            T6 t7 = this.e;
            if (t7 == null || ((G5) t7).e != 2) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera2 = (LifecycleCamera) this.b.get((a) it.next());
                    lifecycleCamera2.getClass();
                    if (!lifecycleCamera2.equals(lifecycleCamera) && !lifecycleCamera2.o().isEmpty()) {
                        throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                    }
                }
            }
            try {
                lifecycleCamera.c.D();
                lifecycleCamera.c.B(list);
                lifecycleCamera.j(list2);
                if (cjM.getLifecycle().b().a(c.EnumC0027c.STARTED)) {
                    g(cjM);
                }
            } catch (F7.a e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
    }

    public final LifecycleCamera b(Cj cj, F7 f7) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.a) {
            try {
                C0509mf.c("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", this.b.get(new androidx.camera.lifecycle.a(cj, f7.d)) == null);
                if (cj.getLifecycle().b() == c.EnumC0027c.DESTROYED) {
                    throw new IllegalArgumentException("Trying to create LifecycleCamera with destroyed lifecycle.");
                }
                lifecycleCamera = new LifecycleCamera(cj, f7);
                if (((ArrayList) f7.v()).isEmpty()) {
                    lifecycleCamera.q();
                }
                f(lifecycleCamera);
            } catch (Throwable th) {
                throw th;
            }
        }
        return lifecycleCamera;
    }

    public final LifecycleCameraRepositoryObserver c(Cj cj) {
        synchronized (this.a) {
            try {
                for (LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver : this.c.keySet()) {
                    if (cj.equals(lifecycleCameraRepositoryObserver.b)) {
                        return lifecycleCameraRepositoryObserver;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Collection<LifecycleCamera> d() {
        Collection<LifecycleCamera> collectionUnmodifiableCollection;
        synchronized (this.a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.b.values());
        }
        return collectionUnmodifiableCollection;
    }

    public final boolean e(Cj cj) {
        synchronized (this.a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverC = c(cj);
                if (lifecycleCameraRepositoryObserverC == null) {
                    return false;
                }
                Iterator it = ((Set) this.c.get(lifecycleCameraRepositoryObserverC)).iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = (LifecycleCamera) this.b.get((a) it.next());
                    lifecycleCamera.getClass();
                    if (!lifecycleCamera.o().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(LifecycleCamera lifecycleCamera) {
        synchronized (this.a) {
            try {
                Cj cjM = lifecycleCamera.m();
                androidx.camera.lifecycle.a aVar = new androidx.camera.lifecycle.a(cjM, lifecycleCamera.c.d);
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverC = c(cjM);
                Set hashSet = lifecycleCameraRepositoryObserverC != null ? (Set) this.c.get(lifecycleCameraRepositoryObserverC) : new HashSet();
                hashSet.add(aVar);
                this.b.put(aVar, lifecycleCamera);
                if (lifecycleCameraRepositoryObserverC == null) {
                    LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(cjM, this);
                    this.c.put(lifecycleCameraRepositoryObserver, hashSet);
                    cjM.getLifecycle().a(lifecycleCameraRepositoryObserver);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Cj cj) {
        synchronized (this.a) {
            try {
                if (e(cj)) {
                    if (this.d.isEmpty()) {
                        this.d.push(cj);
                    } else {
                        T6 t6 = this.e;
                        if (t6 == null || ((G5) t6).e != 2) {
                            Cj cjPeek = this.d.peek();
                            if (!cj.equals(cjPeek)) {
                                i(cjPeek);
                                this.d.remove(cj);
                                this.d.push(cj);
                            }
                        }
                    }
                    j(cj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Cj cj) {
        synchronized (this.a) {
            try {
                this.d.remove(cj);
                i(cj);
                if (!this.d.isEmpty()) {
                    j(this.d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(Cj cj) {
        synchronized (this.a) {
            try {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverC = c(cj);
                if (lifecycleCameraRepositoryObserverC == null) {
                    return;
                }
                Iterator it = ((Set) this.c.get(lifecycleCameraRepositoryObserverC)).iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = (LifecycleCamera) this.b.get((a) it.next());
                    lifecycleCamera.getClass();
                    lifecycleCamera.q();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Cj cj) {
        synchronized (this.a) {
            try {
                Iterator it = ((Set) this.c.get(c(cj))).iterator();
                while (it.hasNext()) {
                    LifecycleCamera lifecycleCamera = (LifecycleCamera) this.b.get((a) it.next());
                    lifecycleCamera.getClass();
                    if (!lifecycleCamera.o().isEmpty()) {
                        lifecycleCamera.s();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
