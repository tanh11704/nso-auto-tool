package javax.microedition.lcdui;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLUtils;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.arthenica.mobileffmpeg.Config;
import defpackage.C0094at;
import defpackage.C0509mf;
import defpackage.C0840vn;
import defpackage.C0916xr;
import defpackage.Cl;
import defpackage.D0;
import defpackage.Da;
import defpackage.InterfaceC0224eg;
import defpackage.N2;
import defpackage.Ps;
import defpackage.R2;
import defpackage.RunnableC0459l1;
import defpackage.Sr;
import defpackage.Ss;
import defpackage.Ts;
import defpackage.Us;
import defpackage.V4;
import defpackage.Wr;
import defpackage.Xs;
import defpackage.Yt;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.TimeUnit;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.lcdui.commands.AbstractSoftKeysBar;
import javax.microedition.lcdui.event.CanvasEvent;
import javax.microedition.lcdui.event.Event;
import javax.microedition.lcdui.event.EventFilter;
import javax.microedition.lcdui.graphics.CanvasView;
import javax.microedition.lcdui.graphics.CanvasWrapper;
import javax.microedition.lcdui.graphics.GlesView;
import javax.microedition.lcdui.graphics.ShaderProgram;
import javax.microedition.lcdui.keyboard.KeyMapper;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.lcdui.overlay.FpsCounter;
import javax.microedition.lcdui.overlay.Layer;
import javax.microedition.lcdui.overlay.Overlay;
import javax.microedition.lcdui.overlay.OverlayView;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;
import javax.microedition.shell.SlotThrottle;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Canvas extends Displayable {
    public static final int DOWN = 6;
    public static final int FIRE = 8;
    private static final float FULLSCREEN_HEIGHT_RATIO = 0.85f;
    public static final int GAME_A = 9;
    public static final int GAME_B = 10;
    public static final int GAME_C = 11;
    public static final int GAME_D = 12;
    public static final int KEY_CLEAR = -8;
    public static final int KEY_DOWN = -2;
    public static final int KEY_END = -11;
    public static final int KEY_FIRE = -5;
    public static final int KEY_LEFT = -3;
    public static final int KEY_NUM0 = 48;
    public static final int KEY_NUM1 = 49;
    public static final int KEY_NUM2 = 50;
    public static final int KEY_NUM3 = 51;
    public static final int KEY_NUM4 = 52;
    public static final int KEY_NUM5 = 53;
    public static final int KEY_NUM6 = 54;
    public static final int KEY_NUM7 = 55;
    public static final int KEY_NUM8 = 56;
    public static final int KEY_NUM9 = 57;
    public static final int KEY_POUND = 35;
    public static final int KEY_RIGHT = -4;
    public static final int KEY_SEND = -10;
    public static final int KEY_SOFT_LEFT = -6;
    public static final int KEY_SOFT_RIGHT = -7;
    public static final int KEY_STAR = 42;
    public static final int KEY_UP = -1;
    public static final int LEFT = 2;
    public static final int RIGHT = 5;
    private static final String TAG = "javax.microedition.lcdui.Canvas";
    public static final int UP = 1;
    private static int backgroundColor;
    private static boolean filter;
    private static boolean forceFullscreen;
    private static int fpsLimit;
    private static int graphicsMode;
    private static boolean parallelRedraw;
    private static int scaleRatio;
    private static int scaleType;
    private static int screenGravity;
    private static boolean screenshotRawMode;
    private static ru.playsoftware.j2meloader.config.c shaderFilter;
    private static boolean showFps;
    private static int tabBarHeight;
    private static boolean touchInput;
    private int acceptedFrames;
    private final Object bufferLock;
    private final CanvasWrapper canvasWrapper;
    private int displayHeight;
    private int displayWidth;
    private boolean droppedFlush;
    private boolean droppedFrame;
    private int droppedFrames;
    private FpsCounter fpsCounter;
    private boolean fullscreen;
    protected int height;
    private SurfaceView innerView;
    private long lastFrameTimeNs;
    private int[][] lastPointerPos;
    private LinearLayout layout;
    protected int maxHeight;
    private Image offscreen;
    private Image offscreenCopy;
    private int onHeight;
    private int onWidth;
    private int onX;
    private int onY;
    private Overlay overlay;
    private final PaintEvent paintEvent;
    private final boolean[] pointerDown;
    private GLRenderer renderer;
    private boolean sharedOverlayFocused;
    private boolean sizeChangedCalled;
    private boolean skipLeftSoft;
    private boolean skipRightSoft;
    private final SoftBar softBar;
    private long statsTimeNs;
    private Surface surface;
    private final Object surfaceLock;
    private final Runnable trailingFrame;
    private volatile boolean trailingScheduled;
    private Handler uiHandler;
    private final RectF virtualScreen;
    private boolean visible;
    protected int width;

    public class GLRenderer implements GLSurfaceView.Renderer {
        private final int[] bgTextureId;
        private boolean isStarted;
        private GLSurfaceView mView;
        private ShaderProgram program;
        private final FloatBuffer vbo;

        private GLRenderer() {
            this.vbo = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.bgTextureId = new int[1];
        }

        private void initTex() {
            GLES20.glGenTextures(1, this.bgTextureId, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.bgTextureId[0]);
            GLES20.glTexParameteri(3553, 10241, Canvas.filter ? 9729 : 9728);
            GLES20.glTexParameteri(3553, 10240, Canvas.filter ? 9729 : 9728);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glUniform1i(this.program.uTextureUnit, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$takeScreenShot$1(ByteBuffer byteBuffer, Ts ts) {
            try {
                GLES20.glReadPixels((Canvas.this.displayWidth - Canvas.this.onWidth) - Canvas.this.onX, (Canvas.this.displayHeight - Canvas.this.onHeight) - Canvas.this.onY, Canvas.this.onWidth, Canvas.this.onHeight, 6408, 5121, byteBuffer);
                ((Ss.a) ts).a(byteBuffer);
            } catch (Throwable th) {
                if (((Ss.a) ts).b(th)) {
                    return;
                }
                C0916xr.b(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$takeScreenShot$2(final Ts ts) {
            final ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(Canvas.this.onHeight * Canvas.this.onWidth * 4).order(ByteOrder.nativeOrder());
            this.mView.requestRender();
            this.mView.queueEvent(new Runnable() { // from class: javax.microedition.lcdui.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.b.lambda$takeScreenShot$1(byteBufferOrder, ts);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Bitmap lambda$takeScreenShot$3(ByteBuffer byteBuffer) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Canvas.this.onWidth, Canvas.this.onHeight, Bitmap.Config.ARGB_8888);
            byteBuffer.rewind();
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
            Matrix matrix = new Matrix();
            matrix.setScale(1.0f, -1.0f);
            return Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, Canvas.this.onWidth, Canvas.this.onHeight, matrix, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updateSize$0() {
            Bitmap bitmap = Canvas.this.offscreenCopy.getBitmap();
            synchronized (this.vbo) {
                this.program.loadVbo(this.vbo, bitmap.getWidth(), bitmap.getHeight());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Ps<Bitmap> takeScreenShot() {
            Ss ss = new Ss(new Xs() { // from class: javax.microedition.lcdui.a
                @Override // defpackage.Xs
                public final void g(Ss.a aVar) {
                    this.b.lambda$takeScreenShot$2(aVar);
                }
            });
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Sr sr = Wr.b;
            C0840vn.b("unit is null", timeUnit);
            C0840vn.b("scheduler is null", sr);
            return new Us(new C0094at(ss, timeUnit, sr).d(sr).a(sr), new InterfaceC0224eg() { // from class: javax.microedition.lcdui.b
                @Override // defpackage.InterfaceC0224eg, defpackage.InterfaceC0654qg
                /* JADX INFO: renamed from: apply */
                public final Object mo0apply(Object obj) {
                    return this.b.lambda$takeScreenShot$3((ByteBuffer) obj);
                }
            });
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            GLES20.glClear(16384);
            synchronized (Canvas.this.bufferLock) {
                GLUtils.texImage2D(3553, 0, Canvas.this.offscreenCopy.getBitmap(), 0);
            }
            GLES20.glDrawArrays(5, 0, 4);
            if (Canvas.this.fpsCounter != null) {
                Canvas.this.fpsCounter.increment();
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            GLES20.glUniform2f(this.program.uPixelDelta, 1.0f / i, 1.0f / i2);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            this.program = new ShaderProgram(Canvas.shaderFilter);
            int i = Canvas.backgroundColor;
            GLES20.glClearColor(((i >> 16) & Config.RETURN_CODE_CANCEL) / 255.0f, ((i >> 8) & Config.RETURN_CODE_CANCEL) / 255.0f, (i & Config.RETURN_CODE_CANCEL) / 255.0f, 1.0f);
            GLES20.glDisable(3042);
            GLES20.glDisable(2929);
            GLES20.glDepthMask(false);
            initTex();
            Bitmap bitmap = Canvas.this.offscreenCopy.getBitmap();
            this.program.loadVbo(this.vbo, bitmap.getWidth(), bitmap.getHeight());
            if (Canvas.shaderFilter != null && Canvas.shaderFilter.j != null) {
                GLES20.glUniform4fv(this.program.uSetting, 1, Canvas.shaderFilter.j, 0);
            }
            this.isStarted = true;
        }

        public void requestRender() {
            this.mView.requestRender();
        }

        public void setView(GLSurfaceView gLSurfaceView) {
            this.mView = gLSurfaceView;
        }

        public void start() {
            this.mView.onResume();
        }

        public void stop() {
            this.isStarted = false;
            this.mView.onPause();
        }

        public void updateSize(float f, float f2, float f3, float f4, float f5, float f6) {
            synchronized (this.vbo) {
                FloatBuffer floatBuffer = this.vbo;
                floatBuffer.rewind();
                floatBuffer.put(f).put(f2).put(0.0f).put(0.0f);
                floatBuffer.put(f).put(f4).put(0.0f).put(f5);
                floatBuffer.put(f3).put(f2).put(f6).put(0.0f);
                floatBuffer.put(f3).put(f4).put(f6).put(f5);
            }
            if (this.isStarted) {
                this.mView.queueEvent(new Runnable() { // from class: javax.microedition.lcdui.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.lambda$updateSize$0();
                    }
                });
            }
        }
    }

    public class SoftBar extends AbstractSoftKeysBar implements Layer {
        private final int bgColor;
        private final RectF bounds;
        private String leftLabel;
        private final OverlayView overlayView;
        private final float padding;
        private String rightLabel;
        private final int textColor;
        private float textScale;

        /* JADX INFO: Access modifiers changed from: private */
        public boolean fireLeftSoft() {
            int size = this.commands.size();
            if (size == 0) {
                return false;
            }
            if (Canvas.this.fullscreen) {
                if (Canvas.this.listener == null) {
                    return false;
                }
                showPopup();
                return true;
            }
            if (size > 2) {
                showPopup();
                return true;
            }
            Canvas canvas = Canvas.this;
            if (canvas.listener != null) {
                canvas.fireCommandAction(this.commands.get(size > 1 ? 1 : 0));
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean fireRightSoft() {
            int size = this.commands.size();
            if (size == 0) {
                return false;
            }
            if (!Canvas.this.fullscreen) {
                Canvas canvas = Canvas.this;
                if (canvas.listener != null) {
                    canvas.fireCommandAction(this.commands.get(0));
                }
                return true;
            }
            if (size == 1 || Canvas.this.listener == null) {
                return false;
            }
            showPopup();
            return true;
        }

        private void showPopup() {
            PopupWindow popupWindowPrepareMenu = prepareMenu(!Canvas.this.fullscreen ? 1 : 0);
            popupWindowPrepareMenu.setWidth(Math.min(Canvas.this.displayWidth, Canvas.this.displayHeight) / 2);
            popupWindowPrepareMenu.setHeight(-2);
            popupWindowPrepareMenu.showAtLocation(this.overlayView, 85, (int) (Canvas.this.displayWidth - this.bounds.right), (int) (Canvas.this.displayHeight - this.bounds.top));
        }

        @Override // javax.microedition.lcdui.commands.AbstractSoftKeysBar
        public void onCommandsChanged() {
            int size;
            super.onCommandsChanged();
            if (!Canvas.this.fullscreen && (size = this.commands.size()) != 0) {
                if (size == 1) {
                    this.leftLabel = this.commands.get(0).getAndroidLabel();
                    this.rightLabel = null;
                } else if (size != 2) {
                    this.leftLabel = this.overlayView.getResources().getString(2131820719);
                    this.rightLabel = this.commands.get(0).getAndroidLabel();
                } else {
                    this.leftLabel = this.commands.get(1).getAndroidLabel();
                    this.rightLabel = this.commands.get(0).getAndroidLabel();
                }
            }
            this.overlayView.postInvalidate();
        }

        @Override // javax.microedition.lcdui.overlay.Layer
        public void paint(CanvasWrapper canvasWrapper) {
            if (this.bounds.isEmpty() || this.commands.size() == 0) {
                return;
            }
            canvasWrapper.setFillColor(this.bgColor);
            canvasWrapper.fillRect(this.bounds);
            if (this.leftLabel == null) {
                return;
            }
            canvasWrapper.setTextAlign(Paint.Align.LEFT);
            canvasWrapper.setTextScale(this.textScale);
            canvasWrapper.setTextColor(this.textColor);
            float fCenterY = this.bounds.centerY();
            canvasWrapper.drawString(this.leftLabel, (this.padding * this.textScale) + this.bounds.left, fCenterY);
            if (this.rightLabel != null) {
                canvasWrapper.setTextAlign(Paint.Align.RIGHT);
                canvasWrapper.drawString(this.rightLabel, this.bounds.right - (this.padding * this.textScale), fCenterY);
            }
            canvasWrapper.setTextAlign(Paint.Align.CENTER);
            canvasWrapper.setTextScale(1.0f);
        }

        public void resize() {
            float f;
            float phoneKeyboardHeight;
            float f2;
            VirtualKeyboard ownerKeyboard = Canvas.this.getOwnerKeyboard();
            if (ownerKeyboard == null || !ownerKeyboard.isPhone()) {
                float f3 = Canvas.this.onWidth;
                float fMin = Math.min(Canvas.this.displayWidth, Canvas.this.displayHeight);
                if (f3 <= fMin) {
                    this.textScale = f3 / fMin;
                    Canvas.this.canvasWrapper.setTextScale(this.textScale);
                    fMin = f3;
                    f = Canvas.this.onX;
                } else {
                    float f4 = fMin / 2.0f;
                    f = ((Canvas.this.onWidth + Canvas.this.onX) / 2.0f) - f4;
                    if (f + fMin > Canvas.this.displayWidth) {
                        f = (Canvas.this.displayWidth / 2.0f) - f4;
                    }
                }
                float f5 = Canvas.this.onHeight + Canvas.this.onY;
                float f6 = fMin + f;
                if (f5 > Canvas.this.displayHeight) {
                    f5 = Canvas.this.displayHeight;
                }
                phoneKeyboardHeight = f5;
                f2 = f6;
            } else {
                phoneKeyboardHeight = (Canvas.this.displayHeight - ownerKeyboard.getPhoneKeyboardHeight(Canvas.this.displayWidth, Canvas.this.displayHeight)) - 1.0f;
                if (Canvas.this.onWidth < Canvas.this.displayWidth / 2.0f || Canvas.this.onWidth > Canvas.this.displayWidth) {
                    this.textScale = 1.0f;
                    f2 = Canvas.this.displayWidth;
                    f = 0.0f;
                } else {
                    this.textScale = Canvas.this.onWidth / Canvas.this.displayWidth;
                    Canvas.this.canvasWrapper.setTextScale(this.textScale);
                    f = Canvas.this.onX;
                    f2 = Canvas.this.onWidth + Canvas.this.onX;
                    float f7 = Canvas.this.onHeight + Canvas.this.onY;
                    if (f7 <= phoneKeyboardHeight) {
                        phoneKeyboardHeight = f7;
                    }
                }
            }
            this.bounds.set(f, Canvas.this.fullscreen ? phoneKeyboardHeight : phoneKeyboardHeight - Canvas.this.canvasWrapper.getTextHeight(), f2, phoneKeyboardHeight);
            Canvas.this.canvasWrapper.setTextScale(1.0f);
        }

        private SoftBar() {
            super(Canvas.this, false);
            this.bounds = new RectF();
            this.textScale = 1.0f;
            MicroActivity activity = ContextHolder.getActivity();
            this.overlayView = activity.binding.c;
            this.padding = TypedValue.applyDimension(1, 5.0f, activity.getResources().getDisplayMetrics());
            this.textColor = Da.b(activity, 2131099673);
            this.bgColor = Da.b(activity, 2131099678);
            notifyChanged();
        }
    }

    public class ViewCallbacks implements View.OnTouchListener, SurfaceHolder.Callback, View.OnKeyListener {
        private final View mView;
        OverlayView overlayView = ContextHolder.getActivity().binding.c;

        public ViewCallbacks(View view) {
            this.mView = view;
        }

        private void releaseHeldPointer(int i) {
            if (i < 0 || i >= Canvas.this.pointerDown.length || !Canvas.this.pointerDown[i]) {
                return;
            }
            Canvas.this.pointerDown[i] = false;
            Canvas canvas = Canvas.this;
            canvas.postEvent(CanvasEvent.getInstance(canvas, 5, i, canvas.lastPointerPos[i][0], Canvas.this.lastPointerPos[i][1]));
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (!Canvas.this.ownsSharedInput()) {
                return true;
            }
            int action = keyEvent.getAction();
            if (action == 0) {
                return onKeyDown(i, keyEvent);
            }
            if (action == 1) {
                return onKeyUp(i, keyEvent);
            }
            if (action != 2) {
                return false;
            }
            if (i != 0) {
                return onKeyDown(i, keyEvent);
            }
            String characters = keyEvent.getCharacters();
            for (int i2 = 0; i2 < characters.length(); i2++) {
                int iCodePointAt = characters.codePointAt(i2);
                Canvas.this.postKeyPressed(iCodePointAt);
                Canvas.this.postKeyReleased(iCodePointAt);
            }
            return true;
        }

        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            int iConvertAndroidKeyCode = KeyMapper.convertAndroidKeyCode(i, keyEvent);
            if (iConvertAndroidKeyCode == 0) {
                return false;
            }
            if (keyEvent.getRepeatCount() == 0) {
                if (Canvas.this.overlay != null && Canvas.this.overlay.keyPressed(iConvertAndroidKeyCode)) {
                    return true;
                }
                Canvas.this.postKeyPressed(iConvertAndroidKeyCode);
                return true;
            }
            if (Canvas.this.overlay != null && Canvas.this.overlay.keyRepeated(iConvertAndroidKeyCode)) {
                return true;
            }
            Canvas.this.postKeyRepeated(iConvertAndroidKeyCode);
            return true;
        }

        public boolean onKeyUp(int i, KeyEvent keyEvent) {
            int iConvertAndroidKeyCode = KeyMapper.convertAndroidKeyCode(i, keyEvent);
            if (iConvertAndroidKeyCode == 0) {
                return false;
            }
            if (Canvas.this.overlay != null && Canvas.this.overlay.keyReleased(iConvertAndroidKeyCode)) {
                return true;
            }
            Canvas.this.postKeyReleased(iConvertAndroidKeyCode);
            return true;
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        int pointerCount = motionEvent.getPointerCount();
                        int historySize = motionEvent.getHistorySize();
                        for (int i = 0; i < historySize; i++) {
                            for (int i2 = 0; i2 < pointerCount; i2++) {
                                int pointerId = motionEvent.getPointerId(i2);
                                float historicalX = motionEvent.getHistoricalX(i2, i);
                                float historicalY = motionEvent.getHistoricalY(i2, i);
                                if (Canvas.this.overlay != null) {
                                    Canvas.this.overlay.pointerDragged(pointerId, historicalX, historicalY);
                                }
                                if (Canvas.touchInput && Canvas.this.virtualScreen.contains(historicalX, historicalY)) {
                                    int iRound = Math.round(Canvas.this.convertPointerX(historicalX));
                                    int iRound2 = Math.round(Canvas.this.convertPointerY(historicalY));
                                    if (pointerId < 20) {
                                        int i3 = Canvas.this.lastPointerPos[pointerId][0];
                                        int i4 = Canvas.this.lastPointerPos[pointerId][1];
                                        if (i3 != iRound || i4 != iRound2) {
                                            Canvas.this.lastPointerPos[pointerId][0] = iRound;
                                            Canvas.this.lastPointerPos[pointerId][1] = iRound2;
                                            Canvas canvas = Canvas.this;
                                            canvas.postEvent(CanvasEvent.getInstance(canvas, 4, pointerId, iRound, iRound2));
                                        }
                                    } else {
                                        Canvas canvas2 = Canvas.this;
                                        canvas2.postEvent(CanvasEvent.getInstance(canvas2, 4, pointerId, iRound, iRound2));
                                    }
                                }
                            }
                        }
                        for (int i5 = 0; i5 < pointerCount; i5++) {
                            int pointerId2 = motionEvent.getPointerId(i5);
                            float x = motionEvent.getX(i5);
                            float y = motionEvent.getY(i5);
                            if (Canvas.this.overlay != null) {
                                Canvas.this.overlay.pointerDragged(pointerId2, x, y);
                            }
                            if (Canvas.touchInput && Canvas.this.virtualScreen.contains(x, y)) {
                                int iRound3 = Math.round(Canvas.this.convertPointerX(x));
                                int iRound4 = Math.round(Canvas.this.convertPointerY(y));
                                if (pointerId2 < 20) {
                                    int i6 = Canvas.this.lastPointerPos[pointerId2][0];
                                    int i7 = Canvas.this.lastPointerPos[pointerId2][1];
                                    if (i6 != iRound3 || i7 != iRound4) {
                                        Canvas.this.lastPointerPos[pointerId2][0] = iRound3;
                                        Canvas.this.lastPointerPos[pointerId2][1] = iRound4;
                                        Canvas canvas3 = Canvas.this;
                                        canvas3.postEvent(CanvasEvent.getInstance(canvas3, 4, pointerId2, iRound3, iRound4));
                                    }
                                } else {
                                    Canvas canvas4 = Canvas.this;
                                    canvas4.postEvent(CanvasEvent.getInstance(canvas4, 4, pointerId2, iRound3, iRound4));
                                }
                            }
                        }
                    } else if (actionMasked == 3) {
                        if (Canvas.this.overlay != null) {
                            Canvas.this.overlay.cancel();
                        }
                        for (int i8 = 0; i8 < Canvas.this.pointerDown.length; i8++) {
                            releaseHeldPointer(i8);
                        }
                    } else if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            return false;
                        }
                    }
                    return true;
                }
                if (Canvas.this.overlay != null) {
                    Canvas.this.overlay.hide();
                }
                int actionIndex = motionEvent.getActionIndex();
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                if (Canvas.this.overlay != null) {
                    Canvas.this.overlay.pointerReleased(pointerId3, x2, y2);
                }
                if (Canvas.touchInput && Canvas.this.virtualScreen.contains(x2, y2)) {
                    int iRound5 = Math.round(Canvas.this.convertPointerX(x2));
                    int iRound6 = Math.round(Canvas.this.convertPointerY(y2));
                    Canvas.this.lastPointerPos[pointerId3][0] = iRound5;
                    Canvas.this.lastPointerPos[pointerId3][1] = iRound6;
                    Canvas canvas5 = Canvas.this;
                    canvas5.postEvent(CanvasEvent.getInstance(canvas5, 5, pointerId3, iRound5, iRound6));
                    if (pointerId3 < 20) {
                        Canvas.this.pointerDown[pointerId3] = false;
                    }
                } else {
                    releaseHeldPointer(pointerId3);
                }
                return true;
            }
            if (Canvas.this.overlay != null) {
                Canvas.this.overlay.show();
            }
            int actionIndex2 = motionEvent.getActionIndex();
            int pointerId4 = motionEvent.getPointerId(actionIndex2);
            float x3 = motionEvent.getX(actionIndex2);
            float y3 = motionEvent.getY(actionIndex2);
            if (Canvas.this.overlay != null) {
                Canvas.this.overlay.pointerPressed(pointerId4, x3, y3);
            }
            if (Canvas.touchInput && Canvas.this.virtualScreen.contains(x3, y3)) {
                int iRound7 = Math.round(Canvas.this.convertPointerX(x3));
                int iRound8 = Math.round(Canvas.this.convertPointerY(y3));
                if (pointerId4 < 20) {
                    Canvas.this.lastPointerPos[pointerId4][0] = iRound7;
                    Canvas.this.lastPointerPos[pointerId4][1] = iRound8;
                    Canvas.this.pointerDown[pointerId4] = true;
                }
                Canvas canvas6 = Canvas.this;
                canvas6.postEvent(CanvasEvent.getInstance(canvas6, 3, pointerId4, iRound7, iRound8));
            }
            return true;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            Canvas.this.applyDisplaySize(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (Canvas.this.renderer != null) {
                Canvas.this.renderer.start();
            }
            Canvas.this.surface = surfaceHolder.getSurface();
            Canvas canvas = Canvas.this;
            canvas.postEvent(CanvasEvent.getInstance(canvas, 6));
            Canvas.this.repaintInternal();
            boolean z = !SlotRegistry.isMultiSlot() || Canvas.this.sharedOverlayFocused;
            if (Canvas.showFps && z) {
                Canvas.this.fpsCounter = new FpsCounter(this.overlayView);
                this.overlayView.addLayer(Canvas.this.fpsCounter);
            }
            if (z) {
                this.overlayView.addLayer(Canvas.this.softBar, 0);
            }
            this.overlayView.setVisibility(true);
            Canvas canvas2 = Canvas.this;
            canvas2.overlay = canvas2.getOwnerKeyboard();
            if (Canvas.this.overlay != null) {
                if (Canvas.this.ownsSharedInput()) {
                    Canvas.this.overlay.setTarget(Canvas.this);
                } else {
                    Canvas.this.overlay.setTarget(null);
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (Canvas.this.renderer != null) {
                Canvas.this.renderer.stop();
            }
            synchronized (Canvas.this.surfaceLock) {
                Canvas.this.surface = null;
            }
            Canvas canvas = Canvas.this;
            canvas.postEvent(CanvasEvent.getInstance(canvas, 7));
            if (Canvas.this.fpsCounter != null) {
                Canvas.this.fpsCounter.stop();
                this.overlayView.removeLayer(Canvas.this.fpsCounter);
                Canvas.this.fpsCounter = null;
            }
            this.overlayView.removeLayer(Canvas.this.softBar);
            Canvas.this.softBar.closeMenu();
            Display ownerDisplay = Canvas.this.getOwnerDisplay();
            if (ownerDisplay == null || ownerDisplay.getSlotId() == SlotRegistry.getFocusedSlot()) {
                this.overlayView.setVisibility(false);
            }
            if (Canvas.this.overlay != null) {
                if (Canvas.this.overlay instanceof VirtualKeyboard) {
                    ((VirtualKeyboard) Canvas.this.overlay).clearTarget(Canvas.this);
                } else {
                    Canvas.this.overlay.cancel();
                    Canvas.this.overlay.setTarget(null);
                }
                Canvas.this.overlay = null;
            }
        }
    }

    public Canvas() {
        this(forceFullscreen);
    }

    private boolean allowFrame(boolean z) {
        int iBackgroundCap = backgroundCap();
        if (iBackgroundCap <= 0) {
            if (z) {
                limitFps();
            }
            return true;
        }
        long jNanoTime = (1000000000 / ((long) iBackgroundCap)) - (System.nanoTime() - this.lastFrameTimeNs);
        if (jNanoTime > 0) {
            this.droppedFrames++;
            scheduleTrailing(jNanoTime);
            return false;
        }
        this.lastFrameTimeNs = System.nanoTime();
        this.acceptedFrames++;
        logThrottleStats();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyDisplaySize(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (this.displayWidth > this.displayHeight) {
            if (i < i2) {
                this.softBar.closeMenu();
            }
        } else if (i > i2) {
            this.softBar.closeMenu();
        }
        this.displayWidth = i;
        this.displayHeight = i2;
        if (checkSizeChanged() || !this.sizeChangedCalled) {
            postEvent(CanvasEvent.getInstance(this, 8, this.width, this.height));
            repaintInternal();
            this.sizeChangedCalled = true;
        }
    }

    private int backgroundCap() {
        Display ownerDisplay = getOwnerDisplay();
        if (ownerDisplay != null) {
            return SlotThrottle.capFor(ownerDisplay.getSlotId());
        }
        return 0;
    }

    private boolean checkSizeChanged() {
        int i = this.width;
        int i2 = this.height;
        updateSize();
        return (this.width == i && this.height == i2) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float convertPointerX(float f) {
        return ((f - this.onX) * this.width) / this.onWidth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float convertPointerY(float f) {
        return ((f - this.onY) * this.height) / this.onHeight;
    }

    private int effectiveFpsLimit() {
        SlotSession slotSession;
        Display ownerDisplay = getOwnerDisplay();
        return (ownerDisplay == null || (slotSession = SlotRegistry.get(ownerDisplay.getSlotId())) == null || slotSession.getFpsLimit() < 0) ? fpsLimit : slotSession.getFpsLimit();
    }

    public static int getLimitFps() {
        SlotSession slotSessionFocused = SlotRegistry.focused();
        int fpsLimit2 = (slotSessionFocused == null || slotSessionFocused.getFpsLimit() < 0) ? fpsLimit : slotSessionFocused.getFpsLimit();
        if (fpsLimit2 >= 1000) {
            return 0;
        }
        return fpsLimit2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VirtualKeyboard getOwnerKeyboard() {
        SlotSession slotSession;
        Display ownerDisplay = getOwnerDisplay();
        return (ownerDisplay == null || (slotSession = SlotRegistry.get(ownerDisplay.getSlotId())) == null) ? ContextHolder.getVk() : slotSession.getVk();
    }

    public static int getTabBarHeight() {
        return tabBarHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getScreenShot$1(Ts ts) {
        Bitmap bitmapCreateBitmap;
        if (screenshotRawMode) {
            synchronized (this.bufferLock) {
                bitmapCreateBitmap = Bitmap.createBitmap(this.offscreenCopy.getBitmap(), 0, 0, this.offscreenCopy.getWidth(), this.offscreenCopy.getHeight());
            }
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(this.onWidth, this.onHeight, Bitmap.Config.ARGB_8888);
            this.canvasWrapper.bind(new android.graphics.Canvas(bitmapCreateBitmap));
            synchronized (this.bufferLock) {
                this.canvasWrapper.drawImage(this.offscreenCopy, new RectF(0.0f, 0.0f, this.onWidth, this.onHeight));
            }
        }
        ((Ss.a) ts).a(bitmapCreateBitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$0(Message message) {
        return repaintScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestSharedInputFocus$3(SurfaceView surfaceView) {
        if (ownsSharedInput()) {
            surfaceView.requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$wakeDisplayable$2(SurfaceView surfaceView) {
        if (surfaceView != this.innerView) {
            return;
        }
        applyDisplaySize(surfaceView.getWidth(), surfaceView.getHeight());
        surfaceView.invalidate();
    }

    private void limitFps() {
        int iEffectiveFpsLimit = effectiveFpsLimit();
        if (iEffectiveFpsLimit <= 0) {
            return;
        }
        try {
            long jNanoTime = (1000000000 / ((long) iEffectiveFpsLimit)) - (System.nanoTime() - this.lastFrameTimeNs);
            if (jNanoTime > 0) {
                Thread.sleep(jNanoTime / 1000000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.lastFrameTimeNs = System.nanoTime();
    }

    private void logThrottleStats() {
        if (this.lastFrameTimeNs - this.statsTimeNs < 5000000000L) {
            return;
        }
        Display ownerDisplay = getOwnerDisplay();
        if (ownerDisplay != null) {
            ownerDisplay.getSlotId();
        }
        this.acceptedFrames = 0;
        this.droppedFrames = 0;
        this.statsTimeNs = this.lastFrameTimeNs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ownsSharedInput() {
        if (!SlotRegistry.isMultiSlot()) {
            return true;
        }
        Display ownerDisplay = getOwnerDisplay();
        return ownerDisplay != null && ownerDisplay.getSlotId() == SlotRegistry.getFocusedSlot();
    }

    private void postAccumulatedFrame() {
        boolean z;
        synchronized (this.paintEvent) {
            z = false;
            try {
                this.droppedFrame = false;
                if (!this.paintEvent.isPending && this.paintEvent.clipRight > this.paintEvent.clipLeft && this.paintEvent.clipBottom > this.paintEvent.clipTop) {
                    z = true;
                }
                if (z) {
                    this.paintEvent.isPending = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            postEvent(this.paintEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void repaintInternal() {
        synchronized (this.paintEvent) {
            this.paintEvent.invalidateClip(this, 0, 0, this.width, this.height);
        }
        postEvent(this.paintEvent);
    }

    @SuppressLint({"NewApi"})
    private boolean repaintScreen() {
        Surface surface = this.surface;
        if (surface != null && surface.isValid()) {
            try {
                synchronized (this.surfaceLock) {
                    try {
                        android.graphics.Canvas canvasLockHardwareCanvas = graphicsMode == 3 ? surface.lockHardwareCanvas() : surface.lockCanvas(null);
                        if (canvasLockHardwareCanvas == null) {
                            return true;
                        }
                        CanvasWrapper canvasWrapper = this.canvasWrapper;
                        canvasWrapper.bind(canvasLockHardwareCanvas);
                        canvasWrapper.clear(backgroundColor);
                        synchronized (this.bufferLock) {
                            canvasWrapper.drawImage(this.offscreenCopy, this.virtualScreen);
                        }
                        surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                        FpsCounter fpsCounter = this.fpsCounter;
                        if (fpsCounter != null) {
                            fpsCounter.increment();
                        }
                        if (parallelRedraw) {
                            this.uiHandler.removeMessages(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                Log.w(TAG, "repaintScreen: " + e);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestFlushToScreen() {
        if (!C0509mf.a || C0509mf.b) {
            int i = graphicsMode;
            if (i == 1) {
                if (this.innerView != null) {
                    this.renderer.requestRender();
                }
            } else {
                if (i == 2) {
                    SurfaceView surfaceView = this.innerView;
                    if (surfaceView != null) {
                        surfaceView.postInvalidate();
                        return;
                    }
                    return;
                }
                if (!parallelRedraw) {
                    repaintScreen();
                } else {
                    if (this.uiHandler.hasMessages(0)) {
                        return;
                    }
                    this.uiHandler.sendEmptyMessage(0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runTrailingFrame() {
        boolean z;
        this.trailingScheduled = false;
        synchronized (this.paintEvent) {
            z = this.droppedFrame;
        }
        boolean z2 = this.droppedFlush;
        if (z || z2) {
            this.lastFrameTimeNs = System.nanoTime();
            if (z) {
                this.acceptedFrames++;
                logThrottleStats();
                postAccumulatedFrame();
            }
            if (z2) {
                this.droppedFlush = false;
                requestFlushToScreen();
            }
        }
    }

    private void scheduleTrailing(long j) {
        if (this.trailingScheduled) {
            return;
        }
        this.trailingScheduled = true;
        ViewHandler.postDelayed(this.trailingFrame, (j / 1000000) + 1);
    }

    public static void setBackgroundColor(int i) {
        backgroundColor = i | (-16777216);
    }

    public static void setFilterBitmap(boolean z) {
        filter = z;
    }

    public static void setForceFullscreen(boolean z) {
        forceFullscreen = z;
    }

    public static void setGraphicsMode(int i, boolean z) {
        graphicsMode = i;
        parallelRedraw = (i == 0 || i == 3) && z;
    }

    public static void setHasTouchInput(boolean z) {
        touchInput = z;
    }

    public static void setLimitFps(int i) {
        int i2;
        if (i == 0 && ((i2 = graphicsMode) == 1 || i2 == 2)) {
            i = 1000;
        }
        SlotSession slotSessionBound = SlotRegistry.bound();
        if (slotSessionBound == null) {
            slotSessionBound = SlotRegistry.focused();
        }
        if (slotSessionBound != null) {
            slotSessionBound.setFpsLimit(i);
        } else {
            fpsLimit = i;
        }
    }

    public static void setScale(int i, int i2, int i3) {
        screenGravity = i;
        scaleType = i2;
        scaleRatio = i3;
    }

    public static void setScreenshotRawMode(boolean z) {
        screenshotRawMode = z;
    }

    public static void setShaderFilter(ru.playsoftware.j2meloader.config.c cVar) {
        shaderFilter = cVar;
    }

    public static void setShowFps(boolean z) {
        showFps = z;
    }

    public static void setTabBarHeight(int i) {
        tabBarHeight = Math.max(0, i);
    }

    @Override // javax.microedition.lcdui.Displayable
    public void clearDisplayableView() {
        super.clearDisplayableView();
        this.layout = null;
        this.innerView = null;
    }

    public void doHideNotify() {
        hideNotify();
        this.visible = false;
    }

    public void doKeyPressed(int i) {
        keyPressed(i);
    }

    public void doKeyReleased(int i) {
        keyReleased(i);
    }

    public void doKeyRepeated(int i) {
        keyRepeated(i);
    }

    public void doShowNotify() {
        this.visible = true;
        showNotify();
    }

    public void flushBuffer(Image image, int i, int i2, int i3, int i4) {
        if (i3 <= 0 || i4 <= 0 || i + i3 < 0 || i2 + i4 < 0 || i >= this.width || i2 >= this.height) {
            return;
        }
        synchronized (this.bufferLock) {
            this.offscreenCopy.getSingleGraphics().flush(image, i, i2, i3, i4);
        }
        if (allowFrame(true)) {
            requestFlushToScreen();
        } else {
            this.droppedFlush = true;
        }
    }

    public void forceFlushToScreen() {
        boolean z = C0509mf.b;
        C0509mf.b = true;
        try {
            requestFlushToScreen();
        } finally {
            C0509mf.b = z;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    @SuppressLint({"ClickableViewAccessibility"})
    public View getDisplayableView() {
        if (this.layout == null) {
            this.layout = (LinearLayout) super.getDisplayableView();
            MicroActivity activity = ContextHolder.getActivity();
            if (graphicsMode == 1) {
                GlesView glesView = new GlesView(activity);
                glesView.setRenderer(this.renderer);
                glesView.setRenderMode(0);
                this.renderer.setView(glesView);
                this.innerView = glesView;
            } else {
                CanvasView canvasView = new CanvasView(this, activity);
                if (graphicsMode == 2) {
                    canvasView.setWillNotDraw(false);
                }
                canvasView.getHolder().setFormat(1);
                this.innerView = canvasView;
            }
            ViewCallbacks viewCallbacks = new ViewCallbacks(this.innerView);
            this.innerView.getHolder().addCallback(viewCallbacks);
            this.innerView.setOnTouchListener(viewCallbacks);
            this.innerView.setOnKeyListener(viewCallbacks);
            this.innerView.setFocusableInTouchMode(true);
            this.layout.addView(this.innerView, new LinearLayout.LayoutParams(-1, -1));
            if (ownsSharedInput()) {
                this.innerView.requestFocus();
            }
        }
        return this.layout;
    }

    public int getGameAction(int i) {
        return KeyMapper.getGameAction(i);
    }

    @Override // javax.microedition.lcdui.Displayable
    public int getHeight() {
        return this.height;
    }

    public int getKeyCode(int i) {
        int keyCode = KeyMapper.getKeyCode(i);
        if (keyCode != Integer.MAX_VALUE) {
            return keyCode;
        }
        throw new IllegalArgumentException(Yt.c(i, "unknown game action "));
    }

    public String getKeyName(int i) {
        String keyName = KeyMapper.getKeyName(i);
        if (keyName != null) {
            return keyName;
        }
        throw new IllegalArgumentException(Yt.c(i, "unknown keycode "));
    }

    public Ps<Bitmap> getScreenShot() {
        GLRenderer gLRenderer = this.renderer;
        return (gLRenderer == null || screenshotRawMode) ? new Ss(new R2(8, this)) : gLRenderer.takeScreenShot();
    }

    @Override // javax.microedition.lcdui.Displayable
    public int getWidth() {
        return this.width;
    }

    public boolean hasPointerEvents() {
        return touchInput;
    }

    public boolean hasPointerMotionEvents() {
        return touchInput;
    }

    public boolean hasRepeatEvents() {
        return true;
    }

    public boolean isDoubleBuffered() {
        return true;
    }

    public void onDraw(android.graphics.Canvas canvas) {
        if (graphicsMode != 2) {
            return;
        }
        CanvasWrapper canvasWrapper = this.canvasWrapper;
        canvasWrapper.bind(canvas);
        canvasWrapper.clear(backgroundColor);
        synchronized (this.bufferLock) {
            this.offscreenCopy.getBitmap().prepareToDraw();
            canvasWrapper.drawImage(this.offscreenCopy, this.virtualScreen);
        }
        FpsCounter fpsCounter = this.fpsCounter;
        if (fpsCounter != null) {
            fpsCounter.increment();
        }
    }

    public abstract void paint(Graphics graphics);

    public void pointerDragged(int i, int i2) {
    }

    public void pointerPressed(int i, int i2) {
    }

    public void pointerReleased(int i, int i2) {
    }

    public void postKeyPressed(int i) {
        if (i == -6 && this.softBar.fireLeftSoft()) {
            this.skipLeftSoft = true;
        } else if (i == -7 && this.softBar.fireRightSoft()) {
            this.skipRightSoft = true;
        } else {
            postEvent(CanvasEvent.getInstance(this, 0, KeyMapper.convertKeyCode(i)));
        }
    }

    public void postKeyReleased(int i) {
        if (i == -6 && this.skipLeftSoft) {
            this.skipLeftSoft = false;
        } else if (i == -7 && this.skipRightSoft) {
            this.skipRightSoft = false;
        } else {
            postEvent(CanvasEvent.getInstance(this, 2, KeyMapper.convertKeyCode(i)));
        }
    }

    public void postKeyRepeated(int i) {
        if (i == -6 && this.skipLeftSoft) {
            return;
        }
        if (i == -7 && this.skipRightSoft) {
            return;
        }
        postEvent(CanvasEvent.getInstance(this, 1, KeyMapper.convertKeyCode(i)));
    }

    public final void repaint() {
        repaint(0, 0, this.width, this.height);
    }

    public void requestFullRepaint() {
        this.droppedFrame = false;
        repaintInternal();
    }

    public void requestSharedInputFocus() {
        SurfaceView surfaceView = this.innerView;
        if (surfaceView != null) {
            surfaceView.post(new RunnableC0459l1(this, 6, surfaceView));
        }
    }

    public final void serviceRepaints() {
        if (allowFrame(false)) {
            Display ownerDisplay = getOwnerDisplay();
            (ownerDisplay != null ? ownerDisplay.getOwnerEventQueue() : Display.getEventQueue()).serviceRepaints(this.paintEvent);
        } else {
            synchronized (this.paintEvent) {
                this.droppedFrame = true;
            }
        }
    }

    public void setFullScreenMode(boolean z) {
        if (this.fullscreen == z) {
            return;
        }
        this.fullscreen = z;
        updateSize();
        this.softBar.notifyChanged();
        if (this.visible) {
            postEvent(CanvasEvent.getInstance(this, 8, this.width, this.height));
            repaintInternal();
        }
    }

    public void setInvisible() {
        this.visible = false;
    }

    public void setSharedOverlayFocused(boolean z) {
        D0 d0;
        this.sharedOverlayFocused = z;
        MicroActivity activity = ContextHolder.getActivity();
        if (activity == null || (d0 = activity.binding) == null) {
            return;
        }
        OverlayView overlayView = d0.c;
        if (!z) {
            overlayView.removeLayer(this.softBar);
            FpsCounter fpsCounter = this.fpsCounter;
            if (fpsCounter != null) {
                fpsCounter.stop();
                overlayView.removeLayer(this.fpsCounter);
                this.fpsCounter = null;
                return;
            }
            return;
        }
        overlayView.addLayer(this.softBar, 0);
        if (showFps && this.fpsCounter == null && this.surface != null) {
            FpsCounter fpsCounter2 = new FpsCounter(overlayView);
            this.fpsCounter = fpsCounter2;
            overlayView.addLayer(fpsCounter2);
        }
        overlayView.setVisibility(true);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    public void updateSize() {
        int phoneKeyboardHeight;
        VirtualKeyboard ownerKeyboard = getOwnerKeyboard();
        if (ownerKeyboard == null || !ownerKeyboard.isPhone()) {
            phoneKeyboardHeight = this.displayHeight;
        } else {
            phoneKeyboardHeight = (int) ((this.displayHeight - ownerKeyboard.getPhoneKeyboardHeight(this.displayWidth, this.displayHeight)) - 1.0f);
        }
        int i = Displayable.virtualWidth;
        if (i > 0) {
            int i2 = Displayable.virtualHeight;
            if (i2 > 0) {
                this.width = i;
                this.height = i2;
            } else {
                this.width = i;
                this.height = (i * phoneKeyboardHeight) / this.displayWidth;
            }
        } else {
            int i3 = Displayable.virtualHeight;
            if (i3 > 0) {
                this.width = (this.displayWidth * i3) / phoneKeyboardHeight;
                this.height = i3;
            } else {
                this.width = this.displayWidth;
                this.height = phoneKeyboardHeight;
            }
        }
        int i4 = scaleRatio;
        int i5 = scaleType;
        if (i5 == 0) {
            this.onWidth = this.width;
            this.onHeight = this.height;
        } else if (i5 == 1) {
            int i6 = this.displayWidth;
            this.onWidth = i6;
            int i7 = this.height;
            int i8 = this.width;
            int i9 = (i6 * i7) / i8;
            this.onHeight = i9;
            if (i9 > phoneKeyboardHeight) {
                this.onHeight = phoneKeyboardHeight;
                this.onWidth = (i8 * phoneKeyboardHeight) / i7;
            }
            if (i4 > 100) {
                i4 = 100;
            }
        } else if (i5 == 2) {
            this.onWidth = this.displayWidth;
            this.onHeight = phoneKeyboardHeight;
            if (i4 > 100) {
                i4 = 100;
            }
        }
        int i10 = (this.onWidth * i4) / 100;
        this.onWidth = i10;
        int i11 = (this.onHeight * i4) / 100;
        this.onHeight = i11;
        int i12 = screenGravity;
        if (i12 == 0) {
            this.onX = 0;
            this.onY = (phoneKeyboardHeight - i11) / 2;
        } else if (i12 == 1) {
            this.onX = (this.displayWidth - i10) / 2;
            this.onY = 0;
        } else if (i12 == 2) {
            this.onX = (this.displayWidth - i10) / 2;
            this.onY = (phoneKeyboardHeight - i11) / 2;
        } else if (i12 == 3) {
            this.onX = this.displayWidth - i10;
            this.onY = (phoneKeyboardHeight - i11) / 2;
        } else if (i12 == 4) {
            this.onX = (this.displayWidth - i10) / 2;
            this.onY = phoneKeyboardHeight - i11;
        }
        this.maxHeight = this.height;
        this.softBar.resize();
        float fHeight = this.softBar.bounds.height();
        if (fHeight > 0.0f) {
            int i13 = this.onHeight;
            int i14 = this.height;
            this.height = (int) (i14 - (fHeight / (i13 / i14)));
            this.onHeight = (int) (i13 - fHeight);
        }
        RectF rectF = new RectF(0.0f, 0.0f, this.displayWidth, this.displayHeight);
        RectF rectF2 = this.virtualScreen;
        int i15 = this.onX;
        int i16 = this.onY;
        rectF2.set(i15, i16, i15 + this.onWidth, i16 + this.onHeight);
        synchronized (this.bufferLock) {
            try {
                if (this.offscreen == null) {
                    this.offscreen = Image.createImage(this.width, this.maxHeight, 0);
                    this.offscreenCopy = Image.createImage(this.width, this.maxHeight, 0);
                }
                if (this.offscreen.getWidth() != this.width || this.offscreen.getHeight() != this.height) {
                    this.offscreen.setSize(this.width, this.height);
                    this.offscreenCopy.setSize(this.width, this.height);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.overlay != null && ownsSharedInput()) {
            Overlay overlay = this.overlay;
            int i17 = this.onX;
            int i18 = this.onY;
            overlay.resize(rectF, i17, i18, i17 + this.onWidth, i18 + this.onHeight + fHeight);
        }
        if (graphicsMode == 1) {
            RectF rectF3 = this.virtualScreen;
            float f = rectF3.left * 2.0f;
            int i19 = this.displayWidth;
            float f2 = (f / i19) - 1.0f;
            float f3 = rectF3.top * 2.0f;
            int i20 = this.displayHeight;
            this.renderer.updateSize(f2, 1.0f - (f3 / i20), ((rectF3.right * 2.0f) / i19) - 1.0f, 1.0f - ((rectF3.bottom * 2.0f) / i20), this.height / this.offscreen.getBitmap().getHeight(), this.width / this.offscreen.getBitmap().getWidth());
        }
        Display ownerDisplay = getOwnerDisplay();
        if (ownerDisplay != null) {
            ownerDisplay.getSlotId();
        }
        SlotRegistry.count();
        repaintInternal();
    }

    public void wakeDisplayable() {
        SurfaceView surfaceView = this.innerView;
        if (surfaceView != null) {
            surfaceView.post(new N2(this, 6, surfaceView));
        } else {
            repaintInternal();
        }
    }

    public Canvas(boolean z) {
        this.bufferLock = new Object();
        this.surfaceLock = new Object();
        this.paintEvent = new PaintEvent();
        SoftBar softBar = new SoftBar();
        this.softBar = softBar;
        this.canvasWrapper = new CanvasWrapper(filter);
        this.virtualScreen = new RectF();
        this.lastFrameTimeNs = System.nanoTime();
        this.trailingFrame = new V4(4, this);
        this.statsTimeNs = System.nanoTime();
        this.lastPointerPos = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 20, 2);
        this.pointerDown = new boolean[20];
        int i = Cl.a;
        synchronized (Cl.class) {
        }
        this.fullscreen = z;
        super.softBar = softBar;
        if (graphicsMode == 1) {
            this.renderer = new GLRenderer();
        }
        if (parallelRedraw) {
            this.uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: Q7
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.b.lambda$new$0(message);
                }
            });
        }
        this.displayWidth = ContextHolder.getDisplayWidth();
        this.displayHeight = ContextHolder.getDisplayHeight();
        updateSize();
    }

    public void pointerDragged(int i, float f, float f2) {
        if (Display.isMultiTouchSupported()) {
            Display.setPointerNumber(i);
            pointerDragged(Math.round(f), Math.round(f2));
            Display.resetPointerNumber();
        } else if (i == 0) {
            pointerDragged(Math.round(f), Math.round(f2));
        }
    }

    public void pointerPressed(int i, float f, float f2) {
        if (Display.isMultiTouchSupported()) {
            Display.setPointerNumber(i);
            pointerPressed(Math.round(f), Math.round(f2));
            Display.resetPointerNumber();
        } else if (i == 0) {
            pointerPressed(Math.round(f), Math.round(f2));
        }
    }

    public void pointerReleased(int i, float f, float f2) {
        if (Display.isMultiTouchSupported()) {
            Display.setPointerNumber(i);
            pointerReleased(Math.round(f), Math.round(f2));
            Display.resetPointerNumber();
        } else if (i == 0) {
            pointerReleased(Math.round(f), Math.round(f2));
        }
    }

    public final void repaint(int i, int i2, int i3, int i4) {
        boolean zAllowFrame = allowFrame(true);
        synchronized (this.paintEvent) {
            try {
                boolean zInvalidateClip = this.paintEvent.invalidateClip(this, i, i2, i + i3, i2 + i4);
                if (!zAllowFrame) {
                    this.droppedFrame = true;
                    return;
                }
                boolean z = (zInvalidateClip || this.droppedFrame) && !this.paintEvent.isPending;
                this.droppedFrame = false;
                if (z) {
                    this.paintEvent.isPending = true;
                }
                if (z) {
                    postEvent(this.paintEvent);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void flushBuffer(Image image, int i, int i2) {
        synchronized (this.bufferLock) {
            image.copyTo(this.offscreenCopy, i, i2);
        }
        if (allowFrame(true)) {
            requestFlushToScreen();
        } else {
            this.droppedFlush = true;
        }
    }

    public class PaintEvent extends Event implements EventFilter {
        private int clipBottom;
        private int clipLeft;
        private int clipRight;
        private int clipTop;
        private int enqueued;
        private boolean isPending;

        private PaintEvent() {
            this.enqueued = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean invalidateClip(Canvas canvas, int i, int i2, int i3, int i4) {
            int i5 = this.clipRight;
            int i6 = this.clipLeft;
            boolean z = i5 - i6 <= 0 && this.clipBottom - this.clipTop <= 0;
            if (z) {
                this.clipLeft = i;
                this.clipTop = i2;
                this.clipRight = i3;
                this.clipBottom = i4;
            } else {
                if (i6 > i) {
                    this.clipLeft = i;
                }
                if (this.clipTop > i2) {
                    this.clipTop = i2;
                }
                if (i5 < i3) {
                    this.clipRight = i3;
                }
                if (this.clipBottom < i4) {
                    this.clipBottom = i4;
                }
            }
            Canvas canvas2 = Canvas.this;
            int i7 = canvas2.width;
            int i8 = canvas2.height;
            if (this.clipLeft < 0) {
                this.clipLeft = 0;
            }
            if (this.clipTop < 0) {
                this.clipTop = 0;
            }
            if (this.clipRight > i7) {
                this.clipRight = i7;
            }
            if (this.clipBottom > i8) {
                this.clipBottom = i8;
            }
            return z;
        }

        @Override // javax.microedition.lcdui.event.EventFilter
        public boolean accept(Event event) {
            return event == this;
        }

        @Override // javax.microedition.lcdui.event.Event
        public void enterQueue() {
            this.enqueued++;
        }

        @Override // javax.microedition.lcdui.event.Event
        public void leaveQueue() {
            this.enqueued--;
        }

        @Override // javax.microedition.lcdui.event.Event
        public boolean placeableAfter(Event event) {
            return event != this;
        }

        @Override // javax.microedition.lcdui.event.Event
        public void process() {
            int i;
            int i2;
            int i3;
            int i4;
            if (Canvas.this.visible) {
                synchronized (this) {
                    this.isPending = false;
                    i = this.clipLeft;
                    i2 = this.clipTop;
                    i3 = this.clipRight;
                    i4 = this.clipBottom;
                    this.clipLeft = 0;
                    this.clipTop = 0;
                    this.clipRight = 0;
                    this.clipBottom = 0;
                }
                if (i3 - i <= 0 || i4 - i2 <= 0) {
                    return;
                }
                Graphics singleGraphics = Canvas.this.offscreen.getSingleGraphics();
                singleGraphics.reset(i, i2, i3, i4);
                try {
                    Canvas.this.paint(singleGraphics);
                } catch (Throwable th) {
                    Log.e(Canvas.TAG, "Error in paint()", th);
                }
                synchronized (Canvas.this.bufferLock) {
                    Canvas.this.offscreen.copyTo(Canvas.this.offscreenCopy);
                }
                if (Canvas.this.surface == null || !Canvas.this.surface.isValid()) {
                    return;
                }
                Canvas.this.requestFlushToScreen();
            }
        }

        @Override // javax.microedition.lcdui.event.Event
        public void recycle() {
        }
    }

    public void hideNotify() {
    }

    public void showNotify() {
    }

    public void keyPressed(int i) {
    }

    public void keyReleased(int i) {
    }

    public void keyRepeated(int i) {
    }
}
