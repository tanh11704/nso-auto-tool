package com.kddi.media;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface MediaPlayerInterface {
    void addMediaEventListener(MediaEventListener mediaEventListener);

    int getAttribute(int i);

    int getPitch();

    MediaResource getResource();

    int getTempo();

    int getVolume();

    @Deprecated
    void hide();

    void pause();

    void play();

    void play(int i);

    void removeMediaEventListener(MediaEventListener mediaEventListener);

    void resume();

    void setAttribute(int i, int i2);

    void setPitch(int i);

    void setResource(MediaResource mediaResource);

    void setTemp(int i);

    void setVolume(int i);

    @Deprecated
    void show();

    void stop();

    void unsetResource(MediaResource mediaResource);
}
