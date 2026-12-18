package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dw {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Map<String, String> f650 = new HashMap();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m840(String str) {
        String str2 = f650.get(str);
        if (str2 != null) {
            return str2;
        }
        f650.put(str, str);
        return str;
    }
}
