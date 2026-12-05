/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

public final class cm {
    public final byte[] a;
    private final int[] b;
    private final String[] c;
    private final int d;
    private int e;

    public cm(byte[] byArray) {
        this(byArray, 0);
    }

    private cm(byte[] byArray, int n2) {
        this.a = byArray;
        this.b = new int[this.a(8)];
        n2 = this.b.length;
        this.c = new String[n2];
        int n3 = 0;
        int n4 = 10;
        for (int i2 = 1; i2 < n2; ++i2) {
            int n5;
            this.b[i2] = n4 + 1;
            switch (byArray[n4]) {
                case 3: 
                case 4: 
                case 9: 
                case 10: 
                case 11: 
                case 12: {
                    n5 = 5;
                    break;
                }
                case 5: 
                case 6: {
                    n5 = 9;
                    ++i2;
                    break;
                }
                case 1: {
                    n5 = 3 + this.a(n4 + 1);
                    if (n5 <= n3) break;
                    n3 = n5;
                    break;
                }
                default: {
                    n5 = 3;
                }
            }
            n4 += n5;
        }
        this.d = n3;
        this.e = n4;
    }

    public cm(InputStream inputStream) {
        this(cm.a(inputStream));
    }

    private static byte[] a(InputStream inputStream) {
        if (inputStream == null) {
            throw new IOException("Class not found");
        }
        byte[] byArray = new byte[inputStream.available()];
        int n2 = 0;
        while (true) {
            int n3;
            if ((n3 = inputStream.read(byArray, n2, byArray.length - n2)) == -1) {
                if (n2 < byArray.length) {
                    byte[] byArray2 = new byte[n2];
                    System.arraycopy(byArray, 0, byArray2, 0, n2);
                    byArray = byArray2;
                }
                return byArray;
            }
            if ((n2 += n3) != byArray.length) continue;
            byte[] byArray3 = new byte[byArray.length + 1000];
            System.arraycopy(byArray, 0, byArray3, 0, n2);
            byArray = byArray3;
        }
    }

    public final void a(cn cn2, int n2) {
        this.a(cn2, new cj[0], n2);
    }

