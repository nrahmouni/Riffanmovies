package com.fyber.inneractive.sdk.bidder;

import com.fyber.inneractive.sdk.protobuf.e0;
import com.fyber.inneractive.sdk.protobuf.f0;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.bidder.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum EnumC0023q implements e0 {
    NATIVE(0),
    UNITY3D(1),
    UNRECOGNIZED(-1);

    public static final int NATIVE_VALUE = 0;
    public static final int UNITY3D_VALUE = 1;
    private static final f0 internalValueMap = new f0() { // from class: com.fyber.inneractive.sdk.bidder.p
        public final e0 a(int i) {
            if (i == 0) {
                return EnumC0023q.NATIVE;
            }
            if (i != 1) {
                return null;
            }
            return EnumC0023q.UNITY3D;
        }
    };
    private final int value;

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    EnumC0023q(int i) {
        this.value = i;
    }
}
