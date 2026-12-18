package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.redexgen.X.7L;
import com.facebook.ads.redexgen.X.N3;
import com.facebook.ads.redexgen.X.Nw;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.W2;
import com.facebook.ads.redexgen.X.X0;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class iU extends eW {
    public static byte[] A01;
    public final /* synthetic */ 7L A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{78, 77, 66, 66, 73, 94};
    }

    public iU(7L r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.exocustom.eW
    public final void A03() {
        if (!7L.A05(this.A00).A07()) {
            7L.A05(this.A00).A05();
            7L.A03(this.A00).A0R().A4I(7L.A01(this.A00) != null);
            7L.A03(this.A00).A0R().A3D();
            Nw.A02(7L.A02(this.A00).A0t(), X0.A00(A00(0, 6, 63)));
            7L.A04(this.A00).AB5(7L.A02(this.A00).A25(), new C0056Zp().A03(7L.A06(this.A00)).A02(7L.A05(this.A00)).A04(7L.A02(this.A00).A0u()).A05());
            if (U7.A19(7L.A03(this.A00))) {
                W2.A00(7L.A03(this.A00)).A0E(AdPlacementType.BANNER.toString(), 7L.A02(this.A00).A25());
            }
            N3.A07(7L.A02(this.A00) == null ? null : 7L.A02(this.A00).A21(), 7L.A03(this.A00));
            7L.A06(this.A00).A0V();
        }
    }
}
