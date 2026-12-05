package javax.microedition.lcdui;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.AppCompatCheckBox;
import defpackage.C0568o2;
import defpackage.C0783u2;
import defpackage.V0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import javax.microedition.lcdui.event.SimpleEvent;
import javax.microedition.lcdui.list.CompoundSpinnerAdapter;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ChoiceGroup extends Item implements Choice {
    private CompoundSpinnerAdapter adapter;
    private LinearLayout buttongroup;
    private final ArrayList<CompoundButton> buttons;
    private final CheckListener checklistener;
    private final int choiceType;
    private int fitPolicy;
    private final ArrayList<Image> images;
    private final SimpleEvent msgDeleteAll;
    private final SimpleEvent msgSetSelection;
    private final RadioListener radiolistener;
    private final ArrayList<Boolean> selected;
    private int selectedIndex;
    private Spinner spinner;
    private boolean spinnerInitialized;
    private final SpinnerListener spinnerListener;
    private final ArrayList<String> strings;

    public class CheckListener implements CompoundButton.OnCheckedChangeListener {
        private CheckListener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            int id = compoundButton.getId();
            synchronized (ChoiceGroup.this.selected) {
                if (id >= 0) {
                    try {
                        if (id < ChoiceGroup.this.selected.size()) {
                            ChoiceGroup.this.selected.set(id, Boolean.valueOf(z));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (ChoiceGroup.this.choiceType == 2) {
                ChoiceGroup.this.notifyStateChanged();
            }
        }
    }

    public class RadioListener implements RadioGroup.OnCheckedChangeListener {
        private RadioListener() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            ChoiceGroup.this.selectedIndex = i;
            ChoiceGroup.this.notifyStateChanged();
        }
    }

    public class SpinnerListener implements AdapterView.OnItemSelectedListener {
        private SpinnerListener() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            if (!ChoiceGroup.this.spinnerInitialized) {
                ChoiceGroup.this.spinner.setSelection(ChoiceGroup.this.selectedIndex);
                ChoiceGroup.this.spinnerInitialized = true;
                return;
            }
            synchronized (ChoiceGroup.this.selected) {
                try {
                    if (ChoiceGroup.this.selectedIndex >= 0 && ChoiceGroup.this.selectedIndex < ChoiceGroup.this.selected.size()) {
                        ChoiceGroup.this.selected.set(ChoiceGroup.this.selectedIndex, Boolean.FALSE);
                    }
                    if (i >= 0 && i < ChoiceGroup.this.selected.size()) {
                        ChoiceGroup.this.selected.set(i, Boolean.TRUE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ChoiceGroup.this.selectedIndex = i;
            ChoiceGroup.this.notifyStateChanged();
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
            synchronized (ChoiceGroup.this.selected) {
                try {
                    if (ChoiceGroup.this.selectedIndex >= 0 && ChoiceGroup.this.selectedIndex < ChoiceGroup.this.selected.size()) {
                        ChoiceGroup.this.selected.set(ChoiceGroup.this.selectedIndex, Boolean.FALSE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ChoiceGroup.this.selectedIndex = -1;
            ChoiceGroup.this.notifyStateChanged();
        }
    }

    public ChoiceGroup(String str, int i) {
        this.strings = new ArrayList<>();
        this.images = new ArrayList<>();
        this.buttons = new ArrayList<>();
        this.selected = new ArrayList<>();
        this.selectedIndex = -1;
        this.msgSetSelection = new SimpleEvent() { // from class: javax.microedition.lcdui.ChoiceGroup.1
            @Override // javax.microedition.lcdui.event.Event
            public void process() {
                ChoiceGroup.this.spinner.setSelection(ChoiceGroup.this.selectedIndex);
            }
        };
        this.msgDeleteAll = new SimpleEvent() { // from class: javax.microedition.lcdui.ChoiceGroup.2
            @Override // javax.microedition.lcdui.event.Event
            public void process() {
                if (ChoiceGroup.this.buttongroup != null) {
                    ChoiceGroup.this.buttons.clear();
                    ChoiceGroup.this.buttongroup.removeAllViews();
                } else if (ChoiceGroup.this.spinner != null) {
                    ChoiceGroup.this.adapter.deleteAll();
                }
            }
        };
        this.radiolistener = new RadioListener();
        this.checklistener = new CheckListener();
        this.spinnerListener = new SpinnerListener();
        if (i != 1 && i != 2 && i != 4) {
            throw new IllegalArgumentException(V0.p("choice type ", i, " is not supported"));
        }
        this.choiceType = i;
        this.fitPolicy = 0;
        setLabel(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addButton(int i, String str, Image image, boolean z) {
        MicroActivity activity = ContextHolder.getActivity();
        if (this.buttongroup instanceof RadioGroup) {
            addButton(new RadioButton(activity), i, str, image, z);
        } else {
            addButton(new CheckBox(activity), i, str, image, z);
        }
    }

    private void initButtonGroup() {
        this.buttongroup.setOrientation(1);
        MicroActivity activity = ContextHolder.getActivity();
        int size = this.selected.size();
        int i = 0;
        if (this.buttongroup instanceof RadioGroup) {
            while (i < size) {
                addButton(new C0568o2(activity, null), i, this.strings.get(i), this.images.get(i), this.selected.get(i).booleanValue());
                i++;
            }
            return;
        }
        while (i < size) {
            addButton(new AppCompatCheckBox(activity, null), i, this.strings.get(i), this.images.get(i), this.selected.get(i).booleanValue());
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateButtonIDs(int i) {
        int size = this.buttons.size();
        while (i < size) {
            this.buttons.get(i).setId(i);
            i++;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int append(final String str, final Image image) {
        final int size;
        synchronized (this.selected) {
            try {
                size = this.selected.size();
                final boolean z = size == 0 && this.choiceType != 2;
                this.strings.add(str);
                this.images.add(image);
                this.selected.add(Boolean.valueOf(z));
                if (z) {
                    this.selectedIndex = size;
                    this.selected.set(size, Boolean.TRUE);
                }
                ViewHandler.postEvent(new SimpleEvent() { // from class: javax.microedition.lcdui.ChoiceGroup.3
                    @Override // javax.microedition.lcdui.event.Event
                    public void process() {
                        if (ChoiceGroup.this.buttongroup != null) {
                            ChoiceGroup.this.addButton(size, str, image, z);
                        } else if (ChoiceGroup.this.spinner != null) {
                            ChoiceGroup.this.adapter.add(str, image);
                            if (z) {
                                ChoiceGroup.this.spinner.setSelection(size);
                            }
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
        return size;
    }

    @Override // javax.microedition.lcdui.Item
    public void clearItemContentView() {
        this.buttongroup = null;
        this.buttons.clear();
        this.spinner = null;
        this.adapter = null;
    }

    @Override // javax.microedition.lcdui.Choice
    public void delete(final int i) {
        synchronized (this.selected) {
            try {
                this.strings.remove(i);
                this.images.remove(i);
                this.selected.remove(i);
                if (this.selected.size() == 0) {
                    this.selectedIndex = -1;
                }
                ViewHandler.postEvent(new SimpleEvent() { // from class: javax.microedition.lcdui.ChoiceGroup.4
                    @Override // javax.microedition.lcdui.event.Event
                    public void process() {
                        if (ChoiceGroup.this.buttongroup != null) {
                            ChoiceGroup.this.buttons.remove(i);
                            ChoiceGroup.this.buttongroup.removeViewAt(i);
                            ChoiceGroup.this.updateButtonIDs(i);
                        } else if (ChoiceGroup.this.spinner != null) {
                            ChoiceGroup.this.adapter.delete(i);
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void deleteAll() {
        synchronized (this.selected) {
            this.strings.clear();
            this.images.clear();
            this.selected.clear();
            this.selectedIndex = -1;
            ViewHandler.postEvent(this.msgDeleteAll);
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int getFitPolicy() {
        return this.fitPolicy;
    }

    @Override // javax.microedition.lcdui.Choice
    public Font getFont(int i) {
        return Font.getDefaultFont();
    }

    @Override // javax.microedition.lcdui.Choice
    public Image getImage(int i) {
        return this.images.get(i);
    }

    @Override // javax.microedition.lcdui.Item
    public View getItemContentView() {
        MicroActivity activity = ContextHolder.getActivity();
        int i = this.choiceType;
        if (i == 1) {
            if (this.buttongroup == null) {
                this.buttongroup = new RadioGroup(activity);
                initButtonGroup();
                ((RadioGroup) this.buttongroup).setOnCheckedChangeListener(this.radiolistener);
            }
            return this.buttongroup;
        }
        if (i == 2) {
            if (this.buttongroup == null) {
                this.buttongroup = new LinearLayout(activity);
                initButtonGroup();
            }
            return this.buttongroup;
        }
        if (i != 4) {
            throw new InternalError();
        }
        if (this.spinner == null) {
            this.adapter = new CompoundSpinnerAdapter();
            C0783u2 c0783u2 = new C0783u2(activity, null);
            this.spinner = c0783u2;
            c0783u2.setAdapter((SpinnerAdapter) this.adapter);
            int size = this.selected.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.adapter.add(this.strings.get(i2), this.images.get(i2));
            }
            int i3 = this.selectedIndex;
            if (i3 >= 0 && i3 < this.selected.size()) {
                this.spinner.setSelection(this.selectedIndex);
            }
            this.spinnerInitialized = false;
            this.spinner.setOnItemSelectedListener(this.spinnerListener);
        }
        return this.spinner;
    }

    @Override // javax.microedition.lcdui.Choice
    public int getSelectedFlags(boolean[] zArr) {
        int i;
        synchronized (this.selected) {
            try {
                if (zArr.length < this.selected.size()) {
                    throw new IllegalArgumentException("return array is too short");
                }
                int i2 = 0;
                i = 0;
                for (Boolean bool : this.selected) {
                    if (bool.booleanValue()) {
                        i++;
                    }
                    zArr[i2] = bool.booleanValue();
                    i2++;
                }
                while (i2 < zArr.length) {
                    zArr[i2] = false;
                    i2++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    @Override // javax.microedition.lcdui.Choice
    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // javax.microedition.lcdui.Choice
    public String getString(int i) {
        return this.strings.get(i);
    }

    @Override // javax.microedition.lcdui.Choice
    public void insert(final int i, final String str, final Image image) {
        synchronized (this.selected) {
            try {
                final boolean z = this.selected.size() == 0 && this.choiceType != 2;
                this.strings.add(i, str);
                this.images.add(i, image);
                this.selected.add(i, Boolean.valueOf(z));
                if (z) {
                    this.selectedIndex = i;
                }
                ViewHandler.postEvent(new SimpleEvent() { // from class: javax.microedition.lcdui.ChoiceGroup.5
                    @Override // javax.microedition.lcdui.event.Event
                    public void process() {
                        if (ChoiceGroup.this.buttongroup != null) {
                            ChoiceGroup.this.addButton(i, str, image, z);
                        } else if (ChoiceGroup.this.spinner != null) {
                            ChoiceGroup.this.adapter.insert(i, str, image);
                            if (z) {
                                ChoiceGroup.this.spinner.setSelection(i);
                            }
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public boolean isSelected(int i) {
        boolean zBooleanValue;
        synchronized (this.selected) {
            zBooleanValue = this.selected.get(i).booleanValue();
        }
        return zBooleanValue;
    }

    @Override // javax.microedition.lcdui.Choice
    public void set(final int i, final String str, final Image image) {
        synchronized (this.selected) {
            this.strings.set(i, str);
            this.images.set(i, image);
            ViewHandler.postEvent(new SimpleEvent() { // from class: javax.microedition.lcdui.ChoiceGroup.6
                @Override // javax.microedition.lcdui.event.Event
                public void process() {
                    if (ChoiceGroup.this.buttongroup == null) {
                        if (ChoiceGroup.this.adapter != null) {
                            ChoiceGroup.this.adapter.set(i, str, image);
                        }
                    } else {
                        CompoundButton compoundButton = (CompoundButton) ChoiceGroup.this.buttons.get(i);
                        compoundButton.setText(str);
                        if (image != null) {
                            compoundButton.setCompoundDrawablesWithIntrinsicBounds(new BitmapDrawable(image.getBitmap()), (Drawable) null, (Drawable) null, (Drawable) null);
                        } else {
                            compoundButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                        }
                        compoundButton.setCompoundDrawablePadding(compoundButton.getPaddingLeft());
                    }
                }
            });
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void setFitPolicy(int i) {
        this.fitPolicy = i;
    }

    @Override // javax.microedition.lcdui.Choice
    public void setSelectedFlags(boolean[] zArr) {
        int i = this.choiceType;
        int i2 = 0;
        if (i == 1 || i == 4) {
            for (int i3 = 0; i3 < zArr.length; i3++) {
                if (zArr[i3]) {
                    setSelectedIndex(i3, true);
                    return;
                }
            }
        }
        synchronized (this.selected) {
            try {
                if (zArr.length < this.selected.size()) {
                    throw new IllegalArgumentException("array is too short");
                }
                int size = this.selected.size();
                if (this.buttongroup != null) {
                    while (i2 < size) {
                        this.selected.set(i2, Boolean.valueOf(zArr[i2]));
                        this.buttons.get(i2).setChecked(zArr[i2]);
                        i2++;
                    }
                } else {
                    while (i2 < size) {
                        this.selected.set(i2, Boolean.valueOf(zArr[i2]));
                        i2++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void setSelectedIndex(int i, boolean z) {
        synchronized (this.selected) {
            try {
                this.selected.set(i, Boolean.valueOf(z));
                if (z) {
                    this.selectedIndex = i;
                }
                if (this.buttongroup != null) {
                    this.buttons.get(i).setChecked(z);
                } else if (this.spinner != null && z) {
                    ViewHandler.postEvent(this.msgSetSelection);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int size() {
        int size;
        synchronized (this.selected) {
            size = this.selected.size();
        }
        return size;
    }

    private void addButton(CompoundButton compoundButton, int i, String str, Image image, boolean z) {
        compoundButton.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        compoundButton.setText(str);
        if (image != null) {
            compoundButton.setCompoundDrawablesWithIntrinsicBounds(new BitmapDrawable(image.getBitmap()), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        compoundButton.setCompoundDrawablePadding(compoundButton.getPaddingLeft());
        compoundButton.setId(i);
        compoundButton.setChecked(z);
        compoundButton.setOnCheckedChangeListener(this.checklistener);
        if (i == this.buttons.size()) {
            this.buttons.add(compoundButton);
        } else {
            int i2 = i + 1;
            this.buttons.add(i, compoundButton);
            if (this.buttons.get(i2).getId() != i2) {
                updateButtonIDs(i2);
            }
        }
        this.buttongroup.addView(compoundButton);
    }

    public ChoiceGroup(String str, int i, String[] strArr, Image[] imageArr) {
        this(str, i);
        if (strArr != null && imageArr != null && imageArr.length != strArr.length) {
            throw new IllegalArgumentException("string and image arrays have different length");
        }
        if (strArr != null) {
            this.strings.addAll(Arrays.asList(strArr));
        }
        if (imageArr != null) {
            this.images.addAll(Arrays.asList(imageArr));
        }
        int iMax = Math.max(this.strings.size(), this.images.size());
        if (iMax > 0) {
            this.selected.addAll(Collections.nCopies(iMax, Boolean.FALSE));
            if (this.strings.size() == 0) {
                this.strings.addAll(Collections.nCopies(iMax, null));
            }
            if (this.images.size() == 0) {
                this.images.addAll(Collections.nCopies(iMax, null));
            }
            if (i != 2) {
                this.selectedIndex = 0;
                this.selected.set(0, Boolean.TRUE);
            }
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void setFont(int i, Font font) {
    }
}
