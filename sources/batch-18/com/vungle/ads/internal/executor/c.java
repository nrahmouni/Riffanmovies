package com.vungle.ads.internal.executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ VungleThreadPoolExecutor a;

    public /* synthetic */ c(VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        this.a = vungleThreadPoolExecutor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VungleThreadPoolExecutor.a(this.a);
    }
}
