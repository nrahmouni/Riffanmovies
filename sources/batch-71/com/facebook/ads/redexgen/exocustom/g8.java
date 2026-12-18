package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.6g;
import com.facebook.ads.redexgen.X.Pi;
import com.facebook.ads.redexgen.X.Pj;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class g8 implements Pi {
    public static byte[] A01;
    public final /* synthetic */ 6g A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-10, 0, -9};
    }

    public g8(6g r1) {
        this.A00 = r1;
    }

    private final void A02(Pj pj) {
        throw new NullPointerException(A00(0, 3, 40));
    }

    public final void AD2(Pj pj) {
        A02(pj);
        throw null;
    }
}
