package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Background extends Object3D {
    public static final int BORDER = 32;
    public static final int REPEAT = 33;
    private Image2D image;

    public Background() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native void _enable(long j, int i, boolean z);

    private static native int _getColor(long j);

    private static native int _getCrop(long j, int i);

    private static native long _getImage(long j);

    private static native int _getImageMode(long j, int i);

    private static native boolean _isEnabled(long j, int i);

    private static native void _setColor(long j, int i);

    private static native void _setCrop(long j, int i, int i2, int i3, int i4);

    private static native void _setImage(long j, long j2);

    private static native void _setImageMode(long j, int i, int i2);

    public int getColor() {
        return _getColor(this.handle);
    }

    public int getCropHeight() {
        return _getCrop(this.handle, 3);
    }

    public int getCropWidth() {
        return _getCrop(this.handle, 2);
    }

    public int getCropX() {
        return _getCrop(this.handle, 0);
    }

    public int getCropY() {
        return _getCrop(this.handle, 1);
    }

    public Image2D getImage() {
        return this.image;
    }

    public int getImageModeX() {
        return _getImageMode(this.handle, 0);
    }

    public int getImageModeY() {
        return _getImageMode(this.handle, 1);
    }

    public boolean isColorClearEnabled() {
        return _isEnabled(this.handle, 0);
    }

    public boolean isDepthClearEnabled() {
        return _isEnabled(this.handle, 1);
    }

    public void setColor(int i) {
        _setColor(this.handle, i);
    }

    public void setColorClearEnable(boolean z) {
        _enable(this.handle, 0, z);
    }

    public void setCrop(int i, int i2, int i3, int i4) {
        _setCrop(this.handle, i, i2, i3, i4);
    }

    public void setDepthClearEnable(boolean z) {
        _enable(this.handle, 1, z);
    }

    public void setImage(Image2D image2D) {
        _setImage(this.handle, image2D != null ? image2D.handle : 0L);
        this.image = image2D;
    }

    public void setImageMode(int i, int i2) {
        _setImageMode(this.handle, i, i2);
    }

    public Background(long j) {
        super(j);
        this.image = (Image2D) Object3D.getInstance(_getImage(j));
    }
}
