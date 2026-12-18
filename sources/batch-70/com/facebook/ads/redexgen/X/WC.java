package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class WC implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ dL A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 108);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-55, -50, -51, -58, -1, -3, 6, -3, 10, 1, -5};
    }

    public WC(dL dLVar) {
        this.A00 = dLVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return;
        }
        try {
            C0278Sw otsl = new C0278Sw(A00(0, 4, 14));
            otsl.A05(1);
            otsl.A06(1);
            otsl.A0A(false);
            this.A00.A08().AAz(A00(4, 7, 44), AbstractC0277Sv.A1Y, otsl);
        } catch (Throwable th) {
            AbstractC0343Vl.A00(th, this);
        }
    }
}
