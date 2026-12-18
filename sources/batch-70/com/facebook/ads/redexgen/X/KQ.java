package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class KQ {
    public static String[] A0I = {"PiFB59Vxde45j8XGh3VNLS0bXquL", "eCGnEp7n3q", "QH0EN4bfbiXOmvaYxmEgWcgYRTVGFgtW", "ynU2FJVvbbIz4lLWIxM7HwzaaEzIs2yM", "B", "nKAZbJPu58l8", "2xLWRKjlXe7o2y", "tMbtJGMRwKJD523"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final H1 A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final SparseArray<Gp> A0D = new SparseArray<>();
    public final SparseArray<Go> A0C = new SparseArray<>();
    public KP A06 = new KP();
    public KP A07 = new KP();
    public byte[] A0B = new byte[128];
    public final Gs A0E = new Gs(this.A0B, 0, 0);

    /* JADX WARN: Code duplicated, block: B:104:0x021e */
    /* JADX WARN: Code duplicated, block: B:106:0x0230 */
    /* JADX WARN: Code duplicated, block: B:107:0x0238 */
    /* JADX WARN: Code duplicated, block: B:111:? */
    /* JADX WARN: Code duplicated, block: B:12:0x005a */
    /* JADX WARN: Code duplicated, block: B:13:0x005b */
    /* JADX WARN: Code duplicated, block: B:15:0x0074 */
    /* JADX WARN: Code duplicated, block: B:16:0x0075 */
    /* JADX WARN: Code duplicated, block: B:18:0x0082 */
    /* JADX WARN: Code duplicated, block: B:19:0x0083 */
    /* JADX WARN: Code duplicated, block: B:21:0x008d */
    /* JADX WARN: Code duplicated, block: B:25:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:27:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce */
    /* JADX WARN: Code duplicated, block: B:36:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed */
    /* JADX WARN: Code duplicated, block: B:42:0x0105 */
    /* JADX WARN: Code duplicated, block: B:44:0x0117 */
    /* JADX WARN: Code duplicated, block: B:45:0x0118 */
    /* JADX WARN: Code duplicated, block: B:50:0x012f */
    /* JADX WARN: Code duplicated, block: B:52:0x0137 */
    /* JADX WARN: Code duplicated, block: B:53:0x0138 */
    /* JADX WARN: Code duplicated, block: B:55:0x0140 */
    /* JADX WARN: Code duplicated, block: B:57:0x0148 */
    /* JADX WARN: Code duplicated, block: B:58:0x0149 */
    /* JADX WARN: Code duplicated, block: B:59:0x0151 */
    /* JADX WARN: Code duplicated, block: B:61:0x015e */
    /* JADX WARN: Code duplicated, block: B:62:0x0166 */
    /* JADX WARN: Code duplicated, block: B:63:0x016e */
    /* JADX WARN: Code duplicated, block: B:65:0x017d */
    /* JADX WARN: Code duplicated, block: B:68:0x018d */
    /* JADX WARN: Code duplicated, block: B:71:0x0193 */
    /* JADX WARN: Code duplicated, block: B:73:0x019b */
    /* JADX WARN: Code duplicated, block: B:74:0x019c */
    /* JADX WARN: Code duplicated, block: B:75:0x019f */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:80:0x01bb */
    /* JADX WARN: Code duplicated, block: B:81:0x01bc */
    /* JADX WARN: Code duplicated, block: B:91:0x01f8 */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=26; index=26
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final void A05(byte[] bArr, int i, int i2) {
        int iA05;
        int iA04;
        int iA06;
        Go go;
        Gp gp;
        Gs gs;
        int i3;
        boolean zA0A;
        boolean z;
        boolean zA0A2;
        boolean z2;
        int iA07;
        int iA08;
        String[] strArr;
        if (this.A08) {
            int i4 = i2 - i;
            if (this.A0B.length < this.A00 + i4) {
                byte[] bArr2 = this.A0B;
                int i5 = this.A00;
                if (A0I[2].charAt(10) != 'z') {
                    A0I[3] = "fF62whIImPZuUxQ3wOrH7qahZ1W3GZDe";
                    this.A0B = Arrays.copyOf(bArr2, (i5 + i4) * 2);
                    System.arraycopy(bArr, i, this.A0B, this.A00, i4);
                    this.A00 += i4;
                    this.A0E.A08(this.A0B, 0, this.A00);
                    if (!this.A0E.A0B(8)) {
                        return;
                    }
                    this.A0E.A06();
                    iA05 = this.A0E.A05(2);
                    this.A0E.A07(5);
                    if (!this.A0E.A09()) {
                        return;
                    }
                    this.A0E.A04();
                    if (!this.A0E.A09()) {
                        return;
                    }
                    iA04 = this.A0E.A04();
                    if (!this.A0H) {
                        if (this.A0E.A09()) {
                            iA06 = this.A0E.A04();
                            if (this.A0C.indexOfKey(iA06) < 0) {
                                this.A08 = false;
                                return;
                            }
                            go = this.A0C.get(iA06);
                            gp = this.A0D.get(go.A01);
                            if (gp.A0D) {
                                if (!this.A0E.A0B(2)) {
                                    return;
                                } else {
                                    this.A0E.A07(2);
                                }
                            }
                            gs = this.A0E;
                            i3 = gp.A02;
                            if (A0I[3].charAt(31) != 'R') {
                                String[] strArr2 = A0I;
                                strArr2[4] = "Y";
                                strArr2[0] = "LBdvSwh0xb7fkSyUzFJrubBBNhQW";
                                if (!gs.A0B(i3)) {
                                    return;
                                }
                            } else if (!gs.A0B(i3)) {
                                return;
                            }
                            zA0A = false;
                            z = false;
                            zA0A2 = false;
                            int iA09 = this.A0E.A05(gp.A02);
                            if (gp.A0C) {
                                if (A0I[1].length() != 10) {
                                    A0I[6] = "9PoEa2ZU2Rc4Mb";
                                } else {
                                    A0I[6] = "45zkVvkeN2w0fF";
                                }
                            } else {
                                if (!this.A0E.A0B(1)) {
                                    return;
                                }
                                zA0A = this.A0E.A0A();
                                if (zA0A) {
                                    if (!this.A0E.A0B(1)) {
                                        return;
                                    }
                                    zA0A2 = this.A0E.A0A();
                                    z = true;
                                } else if (A0I[3].charAt(31) != 'R') {
                                    String[] strArr3 = A0I;
                                    strArr3[4] = "3";
                                    strArr3[0] = "19iwLQZiC4kcbLDxX6EkwfmmLREP";
                                }
                            }
                            if (this.A01 == 5) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            iA07 = 0;
                            if (z2) {
                                if (!this.A0E.A09()) {
                                    return;
                                } else {
                                    iA07 = this.A0E.A04();
                                }
                            }
                            iA08 = 0;
                            int iA03 = 0;
                            int iA010 = 0;
                            int iA011 = 0;
                            if (gp.A07 == 0) {
                                if (!this.A0E.A0B(gp.A06)) {
                                    return;
                                }
                                iA08 = this.A0E.A05(gp.A06);
                                if (go.A02 || zA0A) {
                                    strArr = A0I;
                                    if (strArr[5].length() != strArr[7].length()) {
                                        A0I[1] = "lSna5RLd1h";
                                    } else {
                                        A0I[6] = "3KoChTLYrqIZNd";
                                    }
                                } else {
                                    if (!this.A0E.A09()) {
                                        return;
                                    }
                                    iA03 = this.A0E.A03();
                                    if (A0I[3].charAt(31) != 'R') {
                                        A0I[2] = "kr3yeibAy42hiyE0dA9TA4Dy6aRxjun2";
                                    } else {
                                        A0I[1] = "MkKVWDrQaD";
                                    }
                                }
                            } else if (gp.A07 == 1 || gp.A0B) {
                                strArr = A0I;
                                if (strArr[5].length() != strArr[7].length()) {
                                    A0I[1] = "lSna5RLd1h";
                                } else {
                                    A0I[6] = "3KoChTLYrqIZNd";
                                }
                            } else {
                                if (!this.A0E.A09()) {
                                    return;
                                }
                                iA010 = this.A0E.A03();
                                if (!go.A02 || zA0A) {
                                    strArr = A0I;
                                    if (strArr[5].length() != strArr[7].length()) {
                                        A0I[1] = "lSna5RLd1h";
                                    } else {
                                        A0I[6] = "3KoChTLYrqIZNd";
                                    }
                                } else if (!this.A0E.A09()) {
                                    return;
                                } else {
                                    iA011 = this.A0E.A03();
                                }
                            }
                            this.A07.A04(gp, iA05, iA04, iA09, iA06, zA0A, z, zA0A2, z2, iA07, iA08, iA03, iA010, iA011);
                            this.A08 = false;
                            return;
                        }
                        return;
                    }
                    this.A08 = false;
                    this.A07.A03(iA04);
                    if (A0I[1].length() == 10) {
                        String[] strArr4 = A0I;
                        strArr4[4] = "L";
                        strArr4[0] = "t7NRPrzJk7qeXS0lN2m3lGyrxGU0";
                        return;
                    }
                }
            } else {
                System.arraycopy(bArr, i, this.A0B, this.A00, i4);
                this.A00 += i4;
                this.A0E.A08(this.A0B, 0, this.A00);
                if (!this.A0E.A0B(8)) {
                    return;
                }
                this.A0E.A06();
                iA05 = this.A0E.A05(2);
                this.A0E.A07(5);
                if (!this.A0E.A09()) {
                    return;
                }
                this.A0E.A04();
                if (!this.A0E.A09()) {
                    return;
                }
                iA04 = this.A0E.A04();
                if (!this.A0H) {
                    if (this.A0E.A09()) {
                        return;
                    }
                    iA06 = this.A0E.A04();
                    if (this.A0C.indexOfKey(iA06) < 0) {
                        this.A08 = false;
                        return;
                    }
                    go = this.A0C.get(iA06);
                    gp = this.A0D.get(go.A01);
                    if (gp.A0D) {
                        if (!this.A0E.A0B(2)) {
                            return;
                        } else {
                            this.A0E.A07(2);
                        }
                    }
                    gs = this.A0E;
                    i3 = gp.A02;
                    if (A0I[3].charAt(31) != 'R') {
                        String[] strArr5 = A0I;
                        strArr5[4] = "Y";
                        strArr5[0] = "LBdvSwh0xb7fkSyUzFJrubBBNhQW";
                        if (!gs.A0B(i3)) {
                            return;
                        }
                    } else if (!gs.A0B(i3)) {
                        return;
                    }
                    zA0A = false;
                    z = false;
                    zA0A2 = false;
                    int iA012 = this.A0E.A05(gp.A02);
                    if (gp.A0C) {
                        if (!this.A0E.A0B(1)) {
                            return;
                        }
                        zA0A = this.A0E.A0A();
                        if (zA0A) {
                            if (!this.A0E.A0B(1)) {
                                return;
                            }
                            zA0A2 = this.A0E.A0A();
                            z = true;
                        } else if (A0I[3].charAt(31) != 'R') {
                            String[] strArr6 = A0I;
                            strArr6[4] = "3";
                            strArr6[0] = "19iwLQZiC4kcbLDxX6EkwfmmLREP";
                        }
                    } else if (A0I[1].length() != 10) {
                        A0I[6] = "9PoEa2ZU2Rc4Mb";
                    } else {
                        A0I[6] = "45zkVvkeN2w0fF";
                    }
                    if (this.A01 == 5) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iA07 = 0;
                    if (z2) {
                        if (!this.A0E.A09()) {
                            return;
                        } else {
                            iA07 = this.A0E.A04();
                        }
                    }
                    iA08 = 0;
                    int iA013 = 0;
                    int iA014 = 0;
                    int iA015 = 0;
                    if (gp.A07 == 0) {
                        if (!this.A0E.A0B(gp.A06)) {
                            return;
                        }
                        iA08 = this.A0E.A05(gp.A06);
                        if (go.A02) {
                            strArr = A0I;
                            if (strArr[5].length() != strArr[7].length()) {
                                A0I[1] = "lSna5RLd1h";
                            } else {
                                A0I[6] = "3KoChTLYrqIZNd";
                            }
                        } else {
                            strArr = A0I;
                            if (strArr[5].length() != strArr[7].length()) {
                                A0I[1] = "lSna5RLd1h";
                            } else {
                                A0I[6] = "3KoChTLYrqIZNd";
                            }
                        }
                    } else if (gp.A07 == 1) {
                        strArr = A0I;
                        if (strArr[5].length() != strArr[7].length()) {
                            A0I[1] = "lSna5RLd1h";
                        } else {
                            A0I[6] = "3KoChTLYrqIZNd";
                        }
                    } else {
                        strArr = A0I;
                        if (strArr[5].length() != strArr[7].length()) {
                            A0I[1] = "lSna5RLd1h";
                        } else {
                            A0I[6] = "3KoChTLYrqIZNd";
                        }
                    }
                    this.A07.A04(gp, iA05, iA04, iA012, iA06, zA0A, z, zA0A2, z2, iA07, iA08, iA013, iA014, iA015);
                    this.A08 = false;
                    return;
                }
                this.A08 = false;
                this.A07.A03(iA04);
                if (A0I[1].length() == 10) {
                    String[] strArr7 = A0I;
                    strArr7[4] = "L";
                    strArr7[0] = "t7NRPrzJk7qeXS0lN2m3lGyrxGU0";
                    return;
                }
            }
            throw new RuntimeException();
        }
    }

    public KQ(H1 h1, boolean z, boolean z2) {
        this.A0F = h1;
        this.A0G = z;
        this.A0H = z2;
        A01();
    }

    private void A00(int i) {
        if (this.A05 == -9223372036854775807L) {
            return;
        }
        boolean z = this.A0A;
        this.A0F.AIA(this.A05, z ? 1 : 0, (int) (this.A02 - this.A04), i, null);
    }

    public final void A01() {
        this.A08 = false;
        this.A09 = false;
        this.A07.A02();
    }

    public final void A02(long j, int i, long j2) {
        this.A01 = i;
        this.A03 = j2;
        this.A02 = j;
        if (!this.A0G || this.A01 != 1) {
            if (!this.A0H) {
                return;
            }
            if (this.A01 != 5 && this.A01 != 1 && this.A01 != 2) {
                return;
            }
        }
        KP kp = this.A06;
        KP kp2 = this.A07;
        if (A0I[1].length() != 10) {
            throw new RuntimeException();
        }
        A0I[6] = "uj74NyijhUvg4q";
        this.A06 = kp2;
        this.A07 = kp;
        KP newSliceHeader = this.A07;
        newSliceHeader.A02();
        this.A00 = 0;
        this.A08 = true;
    }

    public final void A03(Go go) {
        this.A0C.append(go.A00, go);
    }

    public final void A04(Gp gp) {
        this.A0D.append(gp.A09, gp);
    }

    public final boolean A06() {
        return this.A0H;
    }

    public final boolean A07(long j, int i, boolean z, boolean z2) {
        boolean z3 = false;
        if (this.A01 == 9 || (this.A0H && this.A07.A00(this.A06))) {
            if (z && this.A09) {
                A00(i + ((int) (j - this.A02)));
            }
            this.A04 = this.A02;
            this.A05 = this.A03;
            this.A0A = false;
            this.A09 = true;
        }
        if (this.A0G) {
            z2 = this.A07.A05();
        }
        boolean z4 = this.A0A;
        if (this.A01 == 5 || (z2 && this.A01 == 1)) {
            z3 = true;
        }
        this.A0A = z4 | z3;
        boolean treatIFrameAsKeyframe = this.A0A;
        return treatIFrameAsKeyframe;
    }
}
