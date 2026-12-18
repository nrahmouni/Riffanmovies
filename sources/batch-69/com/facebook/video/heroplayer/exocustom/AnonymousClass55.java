package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.bl;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.55, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AnonymousClass55 extends DX {
    public static byte[] A01;
    public final /* synthetic */ bl A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 95);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{107, 103, 101, 120, 100, 109, 124, 109, 108};
    }

    public AnonymousClass55(bl blVar) {
        this.A00 = blVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A02, reason: from bridge method before code generation */
    public final void A03(C00783d c00783d) {
        bl.A0E(this.A00);
        bl.A00(this.A00).AFh(A00(0, 9, 87), bl.A06(this.A00, bl.A01(this.A00).getDuration()));
    }
}
