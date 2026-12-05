package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: InvalidationTracker.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ei implements Runnable {
    public final /* synthetic */ Di b;

    public Ei(Di di) {
        this.b = di;
    }

    public final C0558ns a() {
        Di di = this.b;
        C0558ns c0558ns = new C0558ns();
        Cursor cursorM = di.a.m(new Tc("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", 2), null);
        if (Build.VERSION.SDK_INT > 15) {
            while (cursorM.moveToNext()) {
                try {
                    c0558ns.add(Integer.valueOf(cursorM.getInt(0)));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0548ni.l(cursorM, th);
                        throw th2;
                    }
                }
            }
            C0548ni.l(cursorM, null);
        } else {
            while (cursorM.moveToNext()) {
                try {
                    c0558ns.add(Integer.valueOf(cursorM.getInt(0)));
                } catch (Throwable th3) {
                    cursorM.close();
                    throw th3;
                }
            }
            cursorM.close();
        }
        Vi.a(c0558ns);
        if (!c0558ns.b.isEmpty()) {
            if (this.b.h == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            InterfaceC0560nu interfaceC0560nu = this.b.h;
            if (interfaceC0560nu == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            interfaceC0560nu.m();
        }
        return c0558ns;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set<Integer> setA;
        ReentrantReadWriteLock.ReadLock lock = this.b.a.h.readLock();
        Bi.d("readWriteLock.readLock()", lock);
        lock.lock();
        try {
            try {
                if (!this.b.b()) {
                    lock.unlock();
                    this.b.getClass();
                    return;
                }
                if (!this.b.f.compareAndSet(true, false)) {
                    lock.unlock();
                    this.b.getClass();
                    return;
                }
                if (this.b.a.h().H().r()) {
                    lock.unlock();
                    this.b.getClass();
                    return;
                }
                InterfaceC0416ju interfaceC0416juH = this.b.a.h().H();
                interfaceC0416juH.C();
                try {
                    setA = a();
                    interfaceC0416juH.A();
                    interfaceC0416juH.d();
                    lock.unlock();
                    this.b.getClass();
                    if (!setA.isEmpty()) {
                        Di di = this.b;
                        synchronized (di.j) {
                            Iterator<Map.Entry<Di.c, Di.d>> it = di.j.iterator();
                            while (true) {
                                Er.e eVar = (Er.e) it;
                                if (eVar.hasNext()) {
                                    ((Di.d) ((Map.Entry) eVar.next()).getValue()).a(setA);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    interfaceC0416juH.d();
                    throw th;
                }
            } catch (Throwable th2) {
                lock.unlock();
                this.b.getClass();
                throw th2;
            }
        } catch (SQLiteException e) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
            setA = C0938yd.b;
        } catch (IllegalStateException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
            setA = C0938yd.b;
        }
    }
}
