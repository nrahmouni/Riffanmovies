package com.facebook.video.heroplayer.exocustom;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.redexgen.X.bj;
import com.facebook.ads.redexgen.X.bl;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.54, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AnonymousClass54 extends DV {
    public static byte[] A01;
    public final /* synthetic */ bl A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{19, 4, 4, 25, 4};
    }

    public AnonymousClass54(bl blVar) {
        this.A00 = blVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A02, reason: from bridge method before code generation */
    public final void A03(DW dw) {
        new Handler(Looper.getMainLooper()).post(new bj(this));
        bl.A00(this.A00).AFh(A00(0, 5, 126), bl.A05(this.A00));
    }
}
