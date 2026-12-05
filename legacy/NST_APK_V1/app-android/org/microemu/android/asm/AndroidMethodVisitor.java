package org.microemu.android.asm;

import defpackage.C0621pj;
import defpackage.Ul;
import java.util.ArrayList;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AndroidMethodVisitor extends Ul {
    static boolean USE_PANIC_LOGGING = false;
    private final ArrayList<C0621pj> exceptionHandlers;

    public AndroidMethodVisitor(Ul ul) {
        super(589824, ul);
        this.exceptionHandlers = new ArrayList<>();
    }

    private void injectGetPropertyEncoding() {
        this.mv.visitLdcInsn("microedition.encoding");
        this.mv.visitMethodInsn(184, "java/lang/System", "getProperty", "(Ljava/lang/String;)Ljava/lang/String;", false);
    }

    @Override // defpackage.Ul
    public void visitFieldInsn(int i, String str, String str2, String str3) {
        super.visitFieldInsn(i, str.replace("java/util/Timer", "javax/microedition/shell/custom/Timer"), str2, str3.replace("java/util/Timer", "javax/microedition/shell/custom/Timer"));
    }

    @Override // defpackage.Ul
    public void visitLabel(C0621pj c0621pj) {
        this.mv.visitLabel(c0621pj);
        if (USE_PANIC_LOGGING && this.exceptionHandlers.contains(c0621pj)) {
            this.mv.visitInsn(89);
            this.mv.visitMethodInsn(182, "java/lang/Throwable", "printStackTrace", "()V", false);
        }
    }

    @Override // defpackage.Ul
    public void visitMethodInsn(int i, String str, String str2, String str3, boolean z) {
        String str4 = str;
        String str5 = str2;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -2083121403:
                if (str4.equals("java/lang/String")) {
                    b = 0;
                }
                break;
            case -2078463709:
                if (str4.equals("java/lang/System")) {
                    b = 1;
                }
                break;
            case -2065578754:
                if (str4.equals("java/lang/Thread")) {
                    b = 2;
                }
                break;
            case -1851912047:
                if (str4.equals("java/io/PrintStream")) {
                    b = 3;
                }
                break;
            case -1774041620:
                if (str4.equals("com/siemens/mp/io/Connection")) {
                    b = 4;
                }
                break;
            case -1224193098:
                if (str4.equals("java/io/ByteArrayOutputStream")) {
                    b = 5;
                }
                break;
            case 279519461:
                if (str4.equals("java/util/Timer")) {
                    b = 6;
                }
                break;
            case 906479185:
                if (str4.equals("java/io/InputStreamReader")) {
                    b = 7;
                }
                break;
            case 1144606512:
                if (str4.equals("java/io/OutputStreamWriter")) {
                    b = 8;
                }
                break;
            case 1675350026:
                if (str4.equals("java/util/TimerTask")) {
                    b = 9;
                }
                break;
            case 1995981828:
                if (str4.equals("java/lang/Class")) {
                    b = 10;
                }
                break;
        }
        switch (b) {
            case 0:
                if (str5.equals("<init>") && str3.startsWith("([B") && !str3.endsWith("Ljava/lang/String;)V")) {
                    injectGetPropertyEncoding();
                    StringBuilder sb = new StringBuilder(str3.length() + 18);
                    sb.append(str3);
                    this.mv.visitMethodInsn(i, str, str2, sb.insert(str3.length() - 2, "Ljava/lang/String;").toString(), z);
                    return;
                }
                if (str5.equals("getBytes") && str3.equals("()[B")) {
                    injectGetPropertyEncoding();
                    this.mv.visitMethodInsn(i, str, str2, "(Ljava/lang/String;)[B", z);
                    return;
                }
                break;
            case 1:
                if (i == 184 && str5.equals("getProperty")) {
                    this.mv.visitMethodInsn(i, "javax/microedition/shell/MidletSystem", str2, str3, z);
                    return;
                }
                break;
            case 2:
                if (str5.equals("yield")) {
                    this.mv.visitLdcInsn(1L);
                    this.mv.visitMethodInsn(i, str, "sleep", "(J)V", false);
                    return;
                }
                break;
            case 3:
                if (str5.equals("<init>") && str3.equals("(Ljava/io/OutputStream;)V")) {
                    this.mv.visitInsn(3);
                    injectGetPropertyEncoding();
                    this.mv.visitMethodInsn(i, str, str2, "(Ljava/io/OutputStream;ZLjava/lang/String;)V", z);
                    return;
                }
                break;
            case 4:
                if (i == 184 && str5.equals("setListener")) {
                    str5 = "setListenerCompat";
                }
                break;
            case 5:
                if (str5.equals("toString") && str3.equals("()Ljava/lang/String;")) {
                    injectGetPropertyEncoding();
                    this.mv.visitMethodInsn(i, str, str2, "(Ljava/lang/String;)Ljava/lang/String;", z);
                    return;
                }
                break;
            case 6:
                str4 = "javax/microedition/shell/custom/Timer";
                break;
            case 7:
                if (str5.equals("<init>") && str3.equals("(Ljava/io/InputStream;)V")) {
                    injectGetPropertyEncoding();
                    this.mv.visitMethodInsn(i, str, str2, "(Ljava/io/InputStream;Ljava/lang/String;)V", z);
                    return;
                }
                break;
            case 8:
                if (str5.equals("<init>") && str3.equals("(Ljava/io/OutputStream;)V")) {
                    injectGetPropertyEncoding();
                    this.mv.visitMethodInsn(i, str, str2, "(Ljava/io/OutputStream;Ljava/lang/String;)V", z);
                    return;
                }
                break;
            case 9:
                str4 = "javax/microedition/shell/custom/TimerTask";
                break;
            case 10:
                if (str5.equals("getResourceAsStream")) {
                    this.mv.visitMethodInsn(184, "javax/microedition/util/ContextHolder", str2, "(Ljava/lang/Class;Ljava/lang/String;)Ljava/io/InputStream;", z);
                    return;
                }
                break;
        }
        this.mv.visitMethodInsn(i, str4, str5, str3.replace("java/util/Timer", "javax/microedition/shell/custom/Timer"), z);
    }

    @Override // defpackage.Ul
    public void visitMultiANewArrayInsn(String str, int i) {
        super.visitMultiANewArrayInsn(str.replace("java/util/Timer", "javax/microedition/shell/custom/Timer"), i);
    }

    @Override // defpackage.Ul
    public void visitTryCatchBlock(C0621pj c0621pj, C0621pj c0621pj2, C0621pj c0621pj3, String str) {
        if (USE_PANIC_LOGGING && str != null) {
            this.exceptionHandlers.add(c0621pj3);
        }
        this.mv.visitTryCatchBlock(c0621pj, c0621pj2, c0621pj3, str);
    }

    @Override // defpackage.Ul
    public void visitTypeInsn(int i, String str) {
        super.visitTypeInsn(i, str.replace("java/util/Timer", "javax/microedition/shell/custom/Timer"));
    }
}
