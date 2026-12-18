package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class fa {
    public static String a;
    public static wa b;
    public static final SignalsConfig c;
    public static int d;
    public static final ih.h e;

    static {
        LinkedHashMap linkedHashMap = K2.a;
        c = (SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null);
        e = kotlin.b.b(ea.a);
    }

    public static boolean a(Context context) {
        boolean zL;
        short s;
        wh.p.g(context, "context");
        if (!E3.G()) {
            return false;
        }
        if (!((Boolean) e.getValue()).booleanValue()) {
            ma.a(new ia((short) 2230));
            return false;
        }
        wh.p.g(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            wh.p.f(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            zL = jh.b0.L(c.getPurchases().getVersionList(), string);
            if (!zL) {
                ma.a(new ka(string));
            }
        } catch (Exception unused) {
            zL = false;
        }
        if (!zL) {
            return false;
        }
        int i = d;
        if (i != 1 && i != 2) {
            return true;
        }
        if (i != 1) {
            s = i != 2 ? (short) 0 : (short) 2232;
        } else {
            s = 2231;
        }
        ma.a(new ia(s));
        return false;
    }
}
