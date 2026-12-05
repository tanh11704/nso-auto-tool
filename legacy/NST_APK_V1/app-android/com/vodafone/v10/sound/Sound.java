package com.vodafone.v10.sound;

import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Sound {
    private Player player;

    public Sound(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("sound data is null!");
        }
        Player playerCreatePlayer = Manager.createPlayer(new ByteArrayInputStream(bArr), "audio/xmf");
        this.player = playerCreatePlayer;
        try {
            playerCreatePlayer.realize();
        } catch (MediaException e) {
            e.printStackTrace();
        }
    }

    public Player getPlayer() {
        return this.player;
    }
}
