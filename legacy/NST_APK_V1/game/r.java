/*
 * Decompiled with CFR 0.152.
 */
public class r
extends q {
    private int E = $np_C3sSan[0];
    private static /* synthetic */ String $s_mJa7xp;
    private static /* synthetic */ String $s_ADmpg8;
    private static int[] p;
    private static /* synthetic */ String $s_hItDSD;
    private static int[] o;
    private static /* synthetic */ String $s_acPGWp;
    private static /* synthetic */ int[] $np_C3sSan;
    private static /* synthetic */ int $op_RCjHuh;
    private static /* synthetic */ String $s_yqCx1H;

    static {
        r.$init_AO0C7J();
        r.$npi_YNLnzB();
        int[] nArray = new int[$np_C3sSan[12]];
        nArray[r.$np_C3sSan[0]] = $np_C3sSan[7];
        nArray[r.$np_C3sSan[4]] = $np_C3sSan[45];
        nArray[r.$np_C3sSan[10]] = $np_C3sSan[34];
        nArray[r.$np_C3sSan[13]] = $np_C3sSan[46];
        nArray[r.$np_C3sSan[2]] = $np_C3sSan[47];
        nArray[r.$np_C3sSan[8]] = $np_C3sSan[48];
        nArray[r.$np_C3sSan[9]] = $np_C3sSan[49];
        o = nArray;
        int[] nArray2 = new int[$np_C3sSan[12]];
        nArray2[r.$np_C3sSan[0]] = $np_C3sSan[7];
        nArray2[r.$np_C3sSan[4]] = $np_C3sSan[50];
        nArray2[r.$np_C3sSan[10]] = $np_C3sSan[51];
        nArray2[r.$np_C3sSan[13]] = $np_C3sSan[52];
        nArray2[r.$np_C3sSan[2]] = $np_C3sSan[53];
        nArray2[r.$np_C3sSan[8]] = $np_C3sSan[54];
        nArray2[r.$np_C3sSan[9]] = $np_C3sSan[55];
        p = nArray2;
    }

    private static /* synthetic */ String $d_GeCHfIzB(byte[] byArray) {
        int n2;
        if ($op_RCjHuh != $op_RCjHuh) {
        }
        int n3 = byArray.length - 2;
        byte[] byArray2 = new byte[n3];
        byte[] byArray3 = new byte[]{53, 126, -36, 13, -18, 72, -11, -26, -94, -125, 38, -88, -122, 55, -62, -77};
        for (n2 = 0; n2 < n3; ++n2) {
            int n4 = byArray[n2] & 0xFF;
            n4 ^= n2 * 13 & 0xFF;
            n4 ^= byArray3[n2 * 7 + 3 & 0xF] & 0xFF;
            n4 = n4 - (byArray3[n2 & 0xF] & 0xFF) & 0xFF;
            byArray2[n2] = (byte)n4;
        }
        int n5 = 0;
        for (n2 = 0; n2 < n3; ++n2) {
            n5 = n5 * 31 + (byArray2[n2] & 0xFF) & 0xFFFF;
        }
        int n6 = (byArray[n3] & 0xFF) << 8 | byArray[n3 + 1] & 0xFF;
        if (n5 != n6) {
            return "";
        }
        try {
            return new String(byArray2, 0, n3, "UTF-8");
        }
        catch (Exception exception) {
            return "";
        }
    }

    private static /* synthetic */ void $init_AO0C7J() {
        if ($op_RCjHuh != $op_RCjHuh) {
        }
        $s_acPGWp = r.$d_GeCHfIzB(new byte[]{112, 106, 27, 3, -119, 10, -63, 51, -47, 10, -109, 51, 59, -71, -52, -111, -94, -69});
        $s_hItDSD = r.$d_GeCHfIzB(new byte[]{112, 116, -13, 31, -42, -36, 17, 28, -125, 79, -113, 114, -117, -112, -107, -106, 126, -71, -53, 46, -30, 57, 36});
        $s_mJa7xp = r.$d_GeCHfIzB(new byte[]{112, 106, 24, -2, -47, -36, 16, -19, -61, 88, -116, 114, 48, -93, 93, 40, 1, 12, -100, 120, -27, -51, -103, 84, -128, 115, -105, 99, 113, 16, -1, -15, 120});
        $s_yqCx1H = r.$d_GeCHfIzB(new byte[]{123, -40, 52, -7, -119, 34, 50, -77, 20, 26, 78, 5});
        $s_ADmpg8 = r.$d_GeCHfIzB(new byte[]{56, 85, -72, -120, 105, -4, -116, -75, 98, 42, 39, 22, -4, 92, 60, -127, -24, -123, 72, 91, 89, -84, -36, 42, 50, 26, -9, -82, -61, 77, 75, 103, 85, -74, 91, -87, -119, 92, 44, -2, 2, 74, -121, -76, 92, -68, -36, 80, 72, 37, 40, 14, -7, 12, 124, -56, -46, -70, 87, 97, 108, -20, -84, -61, -6, 21, -8, -56, -117, 60, 76, -109, 20, -22, 103, 82, -45, 28, 124, 54, -65, 69, -120, -104, -96, -20, -100, 99, -55, -38, 55, 2, 2, -98, 76, -26, -40, 49, 88, -88, 73, 17, -20, 51, 66, 2, -57, -14, 28, 6, 91, 87, 69, -90, 43, -71, -26, 2, 60, 3, 18, 108, -105, -94, 44, -12, -20, 70, -72, 108, 56, 8, -23, 102, 12, -45, -29, -122, -89, -110, 115, 17, 46, 118, 104, 5, -117, 104, -39, 44, 92, 93, -78, -102, 119, 93, -116, 12, -116, 69, 24, 117, -104, 53, 101, -36, -84, 115, -22, -54, 7, 50, 19, -57, 92, -42, -56, 102, -88, -72, 121, -104, -4, 67, 82, 35, -41, -30, -20, 61, 44, -122, -8, 125, 120, 72, -87, -123, -52, 19, 34, 87, -25, -46, 60, -48, -4, -74, -88, 112, 8, 24, -103, -70, 28, -29, -14, 116, -73, -126, 76, -111, -52, 102, 88, -15, -40, 40, -55, -39, 108, -77, -62, -40, 71, 114, -100, 69, 48, -102});
    }

    @Override
    public String toString() {
        if ($op_RCjHuh != $op_RCjHuh) {
        }
        return $s_yqCx1H;
    }

    private static int i() {
        if ($op_RCjHuh != $op_RCjHuh) {
        }
        aT[] aTArray = aM.f().b;
        int n2 = $np_C3sSan[0];
        for (int i2 = $np_C3sSan[0]; i2 < aTArray.length; ++i2) {
            aT aT2 = aTArray[i2];
            if (aT2 == null || aT2.a.y != $np_C3sSan[1] || aT2.a.L > $np_C3sSan[2]) continue;
            n2 += bP.S[aT2.a.L];
        }
        return n2;
    }

    @Override
    public void a(aM aM2, int n2, byte by2) {
        if ($op_RCjHuh != $op_RCjHuh) {
        }
        if (aM2.cs < $np_C3sSan[5]) {
            super.a(aM2, (int)((byte)n2), by2);
            return;
        }
        switch (aM2.cs) {
            case 9: {
                if (aM2.a.E != 0) {
                    if (cF.W == $np_C3sSan[6]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[7], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[6], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                B.m($s_acPGWp);
                B.c = null;
                return;
            }
            case 10: {
                if (aM2.a.E == 0) {
                    if (cF.W == $np_C3sSan[6]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[8], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[6], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                if (aM2.a.E == $np_C3sSan[4]) {
                    if (cF.W == $np_C3sSan[2]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[9], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[2], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                if (aM2.a.E != $np_C3sSan[10]) break;
                if (cF.W == $np_C3sSan[11]) {
                    this.h($np_C3sSan[7]);
                    this.d($np_C3sSan[12], this.a(aM.bG, aM.bH, aM.bI));
                    return;
                }
                this.a($np_C3sSan[11], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                return;
            }
            case 11: {
                if (aM2.a.E == 0) {
                    if (cF.W == $np_C3sSan[6]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[7], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[6], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                if (aM2.a.E != $np_C3sSan[4]) break;
                for (int i2 = $np_C3sSan[0]; i2 < bP.R.size(); ++i2) {
                    aM aM3 = (aM)bP.R.elementAt(i2);
                    if (aM3 == null) continue;
                    bK.a().M(aM3.s);
                }
                break;
            }
            case 12: {
                if (aM2.a.E == 0) {
                    if (cF.W == $np_C3sSan[13]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[7], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[13], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                int n3 = $np_C3sSan[0];
                int n4 = $np_C3sSan[7];
                aT aT2 = null;
                if (aM2.a.E == $np_C3sSan[4]) {
                    n3 = $np_C3sSan[4];
                    int[] nArray = new int[$np_C3sSan[12]];
                    nArray[r.$np_C3sSan[0]] = $np_C3sSan[14];
                    nArray[r.$np_C3sSan[4]] = $np_C3sSan[15];
                    nArray[r.$np_C3sSan[10]] = $np_C3sSan[16];
                    nArray[r.$np_C3sSan[13]] = $np_C3sSan[17];
                    nArray[r.$np_C3sSan[2]] = $np_C3sSan[18];
                    nArray[r.$np_C3sSan[8]] = $np_C3sSan[19];
                    nArray[r.$np_C3sSan[9]] = $np_C3sSan[20];
                    n4 = nArray[aM2.a.E];
                    aT2 = aM2.d[$np_C3sSan[4]];
                    if (aT2 == null) {
                        n3 = $np_C3sSan[0];
                        aT2 = B.a(n4);
                    }
                } else if (aM2.a.E == $np_C3sSan[10]) {
                    n3 = $np_C3sSan[4];
                    n4 = $np_C3sSan[21];
                    aT2 = aM2.d[$np_C3sSan[5]];
                    if (aT2 == null) {
                        n3 = $np_C3sSan[0];
                        aT2 = B.a($np_C3sSan[21]);
                    }
                } else if (aM2.a.E == $np_C3sSan[13]) {
                    n3 = $np_C3sSan[4];
                    n4 = aM2.cr == $np_C3sSan[4] ? $np_C3sSan[22] : $np_C3sSan[23];
                    aT2 = aM2.d[$np_C3sSan[24]];
                    if (aT2 == null) {
                        n3 = $np_C3sSan[0];
                        aT2 = B.a(n4);
                    }
                }
                if (aT2 == null) {
                    if (cF.W == $np_C3sSan[2]) {
                        this.h(n4);
                        this.d($np_C3sSan[7], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[2], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                by2 = (byte)$np_C3sSan[0];
                int n5 = $np_C3sSan[0];
                if (aT2.ar()) {
                    by2 = (byte)(bP.S[aT2.eT] / $np_C3sSan[10]);
                    n5 = bP.W[aT2.eT];
                } else if (aT2.as()) {
                    by2 = (byte)(bP.T[aT2.eT] / $np_C3sSan[10]);
                    n5 = bP.X[aT2.eT];
                } else if (aT2.at()) {
                    by2 = (byte)(bP.U[aT2.eT] / $np_C3sSan[10]);
                    n5 = bP.Y[aT2.eT];
                }
                if (by2 << $np_C3sSan[4] <= r.i() && n5 << $np_C3sSan[4] <= aM2.de) {
                    if (cF.W != $np_C3sSan[25]) {
                        this.a($np_C3sSan[25], $np_C3sSan[26], $np_C3sSan[7], $np_C3sSan[7]);
                        return;
                    }
                    if (n3 != 0) {
                        bK.a().B(aT2.a.y);
                        y.b(2000L);
                    }
                    int n6 = aT2.eT;
                    bP.e($np_C3sSan[9], $np_C3sSan[0], $np_C3sSan[0]);
                    y.b(2000L);
                    bP.d = aT2;
                    for (int i3 = $np_C3sSan[0]; i3 < $np_C3sSan[10] && aT2.eT == n6; ++i3) {
                        bP.G = new aT[$np_C3sSan[27]];
                        int n7 = $np_C3sSan[0];
                        int n8 = $np_C3sSan[0];
                        for (int i4 = $np_C3sSan[0]; i4 < aM2.b.length && n8 < by2; ++i4) {
                            aT aT3 = aM2.b[i4];
                            if (aT3 == null || aT3.a.y != $np_C3sSan[1] || aT3.a.L > $np_C3sSan[13]) continue;
                            aM2.b[i4] = null;
                            bP.G[n7++] = aT3;
                            n8 += bP.S[aT3.a.L];
                        }
                        do {
                            y.b(1000L);
                            bK.a().a(bP.d, bP.G, $np_C3sSan[0]);
                            y.b(2000L);
                        } while (bP.G[$np_C3sSan[0]] != null);
                    }
                    bP.d = null;
                    bK.a().F(aT2.eQ);
                    if (aT2.eT <= n6) break;
                    u.ag();
                    return;
                }
                if (cF.W == $np_C3sSan[11]) {
                    this.h($np_C3sSan[4]);
                    this.d($np_C3sSan[7], this.a(aM.bG, aM.bH, aM.bI));
                    return;
                }
                this.a($np_C3sSan[11], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                return;
            }
            case 13: {
                aM aM4;
                int n9;
                if (aM2.a.E == 0) {
                    if (cF.W == $np_C3sSan[2]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[7], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[2], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                int n10 = aM2.a.E == $np_C3sSan[4] ? $np_C3sSan[28] : (n9 = aM2.a.E == $np_C3sSan[10] ? $np_C3sSan[0] : $np_C3sSan[29]);
                if (cF.W != n9) {
                    if (cF.W != n2) {
                        this.a(n2, $np_C3sSan[26], $np_C3sSan[7], $np_C3sSan[7]);
                        return;
                    }
                    if (bP.fH < $np_C3sSan[30] && aM2.de >= $np_C3sSan[31] * ($np_C3sSan[30] - bP.fH)) {
                        bP.e($np_C3sSan[13], $np_C3sSan[0], $np_C3sSan[0]);
                        bK.a().b($np_C3sSan[12], $np_C3sSan[4], $np_C3sSan[30] - bP.fH);
                        y.b(2000L);
                        return;
                    }
                    bP.e(by2, $np_C3sSan[0], $np_C3sSan[0]);
                    bK.a().x(by2, $np_C3sSan[0]);
                    cF.iI();
                    return;
                }
                if (aM2.cz < aM2.cB / $np_C3sSan[10] && aM2.cz > 0) {
                    A.w();
                }
                if (aM2.cx < aM2.cy / $np_C3sSan[10] && aM2.cz > 0) {
                    A.u();
                }
                if (bP.R.size() <= 0 || (aM4 = (aM)bP.R.elementAt($np_C3sSan[0])) == null) break;
                bj bj2 = c.a;
                if (cw.k(aM2.ck - aM4.ck) > bj2.dr || cw.k(aM2.cl - aM4.cl) > bj2.ds) {
                    if (aM2.a.E == $np_C3sSan[10]) {
                        if (!aM.g(aM4)) {
                            aM.g($np_C3sSan[32], $np_C3sSan[33]);
                            y.b(500L);
                            cj.a.a.c($np_C3sSan[7]);
                            y.b(250L);
                            cj.a.a.d($np_C3sSan[7]);
                            y.b(500L);
                            return;
                        }
                        aM.g(aM4.ck < cF.ik ? aM4.ck : cF.ik - $np_C3sSan[34], aM4.cl);
                    } else {
                        aM.g(aM4.ck < cF.ik ? aM4.ck : cF.ik - $np_C3sSan[34], aM4.cl);
                    }
                }
                c.a.removeAllElements();
                c.b.removeAllElements();
                c.b.addElement(aM4);
                bK.a().a(c.a, c.b, $np_C3sSan[4]);
                if (System.currentTimeMillis() - bj2.aH >= (long)bj2.fi) {
                    bj2.aH = System.currentTimeMillis();
                    bj2.cm = $np_C3sSan[4];
                    return;
                }
                return;
            }
            case 14: {
                aT aT4;
                if (aM2.cw >= $np_C3sSan[35] && (aT4 = B.a(o[aM2.a.E])) != null) {
                    B.m($s_hItDSD);
                    bK.a().F(aT4.eQ);
                    y.b(1000L);
                }
                if (aM2.a.E == 0) {
                    if (cF.W == $np_C3sSan[36]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[7], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[36], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                if (aM2.a.E == $np_C3sSan[4]) {
                    if (cF.W == $np_C3sSan[36]) {
                        if (B.j() > $np_C3sSan[4]) {
                            if (y.c($np_C3sSan[37])) {
                                this.h($np_C3sSan[37]);
                                return;
                            }
                            this.g(cF.Y);
                        } else {
                            B.m($s_mJa7xp);
                            B.c = null;
                        }
                    }
                    this.a($np_C3sSan[36], this.G, $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                if (aM2.a.E != $np_C3sSan[10]) break;
                if (cF.W == $np_C3sSan[38]) {
                    this.d($np_C3sSan[35], this.a(aM.bG, aM.bH, aM.bI));
                    this.h($np_C3sSan[39]);
                    return;
                }
                this.a($np_C3sSan[38], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                return;
            }
            case 15: {
                if (aM2.a.E == 0) {
                    if (cF.W == $np_C3sSan[40]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[7], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[40], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                if (cF.W != n2) {
                    this.a(n2, $np_C3sSan[26], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                bP.e(by2, $np_C3sSan[0], $np_C3sSan[0]);
                u.ag();
                c.w();
                return;
            }
            case 16: {
                aT aT5;
                if (aM2.cw >= $np_C3sSan[41] && (aT5 = B.a(p[aM2.a.E])) != null) {
                    B.m($s_hItDSD);
                    bK.a().F(aT5.eQ);
                    y.b(1000L);
                }
                if (aM2.a.E == 0) {
                    if (cF.W == $np_C3sSan[40]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[7], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[40], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                if (aM2.a.E == $np_C3sSan[4]) {
                    if (cF.W == $np_C3sSan[40]) {
                        this.h($np_C3sSan[7]);
                        this.d($np_C3sSan[42], this.a(aM.bG, aM.bH, aM.bI));
                        return;
                    }
                    this.a($np_C3sSan[40], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
                    return;
                }
                if (aM2.a.E != $np_C3sSan[10]) break;
                if (cF.W == $np_C3sSan[43]) {
                    this.h($np_C3sSan[7]);
                    this.d($np_C3sSan[44], this.a(aM.bG, aM.bH, aM.bI));
                    return;
                }
                this.a($np_C3sSan[43], $np_C3sSan[7], $np_C3sSan[7], $np_C3sSan[7]);
            }
        }
    }

    private static /* synthetic */ void $npi_YNLnzB() {
        if ($op_RCjHuh != $op_RCjHuh) {
        }
        String string = $s_ADmpg8;
        int n2 = string.length() / 4;
        $np_C3sSan = new int[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            r.$np_C3sSan[i2] = string.charAt(i2 * 4) << 24 | string.charAt(i2 * 4 + 1) << 16 | string.charAt(i2 * 4 + 2) << 8 | string.charAt(i2 * 4 + 3);
        }
    }

    @Override
    public boolean d(aM aM2) {
        if ($op_RCjHuh != $op_RCjHuh) {
        }
        if (aM2.cs >= $np_C3sSan[3]) {
            return $np_C3sSan[4];
        }
        return $np_C3sSan[0];
    }
}

