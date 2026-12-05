package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class GameCanvas extends Canvas {
    public static final int DOWN_PRESSED = 64;
    public static final int FIRE_PRESSED = 256;
    public static final int GAME_A_PRESSED = 512;
    public static final int GAME_B_PRESSED = 1024;
    public static final int GAME_C_PRESSED = 2048;
    public static final int GAME_D_PRESSED = 4096;
    public static final int LEFT_PRESSED = 4;
    public static final int RIGHT_PRESSED = 32;
    public static final int UP_PRESSED = 2;
    private final Image image = Image.createImage(this.width, this.maxHeight);
    private int keyState;
    private final boolean suppressCommands;

    public GameCanvas(boolean z) {
        this.suppressCommands = z;
    }

    private int convertGameKeyCode(int i) {
        if (i == -5) {
            return 256;
        }
        if (i == -4) {
            return 32;
        }
        if (i == -3) {
            return 4;
        }
        if (i == -2) {
            return 64;
        }
        if (i == -1) {
            return 2;
        }
        if (i == 35) {
            return 4096;
        }
        if (i == 42) {
            return 2048;
        }
        if (i == 50) {
            return 2;
        }
        switch (i) {
            case 52:
                return 4;
            case 53:
                return 256;
            case 54:
                return 32;
            case 55:
                return 512;
            case 56:
                return 64;
            case 57:
                return 1024;
            default:
                return 0;
        }
    }

    @Override // javax.microedition.lcdui.Canvas
    public void doShowNotify() {
        this.keyState = 0;
        super.doShowNotify();
    }

    public void flushGraphics() {
        flushGraphics(0, 0, this.width, this.height);
    }

    public Graphics getGraphics() {
        return this.image.getGraphics();
    }

    public int getKeyStates() {
        return this.keyState;
    }

    @Override // javax.microedition.lcdui.Canvas
    public void paint(Graphics graphics) {
        graphics.drawImage(this.image, 0, 0, 20);
    }

    @Override // javax.microedition.lcdui.Canvas
    public void postKeyPressed(int i) {
        int iConvertGameKeyCode = convertGameKeyCode(i);
        if (iConvertGameKeyCode != 0) {
            this.keyState = iConvertGameKeyCode | this.keyState;
            if (this.suppressCommands) {
                return;
            }
        }
        super.postKeyPressed(i);
    }

    @Override // javax.microedition.lcdui.Canvas
    public void postKeyReleased(int i) {
        int iConvertGameKeyCode = convertGameKeyCode(i);
        if (iConvertGameKeyCode != 0) {
            this.keyState = (iConvertGameKeyCode ^ (-1)) & this.keyState;
            if (this.suppressCommands) {
                return;
            }
        }
        super.postKeyReleased(i);
    }

    @Override // javax.microedition.lcdui.Canvas
    public void postKeyRepeated(int i) {
        if (!this.suppressCommands || convertGameKeyCode(i) == 0) {
            super.postKeyRepeated(i);
        }
    }

    public void flushGraphics(int i, int i2, int i3, int i4) {
        flushBuffer(this.image, i, i2, i3, i4);
    }
}
