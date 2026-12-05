package com.siemens.mp.lcdui;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Image extends com.siemens.mp.ui.Image {
    public static javax.microedition.lcdui.Image createImageFromFile(String str, boolean z) {
        return javax.microedition.lcdui.Image.createImage(str);
    }

    public static void setPixelColor(javax.microedition.lcdui.Image image, int i, int i2, int i3) {
        image.getBitmap().setPixel(i, i2, i3);
    }
}
