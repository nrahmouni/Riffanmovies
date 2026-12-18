package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4I;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.GH;
import com.facebook.ads.redexgen.X.GI;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.KJ;
import com.facebook.ads.redexgen.X.Ke;
import com.facebook.ads.redexgen.X.or;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0310jx implements KJ {
    public static byte[] A0D;
    public static String[] A0E = {"eg1HF5xa7z40pAwthJhUwMgyYSflMm57", "vTWXZUhc0T5ye2gU", "5CU7tG4vDC5MrJOvyrKXJFg3lgmAd80k", "DBSeFcO6ZOsoqUplN3HsHa32omlpR5Gp", "ocqdBidFvokLCywFTEXKHS5uCgObv9g8", "Mmwr1Jc9dpTbQpvT", "ugccp26DZT8wLBdxyPVLtxapsfOoaJDE", "eNeWJfNXyWcyw1SOouQPEZVsCwWfQhE2"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public or A05;
    public H1 A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public final 4I A0A;
    public final 4J A0B;
    public final String A0C;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] - i3) - 29;
            String[] strArr = A0E;
            if (strArr[1].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0E;
            strArr2[7] = "llPzXaIPGYOm1jx09XShEDSvCSxFzIZB";
            strArr2[4] = "gGGXbxf7z5B4GQeBG0q6dPqvCPeZy7ri";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0D = new byte[]{-108, -88, -105, -100, -94, 98, -108, -106, 103};
    }

    static {
        A02();
    }

    public C0310jx() {
        this(null);
    }

    public C0310jx(String str) {
        this.A0A = new 4I(new byte[16]);
        this.A0B = new 4J(this.A0A.A00);
        this.A02 = 0;
        this.A00 = 0;
        this.A09 = false;
        this.A08 = false;
        this.A04 = -9223372036854775807L;
        this.A0C = str;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0057 */
    @RequiresNonNull({"output"})
    private void A01() {
        this.A0A.A08(0);
        GH ghA04 = GI.A04(this.A0A);
        or orVar = this.A05;
        String strA00 = A00(0, 9, 22);
        if (orVar != null) {
            int i = ghA04.A01;
            String[] strArr = A0E;
            if (strArr[1].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0E;
            strArr2[7] = "SKD2aiuMz12sC9MEHPwFtgw1C1HH3qQd";
            strArr2[4] = "2YOZvYYyczeO9UVS3DIHqXjJCxImTVhM";
            if (i != this.A05.A06 || ghA04.A04 != this.A05.A0G || !strA00.equals(this.A05.A0W)) {
                this.A05 = new 2D().A0y(this.A07).A11(strA00).A0b(ghA04.A01).A0m(ghA04.A04).A10(this.A0C).A14();
                this.A06.A6W(this.A05);
            }
        } else {
            this.A05 = new 2D().A0y(this.A07).A11(strA00).A0b(ghA04.A01).A0m(ghA04.A04).A10(this.A0C).A14();
            this.A06.A6W(this.A05);
        }
        this.A01 = ghA04.A02;
        long j = (((long) ghA04.A03) * 1000000) / ((long) this.A05.A0G);
        String[] strArr3 = A0E;
        if (strArr3[7].charAt(24) != strArr3[4].charAt(24)) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0E;
        strArr4[6] = "AWQIxDR1BxjJqdSwyyHMPwKr6xoKH6oB";
        strArr4[2] = "F7eavifvP420Kso3ywMcgn0EXVt9uheB";
        this.A03 = j;
    }

    private boolean A03(4J r6) {
        while (true) {
            if (r6.A07() <= 0) {
                return false;
            }
            if (!this.A09) {
                this.A09 = r6.A0I() == 172;
            } else {
                int iA0I = r6.A0I();
                this.A09 = iA0I == 172;
                if (iA0I == 64 || iA0I == 65) {
                    this.A08 = iA0I == 65;
                    return true;
                }
            }
        }
    }

    private boolean A04(4J r3, byte[] bArr, int i) {
        int iMin = Math.min(r3.A07(), i - this.A00);
        int bytesToRead = this.A00;
        r3.A0k(bArr, bytesToRead, iMin);
        int bytesToRead2 = this.A00;
        this.A00 = bytesToRead2 + iMin;
        int bytesToRead3 = this.A00;
        return bytesToRead3 == i;
    }

    public final void A52(4J r12) {
        3M.A02(this.A06);
        while (r12.A07() > 0) {
            switch (this.A02) {
                case 0:
                    if (A03(r12)) {
                        this.A02 = 1;
                        this.A0B.A0l()[0] = -84;
                        this.A0B.A0l()[1] = (byte) (this.A08 ? 65 : 64);
                        this.A00 = 2;
                    }
                    break;
                case 1:
                    if (A04(r12, this.A0B.A0l(), 16)) {
                        A01();
                        this.A0B.A0f(0);
                        this.A06.AI7(this.A0B, 16);
                        this.A02 = 2;
                    }
                    break;
                case 2:
                    int iMin = Math.min(r12.A07(), this.A01 - this.A00);
                    this.A06.AI7(r12, iMin);
                    int bytesToRead = this.A00;
                    this.A00 = bytesToRead + iMin;
                    int i = this.A00;
                    int bytesToRead2 = this.A01;
                    if (i != bytesToRead2) {
                        continue;
                    } else {
                        long j = this.A04;
                        String[] strArr = A0E;
                        String str = strArr[1];
                        String str2 = strArr[5];
                        int length = str.length();
                        int bytesToRead3 = str2.length();
                        if (length != bytesToRead3) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0E;
                        strArr2[7] = "IAM9NHxQABFG0hTE5bn7OXwICUUtPCRY";
                        strArr2[4] = "ryput7yIrWVq6mIAY3kQFQghClw5ei8P";
                        if (j != -9223372036854775807L) {
                            this.A06.AIA(this.A04, 1, this.A01, 0, null);
                            this.A04 += this.A03;
                        }
                        this.A02 = 0;
                    }
                    break;
            }
        }
    }

    public final void A5U(GY gy, Ke ke) {
        ke.A05();
        this.A07 = ke.A04();
        this.A06 = gy.AJh(ke.A03(), 1);
    }

    public final void AG5() {
    }

    public final void AG6(long j, int i) {
        if (j != -9223372036854775807L) {
            this.A04 = j;
        }
    }

    public final void AIL() {
        this.A02 = 0;
        this.A00 = 0;
        this.A09 = false;
        this.A08 = false;
        this.A04 = -9223372036854775807L;
    }
}
