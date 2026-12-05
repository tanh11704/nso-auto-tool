package javax.microedition.shell;

import android.R;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import androidx.appcompat.app.e;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.Toolbar;
import defpackage.AbstractC0709s0;
import defpackage.Bl;
import defpackage.C0069aa;
import defpackage.C0101b;
import defpackage.C0195dm;
import defpackage.C0230em;
import defpackage.C0509mf;
import defpackage.C0913xo;
import defpackage.Cl;
import defpackage.D0;
import defpackage.DialogInterfaceOnCancelListenerC0338hm;
import defpackage.DialogInterfaceOnClickListenerC0105b3;
import defpackage.DialogInterfaceOnClickListenerC0279g;
import defpackage.Fw;
import defpackage.Fx;
import defpackage.G3;
import defpackage.H3;
import defpackage.I3;
import defpackage.InterfaceC0865wc;
import defpackage.J1;
import defpackage.N2;
import defpackage.P4;
import defpackage.Q4;
import defpackage.R2;
import defpackage.R4;
import defpackage.RunnableC0459l1;
import defpackage.S1;
import defpackage.T1;
import defpackage.Tg;
import defpackage.Ty;
import defpackage.Ub;
import defpackage.V0;
import defpackage.V4;
import defpackage.Vi;
import defpackage.W4;
import defpackage.W6;
import defpackage.Wl;
import defpackage.Ws;
import defpackage.X9;
import defpackage.Xl;
import defpackage.Zl;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.ViewHandler;
import javax.microedition.lcdui.event.SimpleEvent;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.lcdui.overlay.OverlayView;
import javax.microedition.location.LocationProviderImpl;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.MidletThread;
import javax.microedition.util.ContextHolder;
import org.acra.ErrorReporter;
import ru.playsoftware.j2meloader.GameBootActivity;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MicroActivity extends e {
    private static final long ADD_SLOT_INTERVAL_MS = 120;
    private static final long CLOSE_SLOT_TIMEOUT_MS = 3000;
    private static final int MAX_SLOTS = 100;
    private static final long MIN_HEAP_HEADROOM_BYTES = 67108864;
    private static final long NINJA_BUBBLE_POLL_MS = 200;
    private static final int NINJA_BUBBLE_TRIES = 10;
    private static final int ORIENTATION_AUTO = 1;
    private static final int ORIENTATION_DEFAULT = 0;
    private static final int ORIENTATION_LANDSCAPE = 3;
    private static final int ORIENTATION_PORTRAIT = 2;
    private static final String TAG = "javax.microedition.shell.MicroActivity";
    private boolean actionBarEnabled;
    private String addingName;
    private String addingPath;
    private boolean addingSlots;
    private String appName;
    private String appPath;
    public D0 binding;
    private Displayable current;
    private InputMethodManager inputMethodManager;
    private int menuKey;
    private MicroLoader microLoader;
    private Tg pendingHideAfterNotification;
    private int pendingSlots;
    private boolean pendingToggleStartAfterNotification;
    private boolean pendingTreoAfterOverlay;
    private int profileScreenHeight;
    private int profileScreenWidth;
    private LinearLayout slotHost;
    private boolean statusBarEnabled;
    private SlotTabBar tabBar;
    private boolean visible;
    private final ArrayList<SlotCell> cells = new ArrayList<>();
    private final SlotTabBar.Listener tabBarListener = new SlotTabBar.Listener() { // from class: javax.microedition.shell.MicroActivity.1
        @Override // javax.microedition.shell.SlotTabBar.Listener
        public void onAddMany() {
            MicroActivity.this.showAddSlotsDialog();
        }

        @Override // javax.microedition.shell.SlotTabBar.Listener
        public void onAddOne() {
            MicroActivity.this.addSlots(1);
        }

        @Override // javax.microedition.shell.SlotTabBar.Listener
        public void onCloseCurrent() {
            MicroActivity.this.closeFocusedSlot();
        }

        @Override // javax.microedition.shell.SlotTabBar.Listener
        public void onHideToBubble() {
            MicroActivity.this.hideAndTreo();
        }

        @Override // javax.microedition.shell.SlotTabBar.Listener
        public void onTabSelected(int i) {
            if (i < 0 || i >= MicroActivity.this.cells.size()) {
                return;
            }
            MicroActivity microActivity = MicroActivity.this;
            microActivity.selectSlot(((SlotCell) microActivity.cells.get(i)).slot);
        }
    };
    private final Runnable addOneSlot = new Runnable() { // from class: javax.microedition.shell.MicroActivity.2
        @Override // java.lang.Runnable
        public void run() {
            if (MicroActivity.this.pendingSlots <= 0 || MicroActivity.this.isFinishing() || MicroActivity.this.cells.size() >= 100) {
                MicroActivity.this.pendingSlots = 0;
                MicroActivity.this.addingSlots = false;
                return;
            }
            if (!MicroActivity.this.hasMemoryForSlot()) {
                MicroActivity.this.pendingSlots = 0;
                MicroActivity.this.addingSlots = false;
                Toast.makeText(MicroActivity.this, 2131821038, 1).show();
                return;
            }
            MicroActivity.access$610(MicroActivity.this);
            int iNextFreeSlot = MicroActivity.this.nextFreeSlot();
            if (iNextFreeSlot < 0) {
                MicroActivity.this.pendingSlots = 0;
                MicroActivity.this.addingSlots = false;
                return;
            }
            MicroActivity.this.newCell(iNextFreeSlot);
            SlotRegistry.setMultiSlot(true);
            SlotRegistry.setFocusedSlot(iNextFreeSlot);
            MicroActivity microActivity = MicroActivity.this;
            microActivity.launchSlot(iNextFreeSlot, microActivity.addingPath, MicroActivity.this.addingName);
            if (MicroActivity.this.pendingSlots > 0) {
                MicroActivity.this.slotHost.postDelayed(this, MicroActivity.ADD_SLOT_INTERVAL_MS);
            } else {
                MicroActivity.this.addingSlots = false;
            }
        }
    };

    public class SetCurrentEvent extends SimpleEvent {
        private final Displayable current;
        private final Displayable next;
        private final SlotSession session;

        @Override // javax.microedition.lcdui.event.Event
        public void process() {
            FrameLayout frameLayout;
            int i;
            if (this.session.slot == SlotRegistry.getFocusedSlot()) {
                MicroActivity.this.closeOptionsMenu();
            }
            Displayable displayable = this.current;
            if (displayable != null) {
                displayable.clearDisplayableView();
            }
            if ((this.next instanceof Alert) || (frameLayout = this.session.container) == null) {
                return;
            }
            frameLayout.removeAllViews();
            Displayable displayable2 = this.next;
            if (displayable2 != null) {
                frameLayout.addView(displayable2.getDisplayableView());
                Displayable displayable3 = this.next;
                if (displayable3 instanceof Canvas) {
                    ((Canvas) displayable3).setSharedOverlayFocused(this.session.slot == SlotRegistry.getFocusedSlot());
                }
            }
            MicroActivity.this.attachFocusedVk();
            if (this.session.slot != SlotRegistry.getFocusedSlot()) {
                return;
            }
            AbstractC0709s0 supportActionBar = MicroActivity.this.getSupportActionBar();
            supportActionBar.getClass();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) MicroActivity.this.binding.d.getLayoutParams();
            if (this.next instanceof Canvas) {
                MicroActivity.this.hideSystemUI();
                if (MicroActivity.this.actionBarEnabled) {
                    String title = this.next.getTitle();
                    if (title == null) {
                        title = this.session.getAppName() != null ? this.session.getAppName() : MicroActivity.this.appName;
                    }
                    supportActionBar.r(title);
                    double toolBarHeight = MicroActivity.this.getToolBarHeight();
                    Double.isNaN(toolBarHeight);
                    i = (int) (toolBarHeight / 1.5d);
                    layoutParams.height = i;
                } else {
                    supportActionBar.f();
                }
                MicroActivity.this.binding.c.setLocation(0, Canvas.getTabBarHeight() + i);
                MicroActivity.this.binding.c.postInvalidate();
                MicroActivity.this.binding.d.setLayoutParams(layoutParams);
                Fx.E(MicroActivity.this.binding.a);
                MicroActivity.this.invalidateOptionsMenu();
            }
            MicroActivity.this.hideSystemUI();
            supportActionBar.f();
            i = 0;
            MicroActivity.this.binding.c.setLocation(0, Canvas.getTabBarHeight() + i);
            MicroActivity.this.binding.c.postInvalidate();
            MicroActivity.this.binding.d.setLayoutParams(layoutParams);
            Fx.E(MicroActivity.this.binding.a);
            MicroActivity.this.invalidateOptionsMenu();
        }

        private SetCurrentEvent(SlotSession slotSession, Displayable displayable, Displayable displayable2) {
            this.session = slotSession;
            this.current = displayable;
            this.next = displayable2;
        }
    }

    public static /* synthetic */ int access$610(MicroActivity microActivity) {
        int i = microActivity.pendingSlots;
        microActivity.pendingSlots = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSlots(int i) {
        if (this.addingSlots) {
            Toast.makeText(this, 2131821031, 0).show();
            return;
        }
        int iMin = Math.min(i, 100 - this.cells.size());
        if (iMin <= 0) {
            Toast.makeText(this, getString(2131821039, 100), 0).show();
            return;
        }
        SlotSession slotSession = SlotRegistry.get(SlotRegistry.getFocusedSlot());
        if (slotSession == null || slotSession.getAppPath() == null) {
            Toast.makeText(this, 2131821027, 0).show();
            return;
        }
        this.addingPath = slotSession.getAppPath();
        this.addingName = slotSession.getAppName();
        this.addingSlots = true;
        this.pendingSlots = iMin;
        this.slotHost.post(this.addOneSlot);
    }

    private void applyProfileVirtualSize() {
        if (this.profileScreenWidth <= 0 || this.profileScreenHeight <= 0) {
            return;
        }
        if (Displayable.getVirtualWidth() == this.profileScreenWidth && Displayable.getVirtualHeight() == this.profileScreenHeight) {
            return;
        }
        Displayable.setVirtualSize(this.profileScreenWidth, this.profileScreenHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void attachFocusedVk() {
        for (SlotSession slotSession : SlotRegistry.all()) {
            VirtualKeyboard vk = slotSession.getVk();
            if (vk != null) {
                boolean z = slotSession.slot == SlotRegistry.getFocusedSlot();
                Canvas canvas = slotSession.current instanceof Canvas ? (Canvas) slotSession.current : null;
                if (z) {
                    vk.setView(this.binding.c);
                    vk.setTarget(canvas);
                    this.binding.c.addLayer(vk);
                    if (canvas != null) {
                        canvas.requestSharedInputFocus();
                    }
                } else {
                    vk.setTarget(null);
                    this.binding.c.removeLayer(vk);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void autoStartStickyTreo() {
        if (Fw.b().c()) {
            return;
        }
        Fw.b().f(this, new C0195dm(this, 2));
    }

    private void awaitBubbleThenHide(Tg tg, int i) {
        if (Q4.a) {
            tg.b(this);
        } else if (i < 10) {
            this.binding.a.postDelayed(new W6(this, tg, i, 3), NINJA_BUBBLE_POLL_MS);
        } else {
            Toast.makeText(this, 2131821065, 1).show();
            Tg.STEALTH.b(this);
        }
    }

    private SlotCell cellOf(int i) {
        for (int i2 = 0; i2 < this.cells.size(); i2++) {
            if (this.cells.get(i2).slot == i) {
                return this.cells.get(i2);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeFocusedSlot() {
        if (this.cells.size() <= 1) {
            Toast.makeText(this, 2131821034, 1).show();
            return;
        }
        final int focusedSlot = SlotRegistry.getFocusedSlot();
        if (cellOf(focusedSlot) == null) {
            return;
        }
        d.a aVar = new d.a(this);
        aVar.c(2131821032);
        aVar.d(R.string.cancel, null);
        aVar.f(R.string.ok, new DialogInterface.OnClickListener() { // from class: fm
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.b.lambda$closeFocusedSlot$3(focusedSlot, dialogInterface, i);
            }
        });
        aVar.j();
    }

    private void confirmCloseSlot(int i) {
        SlotSession slotSession = SlotRegistry.get(i);
        if (slotSession == null) {
            Toast.makeText(this, 2131821033, 0).show();
            return;
        }
        Toast.makeText(this, 2131821035, 0).show();
        if (slotSession.midletThread == null) {
            lambda$confirmCloseSlot$4(i, slotSession);
        } else {
            MidletThread.destroySlot(slotSession);
            this.slotHost.postDelayed(new W6(this, i, slotSession, 2), CLOSE_SLOT_TIMEOUT_MS);
        }
    }

    private void confirmNinjaThen(Runnable runnable) {
        d.a aVar = new d.a(this);
        aVar.h(2131821064);
        aVar.c(2131821063);
        aVar.f(R.string.ok, new DialogInterfaceOnClickListenerC0279g(3, runnable));
        aVar.d(R.string.cancel, null);
        aVar.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doStartTreo, reason: merged with bridge method [inline-methods] */
    public void lambda$hideAndTreo$15(Tg tg) {
        if (!C0913xo.b(this)) {
            startTreoAfterRuntimePerms(tg);
        } else {
            this.pendingHideAfterNotification = tg;
            C0913xo.c(this);
        }
    }

    public static void exitAll(Context context) {
        Fw.b().h(context, new G3(2));
    }

    public static SlotSession findRestorableSession() {
        SlotSession slotSessionFocused = SlotRegistry.focused();
        if (isRestorableSession(slotSessionFocused)) {
            return slotSessionFocused;
        }
        for (SlotSession slotSession : SlotRegistry.all()) {
            if (isRestorableSession(slotSession)) {
                return slotSession;
            }
        }
        return null;
    }

    private VirtualKeyboard focusedKeyboard() {
        SlotSession slotSessionFocused = SlotRegistry.focused();
        return slotSessionFocused != null ? slotSessionFocused.getVk() : ContextHolder.getVk();
    }

    private MicroLoader focusedLoader() {
        SlotSession slotSessionFocused = SlotRegistry.focused();
        return (slotSessionFocused == null || slotSessionFocused.microLoader == null) ? this.microLoader : slotSessionFocused.microLoader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: forceCloseSlot, reason: merged with bridge method [inline-methods] */
    public void lambda$confirmCloseSlot$4(int i, SlotSession slotSession) {
        if (SlotRegistry.get(i) != slotSession) {
            return;
        }
        VirtualKeyboard vk = slotSession.getVk();
        slotSession.shutdownResources();
        if (SlotRegistry.remove(slotSession)) {
            onSlotClosed(i, vk);
        }
    }

    private static int fpsMenuId(int i) {
        if (i == 0) {
            return 2131296335;
        }
        if (i == 20) {
            return 2131296331;
        }
        if (i == 30) {
            return 2131296332;
        }
        if (i != 60) {
            return i != 120 ? 2131296334 : 2131296330;
        }
        return 2131296333;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getToolBarHeight() {
        TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes(new int[]{2130968581});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    private void handleVkOptions(int i) {
        VirtualKeyboard virtualKeyboardFocusedKeyboard = focusedKeyboard();
        if (i == 2131296344) {
            virtualKeyboardFocusedKeyboard.setLayoutEditMode(0);
            Toast.makeText(this, 2131820767, 0).show();
            return;
        }
        if (i == 2131296345) {
            virtualKeyboardFocusedKeyboard.setLayoutEditMode(1);
            Toast.makeText(this, 2131820768, 0).show();
            return;
        }
        if (i == 2131296343) {
            virtualKeyboardFocusedKeyboard.setLayoutEditMode(-1);
            Toast.makeText(this, 2131820766, 0).show();
            showSaveVkAlert(false);
        } else if (i == 2131296346) {
            showSetLayoutDialog();
        } else if (i == 2131296339) {
            showHideButtonDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasMemoryForSlot() {
        Runtime runtime = Runtime.getRuntime();
        if (runtime.freeMemory() + (runtime.maxMemory() - runtime.totalMemory()) < MIN_HEAP_HEADROOM_BYTES) {
            return false;
        }
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return !memoryInfo.lowMemory && memoryInfo.availMem > memoryInfo.threshold * 2;
    }

    private boolean hasOverlayPermission() {
        return Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideAndTreo() {
        R4.b(this);
        Tg tgA = Tg.a(this);
        if (hasOverlayPermission()) {
            if (tgA == Tg.NINJA) {
                confirmNinjaThen(new N2(this, 12, tgA));
                return;
            } else {
                lambda$hideAndTreo$15(tgA);
                return;
            }
        }
        this.pendingTreoAfterOverlay = true;
        if (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this)) {
            return;
        }
        d.a aVar = new d.a(this);
        aVar.h(2131820684);
        aVar.c(2131820680);
        aVar.f(2131820681, new P4(this, 0));
        aVar.d(R.string.cancel, null);
        aVar.j();
    }

    private void hideSoftInput() {
        if (this.inputMethodManager != null) {
            this.inputMethodManager.hideSoftInputFromWindow(this.binding.b.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideSystemUI() {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(!this.statusBarEnabled ? 5638 : 4098);
        } else {
            if (this.statusBarEnabled) {
                return;
            }
            getWindow().setFlags(1024, 1024);
        }
    }

    private static int highestRestorableSlot() {
        int iMax = 0;
        for (SlotSession slotSession : SlotRegistry.all()) {
            if (isRestorableSession(slotSession)) {
                iMax = Math.max(iMax, slotSession.slot);
            }
        }
        return iMax;
    }

    private static boolean isRestorableSession(SlotSession slotSession) {
        return (slotSession == null || slotSession.isClosing() || slotSession.microLoader == null || slotSession.midletThread == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$autoStartStickyTreo$1(boolean z) {
        Toast.makeText(this, z ? 2131821051 : 2131821072, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$awaitBubbleThenHide$19(Tg tg, int i) {
        awaitBubbleThenHide(tg, i + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$closeFocusedSlot$3(int i, DialogInterface dialogInterface, int i2) {
        confirmCloseSlot(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$listInstalledApps$6(File file, File file2) {
        return file.getName().compareToIgnoreCase(file2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$newCell$2(int i, View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        SlotSession slotSession;
        if ((i4 - i2 == i8 - i6 && i5 - i3 == i9 - i7) || (slotSession = SlotRegistry.get(i)) == null || !(slotSession.current instanceof Canvas)) {
            return;
        }
        ((Canvas) slotSession.current).wakeDisplayable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Ty lambda$onCreate$0(View view, Ty ty) {
        view.setPadding(0, 0, 0, this.current instanceof Canvas ? 0 : ty.a.f(10).d);
        return ty;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onSlotClosed$8(int i) {
        int i2 = Cl.a;
        synchronized (Cl.class) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAddSlotsDialog$5(EditText editText, DialogInterface dialogInterface, int i) {
        int intSafe = parseIntSafe(editText.getText().toString(), 0);
        if (intSafe <= 0) {
            Toast.makeText(this, 2131821036, 0).show();
        } else {
            addSlots(intSafe);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showAutoStopDialog$22(EditText editText, EditText editText2, AppCompatCheckBox appCompatCheckBox, DialogInterface dialogInterface, int i) {
        int intSafe = parseIntSafe(editText.getText().toString(), 0);
        int intSafe2 = parseIntSafe(editText2.getText().toString(), 0);
        boolean zIsChecked = appCompatCheckBox.isChecked();
        if (zIsChecked && intSafe == 0 && intSafe2 == 0) {
            Toast.makeText(this, 2131820662, 0).show();
            return;
        }
        Handler handler = I3.a;
        androidx.preference.e.a(getApplicationContext()).edit().putBoolean("pref_auto_stop_enabled", zIsChecked).putInt("pref_auto_stop_hours", Math.max(0, intSafe)).putInt("pref_auto_stop_minutes", Math.max(0, Math.min(59, intSafe2))).apply();
        if (zIsChecked) {
            I3.a(this);
            Toast.makeText(this, getString(2131820664, Integer.valueOf(intSafe), Integer.valueOf(intSafe2)), 0).show();
        } else {
            S1 s1 = I3.b;
            if (s1 != null) {
                I3.a.removeCallbacks(s1);
                I3.b = null;
            }
            Toast.makeText(this, 2131820657, 0).show();
        }
        invalidateOptionsMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showExitConfirmation$13(DialogInterface dialogInterface, int i) {
        hideSoftInput();
        exitAll(this);
    }

    private void lambda$showExitConfirmation$14(DialogInterface dialogInterface, int i) {
        hideSoftInput();
        SlotSession slotSessionFocused = SlotRegistry.focused();
        X9.d(this, (slotSessionFocused == null || slotSessionFocused.getAppName() == null) ? this.appName : slotSessionFocused.getAppName(), (slotSessionFocused == null || slotSessionFocused.getAppPath() == null) ? this.appPath : slotSessionFocused.getAppPath(), true, null);
        exitAll(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showHideButtonDialog$24(boolean[] zArr, boolean[] zArr2, VirtualKeyboard virtualKeyboard, DialogInterface dialogInterface, int i) {
        if (Arrays.equals(zArr, zArr2)) {
            return;
        }
        virtualKeyboard.setKeysVisibility(zArr2);
        showSaveVkAlert(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLimitFpsDialog$28(EditText editText, DialogInterface dialogInterface, int i) {
        Editable text = editText.getText();
        int i2 = 0;
        try {
            if (!TextUtils.isEmpty(text)) {
                i2 = Integer.parseInt(text.toString().trim());
            }
        } catch (NumberFormatException unused) {
        }
        focusedLoader().setLimitFps(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLimitFpsDialog$29(DialogInterface dialogInterface, int i) {
        focusedLoader().setLimitFps(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showMidletDialog$10(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        MidletThread.notifyDestroyed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$showMidletDialog$9(String[] strArr, String[] strArr2, SlotSession slotSession, MicroLoader microLoader, DialogInterface dialogInterface, int i) {
        String str = strArr[i];
        ErrorReporter errorReporter = C0101b.d;
        String strB = errorReporter.b();
        StringBuilder sb = new StringBuilder();
        if (strB != null) {
            sb.append(strB);
            sb.append("\n");
        }
        sb.append("Begin app: ");
        sb.append(strArr2[i]);
        sb.append(", ");
        sb.append(str);
        errorReporter.a(sb.toString());
        if (slotSession != null) {
            SlotRegistry.bind(slotSession);
        }
        MidletThread.create(microLoader, str);
        MidletThread.resumeApp();
        SlotRegistry.bind(SlotRegistry.focused());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showSaveVkAlert$25(AppCompatCheckBox appCompatCheckBox, VirtualKeyboard virtualKeyboard, DialogInterface dialogInterface, int i) {
        if (appCompatCheckBox.isChecked()) {
            virtualKeyboard.saveScreenParams();
        }
        virtualKeyboard.onLayoutChanged(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSaveVkAlert$26(DialogInterface dialogInterface, int i) {
        focusedKeyboard().onLayoutChanged(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showSetLayoutDialog$27(VirtualKeyboard virtualKeyboard, DialogInterface dialogInterface, int i) {
        virtualKeyboard.setLayout(((d) dialogInterface).f.g.getCheckedItemPosition());
        if (virtualKeyboard.isPhone()) {
            setOrientation(2);
        } else {
            setOrientation(focusedLoader().getOrientation());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSlotGamePicker$7(ArrayList arrayList, int i, DialogInterface dialogInterface, int i2) {
        String[] strArr = (String[]) arrayList.get(i2);
        launchSlot(i, strArr[1], strArr[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startToggleAfterRuntimePerms$20(boolean z) {
        Toast.makeText(this, z ? 2131821071 : 2131821072, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startToggleAfterRuntimePerms$21() {
        Fw.b().f(this, new C0195dm(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startTreoAfterRuntimePerms$17(Tg tg, boolean z) {
        if (!z) {
            Toast.makeText(this, 2131821072, 1).show();
        } else if (tg == Tg.NINJA) {
            awaitBubbleThenHide(tg, 0);
        } else {
            tg.b(this);
            Q4.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startTreoAfterRuntimePerms$18(Tg tg) {
        Fw.b().f(this, new J1(this, 5, tg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchSlot(int i, String str, String str2) {
        SlotSession slotSession = SlotRegistry.get(i);
        if (slotSession != null) {
            if (isRestorableSession(slotSession)) {
                SlotCell slotCellCellOf = cellOf(i);
                if (slotCellCellOf != null) {
                    slotCellCellOf.clearPlaceholder();
                    slotSession.container = slotCellCellOf;
                    if (slotSession.current != null) {
                        setCurrent(slotSession, slotSession.current);
                    }
                }
                SlotRegistry.setFocusedSlot(i);
                onSlotFocusChanged();
                return;
            }
            slotSession.shutdownResources();
            SlotRegistry.remove(slotSession);
        }
        SlotSession slotSessionCreate = SlotRegistry.create(i);
        SlotRegistry.bind(slotSessionCreate);
        slotSessionCreate.initializeApp(str, str2);
        int i2 = i + 1;
        MidletSystem.setProperty("com.nokia.mid.cmdline.instance", String.valueOf(i2));
        try {
            SlotCell slotCellCellOf2 = cellOf(i);
            if (slotCellCellOf2 == null) {
                throw new IllegalStateException("Không có ô cho màn " + i2);
            }
            slotCellCellOf2.clearPlaceholder();
            slotSessionCreate.container = slotCellCellOf2;
            MicroLoader microLoader = new MicroLoader(this, str);
            if (!microLoader.init()) {
                throw new IllegalStateException("init() thất bại: " + str2);
            }
            microLoader.applySessionConfiguration();
            microLoader.setLimitFps(-1);
            this.microLoader.applyKeyboardConfiguration();
            applyProfileVirtualSize();
            slotSessionCreate.microLoader = microLoader;
            loadMIDlet(microLoader);
        } catch (Throwable th) {
            try {
                Log.e(TAG, "launchSlot " + i + " " + str, th);
                slotSessionCreate.shutdownResources();
                SlotRegistry.remove(slotSessionCreate);
                SlotCell slotCellCellOf3 = cellOf(i);
                if (slotCellCellOf3 != null) {
                    slotCellCellOf3.showPlaceholder();
                }
                Toast.makeText(this, getString(2131821037, Integer.valueOf(i2)), 1).show();
            } finally {
                SlotRegistry.bind(SlotRegistry.focused());
                showFocusedSlot();
                onSlotFocusChanged();
            }
        }
    }

    private ArrayList<String[]> listInstalledApps() {
        int i = 0;
        ArrayList<String[]> arrayList = new ArrayList<>();
        File[] fileArrListFiles = new File(X9.f).listFiles(new C0069aa(1));
        if (fileArrListFiles == null) {
            return arrayList;
        }
        Arrays.sort(fileArrListFiles, new C0230em(i));
        for (File file : fileArrListFiles) {
            String name = file.getName();
            try {
                Ub ub = new Ub(new File(file, "/converted.dex.conf"), false);
                if (ub.c() != null) {
                    name = ub.c();
                }
            } catch (Throwable unused) {
            }
            arrayList.add(new String[]{name, file.getAbsolutePath()});
        }
        return arrayList;
    }

    private void loadMIDlet() throws Exception {
        loadMIDlet(this.microLoader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SlotCell newCell(final int i) {
        SlotCell slotCell = new SlotCell(this, i, new R2(14, this));
        slotCell.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: gm
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                MicroActivity.lambda$newCell$2(i, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
        int size = this.cells.size();
        while (size > 0 && this.cells.get(size - 1).slot > i) {
            size--;
        }
        this.cells.add(size, slotCell);
        return slotCell;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int nextFreeSlot() {
        for (int i = 0; i < 100; i++) {
            if (cellOf(i) == null) {
                return i;
            }
        }
        return -1;
    }

    private EditText numField(String str, String str2) {
        EditText editText = new EditText(this);
        editText.setInputType(2);
        editText.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        editText.setHint(str);
        editText.setText(str2);
        return editText;
    }

    private void onSlotFocusChanged() {
        SlotSession slotSession = SlotRegistry.get(SlotRegistry.getFocusedSlot());
        if (slotSession != null) {
            SlotRegistry.bind(slotSession);
            if (slotSession.microLoader != null) {
                this.menuKey = slotSession.microLoader.getMenuKeyCode();
            }
        } else {
            D0 d0 = this.binding;
            if (d0 != null) {
                d0.c.setVisibility(false);
            }
        }
        this.current = slotSession != null ? slotSession.current : null;
        attachFocusedVk();
        Iterator<SlotSession> it = SlotRegistry.all().iterator();
        while (it.hasNext()) {
            SlotSession next = it.next();
            if (next.current instanceof Canvas) {
                Canvas canvas = (Canvas) next.current;
                canvas.setSharedOverlayFocused(next == slotSession);
                if (next == slotSession) {
                    canvas.requestFullRepaint();
                }
            }
        }
        SlotTabBar slotTabBar = this.tabBar;
        if (slotTabBar != null) {
            slotTabBar.refresh(tabLabels(), positionOf(SlotRegistry.getFocusedSlot()));
        }
        invalidateOptionsMenu();
    }

    private static int parseIntSafe(String str, int i) {
        try {
            return Integer.parseInt(str.trim());
        } catch (Exception unused) {
            return i;
        }
    }

    private int positionOf(int i) {
        for (int i2 = 0; i2 < this.cells.size(); i2++) {
            if (this.cells.get(i2).slot == i) {
                return i2;
            }
        }
        return -1;
    }

    private static void removeDeadSessions() {
        for (SlotSession slotSession : SlotRegistry.all()) {
            if (!isRestorableSession(slotSession)) {
                slotSession.shutdownResources();
                SlotRegistry.remove(slotSession);
            }
        }
    }

    private void restoreRunningRuntime(SlotSession slotSession) {
        this.microLoader = slotSession.microLoader;
        this.profileScreenWidth = Displayable.getVirtualWidth();
        this.profileScreenHeight = Displayable.getVirtualHeight();
        SlotSession slotSessionFocused = SlotRegistry.focused();
        if (!isRestorableSession(slotSessionFocused) || cellOf(slotSessionFocused.slot) == null) {
            SlotRegistry.setFocusedSlot(slotSession.slot);
        } else {
            slotSession = slotSessionFocused;
        }
        for (SlotSession slotSession2 : SlotRegistry.all()) {
            SlotCell slotCellCellOf = cellOf(slotSession2.slot);
            if (isRestorableSession(slotSession2) && slotCellCellOf != null) {
                slotCellCellOf.clearPlaceholder();
                slotSession2.container = slotCellCellOf;
                Displayable displayable = slotSession2.current;
                if (displayable != null) {
                    setCurrent(slotSession2, displayable);
                }
            }
        }
        SlotRegistry.bind(slotSession);
        this.current = slotSession.current;
        VirtualKeyboard virtualKeyboardFocusedKeyboard = focusedKeyboard();
        int orientation = this.microLoader.getOrientation();
        if (virtualKeyboardFocusedKeyboard != null) {
            virtualKeyboardFocusedKeyboard.setView(this.binding.c);
            this.binding.c.addLayer(virtualKeyboardFocusedKeyboard);
            if (virtualKeyboardFocusedKeyboard.isPhone()) {
                orientation = 2;
            }
        }
        showFocusedSlot();
        setOrientation(orientation);
        this.menuKey = this.microLoader.getMenuKeyCode();
        this.inputMethodManager = (InputMethodManager) getSystemService("input_method");
        onSlotFocusChanged();
    }

    private void resumePendingTreoAfterOverlay() {
        if (this.pendingTreoAfterOverlay) {
            this.pendingTreoAfterOverlay = false;
            if (hasOverlayPermission()) {
                R4.b(this);
                if (!C0913xo.b(this)) {
                    startToggleAfterRuntimePerms();
                } else {
                    this.pendingToggleStartAfterNotification = true;
                    C0913xo.c(this);
                }
            }
        }
    }

    private void saveLog() {
        try {
            Vi.v();
            Toast.makeText(this, 2131820773, 0).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, 2131820732, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectSlot(int i) {
        if (cellOf(i) == null || SlotRegistry.getFocusedSlot() == i) {
            return;
        }
        SlotRegistry.setFocusedSlot(i);
        showFocusedSlot();
        onSlotFocusChanged();
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void setOrientation(int i) {
        if (i == 1) {
            setRequestedOrientation(10);
            return;
        }
        if (i == 2) {
            setRequestedOrientation(7);
        } else if (i != 3) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAddSlotsDialog() {
        int i = 3;
        int size = 100 - this.cells.size();
        if (size <= 0) {
            Toast.makeText(this, getString(2131821039, 100), 0).show();
            return;
        }
        EditText editText = new EditText(this);
        editText.setInputType(2);
        editText.setSingleLine(true);
        editText.setText(String.valueOf(Math.min(3, size)));
        editText.setSelectAllOnFocus(true);
        int i2 = (int) (getResources().getDisplayMetrics().density * 20.0f);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setPadding(i2, 0, i2, 0);
        frameLayout.addView(editText, new FrameLayout.LayoutParams(-1, -2));
        d.a aVar = new d.a(this);
        aVar.h(2131821030);
        aVar.a.g = getString(2131821028, 100);
        aVar.i(frameLayout);
        aVar.d(R.string.cancel, null);
        aVar.f(2131821029, new W4(this, i, editText));
        aVar.j();
    }

    private void showAutoStopDialog() {
        float f = getResources().getDisplayMetrics().density;
        int i = (int) (16.0f * f);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(i, i / 2, i, 0);
        AppCompatCheckBox appCompatCheckBox = new AppCompatCheckBox(this, null);
        appCompatCheckBox.setText(2131820658);
        Handler handler = I3.a;
        appCompatCheckBox.setChecked(androidx.preference.e.a(getApplicationContext()).getBoolean("pref_auto_stop_enabled", false));
        linearLayout.addView(appCompatCheckBox);
        TextView textView = new TextView(this);
        textView.setText(2131820660);
        textView.setTextSize(12.0f);
        int i2 = (int) (12.0f * f);
        textView.setPadding(0, (int) (4.0f * f), 0, i2);
        textView.setAlpha(0.7f);
        linearLayout.addView(textView);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        EditText editTextNumField = numField(getString(2131820661), String.valueOf(androidx.preference.e.a(getApplicationContext()).getInt("pref_auto_stop_hours", 0)));
        EditText editTextNumField2 = numField(getString(2131820663), String.valueOf(androidx.preference.e.a(getApplicationContext()).getInt("pref_auto_stop_minutes", 0)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMargins(0, 0, (int) (f * 8.0f), 0);
        linearLayout2.addView(editTextNumField, layoutParams);
        linearLayout2.addView(editTextNumField2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(linearLayout2);
        TextView textView2 = new TextView(this);
        textView2.setText(2131820655);
        textView2.setTextSize(13.0f);
        textView2.setPadding(0, i2, 0, 0);
        textView2.setAlpha(0.85f);
        linearLayout.addView(textView2);
        d.a aVar = new d.a(this);
        aVar.h(2131820656);
        aVar.i(linearLayout);
        aVar.f(R.string.ok, new Wl(this, editTextNumField, editTextNumField2, appCompatCheckBox, 1));
        aVar.d(R.string.cancel, null);
        aVar.j();
    }

    private void showFocusedSlot() {
        applyProfileVirtualSize();
        SlotCell slotCellCellOf = cellOf(SlotRegistry.getFocusedSlot());
        if (slotCellCellOf == null && !this.cells.isEmpty()) {
            slotCellCellOf = (SlotCell) V0.n(this.cells, 1);
            SlotRegistry.setFocusedSlot(slotCellCellOf.slot);
        }
        int iPositionOf = slotCellCellOf == null ? -1 : positionOf(slotCellCellOf.slot);
        if (this.slotHost.getChildCount() == 1 && this.slotHost.getChildAt(0) == slotCellCellOf) {
            this.tabBar.refresh(tabLabels(), iPositionOf);
            return;
        }
        this.slotHost.removeAllViews();
        if (slotCellCellOf != null) {
            ViewGroup viewGroup = (ViewGroup) slotCellCellOf.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(slotCellCellOf);
            }
            this.slotHost.addView(slotCellCellOf, new LinearLayout.LayoutParams(-1, -1));
        }
        this.tabBar.refresh(tabLabels(), iPositionOf);
    }

    private void showHideButtonDialog() {
        VirtualKeyboard virtualKeyboardFocusedKeyboard = focusedKeyboard();
        boolean[] keysVisibility = virtualKeyboardFocusedKeyboard.getKeysVisibility();
        boolean[] zArr = (boolean[]) keysVisibility.clone();
        d.a aVar = new d.a(this);
        aVar.h(2131820756);
        String[] keyNames = virtualKeyboardFocusedKeyboard.getKeyNames();
        DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener = new DialogInterface.OnMultiChoiceClickListener() { // from class: im
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
                MicroActivity.lambda$showHideButtonDialog$23(dialogInterface, i, z);
            }
        };
        AlertController.b bVar = aVar.a;
        bVar.r = keyNames;
        bVar.A = onMultiChoiceClickListener;
        bVar.w = zArr;
        bVar.x = true;
        aVar.f(R.string.ok, new Wl(this, keysVisibility, zArr, virtualKeyboardFocusedKeyboard, 0));
        aVar.j();
    }

    private void showLimitFpsDialog() {
        EditText editText = new EditText(this);
        editText.setHint(2131821075);
        editText.setInputType(2);
        editText.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        float f = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int i = (int) (20.0f * f);
        layoutParams.setMargins(i, 0, i, 0);
        linearLayout.addView(editText, layoutParams);
        int i2 = (int) (16.0f * f);
        int i3 = (int) (f * 8.0f);
        editText.setPadding(i3, i2, i3, i2);
        d.a aVar = new d.a(this);
        aVar.h(2131820563);
        aVar.i(linearLayout);
        aVar.f(R.string.ok, new DialogInterfaceOnClickListenerC0105b3(this, 6, editText));
        aVar.d(R.string.cancel, null);
        Xl xl = new Xl(this, 1);
        AlertController.b bVar = aVar.a;
        bVar.l = bVar.a.getText(2131821005);
        bVar.m = xl;
        aVar.j();
    }

    private void showMidletDialog(String[] strArr, String[] strArr2, MicroLoader microLoader, SlotSession slotSession) {
        d.a aVar = new d.a(this);
        aVar.h(2131821019);
        aVar.b(strArr, new Wl(strArr2, strArr, slotSession, microLoader, 2));
        aVar.a.o = new DialogInterfaceOnCancelListenerC0338hm(0);
        aVar.j();
    }

    private void showSaveVkAlert(boolean z) {
        d.a aVar = new d.a(this);
        aVar.h(2131820546);
        aVar.c(2131820990);
        aVar.d(R.string.no, null);
        d dVarA = aVar.a();
        VirtualKeyboard virtualKeyboardFocusedKeyboard = focusedKeyboard();
        boolean zIsPhone = virtualKeyboardFocusedKeyboard.isPhone();
        AlertController alertController = dVarA.f;
        if (zIsPhone) {
            AppCompatCheckBox appCompatCheckBox = new AppCompatCheckBox(this, null);
            appCompatCheckBox.setText(2131820924);
            appCompatCheckBox.setChecked(z);
            TypedValue typedValue = new TypedValue();
            getTheme().resolveAttribute(2130968962, typedValue, true);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(typedValue.resourceId);
            int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(2131165221);
            alertController.h = appCompatCheckBox;
            alertController.i = 0;
            alertController.n = true;
            alertController.j = dimensionPixelOffset;
            alertController.k = dimensionPixelOffset2;
            alertController.l = dimensionPixelOffset;
            alertController.m = 0;
            alertController.d(-1, getText(R.string.yes), new DialogInterfaceOnClickListenerC0105b3(appCompatCheckBox, 5, virtualKeyboardFocusedKeyboard));
        } else {
            alertController.d(-1, getText(R.string.yes), new Xl(this, 0));
        }
        dVarA.show();
    }

    private void showSetLayoutDialog() {
        VirtualKeyboard virtualKeyboardFocusedKeyboard = focusedKeyboard();
        d.a aVar = new d.a(this);
        aVar.h(2131820769);
        int layout = virtualKeyboardFocusedKeyboard.getLayout();
        AlertController.b bVar = aVar.a;
        bVar.r = bVar.a.getResources().getTextArray(2130903042);
        bVar.t = null;
        bVar.z = layout;
        bVar.y = true;
        aVar.f(R.string.ok, new W4(this, 2, virtualKeyboardFocusedKeyboard));
        aVar.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSlotGamePicker(final int i) {
        final ArrayList<String[]> arrayListListInstalledApps = listInstalledApps();
        if (arrayListListInstalledApps.isEmpty()) {
            Toast.makeText(this, 2131821040, 0).show();
            return;
        }
        String[] strArr = new String[arrayListListInstalledApps.size()];
        for (int i2 = 0; i2 < arrayListListInstalledApps.size(); i2++) {
            strArr[i2] = arrayListListInstalledApps.get(i2)[0];
        }
        d.a aVar = new d.a(this);
        aVar.a.e = getString(2131821041, Integer.valueOf(i + 1));
        aVar.b(strArr, new DialogInterface.OnClickListener() { // from class: Yl
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.b.lambda$showSlotGamePicker$7(arrayListListInstalledApps, i, dialogInterface, i3);
            }
        });
        aVar.d(R.string.cancel, null);
        aVar.j();
    }

    private void showSystemUI() {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(0);
        } else {
            getWindow().clearFlags(1024);
        }
    }

    private void startStickyTreoIfNeeded() {
        if (!androidx.preference.e.a(getApplicationContext()).getBoolean("pref_treo_sticky_on", true) || Fw.b().c()) {
            return;
        }
        this.binding.a.post(new V4(15, this));
    }

    private void startToggleAfterRuntimePerms() {
        Fw.e(this, true);
        invalidateOptionsMenu();
        C0913xo.a(this, new Zl(this, 0));
    }

    private void startTreoAfterRuntimePerms(Tg tg) {
        Fw.e(this, true);
        invalidateOptionsMenu();
        C0913xo.a(this, new RunnableC0459l1(this, 15, tg));
    }

    private int[] tabLabels() {
        int[] iArr = new int[this.cells.size()];
        for (int i = 0; i < this.cells.size(); i++) {
            iArr[i] = this.cells.get(i).slot + 1;
        }
        return iArr;
    }

    @SuppressLint({"CheckResult"})
    private void takeScreenshot() {
        focusedLoader().takeScreenshot((Canvas) this.current, new Ws<String>() { // from class: javax.microedition.shell.MicroActivity.3
            @Override // defpackage.Ws
            public void onError(Throwable th) {
                th.printStackTrace();
                Toast.makeText(MicroActivity.this, 2131820732, 0).show();
            }

            @Override // defpackage.Ws
            public void onSuccess(String str) {
                Toast.makeText(MicroActivity.this, MicroActivity.this.getString(2131821013) + " " + str, 1).show();
            }

            @Override // defpackage.Ws
            public void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
            }
        });
    }

    private void toggleHeadless() {
        boolean z = !C0509mf.a;
        C0509mf.a = z;
        invalidateOptionsMenu();
        Toast.makeText(this, z ? 2131820752 : 2131820751, 0).show();
    }

    private void toggleTreo() {
        if (!androidx.preference.e.a(getApplicationContext()).getBoolean("pref_treo_sticky_on", true)) {
            if (!C0913xo.b(this)) {
                startToggleAfterRuntimePerms();
                return;
            } else {
                this.pendingToggleStartAfterNotification = true;
                C0913xo.c(this);
                return;
            }
        }
        Fw fwB = Fw.b();
        fwB.getClass();
        Fw.e(this, false);
        fwB.g(this);
        invalidateOptionsMenu();
        Toast.makeText(this, 2131821073, 0).show();
    }

    @Override // androidx.appcompat.app.e, defpackage.M9, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 82) {
            SlotSession slotSessionFocused = SlotRegistry.focused();
            FrameLayout frameLayout = (slotSessionFocused == null || slotSessionFocused.container == null) ? this.binding.b : slotSessionFocused.container;
            if ((this.current instanceof Canvas) && frameLayout.dispatchKeyEvent(keyEvent)) {
                return true;
            }
            if (keyEvent.getAction() == 0) {
                if (keyEvent.getRepeatCount() == 0) {
                    keyEvent.startTracking();
                    return true;
                }
                if (keyEvent.isLongPress()) {
                    return onKeyLongPress(keyEvent.getKeyCode(), keyEvent);
                }
            } else if (keyEvent.getAction() == 1) {
                return onKeyUp(keyEvent.getKeyCode(), keyEvent);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public String getAppName() {
        return this.appName;
    }

    public Displayable getCurrent() {
        return this.current;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void lockNightMode() {
        if ((getResources().getConfiguration().uiMode & 48) == 32) {
            T1.A(2);
        } else {
            T1.A(1);
        }
    }

    @Override // defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 42820 && Build.VERSION.SDK_INT >= 23 && Settings.canDrawOverlays(this)) {
            R4.b(this);
            Q4.b(this);
        }
        ContextHolder.notifyOnActivityResult(i, i2, intent);
    }

    @Override // androidx.appcompat.app.e, defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.slotHost != null) {
            showFocusedSlot();
        }
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        Displayable displayable = this.current;
        if (displayable instanceof Form) {
            ((Form) displayable).contextMenuItemSelected(menuItem);
        } else if (displayable instanceof List) {
            ((List) this.current).contextMenuItemSelected(menuItem, ((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position);
        }
        return super.onContextItemSelected(menuItem);
    }

    @Override // defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public void onCreate(Bundle bundle) {
        SlotSession slotSessionCreate;
        int i = 1;
        lockNightMode();
        super.onCreate(bundle);
        MicroActivity activity = ContextHolder.getActivity();
        if (activity != null && activity != this && !activity.isFinishing()) {
            activity.finish();
        }
        ContextHolder.setCurrentActivity(this);
        View viewInflate = getLayoutInflater().inflate(2131492896, (ViewGroup) null, false);
        int i2 = 2131296491;
        FrameLayout frameLayout = (FrameLayout) Vi.f(2131296491, viewInflate);
        if (frameLayout != null) {
            FrameLayout frameLayout2 = (FrameLayout) viewInflate;
            OverlayView overlayView = (OverlayView) Vi.f(2131296721, viewInflate);
            if (overlayView != null) {
                Toolbar toolbar = (Toolbar) Vi.f(2131296905, viewInflate);
                if (toolbar == null) {
                    i2 = 2131296905;
                } else {
                    if (((LinearLayout) Vi.f(2131296936, viewInflate)) != null) {
                        this.binding = new D0(frameLayout2, frameLayout, overlayView, toolbar);
                        setContentView(frameLayout2);
                        setSupportActionBar(this.binding.d);
                        Fx.M(frameLayout2, new C0195dm(this, i));
                        SharedPreferences sharedPreferencesA = androidx.preference.e.a(getApplicationContext());
                        this.actionBarEnabled = sharedPreferencesA.getBoolean("pref_actionbar_switch", false);
                        this.statusBarEnabled = sharedPreferencesA.getBoolean("pref_statusbar_switch", false);
                        if (sharedPreferencesA.getBoolean("pref_add_cutout_area", false) && Build.VERSION.SDK_INT >= 28) {
                            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
                        }
                        if (sharedPreferencesA.getBoolean("pref_wakelock_switch", false)) {
                            getWindow().addFlags(128);
                        }
                        ContextHolder.setVibration(sharedPreferencesA.getBoolean("pref_vibration_switch", true));
                        Canvas.setScreenshotRawMode(sharedPreferencesA.getBoolean("pref_screenshot_switch", false));
                        C0509mf.a = false;
                        Handler handler = Bl.a;
                        Bl.e = getSharedPreferences(androidx.preference.e.b(this), 0).getBoolean("pref_auto_clean", true);
                        Intent intent = getIntent();
                        this.appName = intent.getStringExtra("midletName");
                        Uri data = intent.getData();
                        if (data == null) {
                            showErrorDialog("Invalid intent: app path is null");
                            return;
                        }
                        this.appPath = data.toString();
                        SessionProbe.register(getApplicationContext());
                        SlotSession slotSessionFindRestorableSession = findRestorableSession();
                        boolean z = slotSessionFindRestorableSession != null;
                        if (!z && intent.getBooleanExtra("restoreOnly", false)) {
                            startActivity(new Intent(this, (Class<?>) GameBootActivity.class));
                            finish();
                            return;
                        }
                        if (z) {
                            this.appPath = slotSessionFindRestorableSession.getAppPath();
                            this.appName = slotSessionFindRestorableSession.getAppName();
                            SlotRegistry.bind(slotSessionFindRestorableSession);
                            slotSessionCreate = SlotRegistry.get(0);
                        } else {
                            removeDeadSessions();
                            slotSessionCreate = SlotRegistry.create(0);
                            slotSessionCreate.initializeApp(this.appPath, this.appName);
                            SlotRegistry.bind(slotSessionCreate);
                        }
                        String stringExtra = intent.getStringExtra("startArguments");
                        if (!z && stringExtra != null) {
                            MidletSystem.setProperty("com.nokia.mid.cmdline", stringExtra);
                            for (String str : stringExtra.split(";")) {
                                if (str.length() != 0) {
                                    if (str.contains("=")) {
                                        int iIndexOf = str.indexOf(61);
                                        MidletSystem.setProperty(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
                                    } else {
                                        MidletSystem.setProperty(str, "");
                                    }
                                }
                            }
                        }
                        if (!z) {
                            MidletSystem.setProperty("com.nokia.mid.cmdline.instance", "1");
                        }
                        String str2 = this.appName;
                        String str3 = this.appPath;
                        if (!TextUtils.isEmpty(str3)) {
                            R4.c(this).edit().putString("pref_bubble_last_game_path", str3).putString("pref_bubble_last_game_name", str2 != null ? str2 : "").apply();
                        }
                        SlotRegistry.bind(z ? slotSessionFindRestorableSession : slotSessionCreate);
                        LinearLayout linearLayout = new LinearLayout(this);
                        this.slotHost = linearLayout;
                        linearLayout.setOrientation(1);
                        this.tabBar = new SlotTabBar(this, this.tabBarListener);
                        int iHeightPx = SlotTabBar.heightPx(this);
                        Canvas.setTabBarHeight(iHeightPx);
                        LinearLayout linearLayout2 = new LinearLayout(this);
                        linearLayout2.setOrientation(1);
                        linearLayout2.addView(this.tabBar, new LinearLayout.LayoutParams(-1, iHeightPx));
                        linearLayout2.addView(this.slotHost, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                        this.binding.b.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
                        int iHighestRestorableSlot = z ? highestRestorableSlot() + 1 : 1;
                        SlotRegistry.setMultiSlot(iHighestRestorableSlot > 1);
                        for (int i3 = 0; i3 < iHighestRestorableSlot; i3++) {
                            newCell(i3);
                        }
                        if (!z) {
                            SlotCell slotCell = this.cells.get(0);
                            slotCell.clearPlaceholder();
                            slotSessionCreate.container = slotCell;
                        }
                        showFocusedSlot();
                        if (z) {
                            restoreRunningRuntime(slotSessionFindRestorableSession);
                            startStickyTreoIfNeeded();
                            return;
                        }
                        MicroLoader microLoader = new MicroLoader(this, this.appPath);
                        this.microLoader = microLoader;
                        slotSessionCreate.microLoader = microLoader;
                        if (!this.microLoader.init()) {
                            X9.d(this, this.appName, this.appPath, true, stringExtra);
                            finish();
                            return;
                        }
                        this.microLoader.applyConfiguration();
                        this.profileScreenWidth = Displayable.getVirtualWidth();
                        this.profileScreenHeight = Displayable.getVirtualHeight();
                        VirtualKeyboard virtualKeyboardFocusedKeyboard = focusedKeyboard();
                        int orientation = this.microLoader.getOrientation();
                        if (virtualKeyboardFocusedKeyboard != null) {
                            virtualKeyboardFocusedKeyboard.setView(this.binding.c);
                            this.binding.c.addLayer(virtualKeyboardFocusedKeyboard);
                            if (virtualKeyboardFocusedKeyboard.isPhone()) {
                                orientation = 2;
                            }
                        }
                        showFocusedSlot();
                        setOrientation(orientation);
                        this.menuKey = this.microLoader.getMenuKeyCode();
                        this.inputMethodManager = (InputMethodManager) getSystemService("input_method");
                        try {
                            loadMIDlet();
                        } catch (Exception e) {
                            e.printStackTrace();
                            showErrorDialog(e.toString());
                        }
                        startStickyTreoIfNeeded();
                        return;
                    }
                    i2 = 2131296936;
                }
            } else {
                i2 = 2131296721;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return false;
    }

    @Override // androidx.appcompat.app.e, defpackage.ActivityC0868wf, android.app.Activity
    public void onDestroy() {
        LinearLayout linearLayout = this.slotHost;
        if (linearLayout != null) {
            linearLayout.removeCallbacks(this.addOneSlot);
        }
        this.binding = null;
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.e, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 82) {
            return false;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        if (i != this.menuKey && i != 4 && i != 82) {
            return super.onKeyLongPress(i, keyEvent);
        }
        showExitConfirmation();
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if ((i == this.menuKey || i == 4 || i == 82) && (keyEvent.getFlags() & 160) == 0) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 2131296329) {
            showExitConfirmation();
        } else if (itemId == 2131296340) {
            hideAndTreo();
        } else if (itemId == 2131296371) {
            toggleTreo();
        } else if (itemId == 2131296362) {
            saveLog();
        } else if (itemId == 2131296309) {
            boolean z = !menuItem.isChecked();
            menuItem.setChecked(z);
            Bl.e = z;
            androidx.preference.e.a(this).edit().putBoolean("pref_auto_clean", z).apply();
            Toast.makeText(this, z ? 2131820654 : 2131820653, 0).show();
        } else if (itemId == 2131296350) {
            int i = Cl.a;
            synchronized (Cl.class) {
            }
            Toast.makeText(this, 2131820820, 0).show();
        } else if (itemId == 2131296357) {
            new ProxyDialog(this).showProxyList();
        } else if (itemId == 2131296358) {
            new ProxyDialog(this).showAssign();
        } else {
            if (itemId == 2131296349) {
                if (menuItem.isChecked()) {
                    VirtualKeyboard virtualKeyboardFocusedKeyboard = focusedKeyboard();
                    setOrientation((virtualKeyboardFocusedKeyboard == null || !virtualKeyboardFocusedKeyboard.isPhone()) ? focusedLoader().getOrientation() : 2);
                    menuItem.setChecked(false);
                } else {
                    menuItem.setChecked(true);
                    setRequestedOrientation(14);
                }
            } else if (itemId == 2131296342) {
                this.inputMethodManager.toggleSoftInputFromWindow(this.binding.b.getWindowToken(), 2, 0);
            } else if (itemId == 2131296369) {
                takeScreenshot();
            } else if (itemId == 2131296335) {
                focusedLoader().setLimitFps(0);
            } else if (itemId == 2131296331) {
                focusedLoader().setLimitFps(20);
            } else if (itemId == 2131296332) {
                focusedLoader().setLimitFps(30);
            } else if (itemId == 2131296333) {
                focusedLoader().setLimitFps(60);
            } else if (itemId == 2131296330) {
                focusedLoader().setLimitFps(120);
            } else if (itemId == 2131296334) {
                showLimitFpsDialog();
            } else if (focusedKeyboard() != null) {
                handleVkOptions(itemId);
            }
        }
        return true;
    }

    @Override // defpackage.ActivityC0868wf, android.app.Activity
    public void onPause() {
        this.visible = false;
        hideSoftInput();
        if (!Fw.b().c()) {
            MidletThread.pauseApp();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        return false;
    }

    @Override // defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z = false;
        if (i == 42819) {
            Tg tg = this.pendingHideAfterNotification;
            if (tg != null) {
                this.pendingHideAfterNotification = null;
                startTreoAfterRuntimePerms(tg);
                return;
            } else if (this.pendingToggleStartAfterNotification) {
                this.pendingToggleStartAfterNotification = false;
                startToggleAfterRuntimePerms();
                return;
            }
        }
        if (i == 1) {
            Object obj = LocationProviderImpl.permissionLock;
            synchronized (obj) {
                obj.notify();
            }
            if (iArr.length > 0 && iArr[0] == 0) {
                z = true;
            }
            LocationProviderImpl.permissionResult = z;
        }
    }

    @Override // defpackage.ActivityC0868wf, android.app.Activity
    public void onResume() {
        super.onResume();
        this.visible = true;
        if (!Fw.b().c()) {
            Tg.NINJA.c(getApplicationContext());
        } else if (Q4.a) {
            Q4.a(this);
        }
        MidletThread.resumeApp();
        resumePendingTreoAfterOverlay();
        try {
            Displayable displayable = this.current;
            if (displayable instanceof Canvas) {
                ((Canvas) displayable).forceFlushToScreen();
            }
        } catch (Throwable unused) {
        }
        try {
            Handler handler = I3.a;
            if (androidx.preference.e.a(getApplicationContext()).getBoolean("pref_auto_stop_enabled", false) && I3.b == null) {
                I3.a(this);
            }
        } catch (Throwable unused2) {
        }
    }

    public void onSlotClosed(final int i, VirtualKeyboard virtualKeyboard) {
        D0 d0 = this.binding;
        if (d0 != null && virtualKeyboard != null) {
            d0.c.removeLayer(virtualKeyboard);
        }
        SlotCell slotCellCellOf = cellOf(i);
        if (slotCellCellOf != null) {
            slotCellCellOf.removeAllViews();
            if (this.cells.size() > 1) {
                this.cells.remove(slotCellCellOf);
            } else {
                slotCellCellOf.showPlaceholder();
            }
        }
        if (this.cells.size() <= 1) {
            SlotRegistry.setMultiSlot(false);
        }
        if (SlotRegistry.getFocusedSlot() == i) {
            SlotSession slotSession = SlotRegistry.all().isEmpty() ? null : SlotRegistry.all().get(0);
            if (slotSession != null) {
                SlotRegistry.setFocusedSlot(slotSession.slot);
            } else {
                if (!this.cells.isEmpty()) {
                    SlotRegistry.setFocusedSlot(this.cells.get(0).slot);
                }
                this.current = null;
            }
        }
        showFocusedSlot();
        onSlotFocusChanged();
        invalidateOptionsMenu();
        if (Bl.e) {
            Handler handler = Bl.a;
            H3 h3 = Bl.b;
            handler.removeCallbacks(h3);
            handler.postDelayed(h3, 1500L);
        }
        this.slotHost.postDelayed(new Runnable() { // from class: cm
            @Override // java.lang.Runnable
            public final void run() {
                MicroActivity.lambda$onSlotClosed$8(i);
            }
        }, 6000L);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT < 19) {
            return;
        }
        boolean z2 = this.current instanceof Canvas;
        hideSystemUI();
    }

    @Override // androidx.appcompat.app.e, android.app.Activity
    public void openOptionsMenu() {
        if (!this.actionBarEnabled && Build.VERSION.SDK_INT >= 19 && (this.current instanceof Canvas)) {
            showSystemUI();
        }
        super.openOptionsMenu();
    }

    public void setCurrent(Displayable displayable) {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent == null) {
            slotSessionCurrent = SlotRegistry.get(0);
        }
        setCurrent(slotSessionCurrent, displayable);
    }

    public void showErrorDialog(String str) {
        d.a aVar = new d.a(this);
        AlertController.b bVar = aVar.a;
        bVar.c = R.drawable.ic_dialog_alert;
        aVar.h(2131820732);
        bVar.g = str;
        aVar.f(R.string.ok, new DialogInterface.OnClickListener() { // from class: am
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MidletThread.notifyDestroyed();
            }
        });
        bVar.o = new DialogInterface.OnCancelListener() { // from class: bm
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                MidletThread.notifyDestroyed();
            }
        };
        aVar.j();
    }

    public void showExitConfirmation() {
        d.a aVar = new d.a(this);
        aVar.h(2131820546);
        aVar.c(2131820547);
        aVar.f(R.string.ok, new DialogInterfaceOnClickListenerC0279g(2, this));
        aVar.d(R.string.cancel, null);
        aVar.a().show();
    }

    private void loadMIDlet(MicroLoader microLoader) throws Exception {
        LinkedHashMap<String, String> linkedHashMapLoadMIDletList = microLoader.loadMIDletList();
        int size = linkedHashMapLoadMIDletList.size();
        String[] strArr = (String[]) linkedHashMapLoadMIDletList.values().toArray(new String[0]);
        String[] strArr2 = (String[]) linkedHashMapLoadMIDletList.keySet().toArray(new String[0]);
        if (size == 0) {
            throw new Exception("No MIDlets found");
        }
        if (size != 1) {
            showMidletDialog(strArr, strArr2, microLoader, SlotRegistry.current());
        } else {
            MidletThread.create(microLoader, strArr2[0]);
            MidletThread.resumeApp();
        }
    }

    public void setCurrent(SlotSession slotSession, Displayable displayable) {
        if (slotSession == null) {
            return;
        }
        ViewHandler.postEvent(new SetCurrentEvent(slotSession, slotSession.current, displayable));
        slotSession.current = displayable;
        if (slotSession.slot == SlotRegistry.getFocusedSlot()) {
            this.current = displayable;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showHideButtonDialog$23(DialogInterface dialogInterface, int i, boolean z) {
    }
}
