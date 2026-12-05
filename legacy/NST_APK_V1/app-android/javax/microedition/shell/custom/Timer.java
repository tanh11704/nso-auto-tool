package javax.microedition.shell.custom;

import java.util.Date;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Timer {
    private static long timerId;
    private final FinalizerHelper finalizer;
    private final TimerImpl impl;
    private final SlotSession ownerSession;

    public static final class FinalizerHelper {
        private final TimerImpl impl;

        public FinalizerHelper(TimerImpl timerImpl) {
            this.impl = timerImpl;
        }

        public void finalize() throws Throwable {
            try {
                synchronized (this.impl) {
                    this.impl.finished = true;
                    this.impl.notify();
                }
                super.finalize();
            } catch (Throwable th) {
                super.finalize();
                throw th;
            }
        }
    }

    public static final class TimerImpl extends Thread {
        private boolean cancelled;
        private boolean finished;
        private TimerHeap tasks = new TimerHeap();
        private final SlotSession ownerSession = SlotRegistry.current();

        public static final class TimerHeap {
            private int DEFAULT_HEAP_SIZE;
            private int deletedCancelledNumber;
            private int size;
            private TimerTask[] timers;

            private TimerHeap() {
                this.DEFAULT_HEAP_SIZE = 256;
                this.timers = new TimerTask[256];
                this.size = 0;
                this.deletedCancelledNumber = 0;
            }

            private void downHeap(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.size;
                    if (i2 >= i3 || i3 <= 0) {
                        return;
                    }
                    int i4 = i2 + 1;
                    if (i4 < i3) {
                        TimerTask[] timerTaskArr = this.timers;
                        if (timerTaskArr[i4].when < timerTaskArr[i2].when) {
                            i2 = i4;
                        }
                    }
                    TimerTask[] timerTaskArr2 = this.timers;
                    TimerTask timerTask = timerTaskArr2[i];
                    long j = timerTask.when;
                    TimerTask timerTask2 = timerTaskArr2[i2];
                    if (j < timerTask2.when) {
                        return;
                    }
                    timerTaskArr2[i] = timerTask2;
                    timerTaskArr2[i2] = timerTask;
                    int i5 = i2;
                    i2 = (i2 * 2) + 1;
                    i = i5;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int getTask(TimerTask timerTask) {
                int i = 0;
                while (true) {
                    TimerTask[] timerTaskArr = this.timers;
                    if (i >= timerTaskArr.length) {
                        return -1;
                    }
                    if (timerTaskArr[i] == timerTask) {
                        return i;
                    }
                    i++;
                }
            }

            private void upHeap() {
                int i = this.size;
                int i2 = i - 1;
                int i3 = (i - 2) / 2;
                while (true) {
                    TimerTask[] timerTaskArr = this.timers;
                    TimerTask timerTask = timerTaskArr[i2];
                    long j = timerTask.when;
                    TimerTask timerTask2 = timerTaskArr[i3];
                    if (j >= timerTask2.when) {
                        return;
                    }
                    timerTaskArr[i2] = timerTask2;
                    timerTaskArr[i3] = timerTask;
                    i2 = i3;
                    i3 = (i3 - 1) / 2;
                }
            }

            public void adjustMinimum() {
                downHeap(0);
            }

            public void delete(int i) {
                int i2;
                if (i < 0 || i >= (i2 = this.size)) {
                    return;
                }
                TimerTask[] timerTaskArr = this.timers;
                int i3 = i2 - 1;
                this.size = i3;
                timerTaskArr[i] = timerTaskArr[i3];
                timerTaskArr[i3] = null;
                downHeap(i);
            }

            public void deleteIfCancelled() {
                int i = 0;
                while (i < this.size) {
                    if (this.timers[i].cancelled) {
                        this.deletedCancelledNumber++;
                        delete(i);
                        i--;
                    }
                    i++;
                }
            }

            public void insert(TimerTask timerTask) {
                TimerTask[] timerTaskArr = this.timers;
                int length = timerTaskArr.length;
                int i = this.size;
                if (length == i) {
                    TimerTask[] timerTaskArr2 = new TimerTask[i * 2];
                    System.arraycopy(timerTaskArr, 0, timerTaskArr2, 0, i);
                    this.timers = timerTaskArr2;
                }
                TimerTask[] timerTaskArr3 = this.timers;
                int i2 = this.size;
                this.size = i2 + 1;
                timerTaskArr3[i2] = timerTask;
                upHeap();
            }

            public boolean isEmpty() {
                return this.size == 0;
            }

            public TimerTask minimum() {
                return this.timers[0];
            }

            public void reset() {
                this.timers = new TimerTask[this.DEFAULT_HEAP_SIZE];
                this.size = 0;
            }
        }

        public TimerImpl(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void insertTask(TimerTask timerTask) {
            this.tasks.insert(timerTask);
            notify();
        }

        public synchronized void cancel() {
            this.cancelled = true;
            this.tasks.reset();
            notify();
        }

        public int purge() {
            if (this.tasks.isEmpty()) {
                return 0;
            }
            this.tasks.deletedCancelledNumber = 0;
            this.tasks.deleteIfCancelled();
            return this.tasks.deletedCancelledNumber;
        }

        /* JADX WARN: Code restructure failed: missing block: B:61:0x00a5, code lost:
        
            r2.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00aa, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00ac, code lost:
        
            r2.cancel();
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00b1, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00b3, code lost:
        
            r10.cancelled = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x00b6, code lost:
        
            throw r0;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            SlotSession slotSession = this.ownerSession;
            if (slotSession != null) {
                SlotRegistry.bind(slotSession);
            }
            while (true) {
                synchronized (this) {
                    try {
                        if (this.cancelled) {
                            return;
                        }
                        if (!this.tasks.isEmpty()) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            TimerTask timerTaskMinimum = this.tasks.minimum();
                            synchronized (timerTaskMinimum.lock) {
                                if (timerTaskMinimum.cancelled) {
                                    this.tasks.delete(0);
                                } else {
                                    long j = timerTaskMinimum.when - jCurrentTimeMillis;
                                    if (j > 0) {
                                        try {
                                            wait(j);
                                        } catch (InterruptedException unused) {
                                        }
                                    } else {
                                        synchronized (timerTaskMinimum.lock) {
                                            try {
                                                int task = this.tasks.minimum().when != timerTaskMinimum.when ? this.tasks.getTask(timerTaskMinimum) : 0;
                                                if (timerTaskMinimum.cancelled) {
                                                    TimerHeap timerHeap = this.tasks;
                                                    timerHeap.delete(timerHeap.getTask(timerTaskMinimum));
                                                } else {
                                                    timerTaskMinimum.setScheduledTime(timerTaskMinimum.when);
                                                    this.tasks.delete(task);
                                                    long j2 = timerTaskMinimum.period;
                                                    if (j2 >= 0) {
                                                        if (timerTaskMinimum.fixedRate) {
                                                            timerTaskMinimum.when += j2;
                                                        } else {
                                                            timerTaskMinimum.when = System.currentTimeMillis() + timerTaskMinimum.period;
                                                        }
                                                        insertTask(timerTaskMinimum);
                                                    } else {
                                                        timerTaskMinimum.when = 0L;
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (this.finished) {
                            return;
                        } else {
                            try {
                                wait();
                            } catch (InterruptedException unused2) {
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public Timer(String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        SlotSession slotSessionCurrent = SlotRegistry.current();
        this.ownerSession = slotSessionCurrent;
        TimerImpl timerImpl = new TimerImpl(str, z);
        this.impl = timerImpl;
        this.finalizer = new FinalizerHelper(timerImpl);
        if (slotSessionCurrent != null) {
            slotSessionCurrent.registerTimer(this);
        }
    }

    private static synchronized long nextId() {
        long j;
        j = timerId;
        timerId = 1 + j;
        return j;
    }

    private void scheduleImpl(TimerTask timerTask, long j, long j2, boolean z) {
        synchronized (this.impl) {
            if (this.impl.cancelled) {
                throw new IllegalStateException("Timer was canceled");
            }
            long jCurrentTimeMillis = j + System.currentTimeMillis();
            if (jCurrentTimeMillis < 0) {
                throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + jCurrentTimeMillis);
            }
            synchronized (timerTask.lock) {
                if (timerTask.isScheduled()) {
                    throw new IllegalStateException("TimerTask is scheduled already");
                }
                if (timerTask.cancelled) {
                    throw new IllegalStateException("TimerTask is canceled");
                }
                timerTask.when = jCurrentTimeMillis;
                timerTask.period = j2;
                timerTask.fixedRate = z;
            }
            this.impl.insertTask(timerTask);
        }
    }

    public void cancel() {
        this.impl.cancel();
        SlotSession slotSession = this.ownerSession;
        if (slotSession != null) {
            slotSession.unregisterTimer(this);
        }
    }

    public int purge() {
        int iPurge;
        synchronized (this.impl) {
            iPurge = this.impl.purge();
        }
        return iPurge;
    }

    public void schedule(TimerTask timerTask, Date date) {
        if (date.getTime() >= 0) {
            long time = date.getTime() - System.currentTimeMillis();
            scheduleImpl(timerTask, time < 0 ? 0L : time, -1L, false);
        } else {
            throw new IllegalArgumentException("when < 0: " + date.getTime());
        }
    }

    public void scheduleAtFixedRate(TimerTask timerTask, long j, long j2) {
        if (j < 0 || j2 <= 0) {
            throw new IllegalArgumentException();
        }
        scheduleImpl(timerTask, j, j2, true);
    }

    public void scheduleAtFixedRate(TimerTask timerTask, Date date, long j) {
        if (j > 0 && date.getTime() >= 0) {
            scheduleImpl(timerTask, date.getTime() - System.currentTimeMillis(), j, true);
            return;
        }
        throw new IllegalArgumentException();
    }

    public void schedule(TimerTask timerTask, long j) {
        if (j >= 0) {
            scheduleImpl(timerTask, j, -1L, false);
        } else {
            throw new IllegalArgumentException("delay < 0: " + j);
        }
    }

    public Timer(String str) {
        this(str, false);
    }

    public void schedule(TimerTask timerTask, long j, long j2) {
        if (j >= 0 && j2 > 0) {
            scheduleImpl(timerTask, j, j2, false);
            return;
        }
        throw new IllegalArgumentException();
    }

    public Timer(boolean z) {
        this("Timer-" + nextId(), z);
    }

    public Timer() {
        this(false);
    }

    public void schedule(TimerTask timerTask, Date date, long j) {
        if (j > 0 && date.getTime() >= 0) {
            long time = date.getTime() - System.currentTimeMillis();
            scheduleImpl(timerTask, time < 0 ? 0L : time, j, false);
            return;
        }
        throw new IllegalArgumentException();
    }
}
