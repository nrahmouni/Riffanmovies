package com.inmobi.media;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class v2 {
    public static final W9 a;

    static {
        int i = W9.a;
        p5 p5Var = new p5("ClickManagerExecutor", true);
        wh.p.g(p5Var, "threadFactory");
        W9 w9 = new W9(TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), p5Var);
        wh.p.e(w9, "null cannot be cast to non-null type com.inmobi.commons.sdk.PriorityExecutor");
        a = w9;
    }

    public static void a(Runnable runnable, V9 v9) {
        try {
            W9 w9 = a;
            w9.getClass();
            wh.p.d(v9);
            w9.execute(new A2(runnable, v9));
        } catch (RejectedExecutionException unused) {
        }
    }
}
