package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AnimationController extends Object3D {
    public AnimationController() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native int _getActiveIntervalEnd(long j);

    private static native int _getActiveIntervalStart(long j);

    private static native float _getPosition(long j, int i);

    private static native int _getRefWorldTime(long j);

    private static native float _getSpeed(long j);

    private static native float _getWeight(long j);

    private static native void _setActiveInterval(long j, int i, int i2);

    private static native void _setPosition(long j, float f, int i);

    private static native void _setSpeed(long j, float f, int i);

    private static native void _setWeight(long j, float f);

    public int getActiveIntervalEnd() {
        return _getActiveIntervalEnd(this.handle);
    }

    public int getActiveIntervalStart() {
        return _getActiveIntervalStart(this.handle);
    }

    public float getPosition(int i) {
        return _getPosition(this.handle, i);
    }

    public int getRefWorldTime() {
        return _getRefWorldTime(this.handle);
    }

    public float getSpeed() {
        return _getSpeed(this.handle);
    }

    public float getWeight() {
        return _getWeight(this.handle);
    }

    public void setActiveInterval(int i, int i2) {
        _setActiveInterval(this.handle, i, i2);
    }

    public void setPosition(float f, int i) {
        _setPosition(this.handle, f, i);
    }

    public void setSpeed(float f, int i) {
        _setSpeed(this.handle, f, i);
    }

    public void setWeight(float f) {
        _setWeight(this.handle, f);
    }

    public AnimationController(long j) {
        super(j);
    }
}
