package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.protobuf.e0;
import com.fyber.inneractive.sdk.protobuf.f0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum s implements e0 {
    UNITDISPLAYTYPEUNKNOWN(0),
    BANNER(1),
    INTERSTITIAL(2),
    REWARDED(3),
    MRECT(4),
    UNRECOGNIZED(-1);

    public static final int BANNER_VALUE = 1;
    public static final int INTERSTITIAL_VALUE = 2;
    public static final int MRECT_VALUE = 4;
    public static final int REWARDED_VALUE = 3;
    public static final int UNITDISPLAYTYPEUNKNOWN_VALUE = 0;
    private static final f0 internalValueMap = new f0() { // from class: com.fyber.inneractive.sdk.bidder.adm.r
        public final e0 a(int i) {
            if (i == 0) {
                return s.UNITDISPLAYTYPEUNKNOWN;
            }
            if (i == 1) {
                return s.BANNER;
            }
            if (i == 2) {
                return s.INTERSTITIAL;
            }
            if (i == 3) {
                return s.REWARDED;
            }
            if (i != 4) {
                return null;
            }
            return s.MRECT;
        }
    };
    private final int value;

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    s(int i) {
        this.value = i;
    }
}
