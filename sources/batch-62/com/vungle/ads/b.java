package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.LogEntry;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ Sdk.SDKMetric.SDKMetricType a;
    public final /* synthetic */ long b;
    public final /* synthetic */ LogEntry c;
    public final /* synthetic */ String d;

    public /* synthetic */ b(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j, LogEntry logEntry, String str) {
        this.a = sDKMetricType;
        this.b = j;
        this.c = logEntry;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnalyticsClient.c(this.a, this.b, this.c, this.d);
    }
}
