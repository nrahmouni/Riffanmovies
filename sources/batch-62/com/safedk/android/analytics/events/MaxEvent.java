package com.safedk.android.analytics.events;

import android.os.Bundle;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MaxEvent implements Serializable, Comparable<MaxEvent> {
    public static final String a = "event";
    public static final String b = "ts";
    public static final String c = "ad_format";
    public static final String d = "network";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f35e = "creative_id";
    public static final String f = "dsp_name";
    private static final String g = "MaxEvent";
    private String h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Long f36i;
    private String j;
    private String k;
    private String l;
    private String m;

    public String a() {
        return this.m;
    }

    public String b() {
        return this.h;
    }

    public void a(String str) {
        this.h = str;
    }

    public long c() {
        return this.f36i.longValue();
    }

    public String d() {
        return this.j;
    }

    public String e() {
        return this.k;
    }

    public String f() {
        return this.l;
    }

    public MaxEvent(String event, long timestamp, String adFormat, String network, String creativeId, String dspName) {
        this.h = event;
        this.f36i = Long.valueOf(timestamp);
        this.j = adFormat;
        this.k = network;
        this.m = creativeId;
        this.l = dspName;
        Logger.d(g, "New MaxEvent created , event=" + event + ", timestamp=" + timestamp + ", adFormat=" + adFormat + ", network=" + network + ", creativeId=" + creativeId + ", dspName=" + dspName);
    }

    public Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putString(a, this.h);
        bundle.putLong(b, this.f36i.longValue());
        bundle.putString("ad_format", this.j);
        bundle.putString(d, this.k);
        bundle.putString("creative_id", this.m);
        if (this.l != null) {
            bundle.putString("dsp_name", this.l);
        }
        Logger.d(g, "MaxEvent toBundle : " + bundle.toString());
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("event:" + this.h + ",");
        sb.append("ts:" + this.f36i);
        sb.append("(" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(new Date(this.f36i.longValue() * 1000)) + "),");
        sb.append("ad_format:" + this.j + ",");
        sb.append("network:" + this.k + ",");
        sb.append("creative_id:" + this.m);
        if (this.l != null) {
            sb.append(",DSP_NAME:" + this.l);
        }
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MaxEvent maxEvent) {
        return this.f36i.compareTo(maxEvent.f36i);
    }
}
