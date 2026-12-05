package com.arthenica.mobileffmpeg;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Statistics {
    private double bitrate;
    private long size;
    private double speed;
    private int time;
    private float videoFps;
    private int videoFrameNumber;
    private float videoQuality;

    public Statistics() {
        this.videoFrameNumber = 0;
        this.videoFps = 0.0f;
        this.videoQuality = 0.0f;
        this.size = 0L;
        this.time = 0;
        this.bitrate = 0.0d;
        this.speed = 0.0d;
    }

    public double getBitrate() {
        return this.bitrate;
    }

    public long getSize() {
        return this.size;
    }

    public double getSpeed() {
        return this.speed;
    }

    public int getTime() {
        return this.time;
    }

    public float getVideoFps() {
        return this.videoFps;
    }

    public int getVideoFrameNumber() {
        return this.videoFrameNumber;
    }

    public float getVideoQuality() {
        return this.videoQuality;
    }

    public void setBitrate(double d) {
        this.bitrate = d;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public void setSpeed(double d) {
        this.speed = d;
    }

    public void setTime(int i) {
        this.time = i;
    }

    public void setVideoFps(float f) {
        this.videoFps = f;
    }

    public void setVideoFrameNumber(int i) {
        this.videoFrameNumber = i;
    }

    public void setVideoQuality(float f) {
        this.videoQuality = f;
    }

    public void update(Statistics statistics) {
        if (statistics != null) {
            if (statistics.getVideoFrameNumber() > 0) {
                this.videoFrameNumber = statistics.getVideoFrameNumber();
            }
            if (statistics.getVideoFps() > 0.0f) {
                this.videoFps = statistics.getVideoFps();
            }
            if (statistics.getVideoQuality() > 0.0f) {
                this.videoQuality = statistics.getVideoQuality();
            }
            if (statistics.getSize() > 0) {
                this.size = statistics.getSize();
            }
            if (statistics.getTime() > 0) {
                this.time = statistics.getTime();
            }
            if (statistics.getBitrate() > 0.0d) {
                this.bitrate = statistics.getBitrate();
            }
            if (statistics.getSpeed() > 0.0d) {
                this.speed = statistics.getSpeed();
            }
        }
    }

    public Statistics(int i, float f, float f2, long j, int i2, double d, double d2) {
        this.videoFrameNumber = i;
        this.videoFps = f;
        this.videoQuality = f2;
        this.size = j;
        this.time = i2;
        this.bitrate = d;
        this.speed = d2;
    }
}
