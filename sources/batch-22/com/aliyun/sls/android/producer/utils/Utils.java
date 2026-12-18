package com.aliyun.sls.android.producer.utils;

import android.content.Context;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@a
public final class Utils {
    private static Context context;

    private Utils() {
    }

    public static Context getContext() {
        if (context == null) {
            context = ContextUtils.getApplication();
        }
        return context;
    }

    public static void setContext(Context context2) {
        context = context2 != null ? context2.getApplicationContext() : null;
    }
}
