package com.ironsource.environment.thread;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ CountDownLatch a;

    public /* synthetic */ a(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IronSourceThreadManager.c(this.a);
    }
}
