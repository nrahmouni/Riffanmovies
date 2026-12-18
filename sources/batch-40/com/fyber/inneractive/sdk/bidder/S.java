package com.fyber.inneractive.sdk.bidder;

import com.fyber.inneractive.sdk.protobuf.e0;
import com.fyber.inneractive.sdk.protobuf.f0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum S implements e0 {
    NOCLICK(0),
    CTABUTTON(1),
    COMPANION(2),
    VIDEOVIEW(3),
    APPINFO(4),
    STOREPROMO(5),
    UNRECOGNIZED(-1);

    public static final int APPINFO_VALUE = 4;
    public static final int COMPANION_VALUE = 2;
    public static final int CTABUTTON_VALUE = 1;
    public static final int NOCLICK_VALUE = 0;
    public static final int STOREPROMO_VALUE = 5;
    public static final int VIDEOVIEW_VALUE = 3;
    private static final f0 internalValueMap = new f0() { // from class: com.fyber.inneractive.sdk.bidder.Q
        public final e0 a(int i) {
            if (i == 0) {
                return S.NOCLICK;
            }
            if (i == 1) {
                return S.CTABUTTON;
            }
            if (i == 2) {
                return S.COMPANION;
            }
            if (i == 3) {
                return S.VIDEOVIEW;
            }
            if (i == 4) {
                return S.APPINFO;
            }
            if (i != 5) {
                return null;
            }
            return S.STOREPROMO;
        }
    };
    private final int value;

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    S(int i) {
        this.value = i;
    }
}
