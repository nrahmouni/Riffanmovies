package com.ironsource.environment.thread;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ CountDownLatch b;

    public /* synthetic */ b(Runnable runnable, CountDownLatch countDownLatch) {
        this.a = runnable;
        this.b = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IronSourceThreadManager.b(this.a, this.b);
    }
}
