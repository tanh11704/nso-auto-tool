package mmpp.media;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MediaPlayer {
    private static final int MAX_VOLUME = 5;
    private String currentVolume = String.valueOf(5);
    private boolean loop;
    private Player player;

    public boolean getPlayBackLoop() {
        return this.loop;
    }

    public String getVolumeLevel() {
        return this.currentVolume;
    }

    public void pause() {
        try {
            this.player.stop();
        } catch (MediaException e) {
            e.printStackTrace();
        }
    }

    public void resume() {
        try {
            this.player.start();
        } catch (MediaException e) {
            e.printStackTrace();
        }
    }

    public void setMediaLocation(String str) {
        try {
            InputStream resourceAsStream = ContextHolder.getResourceAsStream(null, str);
            Player playerCreatePlayer = Manager.createPlayer(resourceAsStream, "audio/midi");
            this.player = playerCreatePlayer;
            playerCreatePlayer.realize();
            resourceAsStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (MediaException e2) {
            e2.printStackTrace();
        }
    }

    public void setMediaSource(byte[] bArr, int i, int i2) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, i, i2);
            Player playerCreatePlayer = Manager.createPlayer(byteArrayInputStream, "audio/midi");
            this.player = playerCreatePlayer;
            playerCreatePlayer.realize();
            byteArrayInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (MediaException e2) {
            e2.printStackTrace();
        }
    }

    public void setPlayBackLoop(boolean z) {
        this.loop = z;
        this.player.setLoopCount(z ? -1 : 1);
    }

    public void setVolumeLevel(String str) {
        ((VolumeControl) this.player.getControl("VolumeControl")).setLevel((Integer.valueOf(str).intValue() * 100) / 5);
        this.currentVolume = str;
    }

    public void start() {
        try {
            this.player.start();
        } catch (MediaException e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        this.player.close();
    }
}
