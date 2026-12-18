package com.fyber.inneractive.sdk.bidder;

import com.fyber.inneractive.sdk.protobuf.e0;
import com.fyber.inneractive.sdk.protobuf.f0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum D implements e0 {
    UNSECURE(0),
    SECURE(1),
    PARTIALLYSECURE(2),
    UNRECOGNIZED(-1);

    public static final int PARTIALLYSECURE_VALUE = 2;
    public static final int SECURE_VALUE = 1;
    public static final int UNSECURE_VALUE = 0;
    private static final f0 internalValueMap = new f0() { // from class: com.fyber.inneractive.sdk.bidder.C
        public final e0 a(int i) {
            if (i == 0) {
                return D.UNSECURE;
            }
            if (i == 1) {
                return D.SECURE;
            }
            if (i != 2) {
                return null;
            }
            return D.PARTIALLYSECURE;
        }
    };
    private final int value;

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    D(int i) {
        this.value = i;
    }
}
