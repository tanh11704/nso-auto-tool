package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.hardware.camera2.CameraDevice;
import android.preference.PreferenceManager;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.widget.EditText;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: renamed from: g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEmojiEditTextHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0282g2 implements InterfaceC0725sg, InterfaceC0804un {
    public final Object b;
    public final Object c;

    public C0282g2(Context context, Ja ja) {
        Bi.e("config", ja);
        this.b = context;
        this.c = ja;
    }

    public SharedPreferences b() {
        Ja ja = (Ja) this.c;
        boolean zEquals = "".equals(ja.b);
        Context context = (Context) this.b;
        if (zEquals) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            Bi.d("{\n            @Suppress(…rences(context)\n        }", defaultSharedPreferences);
            return defaultSharedPreferences;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(ja.b, 0);
        Bi.d("{\n            context.ge…t.MODE_PRIVATE)\n        }", sharedPreferences);
        return sharedPreferences;
    }

    public KeyListener c(KeyListener keyListener) {
        return (keyListener instanceof NumberKeyListener) ^ true ? ((C0257fd) this.c).a.a(keyListener) : keyListener;
    }

    public void d(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, C0664qq.i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ((C0257fd) this.c).a.c(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // defpackage.InterfaceC0804un
    public Object k() {
        Class cls = (Class) this.c;
        try {
            return ((AbstractC0713s4) this.b).e(cls);
        } catch (Exception e) {
            throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
        }
    }

    @Override // defpackage.InterfaceC0725sg
    public void onSuccess(Object obj) {
        CameraDevice cameraDevice;
        ((O5) this.c).m.remove((InterfaceC0288g8) this.b);
        int iS = P5.s(((O5) this.c).B);
        if (iS != 5) {
            if (iS != 6) {
                if (iS != 7) {
                    return;
                }
            } else if (((O5) this.c).k == 0) {
                return;
            }
        }
        if (!((O5) this.c).w() || (cameraDevice = ((O5) this.c).j) == null) {
            return;
        }
        C1.a(cameraDevice);
        ((O5) this.c).j = null;
    }

    public C0282g2(EditText editText) {
        this.b = editText;
        this.c = new C0257fd(editText);
    }

    public C0282g2(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public C0282g2(int i, int i2) {
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public C0282g2(int i, int i2, int i3) {
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public C0282g2(Class cls) {
        Object c0383ix;
        this.c = cls;
        try {
            try {
                try {
                    Class<?> cls2 = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls2.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    c0383ix = new C0277fx(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    c0383ix = new C0383ix();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod.setAccessible(true);
                c0383ix = new C0349hx(declaredMethod);
            }
        } catch (Exception unused3) {
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod2.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
            Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod3.setAccessible(true);
            c0383ix = new C0313gx(iIntValue, declaredMethod3);
        }
        this.b = c0383ix;
    }

    @Override // defpackage.InterfaceC0725sg
    public void a(Throwable th) {
    }

    public C0282g2(O5 o5, InterfaceC0288g8 interfaceC0288g8) {
        this.c = o5;
        this.b = interfaceC0288g8;
    }
}
