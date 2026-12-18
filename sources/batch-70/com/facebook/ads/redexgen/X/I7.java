package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class I7 extends AbstractRunnableC0351Vt {
    public static byte[] A02;
    public final /* synthetic */ bl A00;
    public final /* synthetic */ 3Q A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-103, -52, -67, -67, -68, -55, -64, -59, -66, 119, -64, -59, -69, -68, -67, -64, -59, -64, -53, -68, -61, -48};
    }

    public I7(bl blVar, 3Q r2) {
        this.A00 = blVar;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0351Vt
    public final void A07() {
        if (bl.A01(this.A00).getState() == eU.A02 && bl.A01(this.A00).getCurrentPositionInMillis() == this.A01.A00()) {
            bl.A0G(this.A00, A00(0, 22, 47));
        }
    }
}
