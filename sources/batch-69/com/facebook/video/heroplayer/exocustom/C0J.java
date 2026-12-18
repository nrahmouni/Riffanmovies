package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.jA;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0J, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0J extends AbstractC00000a {
    public static byte[] A00;
    public static final BZ A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{9, 34, 43, 56, 7, 43, 62, 41, 34, 47, 56, 100, 36, 37, 36, 47, 98, 99};
    }

    static {
        A01();
        A01 = new C0J();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0J() {
        final String strA00 = A00(0, 18, 12);
        new AbstractC00401p(strA00) { // from class: com.facebook.ads.redexgen.X.0a
            public final String A00;

            {
                this.A00 = (String) jA.A04(strA00);
            }

            public final String toString() {
                return this.A00;
            }
        };
    }

    @Override // com.facebook.video.heroplayer.exocustom.BZ
    public final int A08(CharSequence sequence, int start) {
        int length = sequence.length();
        jA.A01(start, length);
        return -1;
    }

    @Override // com.facebook.video.heroplayer.exocustom.BZ
    public final boolean A09(char c) {
        return false;
    }
}