    private void a(cn cn2, cj[] cjArray, int n2) {
        int n3;
        Object object;
        int n4;
        int n5;
        byte[] byArray = this.a;
        char[] cArray = new char[this.d];
        int n6 = 0;
        int n7 = 0;
        Object object2 = null;
        int n8 = this.e;
        int n9 = this.a(n8);
        String string = this.b(n8 + 2, cArray);
        int n10 = this.b[this.a(n8 + 4)];
        String string2 = n10 == 0 ? null : this.a(n10, cArray);
        Object object3 = new String[this.a(n8 + 6)];
        int n11 = 0;
        n8 += 8;
        for (n5 = 0; n5 < ((String[])object3).length; ++n5) {
            object3[n5] = this.b(n8, cArray);
            n8 += 2;
        }
        boolean bl2 = (n2 & 1) != 0;
        boolean bl3 = (n2 & 2) != 0;
        boolean bl4 = (n2 & 8) != 0;
        n10 = n8;
        n5 = this.a(n10);
        n10 += 2;
        while (n5 > 0) {
            n4 = this.a(n10 + 6);
            n10 += 8;
            while (n4 > 0) {
                n10 += 6 + this.c(n10 + 2);
                --n4;
            }
            --n5;
        }
        n5 = this.a(n10);
        n10 += 2;
        while (n5 > 0) {
            n4 = this.a(n10 + 6);
            n10 += 8;
            while (n4 > 0) {
                n10 += 6 + this.c(n10 + 2);
                --n4;
            }
            --n5;
        }
        String string3 = null;
        String string4 = null;
        String string5 = null;
        String string6 = null;
        Object object4 = null;
        Object object5 = null;
        n5 = this.a(n10);
        n10 += 2;
        while (n5 > 0) {
            object = this.a(n10, cArray);
            if ("SourceFile".equals(object)) {
                string4 = this.a(n10 + 6, cArray);
            } else if ("InnerClasses".equals(object)) {
                n11 = n10 + 6;
            } else if ("EnclosingMethod".equals(object)) {
                string6 = this.b(n10 + 6, cArray);
                n3 = this.a(n10 + 8);
                if (n3 != 0) {
                    cm cm2 = this;
                    object4 = cm2.a(cm2.b[n3], cArray);
                    cm cm3 = this;
                    object5 = cm3.a(cm3.b[n3] + 2, cArray);
                }
            } else if ("Signature".equals(object)) {
                string3 = this.a(n10 + 6, cArray);
            } else if ("RuntimeVisibleAnnotations".equals(object)) {
                n6 = n10 + 6;
            } else if ("Deprecated".equals(object)) {
                n9 |= 0x20000;
            } else if ("Synthetic".equals(object)) {
                n9 |= 0x1000;
            } else if ("SourceDebugExtension".equals(object)) {
                int n12 = n3 = this.c(n10 + 2);
                string5 = this.a(n10 + 6, n12, new char[n12]);
            } else if ("RuntimeInvisibleAnnotations".equals(object)) {
                n7 = n10 + 6;
            } else if ((object = this.a(cjArray, (String)object, n10 + 6, this.c(n10 + 2), cArray, -1, null)) != null) {
                ((cj)object).b = object2;
                object2 = object;
            }
            n10 += 6 + this.c(n10 + 2);
            --n5;
        }
        cn2.visit(this.c(4), n9, string, string3, string2, (String[])object3);
        if (!(bl3 || string4 == null && string5 == null)) {
            cn2.visitSource(string4, string5);
        }
        if (string6 != null) {
            cn2.visitOuterClass(string6, (String)object4, (String)object5);
        }
        for (n5 = 1; n5 >= 0; --n5) {
            n10 = n5 == 0 ? n7 : n6;
            if (n10 == 0) continue;
            int n13 = this.a(n10);
            n10 += 2;
            while (n13 > 0) {
                n10 = this.a(n10 + 2, cArray, true, cn2.visitAnnotation(this.a(n10, cArray), n5 != 0));
                --n13;
            }
        }
        while (object2 != null) {
            object = ((cj)object2).b;
            ((cj)object2).b = null;
            cn2.visitAttribute((cj)object2);
            object2 = object;
        }
        if (n11 != 0) {
            n5 = this.a(n11);
            n11 += 2;
            while (n5 > 0) {
                cn2.visitInnerClass(this.a(n11) == 0 ? null : this.b(n11, cArray), this.a(n11 + 2) == 0 ? null : this.b(n11 + 2, cArray), this.a(n11 + 4) == 0 ? null : this.a(n11 + 4, cArray), this.a(n11 + 6));
                n11 += 8;
                --n5;
            }
        }
        n5 = this.a(n8);
        n8 += 2;
        while (n5 > 0) {
            n9 = this.a(n8);
            string = this.a(n8 + 2, cArray);
            string2 = this.a(n8 + 4, cArray);
            n3 = 0;
            string3 = null;
            n6 = 0;
            n7 = 0;
            object2 = null;
            int n14 = this.a(n8 + 6);
            n8 += 8;
            while (n14 > 0) {
                object = this.a(n8, cArray);
                if ("ConstantValue".equals(object)) {
                    n3 = this.a(n8 + 6);
                } else if ("Signature".equals(object)) {
                    string3 = this.a(n8 + 6, cArray);
                } else if ("Deprecated".equals(object)) {
                    n9 |= 0x20000;
                } else if ("Synthetic".equals(object)) {
                    n9 |= 0x1000;
                } else if ("RuntimeVisibleAnnotations".equals(object)) {
                    n6 = n8 + 6;
                } else if ("RuntimeInvisibleAnnotations".equals(object)) {
                    n7 = n8 + 6;
                } else if ((object = this.a(cjArray, (String)object, n8 + 6, this.c(n8 + 2), cArray, -1, null)) != null) {
                    ((cj)object).b = object2;
                    object2 = object;
                }
                n8 += 6 + this.c(n8 + 2);
                --n14;
            }
            object3 = cn2.visitField(n9, string, string2, string3, n3 == 0 ? null : this.c(n3, cArray));
            if (object3 != null) {
                for (n14 = 1; n14 >= 0; --n14) {
                    n10 = n14 == 0 ? n7 : n6;
                    if (n10 == 0) continue;
                    int n15 = this.a(n10);
                    n10 += 2;
                    while (n15 > 0) {
                        n10 = this.a(n10 + 2, cArray, true, object3.a(this.a(n10, cArray), n14 != 0));
                        --n15;
                    }
                }
                while (object2 != null) {
                    object = ((cj)object2).b;
                    ((cj)object2).b = null;
                    object3.a((cj)object2);
                    object2 = object;
                }
            }
            --n5;
        }
        n5 = this.a(n8);
        n8 += 2;
        while (n5 > 0) {
            n9 = this.a(n8);
            string = this.a(n8 + 2, cArray);
            string2 = this.a(n8 + 4, cArray);
            string3 = null;
            n6 = 0;
            n7 = 0;
            int n16 = 0;
            int n17 = 0;
            int n18 = 0;
            object2 = null;
            n10 = 0;
            n11 = 0;
            int n19 = this.a(n8 + 6);
            n8 += 8;
            while (n19 > 0) {
                object = this.a(n8, cArray);
                int n20 = this.c(n8 + 2);
                n8 += 6;
                if ("Code".equals(object)) {
                    if (!bl2) {
                        n10 = n8;
                    }
                } else if ("Exceptions".equals(object)) {
                    n11 = n8;
                } else if ("Signature".equals(object)) {
                    string3 = this.a(n8, cArray);
                } else if ("Deprecated".equals(object)) {
                    n9 |= 0x20000;
                } else if ("RuntimeVisibleAnnotations".equals(object)) {
                    n6 = n8;
                } else if ("AnnotationDefault".equals(object)) {
                    n16 = n8;
                } else if ("Synthetic".equals(object)) {
                    n9 |= 0x1000;
                } else if ("RuntimeInvisibleAnnotations".equals(object)) {
                    n7 = n8;
                } else if ("RuntimeVisibleParameterAnnotations".equals(object)) {
                    n17 = n8;
                } else if ("RuntimeInvisibleParameterAnnotations".equals(object)) {
                    n18 = n8;
                } else if ((object = this.a(cjArray, (String)object, n8, n20, cArray, -1, null)) != null) {
                    ((cj)object).b = object2;
                    object2 = object;
                }
                n8 += n20;
                --n19;
            }
            if (n11 == 0) {
                object4 = null;
            } else {
                object4 = new String[this.a(n11)];
                n11 += 2;
                for (n19 = 0; n19 < ((String[])object4).length; ++n19) {
                    object4[n19] = this.b(n11, cArray);
                    n11 += 2;
                }
            }
            object4 = cn2.visitMethod(n9, string, string2, string3, (String[])object4);
            if (object4 != null) {
                if (n16 != 0) {
                    object5 = object4.visitAnnotationDefault();
                    this.a(n16, cArray, null, (ch)object5);
                    if (object5 != null) {
                        object5.a();
                    }
                }
                for (n19 = 1; n19 >= 0; --n19) {
                    n11 = n19 == 0 ? n7 : n6;
                    if (n11 == 0) continue;
                    int n21 = this.a(n11);
                    n11 += 2;
                    while (n21 > 0) {
                        n11 = this.a(n11 + 2, cArray, true, object4.visitAnnotation(this.a(n11, cArray), n19 != 0));
                        --n21;
                    }
                }
                if (n17 != 0) {
                    this.a(n17, string2, cArray, true, (cx)object4);
                }
                if (n18 != 0) {
                    this.a(n18, string2, cArray, false, (cx)object4);
                }
                while (object2 != null) {
                    object = ((cj)object2).b;
                    ((cj)object2).b = null;
                    object4.visitAttribute((cj)object2);
                    object2 = object;
                }
            }
            if (object4 != null && n10 != 0) {
                Object object6;
                int n22;
                int n23 = this.a(n10);
                n6 = this.a(n10 + 2);
                n7 = this.c(n10 + 4);
                int n24 = n10 += 8;
                n16 = n10 + n7;
                object4.visitCode();
                cv[] cvArray = new cv[n7 + 2];
                cm.a(n7 + 1, cvArray);
                block57: while (n10 < n16) {
                    n11 = n10 - n24;
                    n7 = byArray[n10] & 0xFF;
                    switch (co.a[n7]) {
                        case 0: 
                        case 4: {
                            ++n10;
                            continue block57;
                        }
                        case 8: {
                            cm.a(n11 + this.b(n10 + 1), cvArray);
                            n10 += 3;
                            continue block57;
                        }
                        case 9: {
                            cm.a(n11 + this.c(n10 + 1), cvArray);
                            n10 += 5;
                            continue block57;
                        }
                        case 16: {
                            n7 = byArray[n10 + 1] & 0xFF;
                            if (n7 == 132) {
                                n10 += 6;
                                continue block57;
                            }
                            n10 += 4;
                            continue block57;
                        }
                        case 13: {
                            n10 = n10 + 4 - (n11 & 3);
                            cm.a(n11 + this.c(n10), cvArray);
                            n19 = this.c(n10 + 8) - this.c(n10 + 4) + 1;
                            n10 += 12;
                            while (n19 > 0) {
                                cm.a(n11 + this.c(n10), cvArray);
                                n10 += 4;
                                --n19;
                            }
                            continue block57;
                        }
                        case 14: {
                            n10 = n10 + 4 - (n11 & 3);
                            cm.a(n11 + this.c(n10), cvArray);
                            n19 = this.c(n10 + 4);
                            n10 += 8;
                            while (n19 > 0) {
                                cm.a(n11 + this.c(n10 + 4), cvArray);
                                n10 += 8;
                                --n19;
                            }
                            continue block57;
                        }
                        case 1: 
                        case 3: 
                        case 10: {
                            n10 += 2;
                            continue block57;
                        }
                        case 2: 
                        case 5: 
                        case 6: 
                        case 11: 
                        case 12: {
                            n10 += 3;
                            continue block57;
                        }
                        case 7: {
                            n10 += 5;
                            continue block57;
                        }
                    }
                    n10 += 4;
                }
                n19 = this.a(n10);
                n10 += 2;
                while (n19 > 0) {
                    cv cv2 = cm.a(this.a(n10), cvArray);
                    cv cv3 = cm.a(this.a(n10 + 2), cvArray);
                    cv cv4 = cm.a(this.a(n10 + 4), cvArray);
                    n22 = this.a(n10 + 6);
                    if (n22 == 0) {
                        object4.visitTryCatchBlock(cv2, cv3, cv4, null);
                    } else {
                        cm cm4 = this;
                        object4.visitTryCatchBlock(cv2, cv3, cv4, cm4.a(cm4.b[n22], cArray));
                    }
                    n10 += 8;
                    --n19;
                }
                n7 = 0;
                n18 = 0;
                n3 = 0;
                n22 = 0;
                int n25 = 0;
                int n26 = 0;
                int n27 = 0;
                int n28 = 0;
                int n29 = 0;
                Object[] objectArray = null;
                Object[] objectArray2 = null;
                boolean bl5 = true;
                n19 = this.a(n10);
                n10 += 2;
                while (n19 > 0) {
                    String string7 = this.a(n10, cArray);
                    if ("LocalVariableTable".equals(string7)) {
                        if (!bl3) {
                            n7 = n10 + 6;
                            n11 = n10 + 8;
                            for (int i2 = this.a(n10 + 6); i2 > 0; --i2) {
                                int n30 = this.a(n11);
                                if (cvArray[n30] == null) {
                                    cm.a((int)n30, (cv[])cvArray).a |= 1;
                                }
                                if (cvArray[n30 += this.a(n11 + 2)] == null) {
                                    cm.a((int)n30, (cv[])cvArray).a |= 1;
                                }
                                n11 += 10;
                            }
                        }
                    } else if ("LocalVariableTypeTable".equals(string7)) {
                        n18 = n10 + 6;
                    } else if ("LineNumberTable".equals(string7)) {
                        if (!bl3) {
                            n11 = n10 + 8;
                            for (int i3 = this.a(n10 + 6); i3 > 0; --i3) {
                                int n31 = this.a(n11);
                                if (cvArray[n31] == null) {
                                    cm.a((int)n31, (cv[])cvArray).a |= 1;
                                }
                                cvArray[n31].b = this.a(n11 + 2);
                                n11 += 4;
                            }
                        }
                    } else if ("StackMapTable".equals(string7)) {
                        if ((n2 & 4) == 0) {
                            n3 = n10 + 8;
                            n22 = this.a(n10 + 6);
                        }
                    } else if ("StackMap".equals(string7) && (n2 & 4) == 0) {
                        n3 = n10 + 8;
                        n22 = this.a(n10 + 6);
                        bl5 = false;
                    }
                    n10 += 6 + this.c(n10 + 2);
                    --n19;
                }
                if (n3 != 0) {
                    objectArray = new Object[n6];
                    objectArray2 = new Object[n23];
                    if (bl4) {
                        int n32 = 0;
                        if ((n9 & 8) == 0) {
                            if ("<init>".equals(string)) {
                                ++n32;
                                objectArray[0] = cz.g;
                            } else {
                                ++n32;
                                cm cm5 = this;
                                objectArray[0] = cm5.b(cm5.e + 2, cArray);
                            }
                        }
                        n19 = 1;
                        block64: while (true) {
                            int n33 = n19;
                            switch (string2.charAt(n19++)) {
                                case 'B': 
                                case 'C': 
                                case 'I': 
                                case 'S': 
                                case 'Z': {
                                    objectArray[n32++] = cz.b;
                                    continue block64;
                                }
                                case 'F': {
                                    objectArray[n32++] = cz.c;
                                    continue block64;
                                }
                                case 'J': {
                                    objectArray[n32++] = cz.e;
                                    continue block64;
                                }
                                case 'D': {
                                    objectArray[n32++] = cz.d;
                                    continue block64;
                                }
                                case '[': {
                                    while (string2.charAt(n19) == '[') {
                                        ++n19;
                                    }
                                    if (string2.charAt(n19) == 'L') {
                                        ++n19;
                                        while (string2.charAt(n19) != ';') {
                                            ++n19;
                                        }
                                    }
                                    objectArray[n32++] = string2.substring(n33, ++n19);
                                    continue block64;
                                }
                                case 'L': {
                                    while (string2.charAt(n19) != ';') {
                                        ++n19;
                                    }
                                    objectArray[n32++] = string2.substring(n33 + 1, n19++);
                                    continue block64;
                                }
                            }
                            break;
                        }
                        n27 = n32;
                    }
                    n26 = -1;
                }
                n10 = n24;
                block68: while (n10 < n16) {
                    n11 = n10 - n24;
                    cv cv5 = cvArray[n11];
                    if (cv5 != null) {
                        object4.visitLabel(cv5);
                        if (!bl3 && cv5.b > 0) {
                            object4.visitLineNumber(cv5.b, cv5);
                        }
                    }
                    while (objectArray != null && (n26 == n11 || n26 == -1)) {
                        if (!bl5 || bl4) {
                            object4.visitFrame(-1, n27, objectArray, n29, objectArray2);
                        } else if (n26 != -1) {
                            object4.visitFrame(n25, n28, objectArray, n29, objectArray2);
                        }
                        if (n22 > 0) {
                            int n34;
                            if (bl5) {
                                n9 = byArray[n3++] & 0xFF;
                            } else {
                                n9 = 255;
                                n26 = -1;
                            }
                            n28 = 0;
                            if (n9 < 64) {
                                n34 = n9;
                                n25 = 3;
                                n29 = 0;
                            } else if (n9 < 128) {
                                n34 = n9 - 64;
                                n3 = this.a(objectArray2, 0, n3, cArray, cvArray);
                                n25 = 4;
                                n29 = 1;
                            } else {
                                n34 = this.a(n3);
                                n3 += 2;
                                if (n9 == 247) {
                                    n3 = this.a(objectArray2, 0, n3, cArray, cvArray);
                                    n25 = 4;
                                    n29 = 1;
                                } else if (n9 >= 248 && n9 < 251) {
                                    n25 = 2;
                                    n28 = 251 - n9;
                                    n27 -= n28;
                                    n29 = 0;
                                } else if (n9 == 251) {
                                    n25 = 3;
                                    n29 = 0;
                                } else if (n9 < 255) {
                                    n19 = bl4 ? n27 : 0;
                                    for (int i4 = n9 - 251; i4 > 0; --i4) {
                                        n3 = this.a(objectArray, n19++, n3, cArray, cvArray);
                                    }
                                    n25 = 1;
                                    n28 = n9 - 251;
                                    n27 += n28;
                                    n29 = 0;
                                } else {
                                    int n35;
                                    n25 = 0;
                                    n28 = n27 = this.a(n3);
                                    n3 += 2;
                                    n19 = 0;
                                    for (n35 = n27; n35 > 0; --n35) {
                                        n3 = this.a(objectArray, n19++, n3, cArray, cvArray);
                                    }
                                    n35 = n29 = this.a(n3);
                                    n3 += 2;
                                    n19 = 0;
                                    while (n35 > 0) {
                                        n3 = this.a(objectArray2, n19++, n3, cArray, cvArray);
                                        --n35;
                                    }
                                }
                            }
                            cm.a(n26 += n34 + 1, cvArray);
                            --n22;
                            continue;
                        }
                        objectArray = null;
                    }
                    n9 = byArray[n10] & 0xFF;
                    switch (co.a[n9]) {
                        case 0: {
                            object4.visitInsn(n9);
                            ++n10;
                            continue block68;
                        }
                        case 4: {
                            if (n9 > 54) {
                                object4.visitVarInsn(54 + ((n9 -= 59) >> 2), n9 & 3);
                            } else {
                                object4.visitVarInsn(21 + ((n9 -= 26) >> 2), n9 & 3);
                            }
                            ++n10;
                            continue block68;
                        }
                        case 8: {
                            object4.visitJumpInsn(n9, cvArray[n11 + this.b(n10 + 1)]);
                            n10 += 3;
                            continue block68;
                        }
                        case 9: {
                            object4.visitJumpInsn(n9 - 33, cvArray[n11 + this.c(n10 + 1)]);
                            n10 += 5;
                            continue block68;
                        }
                        case 16: {
                            n9 = byArray[n10 + 1] & 0xFF;
                            if (n9 == 132) {
                                object4.visitIincInsn(this.a(n10 + 2), this.b(n10 + 4));
                                n10 += 6;
                                continue block68;
                            }
                            object4.visitVarInsn(n9, this.a(n10 + 2));
                            n10 += 4;
                            continue block68;
                        }
                        case 13: {
                            n10 = n10 + 4 - (n11 & 3);
                            int n36 = n11 + this.c(n10);
                            int n37 = this.c(n10 + 4);
                            int n38 = this.c(n10 + 8);
                            n10 += 12;
                            cv[] cvArray2 = new cv[n38 - n37 + 1];
                            for (n19 = 0; n19 < cvArray2.length; ++n19) {
                                cvArray2[n19] = cvArray[n11 + this.c(n10)];
                                n10 += 4;
                            }
                            object4.visitTableSwitchInsn(n37, n38, cvArray[n36], cvArray2);
                            continue block68;
                        }
                        case 14: {
                            n10 = n10 + 4 - (n11 & 3);
                            int n39 = n11 + this.c(n10);
                            n19 = this.c(n10 + 4);
                            n10 += 8;
                            object6 = new int[n19];
                            cv[] cvArray3 = new cv[n19];
                            for (n19 = 0; n19 < ((int[])object6).length; ++n19) {
                                object6[n19] = this.c(n10);
                                cvArray3[n19] = cvArray[n11 + this.c(n10 + 4)];
                                n10 += 8;
                            }
                            object4.visitLookupSwitchInsn(cvArray[n39], (int[])object6, cvArray3);
                            continue block68;
                        }
                        case 3: {
                            object4.visitVarInsn(n9, byArray[n10 + 1] & 0xFF);
                            n10 += 2;
                            continue block68;
                        }
                        case 1: {
                            object4.visitIntInsn(n9, byArray[n10 + 1]);
                            n10 += 2;
                            continue block68;
                        }
                        case 2: {
                            object4.visitIntInsn(n9, this.b(n10 + 1));
                            n10 += 3;
                            continue block68;
                        }
                        case 10: {
                            object4.visitLdcInsn(this.c(byArray[n10 + 1] & 0xFF, cArray));
                            n10 += 2;
                            continue block68;
                        }
                        case 11: {
                            cm cm6 = this;
                            object4.visitLdcInsn(cm6.c(cm6.a(n10 + 1), cArray));
                            n10 += 3;
                            continue block68;
                        }
                        case 6: 
                        case 7: {
                            int n40 = this.b[this.a(n10 + 1)];
                            String string8 = this.b(n40, cArray);
                            n40 = this.b[this.a(n40 + 2)];
                            String string9 = this.a(n40, cArray);
                            String string10 = this.a(n40 + 2, cArray);
                            if (n9 < 182) {
                                object4.visitFieldInsn(n9, string8, string9, string10);
                            } else {
                                object4.visitMethodInsn(n9, string8, string9, string10);
                            }
                            if (n9 == 185) {
                                n10 += 5;
                                continue block68;
                            }
                            n10 += 3;
                            continue block68;
                        }
                        case 5: {
                            object4.visitTypeInsn(n9, this.b(n10 + 1, cArray));
                            n10 += 3;
                            continue block68;
                        }
                        case 12: {
                            object4.visitIincInsn(byArray[n10 + 1] & 0xFF, byArray[n10 + 2]);
                            n10 += 3;
                            continue block68;
                        }
                    }
                    object4.visitMultiANewArrayInsn(this.b(n10 + 1, cArray), byArray[n10 + 3] & 0xFF);
                    n10 += 4;
                }
                object = cvArray[n16 - n24];
                if (object != null) {
                    object4.visitLabel((cv)object);
                }
                if (!bl3 && n7 != 0) {
                    int[] nArray = null;
                    if (n18 != 0) {
                        int n41 = this.a(n18) * 3;
                        n11 = n18 + 2;
                        nArray = new int[n41];
                        while (n41 > 0) {
                            nArray[--n41] = n11 + 6;
                            nArray[--n41] = this.a(n11 + 8);
                            nArray[--n41] = this.a(n11);
                            n11 += 10;
                        }
                    }
                    n11 = n7 + 2;
                    for (int i5 = this.a(n7); i5 > 0; --i5) {
                        int n42 = this.a(n11);
                        int n43 = this.a(n11 + 2);
                        int n44 = this.a(n11 + 8);
                        object6 = null;
                        if (nArray != null) {
                            for (int i6 = 0; i6 < nArray.length; i6 += 3) {
                                if (nArray[i6] != n42 || nArray[i6 + 1] != n44) continue;
                                object6 = this.a(nArray[i6 + 2], cArray);
                                break;
                            }
                        }
                        object4.visitLocalVariable(this.a(n11 + 4, cArray), this.a(n11 + 6, cArray), (String)object6, cvArray[n42], cvArray[n42 + n43], n44);
                        n11 += 10;
                    }
                }
                object4.visitMaxs(n23, n6);
            }
            if (object4 != null) {
                object4.visitEnd();
            }
            --n5;
        }
        cn2.visitEnd();
    }

