package javax.microedition.media.protocol;

import javax.microedition.media.Control;
import javax.microedition.media.Controllable;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class DataSource implements Controllable {
    private String sourceLocator;

    public DataSource(String str) {
        this.sourceLocator = str;
    }

    public abstract void connect();

    public abstract void disconnect();

    public abstract String getContentType();

    @Override // javax.microedition.media.Controllable
    public abstract Control getControl(String str);

    @Override // javax.microedition.media.Controllable
    public abstract Control[] getControls();

    public String getLocator() {
        return this.sourceLocator;
    }

    public abstract SourceStream[] getStreams();

    public abstract void start();

    public abstract void stop();
}
