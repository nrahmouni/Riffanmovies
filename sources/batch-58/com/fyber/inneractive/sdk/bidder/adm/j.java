package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.protobuf.e0;
import com.fyber.inneractive.sdk.protobuf.f0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum j implements e0 {
    MANUAL(0),
    AUTOMATIC(1),
    UNRECOGNIZED(-1);

    public static final int AUTOMATIC_VALUE = 1;
    public static final int MANUAL_VALUE = 0;
    private static final f0 internalValueMap = new f0() { // from class: com.fyber.inneractive.sdk.bidder.adm.i
        public final e0 a(int i) {
            if (i == 0) {
                return j.MANUAL;
            }
            if (i != 1) {
                return null;
            }
            return j.AUTOMATIC;
        }
    };
    private final int value;

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    j(int i) {
        this.value = i;
    }
}
