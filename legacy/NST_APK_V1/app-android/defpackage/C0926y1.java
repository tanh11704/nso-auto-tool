package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.microedition.media.control.MetaDataControl;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatorInflaterCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0926y1 {

    /* JADX INFO: renamed from: y1$a */
    /* JADX INFO: compiled from: AnimatorInflaterCompat.java */
    public static class a implements TypeEvaluator<C0841vo.a[]> {
        public C0841vo.a[] a;

        @Override // android.animation.TypeEvaluator
        public final C0841vo.a[] evaluate(float f, C0841vo.a[] aVarArr, C0841vo.a[] aVarArr2) {
            C0841vo.a[] aVarArr3 = aVarArr;
            C0841vo.a[] aVarArr4 = aVarArr2;
            if (!C0841vo.a(aVarArr3, aVarArr4)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!C0841vo.a(this.a, aVarArr3)) {
                this.a = C0841vo.e(aVarArr3);
            }
            for (int i = 0; i < aVarArr3.length; i++) {
                C0841vo.a aVar = this.a[i];
                C0841vo.a aVar2 = aVarArr3[i];
                C0841vo.a aVar3 = aVarArr4[i];
                aVar.getClass();
                aVar.a = aVar2.a;
                int i2 = 0;
                while (true) {
                    float[] fArr = aVar2.b;
                    if (i2 < fArr.length) {
                        aVar.b[i2] = (aVar3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                        i2++;
                    }
                }
            }
            return this.a;
        }
    }

    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i) throws XmlPullParserException, IOException {
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        String str;
        PropertyValuesHolder propertyValuesHolderB;
        int size;
        int i2;
        int i3;
        Keyframe keyframeOfFloat;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        int depth = xmlResourceParser.getDepth();
        Animator animatorD = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlResourceParser.next();
            boolean z = false;
            int i4 = 3;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i5 = 1;
            if (next == 1) {
                break;
            }
            int i6 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    d(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    animatorD = objectAnimator;
                } else if (name.equals("animator")) {
                    animatorD = d(context, resources, theme, attributeSet, null, xmlResourceParser);
                } else if (name.equals("set")) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    TypedArray typedArrayE = Nw.e(resources2, theme2, attributeSet, C0567o1.h);
                    a(context, resources, theme, xmlResourceParser, attributeSet, animatorSet2, !Nw.d(xmlResourceParser2, "ordering") ? 0 : typedArrayE.getInt(0, 0));
                    typedArrayE.recycle();
                    animatorD = animatorSet2;
                } else {
                    String str2 = "propertyValuesHolder";
                    if (!name.equals("propertyValuesHolder")) {
                        throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                    }
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                    ArrayList arrayList2 = null;
                    while (true) {
                        int eventType = xmlResourceParser.getEventType();
                        if (eventType == i4 || eventType == i5) {
                            break;
                        }
                        if (eventType != i6) {
                            xmlResourceParser.next();
                        } else {
                            if (xmlResourceParser.getName().equals(str2)) {
                                TypedArray typedArrayE2 = Nw.e(resources2, theme2, attributeSetAsAttributeSet, C0567o1.i);
                                String strC = Nw.c(typedArrayE2, xmlResourceParser2, "propertyName", i4);
                                int i7 = !Nw.d(xmlResourceParser2, "valueType") ? 4 : typedArrayE2.getInt(i6, 4);
                                int i8 = i7;
                                ArrayList arrayList3 = null;
                                while (true) {
                                    int next2 = xmlResourceParser.next();
                                    attributeSet2 = attributeSetAsAttributeSet;
                                    if (next2 == i4 || next2 == 1) {
                                        break;
                                    }
                                    if (xmlResourceParser.getName().equals("keyframe")) {
                                        int[] iArr = C0567o1.j;
                                        i3 = i8;
                                        if (i3 == 4) {
                                            TypedArray typedArrayE3 = Nw.e(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                            TypedValue typedValuePeekValue = !Nw.d(xmlResourceParser2, "value") ? null : typedArrayE3.peekValue(0);
                                            int i9 = (typedValuePeekValue == null || !c(typedValuePeekValue.type)) ? 0 : 3;
                                            typedArrayE3.recycle();
                                            i3 = i9;
                                        }
                                        TypedArray typedArrayE4 = Nw.e(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                        float f = Nw.d(xmlResourceParser2, "fraction") ? typedArrayE4.getFloat(3, -1.0f) : -1.0f;
                                        TypedValue typedValuePeekValue2 = !Nw.d(xmlResourceParser2, "value") ? null : typedArrayE4.peekValue(0);
                                        boolean z2 = typedValuePeekValue2 != null;
                                        int i10 = i3 == 4 ? (z2 && c(typedValuePeekValue2.type)) ? 3 : 0 : i3;
                                        if (!z2) {
                                            keyframeOfFloat = i10 == 0 ? Keyframe.ofFloat(f) : Keyframe.ofInt(f);
                                        } else if (i10 == 0) {
                                            keyframeOfFloat = Keyframe.ofFloat(f, !Nw.d(xmlResourceParser2, "value") ? 0.0f : typedArrayE4.getFloat(0, 0.0f));
                                        } else if (i10 == 1 || i10 == 3) {
                                            keyframeOfFloat = Keyframe.ofInt(f, !Nw.d(xmlResourceParser2, "value") ? 0 : typedArrayE4.getInt(0, 0));
                                        } else {
                                            keyframeOfFloat = null;
                                        }
                                        int resourceId = !Nw.d(xmlResourceParser2, "interpolator") ? 0 : typedArrayE4.getResourceId(1, 0);
                                        if (resourceId > 0) {
                                            keyframeOfFloat.setInterpolator(C0890x1.b(context, resourceId));
                                        }
                                        typedArrayE4.recycle();
                                        if (keyframeOfFloat != null) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(keyframeOfFloat);
                                        }
                                        xmlResourceParser.next();
                                    } else {
                                        i3 = i8;
                                    }
                                    resources2 = resources;
                                    theme2 = theme;
                                    str2 = str2;
                                    attributeSetAsAttributeSet = attributeSet2;
                                    i8 = i3;
                                    i4 = 3;
                                }
                                int i11 = i8;
                                str = str2;
                                if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                                    propertyValuesHolderB = null;
                                } else {
                                    Keyframe keyframe = (Keyframe) arrayList3.get(0);
                                    Keyframe keyframe2 = (Keyframe) arrayList3.get(size - 1);
                                    float fraction = keyframe2.getFraction();
                                    if (fraction < 1.0f) {
                                        if (fraction < 0.0f) {
                                            keyframe2.setFraction(1.0f);
                                        } else {
                                            arrayList3.add(arrayList3.size(), keyframe2.getType() == Float.TYPE ? Keyframe.ofFloat(1.0f) : keyframe2.getType() == Integer.TYPE ? Keyframe.ofInt(1.0f) : Keyframe.ofObject(1.0f));
                                            size++;
                                        }
                                    }
                                    float fraction2 = keyframe.getFraction();
                                    if (fraction2 != 0.0f) {
                                        if (fraction2 < 0.0f) {
                                            keyframe.setFraction(0.0f);
                                        } else {
                                            arrayList3.add(0, keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(0.0f) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(0.0f) : Keyframe.ofObject(0.0f));
                                            size++;
                                        }
                                    }
                                    Keyframe[] keyframeArr = new Keyframe[size];
                                    arrayList3.toArray(keyframeArr);
                                    int i12 = 0;
                                    while (i12 < size) {
                                        Keyframe keyframe3 = keyframeArr[i12];
                                        if (keyframe3.getFraction() >= 0.0f) {
                                            i2 = size;
                                        } else {
                                            if (i12 == 0) {
                                                keyframe3.setFraction(0.0f);
                                            } else {
                                                int i13 = size - 1;
                                                if (i12 == i13) {
                                                    keyframe3.setFraction(1.0f);
                                                } else {
                                                    int i14 = i12;
                                                    for (int i15 = i12 + 1; i15 < i13 && keyframeArr[i15].getFraction() < 0.0f; i15++) {
                                                        i14 = i15;
                                                    }
                                                    float fraction3 = (keyframeArr[i14 + 1].getFraction() - keyframeArr[i12 - 1].getFraction()) / ((i14 - i12) + 2);
                                                    int i16 = i12;
                                                    while (i16 <= i14) {
                                                        keyframeArr[i16].setFraction(keyframeArr[i16 - 1].getFraction() + fraction3);
                                                        i16++;
                                                        size = size;
                                                    }
                                                    i2 = size;
                                                }
                                            }
                                            i2 = size;
                                        }
                                        i12++;
                                        size = i2;
                                    }
                                    propertyValuesHolderB = PropertyValuesHolder.ofKeyframe(strC, keyframeArr);
                                    if (i11 == 3) {
                                        propertyValuesHolderB.setEvaluator(C0283g3.a);
                                    }
                                }
                                if (propertyValuesHolderB == null) {
                                    propertyValuesHolderB = b(typedArrayE2, i7, 0, 1, strC);
                                }
                                if (propertyValuesHolderB != null) {
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(propertyValuesHolderB);
                                }
                                typedArrayE2.recycle();
                            } else {
                                attributeSet2 = attributeSetAsAttributeSet;
                                str = str2;
                            }
                            xmlResourceParser.next();
                            resources2 = resources;
                            theme2 = theme;
                            xmlResourceParser2 = xmlResourceParser;
                            str2 = str;
                            attributeSetAsAttributeSet = attributeSet2;
                            i4 = 3;
                            i5 = 1;
                            i6 = 2;
                        }
                    }
                    if (arrayList2 != null) {
                        int size2 = arrayList2.size();
                        propertyValuesHolderArr = new PropertyValuesHolder[size2];
                        for (int i17 = 0; i17 < size2; i17++) {
                            propertyValuesHolderArr[i17] = (PropertyValuesHolder) arrayList2.get(i17);
                        }
                    } else {
                        propertyValuesHolderArr = null;
                    }
                    if (propertyValuesHolderArr != null && (animatorD instanceof ValueAnimator)) {
                        ((ValueAnimator) animatorD).setValues(propertyValuesHolderArr);
                    }
                    z = true;
                }
                if (animatorSet != null && !z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animatorD);
                }
                resources2 = resources;
                theme2 = theme;
                xmlResourceParser2 = xmlResourceParser;
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i18 = 0;
            while (it.hasNext()) {
                animatorArr[i18] = (Animator) it.next();
                i18++;
            }
            if (i == 0) {
                animatorSet.playTogether(animatorArr);
            } else {
                animatorSet.playSequentially(animatorArr);
            }
        }
        return animatorD;
    }

    public static PropertyValuesHolder b(TypedArray typedArray, int i, int i2, int i3, String str) {
        int color;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        boolean z = typedValuePeekValue != null;
        int i4 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue2 != null;
        int i5 = z2 ? typedValuePeekValue2.type : 0;
        if (i == 4) {
            i = ((z && c(i4)) || (z2 && c(i5))) ? 3 : 0;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i == 2) {
            String string = typedArray.getString(i2);
            String string2 = typedArray.getString(i3);
            C0841vo.a[] aVarArrC = C0841vo.c(string);
            C0841vo.a[] aVarArrC2 = C0841vo.c(string2);
            if (aVarArrC == null && aVarArrC2 == null) {
                return null;
            }
            if (aVarArrC == null) {
                if (aVarArrC2 != null) {
                    return PropertyValuesHolder.ofObject(str, new a(), aVarArrC2);
                }
                return null;
            }
            a aVar = new a();
            if (aVarArrC2 == null) {
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, aVarArrC);
            } else {
                if (!C0841vo.a(aVarArrC, aVarArrC2)) {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, aVarArrC, aVarArrC2);
            }
            return propertyValuesHolderOfObject;
        }
        C0283g3 c0283g3 = i == 3 ? C0283g3.a : null;
        if (z3) {
            if (z) {
                float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                if (z2) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
            }
            propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
        } else if (z) {
            if (i4 == 5) {
                color2 = (int) typedArray.getDimension(i2, 0.0f);
            } else {
                color2 = c(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
            }
            if (z2) {
                if (i5 == 5) {
                    color3 = (int) typedArray.getDimension(i3, 0.0f);
                } else {
                    color3 = c(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else if (z2) {
            if (i5 == 5) {
                color = (int) typedArray.getDimension(i3, 0.0f);
            } else {
                color = c(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt == null || c0283g3 == null) {
            return propertyValuesHolderOfInt;
        }
        propertyValuesHolderOfInt.setEvaluator(c0283g3);
        return propertyValuesHolderOfInt;
    }

    public static boolean c(int i) {
        return i >= 28 && i <= 31;
    }

    public static ValueAnimator d(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator2;
        int resourceId = 0;
        int i = 1;
        TypedArray typedArrayE = Nw.e(resources, theme, attributeSet, C0567o1.g);
        TypedArray typedArrayE2 = Nw.e(resources, theme, attributeSet, C0567o1.k);
        ValueAnimator valueAnimator3 = objectAnimator == null ? new ValueAnimator() : objectAnimator;
        long j = Nw.d(xmlResourceParser, MetaDataControl.DURATION_KEY) ? typedArrayE.getInt(1, 300) : 300;
        long j2 = !Nw.d(xmlResourceParser, "startOffset") ? 0 : typedArrayE.getInt(2, 0);
        int i2 = !Nw.d(xmlResourceParser, "valueType") ? 4 : typedArrayE.getInt(7, 4);
        if (Nw.d(xmlResourceParser, "valueFrom") && Nw.d(xmlResourceParser, "valueTo")) {
            if (i2 == 4) {
                TypedValue typedValuePeekValue = typedArrayE.peekValue(5);
                boolean z = typedValuePeekValue != null;
                int i3 = z ? typedValuePeekValue.type : 0;
                TypedValue typedValuePeekValue2 = typedArrayE.peekValue(6);
                boolean z2 = typedValuePeekValue2 != null;
                i2 = ((z && c(i3)) || (z2 && c(z2 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder propertyValuesHolderB = b(typedArrayE, i2, 5, 6, "");
            if (propertyValuesHolderB != null) {
                valueAnimator3.setValues(propertyValuesHolderB);
            }
        }
        valueAnimator3.setDuration(j);
        valueAnimator3.setStartDelay(j2);
        valueAnimator3.setRepeatCount(!Nw.d(xmlResourceParser, "repeatCount") ? 0 : typedArrayE.getInt(3, 0));
        valueAnimator3.setRepeatMode(!Nw.d(xmlResourceParser, "repeatMode") ? 1 : typedArrayE.getInt(4, 1));
        if (typedArrayE2 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator3;
            String strC = Nw.c(typedArrayE2, xmlResourceParser, "pathData", 1);
            if (strC != null) {
                String strC2 = Nw.c(typedArrayE2, xmlResourceParser, "propertyXName", 2);
                String strC3 = Nw.c(typedArrayE2, xmlResourceParser, "propertyYName", 3);
                if (strC2 == null && strC3 == null) {
                    throw new InflateException(typedArrayE2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path pathD = C0841vo.d(strC);
                PathMeasure pathMeasure = new PathMeasure(pathD, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                while (true) {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                    if (!pathMeasure.nextContour()) {
                        break;
                    }
                    valueAnimator3 = valueAnimator3;
                    i = 1;
                }
                PathMeasure pathMeasure2 = new PathMeasure(pathD, false);
                int iMin = Math.min(100, ((int) (length / 0.5f)) + i);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f = length / (iMin - 1);
                valueAnimator = valueAnimator3;
                typedArray = typedArrayE;
                int i4 = 0;
                int i5 = 0;
                float f2 = 0.0f;
                while (true) {
                    if (i5 >= iMin) {
                        break;
                    }
                    int i6 = iMin;
                    pathMeasure2.getPosTan(f2 - ((Float) arrayList.get(i4)).floatValue(), fArr3, null);
                    fArr[i5] = fArr3[0];
                    fArr2[i5] = fArr3[1];
                    f2 += f;
                    int i7 = i4 + 1;
                    if (i7 < arrayList.size() && f2 > ((Float) arrayList.get(i7)).floatValue()) {
                        pathMeasure2.nextContour();
                        i4 = i7;
                    }
                    i5++;
                    iMin = i6;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat = strC2 != null ? PropertyValuesHolder.ofFloat(strC2, fArr) : null;
                PropertyValuesHolder propertyValuesHolderOfFloat2 = strC3 != null ? PropertyValuesHolder.ofFloat(strC3, fArr2) : null;
                if (propertyValuesHolderOfFloat == null) {
                    resourceId = 0;
                    objectAnimator2.setValues(propertyValuesHolderOfFloat2);
                } else {
                    resourceId = 0;
                    if (propertyValuesHolderOfFloat2 == null) {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat);
                    } else {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                    }
                }
            } else {
                valueAnimator = valueAnimator3;
                typedArray = typedArrayE;
                objectAnimator2.setPropertyName(Nw.c(typedArrayE2, xmlResourceParser, "propertyName", 0));
            }
        } else {
            valueAnimator = valueAnimator3;
            typedArray = typedArrayE;
        }
        if (Nw.d(xmlResourceParser, "interpolator")) {
            typedArray2 = typedArray;
            resourceId = typedArray2.getResourceId(resourceId, resourceId);
        } else {
            typedArray2 = typedArray;
        }
        if (resourceId > 0) {
            valueAnimator2 = valueAnimator;
            valueAnimator2.setInterpolator(C0890x1.b(context, resourceId));
        } else {
            valueAnimator2 = valueAnimator;
        }
        typedArray2.recycle();
        if (typedArrayE2 != null) {
            typedArrayE2.recycle();
        }
        return valueAnimator2;
    }
}
