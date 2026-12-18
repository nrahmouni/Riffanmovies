package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4I;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.GA;
import com.facebook.ads.redexgen.X.GB;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.KJ;
import com.facebook.ads.redexgen.X.Ke;
import com.facebook.ads.redexgen.X.or;
import java.util.Arrays;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class jl implements KJ {
    public static byte[] A0L;
    public static String[] A0M = {"j9JFF3HN4WHOogTAo3Zp2vJcrDXalLKC", "xTu", "o", "YpEMu", "L", "xqkbJV3NP5tWtCpR6dlW7fuQWbu0Okpq", "9ZwPJyvjhOXD2", "3pAsgJTRE4XOqhE7"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public long A0A;
    public or A0C;
    public H1 A0D;
    public String A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public final String A0K;
    public final 4J A0J = new 4J(1024);
    public final 4I A0I = new 4I(this.A0J.A0l());
    public long A0B = -9223372036854775807L;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0M;
            if (strArr[2].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            A0M[5] = "ZyB29Ut14cj6jISqnQaPpNUB2bA7E60q";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 57);
            i4++;
        }
    }

    public static void A04() {
        A0L = new byte[]{3, 23, 6, 11, 13, 77, 15, 18, 86, 3, 79, 14, 3, 22, 15};
    }

    static {
        A04();
    }

    public jl(String str) {
        this.A0K = str;
    }

    private int A00(4I r4) throws 2i {
        int iA01 = r4.A01();
        GA config = GB.A02(r4, true);
        this.A0E = config.A02;
        int bitsLeft = config.A01;
        this.A05 = bitsLeft;
        int bitsLeft2 = config.A00;
        this.A02 = bitsLeft2;
        int bitsLeft3 = r4.A01();
        return iA01 - bitsLeft3;
    }

    private int A01(4I r4) throws 2i {
        int tmp;
        int i = 0;
        int muxSlotLengthBytes = this.A03;
        if (muxSlotLengthBytes == 0) {
            do {
                tmp = r4.A04(8);
                i += tmp;
            } while (tmp == 255);
            return i;
        }
        throw 2i.A01(null, null);
    }

    public static long A02(4I r1) {
        int bytesForValue = r1.A04(2);
        return r1.A04((bytesForValue + 1) * 8);
    }

    private void A05(int i) {
        this.A0J.A0d(i);
        this.A0I.A0D(this.A0J.A0l());
    }

    @RequiresNonNull({"output"})
    private void A06(4I r4) throws 2i {
        boolean useSameStreamMux = r4.A0H();
        if (!useSameStreamMux) {
            this.A0H = true;
            A08(r4);
        } else {
            boolean useSameStreamMux2 = this.A0H;
            if (!useSameStreamMux2) {
                return;
            }
        }
        if (this.A00 == 0) {
            if (this.A04 == 0) {
                A09(r4, A01(r4));
                boolean useSameStreamMux3 = this.A0G;
                if (useSameStreamMux3) {
                    r4.A09((int) this.A09);
                    return;
                }
                return;
            }
            throw 2i.A01(null, null);
        }
        throw 2i.A01(null, null);
    }

    private void A07(4I r2) {
        this.A03 = r2.A04(3);
        switch (this.A03) {
            case 0:
                r2.A09(8);
                return;
            case 1:
                r2.A09(9);
                return;
            case 2:
            default:
                throw new IllegalStateException();
            case 3:
            case 4:
            case 5:
                r2.A09(6);
                return;
            case 6:
            case 7:
                r2.A09(1);
                return;
        }
    }

    @RequiresNonNull({"output"})
    private void A08(4I r10) throws 2i {
        int iA04;
        boolean zA0H;
        int iA05 = r10.A04(1);
        if (iA05 == 1) {
            iA04 = r10.A04(1);
        } else {
            iA04 = 0;
        }
        this.A00 = iA04;
        if (this.A00 == 0) {
            if (iA05 == 1) {
                A02(r10);
            }
            if (r10.A0H()) {
                this.A04 = r10.A04(6);
                int iA06 = r10.A04(4);
                int audioMuxVersion = A0M[5].charAt(25);
                if (audioMuxVersion != 98) {
                    throw new RuntimeException();
                }
                A0M[5] = "b1jqAFGEyfNrz2WgotNy1OFmmbCQivCc";
                int iA07 = r10.A04(3);
                if (iA06 == 0 && iA07 == 0) {
                    if (iA05 == 0) {
                        int iA03 = r10.A03();
                        int audioMuxVersion2 = A00(r10);
                        r10.A08(iA03);
                        byte[] bArr = new byte[(audioMuxVersion2 + 7) / 8];
                        r10.A0F(bArr, 0, audioMuxVersion2);
                        or orVarA14 = new 2D().A0y(this.A0F).A11(A03(0, 15, 91)).A0w(this.A0E).A0b(this.A02).A0m(this.A05).A12(Collections.singletonList(bArr)).A10(this.A0K).A14();
                        if (!orVarA14.equals(this.A0C)) {
                            this.A0C = orVarA14;
                            this.A0A = 1024000000 / ((long) orVarA14.A0G);
                            this.A0D.A6W(orVarA14);
                        }
                    } else {
                        int audioMuxVersion3 = (int) A02(r10);
                        r10.A09(audioMuxVersion3 - A00(r10));
                    }
                    A07(r10);
                    this.A0G = r10.A0H();
                    this.A09 = 0L;
                    if (this.A0G) {
                        if (iA05 == 1) {
                            this.A09 = A02(r10);
                        } else {
                            do {
                                zA0H = r10.A0H();
                                this.A09 = (this.A09 << 8) + ((long) r10.A04(8));
                            } while (zA0H);
                        }
                    }
                    boolean crcCheckPresent = r10.A0H();
                    if (crcCheckPresent) {
                        r10.A09(8);
                        return;
                    }
                    return;
                }
                throw 2i.A01(null, null);
            }
            throw 2i.A01(null, null);
        }
        throw 2i.A01(null, null);
    }

    @RequiresNonNull({"output"})
    private void A09(4I r9, int i) {
        int iA03 = r9.A03();
        int bitPosition = iA03 & 7;
        if (bitPosition == 0) {
            int bitPosition2 = iA03 >> 3;
            this.A0J.A0f(bitPosition2);
        } else {
            int bitPosition3 = i * 8;
            r9.A0F(this.A0J.A0l(), 0, bitPosition3);
            this.A0J.A0f(0);
        }
        this.A0D.AI7(this.A0J, i);
        if (this.A0B != -9223372036854775807L) {
            this.A0D.AIA(this.A0B, 1, i, 0, null);
            this.A0B += this.A0A;
        }
    }

    public final void A52(4J r6) throws 2i {
        3M.A02(this.A0D);
        while (r6.A07() > 0) {
            switch (this.A08) {
                case 0:
                    int secondByte = r6.A0I();
                    if (secondByte == 86) {
                        this.A08 = 1;
                    }
                    break;
                case 1:
                    int iA0I = r6.A0I();
                    if ((iA0I & 224) == 224) {
                        this.A07 = iA0I;
                        this.A08 = 2;
                    } else if (iA0I != 86) {
                        this.A08 = 0;
                    }
                    break;
                case 2:
                    int bytesToRead = this.A07;
                    this.A06 = ((bytesToRead & (-225)) << 8) | r6.A0I();
                    if (this.A06 > this.A0J.A0l().length) {
                        A05(this.A06);
                    }
                    this.A01 = 0;
                    this.A08 = 3;
                    break;
                case 3:
                    int iMin = Math.min(r6.A07(), this.A06 - this.A01);
                    byte[] bArr = this.A0I.A00;
                    int bytesToRead2 = this.A01;
                    r6.A0k(bArr, bytesToRead2, iMin);
                    int bytesToRead3 = this.A01;
                    this.A01 = bytesToRead3 + iMin;
                    int i = this.A01;
                    int bytesToRead4 = this.A06;
                    if (i == bytesToRead4) {
                        this.A0I.A08(0);
                        A06(this.A0I);
                        this.A08 = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    public final void A5U(GY gy, Ke ke) {
        ke.A05();
        this.A0D = gy.AJh(ke.A03(), 1);
        this.A0F = ke.A04();
    }

    public final void AG5() {
    }

    public final void AG6(long j, int i) {
        if (j != -9223372036854775807L) {
            this.A0B = j;
        }
    }

    public final void AIL() {
        this.A08 = 0;
        this.A0B = -9223372036854775807L;
        this.A0H = false;
    }
}
