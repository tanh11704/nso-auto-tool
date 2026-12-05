package javax.microedition.m3g;

import java.util.Vector;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Group extends Node {
    Vector children;

    public Group() {
        super(_ctor(Interface.getHandle()));
    }

    private static native void _addChild(long j, long j2);

    private static native long _ctor(long j);

    private static native long _getChild(long j, int i);

    private static native int _getChildCount(long j);

    private static native long _pick2D(long j, int i, float f, float f2, long j2, float[] fArr);

    private static native long _pick3D(long j, int i, float[] fArr, float[] fArr2);

    private static native void _removeChild(long j, long j2);

    private void detachChild(Node node) {
        Vector vector = this.children;
        if (vector == null || !vector.removeElement(node)) {
            return;
        }
        if (this.children.isEmpty()) {
            this.children = null;
        }
        node.setParent(null);
    }

    private void linkChild(Node node) {
        if (node == null) {
            throw new Error();
        }
        if (this.children == null) {
            this.children = new Vector();
        }
        this.children.addElement(node);
        node.setParent(this);
    }

    public void addChild(Node node) {
        _addChild(this.handle, node != null ? node.handle : 0L);
        if (node != null) {
            linkChild(node);
        }
    }

    public Node getChild(int i) {
        return (Node) Object3D.getInstance(_getChild(this.handle, i));
    }

    public int getChildCount() {
        return _getChildCount(this.handle);
    }

    public boolean pick(int i, float f, float f2, float f3, float f4, float f5, float f6, RayIntersection rayIntersection) {
        float[] fArrCreateResult = RayIntersection.createResult();
        long j_pick3D = _pick3D(this.handle, i, new float[]{f, f2, f3, f4, f5, f6}, fArrCreateResult);
        if (j_pick3D == 0) {
            return false;
        }
        if (rayIntersection != null) {
            rayIntersection.fill(j_pick3D, fArrCreateResult);
        }
        return true;
    }

    public void removeChild(Node node) {
        if (node != null) {
            _removeChild(this.handle, node.handle);
            detachChild(node);
        }
    }

    public Group(long j) {
        super(j);
        int i_getChildCount = _getChildCount(j);
        while (true) {
            int i = i_getChildCount - 1;
            if (i_getChildCount <= 0) {
                return;
            }
            linkChild((Node) Object3D.getInstance(_getChild(j, i)));
            i_getChildCount = i;
        }
    }

    public boolean pick(int i, float f, float f2, Camera camera, RayIntersection rayIntersection) {
        float[] fArrCreateResult = RayIntersection.createResult();
        long j_pick2D = _pick2D(this.handle, i, f, f2, camera != null ? camera.handle : 0L, fArrCreateResult);
        if (j_pick2D == 0) {
            return false;
        }
        if (rayIntersection == null) {
            return true;
        }
        rayIntersection.fill(j_pick2D, fArrCreateResult);
        return true;
    }
}
