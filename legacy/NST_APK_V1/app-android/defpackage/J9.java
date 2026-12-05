package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ComplexColorCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class J9 {
    public final Shader a;
    public final ColorStateList b;
    public int c;

    public J9(Shader shader, ColorStateList colorStateList, int i) {
        this.a = shader;
        this.b = colorStateList;
        this.c = i;
    }

    public static J9 a(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        float f2;
        float f3;
        int i2;
        Shader radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = C0790u9.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new J9(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayE = Nw.e(resources, theme, attributeSetAsAttributeSet, C0484lq.d);
        float f4 = !Nw.d(xml, "startX") ? 0.0f : typedArrayE.getFloat(8, 0.0f);
        float f5 = !Nw.d(xml, "startY") ? 0.0f : typedArrayE.getFloat(9, 0.0f);
        float f6 = !Nw.d(xml, "endX") ? 0.0f : typedArrayE.getFloat(10, 0.0f);
        float f7 = !Nw.d(xml, "endY") ? 0.0f : typedArrayE.getFloat(11, 0.0f);
        float f8 = !Nw.d(xml, "centerX") ? 0.0f : typedArrayE.getFloat(3, 0.0f);
        float f9 = !Nw.d(xml, "centerY") ? 0.0f : typedArrayE.getFloat(4, 0.0f);
        int i3 = !Nw.d(xml, "type") ? 0 : typedArrayE.getInt(2, 0);
        int color = !Nw.d(xml, "startColor") ? 0 : typedArrayE.getColor(0, 0);
        boolean zD = Nw.d(xml, "centerColor");
        int color2 = !Nw.d(xml, "centerColor") ? 0 : typedArrayE.getColor(7, 0);
        int color3 = !Nw.d(xml, "endColor") ? 0 : typedArrayE.getColor(1, 0);
        int i4 = !Nw.d(xml, "tileMode") ? 0 : typedArrayE.getInt(6, 0);
        float f10 = !Nw.d(xml, "gradientRadius") ? 0.0f : typedArrayE.getFloat(5, 0.0f);
        typedArrayE.recycle();
        int depth = xml.getDepth() + 1;
        float f11 = f10;
        ArrayList arrayList = new ArrayList(20);
        float f12 = f7;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f6;
            if (next2 == 1) {
                f2 = f5;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f5;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayE2 = Nw.e(resources, theme, attributeSetAsAttributeSet, C0484lq.e);
                boolean zHasValue = typedArrayE2.hasValue(0);
                boolean zHasValue2 = typedArrayE2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayE2.getColor(0, 0);
                float f13 = typedArrayE2.getFloat(1, 0.0f);
                typedArrayE2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f13));
            }
            f6 = f;
            f5 = f2;
        }
        C0282g2 c0282g2 = arrayList2.size() > 0 ? new C0282g2(arrayList2, arrayList) : null;
        if (c0282g2 == null) {
            c0282g2 = zD ? new C0282g2(color, color2, color3) : new C0282g2(color, color3);
        }
        if (i3 == 1) {
            float f14 = f8;
            i2 = 0;
            if (f11 <= 0.0f) {
                f3 = f9;
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            if (i4 == 1) {
                f3 = f9;
                tileMode = Shader.TileMode.REPEAT;
            } else if (i4 != 2) {
                f3 = f9;
                tileMode = Shader.TileMode.CLAMP;
            } else {
                f3 = f9;
                tileMode = Shader.TileMode.MIRROR;
            }
            radialGradient = new RadialGradient(f14, f3, f11, (int[]) c0282g2.b, (float[]) c0282g2.c, tileMode);
        } else if (i3 != 2) {
            if (i4 != 1) {
                tileMode2 = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            Shader.TileMode tileMode3 = tileMode2;
            i2 = 0;
            radialGradient = new LinearGradient(f4, f2, f, f12, (int[]) c0282g2.b, (float[]) c0282g2.c, tileMode3);
        } else {
            i2 = 0;
            radialGradient = new SweepGradient(f8, f9, (int[]) c0282g2.b, (float[]) c0282g2.c);
        }
        return new J9(radialGradient, null, i2);
    }

    public final boolean b() {
        ColorStateList colorStateList;
        return this.a == null && (colorStateList = this.b) != null && colorStateList.isStateful();
    }
}
