package com.bytedance.sdk.component.lEW;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DmF implements ThreadFactory {
    public static final String THREAD_GROUP_NAME_PRE = "csj_g_";
    public static final String THREAD_NAME_PRE = "csj_";
    public static volatile boolean sCrashHappened;
    public int EO;
    public final ThreadGroup IlO;
    public final String MY;
    private final AtomicInteger tV;

    public DmF(String str) {
        this(5, str);
    }

    public DmF(int i, String str) {
        this.tV = new AtomicInteger(1);
        this.EO = i;
        this.IlO = new ThreadGroup(THREAD_GROUP_NAME_PRE.concat(String.valueOf(str)));
        this.MY = THREAD_NAME_PRE.concat(String.valueOf(str));
    }

    public Thread IlO(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (sCrashHappened) {
            return null;
        }
        Thread threadIlO = IlO(this.IlO, runnable, this.MY + this.tV.getAndIncrement());
        if (threadIlO.isDaemon()) {
            threadIlO.setDaemon(false);
        }
        int i = this.EO;
        if (i > 10 || i <= 0) {
            this.EO = 5;
        }
        threadIlO.setPriority(this.EO);
        return threadIlO;
    }
}
