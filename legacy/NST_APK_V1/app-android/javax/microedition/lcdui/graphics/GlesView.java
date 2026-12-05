package javax.microedition.lcdui.graphics;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import javax.microedition.lcdui.keyboard.DelKeyWorkaround;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class GlesView extends GLSurfaceView {
    private InputConnection mPublicInputConnection;

    public GlesView(Context context) {
        super(context);
        setEGLContextClientVersion(2);
        setEGLConfigChooser(false);
        setWillNotDraw(true);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.mPublicInputConnection == null) {
            this.mPublicInputConnection = new DelKeyWorkaround(this, false);
        }
        return this.mPublicInputConnection;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            requestFocus();
        }
    }
}
