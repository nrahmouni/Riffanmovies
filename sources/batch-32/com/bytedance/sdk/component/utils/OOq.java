package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class OOq {
    private static volatile String IlO;

    public static String IlO() {
        if (!TextUtils.isEmpty(IlO)) {
            return IlO;
        }
        String str = Build.MODEL;
        IlO = str;
        return str;
    }
}
