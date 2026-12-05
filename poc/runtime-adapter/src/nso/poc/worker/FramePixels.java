package nso.poc.worker;

import org.microemu.device.MutableImage;

/** J2SEMutableImage.getData() reuses a completed PixelGrabber; getRGB grabs current pixels. */
public final class FramePixels {
    private FramePixels() {}
    public static int[] copy(MutableImage image) {
        int[] pixels=new int[Math.multiplyExact(image.getWidth(),image.getHeight())];
        image.getRGB(pixels,0,image.getWidth(),0,0,image.getWidth(),image.getHeight());
        return pixels;
    }
}
