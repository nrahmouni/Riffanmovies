package com.unity3d.services.core.request.metrics;

import com.unity3d.services.core.properties.InitializationStatusReader;
import com.unity3d.services.core.properties.SdkProperties;
import ih.i;
import jh.k0;
import kotlin.collections.a;
import wh.p;

/* JADX INFO: compiled from: MetricSenderBase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class MetricSenderBase implements SDKMetricsSender {
    private final InitializationStatusReader _initStatusReader;

    public MetricSenderBase(InitializationStatusReader initializationStatusReader) {
        p.g(initializationStatusReader, "_initStatusReader");
        this._initStatusReader = initializationStatusReader;
    }

    public void sendMetricWithInitState(Metric metric) {
        p.g(metric, "metric");
        sendMetric(Metric.copy$default(metric, null, null, a.o(metric.getTags(), k0.f(i.a("state", this._initStatusReader.getInitializationStateString(SdkProperties.getCurrentInitializationState())))), 3, null));
    }

    public void sendEvent(String str) {
        SDKMetricsSender.DefaultImpls.sendEvent(this, str);
    }
}
