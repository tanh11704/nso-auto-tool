package com.vodafone.v10.sound;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SoundPlayer {
    private SoundTrack[] tracks = new SoundTrack[16];

    public static SoundPlayer getPlayer() {
        return new SoundPlayer();
    }

    public SoundTrack getTrack() {
        for (int i = 0; i < 16; i++) {
            SoundTrack[] soundTrackArr = this.tracks;
            if (soundTrackArr[i] == null) {
                soundTrackArr[i] = new SoundTrack();
                return this.tracks[i];
            }
        }
        throw new IllegalStateException("no more tracks available!");
    }
}
