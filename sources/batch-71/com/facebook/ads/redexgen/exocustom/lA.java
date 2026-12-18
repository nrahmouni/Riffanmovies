package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.GA;
import com.facebook.ads.redexgen.X.GB;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.HI;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class lA extends HI {
    public static byte[] A03;
    public static String[] A04 = {"lB4dHhjpy3abWZhQq1wH5EBAR", "ZuPpDuw", "FbPLOQU", "", "U7rP1AfGJoZ3goBfYNThYKT2IP", "TmhX3SF8er8D0wPa9QxyxNkwR", "Alay8YZwXgHUhbAemAZh94CmGu", "aeAWKwor"};
    public static final int[] A05;
    public int A00;
    public boolean A01;
    public boolean A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        String[] strArr = A04;
        if (strArr[6].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[6] = "jv2UBL9GlnQlzNWQDlysyfO0pU";
        strArr2[4] = "rlPmYvRzpLfwn1KnxKXQ0LEEGB";
        A03 = new byte[]{-37, 15, -2, 3, 9, -70, 0, 9, 12, 7, -5, 14, -70, 8, 9, 14, -70, 13, 15, 10, 10, 9, 12, 14, -1, -2, -44, -70, -33, -13, -30, -25, -19, -83, -27, -75, -81, -81, -85, -33, -22, -33, -11, -88, -68, -85, -80, -74, 118, -82, 126, 120, 120, 116, -76, -77, -88, -66, 126, -110, -127, -122, -116, 76, -118, -115, 81, 126, 74, -119, 126, -111, -118, -72, -52, -69, -64, -58, -122, -60, -57, -68, -66};
    }

    static {
        A01();
        A05 = new int[]{5512, 11025, 22050, 44100};
    }

    public lA(H1 h1) {
        super(h1);
    }

    public final boolean A0B(4J r7) throws l6 {
        if (!this.A02) {
            int iA0I = r7.A0I();
            int header = iA0I >> 4;
            this.A00 = header & 15;
            if (this.A00 == 2) {
                int header2 = iA0I >> 2;
                ((HI) this).A00.A6W(new 2D().A11(A00(73, 10, 58)).A0b(1).A0m(A05[header2 & 3]).A14());
                this.A01 = true;
            } else if (this.A00 == 7 || this.A00 == 8) {
                ((HI) this).A00.A6W(new 2D().A11(this.A00 == 7 ? A00(28, 15, 97) : A00(43, 15, 42)).A0b(1).A0m(8000).A14());
                this.A01 = true;
            } else if (this.A00 != 10) {
                throw new l6(A00(0, 28, 125) + this.A00);
            }
            this.A02 = true;
        } else {
            r7.A0g(1);
        }
        return true;
    }

    public final boolean A0C(4J r12, long j) throws 2i {
        if (this.A00 == 2) {
            int iA07 = r12.A07();
            ((HI) this).A00.AI7(r12, iA07);
            ((HI) this).A00.AIA(j, 1, iA07, 0, null);
            return true;
        }
        int iA0I = r12.A0I();
        if (iA0I == 0 && !this.A01) {
            int packetType = r12.A07();
            byte[] bArr = new byte[packetType];
            int packetType2 = bArr.length;
            r12.A0k(bArr, 0, packetType2);
            GA gaA03 = GB.A03(bArr);
            2D r1 = new 2D().A11(A00(58, 15, 0)).A0w(gaA03.A02);
            int packetType3 = gaA03.A00;
            2D r2 = r1.A0b(packetType3);
            int packetType4 = gaA03.A01;
            ((HI) this).A00.A6W(r2.A0m(packetType4).A12(Collections.singletonList(bArr)).A14());
            this.A01 = true;
            return false;
        }
        if (this.A00 == 10 && iA0I != 1) {
            return false;
        }
        int iA08 = r12.A07();
        ((HI) this).A00.AI7(r12, iA08);
        ((HI) this).A00.AIA(j, 1, iA08, 0, null);
        return true;
    }
}
