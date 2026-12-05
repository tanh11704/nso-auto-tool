package defpackage;

import android.util.ArrayMap;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: XmlUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ez {
    public static final HashMap a(FileInputStream fileInputStream) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setInput(fileInputStream, "UTF-8");
        String[] strArr = new String[1];
        int eventType = xmlPullParserNewPullParser.getEventType();
        while (eventType != 2) {
            if (eventType == 3) {
                throw new XmlPullParserException(Wn.h(xmlPullParserNewPullParser, new StringBuilder("Unexpected end tag at: ")));
            }
            if (eventType == 4) {
                throw new XmlPullParserException("Unexpected text: " + xmlPullParserNewPullParser.getText());
            }
            eventType = xmlPullParserNewPullParser.next();
            if (eventType == 1) {
                throw new XmlPullParserException("Unexpected end of document");
            }
        }
        return (HashMap) b(xmlPullParserNewPullParser, strArr, false);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object b(XmlPullParser xmlPullParser, String[] strArr, boolean z) throws XmlPullParserException, IOException {
        int next;
        byte b;
        Object objValueOf;
        char c;
        Object obj;
        Object obj2 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        String name = xmlPullParser.getName();
        char c2 = 0;
        if (!name.equals("null")) {
            if (name.equals("string")) {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int next2 = xmlPullParser.next();
                    if (next2 == 1) {
                        throw new XmlPullParserException("Unexpected end of document in <string>");
                    }
                    if (next2 == 3) {
                        if (!xmlPullParser.getName().equals("string")) {
                            throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Unexpected end tag in <string>: ")));
                        }
                        strArr[0] = attributeValue;
                        return sb.toString();
                    }
                    if (next2 == 4) {
                        sb.append(xmlPullParser.getText());
                    } else if (next2 == 2) {
                        throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Unexpected start tag in <string>: ")));
                    }
                }
            } else {
                try {
                    switch (name.hashCode()) {
                        case -1325958191:
                            if (name.equals("double")) {
                                b = 3;
                            } else {
                                b = -1;
                            }
                            break;
                        case 104431:
                            if (name.equals("int")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                            break;
                        case 3327612:
                            if (name.equals("long")) {
                                b = 1;
                            } else {
                                b = -1;
                            }
                            break;
                        case 64711720:
                            if (name.equals("boolean")) {
                                b = 4;
                            } else {
                                b = -1;
                            }
                            break;
                        case 97526364:
                            if (name.equals("float")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 0) {
                        objValueOf = Integer.valueOf(Integer.parseInt(xmlPullParser.getAttributeValue(null, "value")));
                    } else if (b == 1) {
                        objValueOf = Long.valueOf(xmlPullParser.getAttributeValue(null, "value"));
                    } else if (b == 2) {
                        objValueOf = new Float(xmlPullParser.getAttributeValue(null, "value"));
                    } else if (b != 3) {
                        objValueOf = b != 4 ? null : Boolean.valueOf(xmlPullParser.getAttributeValue(null, "value"));
                    } else {
                        objValueOf = new Double(xmlPullParser.getAttributeValue(null, "value"));
                    }
                    if (objValueOf != null) {
                        obj2 = objValueOf;
                    } else {
                        if (name.equals("byte-array")) {
                            try {
                                int i = Integer.parseInt(xmlPullParser.getAttributeValue(null, "num"));
                                byte[] bArr = new byte[i];
                                int eventType = xmlPullParser.getEventType();
                                do {
                                    if (eventType == 4) {
                                        if (i > 0) {
                                            String text = xmlPullParser.getText();
                                            if (text == null || text.length() != i * 2) {
                                                throw new XmlPullParserException(P5.l("Invalid value found in byte-array: ", text));
                                            }
                                            for (int i2 = 0; i2 < i; i2++) {
                                                int i3 = i2 * 2;
                                                char cCharAt = text.charAt(i3);
                                                char cCharAt2 = text.charAt(i3 + 1);
                                                bArr[i2] = (byte) (((cCharAt2 > 'a' ? cCharAt2 - 'W' : cCharAt2 - '0') & 15) | (((cCharAt > 'a' ? cCharAt - 'W' : cCharAt - '0') & 15) << 4));
                                            }
                                        }
                                    } else if (eventType == 3) {
                                        if (!xmlPullParser.getName().equals("byte-array")) {
                                            throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected byte-array end tag at: ")));
                                        }
                                        strArr[0] = attributeValue;
                                        return bArr;
                                    }
                                    eventType = xmlPullParser.next();
                                } while (eventType != 1);
                                throw new XmlPullParserException("Document ended before byte-array end tag");
                            } catch (NullPointerException unused) {
                                throw new XmlPullParserException("Need num attribute in byte-array");
                            } catch (NumberFormatException unused2) {
                                throw new XmlPullParserException("Not a number in num attribute in byte-array");
                            }
                        }
                        if (name.equals("int-array")) {
                            try {
                                int i4 = Integer.parseInt(xmlPullParser.getAttributeValue(null, "num"));
                                xmlPullParser.next();
                                int[] iArr = new int[i4];
                                int eventType2 = xmlPullParser.getEventType();
                                int i5 = 0;
                                while (true) {
                                    if (eventType2 == 2) {
                                        if (!xmlPullParser.getName().equals("item")) {
                                            throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected item tag at: ")));
                                        }
                                        try {
                                            iArr[i5] = Integer.parseInt(xmlPullParser.getAttributeValue(null, "value"));
                                        } catch (NullPointerException unused3) {
                                            throw new XmlPullParserException("Need value attribute in item");
                                        } catch (NumberFormatException unused4) {
                                            throw new XmlPullParserException("Not a number in value attribute in item");
                                        }
                                    } else if (eventType2 == 3) {
                                        if (xmlPullParser.getName().equals("int-array")) {
                                            strArr[c2] = attributeValue;
                                            return iArr;
                                        }
                                        if (!xmlPullParser.getName().equals("item")) {
                                            throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected int-array end tag at: ")));
                                        }
                                        i5++;
                                    }
                                    eventType2 = xmlPullParser.next();
                                    if (eventType2 == 1) {
                                        throw new XmlPullParserException("Document ended before int-array end tag");
                                    }
                                    c2 = 0;
                                }
                            } catch (NullPointerException unused5) {
                                throw new XmlPullParserException("Need num attribute in int-array");
                            } catch (NumberFormatException unused6) {
                                throw new XmlPullParserException("Not a number in num attribute in int-array");
                            }
                        } else {
                            if (name.equals("long-array")) {
                                try {
                                    int i6 = Integer.parseInt(xmlPullParser.getAttributeValue(null, "num"));
                                    xmlPullParser.next();
                                    long[] jArr = new long[i6];
                                    int eventType3 = xmlPullParser.getEventType();
                                    int i7 = 0;
                                    do {
                                        if (eventType3 == 2) {
                                            if (!xmlPullParser.getName().equals("item")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected item tag at: ")));
                                            }
                                            try {
                                                jArr[i7] = Long.parseLong(xmlPullParser.getAttributeValue(null, "value"));
                                            } catch (NullPointerException unused7) {
                                                throw new XmlPullParserException("Need value attribute in item");
                                            } catch (NumberFormatException unused8) {
                                                throw new XmlPullParserException("Not a number in value attribute in item");
                                            }
                                        } else if (eventType3 == 3) {
                                            if (xmlPullParser.getName().equals("long-array")) {
                                                strArr[0] = attributeValue;
                                                return jArr;
                                            }
                                            if (!xmlPullParser.getName().equals("item")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected long-array end tag at: ")));
                                            }
                                            i7++;
                                        }
                                        eventType3 = xmlPullParser.next();
                                    } while (eventType3 != 1);
                                    throw new XmlPullParserException("Document ended before long-array end tag");
                                } catch (NullPointerException unused9) {
                                    throw new XmlPullParserException("Need num attribute in long-array");
                                } catch (NumberFormatException unused10) {
                                    throw new XmlPullParserException("Not a number in num attribute in long-array");
                                }
                            }
                            if (name.equals("double-array")) {
                                try {
                                    int i8 = Integer.parseInt(xmlPullParser.getAttributeValue(null, "num"));
                                    xmlPullParser.next();
                                    double[] dArr = new double[i8];
                                    int eventType4 = xmlPullParser.getEventType();
                                    int i9 = 0;
                                    do {
                                        if (eventType4 == 2) {
                                            if (!xmlPullParser.getName().equals("item")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected item tag at: ")));
                                            }
                                            try {
                                                dArr[i9] = Double.parseDouble(xmlPullParser.getAttributeValue(null, "value"));
                                            } catch (NullPointerException unused11) {
                                                throw new XmlPullParserException("Need value attribute in item");
                                            } catch (NumberFormatException unused12) {
                                                throw new XmlPullParserException("Not a number in value attribute in item");
                                            }
                                        } else if (eventType4 == 3) {
                                            if (xmlPullParser.getName().equals("double-array")) {
                                                strArr[0] = attributeValue;
                                                return dArr;
                                            }
                                            if (!xmlPullParser.getName().equals("item")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected double-array end tag at: ")));
                                            }
                                            i9++;
                                        }
                                        eventType4 = xmlPullParser.next();
                                    } while (eventType4 != 1);
                                    throw new XmlPullParserException("Document ended before double-array end tag");
                                } catch (NullPointerException unused13) {
                                    throw new XmlPullParserException("Need num attribute in double-array");
                                } catch (NumberFormatException unused14) {
                                    throw new XmlPullParserException("Not a number in num attribute in double-array");
                                }
                            }
                            if (name.equals("string-array")) {
                                try {
                                    int i10 = Integer.parseInt(xmlPullParser.getAttributeValue(null, "num"));
                                    xmlPullParser.next();
                                    String[] strArr2 = new String[i10];
                                    int eventType5 = xmlPullParser.getEventType();
                                    int i11 = 0;
                                    do {
                                        if (eventType5 == 2) {
                                            if (!xmlPullParser.getName().equals("item")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected item tag at: ")));
                                            }
                                            try {
                                                strArr2[i11] = xmlPullParser.getAttributeValue(null, "value");
                                            } catch (NullPointerException unused15) {
                                                throw new XmlPullParserException("Need value attribute in item");
                                            } catch (NumberFormatException unused16) {
                                                throw new XmlPullParserException("Not a number in value attribute in item");
                                            }
                                        } else if (eventType5 == 3) {
                                            if (xmlPullParser.getName().equals("string-array")) {
                                                strArr[0] = attributeValue;
                                                return strArr2;
                                            }
                                            if (!xmlPullParser.getName().equals("item")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected string-array end tag at: ")));
                                            }
                                            i11++;
                                        }
                                        eventType5 = xmlPullParser.next();
                                    } while (eventType5 != 1);
                                    throw new XmlPullParserException("Document ended before string-array end tag");
                                } catch (NullPointerException unused17) {
                                    throw new XmlPullParserException("Need num attribute in string-array");
                                } catch (NumberFormatException unused18) {
                                    throw new XmlPullParserException("Not a number in num attribute in string-array");
                                }
                            }
                            if (name.equals("boolean-array")) {
                                try {
                                    int i12 = Integer.parseInt(xmlPullParser.getAttributeValue(null, "num"));
                                    xmlPullParser.next();
                                    boolean[] zArr = new boolean[i12];
                                    int eventType6 = xmlPullParser.getEventType();
                                    int i13 = 0;
                                    do {
                                        if (eventType6 == 2) {
                                            if (!xmlPullParser.getName().equals("item")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected item tag at: ")));
                                            }
                                            try {
                                                zArr[i13] = Boolean.parseBoolean(xmlPullParser.getAttributeValue(null, "value"));
                                            } catch (NullPointerException unused19) {
                                                throw new XmlPullParserException("Need value attribute in item");
                                            } catch (NumberFormatException unused20) {
                                                throw new XmlPullParserException("Not a number in value attribute in item");
                                            }
                                        } else if (eventType6 == 3) {
                                            if (xmlPullParser.getName().equals("boolean-array")) {
                                                strArr[0] = attributeValue;
                                                return zArr;
                                            }
                                            if (!xmlPullParser.getName().equals("item")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected boolean-array end tag at: ")));
                                            }
                                            i13++;
                                        }
                                        eventType6 = xmlPullParser.next();
                                    } while (eventType6 != 1);
                                    throw new XmlPullParserException("Document ended before boolean-array end tag");
                                } catch (NullPointerException unused21) {
                                    throw new XmlPullParserException("Need num attribute in string-array");
                                } catch (NumberFormatException unused22) {
                                    throw new XmlPullParserException("Not a number in num attribute in string-array");
                                }
                            }
                            if (name.equals("map")) {
                                xmlPullParser.next();
                                if (z) {
                                    ArrayMap arrayMap = new ArrayMap();
                                    int eventType7 = xmlPullParser.getEventType();
                                    do {
                                        if (eventType7 == 2) {
                                            arrayMap.put(strArr[0], b(xmlPullParser, strArr, true));
                                        } else if (eventType7 == 3) {
                                            if (!xmlPullParser.getName().equals("map")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected map end tag at: ")));
                                            }
                                            c = 0;
                                            obj = arrayMap;
                                        }
                                        eventType7 = xmlPullParser.next();
                                    } while (eventType7 != 1);
                                    throw new XmlPullParserException("Document ended before map end tag");
                                }
                                HashMap map = new HashMap();
                                int eventType8 = xmlPullParser.getEventType();
                                do {
                                    if (eventType8 == 2) {
                                        map.put(strArr[0], b(xmlPullParser, strArr, false));
                                    } else {
                                        c = 0;
                                        if (eventType8 == 3) {
                                            obj = map;
                                            if (!xmlPullParser.getName().equals("map")) {
                                                throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected map end tag at: ")));
                                            }
                                        }
                                    }
                                    eventType8 = xmlPullParser.next();
                                } while (eventType8 != 1);
                                throw new XmlPullParserException("Document ended before map end tag");
                                strArr[c] = attributeValue;
                                return obj;
                            }
                            if (name.equals("list")) {
                                xmlPullParser.next();
                                ArrayList arrayList = new ArrayList();
                                int eventType9 = xmlPullParser.getEventType();
                                do {
                                    if (eventType9 == 2) {
                                        arrayList.add(b(xmlPullParser, strArr, z));
                                    } else if (eventType9 == 3) {
                                        if (!xmlPullParser.getName().equals("list")) {
                                            throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected list end tag at: ")));
                                        }
                                        strArr[0] = attributeValue;
                                        return arrayList;
                                    }
                                    eventType9 = xmlPullParser.next();
                                } while (eventType9 != 1);
                                throw new XmlPullParserException("Document ended before list end tag");
                            }
                            if (!name.equals("set")) {
                                throw new XmlPullParserException("Unknown tag: ".concat(name));
                            }
                            xmlPullParser.next();
                            HashSet hashSet = new HashSet();
                            int eventType10 = xmlPullParser.getEventType();
                            while (true) {
                                if (eventType10 == 2) {
                                    hashSet.add(b(xmlPullParser, strArr, z));
                                } else if (eventType10 == 3) {
                                    if (!xmlPullParser.getName().equals("set")) {
                                        throw new XmlPullParserException(Wn.h(xmlPullParser, new StringBuilder("Expected set end tag at: ")));
                                    }
                                    strArr[0] = attributeValue;
                                    return hashSet;
                                }
                                int next3 = xmlPullParser.next();
                                if (next3 == 1) {
                                    throw new XmlPullParserException("Document ended before set end tag");
                                }
                                eventType10 = next3;
                            }
                        }
                    }
                } catch (NullPointerException unused23) {
                    throw new XmlPullParserException(V0.r("Need value attribute in <", name, ">"));
                } catch (NumberFormatException unused24) {
                    throw new XmlPullParserException(V0.r("Not a number in value attribute in <", name, ">"));
                }
            }
        }
        do {
            next = xmlPullParser.next();
            if (next == 1) {
                throw new XmlPullParserException(V0.r("Unexpected end of document in <", name, ">"));
            }
            if (next == 3) {
                if (!xmlPullParser.getName().equals(name)) {
                    throw new XmlPullParserException(Wn.h(xmlPullParser, P5.n("Unexpected end tag in <", name, ">: ")));
                }
                strArr[0] = attributeValue;
                return obj2;
            }
            if (next == 4) {
                throw new XmlPullParserException(Wn.h(xmlPullParser, P5.n("Unexpected text in <", name, ">: ")));
            }
        } while (next != 2);
        throw new XmlPullParserException(Wn.h(xmlPullParser, P5.n("Unexpected start tag in <", name, ">: ")));
    }
}
