package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3r;
import com.facebook.ads.redexgen.X.3s;
import com.facebook.ads.redexgen.X.Vl;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class RunnableC0121cc implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ 3s A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{22, 41, 36, 37, 47, 16, 44, 33, 57, 34, 33, 35, 43, 5, 50, 50, 47, 50};
    }

    public RunnableC0121cc(3s r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            3r.A0N(this.A00.A00, A00(0, 18, 81));
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
