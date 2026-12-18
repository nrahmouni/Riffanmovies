package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.0Q;
import com.facebook.ads.redexgen.X.44;
import com.facebook.ads.redexgen.X.8F;
import com.facebook.ads.redexgen.X.8J;
import com.facebook.ads.redexgen.X.8p;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0375mu implements 8J {
    public static byte[] A01;
    public static String[] A02 = {"", "W3zKx7uimPBnuqB79eRuk71Lq6Q9Tdtq", "pdw5IcOEDsyx", "PznYxCtiabQ1XXQUVp9BfEAYIGk6ZsUE", "E1k4hPJKfb0MvebzJOZYusmHHBWvORO7", "bmueFxdYYt0nqn8p", "GRfRtgnBgmJZB0Qq", "VS7ML1wDeymmTLeKFRcttz7uEm3bVRGQ"};
    public final /* synthetic */ 0Q A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A02;
            if (strArr[5].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            A02[4] = "fuFs1gweK6T0kCx4bj1F2DHsk5QuVwMS";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 8);
            i4++;
        }
    }

    public static void A01() {
        A01 = new byte[]{47, 27, 10, 7, 1, 78, 29, 7, 0, 5, 78, 11, 28, 28, 1, 28, 32, 8, 9, 4, 12, 46, 2, 9, 8, 14, 44, 24, 9, 4, 2, 63, 8, 3, 9, 8, 31, 8, 31, 55, 54, 11, 52, 61, 61, 40, 24, 25, 32, 22, 28, 18, 2, 7};
    }

    static {
        A01();
    }

    public C0375mu(0Q r1) {
        this.A00 = r1;
    }

    public /* synthetic */ C0375mu(0Q r1, 8p r2) {
        this(r1);
    }

    public final void ACV(Exception exc) {
        44.A08(A00(16, 23, 101), A00(0, 16, 102), exc);
        0Q.A06(this.A00).A0D(exc);
    }

    public final void ACW(8F r2) {
        0Q.A06(this.A00).A0B(r2);
    }

    public final void ACX(8F r2) {
        0Q.A06(this.A00).A0C(r2);
    }

    public final void AEN() {
        0Q.A05(this.A00);
        if (0 != 0) {
            0Q.A05(this.A00);
            throw new NullPointerException(A00(46, 8, 127));
        }
    }

    public final void AEO() {
        0Q.A05(this.A00);
        if (0 != 0) {
            0Q.A05(this.A00);
            throw new NullPointerException(A00(39, 7, 80));
        }
    }

    public final void AEg(long j) {
        0Q.A06(this.A00).A03(j);
    }

    public final void AEh() {
        this.A00.A26();
    }

    public final void AFF(boolean z) {
        0Q.A06(this.A00).A0I(z);
    }

    public final void AFZ(int i, long j, long j2) {
        0Q.A06(this.A00).A01(i, j, j2);
    }
}
