package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class NR {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 115);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{11, 77, 81, 72, 73};
    }

    public static void A02(dL dLVar, hy hyVar, boolean z, NP np) {
        if (!U7.A27(dLVar)) {
            SF sf = new SF(dLVar);
            NB nbA07 = hyVar.A20().A0H().A07();
            sf.A0e(new C0307Ua(hyVar.A25(), dLVar.A0A()));
            if (nbA07 == null) {
                np.AEZ(AdError.CACHE_ERROR);
                return;
            }
            if (nbA07.A0O()) {
                np.AEa();
                return;
            }
            SB sb = new SB(nbA07.A0F(), hyVar.A17(), hyVar.A0v());
            sb.A04 = true;
            sb.A03 = A00(0, 5, 86);
            switch (NO.A00[nbA07.A0A().ordinal()]) {
                case 1:
                case 2:
                    sf.A0Y(sb);
                    break;
            }
            sf.A0c(new SD(hyVar.A23().A01(), -1, -1, hyVar.A17(), hyVar.A0v()));
            sf.A0c(new SD(nbA07.A0E(), -1, -1, hyVar.A17(), hyVar.A0v()));
            sf.A0X(new hZ(dLVar, np, sf, nbA07, z), new S8(hyVar.A17(), hyVar.A0v()));
            return;
        }
        np.AEa();
    }
}
