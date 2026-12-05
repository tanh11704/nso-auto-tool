package com.mascotcapsule.micro3d.v3;

import android.widget.Toast;
import androidx.preference.e;
import defpackage.H3;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.ViewHandler;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Graphics3D {
    public static final int COMMAND_AFFINE_INDEX = -2030043136;
    public static final int COMMAND_AMBIENT_LIGHT = -1610612736;
    public static final int COMMAND_ATTRIBUTE = -2097152000;
    public static final int COMMAND_CENTER = -2063597568;
    public static final int COMMAND_CLIP = -2080374784;
    public static final int COMMAND_DIRECTION_LIGHT = -1593835520;
    public static final int COMMAND_END = Integer.MIN_VALUE;
    public static final int COMMAND_FLUSH = -2113929216;
    public static final int COMMAND_LIST_VERSION_1_0 = -33554431;
    public static final int COMMAND_NOP = -2130706432;
    public static final int COMMAND_PARALLEL_SCALE = -1879048192;
    public static final int COMMAND_PARALLEL_SIZE = -1862270976;
    public static final int COMMAND_PERSPECTIVE_FOV = -1845493760;
    public static final int COMMAND_PERSPECTIVE_WH = -1828716544;
    public static final int COMMAND_TEXTURE_INDEX = -2046820352;
    public static final int COMMAND_THRESHOLD = -1358954496;
    public static final int ENV_ATTR_LIGHTING = 1;
    public static final int ENV_ATTR_SEMI_TRANSPARENT = 8;
    public static final int ENV_ATTR_SPHERE_MAP = 2;
    public static final int ENV_ATTR_TOON_SHADING = 4;
    public static final int PATTR_BLEND_ADD = 64;
    public static final int PATTR_BLEND_HALF = 32;
    public static final int PATTR_BLEND_NORMAL = 0;
    public static final int PATTR_BLEND_SUB = 96;
    public static final int PATTR_COLORKEY = 16;
    public static final int PATTR_LIGHTING = 1;
    public static final int PATTR_SPHERE_MAP = 2;
    public static final int PDATA_COLOR_NONE = 0;
    public static final int PDATA_COLOR_PER_COMMAND = 1024;
    public static final int PDATA_COLOR_PER_FACE = 2048;
    public static final int PDATA_NORMAL_NONE = 0;
    public static final int PDATA_NORMAL_PER_FACE = 512;
    public static final int PDATA_NORMAL_PER_VERTEX = 768;
    public static final int PDATA_POINT_SPRITE_PARAMS_PER_CMD = 4096;
    public static final int PDATA_POINT_SPRITE_PARAMS_PER_FACE = 8192;
    public static final int PDATA_POINT_SPRITE_PARAMS_PER_VERTEX = 12288;
    public static final int PDATA_TEXURE_COORD = 12288;
    public static final int PDATA_TEXURE_COORD_NONE = 0;
    public static final int POINT_SPRITE_LOCAL_SIZE = 0;
    public static final int POINT_SPRITE_NO_PERS = 2;
    public static final int POINT_SPRITE_PERSPECTIVE = 0;
    public static final int POINT_SPRITE_PIXEL_SIZE = 1;
    public static final int PRIMITVE_LINES = 33554432;
    public static final int PRIMITVE_POINTS = 16777216;
    public static final int PRIMITVE_POINT_SPRITES = 83886080;
    public static final int PRIMITVE_QUADS = 67108864;
    public static final int PRIMITVE_TRIANGLES = 50331648;
    private Graphics graphics;
    private boolean isBound = false;
    private Render render;

    static {
        if (e.a(ContextHolder.getAppContext()).getBoolean("micro3d_using_message", false)) {
            ViewHandler.postEvent(new H3(2));
        }
    }

    private void checkTargetIsValid() {
        if (!this.isBound) {
            throw new IllegalStateException("No target is bound");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0() {
        Toast.makeText(ContextHolder.getAppContext(), "Mascot Capsule 3D!", 1).show();
    }

    public final synchronized void bind(Graphics graphics) {
        try {
            if (graphics == null) {
                throw new NullPointerException("Argument 'Graphics' is NULL");
            }
            if (this.isBound || this.render != null) {
                throw new IllegalStateException("Target already bound");
            }
            Render render = Render.getRender();
            this.render = render;
            render.bind(graphics);
            this.graphics = graphics;
            this.isBound = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void drawCommandList(Texture[] textureArr, int i, int i2, FigureLayout figureLayout, Effect3D effect3D, int[] iArr) {
        if (this.isBound) {
            if (figureLayout == null || effect3D == null || iArr == null) {
                throw null;
            }
            if (textureArr != null) {
                for (Texture texture : textureArr) {
                    texture.getClass();
                }
            }
            this.render.drawCmd(textureArr, i, i2, figureLayout, effect3D, iArr);
        }
    }

    public final void drawFigure(Figure figure, int i, int i2, FigureLayout figureLayout, Effect3D effect3D) {
        checkTargetIsValid();
        if (figure == null || figureLayout == null || effect3D == null) {
            throw null;
        }
        this.render.drawFigure(figure, i, i2, figureLayout, effect3D);
    }

    public final void flush() {
        checkTargetIsValid();
        this.render.flush();
    }

    public final synchronized void release(Graphics graphics) {
        try {
            if (graphics == null) {
                throw new NullPointerException("Argument 'Graphics' is NULL");
            }
            if (graphics == this.graphics) {
                if (this.isBound) {
                    this.render.release();
                    this.isBound = false;
                }
                this.render = null;
                return;
            }
            Render render = this.render;
            if (render != null) {
                render.reset();
            }
            this.render = null;
            this.isBound = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void renderFigure(Figure figure, int i, int i2, FigureLayout figureLayout, Effect3D effect3D) {
        checkTargetIsValid();
        if (figure == null || figureLayout == null || effect3D == null) {
            throw null;
        }
        this.render.postFigure(figure, i, i2, figureLayout, effect3D);
    }

    public final void renderPrimitives(Texture texture, int i, int i2, FigureLayout figureLayout, Effect3D effect3D, int i3, int i4, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        if (this.isBound) {
            if (figureLayout == null || effect3D == null || iArr == null || iArr2 == null || iArr3 == null || iArr4 == null) {
                throw null;
            }
            if (i3 < 0 || i4 <= 0 || i4 >= 256) {
                throw new IllegalArgumentException();
            }
            this.render.postPrimitives(texture, i, i2, figureLayout, effect3D, i3, i4, (int[]) iArr.clone(), (int[]) iArr2.clone(), (int[]) iArr3.clone(), (int[]) iArr4.clone());
        }
    }

    public final void drawCommandList(Texture texture, int i, int i2, FigureLayout figureLayout, Effect3D effect3D, int[] iArr) {
        if (this.isBound) {
            Texture[] textureArr = texture == null ? null : new Texture[]{texture};
            if (figureLayout != null && effect3D != null && iArr != null) {
                this.render.drawCmd(textureArr, i, i2, figureLayout, effect3D, iArr);
                return;
            }
            throw null;
        }
    }

    public final void dispose() {
    }
}
