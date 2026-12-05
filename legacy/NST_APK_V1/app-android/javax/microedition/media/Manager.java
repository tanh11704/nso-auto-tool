package javax.microedition.media;

import java.io.InputStream;
import javax.microedition.media.protocol.DataSource;
import javax.microedition.sensor.SensorInfo;
import org.microemu.cldc.socket.proxy.ProxyInfo;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Manager {
    private static final boolean AUDIO_DISABLED = true;
    private static final String CAPTURE_AUDIO_LOCATOR = "capture://audio";
    private static final String CAPTURE_IMAGE_LOCATOR = "capture://image";
    private static final String CAPTURE_VIDEO_LOCATOR = "capture://video";
    private static final TimeBase DEFAULT_TIMEBASE = new TimeBase() { // from class: javax.microedition.media.b
        @Override // javax.microedition.media.TimeBase
        public final long getTime() {
            return Manager.lambda$static$0();
        }
    };
    private static final String FILE_LOCATOR = "file://";
    public static final String MIDI_DEVICE_LOCATOR = "device://midi";
    public static final String TONE_DEVICE_LOCATOR = "device://tone";

    public static Player createPlayer(String str) {
        if (str != null) {
            return new BasePlayer();
        }
        throw new IllegalArgumentException();
    }

    public static String[] getSupportedContentTypes(String str) {
        return new String[]{"audio/wav", "audio/x-wav", "audio/midi", "audio/x-midi", "audio/mpeg", "audio/aac", "audio/amr", "audio/amr-wb", "audio/mp3", "audio/mp4", "audio/mmf", "audio/x-tone-seq"};
    }

    public static String[] getSupportedProtocols(String str) {
        return new String[]{SensorInfo.CONTEXT_TYPE_DEVICE, "file", ProxyInfo.TYPE_HTTP};
    }

    public static TimeBase getSystemTimeBase() {
        return DEFAULT_TIMEBASE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ long lambda$static$0() {
        return System.nanoTime() / 1000;
    }

    public static synchronized void playTone(int i, int i2, int i3) {
    }

    public static Player createPlayer(DataSource dataSource) {
        if (dataSource != null) {
            return new BasePlayer();
        }
        throw new IllegalArgumentException();
    }

    public static Player createPlayer(InputStream inputStream, String str) {
        if (inputStream != null) {
            return new BasePlayer();
        }
        throw new IllegalArgumentException();
    }
}
