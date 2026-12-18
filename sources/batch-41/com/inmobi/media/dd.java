package com.inmobi.media;

import com.google.protobuf.ByteString;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class dd {
    public static final int d;
    public static final int e;
    public static final cd f;
    public static final LinkedBlockingQueue g;
    public static ThreadPoolExecutor h;
    public final CountDownLatch a;
    public final l9 b;
    public final WeakReference c;

    public final void a() {
        ThreadPoolExecutor threadPoolExecutor = h;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(new z6.x4(this));
        }
    }

    public dd(bd bdVar, int i, CountDownLatch countDownLatch) {
        wh.p.g(bdVar, "vastMediaFile");
        l9 l9Var = new l9(bdVar.a, null);
        this.b = l9Var;
        l9Var.t = false;
        l9Var.u = false;
        l9Var.x = false;
        l9Var.p = i;
        l9Var.s = true;
        this.c = new WeakReference(bdVar);
        this.a = countDownLatch;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(d, e, 30L, TimeUnit.SECONDS, g, f);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        h = threadPoolExecutor;
    }

    public static final void a(dd ddVar) {
        wh.p.g(ddVar, "this$0");
        try {
            m9 m9VarB = ddVar.b.b();
            if (m9VarB.b()) {
                CountDownLatch countDownLatch = ddVar.a;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            } else {
                ddVar.a(m9VarB);
            }
        } catch (Exception unused) {
            wh.p.f("dd", "TAG");
            wh.p.g(c4.e, "errorCode");
            ddVar.getClass();
            CountDownLatch countDownLatch2 = ddVar.a;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        d = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        e = (iAvailableProcessors * 2) + 1;
        f = new cd();
        g = new LinkedBlockingQueue(ByteString.CONCATENATE_BY_COPY_SIZE);
    }

    public final void a(m9 m9Var) {
        CountDownLatch countDownLatch;
        try {
            try {
                bd bdVar = (bd) this.c.get();
                if (bdVar != null) {
                    bdVar.c = (((double) m9Var.d) * 1.0d) / ((double) 1048576);
                }
                countDownLatch = this.a;
                if (countDownLatch == null) {
                    return;
                }
            } catch (Exception e2) {
                w5 w5Var = w5.a;
                d2 d2Var = new d2(e2);
                wh.p.g(d2Var, "event");
                w5.d.a(d2Var);
                countDownLatch = this.a;
                if (countDownLatch == null) {
                    return;
                }
            }
            countDownLatch.countDown();
        } catch (Throwable th) {
            CountDownLatch countDownLatch2 = this.a;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
            throw th;
        }
    }
}
