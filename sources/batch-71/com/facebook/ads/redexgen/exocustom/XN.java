package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.bridge.fbsdk.FBLoginASID;
import com.facebook.ads.internal.bridge.gms.AdvertisingId;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.redexgen.X.SQ;
import com.facebook.ads.redexgen.X.SU;
import com.facebook.ads.redexgen.X.SV;
import com.facebook.ads.redexgen.X.VZ;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class XN implements SV {
    public static byte[] A01;
    public final SQ A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-20, 25, 15, 29, 26, 20, 15};
    }

    public XN(SQ sq) {
        this.A00 = sq;
    }

    public final String A71() {
        return null;
    }

    public final String A7y() {
        return VZ.A02(this.A00);
    }

    public final String A7z() {
        return FBLoginASID.getFBLoginASID();
    }

    public final String A8N() {
        return AdInternalSettings.getMediationService();
    }

    public final String A8U() {
        return null;
    }

    public final SU A8p() {
        AdvertisingId advertisingIdInfoDirectly = AdvertisingId.getAdvertisingIdInfoDirectly(this.A00);
        if (advertisingIdInfoDirectly == null) {
            return null;
        }
        return new XV(this, advertisingIdInfoDirectly);
    }

    public final String A9I() {
        return AdInternalSettings.getUrlPrefix();
    }

    public final String A9K() {
        return A00(0, 7, 114);
    }

    public final String A9L() {
        return BuildConfigApi.getVersionName(this.A00);
    }

    public final boolean AAF() {
        return BuildConfigApi.isDebug();
    }
}
