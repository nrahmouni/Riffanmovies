package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.p;

/* JADX INFO: compiled from: Metrics.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TimeIntervalMetric extends DualValueMetric {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeIntervalMetric(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        p.g(sDKMetricType, "metricType");
    }

    private final long calculateIntervalDuration() {
        long jLongValue;
        long currentTime = getCurrentTime();
        Long valueSecond = getValueSecond();
        if (valueSecond != null) {
            jLongValue = valueSecond.longValue();
        } else {
            jLongValue = currentTime;
        }
        Long valueFirst = getValueFirst();
        if (valueFirst != null) {
            currentTime = valueFirst.longValue();
        }
        return (jLongValue - currentTime) / ((long) 1000000);
    }

    private final long getCurrentTime() {
        return System.nanoTime();
    }

    public long getValue() {
        return calculateIntervalDuration();
    }

    public void markEnd() {
        setValueSecond(Long.valueOf(getCurrentTime()));
    }

    public void markStart() {
        setValueFirst(Long.valueOf(getCurrentTime()));
    }
}
