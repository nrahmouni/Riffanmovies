package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.webkit.WebResourceResponse;
import android.widget.RelativeLayout;
import java.io.InputStream;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class y2 {
    public static final boolean a(String str) {
        return str != null && str.length() > 0;
    }

    public static final boolean a(JSONArray jSONArray) {
        wh.p.g(jSONArray, "<this>");
        return jSONArray.length() == 0;
    }

    public static final WebResourceResponse a(InputStream inputStream, String str) {
        wh.p.g(inputStream, "<this>");
        wh.p.g(str, "mimeType");
        Map mapF = jh.k0.f(ih.i.a("Access-Control-Allow-Origin", "*"));
        if (E3.G()) {
            return new WebResourceResponse(str, "UTF-8", 200, "OK", mapF, inputStream);
        }
        return new WebResourceResponse(str, "UTF-8", inputStream);
    }

    public static final int b(float f) {
        try {
            return yh.b.b(f);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final int c(float f) {
        try {
            return (int) (f / N3.b());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final int a(int i) {
        try {
            return (int) (i / N3.b());
        } catch (Exception unused) {
            return i;
        }
    }

    public static final float a(float f) {
        return yh.b.b(f * 10.0f) / 10.0f;
    }

    public static final Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        wh.p.g(context, "<this>");
        wh.p.g(intentFilter, "filter");
        if (E3.a.B()) {
            return com.bytedance.sdk.openadsdk.core.settings.a.a(context, broadcastReceiver, intentFilter, 2);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }

    public static final boolean a(Context context) {
        int i;
        wh.p.g(context, "<this>");
        if (!E3.a.D()) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
            wh.p.f(packageInfo, "getPackageInfo(...)");
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null) {
                i = applicationInfo.targetSdkVersion;
            } else {
                i = -1;
            }
        } catch (Exception unused) {
        }
        return i >= 35;
    }

    public static final void a(Od od, RelativeLayout.LayoutParams layoutParams, I9 i9) {
        wh.p.g(od, "<this>");
        wh.p.g(layoutParams, "layoutParams");
        wh.p.g(i9, "orientation");
        od.getClass();
        wh.p.g(i9, "orientation");
        Nd nd = (Nd) od.a.get(i9);
        int i = nd != null ? nd.a : 0;
        wh.p.g(i9, "orientation");
        Nd nd2 = (Nd) od.a.get(i9);
        int i2 = nd2 != null ? nd2.c : 0;
        wh.p.g(i9, "orientation");
        Nd nd3 = (Nd) od.a.get(i9);
        layoutParams.setMargins(i, 0, i2, nd3 != null ? nd3.d : 0);
    }
}