    private void a(int n2, String string, char[] cArray, boolean bl2, cx cx2) {
        ch ch2;
        int n3;
        int n4 = this.a[n2++] & 0xFF;
        int n5 = cA.c(string).length - n4;
        for (n3 = 0; n3 < n5; ++n3) {
            ch2 = cx2.visitParameterAnnotation(n3, "Ljava/lang/Synthetic;", false);
            if (ch2 == null) continue;
            ch2.a();
        }
        while (n3 < n4 + n5) {
            int n6 = this.a(n2);
            n2 += 2;
            while (n6 > 0) {
                ch2 = cx2.visitParameterAnnotation(n3, this.a(n2, cArray), bl2);
                n2 = this.a(n2 + 2, cArray, true, ch2);
                --n6;
            }
            ++n3;
        }
    }

    private int a(int n2, char[] cArray, boolean bl2, ch ch2) {
        int n3 = this.a(n2);
        n2 += 2;
        if (bl2) {
            while (n3 > 0) {
                n2 = this.a(n2 + 2, cArray, this.a(n2, cArray), ch2);
                --n3;
            }
        } else {
            while (n3 > 0) {
                n2 = this.a(n2, cArray, null, ch2);
                --n3;
            }
        }
        if (ch2 != null) {
            ch2.a();
        }
        return n2;
    }

