package com.bytedance.sdk.component.lEW.EO;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class tV implements ThreadFactory {
    public static volatile boolean EO;
    public final ThreadGroup IlO;
    public final String MY;
    private final AtomicInteger tV = new AtomicInteger(1);

    public Thread IlO(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    public static String IlO(String str) {
        return "pag_".concat(String.valueOf(str));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (EO) {
            return null;
        }
        Thread threadIlO = IlO(this.IlO, runnable, this.MY + "_" + this.tV.getAndIncrement());
        if (threadIlO.isDaemon()) {
            threadIlO.setDaemon(false);
        }
        return threadIlO;
    }

    public tV(String str) {
        this.IlO = new ThreadGroup("pag_g_".concat(String.valueOf(str)));
        this.MY = IlO(str);
    }
}
