package com.safedk.android.analytics.events;

import android.os.Bundle;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.p;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.k;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class RedirectEvent extends StatsEvent implements Serializable {
    public static final int a = 120000;
    public static final String b = "redirect";
    public static final String c = "redirect_url";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f98d = "redirect_type";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f99e = "foreground_activity";
    public static final String f = "max_events";
    public static final String g = "touch_ts";
    public static final String h = "external";
    public static final String i = "internal";
    public static final String j = "customtab";
    public static final String k = "suspected_store_kit";
    private static final String l = "RedirectEvent";
    private static final long serialVersionUID = 4907228751695554606L;
    private String m;
    private String n;
    private String o;
    private String p;
    private MaxEvents q;
    private long r;

    public RedirectEvent(String sdk, String redirectUrl, String redirectType, String foregroundActivity, long timestamp, long touchTs) {
        super(sdk, StatsCollector.EventType.m);
        this.q = null;
        Logger.d(l, "RedirectEvent ctor started, sdk=" + sdk + ", redirectUrl=" + redirectUrl + ", redirectType=" + redirectType + ", foregroundActivity=" + foregroundActivity + " ,timestamp=" + timestamp + ", touchTs=" + touchTs);
        Logger.d(l, "RedirectEvent ctor SdksMapping.getSdkNameByPackage()=" + SdksMapping.getSdkNameByPackage(sdk));
        Logger.d(l, "RedirectEvent ctor SdksMapping.getSdkPackageByClass()=" + SdksMapping.getSdkPackageByClass(sdk));
        String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(sdk);
        if (sdkUUIDByPackage != null && SdksMapping.getAllSdkVersionsMap() != null && SdksMapping.getAllSdkVersionsMap().get(sdkUUIDByPackage) != null) {
            this.m = (String) SdksMapping.getAllSdkVersionsMap().get(sdkUUIDByPackage);
            Logger.d(l, "RedirectEvent ctor sdkVersion=" + this.m);
        } else {
            Logger.d(l, "RedirectEvent ctor cannot find version for sdk " + sdk + " , SdkVersionsMap=" + SdksMapping.getAllSdkVersionsMap());
        }
        this.n = redirectUrl;
        this.o = redirectType;
        this.p = foregroundActivity;
        this.r = k.b(touchTs);
        this.I = false;
    }

    public void a(MaxEvents maxEvents) {
        synchronized (p.a()) {
            this.q = (MaxEvents) maxEvents.clone();
            Logger.d(l, "setMaxEvents , added " + this.q.size() + " items. content : " + this.q);
        }
    }

    public StatsCollector.EventType b() {
        return StatsCollector.EventType.m;
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(StatsCollector.EventType.m + "_");
        sb.append(this.n == null ? "_" : this.n + "_");
        sb.append(this.G);
        Logger.d(l, "Getting key from object : " + sb.toString());
        return sb.toString();
    }

    public static String a(Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        sb.append(StatsCollector.EventType.m + "_");
        if (bundle.getString(c) == null) {
            sb.append("_");
        } else {
            sb.append(bundle.getString(c) + "_");
        }
        sb.append(bundle.getLong("timestamp"));
        Logger.d(l, "Getting key from bundle : " + sb.toString());
        return sb.toString();
    }

    public void a(StatsEvent statsEvent) {
        if (((RedirectEvent) statsEvent).I) {
            this.I = true;
        }
        if (((RedirectEvent) statsEvent).d() != null && d() == null) {
            a(((RedirectEvent) statsEvent).d());
        }
    }

    public Bundle e() {
        Bundle bundleE = super.e();
        bundleE.putString("sdk_version", this.m);
        bundleE.putString(c, this.n);
        bundleE.putString(f98d, this.o);
        bundleE.putString(f99e, this.p);
        bundleE.putLong(g, this.r);
        if (this.q != null && this.q.size() > 0) {
            synchronized (p.a()) {
                bundleE.putParcelableArrayList(f, this.q.a());
            }
        }
        Logger.d(l, "Redirect Event toBundle : " + bundleE.toString());
        return bundleE;
    }

    public boolean a_() {
        return System.currentTimeMillis() - this.G > 120000 || this.n != null || this.I;
    }

    public String d() {
        return this.n;
    }

    public void a(String str) {
        this.n = str;
    }
}
