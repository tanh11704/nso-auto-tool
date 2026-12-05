package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AnimationTrack extends Object3D {
    public static final int ALPHA = 256;
    public static final int AMBIENT_COLOR = 257;
    public static final int COLOR = 258;
    public static final int CROP = 259;
    public static final int DENSITY = 260;
    public static final int DIFFUSE_COLOR = 261;
    public static final int EMISSIVE_COLOR = 262;
    public static final int FAR_DISTANCE = 263;
    public static final int FIELD_OF_VIEW = 264;
    public static final int INTENSITY = 265;
    public static final int MORPH_WEIGHTS = 266;
    public static final int NEAR_DISTANCE = 267;
    public static final int ORIENTATION = 268;
    public static final int PICKABILITY = 269;
    public static final int SCALE = 270;
    public static final int SHININESS = 271;
    public static final int SPECULAR_COLOR = 272;
    public static final int SPOT_ANGLE = 273;
    public static final int SPOT_EXPONENT = 274;
    public static final int TRANSLATION = 275;
    public static final int VISIBILITY = 276;
    private AnimationController controller;
    private KeyframeSequence sequence;

    public AnimationTrack(long j) {
        super(j);
        this.controller = (AnimationController) Object3D.getInstance(_getController(j));
        this.sequence = (KeyframeSequence) Object3D.getInstance(_getSequence(j));
    }

    private static native long _ctor(long j, long j2, int i);

    private static native long _getController(long j);

    private static native long _getSequence(long j);

    private static native int _getTargetProperty(long j);

    private static native void _setController(long j, long j2);

    public AnimationController getController() {
        return this.controller;
    }

    public KeyframeSequence getKeyframeSequence() {
        return this.sequence;
    }

    public int getTargetProperty() {
        return _getTargetProperty(this.handle);
    }

    public void setController(AnimationController animationController) {
        _setController(this.handle, animationController != null ? animationController.handle : 0L);
        this.controller = animationController;
    }

    public AnimationTrack(KeyframeSequence keyframeSequence, int i) {
        super(_ctor(Interface.getHandle(), keyframeSequence != null ? keyframeSequence.handle : 0L, i));
        this.sequence = keyframeSequence;
    }
}