    private int a(int n2, char[] objectArray, String string, ch ch2) {
        if (ch2 == null) {
            switch (this.a[n2] & 0xFF) {
                case 101: {
                    return n2 + 5;
                }
                case 64: {
                    return this.a(n2 + 3, (char[])objectArray, true, null);
                }
                case 91: {
                    return this.a(n2 + 1, (char[])objectArray, false, null);
                }
            }
            return n2 + 3;
        }
        block5 : switch (this.a[n2++] & 0xFF) {
            case 68: 
            case 70: 
            case 73: 
            case 74: {
                cm cm2 = this;
                ch2.a(string, cm2.c(cm2.a(n2), (char[])objectArray));
                n2 += 2;
                break;
            }
            case 66: {
                cm cm3 = this;
                ch2.a(string, new Byte((byte)cm3.c(cm3.b[this.a(n2)])));
                n2 += 2;
                break;
            }
            case 90: {
                cm cm4 = this;
                ch2.a(string, cm4.c(cm4.b[this.a(n2)]) == 0 ? Boolean.FALSE : Boolean.TRUE);
                n2 += 2;
                break;
            }
            case 83: {
                cm cm5 = this;
                ch2.a(string, new Short((short)cm5.c(cm5.b[this.a(n2)])));
                n2 += 2;
                break;
            }
            case 67: {
                cm cm6 = this;
                ch2.a(string, new Character((char)cm6.c(cm6.b[this.a(n2)])));
                n2 += 2;
                break;
            }
            case 115: {
                ch2.a(string, (Object)this.a(n2, (char[])objectArray));
                n2 += 2;
                break;
            }
            case 101: {
                ch2.a(string, this.a(n2, (char[])objectArray), this.a(n2 + 2, (char[])objectArray));
                n2 += 4;
                break;
            }
            case 99: {
                ch2.a(string, cA.a(this.a(n2, (char[])objectArray)));
                n2 += 2;
                break;
            }
            case 64: {
                n2 = this.a(n2 + 2, (char[])objectArray, true, ch2.a(string, this.a(n2, (char[])objectArray)));
                break;
            }
            case 91: {
                int n3 = this.a(n2);
                n2 += 2;
                if (n3 == 0) {
                    return this.a(n2 - 2, (char[])objectArray, false, ch2.a(string));
                }
                switch (this.a[n2++] & 0xFF) {
                    case 66: {
                        objectArray = new byte[n3];
                        for (int i2 = 0; i2 < n3; ++i2) {
                            cm cm7 = this;
                            objectArray[i2] = (char)cm7.c(cm7.b[this.a(n2)]);
                            n2 += 3;
                        }
                        ch2.a(string, objectArray);
                        --n2;
                        break block5;
                    }
                    case 90: {
                        objectArray = new boolean[n3];
                        for (int i3 = 0; i3 < n3; ++i3) {
                            cm cm8 = this;
                            objectArray[i3] = cm8.c(cm8.b[this.a(n2)]) != 0 ? (char)'\u0001' : '\u0000';
                            n2 += 3;
                        }
                        ch2.a(string, objectArray);
                        --n2;
                        break block5;
                    }
                    case 83: {
                        objectArray = new short[n3];
                        for (int i4 = 0; i4 < n3; ++i4) {
                            cm cm9 = this;
                            objectArray[i4] = (short)cm9.c(cm9.b[this.a(n2)]);
                            n2 += 3;
                        }
                        ch2.a(string, objectArray);
                        --n2;
                        break block5;
                    }
                    case 67: {
                        objectArray = new char[n3];
                        for (int i5 = 0; i5 < n3; ++i5) {
                            cm cm10 = this;
                            objectArray[i5] = (char)cm10.c(cm10.b[this.a(n2)]);
                            n2 += 3;
                        }
                        ch2.a(string, objectArray);
                        --n2;
                        break block5;
                    }
                    case 73: {
                        objectArray = new int[n3];
                        for (int i6 = 0; i6 < n3; ++i6) {
                            cm cm11 = this;
                            objectArray[i6] = cm11.c(cm11.b[this.a(n2)]);
                            n2 += 3;
                        }
                        ch2.a(string, objectArray);
                        --n2;
                        break block5;
                    }
                    case 74: {
                        objectArray = new long[n3];
                        for (int i7 = 0; i7 < n3; ++i7) {
                            cm cm12 = this;
                            objectArray[i7] = (char)cm12.d(cm12.b[this.a(n2)]);
                            n2 += 3;
                        }
                        ch2.a(string, objectArray);
                        --n2;
                        break block5;
                    }
                    case 70: {
                        objectArray = new float[n3];
                        for (int i8 = 0; i8 < n3; ++i8) {
                            cm cm13 = this;
                            objectArray[i8] = (char)Float.intBitsToFloat(cm13.c(cm13.b[this.a(n2)]));
                            n2 += 3;
                        }
                        ch2.a(string, objectArray);
                        --n2;
                        break block5;
                    }
                    case 68: {
                        objectArray = new double[n3];
                        for (int i9 = 0; i9 < n3; ++i9) {
                            cm cm14 = this;
                            objectArray[i9] = (char)Double.longBitsToDouble(cm14.d(cm14.b[this.a(n2)]));
                            n2 += 3;
                        }
                        ch2.a(string, objectArray);
                        --n2;
                        break block5;
                    }
                }
                n2 = this.a(n2 - 3, (char[])objectArray, false, ch2.a(string));
            }
        }
        return n2;
    }

