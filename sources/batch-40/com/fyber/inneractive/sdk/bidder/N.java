package com.fyber.inneractive.sdk.bidder;

import com.fyber.inneractive.sdk.protobuf.e0;
import com.fyber.inneractive.sdk.protobuf.f0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum N implements e0 {
    UNKNOWN(0),
    MALE(1),
    FEMALE(2),
    OTHER(3),
    UNRECOGNIZED(-1);

    public static final int FEMALE_VALUE = 2;
    public static final int MALE_VALUE = 1;
    public static final int OTHER_VALUE = 3;
    public static final int UNKNOWN_VALUE = 0;
    private static final f0 internalValueMap = new f0() { // from class: com.fyber.inneractive.sdk.bidder.M
        public final e0 a(int i) {
            if (i == 0) {
                return N.UNKNOWN;
            }
            if (i == 1) {
                return N.MALE;
            }
            if (i == 2) {
                return N.FEMALE;
            }
            if (i != 3) {
                return null;
            }
            return N.OTHER;
        }
    };
    private final int value;

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    N(int i) {
        this.value = i;
    }
}
