package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.p;

/* JADX INFO: compiled from: Metrics.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class SingleValueMetric extends Metric {
    private Long value;

    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public final Long m23getValue() {
        return this.value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleValueMetric(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        p.g(sDKMetricType, "metricType");
    }

    public final void addValue(long j2) {
        Long l = this.value;
        this.value = Long.valueOf((l != null ? l.longValue() : 0L) + j2);
    }

    public long getValue() {
        Long l = this.value;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final void setValue(Long l) {
        this.value = l;
    }

    public final void markTime() {
        this.value = Long.valueOf(System.currentTimeMillis());
    }
}
