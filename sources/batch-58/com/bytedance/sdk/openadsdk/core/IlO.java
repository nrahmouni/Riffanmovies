package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class IlO {
    private static final String IlO = EO();
    private static final String MY = cl.tV().EO();

    private static String EO() {
        char[] cArr = {203, 182, 168, 176, 207, 148, 149, 178, 205, 182, 149, 166, 134, 178, 184, 176, 206, 174, 187, 178, 150, 185, 167, 166};
        char[] cArr2 = new char[24];
        for (int i = 23; i >= 0; i--) {
            cArr2[23 - i] = (char) (cArr[i] ^ 255);
        }
        return new String(cArr2);
    }

    public static String IlO() {
        return new String(Base64.decode(IlO, 0)).substring(2);
    }

    public static String MY() {
        return new String(Base64.decode(MY, 0)).substring(2);
    }
}
