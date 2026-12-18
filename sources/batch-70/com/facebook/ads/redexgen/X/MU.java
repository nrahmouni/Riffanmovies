package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class MU {
    public static MP A00;

    public final MP A00(dL dLVar, AdPlacementType adPlacementType) {
        if (A00 != null) {
            return A00;
        }
        switch (adPlacementType) {
            case BANNER:
                return new 7L();
            case MEDIUM_RECTANGLE:
                if (U7.A1N(dLVar)) {
                    return new 7K();
                }
                return new 7L();
            case INTERSTITIAL:
                return new iS();
            case NATIVE:
                return new iN(dLVar);
            case NATIVE_BANNER:
                return new 7F(dLVar);
            case REWARDED_VIDEO:
                return new 7B();
            default:
                return null;
        }
    }
}
