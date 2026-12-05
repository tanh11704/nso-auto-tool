package com.motorola.midi;

import java.io.IOException;
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MidiPlayer {
    public static final int PLAY_CONTINUOUS = 0;
    public static final int PLAY_ONCE = 1;
    private static Player player;

    public static void play(String str, int i) {
        String strSubstring = str.substring(str.indexOf(47));
        Player player2 = player;
        if (player2 != null) {
            player2.close();
        }
        try {
            InputStream resourceAsStream = ContextHolder.getResourceAsStream(null, strSubstring);
            Player playerCreatePlayer = Manager.createPlayer(resourceAsStream, "audio/midi");
            player = playerCreatePlayer;
            if (i == 0) {
                playerCreatePlayer.setLoopCount(-1);
            }
            player.start();
            resourceAsStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (MediaException e2) {
            e2.printStackTrace();
        }
    }

    public static void stop() {
        Player player2 = player;
        if (player2 != null) {
            player2.close();
        }
    }

    public static void playEffect(int i, int i2, int i3, int i4, int i5) {
    }
}
