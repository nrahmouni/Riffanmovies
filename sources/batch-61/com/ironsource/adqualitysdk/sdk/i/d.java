package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static int f31;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static int f32;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final Object f33 = new Object();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static int f34;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m4(int[] iArr) {
        for (int i = 0; i < iArr.length / 2; i++) {
            int i2 = iArr[i];
            iArr[i] = iArr[(iArr.length - i) - 1];
            iArr[(iArr.length - i) - 1] = i2;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static int m3(int i) {
        int[][] iArr = c.f27.f30;
        return ((iArr[0][i >>> 24] + iArr[1][(i >>> 16) & 255]) ^ iArr[2][(i >>> 8) & 255]) + iArr[3][i & 255];
    }
}
