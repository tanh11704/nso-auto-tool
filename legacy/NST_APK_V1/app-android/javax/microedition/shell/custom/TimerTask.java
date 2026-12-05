package javax.microedition.shell.custom;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class TimerTask implements Runnable {
    boolean cancelled;
    boolean fixedRate;
    final Object lock = new Object();
    long period;
    private long scheduledTime;
    long when;

    public boolean cancel() {
        boolean z;
        synchronized (this.lock) {
            try {
                z = !this.cancelled && this.when > 0;
                this.cancelled = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public long getWhen() {
        long j;
        synchronized (this.lock) {
            j = this.when;
        }
        return j;
    }

    public boolean isScheduled() {
        boolean z;
        synchronized (this.lock) {
            try {
                z = this.when > 0 || this.scheduledTime > 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // java.lang.Runnable
    public abstract void run();

    public long scheduledExecutionTime() {
        long j;
        synchronized (this.lock) {
            j = this.scheduledTime;
        }
        return j;
    }

    public void setScheduledTime(long j) {
        synchronized (this.lock) {
            this.scheduledTime = j;
        }
    }
}
