package com.arthenica.mobileffmpeg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class Packages {
    private static final List<String> supportedExternalLibraries;

    static {
        ArrayList arrayList = new ArrayList();
        supportedExternalLibraries = arrayList;
        arrayList.add("fontconfig");
        arrayList.add("freetype");
        arrayList.add("fribidi");
        arrayList.add("gmp");
        arrayList.add("gnutls");
        arrayList.add("kvazaar");
        arrayList.add("mp3lame");
        arrayList.add("libaom");
        arrayList.add("libass");
        arrayList.add("iconv");
        arrayList.add("libilbc");
        arrayList.add("libtheora");
        arrayList.add("libvidstab");
        arrayList.add("libvorbis");
        arrayList.add("libvpx");
        arrayList.add("libwebp");
        arrayList.add("libxml2");
        arrayList.add("opencore-amr");
        arrayList.add("openh264");
        arrayList.add("opus");
        arrayList.add("rubberband");
        arrayList.add("sdl2");
        arrayList.add("shine");
        arrayList.add("snappy");
        arrayList.add("soxr");
        arrayList.add("speex");
        arrayList.add("tesseract");
        arrayList.add("twolame");
        arrayList.add("wavpack");
        arrayList.add("x264");
        arrayList.add("x265");
        arrayList.add("xvid");
    }

    public static List<String> getExternalLibraries() {
        String nativeBuildConf = AbiDetect.getNativeBuildConf();
        ArrayList arrayList = new ArrayList();
        for (String str : supportedExternalLibraries) {
            if (!nativeBuildConf.contains("enable-" + str)) {
                if (nativeBuildConf.contains("enable-lib" + str)) {
                }
            }
            arrayList.add(str);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0204  */
    /* JADX WARN: Code duplicated, block: B:139:0x020e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0256 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0258  */
    /* JADX WARN: Code duplicated, block: B:188:0x02a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:204:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:206:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:213:0x02f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:225:0x0314  */
    /* JADX WARN: Code duplicated, block: B:227:0x031a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:229:0x031d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x008c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    /* JADX WARN: Code duplicated, block: B:86:0x015e  */
    public static String getPackageName() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        List<String> externalLibraries = getExternalLibraries();
        boolean zContains = externalLibraries.contains("speex");
        boolean zContains2 = externalLibraries.contains("fribidi");
        boolean zContains3 = externalLibraries.contains("gnutls");
        boolean zContains4 = externalLibraries.contains("xvid");
        boolean z12 = true;
        boolean z13 = false;
        if (!zContains || !zContains2) {
            if (zContains) {
                z = false;
                z2 = true;
            } else {
                if (!zContains2) {
                    if (!zContains4) {
                        z = false;
                        z2 = false;
                        if (zContains3) {
                            z3 = false;
                            z4 = true;
                        }
                        z12 = false;
                    } else if (zContains3) {
                        z = false;
                        z2 = false;
                        z3 = true;
                        z4 = false;
                        z12 = false;
                    } else {
                        z = false;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                        z12 = false;
                        z5 = true;
                    }
                    z6 = z5;
                    z7 = z4;
                    z8 = z3;
                    z9 = z2;
                    z10 = z;
                    z11 = z13;
                    if (z12) {
                        return (!externalLibraries.contains("fontconfig") && externalLibraries.contains("freetype") && externalLibraries.contains("fribidi") && externalLibraries.contains("gmp") && externalLibraries.contains("gnutls") && externalLibraries.contains("kvazaar") && externalLibraries.contains("mp3lame") && externalLibraries.contains("libaom") && externalLibraries.contains("libass") && externalLibraries.contains("iconv") && externalLibraries.contains("libilbc") && externalLibraries.contains("libtheora") && externalLibraries.contains("libvidstab") && externalLibraries.contains("libvorbis") && externalLibraries.contains("libvpx") && externalLibraries.contains("libwebp") && externalLibraries.contains("libxml2") && externalLibraries.contains("opencore-amr") && externalLibraries.contains("opus") && externalLibraries.contains("shine") && externalLibraries.contains("snappy") && externalLibraries.contains("soxr") && externalLibraries.contains("speex") && externalLibraries.contains("twolame") && externalLibraries.contains("wavpack") && externalLibraries.contains("x264") && externalLibraries.contains("x265") && externalLibraries.contains("xvid")) ? "full-gpl" : "custom";
                    }
                    if (z11) {
                        return (!externalLibraries.contains("fontconfig") && externalLibraries.contains("freetype") && externalLibraries.contains("fribidi") && externalLibraries.contains("gmp") && externalLibraries.contains("gnutls") && externalLibraries.contains("kvazaar") && externalLibraries.contains("mp3lame") && externalLibraries.contains("libaom") && externalLibraries.contains("libass") && externalLibraries.contains("iconv") && externalLibraries.contains("libilbc") && externalLibraries.contains("libtheora") && externalLibraries.contains("libvorbis") && externalLibraries.contains("libvpx") && externalLibraries.contains("libwebp") && externalLibraries.contains("libxml2") && externalLibraries.contains("opencore-amr") && externalLibraries.contains("opus") && externalLibraries.contains("shine") && externalLibraries.contains("snappy") && externalLibraries.contains("soxr") && externalLibraries.contains("speex") && externalLibraries.contains("twolame") && externalLibraries.contains("wavpack")) ? "full" : "custom";
                    }
                    if (z10) {
                        return (!externalLibraries.contains("fontconfig") && externalLibraries.contains("freetype") && externalLibraries.contains("fribidi") && externalLibraries.contains("kvazaar") && externalLibraries.contains("libaom") && externalLibraries.contains("libass") && externalLibraries.contains("iconv") && externalLibraries.contains("libtheora") && externalLibraries.contains("libvpx") && externalLibraries.contains("libwebp") && externalLibraries.contains("snappy")) ? "video" : "custom";
                    }
                    if (z9) {
                        return (!externalLibraries.contains("mp3lame") && externalLibraries.contains("libilbc") && externalLibraries.contains("libvorbis") && externalLibraries.contains("opencore-amr") && externalLibraries.contains("opus") && externalLibraries.contains("shine") && externalLibraries.contains("soxr") && externalLibraries.contains("speex") && externalLibraries.contains("twolame") && externalLibraries.contains("wavpack")) ? "audio" : "custom";
                    }
                    if (z8) {
                        return (!externalLibraries.contains("gmp") && externalLibraries.contains("gnutls") && externalLibraries.contains("libvidstab") && externalLibraries.contains("x264") && externalLibraries.contains("x265") && externalLibraries.contains("xvid")) ? "https-gpl" : "custom";
                    }
                    if (z7) {
                        return (externalLibraries.contains("gmp") || !externalLibraries.contains("gnutls")) ? "custom" : "https";
                    }
                    if (z6) {
                        return (!externalLibraries.contains("libvidstab") && externalLibraries.contains("x264") && externalLibraries.contains("x265") && externalLibraries.contains("xvid")) ? "min-gpl" : "custom";
                    }
                    if (externalLibraries.size() == 0) {
                        return "min";
                    }
                    return "custom";
                }
                z = true;
                z2 = false;
            }
            z3 = false;
            z4 = false;
            z12 = false;
        } else if (zContains4) {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z12 = false;
            z13 = true;
        }
        z5 = false;
        z6 = z5;
        z7 = z4;
        z8 = z3;
        z9 = z2;
        z10 = z;
        z11 = z13;
        if (z12) {
            if (!externalLibraries.contains("fontconfig")) {
            }
        }
        if (z11) {
            if (!externalLibraries.contains("fontconfig")) {
            }
        }
        if (z10) {
            if (!externalLibraries.contains("fontconfig")) {
            }
        }
        if (z9) {
            if (!externalLibraries.contains("mp3lame")) {
            }
        }
        if (z8) {
            if (!externalLibraries.contains("gmp")) {
            }
        }
        if (z7) {
            if (externalLibraries.contains("gmp")) {
            }
        }
        if (z6) {
            if (!externalLibraries.contains("libvidstab")) {
            }
        }
        if (externalLibraries.size() == 0) {
            return "min";
        }
        return "custom";
    }
}
