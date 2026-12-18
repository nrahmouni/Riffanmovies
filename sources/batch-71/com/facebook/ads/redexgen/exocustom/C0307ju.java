package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.44;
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
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ju, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0307ju implements KJ {
    public static byte[] A0L;
    public static String[] A0M = {"mrTKvxULVENuxsX20WcrAJ4v", "LussONYVy0olIUlKNuZbFssmQ2DfHEVf", "zvJRCSTXMBsZ1hE0Mr7ze3FhUb04dJIh", "L0YacQwQPMjWe9KaI5mJ2LmFBjZFt0ZK", "1hx48ZBneHnM7bdYLzCUfsF2U1nSOVt0", "UVBTZnk6apz1fVZpxMzmfRHtaRIycLGw", "Y7M7p8C63xXJXfMDaPj4j21Etz7HrkAn", "dpgmp2dWdChOdFvADkjRIu4gRUIL2TAI"};
    public static final byte[] A0N;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public H1 A0A;
    public H1 A0B;
    public H1 A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public final 4I A0H;
    public final 4J A0I;
    public final String A0J;
    public final boolean A0K;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 9);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A0L = new byte[]{99, 87, -103, -84, -85, 87, -104, -86, -86, -84, -92, -96, -91, -98, 87, 120, 120, 122, 87, -125, 122, 101, -98, -63, -47, -48, -81, -62, -66, -63, -62, -49, 77, 110, 125, 110, 108, 125, 110, 109, 41, 106, 126, 109, 114, 120, 41, 120, 107, 115, 110, 108, 125, 41, 125, -126, 121, 110, 67, 41, -47, -32, -32, -36, -39, -45, -47, -28, -39, -33, -34, -97, -39, -44, -93, -74, -54, -71, -66, -60, -124, -62, -59, -119, -74, -126, -63, -74, -55, -62};
    }

    static {
        A09();
        A0N = new byte[]{73, 68, 51};
    }

    public C0307ju(boolean z) {
        this(z, null);
    }

    public C0307ju(boolean z, String str) {
        this.A0H = new 4I(new byte[7]);
        this.A0I = new 4J(Arrays.copyOf(A0N, 10));
        A06();
        this.A03 = -1;
        this.A02 = -1;
        this.A08 = -9223372036854775807L;
        this.A09 = -9223372036854775807L;
        this.A0K = z;
        this.A0J = str;
    }

    @EnsuresNonNull({"output", "currentOutput", "id3Output"})
    private void A01() {
        3M.A01(this.A0C);
    }

    @RequiresNonNull({"output"})
    private void A02() throws 2i {
        this.A0H.A08(0);
        if (!this.A0G) {
            int iA04 = this.A0H.A04(2) + 1;
            if (iA04 != 2) {
                44.A07(A00(22, 10, 84), A00(32, 28, 0) + iA04 + A00(0, 22, 46));
                iA04 = 2;
            }
            this.A0H.A09(5);
            int iA05 = this.A0H.A04(3);
            int audioObjectType = this.A02;
            byte[] bArrA07 = GB.A07(iA04, audioObjectType, iA05);
            GA aacConfig = GB.A03(bArrA07);
            2D r1 = new 2D().A0y(this.A0D).A11(A00(75, 15, 76)).A0w(aacConfig.A02);
            int audioObjectType2 = aacConfig.A00;
            2D r2 = r1.A0b(audioObjectType2);
            int audioObjectType3 = aacConfig.A01;
            or orVarA14 = r2.A0m(audioObjectType3).A12(Collections.singletonList(bArrA07)).A10(this.A0J).A14();
            int audioObjectType4 = orVarA14.A0G;
            this.A08 = 1024000000 / ((long) audioObjectType4);
            this.A0C.A6W(orVarA14);
            this.A0G = true;
        } else {
            this.A0H.A09(10);
        }
        this.A0H.A09(4);
        int iA06 = (this.A0H.A04(13) - 2) - 5;
        boolean z = this.A0F;
        String[] strArr = A0M;
        String str = strArr[5];
        String str2 = strArr[1];
        int iCharAt = str.charAt(31);
        int sampleSize = str2.charAt(31);
        if (iCharAt == sampleSize) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0M;
        strArr2[5] = "giOljvViomSrN4IHC4QybJTR7ABLuXqE";
        strArr2[1] = "jFLriiyuw9puslkouPTFj8AuXirD2Rvz";
        if (z) {
            iA06 -= 2;
        }
        A0D(this.A0C, this.A08, 0, iA06);
    }

    @RequiresNonNull({"id3Output"})
    private void A03() {
        this.A0B.AI7(this.A0I, 10);
        this.A0I.A0f(6);
        A0D(this.A0B, 0L, 10, this.A0I.A0H() + 10);
    }

    private void A04() {
        this.A0E = false;
        A06();
    }

    private void A05() {
        this.A06 = 1;
        this.A00 = 0;
    }

    private void A06() {
        this.A06 = 0;
        this.A00 = 0;
        this.A04 = 256;
    }

    private void A07() {
        this.A06 = 3;
        this.A00 = 0;
    }

    private void A08() {
        this.A06 = 2;
        this.A00 = A0N.length;
        this.A05 = 0;
        this.A0I.A0f(0);
    }

    private void A0A(4J r6) {
        if (r6.A07() == 0) {
            return;
        }
        this.A0H.A00[0] = r6.A0l()[r6.A09()];
        this.A0H.A08(2);
        int iA04 = this.A0H.A04(4);
        if (this.A02 != -1) {
            int i = this.A02;
            String[] strArr = A0M;
            String str = strArr[5];
            String str2 = strArr[1];
            int iCharAt = str.charAt(31);
            int currentFrameSampleRateIndex = str2.charAt(31);
            if (iCharAt == currentFrameSampleRateIndex) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[2] = "gsvCXwBusIGEB1WA3fanWinNUC0stLKn";
            strArr2[4] = "jdr5Xoms36XQNA1pdvYLzBfLUyE1GaLW";
            if (iA04 != i) {
                A04();
                return;
            }
        }
        if (!this.A0E) {
            this.A0E = true;
            int currentFrameSampleRateIndex2 = this.A01;
            this.A03 = currentFrameSampleRateIndex2;
            this.A02 = iA04;
        }
        A07();
    }

    private void A0B(4J r8) {
        byte[] bArrA0l = r8.A0l();
        int iA09 = r8.A09();
        int iA0A = r8.A0A();
        while (iA09 < iA0A) {
            int endOffset = iA09 + 1;
            int i = bArrA0l[iA09] & 255;
            if (this.A04 == 512 && A0E((byte) -1, (byte) i) && (this.A0E || A0G(r8, endOffset - 2))) {
                this.A01 = (i & 8) >> 3;
                this.A0F = (i & 1) == 0;
                if (!this.A0E) {
                    A05();
                } else {
                    A07();
                }
                r8.A0f(endOffset);
                return;
            }
            switch (this.A04 | i) {
                case 329:
                    this.A04 = 768;
                    iA09 = endOffset;
                    break;
                case 511:
                    this.A04 = 512;
                    iA09 = endOffset;
                    break;
                case 836:
                    this.A04 = 1024;
                    iA09 = endOffset;
                    break;
                case 1075:
                    A08();
                    r8.A0f(endOffset);
                    return;
                default:
                    int data = this.A04;
                    if (data != 256) {
                        this.A04 = 256;
                        iA09 = endOffset - 1;
                        int data2 = A0M[3].charAt(30);
                        if (data2 == 52) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A0M;
                        strArr[5] = "GFWHNKn9X7s15i1eiUIDtSq2eHiOoz5U";
                        strArr[1] = "NE8NIWAGBkU3RGGIPZnBOUiADBs4e2Uh";
                    } else {
                        iA09 = endOffset;
                    }
                    break;
            }
        }
        r8.A0f(iA09);
    }

    @RequiresNonNull({"currentOutput"})
    private void A0C(4J r8) {
        int iMin = Math.min(r8.A07(), this.A05 - this.A00);
        this.A0A.AI7(r8, iMin);
        int bytesToRead = this.A00;
        this.A00 = bytesToRead + iMin;
        int i = this.A00;
        int bytesToRead2 = this.A05;
        if (i == bytesToRead2) {
            if (this.A09 != -9223372036854775807L) {
                this.A0A.AIA(this.A09, 1, this.A05, 0, null);
                this.A09 += this.A07;
            }
            A06();
        }
    }

    private void A0D(H1 h1, long j, int i, int i2) {
        this.A06 = 4;
        this.A00 = i;
        this.A0A = h1;
        this.A07 = j;
        this.A05 = i2;
    }

    private boolean A0E(byte b, byte b2) {
        return A0F(((b & 255) << 8) | (b2 & 255));
    }

    public static boolean A0F(int i) {
        return (65526 & i) == 65520;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0078 */
    /* JADX WARN: Code duplicated, block: B:26:0x0079 */
    /* JADX WARN: Code duplicated, block: B:28:0x008b */
    /* JADX WARN: Code duplicated, block: B:29:0x008c */
    /* JADX WARN: Code duplicated, block: B:31:0x0097 */
    /* JADX WARN: Code duplicated, block: B:32:0x0098 */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf */
    /* JADX WARN: Code duplicated, block: B:46:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd */
    /* JADX WARN: Code duplicated, block: B:52:0x00de */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:57:0x00eb */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec */
    /* JADX WARN: Code duplicated, block: B:60:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:61:0x00f5 */
    private boolean A0G(4J r11, int i) {
        int iA04;
        byte[] bArrA0l;
        int dataLimit;
        int i2;
        int nextSyncPosition;
        int currentFrameVersion;
        int currentFrameVersion2;
        int currentFrameVersion3;
        int currentFrameVersion4;
        int currentFrameVersion5;
        int currentFrameVersion6;
        int currentFrameVersion7;
        r11.A0f(i + 1);
        if (!A0I(r11, this.A0H.A00, 1)) {
            return false;
        }
        this.A0H.A08(4);
        int iA05 = this.A0H.A04(1);
        int currentFrameVersion8 = this.A03;
        if (currentFrameVersion8 != -1) {
            int currentFrameVersion9 = this.A03;
            if (iA05 != currentFrameVersion9) {
                return false;
            }
        }
        int currentFrameVersion10 = this.A02;
        if (currentFrameVersion10 != -1) {
            4I r7 = this.A0H;
            String[] strArr = A0M;
            String str = strArr[6];
            String str2 = strArr[7];
            int iCharAt = str.charAt(30);
            int currentFrameVersion11 = str2.charAt(30);
            if (iCharAt == currentFrameVersion11) {
                A0M[3] = "jLrw1acULskGm0062b4gZF3kQyMgNqoA";
                if (!A0I(r11, r7.A00, 1)) {
                    return true;
                }
                this.A0H.A08(2);
                int iA06 = this.A0H.A04(4);
                int currentFrameVersion12 = this.A02;
                if (iA06 != currentFrameVersion12) {
                    return false;
                }
                int currentFrameVersion13 = i + 2;
                r11.A0f(currentFrameVersion13);
                if (!A0I(r11, this.A0H.A00, 4)) {
                    return true;
                }
                this.A0H.A08(14);
                iA04 = this.A0H.A04(13);
                if (iA04 < 7) {
                    return false;
                }
                bArrA0l = r11.A0l();
                dataLimit = r11.A0A();
                i2 = i + iA04;
                if (i2 >= dataLimit) {
                    return true;
                }
                nextSyncPosition = bArrA0l[i2];
                if (A0M[0].length() == 24) {
                    String[] strArr2 = A0M;
                    strArr2[2] = "CseuUypkgzVyQ9FeMZonHsAsUfwYiVF8";
                    strArr2[4] = "Ey77lIcw04xWGEhpgcU1ARBrUIvYEeZM";
                    if (nextSyncPosition == -1) {
                        currentFrameVersion5 = i2 + 1;
                        if (currentFrameVersion5 == dataLimit) {
                            return true;
                        }
                        currentFrameVersion6 = i2 + 1;
                        if (A0E((byte) -1, bArrA0l[currentFrameVersion6])) {
                            currentFrameVersion7 = i2 + 1;
                            if (((bArrA0l[currentFrameVersion7] & 8) >> 3) == iA05) {
                                return true;
                            }
                        }
                        return false;
                    }
                    if (bArrA0l[i2] != 73) {
                        return false;
                    }
                    currentFrameVersion = i2 + 1;
                    if (currentFrameVersion == dataLimit) {
                        return true;
                    }
                    currentFrameVersion2 = i2 + 1;
                    if (bArrA0l[currentFrameVersion2] != 68) {
                        return false;
                    }
                    currentFrameVersion3 = i2 + 2;
                    if (currentFrameVersion3 == dataLimit) {
                        return true;
                    }
                    currentFrameVersion4 = i2 + 2;
                    if (bArrA0l[currentFrameVersion4] == 51) {
                        return true;
                    }
                    return false;
                }
            }
        } else {
            if (!A0I(r11, this.A0H.A00, 4)) {
                return true;
            }
            this.A0H.A08(14);
            iA04 = this.A0H.A04(13);
            if (iA04 < 7) {
                return false;
            }
            bArrA0l = r11.A0l();
            dataLimit = r11.A0A();
            i2 = i + iA04;
            if (i2 >= dataLimit) {
                return true;
            }
            nextSyncPosition = bArrA0l[i2];
            if (A0M[0].length() == 24) {
                String[] strArr3 = A0M;
                strArr3[2] = "CseuUypkgzVyQ9FeMZonHsAsUfwYiVF8";
                strArr3[4] = "Ey77lIcw04xWGEhpgcU1ARBrUIvYEeZM";
                if (nextSyncPosition == -1) {
                    currentFrameVersion5 = i2 + 1;
                    if (currentFrameVersion5 == dataLimit) {
                        return true;
                    }
                    currentFrameVersion6 = i2 + 1;
                    if (A0E((byte) -1, bArrA0l[currentFrameVersion6])) {
                        currentFrameVersion7 = i2 + 1;
                        if (((bArrA0l[currentFrameVersion7] & 8) >> 3) == iA05) {
                            return true;
                        }
                    }
                    return false;
                }
                if (bArrA0l[i2] != 73) {
                    return false;
                }
                currentFrameVersion = i2 + 1;
                if (currentFrameVersion == dataLimit) {
                    return true;
                }
                currentFrameVersion2 = i2 + 1;
                if (bArrA0l[currentFrameVersion2] != 68) {
                    return false;
                }
                currentFrameVersion3 = i2 + 2;
                if (currentFrameVersion3 == dataLimit) {
                    return true;
                }
                currentFrameVersion4 = i2 + 2;
                if (bArrA0l[currentFrameVersion4] == 51) {
                    return true;
                }
                return false;
            }
        }
        throw new RuntimeException();
    }

    private boolean A0H(4J r3, byte[] bArr, int i) {
        int iMin = Math.min(r3.A07(), i - this.A00);
        int bytesToRead = this.A00;
        r3.A0k(bArr, bytesToRead, iMin);
        int bytesToRead2 = this.A00;
        this.A00 = bytesToRead2 + iMin;
        int bytesToRead3 = this.A00;
        return bytesToRead3 == i;
    }

    private boolean A0I(4J r3, byte[] bArr, int i) {
        if (r3.A07() < i) {
            return false;
        }
        r3.A0k(bArr, 0, i);
        return true;
    }

    public final long A0J() {
        return this.A08;
    }

    public final void A52(4J r3) throws 2i {
        A01();
        while (r3.A07() > 0) {
            switch (this.A06) {
                case 0:
                    A0B(r3);
                    break;
                case 1:
                    A0A(r3);
                    break;
                case 2:
                    if (A0H(r3, this.A0I.A0l(), 10)) {
                        A03();
                    }
                    break;
                case 3:
                    if (A0H(r3, this.A0H.A00, this.A0F ? 7 : 5)) {
                        A02();
                    }
                    break;
                case 4:
                    A0C(r3);
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    public final void A5U(GY gy, Ke ke) {
        ke.A05();
        this.A0D = ke.A04();
        this.A0C = gy.AJh(ke.A03(), 1);
        this.A0A = this.A0C;
        if (this.A0K) {
            ke.A05();
            this.A0B = gy.AJh(ke.A03(), 5);
            this.A0B.A6W(new 2D().A0y(ke.A04()).A11(A00(60, 15, 103)).A14());
            return;
        }
        this.A0B = new lO();
    }

    public final void AG5() {
    }

    public final void AG6(long j, int i) {
        if (j != -9223372036854775807L) {
            this.A09 = j;
        }
    }

    public final void AIL() {
        this.A09 = -9223372036854775807L;
        A04();
    }
}
