package com.facebook.ads.redexgen.exocustom;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.redexgen.X.6y;
import com.facebook.ads.redexgen.X.Ma;
import com.facebook.ads.redexgen.X.Sv;
import com.facebook.ads.redexgen.X.Sw;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.VF;
import com.facebook.ads.redexgen.X.W9;
import com.facebook.ads.redexgen.X.WB;
import com.facebook.ads.redexgen.X.WQ;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class hO implements Ma {
    public static byte[] A02;
    public final /* synthetic */ 6y A00;
    public final /* synthetic */ Runnable A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{64, 78, 68, 71, 78, 20, 79, 18, 77, 104, 109, 124, 120, 105, 126, 44, 101, 127, 44, 98, 121, 96, 96, 44, 99, 98, 44, 96, 99, 109, 104, 69, 98, 120, 105, 126, 127, 120, 101, 120, 101, 109, 96, 77, 104, 59, 28, 6, 23, 0, 1, 6, 27, 6, 27, 19, 30, 82, 27, 31, 2, 0, 23, 1, 1, 27, 29, 28, 82, 20, 27, 0, 23, 22, 63, 48, 1, 63, 61, 42, 55, 40, 55, 42, 39, 101, 106, 96, 118, 107, 109, 96, 42, 109, 106, 112, 97, 106, 112, 42, 101, 103, 112, 109, 107, 106, 42, 82, 77, 65, 83, 34, 51, 42, 109, 108, 75, 108, 118, 103, 112, 113, 118, 107, 118, 107, 99, 110, 78, 109, 101, 101, 107, 108, 101, 75, 111, 114, 112, 103, 113, 113, 107, 109, 108};
    }

    public hO(6y r1, Runnable runnable) {
        this.A00 = r1;
        this.A01 = runnable;
    }

    public final void ADY(iS iSVar, String str, boolean z) {
        this.A00.A07.A0C();
        boolean z2 = !TextUtils.isEmpty(str);
        if (z && z2) {
            try {
                Intent intent = new Intent(A00(85, 26, 62));
                intent.setData(WQ.A00(str));
                WB.A0D(this.A00.A0B, intent);
            } catch (W9 e) {
                Throwable cause = e.getCause();
                W9 cause2 = e;
                if (cause != null) {
                    cause2 = e.getCause();
                }
                this.A00.A0B.A08().AAy(A00(74, 11, 100), Sv.A04, new Sw(cause2));
            }
        }
    }

    public final void ADZ(iS iSVar) {
        this.A00.A07.A04();
    }

    public final void ADa(iS iSVar) {
        this.A00.A07.A05();
    }

    public final void ADb(iS iSVar) {
        if (iSVar != this.A00.A00) {
            return;
        }
        if (iSVar == null) {
            this.A00.A0B.A08().AAy(A00(111, 3, 121), Sv.A0X, new Sw(A00(8, 37, 54)));
            ADc(iSVar, AdError.internalError(2004));
            return;
        }
        this.A00.A0H().removeCallbacks(this.A01);
        this.A00.A01 = iSVar;
        6y.A01(this.A00);
        this.A00.A07.A0F(iSVar);
    }

    public final void ADc(iS iSVar, AdError adError) {
        if (iSVar != this.A00.A00) {
            return;
        }
        this.A00.A0H().removeCallbacks(this.A01);
        this.A00.A0Q(iSVar);
        this.A00.A0B.A0F().A5Y(adError.getErrorCode(), adError.getErrorMessage());
        this.A00.A07.A0G(new V1(adError.getErrorCode(), adError.getErrorMessage()));
    }

    public final void ADd(iS iSVar) {
        VF.A05(A00(114, 31, 56), A00(45, 29, 72), A00(0, 8, 77));
        this.A00.A07.A0D();
        this.A00.A0O();
    }

    public final void ADe() {
        this.A00.A07.A08();
    }

    public final void ADf() {
        this.A00.A07.A06();
    }

    public final void ADg() {
        this.A00.A07.A07();
    }

    public final void onInterstitialActivityDestroyed() {
        this.A00.A07.A02();
    }
}
