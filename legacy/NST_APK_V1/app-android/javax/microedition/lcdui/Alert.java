package javax.microedition.lcdui;

import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import defpackage.X0;
import java.util.Arrays;
import javax.microedition.lcdui.event.SimpleEvent;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Alert extends Screen implements DialogInterface.OnClickListener {
    public static final int FOREVER = -2;
    private androidx.appcompat.app.d alertDialog;
    private Command[] commands;
    private Image image;
    private Gauge indicator;
    private final SimpleEvent msgCommandsChanged;
    private final SimpleEvent msgSetImage;
    private final SimpleEvent msgSetString;
    private int negative;
    private int neutral;
    private Displayable nextDisplayable;
    private int positive;
    private String text;
    private int timeout;
    private AlertType type;
    public static final Command DISMISS_COMMAND = new Command("", 4, 0);
    private static final AlertCommandListener DEFAULT_LISTENER = new AlertCommandListener();

    public static class AlertCommandListener implements CommandListener {
        private AlertCommandListener() {
        }

        @Override // javax.microedition.lcdui.CommandListener
        public void commandAction(Command command, Displayable displayable) {
            ((Alert) displayable).dismiss();
        }
    }

    public Alert(String str) {
        this(str, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareDialog$0(DialogInterface dialogInterface) {
        if (countCommands() == 1) {
            Command command = getCommands()[0];
            Command command2 = DISMISS_COMMAND;
            if (command != command2 || this.listener == null) {
                return;
            }
            fireCommandAction(command2);
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void addCommand(Command command) {
        Command command2 = DISMISS_COMMAND;
        if (command != command2) {
            super.addCommand(command);
            super.removeCommand(command2);
            if (this.alertDialog != null) {
                ViewHandler.postEvent(this.msgCommandsChanged);
            }
        }
    }

    @Override // javax.microedition.lcdui.Screen, javax.microedition.lcdui.Displayable
    public void clearDisplayableView() {
        androidx.appcompat.app.d dVar = this.alertDialog;
        if (dVar != null) {
            dVar.dismiss();
        }
    }

    public void dismiss() {
        if (this.alertDialog == null) {
            return;
        }
        Display ownerDisplay = getOwnerDisplay();
        if (ownerDisplay == null) {
            ownerDisplay = Display.getDisplay(null);
        }
        if (ownerDisplay.getCurrent() == this) {
            ownerDisplay.setCurrent(this.nextDisplayable);
        }
        this.nextDisplayable = null;
        this.alertDialog = null;
    }

    public boolean finiteTimeout() {
        return this.timeout > 0 && countCommands() == 1 && getCommands()[0] == DISMISS_COMMAND;
    }

    public int getDefaultTimeout() {
        return -2;
    }

    @Override // javax.microedition.lcdui.Screen, javax.microedition.lcdui.Displayable
    public View getDisplayableView() {
        return null;
    }

    public Image getImage() {
        return this.image;
    }

    public Gauge getIndicator() {
        return this.indicator;
    }

    @Override // javax.microedition.lcdui.Screen
    public View getScreenView() {
        return null;
    }

    public String getString() {
        return this.text;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public AlertType getType() {
        return this.type;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == -3) {
            fireCommandAction(this.commands[this.neutral]);
        } else if (i == -2) {
            fireCommandAction(this.commands[this.negative]);
        } else {
            if (i != -1) {
                return;
            }
            fireCommandAction(this.commands[this.positive]);
        }
    }

    public androidx.appcompat.app.d prepareDialog() {
        Command[] commandArr;
        MicroActivity activity = ContextHolder.getActivity();
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(activity);
        String title = getTitle();
        AlertController.b bVar = aVar.a;
        bVar.e = title;
        bVar.g = getString();
        bVar.p = new X0(0, this);
        if (this.image != null) {
            bVar.d = new BitmapDrawable(activity.getResources(), this.image.getBitmap());
        }
        Gauge gauge = this.indicator;
        if (gauge != null) {
            aVar.i(gauge.getItemContentView());
        }
        Command[] commands = getCommands();
        this.commands = commands;
        Arrays.sort(commands);
        this.positive = -1;
        this.negative = -1;
        this.neutral = -1;
        boolean z = false;
        int i = 0;
        while (true) {
            Command[] commandArr2 = this.commands;
            if (i >= commandArr2.length) {
                break;
            }
            int commandType = commandArr2[i].getCommandType();
            if (this.positive < 0 && commandType == 4) {
                this.positive = i;
            } else if (this.negative < 0 && commandType == 3) {
                this.negative = i;
            } else if (this.neutral < 0) {
                this.neutral = i;
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            commandArr = this.commands;
            if (i2 >= commandArr.length) {
                break;
            }
            int i3 = this.positive;
            if (i3 < 0 && this.negative != i2 && this.neutral != i2) {
                this.positive = i2;
            } else if (this.negative < 0 && i3 != i2 && this.neutral != i2) {
                this.negative = i2;
            }
            i2++;
        }
        int i4 = this.positive;
        if (i4 >= 0) {
            aVar.g(commandArr[i4].getAndroidLabel(), this);
        }
        int i5 = this.negative;
        if (i5 >= 0) {
            aVar.e(this.commands[i5].getAndroidLabel(), this);
        }
        int i6 = this.neutral;
        if (i6 >= 0) {
            bVar.l = this.commands[i6].getAndroidLabel();
            bVar.m = this;
        }
        androidx.appcompat.app.d dVarA = aVar.a();
        this.alertDialog = dVarA;
        if (this.listener == DEFAULT_LISTENER) {
            dVarA.setCancelable(true);
            this.alertDialog.setCanceledOnTouchOutside(true);
        } else {
            Command[] commandArr3 = this.commands;
            if (commandArr3.length == 1 && commandArr3[0] == DISMISS_COMMAND) {
                z = true;
            }
            dVarA.setCanceledOnTouchOutside(z);
        }
        return this.alertDialog;
    }

    @Override // javax.microedition.lcdui.Displayable
    public void removeCommand(Command command) {
        Command command2 = DISMISS_COMMAND;
        if (command != command2) {
            super.removeCommand(command);
            if (countCommands() == 0) {
                if (this.alertDialog != null) {
                    ViewHandler.postEvent(this.msgCommandsChanged);
                }
                super.addCommand(command2);
            }
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void setCommandListener(CommandListener commandListener) {
        if (commandListener == null) {
            commandListener = DEFAULT_LISTENER;
        }
        super.setCommandListener(commandListener);
        if (this.alertDialog != null) {
            ViewHandler.postEvent(this.msgCommandsChanged);
        }
    }

    public void setImage(Image image) {
        this.image = image;
        if (this.alertDialog != null) {
            ViewHandler.postEvent(this.msgSetImage);
        }
    }

    public void setIndicator(Gauge gauge) {
        if (gauge == null) {
            Gauge gauge2 = this.indicator;
            if (gauge2 != null) {
                gauge2.setAlert(null);
            }
        } else {
            if (gauge.isInteractive()) {
                throw new IllegalArgumentException();
            }
            gauge.setAlert(this);
        }
        this.indicator = gauge;
    }

    public void setReturnScreen(Displayable displayable) {
        if (displayable != null && (displayable instanceof Alert)) {
            throw new IllegalArgumentException("Alert cannot return to Alert");
        }
        this.nextDisplayable = displayable;
    }

    public void setString(String str) {
        this.text = str;
        if (this.alertDialog != null) {
            ViewHandler.postEvent(this.msgSetString);
        }
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }

    public void setType(AlertType alertType) {
        this.type = alertType;
    }

    public Alert(String str, String str2, Image image, AlertType alertType) {
        this.msgSetString = new SimpleEvent() { // from class: javax.microedition.lcdui.Alert.1
            @Override // javax.microedition.lcdui.event.Event
            public void process() {
                androidx.appcompat.app.d dVar = Alert.this.alertDialog;
                String str3 = Alert.this.text;
                AlertController alertController = dVar.f;
                alertController.f = str3;
                TextView textView = alertController.F;
                if (textView != null) {
                    textView.setText(str3);
                }
            }
        };
        this.msgSetImage = new SimpleEvent() { // from class: javax.microedition.lcdui.Alert.2
            @Override // javax.microedition.lcdui.event.Event
            public void process() {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(Alert.this.image.getBitmap());
                AlertController alertController = Alert.this.alertDialog.f;
                alertController.C = bitmapDrawable;
                alertController.B = 0;
                ImageView imageView = alertController.D;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    alertController.D.setImageDrawable(bitmapDrawable);
                }
            }
        };
        this.msgCommandsChanged = new SimpleEvent() { // from class: javax.microedition.lcdui.Alert.3
            @Override // javax.microedition.lcdui.event.Event
            public void process() {
                if (Alert.this.listener != Alert.DEFAULT_LISTENER) {
                    Alert.this.alertDialog.setCanceledOnTouchOutside(Alert.this.countCommands() == 1 && Alert.this.getCommands()[0] == Alert.DISMISS_COMMAND);
                } else {
                    Alert.this.alertDialog.setCancelable(true);
                    Alert.this.alertDialog.setCanceledOnTouchOutside(true);
                }
            }
        };
        super.addCommand(DISMISS_COMMAND);
        super.setTitle(str);
        this.text = str2;
        this.image = image;
        this.type = alertType;
        this.timeout = -2;
        setCommandListener(DEFAULT_LISTENER);
    }

    @Override // javax.microedition.lcdui.Screen
    public void clearScreenView() {
    }
}
