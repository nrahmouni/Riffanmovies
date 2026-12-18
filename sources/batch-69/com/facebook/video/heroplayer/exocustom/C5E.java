package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.bl;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5E, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C5E extends DP {
    public static byte[] A01;
    public final /* synthetic */ bl A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{112, 108, 97, 121};
    }

    public C5E(bl blVar) {
        this.A00 = blVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A02, reason: from bridge method before code generation */
    public final void A03(DQ dq) {
        bl.A0M(this.A00, true);
        bl.A00(this.A00).AFh(A00(0, 4, 106), bl.A05(this.A00));
    }
}
