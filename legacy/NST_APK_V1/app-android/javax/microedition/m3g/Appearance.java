package javax.microedition.m3g;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Appearance extends Object3D {
    private CompositingMode compositingMode;
    private Fog fog;
    private Material material;
    private PolygonMode polygonMode;
    private Texture2D[] textures;

    public Appearance() {
        super(_ctor(Interface.getHandle()));
    }

    private static native long _ctor(long j);

    private static native long _getCompositingMode(long j);

    private static native long _getFog(long j);

    private static native int _getLayer(long j);

    private static native long _getMaterial(long j);

    private static native long _getPolygonMode(long j);

    private static native long _getTexture(long j, int i);

    private static native void _setCompositingMode(long j, long j2);

    private static native void _setFog(long j, long j2);

    private static native void _setLayer(long j, int i);

    private static native void _setMaterial(long j, long j2);

    private static native void _setPolygonMode(long j, long j2);

    private static native void _setTexture(long j, int i, long j2);

    public CompositingMode getCompositingMode() {
        return this.compositingMode;
    }

    public Fog getFog() {
        return this.fog;
    }

    public int getLayer() {
        return _getLayer(this.handle);
    }

    public Material getMaterial() {
        return this.material;
    }

    public PolygonMode getPolygonMode() {
        return this.polygonMode;
    }

    public Texture2D getTexture(int i) {
        return (Texture2D) Object3D.getInstance(_getTexture(this.handle, i));
    }

    public void setCompositingMode(CompositingMode compositingMode) {
        _setCompositingMode(this.handle, compositingMode != null ? compositingMode.handle : 0L);
        this.compositingMode = compositingMode;
    }

    public void setFog(Fog fog) {
        _setFog(this.handle, fog != null ? fog.handle : 0L);
        this.fog = fog;
    }

    public void setLayer(int i) {
        _setLayer(this.handle, i);
    }

    public void setMaterial(Material material) {
        _setMaterial(this.handle, material != null ? material.handle : 0L);
        this.material = material;
    }

    public void setPolygonMode(PolygonMode polygonMode) {
        _setPolygonMode(this.handle, polygonMode != null ? polygonMode.handle : 0L);
        this.polygonMode = polygonMode;
    }

    public void setTexture(int i, Texture2D texture2D) {
        _setTexture(this.handle, i, texture2D != null ? texture2D.handle : 0L);
        if (this.textures == null) {
            this.textures = new Texture2D[Defs.NUM_TEXTURE_UNITS];
        }
        this.textures[i] = texture2D;
    }

    public Appearance(long j) {
        super(j);
        this.compositingMode = (CompositingMode) Object3D.getInstance(_getCompositingMode(j));
        this.fog = (Fog) Object3D.getInstance(_getFog(j));
        this.material = (Material) Object3D.getInstance(_getMaterial(j));
        this.polygonMode = (PolygonMode) Object3D.getInstance(_getPolygonMode(j));
        this.textures = new Texture2D[Defs.NUM_TEXTURE_UNITS];
        for (int i = 0; i < Defs.NUM_TEXTURE_UNITS; i++) {
            this.textures[i] = (Texture2D) Object3D.getInstance(_getTexture(j, i));
        }
    }
}
