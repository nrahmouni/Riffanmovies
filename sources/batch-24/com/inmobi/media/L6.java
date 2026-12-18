package com.inmobi.media;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class L6 {
    public static void a(A6 a6, long j, int i) {
        wh.p.g(a6, "dao");
        if (M6.d.getAndSet(true)) {
            return;
        }
        z6.r0 r0Var = new z6.r0(a6, j, i);
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        wh.p.g(r0Var, "runnable");
        Xc.a.schedule(r0Var, 10000L, TimeUnit.MILLISECONDS);
    }

    public static final void b(A6 a6, long j, int i) {
        wh.p.g(a6, "$dao");
        a6.getClass();
        for (z6 z6Var : R1.a(a6, "id NOT IN (SELECT id FROM ( SELECT id FROM logs_v2 WHERE saveTimestamp > " + j + " ORDER BY saveTimestamp DESC LIMIT " + i + ") AS foo);", null, null, null, null, null, 62)) {
            if (z6Var != null) {
                N6.a(z6Var.a);
                a6.a(z6Var);
            }
        }
        M6.d.set(false);
    }

    public static Object a(vh.a aVar) {
        Semaphore semaphore;
        wh.p.g(aVar, "run");
        try {
            Result.a aVar2 = Result.Companion;
            try {
                try {
                    semaphore = M6.c;
                    semaphore.acquire();
                    aVar.invoke();
                } catch (Throwable th) {
                    M6.c.release();
                    throw th;
                }
            } catch (Exception e) {
                w5 w5Var = w5.a;
                d2 d2Var = new d2(e);
                wh.p.g(d2Var, "event");
                w5.d.a(d2Var);
                semaphore = M6.c;
            }
            semaphore.release();
            return Result.constructor-impl(ih.s.a);
        } catch (Throwable th2) {
            Result.a aVar3 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th2));
        }
    }
}
