package com.vungle.ads;

import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ VungleThreadPoolExecutor a;

    public /* synthetic */ d(VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        this.a = vungleThreadPoolExecutor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnalyticsClient.d(this.a);
    }
}
