package com.kddi.media;

import java.util.ArrayList;
import java.util.Iterator;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MediaPlayerBox extends Canvas implements MediaPlayerInterface {
    public static final int BACKGROUND = 6;
    public static final int FOREGROUND = 5;
    public static final int PAUSE = 3;
    public static final int PLAY = 1;
    public static final int RESOURCE_DISPOSED = 0;
    public static final int RESUME = 4;
    public static final int STOP = 2;
    private final ArrayList<MediaEventListener> listeners;
    private MediaResource resource;
    private int state;

    public MediaPlayerBox() {
        this.state = 2;
        this.listeners = new ArrayList<>();
    }

    private void postEvent(int i) {
        Iterator<MediaEventListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().stateChanged(this, i, 0);
        }
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void addMediaEventListener(MediaEventListener mediaEventListener) {
        if (this.listeners.contains(mediaEventListener)) {
            return;
        }
        this.listeners.add(mediaEventListener);
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public int getAttribute(int i) {
        return 0;
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public int getPitch() {
        return 0;
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public MediaResource getResource() {
        return this.resource;
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public int getTempo() {
        return 0;
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public int getVolume() {
        return 0;
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void play() {
        play(1);
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void removeMediaEventListener(MediaEventListener mediaEventListener) {
        this.listeners.remove(mediaEventListener);
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void setResource(MediaResource mediaResource) {
        if (this.state != 2) {
            throw new IllegalStateException();
        }
        mediaResource.getClass();
        this.resource = mediaResource;
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void stop() {
        Player player_getPlayer;
        MediaResource mediaResource = this.resource;
        if (mediaResource == null || (player_getPlayer = mediaResource._getPlayer()) == null) {
            return;
        }
        try {
            player_getPlayer.stop();
            this.state = 2;
        } catch (MediaException e) {
            e.printStackTrace();
        }
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void unsetResource(MediaResource mediaResource) {
        this.resource = null;
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void play(int i) {
        Player player_getPlayer;
        MediaResource mediaResource = this.resource;
        if (mediaResource == null || (player_getPlayer = mediaResource._getPlayer()) == null) {
            return;
        }
        try {
            if (this.state != 1) {
                player_getPlayer.setLoopCount(i);
                player_getPlayer.start();
                this.state = 1;
            }
        } catch (MediaException e) {
            e.printStackTrace();
        }
    }

    public MediaPlayerBox(int i) {
        this();
    }

    public MediaPlayerBox(MediaResource mediaResource, int i) {
        this();
        setResource(mediaResource);
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void hide() {
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void pause() {
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void resume() {
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void show() {
    }

    @Override // javax.microedition.lcdui.Canvas
    public void paint(Graphics graphics) {
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void setPitch(int i) {
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void setTemp(int i) {
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void setVolume(int i) {
    }

    @Override // com.kddi.media.MediaPlayerInterface
    public void setAttribute(int i, int i2) {
    }
}
