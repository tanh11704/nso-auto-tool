package com.samsung.util;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.shell.AppClassLoader;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AudioClip {
    private static final String[] FORMATS = {"audio/mmf", "audio/mp3", "audio/midi"};
    private static final String TAG = "com.samsung.util.AudioClip";
    public static final int TYPE_MIDI = 3;
    public static final int TYPE_MMF = 1;
    public static final int TYPE_MP3 = 2;
    private Player player;

    public AudioClip(int i, String str) {
        if (i < 1 || i > 3) {
            Log.e(TAG, "Invalid AudioClipType: " + i);
        }
        str.getClass();
        this.player = Manager.createPlayer(AppClassLoader.getResourceAsStream(null, str), "audio/midi");
    }

    public static boolean isSupported() {
        return true;
    }

    public void pause() {
        try {
            this.player.stop();
        } catch (MediaException e) {
            Log.e(TAG, "pause: ", e);
        }
    }

    public void play(int i, int i2) {
        if (i < 0 || i > 255 || i2 < 0 || i2 > 5) {
            throw new IllegalArgumentException();
        }
        if (i == 0) {
            i = -1;
        }
        try {
            if (this.player.getState() == 400) {
                this.player.stop();
            }
            this.player.setLoopCount(i);
            ((VolumeControl) this.player).setLevel(i2 * 20);
            this.player.start();
        } catch (MediaException e) {
            Log.e(TAG, "play: ", e);
        }
    }

    public void resume() {
        try {
            this.player.start();
        } catch (MediaException e) {
            Log.e(TAG, "resume: ", e);
        }
    }

    public void stop() {
        try {
            this.player.stop();
        } catch (MediaException e) {
            Log.e(TAG, "stop: ", e);
        }
    }

    public AudioClip(int i, byte[] bArr, int i2, int i3) {
        if (i < 1 || i > 3) {
            Log.e(TAG, "Invalid AudioClipType: " + i);
        }
        bArr.getClass();
        if (i2 >= 0 && i3 >= 0 && i2 + i3 <= bArr.length) {
            try {
                this.player = Manager.createPlayer(new ByteArrayInputStream(bArr, i2, i3), "audio/midi");
                return;
            } catch (IOException e) {
                Log.e(TAG, "AudioClip: ", e);
                return;
            }
        }
        throw new ArrayIndexOutOfBoundsException();
    }
}
