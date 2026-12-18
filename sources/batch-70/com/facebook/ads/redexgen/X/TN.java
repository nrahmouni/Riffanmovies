package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class TN {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{6, 6, 19, -9, 3, 2, -6, -3, -5, 19, 8, 7, 19, 1, 7, -5, -5, 8, -4, -18, -5, -1, -14, -20, -18, 8, -18, 1, -3, -5, -22, -4, -16, -16, -3, -15, -29, -16, -12, -25, -31, -29, -3, -15, -30, -23, -3, -12, -29, -16, -15, -25, -19, -20};
    }

    public static String A01(cu cuVar) {
        return AbstractC0336Ve.A00(cuVar).getString(A00(0, 15, 75), null);
    }

    public static String A02(cu cuVar) {
        return AbstractC0336Ve.A00(cuVar).getString(A00(15, 17, 64), null);
    }

    public static String A03(cu cuVar) {
        return AbstractC0336Ve.A00(cuVar).getString(A00(32, 22, 53), null);
    }

    public static void A05(cu cuVar) {
        AbstractC0336Ve.A00(cuVar).edit().remove(A00(32, 22, 53)).apply();
    }

    public static void A06(cu cuVar, String str, String str2) {
        AbstractC0336Ve.A00(cuVar).edit().putString(A00(32, 22, 53), str).putString(A00(15, 17, 64), str2).putString(A00(0, 15, 75), XG.A07(XG.A00())).apply();
    }
}