    private int a(Object[] objectArray, int n2, int n3, char[] cArray, cv[] cvArray) {
        int n4 = this.a[n3++] & 0xFF;
        switch (n4) {
            case 0: {
                objectArray[n2] = cz.a;
                break;
            }
            case 1: {
                objectArray[n2] = cz.b;
                break;
            }
            case 2: {
                objectArray[n2] = cz.c;
                break;
            }
            case 3: {
                objectArray[n2] = cz.d;
                break;
            }
            case 4: {
                objectArray[n2] = cz.e;
                break;
            }
            case 5: {
                objectArray[n2] = cz.f;
                break;
            }
            case 6: {
                objectArray[n2] = cz.g;
                break;
            }
            case 7: {
                objectArray[n2] = this.b(n3, cArray);
                n3 += 2;
                break;
            }
            default: {
                objectArray[n2] = cm.a(this.a(n3), cvArray);
                n3 += 2;
            }
        }
        return n3;
    }

    private static cv a(int n2, cv[] cvArray) {
        if (cvArray[n2] == null) {
            cvArray[n2] = new cv();
        }
        return cvArray[n2];
    }

    private cj a(cj[] cjArray, String string, int n2, int n3, char[] cArray, int n4, cv[] cvArray) {
        for (int i2 = 0; i2 < cjArray.length; ++i2) {
            if (!cjArray[i2].a.equals(string)) continue;
            return cjArray[i2].a(this, n2, n3);
        }
        return new cj(string).a(this, n2, n3);
    }

