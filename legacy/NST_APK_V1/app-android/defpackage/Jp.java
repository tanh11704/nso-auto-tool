package defpackage;

import android.util.SparseIntArray;
import java.io.File;
import javax.microedition.m3g.Texture2D;
import javax.microedition.util.ContextHolder;
import ru.playsoftware.j2meloader.config.c;
import ru.playsoftware.j2meloader.util.SparseIntArrayAdapter;

/* JADX INFO: compiled from: ProfileModel.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Jp {

    @InterfaceC0308gs("TouchInput")
    public boolean A;

    @InterfaceC0308gs("ShowKeyboard")
    public boolean B;

    @InterfaceC0308gs("VirtualKeyboardType")
    public int C;

    @InterfaceC0308gs("ButtonShape")
    public int D;

    @InterfaceC0308gs("VirtualKeyboardAlpha")
    public int E;

    @InterfaceC0308gs("VirtualKeyboardForceOpacity")
    public boolean F;

    @InterfaceC0308gs("VirtualKeyboardFeedback")
    public boolean G;

    @InterfaceC0308gs("VirtualKeyboardDelay")
    public int H;

    @InterfaceC0308gs("VirtualKeyboardColorBackground")
    public int I;

    @InterfaceC0308gs("VirtualKeyboardColorBackgroundSelected")
    public int J;

    @InterfaceC0308gs("VirtualKeyboardColorForeground")
    public int K;

    @InterfaceC0308gs("VirtualKeyboardColorForegroundSelected")
    public int L;

    @InterfaceC0308gs("VirtualKeyboardColorOutline")
    public int M;

    @InterfaceC0308gs("Layout")
    public int N;

    @InterfaceC0308gs("SystemProperties")
    public String O;
    public final transient boolean a;
    public transient File b;

    @InterfaceC0308gs("Version")
    public int c;

    @InterfaceC0308gs("ScreenWidth")
    public int d;

    @InterfaceC0308gs("ScreenHeight")
    public int e;

    @InterfaceC0308gs("ScreenBackgroundColor")
    public int f;

    @InterfaceC0308gs("ScreenScaleRatio")
    public int g;

    @InterfaceC0308gs("Orientation")
    public int h;

    @InterfaceC0308gs("ScreenScaleToFit")
    public boolean i;

    @InterfaceC0308gs("ScreenKeepAspectRatio")
    public boolean j;

    @InterfaceC0308gs("ScreenScaleType")
    public int k;

    @Wi(SparseIntArrayAdapter.class)
    @InterfaceC0308gs("KeyCodeMap")
    public SparseIntArray keyCodeMap;

    @Wi(SparseIntArrayAdapter.class)
    @InterfaceC0308gs("KeyMappings")
    public SparseIntArray keyMappings;

    @InterfaceC0308gs("ScreenGravity")
    public int l;

    @InterfaceC0308gs("ScreenFilter")
    public boolean m;

    @InterfaceC0308gs("ImmediateMode")
    public boolean n;

    @InterfaceC0308gs("HwAcceleration")
    public boolean o;

    @InterfaceC0308gs("GraphicsMode")
    public int p;

    @InterfaceC0308gs("Shader")
    public c q;

    @InterfaceC0308gs("ParallelRedrawScreen")
    public boolean r;

    @InterfaceC0308gs("ShowFps")
    public boolean s;

    @InterfaceC0308gs("FpsLimit")
    public int t;

    @InterfaceC0308gs("ForceFullscreen")
    public boolean u;

    @InterfaceC0308gs("FontSizeSmall")
    public int v;

    @InterfaceC0308gs("FontSizeMedium")
    public int w;

    @InterfaceC0308gs("FontSizeLarge")
    public int x;

    @InterfaceC0308gs("FontApplyDimensions")
    public boolean y;

    @InterfaceC0308gs("FontAntiAlias")
    public boolean z;

    public Jp() {
        this.a = false;
    }

    public Jp(File file) {
        this.b = file;
        this.a = true;
        this.c = 3;
        this.d = Texture2D.WRAP_CLAMP;
        this.e = 320;
        this.f = 13684944;
        this.k = 1;
        this.l = 1;
        this.g = 100;
        this.i = true;
        this.j = true;
        this.p = 1;
        this.t = 30;
        this.v = 18;
        this.w = 22;
        this.x = 26;
        this.z = true;
        this.B = true;
        this.A = true;
        this.D = 2;
        this.E = 64;
        this.I = 13684944;
        this.K = 128;
        this.J = 128;
        this.L = 16777215;
        this.M = 16777215;
        this.O = ContextHolder.getAssetAsString("defaults/system.props");
    }
}
