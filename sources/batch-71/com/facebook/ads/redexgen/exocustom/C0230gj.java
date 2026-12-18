package com.facebook.ads.redexgen.exocustom;

import android.os.Bundle;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.facebook.ads.redexgen.X.Nq;
import com.facebook.ads.redexgen.X.Ns;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0230gj extends Nq implements S2SRewardedVideoAdExtendedListener {
    public static byte[] A02;
    public final C0242gw A00;
    public final C0233gm A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 4);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-57, -52, -46, -35, -61, -48, -48, -51, -48, -35, -63, -51, -62, -61, -35, -55, -61, -41, -73, -68, -62, -51, -64, -60, -51, -60, -73, -78, -77, -67, -51, -78, -61, -64, -81, -62, -73, -67, -68, -51, -71, -77, -57, 114, 117, 116, 109, -123, 111, 116, 124, 103, 114, 111, 106, 103, 122, 111, 117, 116, -123, 122, 111, 115, 107, -123, 113, 107, 127, -107, -106, -108, -95, -121, -108, -108, -111, -108, -95, -113, -121, -107, -107, -125, -119, -121, -95, -115, -121, -101};
    }

    public C0230gj(String str, Ns ns, C0242gw c0242gw, C0233gm c0233gm) {
        super(str, ns);
        this.A00 = c0242gw;
        this.A01 = c0233gm;
    }

    public final void onAdClicked(Ad ad) {
        ((Nq) this).A00.AED(2104, ((Nq) this).A01, null);
    }

    public final void onAdLoaded(Ad ad) {
        Bundle bundle = new Bundle();
        bundle.putLong(A00(43, 26, 34), this.A00.A0F());
        bundle.putInt(A00(18, 25, 106), this.A01.A00);
        ((Nq) this).A00.AED(2100, ((Nq) this).A01, bundle);
    }

    public final void onError(Ad ad, AdError adError) {
        Bundle bundle = new Bundle();
        bundle.putString(A00(69, 21, 62), adError.getErrorMessage());
        bundle.putInt(A00(0, 18, 122), adError.getErrorCode());
        ((Nq) this).A00.AED(2103, ((Nq) this).A01, bundle);
    }

    public final void onLoggingImpression(Ad ad) {
        ((Nq) this).A00.AED(2105, ((Nq) this).A01, null);
    }

    public final void onRewardServerFailed() {
        ((Nq) this).A00.AED(3002, ((Nq) this).A01, null);
    }

    public final void onRewardServerSuccess() {
        ((Nq) this).A00.AED(3001, ((Nq) this).A01, null);
    }

    public final void onRewardedVideoActivityDestroyed() {
        ((Nq) this).A00.AED(2106, ((Nq) this).A01, null);
    }

    public final void onRewardedVideoClosed() {
        ((Nq) this).A00.AED(2110, ((Nq) this).A01, null);
    }

    public final void onRewardedVideoCompleted() {
        ((Nq) this).A00.AED(3000, ((Nq) this).A01, null);
    }
}
