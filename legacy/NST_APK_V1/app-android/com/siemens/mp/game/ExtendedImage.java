package com.siemens.mp.game;

import com.siemens.mp.misc.NativeMem;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ExtendedImage extends NativeMem {
    private Image image;

    public ExtendedImage(Image image) {
        if (image == null || image.getWidth() % 8 != 0) {
            throw new IllegalArgumentException("ExtendedImage: width is not divisible by 8");
        }
        this.image = image;
    }

    public void blitToScreen(int i, int i2) {
        Displayable current = Display.getDisplay(null).getCurrent();
        if (current instanceof Canvas) {
            ((Canvas) current).flushBuffer(this.image, i, i2);
        }
    }

    public void clear(byte b) {
        int i = b == 0 ? 16777215 : 0;
        Graphics graphics = this.image.getGraphics();
        graphics.setColor(i);
        graphics.fillRect(0, 0, this.image.getWidth(), this.image.getHeight());
    }

    public Image getImage() {
        return this.image;
    }

    public int getPixel(int i, int i2) {
        return 0;
    }

    public void setPixels(byte[] bArr, int i, int i2, int i3, int i4) {
        this.image.getGraphics().drawImage(com.siemens.mp.ui.Image.createImageFromBitmap(bArr, i3, i4), i, i2, 0);
    }

    public void setPixel(int i, int i2, byte b) {
    }

    public void getPixelBytes(byte[] bArr, int i, int i2, int i3, int i4) {
    }
}
