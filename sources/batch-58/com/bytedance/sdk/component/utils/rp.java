package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class rp {

    @SuppressLint({"StaticFieldLeak"})
    private static Context IlO;

    public static void IlO(Context context, String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        try {
            IlO = context.createConfigurationContext(MY(context, str, str2));
        } catch (Throwable th) {
            th.getMessage();
        }
        pP.IlO(IlO);
    }

    private static Configuration MY(Context context, String str, String str2) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(new Locale(str, str2));
        return configuration;
    }
}
