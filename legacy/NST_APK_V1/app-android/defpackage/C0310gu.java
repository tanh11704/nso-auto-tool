package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.h;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import javax.microedition.lcdui.keyboard.RectSnap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: gu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SupportMenuInflater.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0310gu extends MenuInflater {
    public static final Class<?>[] e;
    public static final Class<?>[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    /* JADX INFO: renamed from: gu$a */
    /* JADX INFO: compiled from: SupportMenuInflater.java */
    public static class a implements MenuItem.OnMenuItemClickListener {
        public static final Class<?>[] d = {MenuItem.class};
        public final Object b;
        public final Method c;

        public a(String str, Object obj) {
            this.b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.c = cls.getMethod(str, d);
            } catch (Exception e) {
                StringBuilder sbN = P5.n("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbN.append(cls.getName());
                InflateException inflateException = new InflateException(sbN.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Method method = this.c;
            try {
                Class<?> returnType = method.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Object obj = this.b;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                }
                method.invoke(obj, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: renamed from: gu$b */
    /* JADX INFO: compiled from: SupportMenuInflater.java */
    public class b {
        public CharSequence A;
        public CharSequence B;
        public final Menu a;
        public boolean h;
        public int i;
        public int j;
        public CharSequence k;
        public CharSequence l;
        public int m;
        public char n;
        public int o;
        public char p;
        public int q;
        public int r;
        public boolean s;
        public boolean t;
        public boolean u;
        public int v;
        public int w;
        public String x;
        public String y;
        public AbstractC0925y0 z;
        public ColorStateList C = null;
        public PorterDuff.Mode D = null;
        public int b = 0;
        public int c = 0;
        public int d = 0;
        public int e = 0;
        public boolean f = true;
        public boolean g = true;

        public b(Menu menu) {
            this.a = menu;
        }

        public final <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C0310gu.this.c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        public final void b(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
            int i = this.v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            String str = this.y;
            C0310gu c0310gu = C0310gu.this;
            if (str != null) {
                if (c0310gu.c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                if (c0310gu.d == null) {
                    c0310gu.d = C0310gu.a(c0310gu.c);
                }
                menuItem.setOnMenuItemClickListener(new a(this.y, c0310gu.d));
            }
            if (this.r >= 2) {
                if (menuItem instanceof h) {
                    h hVar = (h) menuItem;
                    hVar.x = (hVar.x & (-5)) | 4;
                } else if (menuItem instanceof Il) {
                    Il il = (Il) menuItem;
                    try {
                        Method method = il.e;
                        InterfaceMenuItemC0346hu interfaceMenuItemC0346hu = il.d;
                        if (method == null) {
                            il.e = interfaceMenuItemC0346hu.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        il.e.invoke(interfaceMenuItemC0346hu, Boolean.TRUE);
                    } catch (Exception e) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
                    }
                }
            }
            String str2 = this.x;
            if (str2 != null) {
                menuItem.setActionView((View) a(str2, C0310gu.e, c0310gu.a));
                z = true;
            }
            int i2 = this.w;
            if (i2 > 0) {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i2);
                }
            }
            AbstractC0925y0 abstractC0925y0 = this.z;
            if (abstractC0925y0 != null) {
                if (menuItem instanceof InterfaceMenuItemC0346hu) {
                    ((InterfaceMenuItemC0346hu) menuItem).b(abstractC0925y0);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.A;
            boolean z2 = menuItem instanceof InterfaceMenuItemC0346hu;
            if (z2) {
                ((InterfaceMenuItemC0346hu) menuItem).setContentDescription(charSequence);
            } else if (Build.VERSION.SDK_INT >= 26) {
                Gl.h(menuItem, charSequence);
            }
            CharSequence charSequence2 = this.B;
            if (z2) {
                ((InterfaceMenuItemC0346hu) menuItem).setTooltipText(charSequence2);
            } else if (Build.VERSION.SDK_INT >= 26) {
                Gl.m(menuItem, charSequence2);
            }
            char c = this.n;
            int i3 = this.o;
            if (z2) {
                ((InterfaceMenuItemC0346hu) menuItem).setAlphabeticShortcut(c, i3);
            } else if (Build.VERSION.SDK_INT >= 26) {
                Gl.g(menuItem, c, i3);
            }
            char c2 = this.p;
            int i4 = this.q;
            if (z2) {
                ((InterfaceMenuItemC0346hu) menuItem).setNumericShortcut(c2, i4);
            } else if (Build.VERSION.SDK_INT >= 26) {
                Gl.k(menuItem, c2, i4);
            }
            PorterDuff.Mode mode = this.D;
            if (mode != null) {
                if (z2) {
                    ((InterfaceMenuItemC0346hu) menuItem).setIconTintMode(mode);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    Gl.j(menuItem, mode);
                }
            }
            ColorStateList colorStateList = this.C;
            if (colorStateList != null) {
                if (z2) {
                    ((InterfaceMenuItemC0346hu) menuItem).setIconTintList(colorStateList);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    Gl.i(menuItem, colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public C0310gu(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ?? r4;
        int i;
        ColorStateList colorStateList;
        int resourceId;
        b bVar = new b(menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            r4 = 1;
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == r4) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z2 && name2.equals(str)) {
                        z2 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.b = 0;
                        bVar.c = 0;
                        bVar.d = 0;
                        bVar.e = 0;
                        bVar.f = r4;
                        bVar.g = r4;
                    } else if (name2.equals("item")) {
                        if (!bVar.h) {
                            AbstractC0925y0 abstractC0925y0 = bVar.z;
                            if (abstractC0925y0 == null || !abstractC0925y0.a()) {
                                bVar.h = r4;
                                bVar.b(bVar.a.add(bVar.b, bVar.i, bVar.j, bVar.k));
                            } else {
                                bVar.h = r4;
                                bVar.b(bVar.a.addSubMenu(bVar.b, bVar.i, bVar.j, bVar.k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                C0310gu c0310gu = C0310gu.this;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = c0310gu.c.obtainStyledAttributes(attributeSet, C0664qq.p);
                    bVar.b = typedArrayObtainStyledAttributes.getResourceId(r4, 0);
                    bVar.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    bVar.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    bVar.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    bVar.f = typedArrayObtainStyledAttributes.getBoolean(2, r4);
                    bVar.g = typedArrayObtainStyledAttributes.getBoolean(0, r4);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    Context context = c0310gu.c;
                    TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C0664qq.q);
                    bVar.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                    bVar.j = (typedArrayObtainStyledAttributes2.getInt(5, bVar.c) & RectSnap.VERTICAL_MASK) | (typedArrayObtainStyledAttributes2.getInt(6, bVar.d) & 65535);
                    bVar.k = typedArrayObtainStyledAttributes2.getText(7);
                    bVar.l = typedArrayObtainStyledAttributes2.getText(8);
                    bVar.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                    String string = typedArrayObtainStyledAttributes2.getString(9);
                    bVar.n = string == null ? (char) 0 : string.charAt(0);
                    bVar.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                    String string2 = typedArrayObtainStyledAttributes2.getString(10);
                    bVar.p = string2 == null ? (char) 0 : string2.charAt(0);
                    bVar.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                    if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                        bVar.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                    } else {
                        bVar.r = bVar.e;
                    }
                    bVar.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                    bVar.t = typedArrayObtainStyledAttributes2.getBoolean(4, bVar.f);
                    bVar.u = typedArrayObtainStyledAttributes2.getBoolean(1, bVar.g);
                    bVar.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                    bVar.y = typedArrayObtainStyledAttributes2.getString(12);
                    bVar.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                    bVar.x = typedArrayObtainStyledAttributes2.getString(15);
                    String string3 = typedArrayObtainStyledAttributes2.getString(14);
                    boolean z3 = string3 != null;
                    if (z3 && bVar.w == 0 && bVar.x == null) {
                        bVar.z = (AbstractC0925y0) bVar.a(string3, f, c0310gu.b);
                    } else {
                        if (z3) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar.z = null;
                    }
                    bVar.A = typedArrayObtainStyledAttributes2.getText(17);
                    bVar.B = typedArrayObtainStyledAttributes2.getText(22);
                    if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                        bVar.D = Fc.d(typedArrayObtainStyledAttributes2.getInt(19, -1), bVar.D);
                    } else {
                        bVar.D = null;
                    }
                    if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                        if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = Da.c(context, resourceId)) == null) {
                            colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                        }
                        bVar.C = colorStateList;
                    } else {
                        bVar.C = null;
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    bVar.h = false;
                } else if (name3.equals("menu")) {
                    bVar.h = true;
                    SubMenu subMenuAddSubMenu = bVar.a.addSubMenu(bVar.b, bVar.i, bVar.j, bVar.k);
                    bVar.b(subMenuAddSubMenu.getItem());
                    b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlResourceParser.next();
            r4 = 1;
            i = 2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof InterfaceMenuC0274fu)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.c.getResources().getLayout(i);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
