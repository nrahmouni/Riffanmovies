package com.facebook.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: LockOnGetVariable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class z<T> {
    public T a;
    public CountDownLatch b;

    public z(final Callable<T> callable) {
        wh.p.g(callable, "callable");
        this.b = new CountDownLatch(1);
        o1.t.t().execute(new FutureTask(new Callable() { // from class: com.facebook.internal.y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return z.b(this.a, callable);
            }
        }));
    }

    public static final Void b(z zVar, Callable callable) {
        wh.p.g(zVar, "this$0");
        wh.p.g(callable, "$callable");
        try {
            zVar.a = (T) callable.call();
        } finally {
            CountDownLatch countDownLatch = zVar.b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }
}
