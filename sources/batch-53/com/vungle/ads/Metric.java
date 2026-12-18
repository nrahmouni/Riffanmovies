package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.p;

/* JADX INFO: compiled from: Metrics.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class Metric {
    private String meta;
    private Sdk.SDKMetric.SDKMetricType metricType;

    public abstract long getValue();

    public Metric(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        p.g(sDKMetricType, "metricType");
        this.metricType = sDKMetricType;
    }

    public final String getMeta() {
        return this.meta;
    }

    public final Sdk.SDKMetric.SDKMetricType getMetricType() {
        return this.metricType;
    }

    public final void setMeta(String str) {
        this.meta = str;
    }

    public final void setMetricType(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        p.g(sDKMetricType, "<set-?>");
        this.metricType = sDKMetricType;
    }
}
