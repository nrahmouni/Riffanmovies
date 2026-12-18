package com.unity3d.services.core.request.metrics;

import android.text.TextUtils;
import com.safedk.android.analytics.events.MaxEvent;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.InitializationStatusReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import jh.r;
import jh.s;
import wh.p;

/* JADX INFO: compiled from: MetricSenderWithBatch.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class MetricSenderWithBatch extends MetricSenderBase {
    private SDKMetricsSender _original;
    private final LinkedBlockingQueue<Metric> _queue;

    public synchronized void sendMetrics(List<Metric> list) {
        p.g(list, "metrics");
        this._queue.addAll(list);
        if (!TextUtils.isEmpty(this._original.getMetricEndPoint()) && this._queue.size() > 0) {
            ArrayList arrayList = new ArrayList();
            this._queue.drainTo(arrayList);
            this._original.sendMetrics(arrayList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricSenderWithBatch(SDKMetricsSender sDKMetricsSender, InitializationStatusReader initializationStatusReader) {
        super(initializationStatusReader);
        p.g(sDKMetricsSender, "_original");
        p.g(initializationStatusReader, "initializationStatusReader");
        this._original = sDKMetricsSender;
        this._queue = new LinkedBlockingQueue<>();
    }

    public String getMetricEndPoint() {
        return this._original.getMetricEndPoint();
    }

    public void sendEvent(String str, String str2, Map<String, String> map) {
        p.g(str, MaxEvent.a);
        p.g(map, "tags");
        if (!(str.length() == 0)) {
            sendMetrics(r.b(new Metric(str, str2, map)));
            return;
        }
        DeviceLog.debug("Metric event not sent due to being empty: " + str);
    }

    public void sendMetric(Metric metric) {
        p.g(metric, "metric");
        sendMetrics(r.b(metric));
    }

    public final void updateOriginal(SDKMetricsSender sDKMetricsSender) {
        p.g(sDKMetricsSender, "metrics");
        this._original = sDKMetricsSender;
    }

    public final void sendQueueIfNeeded() {
        sendMetrics(s.h());
    }
}
