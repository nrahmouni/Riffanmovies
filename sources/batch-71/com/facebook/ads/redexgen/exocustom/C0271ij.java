package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.ME;
import com.facebook.ads.redexgen.X.MH;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.WN;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ij, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0271ij extends MH {
    public static byte[] A01;
    public static final String A02;
    public final Uri A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{16, 43, 51, 54, 47, 46, -22, 62, 57, -22, 57, 58, 47, 56, -22, 54, 51, 56, 53, -22, 63, 60, 54, 4, -22};
    }

    static {
        A01();
        A02 = C0271ij.class.getSimpleName();
    }

    public C0271ij(dL dLVar, US us, String str, Uri uri) {
        super(dLVar, us, str);
        this.A00 = uri;
    }

    public final ME A0G(String str) {
        try {
            WN.A0E(new WN(), ((MH) this).A01, this.A00, ((MH) this).A03);
        } catch (Exception unused) {
            String str2 = A00(0, 25, 104) + this.A00.toString();
        }
        return ME.A09;
    }
}
