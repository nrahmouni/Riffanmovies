package com.vungle.ads.internal.executor;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import wh.p;

/* JADX INFO: compiled from: NamedThreadFactory.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class NamedThreadFactory implements ThreadFactory {
    private final AtomicInteger atomicInteger;
    private final String name;
    private final ThreadFactory threadFactory;

    public NamedThreadFactory(String str) {
        p.g(str, "name");
        this.name = str;
        this.threadFactory = java.util.concurrent.Executors.defaultThreadFactory();
        this.atomicInteger = new AtomicInteger(0);
    }

    public final String getName() {
        return this.name;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        p.g(runnable, "r");
        Thread threadNewThread = this.threadFactory.newThread(runnable);
        threadNewThread.setName(this.name + "-th-" + this.atomicInteger.incrementAndGet());
        p.f(threadNewThread, "t");
        return threadNewThread;
    }
}
