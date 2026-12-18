package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.5J;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0370mp implements 5J {
    public static byte[] A00;
    public static final boolean A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{32, 39, 53, 35, 35, 36, 54, 47, 58, 22, 26, 1, 20, 21};
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038 */
    static {
        boolean z;
        A01();
        if (A00(8, 6, 91).equals(4a.A05)) {
            if (!A00(4, 4, 66).equals(4a.A06)) {
                if (!A00(0, 4, 65).equals(4a.A06)) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
        }
        A01 = z;
    }
}
