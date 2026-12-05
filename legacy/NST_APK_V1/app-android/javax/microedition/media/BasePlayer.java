package javax.microedition.media;

import defpackage.RunnableC0785u4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import javax.microedition.amms.control.PanControl;
import javax.microedition.amms.control.audioeffect.EqualizerControl;
import javax.microedition.media.control.VolumeControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class BasePlayer implements Player, VolumeControl, PanControl {
    private final HashMap<String, Control> controls;
    private final ArrayList<PlayerListener> listeners;
    private TimeBase timeBase;
    protected int state = 100;
    private boolean mute = false;
    private int level = 100;
    private int pan = 0;
    private int loopCount = 1;

    public BasePlayer() {
        InternalEqualizer internalEqualizer = new InternalEqualizer();
        this.listeners = new ArrayList<>();
        HashMap<String, Control> map = new HashMap<>();
        this.controls = map;
        map.put(VolumeControl.class.getName(), this);
        map.put(PanControl.class.getName(), this);
        map.put(EqualizerControl.class.getName(), internalEqualizer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postEvent$0(PlayerListener playerListener, String str, Object obj) {
        playerListener.playerUpdate(this, str, obj);
    }

    private void updateVolume() {
        float f;
        float f2;
        if (this.mute) {
            f2 = 0.0f;
            f = 0.0f;
        } else {
            int i = this.level;
            float fLog = i == 100 ? 1.0f : (float) (1.0d - (Math.log(100 - i) / Math.log(100.0d)));
            int i2 = this.pan;
            float f3 = i2 >= 0 ? ((100 - i2) / 100.0f) * fLog : fLog;
            if (i2 < 0) {
                fLog *= (i2 + 100) / 100.0f;
            }
            f = fLog;
            f2 = f3;
        }
        doSetVolume(f2, f);
        postEvent("volumeChanged", this);
    }

    public void addControl(String str, Control control) {
        this.controls.put(str, control);
    }

    @Override // javax.microedition.media.Player
    public void addPlayerListener(PlayerListener playerListener) {
        checkClosed();
        if (this.listeners.contains(playerListener) || playerListener == null) {
            return;
        }
        this.listeners.add(playerListener);
    }

    public void checkClosed() {
        if (this.state == 0) {
            throw new IllegalStateException("player is closed");
        }
    }

    public void checkRealized() {
        checkClosed();
        if (this.state == 100) {
            throw new IllegalStateException("call realize() before using the player");
        }
    }

    @Override // javax.microedition.media.Player
    public synchronized void close() {
        if (this.state != 0) {
            deallocate();
            doClose();
            this.state = 0;
            postEvent("closed", null);
        }
    }

    public void complete() {
        if (this.state == 0) {
            return;
        }
        postEvent("endOfMedia", new Long(getMediaTime()));
        int i = this.loopCount;
        if (i == 1) {
            this.state = 300;
            doReset();
        } else if (i > 1) {
            this.loopCount = i - 1;
        }
        if (this.state != 400 || this.loopCount == -1) {
            return;
        }
        doStart();
        postEvent("started", new Long(getMediaTime()));
    }

    @Override // javax.microedition.media.Player
    public synchronized void deallocate() {
        stop();
        if (this.state == 300) {
            doReset();
            this.state = 100;
            try {
                realize();
            } catch (MediaException e) {
                e.printStackTrace();
            }
        }
    }

    public String doGetContentType() {
        return "";
    }

    public long doGetDuration() {
        return 0L;
    }

    public long doGetMediaTime() {
        return 0L;
    }

    @Override // javax.microedition.media.Player
    public String getContentType() {
        checkRealized();
        return doGetContentType();
    }

    @Override // javax.microedition.media.Controllable
    public Control getControl(String str) {
        checkRealized();
        if (!str.contains(".")) {
            str = "javax.microedition.media.control.".concat(str);
        }
        return this.controls.get(str);
    }

    @Override // javax.microedition.media.Controllable
    public Control[] getControls() {
        checkRealized();
        return (Control[]) this.controls.values().toArray(new Control[0]);
    }

    @Override // javax.microedition.media.Player
    public long getDuration() {
        checkClosed();
        if (this.state < 300) {
            return -1L;
        }
        return doGetDuration();
    }

    @Override // javax.microedition.media.control.VolumeControl
    public int getLevel() {
        return this.level;
    }

    @Override // javax.microedition.media.Player
    public long getMediaTime() {
        checkClosed();
        if (this.state < 300) {
            return -1L;
        }
        return doGetMediaTime();
    }

    @Override // javax.microedition.amms.control.PanControl
    public int getPan() {
        return this.pan;
    }

    @Override // javax.microedition.media.Player
    public int getState() {
        return this.state;
    }

    @Override // javax.microedition.media.Player
    public TimeBase getTimeBase() {
        TimeBase timeBase = this.timeBase;
        return timeBase == null ? Manager.getSystemTimeBase() : timeBase;
    }

    @Override // javax.microedition.media.control.VolumeControl
    public boolean isMuted() {
        return this.mute;
    }

    public synchronized void postEvent(String str, Object obj) {
        Iterator<PlayerListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new Thread(new RunnableC0785u4(this, it.next(), str, obj, 0), "MIDletPlayerCallback").start();
        }
    }

    @Override // javax.microedition.media.Player
    public synchronized void prefetch() {
        try {
            checkClosed();
            if (this.state == 100) {
                realize();
            }
            if (this.state == 200) {
                try {
                    doPrefetch();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.state = 300;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // javax.microedition.media.Player
    public synchronized void realize() {
        try {
            checkClosed();
            if (this.state == 100) {
                try {
                    doRealize();
                    this.state = 200;
                } catch (IOException e) {
                    throw new MediaException(e.getMessage());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // javax.microedition.media.Player
    public void removePlayerListener(PlayerListener playerListener) {
        checkClosed();
        this.listeners.remove(playerListener);
    }

    @Override // javax.microedition.media.control.VolumeControl
    public int setLevel(int i) {
        if (this.state == 0) {
            return this.level;
        }
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        this.level = i;
        updateVolume();
        return i;
    }

    @Override // javax.microedition.media.Player
    public void setLoopCount(int i) {
        checkClosed();
        if (this.state == 400) {
            throw new IllegalStateException("player must not be in STARTED state while using setLoopCount()");
        }
        if (i == 0) {
            throw new IllegalArgumentException("loop count must not be 0");
        }
        doSetLooping(i == -1);
        this.loopCount = i;
    }

    @Override // javax.microedition.media.Player
    public long setMediaTime(long j) {
        checkRealized();
        if (this.state < 300) {
            return 0L;
        }
        if (j != doGetMediaTime()) {
            doSetMediaTime(j);
        }
        return getMediaTime();
    }

    @Override // javax.microedition.media.control.VolumeControl
    public void setMute(boolean z) {
        if (this.state == 0) {
            return;
        }
        this.mute = z;
        updateVolume();
    }

    @Override // javax.microedition.amms.control.PanControl
    public int setPan(int i) {
        if (i < -100) {
            i = -100;
        } else if (i > 100) {
            i = 100;
        }
        this.pan = i;
        updateVolume();
        return i;
    }

    @Override // javax.microedition.media.Player
    public void setTimeBase(TimeBase timeBase) {
        this.timeBase = timeBase;
    }

    @Override // javax.microedition.media.Player
    public synchronized void start() {
        prefetch();
        if (this.state == 300) {
            doStart();
            this.state = 400;
            postEvent("started", new Long(getMediaTime()));
        }
    }

    @Override // javax.microedition.media.Player
    public synchronized void stop() {
        checkClosed();
        if (this.state == 400) {
            doStop();
            this.state = 300;
            postEvent("stopped", new Long(getMediaTime()));
        }
    }

    public void doClose() {
    }

    public void doPrefetch() {
    }

    public void doRealize() {
    }

    public void doReset() {
    }

    public void doStart() {
    }

    public void doStop() {
    }

    public void doSetLooping(boolean z) {
    }

    public void doSetMediaTime(long j) {
    }

    public void doSetVolume(float f, float f2) {
    }
}
