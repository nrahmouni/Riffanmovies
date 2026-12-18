package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.LogEntry;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ Sdk.SDKError.Reason a;
    public final /* synthetic */ String b;
    public final /* synthetic */ LogEntry c;

    public /* synthetic */ a(Sdk.SDKError.Reason reason, String str, LogEntry logEntry) {
        this.a = reason;
        this.b = str;
        this.c = logEntry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnalyticsClient.b(this.a, this.b, this.c);
    }
}
