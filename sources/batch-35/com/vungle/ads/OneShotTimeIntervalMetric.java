package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.p;

/* JADX INFO: compiled from: Metrics.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class OneShotTimeIntervalMetric extends TimeIntervalMetric {
    private boolean alreadyLogged;

    public final void markLogged() {
        this.alreadyLogged = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneShotTimeIntervalMetric(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        p.g(sDKMetricType, "metricType");
    }

    public final boolean isLogged() {
        return this.alreadyLogged;
    }

    public final boolean alreadyMetered$vungle_ads_release() {
        if (getValueFirst() != null && getValueSecond() != null) {
            return true;
        }
        return false;
    }

    public void markEnd() {
        if (getValueSecond() == null) {
            super.markEnd();
        }
    }

    public void markStart() {
        if (getValueFirst() == null) {
            super.markStart();
        }
    }
}
