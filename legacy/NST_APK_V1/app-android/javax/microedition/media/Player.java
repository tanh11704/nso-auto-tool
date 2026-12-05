package javax.microedition.media;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Player extends Controllable {
    public static final int CLOSED = 0;
    public static final int PREFETCHED = 300;
    public static final int REALIZED = 200;
    public static final int STARTED = 400;
    public static final long TIME_UNKNOWN = -1;
    public static final int UNREALIZED = 100;

    void addPlayerListener(PlayerListener playerListener);

    void close();

    void deallocate();

    String getContentType();

    long getDuration();

    long getMediaTime();

    int getState();

    TimeBase getTimeBase();

    void prefetch();

    void realize();

    void removePlayerListener(PlayerListener playerListener);

    void setLoopCount(int i);

    long setMediaTime(long j);

    void setTimeBase(TimeBase timeBase);

    void start();

    void stop();
}
