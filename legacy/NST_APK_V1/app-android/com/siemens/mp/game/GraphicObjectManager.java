package com.siemens.mp.game;

import com.siemens.mp.misc.NativeMem;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class GraphicObjectManager extends NativeMem {
    private Vector<GraphicObject> v = new Vector<>();

    public static byte[] createTextureBits(int i, int i2, byte[] bArr) {
        return null;
    }

    public void addObject(GraphicObject graphicObject) {
        this.v.addElement(graphicObject);
    }

    public void deleteObject(GraphicObject graphicObject) {
        this.v.removeElement(graphicObject);
    }

    public GraphicObject getObjectAt(int i) {
        return this.v.elementAt(i);
    }

    public int getObjectPosition(GraphicObject graphicObject) {
        return this.v.indexOf(graphicObject);
    }

    public void insertObject(GraphicObject graphicObject, int i) {
        this.v.insertElementAt(graphicObject, i);
    }

    public void paint(ExtendedImage extendedImage, int i, int i2) {
        paint(extendedImage.getImage(), i, i2);
    }

    public void deleteObject(int i) {
        this.v.removeElementAt(i);
    }

    public void paint(Image image, int i, int i2) {
        Graphics singleGraphics = image.getSingleGraphics();
        for (int i3 = 0; i3 < this.v.size(); i3++) {
            GraphicObject graphicObjectElementAt = this.v.elementAt(i3);
            if (graphicObjectElementAt.getVisible()) {
                if (graphicObjectElementAt instanceof Sprite) {
                    ((Sprite) graphicObjectElementAt).paint(singleGraphics);
                } else if (graphicObjectElementAt instanceof TiledBackground) {
                    ((TiledBackground) graphicObjectElementAt).paint(singleGraphics);
                }
            }
        }
    }
}