    private int a(int n2) {
        byte[] byArray = this.a;
        return (this.a[n2] & 0xFF) << 8 | byArray[n2 + 1] & 0xFF;
    }

    private short b(int n2) {
        byte[] byArray = this.a;
        return (short)((this.a[n2] & 0xFF) << 8 | byArray[n2 + 1] & 0xFF);
    }

    private int c(int n2) {
        byte[] byArray = this.a;
        return (this.a[n2] & 0xFF) << 24 | (byArray[n2 + 1] & 0xFF) << 16 | (byArray[n2 + 2] & 0xFF) << 8 | byArray[n2 + 3] & 0xFF;
    }

    private long d(int n2) {
        long l2 = this.c(n2);
        long l3 = (long)this.c(n2 + 4) & 0xFFFFFFFFL;
        return l2 << 32 | l3;
    }

    private String a(int n2, char[] cArray) {
        int n3 = this.a(n2);
        String string = this.c[n3];
        if (string != null) {
            return string;
        }
        int n4 = this.b[n3];
        this.c[n3] = this.a(n4 + 2, this.a(n4), cArray);
        return this.c[n3];
    }

    private String a(int n2, int n3, char[] cArray) {
        n3 = n2 + n3;
        byte[] byArray = this.a;
        int n4 = 0;
        block4: while (n2 < n3) {
            byte by2;
            int n5 = byArray[n2++] & 0xFF;
            switch (n5 >> 4) {
                case 0: 
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: 
                case 6: 
                case 7: {
                    cArray[n4++] = (char)n5;
                    continue block4;
                }
                case 12: 
                case 13: {
                    by2 = byArray[n2++];
                    cArray[n4++] = (char)((n5 & 0x1F) << 6 | by2 & 0x3F);
                    continue block4;
                }
            }
            by2 = byArray[n2++];
            byte by3 = byArray[n2++];
            cArray[n4++] = (char)((n5 & 0xF) << 12 | (by2 & 0x3F) << 6 | by3 & 0x3F);
        }
        return new String(cArray, 0, n4);
    }

    private String b(int n2, char[] cArray) {
        cm cm2 = this;
        return cm2.a(cm2.b[this.a(n2)], cArray);
    }

    private Object c(int n2, char[] cArray) {
        n2 = this.b[n2];
        switch (this.a[n2 - 1]) {
            case 3: {
                return new Integer(this.c(n2));
            }
            case 4: {
                return new Float(Float.intBitsToFloat(this.c(n2)));
            }
            case 5: {
                return new Long(this.d(n2));
            }
            case 6: {
                return new Double(Double.longBitsToDouble(this.d(n2)));
            }
            case 7: {
                return cA.b(this.a(n2, cArray));
            }
        }
        return this.a(n2, cArray);
    }
}

