package com.siemens.mp.color_game;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Sprite extends Layer {
    private static final int ALPHA_BITMASK = -16777216;
    private static final int FULLY_OPAQUE_ALPHA = -16777216;
    private static final int INVERTED_AXES = 4;
    private static final int X_FLIP = 2;
    private static final int Y_FLIP = 1;
    int collisionRectHeight;
    int collisionRectWidth;
    int collisionRectX;
    int collisionRectY;
    private boolean customSequenceDefined;
    int[] frameCoordsX;
    int[] frameCoordsY;
    int[] frameSequence;
    int numberFrames;
    private int sequenceIndex;
    Image sourceImage;
    int srcFrameHeight;
    int srcFrameWidth;

    public Sprite(Image image) {
        super(image.getWidth(), image.getHeight());
        initializeFrames(image, image.getWidth(), image.getHeight(), false);
        initCollisionRectBounds();
    }

    private static boolean doPixelCollision(int i, int i2, int i3, int i4, Image image, Image image2, int i5, int i6) {
        int i7 = i6 * i5;
        int[] iArr = new int[i7];
        int[] iArr2 = new int[i7];
        image.getRGB(iArr, 0, i5, i, i2, i5, i6);
        image2.getRGB(iArr2, 0, i5, i3, i4, i5, i6);
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = i8;
            int i12 = i9;
            for (int i13 = 0; i13 < i5; i13++) {
                if ((iArr[i11] & (-16777216)) == -16777216 && (iArr2[i12] & (-16777216)) == -16777216) {
                    return true;
                }
                i11++;
                i12++;
            }
            i8 += i5;
            i9 += i5;
        }
        return false;
    }

    private int getImageTopLeftX(int i) {
        return (i - this.x) + this.frameCoordsX[this.frameSequence[this.sequenceIndex]];
    }

    private int getImageTopLeftY(int i) {
        return (i - this.y) + this.frameCoordsY[this.frameSequence[this.sequenceIndex]];
    }

    private void initCollisionRectBounds() {
        this.collisionRectX = 0;
        this.collisionRectY = 0;
        this.collisionRectWidth = this.width;
        this.collisionRectHeight = this.height;
    }

    private void initializeFrames(Image image, int i, int i2, boolean z) {
        int width = image.getWidth();
        int height = image.getHeight();
        this.sourceImage = image;
        this.srcFrameWidth = i;
        this.srcFrameHeight = i2;
        int i3 = (width / i) * (height / i2);
        this.numberFrames = i3;
        this.frameCoordsX = new int[i3];
        this.frameCoordsY = new int[i3];
        if (!z) {
            this.sequenceIndex = 0;
        }
        if (!this.customSequenceDefined) {
            this.frameSequence = new int[i3];
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < height) {
            int i6 = 0;
            while (i6 < width) {
                this.frameCoordsX[i5] = i6;
                this.frameCoordsY[i5] = i4;
                if (!this.customSequenceDefined) {
                    this.frameSequence[i5] = i5;
                }
                i5++;
                i6 += i;
            }
            i4 += i2;
        }
    }

    private boolean intersectRect(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return i5 < i3 && i6 < i4 && i7 > i && i8 > i2;
    }

    public final boolean collidesWith(Sprite sprite, boolean z) {
        int i;
        int i2;
        if (sprite.visible && this.visible) {
            int i3 = sprite.x + sprite.collisionRectX;
            int i4 = sprite.y + sprite.collisionRectY;
            int i5 = i3 + sprite.collisionRectWidth;
            int i6 = i4 + sprite.collisionRectHeight;
            int i7 = this.x + this.collisionRectX;
            int i8 = this.y + this.collisionRectY;
            int i9 = i7 + this.collisionRectWidth;
            int i10 = i8 + this.collisionRectHeight;
            if (intersectRect(i3, i4, i5, i6, i7, i8, i9, i10)) {
                if (!z) {
                    return true;
                }
                int i11 = this.collisionRectX;
                int i12 = i11 < 0 ? this.x : i7;
                int i13 = this.collisionRectY;
                int i14 = i13 < 0 ? this.y : i8;
                int i15 = i11 + this.collisionRectWidth;
                int i16 = this.width;
                if (i15 > i16) {
                    i9 = this.x + i16;
                }
                int i17 = i9;
                int i18 = i13 + this.collisionRectHeight;
                int i19 = this.height;
                if (i18 > i19) {
                    i10 = this.y + i19;
                }
                int i20 = i10;
                int i21 = sprite.collisionRectX;
                if (i21 < 0) {
                    i3 = sprite.x;
                }
                int i22 = sprite.collisionRectY;
                if (i22 < 0) {
                    i4 = sprite.y;
                }
                int i23 = i21 + sprite.collisionRectWidth;
                int i24 = sprite.width;
                if (i23 > i24) {
                    i5 = sprite.x + i24;
                }
                int i25 = i22 + sprite.collisionRectHeight;
                int i26 = sprite.height;
                if (i25 > i26) {
                    i6 = sprite.y + i26;
                }
                int i27 = i14;
                int i28 = i12;
                if (!intersectRect(i3, i4, i5, i6, i12, i14, i17, i20)) {
                    return false;
                }
                int i29 = i28 < i3 ? i3 : i28;
                int i30 = i27 < i4 ? i4 : i27;
                if (i17 >= i5) {
                    i = i5;
                }
                if (
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v1 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 255
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.siemens.mp.color_game.Sprite.collidesWith(com.siemens.mp.color_game.Sprite, boolean):boolean");
            }

            public final int getFrame() {
                return this.sequenceIndex;
            }

            public int getFrameSequenceLength() {
                return this.frameSequence.length;
            }

            public int getRawFrameCount() {
                return this.numberFrames;
            }

            public void nextFrame() {
                this.sequenceIndex = (this.sequenceIndex + 1) % this.frameSequence.length;
            }

            @Override // com.siemens.mp.color_game.Layer
            public final void paint(Graphics graphics) {
                graphics.getClass();
                if (this.visible) {
                    Image image = this.sourceImage;
                    int[] iArr = this.frameCoordsX;
                    int i = this.frameSequence[this.sequenceIndex];
                    graphics.drawRegion(image, iArr[i], this.frameCoordsY[i], this.srcFrameWidth, this.srcFrameHeight, 0, this.x, this.y, 20);
                }
            }

            public void prevFrame() {
                int i = this.sequenceIndex;
                if (i == 0) {
                    this.sequenceIndex = this.frameSequence.length - 1;
                } else {
                    this.sequenceIndex = i - 1;
                }
            }

            public void setFrame(int i) {
                if (i < 0 || i >= this.frameSequence.length) {
                    throw new IndexOutOfBoundsException();
                }
                this.sequenceIndex = i;
            }

            public void setFrameSequence(int[] iArr) {
                if (iArr == null) {
                    this.sequenceIndex = 0;
                    this.customSequenceDefined = false;
                    this.frameSequence = new int[this.numberFrames];
                    for (int i = 0; i < this.numberFrames; i++) {
                        this.frameSequence[i] = i;
                    }
                    return;
                }
                if (iArr.length < 1) {
                    throw new IllegalArgumentException();
                }
                for (int i2 : iArr) {
                    if (i2 < 0 || i2 >= this.numberFrames) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                }
                this.customSequenceDefined = true;
                int[] iArr2 = new int[iArr.length];
                this.frameSequence = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                this.sequenceIndex = 0;
            }

            public void setImage(Image image, int i, int i2) {
                boolean z = true;
                if (i < 1 || i2 < 1 || image.getWidth() % i != 0 || image.getHeight() % i2 != 0) {
                    throw new IllegalArgumentException();
                }
                if ((image.getHeight() / i2) * (image.getWidth() / i) < this.numberFrames) {
                    z = false;
                    this.customSequenceDefined = false;
                }
                if (this.srcFrameWidth == i && this.srcFrameHeight == i2) {
                    initializeFrames(image, i, i2, z);
                    return;
                }
                setWidth(i);
                setHeight(i2);
                initializeFrames(image, i, i2, z);
                initCollisionRectBounds();
            }

            public Sprite(Image image, int i, int i2) {
                super(i, i2);
                if (i >= 1 && i2 >= 1 && image.getWidth() % i == 0 && image.getHeight() % i2 == 0) {
                    initializeFrames(image, i, i2, false);
                    initCollisionRectBounds();
                    return;
                }
                throw new IllegalArgumentException();
            }

            public Sprite(Sprite sprite) {
                super(sprite != null ? sprite.getWidth() : 0, sprite != null ? sprite.getHeight() : 0);
                sprite.getClass();
                this.sourceImage = Image.createImage(sprite.sourceImage);
                int i = sprite.numberFrames;
                this.numberFrames = i;
                int[] iArr = new int[i];
                this.frameCoordsX = iArr;
                this.frameCoordsY = new int[i];
                System.arraycopy(sprite.frameCoordsX, 0, iArr, 0, sprite.getRawFrameCount());
                System.arraycopy(sprite.frameCoordsY, 0, this.frameCoordsY, 0, sprite.getRawFrameCount());
                this.x = sprite.getX();
                this.y = sprite.getY();
                this.collisionRectX = sprite.collisionRectX;
                this.collisionRectY = sprite.collisionRectY;
                this.collisionRectWidth = sprite.collisionRectWidth;
                this.collisionRectHeight = sprite.collisionRectHeight;
                this.srcFrameWidth = sprite.srcFrameWidth;
                this.srcFrameHeight = sprite.srcFrameHeight;
                setVisible(sprite.isVisible());
                this.frameSequence = new int[sprite.getFrameSequenceLength()];
                setFrameSequence(sprite.frameSequence);
                setFrame(sprite.getFrame());
            }

            public final boolean collidesWith(Image image, int i, int i2, boolean z) {
                if (!this.visible) {
                    return false;
                }
                int width = image.getWidth() + i;
                int height = image.getHeight() + i2;
                int i3 = this.x + this.collisionRectX;
                int i4 = this.y + this.collisionRectY;
                int i5 = i3 + this.collisionRectWidth;
                int i6 = i4 + this.collisionRectHeight;
                if (!intersectRect(i, i2, width, height, i3, i4, i5, i6)) {
                    return false;
                }
                if (!z) {
                    return true;
                }
                int i7 = this.collisionRectX;
                if (i7 < 0) {
                    i3 = this.x;
                }
                int i8 = this.collisionRectY;
                int i9 = i8 < 0 ? this.y : i4;
                int i10 = i7 + this.collisionRectWidth;
                int i11 = this.width;
                if (i10 > i11) {
                    i5 = this.x + i11;
                }
                int i12 = i5;
                int i13 = i8 + this.collisionRectHeight;
                int i14 = this.height;
                if (i13 > i14) {
                    i6 = this.y + i14;
                }
                int i15 = i6;
                int i16 = i9;
                if (!intersectRect(i, i2, width, height, i3, i9, i12, i15)) {
                    return false;
                }
                if (i3 < i) {
                    i3 = i;
                }
                int i17 = i16 < i2 ? i2 : i16;
                if (i12 < width) {
                    width = i12;
                }
                if (i15 < height) {
                    height = i15;
                }
                return doPixelCollision(getImageTopLeftX(i3), getImageTopLeftY(i17), i3 - i, i17 - i2, this.sourceImage, image, Math.abs(width - i3), Math.abs(height - i17));
            }
        }
