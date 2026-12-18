package com.unity3d.services.core.request.metrics;

import com.unity3d.services.core.log.DeviceLog;
import hi.g0;
import java.util.List;
import kotlin.coroutines.a;
import kotlin.coroutines.d;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MetricSender$sendMetrics$$inlined$CoroutineExceptionHandler$1 extends a implements g0 {
    public final /* synthetic */ List $metrics$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricSender$sendMetrics$$inlined$CoroutineExceptionHandler$1(g0.b bVar, List list) {
        super(bVar);
        this.$metrics$inlined = list;
    }

    public void handleException(d dVar, Throwable th) {
        DeviceLog.debug("Metric " + this.$metrics$inlined + " failed to send with error: " + th);
    }
}
