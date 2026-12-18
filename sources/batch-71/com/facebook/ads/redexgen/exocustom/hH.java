package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.AdError;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.redexgen.X.6r;
import com.facebook.ads.redexgen.X.Mh;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.VF;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class hH implements Mh {
    public static byte[] A02;
    public static String[] A03 = {"prnrxiqBIRUWmtrywfPqKqEQqhVy", "ZIMYOFT0ZsWMsvQaDuWdcBD1JUfFlpFK", "eDL3S9t0lib8FebdadRdAEhF6DEMjh5k", "bs6kAZMpX5XJVmB6S4pTEB090dM9ax0i", "QHqe8jS5x4PwEQqsnwl", "gxNXj6OyEOj3k7PGi9sSLvTTkEfltc4s", "tcOGThQLxe2W2uuyyUr03jLhoPapxorM", "Kh0wErWL647o91YILjhTKlO7bRERsR4e"};
    public final /* synthetic */ 6r A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        if (A03[4].length() == 18) {
            throw new RuntimeException();
        }
        A03[7] = "PFnJtf9LUj4qa4JPPUOTumvSeGZYJypM";
        A02 = new byte[]{9, 8, 0, 92, 15, 13, 92, 1, 118, 65, 83, 69, 86, 64, 65, 64, 4, 114, 77, 64, 65, 75, 4, 77, 73, 84, 86, 65, 87, 87, 77, 75, 74, 4, 66, 77, 86, 65, 64, 64, 65, 125, 74, 88, 78, 93, 75, 74, 75, 121, 70, 75, 74, 64, 110, 75, 99, 64, 72, 72, 70, 65, 72, 102, 66, 95, 93, 74, 92, 92, 70, 64, 65};
    }

    static {
        A01();
    }

    public hH(6r r1, Runnable runnable) {
        this.A00 = r1;
        this.A01 = runnable;
    }

    public final void AF1(iA iAVar) {
        this.A00.A07.A06();
    }

    public final void AF2(iA iAVar) {
        this.A00.A07.A07();
    }

    public final void AF3(iA iAVar) {
        this.A00.A07.A0C();
    }

    public final void AF4(iA iAVar) {
        this.A00.A0H().removeCallbacks(this.A01);
        this.A00.A01 = iAVar;
        6r.A03(this.A00);
        if (this.A00.A07 != null) {
            this.A00.A07.A0F(iAVar);
        }
    }

    public final void AF5(iA iAVar) {
        VF.A05(A00(39, 34, 56), A00(8, 31, 51), A00(0, 8, 47));
        this.A00.A07.A0D();
        this.A00.A0O();
    }

    public final void AF6(iA iAVar) {
        this.A00.A07.A08();
    }

    public final void AF7(iA iAVar, AdError adError) {
        this.A00.A0H().removeCallbacks(this.A01);
        this.A00.A0B.A0F().A5Y(adError.getErrorCode(), adError.getErrorMessage());
        if (AdError.AD_PRESENTATION_ERROR.equals(adError) && U7.A1t(this.A00.A0B)) {
            this.A00.A07.A0G(V1.A00(AdErrorType.AD_PRESENTATION_ERROR));
        } else if (AdError.NO_FILL.equals(adError)) {
            this.A00.A07.A0G(V1.A00(AdErrorType.NO_FILL));
        } else {
            this.A00.A07.A0G(V1.A00(AdErrorType.INTERNAL_ERROR));
        }
        this.A00.A0Q(iAVar);
        if (A03[7].charAt(7) != 'L') {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[1] = "5mDNAkmPsKXxtvZqFgypt4QK4uBiUiuf";
        strArr[2] = "5tmiAUheAxojxdkmR27o6gIBrLCMojmA";
    }

    public final void onRewardedVideoActivityDestroyed() {
        this.A00.A07.A09();
    }

    public final void onRewardedVideoClosed() {
        this.A00.A07.A0A();
    }
}
