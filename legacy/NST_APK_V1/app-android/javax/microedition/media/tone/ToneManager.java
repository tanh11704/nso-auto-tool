package javax.microedition.media.tone;

import java.io.IOException;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.control.ToneControl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ToneManager {
    private static final String CANNOT_PLAY_TONE = "Cannot play tone";
    private static final int DURATION_DIVIDE = 240000;
    private static final String TONE_SEQUENCE_CONTENT_TYPE = "audio/x-tone-seq";
    private static final int TONE_SEQUENCE_RESOLUTION = 64;
    private static final int TONE_SEQUENCE_TEMPO = 30;
    private static final int TONE_SEQUENCE_VERSION = 1;

    public static Player createPlayer(int i, int i2, int i3) throws MediaException {
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 > 100) {
            i3 = 100;
        }
        int i4 = 127;
        if (i > 127 || i < 0) {
            throw new IllegalArgumentException("Note is out of range, valid range is 0 <= Note <= 127");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        int i5 = (i2 * 1920) / DURATION_DIVIDE;
        if (i5 < 1) {
            i4 = 1;
        } else if (i5 <= 127) {
            i4 = i5;
        }
        byte[] bArr = {-2, 1, -3, 30, -4, 64, -8, (byte) i3, (byte) i, (byte) i4};
        try {
            Player playerCreatePlayer = Manager.createPlayer(Manager.TONE_DEVICE_LOCATOR);
            playerCreatePlayer.realize();
            ((ToneControl) playerCreatePlayer.getControl("ToneControl")).setSequence(bArr);
            return playerCreatePlayer;
        } catch (IOException e) {
            throw new MediaException("Cannot play tone " + e.getMessage());
        }
    }

    public static void play(int i, int i2, int i3) throws MediaException {
        Player playerCreatePlayer = createPlayer(i, i2, i3);
        playerCreatePlayer.start();
        playerCreatePlayer.deallocate();
    }
}
