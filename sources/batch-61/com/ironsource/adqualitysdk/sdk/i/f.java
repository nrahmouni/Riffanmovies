package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static int f35;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static int f36;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final Object f37 = new Object();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static char[] m7(long j, char[] cArr, int i) {
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int i2 = 4;
        int i3 = 0;
        for (int i4 = 0; i4 < cArr.length; i4++) {
            if ((((j >>> i4) & 1) != i || i3 >= 4) && i2 < length) {
                cArr2[i2] = cArr[i4];
                i2++;
            } else {
                cArr2[i3] = cArr[i4];
                i3++;
            }
        }
        return cArr2;
    }
}
