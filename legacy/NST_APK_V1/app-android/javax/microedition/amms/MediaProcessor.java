package javax.microedition.amms;

import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.media.Controllable;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface MediaProcessor extends Controllable {
    public static final int REALIZED = 200;
    public static final int STARTED = 400;
    public static final int STOPPED = 300;
    public static final int UNKNOWN = -1;
    public static final int UNREALIZED = 100;

    void abort();

    void addMediaProcessorListener(MediaProcessorListener mediaProcessorListener);

    void complete();

    int getProgress();

    int getState();

    void removeMediaProcessorListener(MediaProcessorListener mediaProcessorListener);

    void setInput(InputStream inputStream, int i);

    void setInput(Object obj);

    void setOutput(OutputStream outputStream);

    void start();

    void stop();
}
