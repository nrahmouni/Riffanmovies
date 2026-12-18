package io.bidmachine;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class v4 implements NetworkRegistry.c {
    public final /* synthetic */ CountDownLatch a;

    public /* synthetic */ v4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final void onExecuted() {
        this.a.countDown();
    }
}
