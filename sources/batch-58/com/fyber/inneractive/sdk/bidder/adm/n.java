package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.protobuf.e0;
import com.fyber.inneractive.sdk.protobuf.f0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum n implements e0 {
    NONE(0),
    SINGLETAP(1),
    TRUESINGLETAP(2),
    UNRECOGNIZED(-1);

    public static final int NONE_VALUE = 0;
    public static final int SINGLETAP_VALUE = 1;
    public static final int TRUESINGLETAP_VALUE = 2;
    private static final f0 internalValueMap = new f0() { // from class: com.fyber.inneractive.sdk.bidder.adm.m
        public final e0 a(int i) {
            if (i == 0) {
                return n.NONE;
            }
            if (i == 1) {
                return n.SINGLETAP;
            }
            if (i != 2) {
                return null;
            }
            return n.TRUESINGLETAP;
        }
    };
    private final int value;

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    n(int i) {
        this.value = i;
    }
}
