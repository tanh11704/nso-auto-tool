package javax.microedition.m3g;

import java.lang.ref.WeakReference;
import java.util.Hashtable;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class Interface {
    private static final int ANIMATION_CONTROLLER = 1;
    private static final int ANIMATION_TRACK = 2;
    private static final int APPEARANCE = 3;
    private static final int BACKGROUND = 4;
    private static final int CAMERA = 5;
    private static final int COMPOSITING_MODE = 6;
    private static final int FOG = 7;
    private static final int GROUP = 8;
    private static final int IMAGE_2D = 9;
    private static final int INDEX_BUFFER = 10;
    private static final int KEYFRAME_SEQUENCE = 11;
    private static final int LIGHT = 12;
    private static final int LOADER = 13;
    private static final int MATERIAL = 14;
    private static final int MESH = 15;
    private static final int MORPHING_MESH = 16;
    private static final int POLYGON_MODE = 17;
    private static final int RENDER_CONTEXT = 18;
    private static final int SKINNED_MESH = 19;
    private static final int SPRITE_3D = 20;
    private static final int TEXTURE_2D = 21;
    private static final int VERTEX_ARRAY = 22;
    private static final int VERTEX_BUFFER = 23;
    private static final int WORLD = 24;
    private static Interface instance;
    private long handle;
    private final Hashtable liveObjects = new Hashtable();
    private boolean iShutdown = false;
    private boolean iNativeInitialized = false;

    private Interface() {
        initNativePeer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long _ctor();

    private static native int _getClassID(long j);

    public static final void deregister(Object3D object3D, Interface r5) {
        r5.liveObjects.remove(new Long(object3D.handle));
        if (r5.liveObjects.isEmpty() && r5.iShutdown) {
            r5.registeredFinalize();
        }
    }

    private void doFinalize() {
        registeredFinalize();
    }

    public static final Object3D findObject(long j) {
        Interface r0 = getInstance();
        Long l = new Long(j);
        Object obj = r0.liveObjects.get(l);
        if (obj == null) {
            return null;
        }
        Object3D object3D = (Object3D) ((WeakReference) obj).get();
        if (object3D == null) {
            r0.liveObjects.remove(l);
        }
        return object3D;
    }

    public static final long getHandle() {
        getInstance().integrityCheck();
        return getInstance().handle;
    }

    public static final Interface getInstance() {
        if (instance == null) {
            instance = new Interface();
        }
        return instance;
    }

    public static final Object3D getObjectInstance(long j) {
        if (j == 0) {
            return null;
        }
        Object3D object3DFindObject = findObject(j);
        if (object3DFindObject != null) {
            return object3DFindObject;
        }
        switch (_getClassID(j)) {
            case 1:
                return new AnimationController(j);
            case 2:
                return new AnimationTrack(j);
            case 3:
                return new Appearance(j);
            case 4:
                return new Background(j);
            case 5:
                return new Camera(j);
            case 6:
                return new CompositingMode(j);
            case 7:
                return new Fog(j);
            case 8:
                return new Group(j);
            case 9:
                return new Image2D(j);
            case 10:
                return new TriangleStripArray(j);
            case 11:
                return new KeyframeSequence(j);
            case 12:
                return new Light(j);
            case 13:
            case 18:
            default:
                throw new Error();
            case 14:
                return new Material(j);
            case 15:
                return new Mesh(j);
            case 16:
                return new MorphingMesh(j);
            case 17:
                return new PolygonMode(j);
            case 19:
                return new SkinnedMesh(j);
            case 20:
                return new Sprite3D(j);
            case 21:
                return new Texture2D(j);
            case 22:
                return new VertexArray(j);
            case 23:
                return new VertexBuffer(j);
            case 24:
                return new World(j);
        }
    }

    private boolean initNativePeer() {
        if (this.iNativeInitialized) {
            return true;
        }
        if (!Platform.uiThreadAvailable()) {
            return false;
        }
        Platform.executeInUIThread(new M3gRunnable() { // from class: javax.microedition.m3g.Interface.1
            @Override // javax.microedition.m3g.M3gRunnable
            public void doRun() {
                Interface.this.handle = Interface._ctor();
            }
        });
        this.iNativeInitialized = true;
        return true;
    }

    private void integrityCheck() {
        if (!this.iNativeInitialized && !initNativePeer()) {
            throw new Error("UI thread not available");
        }
    }

    public static final void register(Object3D object3D) {
        getInstance().liveObjects.put(new Long(object3D.handle), new WeakReference(object3D));
    }

    private final void registeredFinalize() {
        if (instance != null) {
            Platform.executeInUIThread(new M3gRunnable() { // from class: javax.microedition.m3g.Interface.2
                @Override // javax.microedition.m3g.M3gRunnable
                public void doRun() {
                    Platform.finalizeInterface(Interface.this.handle);
                }
            });
            instance = null;
        }
    }

    public void finalize() {
        doFinalize();
    }

    public boolean isFullyInitialized() {
        return this.iNativeInitialized;
    }

    public void signalShutdown() {
        this.iShutdown = true;
    }

    public static final void register(Loader loader) {
        getInstance().liveObjects.put(new Long(loader.handle), new WeakReference(loader));
    }

    public static final void deregister(Loader loader, Interface r5) {
        r5.liveObjects.remove(new Long(loader.handle));
        if (r5.liveObjects.isEmpty() && r5.iShutdown) {
            r5.registeredFinalize();
        }
    }
}
