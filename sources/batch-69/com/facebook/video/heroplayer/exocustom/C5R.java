package com.facebook.video.heroplayer.exocustom;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5R, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C5R extends IllegalStateException {
    public static byte[] A02;
    public final int A00;
    public final int A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-118, -90, -118, -84, -87, -36, -51, -51, -52, -39, -121, -37, -42, -42, -121, -38, -44, -56, -45, -45, -121, -113};
    }

    public C5R(int i, int i2) {
        super(A00(4, 18, 86) + i + A00(0, 3, 89) + i2 + A00(3, 1, 114));
        this.A00 = i;
        this.A01 = i2;
    }
}
