package com.inmobi.media;

import java.util.concurrent.Callable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class W9 extends ThreadPoolExecutor {
    public static final /* synthetic */ int a = 0;

    public W9(TimeUnit timeUnit, PriorityBlockingQueue priorityBlockingQueue, p5 p5Var) {
        super(1, 1, 0L, timeUnit, priorityBlockingQueue, p5Var);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        wh.p.g(callable, "callable");
        return (RunnableFuture) callable;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        wh.p.g(runnable, "runnable");
        return (RunnableFuture) runnable;
    }
}
