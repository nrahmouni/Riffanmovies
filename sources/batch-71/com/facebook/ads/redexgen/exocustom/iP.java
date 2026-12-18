package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.redexgen.X.6M;
import com.facebook.ads.redexgen.X.7K;
import com.facebook.ads.redexgen.X.MX;
import com.facebook.ads.redexgen.X.S7;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.XG;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class iP implements S7 {
    public static byte[] A04;
    public final /* synthetic */ MX A00;
    public final /* synthetic */ 7K A01;
    public final /* synthetic */ 6M A02;
    public final /* synthetic */ Y9 A03;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-109, -82, -74, -71, -78, -79, 109, -63, -68, 109, -79, -68, -60, -69, -71, -68, -82, -79, 109, -82, 109, -70, -78, -79, -74, -82, 123};
    }

    public iP(7K r1, Y9 y9, MX mx, 6M r4) {
        this.A01 = r1;
        this.A03 = y9;
        this.A00 = mx;
        this.A02 = r4;
    }

    public final void ACh() {
        AdErrorType adErrorType = AdErrorType.CACHE_FAILURE_ERROR;
        String strA00 = A00(0, 27, 69);
        this.A02.A0R().A3F(XG.A01(7K.A00(this.A01)), adErrorType.getErrorCode(), strA00);
        this.A00.ADj(this.A01, V1.A01(adErrorType, strA00));
    }

    public final void ACq() {
        this.A03.A0J();
        this.A00.ACc(this.A01, this.A03);
        this.A02.A0R().A4G(7K.A01(this.A01) != null);
    }
}
