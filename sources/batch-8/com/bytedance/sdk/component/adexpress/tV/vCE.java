package com.bytedance.sdk.component.adexpress.tV;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class vCE {
    public static boolean IlO(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }

    public static boolean MY(String str) {
        if (com.bytedance.sdk.component.adexpress.tV.MY() && IlO(str)) {
            return true;
        }
        return false;
    }
}
