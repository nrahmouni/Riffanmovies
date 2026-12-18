package com.safedk.android.analytics.brandsafety;

import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class l {
    private static final String i = "ImpressionInfo";
    String a;
    j b;
    String c;
    RedirectData d;
    int e;
    public HashSet<String> f;
    public HashSet<String> g;
    final ImpressionLog h;
    private CreativeInfo j;

    public l(String str) {
        this(str, null);
    }

    public l(String str, j jVar) {
        this.c = null;
        this.e = 0;
        this.f = new HashSet<>();
        this.g = new HashSet<>();
        this.h = new ImpressionLog();
        this.a = str == null ? UUID.randomUUID().toString() : str;
        this.b = jVar;
        this.j = null;
    }

    public l(RedirectData redirectData) {
        this(null, null);
        this.d = redirectData;
    }

    public boolean a() {
        return this.d != null && this.d.a;
    }

    public boolean b() {
        return this.d != null && this.d.b;
    }

    public void a(RedirectData redirectData) {
        this.d = redirectData;
        this.e++;
        if (redirectData.b && this.j != null) {
            this.j.e();
        }
    }

    public void a(CreativeInfo creativeInfo) {
        if (this.j == null && creativeInfo != null) {
            a("cim", new ImpressionLog.a[0]);
        }
        this.j = creativeInfo;
        if (creativeInfo != null) {
            synchronized (this.f) {
                Logger.d(i, "set creative info, removing webview resource urls ci = " + creativeInfo.L() + ", webview_resource_urls resourceUrlList = " + this.f);
            }
            creativeInfo.q().addAll(this.f);
            this.f = new HashSet<>();
            creativeInfo.p().addAll(this.g);
            this.g = new HashSet<>();
            boolean zA = CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.R, false);
            if (creativeInfo.ah() && this.b != null && !zA) {
                Logger.d(i, "set creative info, removing image taken for multi-ad " + this.b.b);
                BrandSafetyUtils.d(this.b.b);
                this.b = null;
            }
        }
    }

    public CreativeInfo c() {
        return this.j;
    }

    public void d() {
        this.b = null;
    }

    public void a(String str, ImpressionLog.a... aVarArr) {
        this.h.a(str, aVarArr);
    }

    public void b(String str, ImpressionLog.a... aVarArr) {
        this.h.b(str, aVarArr);
    }

    public String toString() {
        return "Impression: id=" + this.a + ", image is: " + this.b + ", CI is: " + this.j;
    }
}
