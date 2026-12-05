package javax.microedition.lcdui.event;

import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;
import javax.microedition.util.LinkedList;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class EventQueue implements Runnable {
    private static final long STOP_TIMEOUT_MS = 2000;
    private static boolean immediate;
    private boolean continuerun;
    private volatile boolean enabled;
    private boolean running;
    private SlotSession session;
    private Thread thread;
    private final LinkedList<Event> queue = new LinkedList<>();
    private final Object waiter = new Object();
    private final ReentrantLock interlock = new ReentrantLock();
    private final Object callbackLock = new Object();

    public static boolean isImmediate() {
        return immediate;
    }

    public static void setImmediate(boolean z) {
        immediate = z;
    }

    public void clear() {
        synchronized (this.queue) {
            this.queue.clear();
        }
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public void postEvent(Event event) {
        boolean zIsEmpty;
        if (!this.enabled) {
            event.recycle();
            return;
        }
        if (immediate) {
            event.enterQueue();
            SlotSession slotSessionBound = SlotRegistry.bound();
            SlotSession slotSession = this.session;
            if (slotSession != null) {
                SlotRegistry.bind(slotSession);
            }
            synchronized (this.callbackLock) {
                try {
                    try {
                        event.run();
                        if (slotSessionBound != null) {
                            SlotRegistry.bind(slotSessionBound);
                        } else {
                            SlotRegistry.unbind();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    if (slotSessionBound != null) {
                        SlotRegistry.bind(slotSessionBound);
                    } else {
                        SlotRegistry.unbind();
                    }
                    throw th2;
                }
            }
            return;
        }
        synchronized (this.queue) {
            try {
                zIsEmpty = this.queue.isEmpty();
                if (zIsEmpty || event.placeableAfter(this.queue.getLast())) {
                    this.queue.addLast(event);
                    event.enterQueue();
                } else {
                    event.recycle();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (zIsEmpty) {
            synchronized (this.waiter) {
                try {
                    if (this.running) {
                        this.continuerun = true;
                    } else {
                        this.waiter.notifyAll();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Event eventRemoveFirst;
        SlotSession slotSession = this.session;
        if (slotSession != null) {
            SlotRegistry.bind(slotSession);
        }
        this.interlock.lock();
        try {
            this.running = true;
            while (this.enabled) {
                synchronized (this.queue) {
                    eventRemoveFirst = this.queue.removeFirst();
                }
                if (eventRemoveFirst != null) {
                    synchronized (this.callbackLock) {
                        eventRemoveFirst.run();
                    }
                } else {
                    synchronized (this.waiter) {
                        try {
                            if (this.continuerun) {
                                this.continuerun = false;
                            } else {
                                this.running = false;
                                try {
                                    this.waiter.wait();
                                } catch (InterruptedException unused) {
                                    if (this.enabled) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                                this.running = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            this.interlock.unlock();
        } catch (Throwable th2) {
            this.interlock.unlock();
            throw th2;
        }
    }

    public void serviceRepaints(Event event) {
        if (immediate) {
            return;
        }
        synchronized (this.callbackLock) {
            event.process();
        }
    }

    public void setSession(SlotSession slotSession) {
        this.session = slotSession;
    }

    public void startProcessing() {
        String str;
        this.enabled = true;
        if (this.thread == null) {
            StringBuilder sb = new StringBuilder("MIDletEventQueue");
            if (this.session != null) {
                str = "-" + this.session.slot;
            } else {
                str = "";
            }
            sb.append(str);
            Thread thread = new Thread(this, sb.toString());
            this.thread = thread;
            thread.start();
        }
    }

    public void stopProcessing() {
        boolean zTryLock = false;
        this.enabled = false;
        synchronized (this.waiter) {
            this.waiter.notifyAll();
        }
        try {
            zTryLock = this.interlock.tryLock(STOP_TIMEOUT_MS, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        Thread thread = this.thread;
        this.thread = null;
        if (zTryLock) {
            this.interlock.unlock();
            return;
        }
        StringBuilder sb = new StringBuilder("stopProcessing quá hạn, thread còn kẹt: ");
        sb.append(thread != null ? thread.getName() : "?");
        Log.w("EventQueue", sb.toString());
    }
}
