package com.bytedance.sdk.component.Cc.tV.IlO;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class IlO implements ThreadFactory {
    private final ThreadGroup IlO;
    private final AtomicInteger MY = new AtomicInteger(1);

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.IlO, runnable, "tt_img_" + this.MY.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }

    public IlO(String str) {
        this.IlO = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }
}
