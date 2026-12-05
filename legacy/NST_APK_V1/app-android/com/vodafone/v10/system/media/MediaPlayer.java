package com.vodafone.v10.system.media;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MediaPlayer extends Canvas {
    public static final int ERROR = 65536;
    public static final int NO_DATA = 0;
    public static final int PAUSED = 3;
    public static final int PLAYING = 2;
    public static final int READY = 1;

    public MediaPlayer(byte[] bArr) {
    }

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public int getHeight() {
        return 0;
    }

    public int getMediaHeight() {
        return 0;
    }

    public int getMediaWidth() {
        return 0;
    }

    public int getState() {
        return 0;
    }

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public int getWidth() {
        return 0;
    }

    public void play() {
    }

    public void setMediaData(String str) {
    }

    public MediaPlayer(String str) {
    }

    public void play(boolean z) {
    }

    public void setMediaData(byte[] bArr) {
    }

    @Override // javax.microedition.lcdui.Canvas
    public void hideNotify() {
    }

    public void pause() {
    }

    public void resume() {
    }

    @Override // javax.microedition.lcdui.Canvas
    public void showNotify() {
    }

    public void stop() {
    }

    @Override // javax.microedition.lcdui.Canvas
    public void paint(Graphics graphics) {
    }

    public void setMediaPlayerListener(MediaPlayerListener mediaPlayerListener) {
    }

    public void setContentPos(int i, int i2) {
    }
}
