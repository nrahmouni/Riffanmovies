package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class kBB {
    public static String IlO(Context context) {
        int iIlO = com.bytedance.sdk.component.utils.wPn.IlO(context, 0L);
        if (iIlO == 2) {
            return "2g";
        }
        if (iIlO == 3) {
            return "3g";
        }
        if (iIlO == 4) {
            return "wifi";
        }
        if (iIlO != 5) {
            return iIlO != 6 ? "mobile" : "5g";
        }
        return "4g";
    }
}
