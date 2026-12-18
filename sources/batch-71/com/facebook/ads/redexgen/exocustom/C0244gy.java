package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.redexgen.X.MP;
import com.facebook.ads.redexgen.X.MQ;
import com.facebook.ads.redexgen.X.Ne;
import com.facebook.ads.redexgen.X.Rb;
import com.facebook.ads.redexgen.X.Sv;
import com.facebook.ads.redexgen.X.Sw;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.WR;
import com.facebook.ads.redexgen.X.WT;
import com.facebook.ads.redexgen.X.XG;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0244gy extends MQ {
    public static byte[] A01;
    public final /* synthetic */ C0242gw A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 43);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{9, 24, 1, 36, 40, 41, 51, 53, 40, 43, 43, 34, 53, 103, 46, 52, 103, 41, 50, 43, 43};
    }

    public C0244gy(C0242gw c0242gw) {
        this.A00 = c0242gw;
    }

    public final void A06() {
        this.A00.A08.onRewardServerFailed();
    }

    public final void A07() {
        this.A00.A08.onRewardServerSuccess();
    }

    public final void A08() {
        if (this.A00.A03 == null) {
            this.A00.A08.onRewardedVideoCompleted();
        }
    }

    public final void A09() {
        if (this.A00.A03 == null) {
            this.A00.A08.onRewardedVideoActivityDestroyed();
        }
    }

    public final void A0A() {
        if (this.A00.A03 != null) {
            Rb rb = (Rb) this.A00.A03.buildShowAdConfig();
            rb.A02(System.currentTimeMillis() - this.A00.A02);
            this.A00.A03.show(rb.build());
            return;
        }
        this.A00.A08.onRewardedVideoClosed();
    }

    public final void A0C() {
        this.A00.A07.A0F().A3C();
        this.A00.A08.onAdClicked(this.A00.A09.A6c());
    }

    public final void A0D() {
        this.A00.A08.onLoggingImpression(this.A00.A09.A6c());
    }

    public final void A0F(MP mp) {
        if (this.A00.A05 == null) {
            this.A00.A07.A08().AAy(A00(0, 3, 67), Sv.A0N, new Sw(A00(3, 18, 108)));
            return;
        }
        iA iAVar = (iA) mp;
        if (this.A00.A09.A03 != null) {
            iAVar.A02(this.A00.A09.A03);
        }
        this.A00.A09.A00 = iAVar.A0H();
        this.A00.A06 = true;
        this.A00.A04 = this.A00.A05.A0I();
        if (this.A00.A04 != null) {
            int iA1x = 0;
            if (!this.A00.A04.A1T()) {
                iA1x = ((AbstractC0263hy) this.A00.A04).A1x();
            }
            if (iA1x > 0) {
                WR wr = new WR();
                if (wr.A09(this.A00.A07, this.A00.A09.A06, iA1x)) {
                    wr.A08(this.A00.A07, true);
                    this.A00.A03 = wr.A07(this.A00.A07, this.A00.A09.A0D, this.A00.A09.A06);
                } else {
                    wr.A08(this.A00.A07, false);
                }
            }
        }
        if (this.A00.A03 != null) {
            ((AbstractC0263hy) this.A00.A04).A2A(true);
            RewardedVideoAd.RewardedVideoLoadAdConfig loadAdConfig = this.A00.A03.buildLoadAdConfig().withFailOnCacheFailureEnabled(true).withRewardData(this.A00.A04.A0p()).withAdExperience(this.A00.A09.A02).withAdListener(new Ne(this)).build();
            this.A00.A03.loadAd(loadAdConfig);
            return;
        }
        this.A00.A08.onAdLoaded(this.A00.A09.A6c());
    }

    public final void A0G(V1 v1) {
        this.A00.A0D(true);
        this.A00.A09.A0B.A0F().A3F(XG.A01(this.A00.A01), v1.A03().getErrorCode(), v1.A04());
        this.A00.A08.onError(this.A00.A09.A6c(), WT.A00(v1));
    }
}
