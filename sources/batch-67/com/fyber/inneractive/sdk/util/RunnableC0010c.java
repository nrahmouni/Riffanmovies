package com.fyber.inneractive.sdk.util;

import com.fyber.inneractive.sdk.web.C0037e;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class RunnableC0010c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object[] f229a;
    public final /* synthetic */ C0037e b;

    public RunnableC0010c(C0037e c0037e) {
        this.b = c0037e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.getClass();
        C0037e c0037e = this.b;
        boolean z = c0037e.f;
        if (z) {
            return;
        }
        RunnableC0011d runnableC0011d = new RunnableC0011d(c0037e);
        c0037e.d = runnableC0011d;
        if (z) {
            return;
        }
        try {
            c0037e.f263a.execute(runnableC0011d);
        } catch (NullPointerException e) {
            IAlog.f("AsyncTaskExecutor : execute(): Unable to execute the null task: %s", new Object[]{e.getMessage()});
        } catch (RejectedExecutionException e2) {
            IAlog.f("AsyncTaskExecutor : execute(): Unable to execute the task: %s", new Object[]{e2.getMessage()});
        }
    }
}
