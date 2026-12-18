package com.ironsource;

import android.os.Handler;
import com.ironsource.environment.thread.IronSourceThreadManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class bj {
    private final Handler a;

    public static final class a extends lr {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        public void a() {
            this.a.run();
        }
    }

    public bj() {
        this(null, 1, null);
    }

    public bj(Handler handler) {
        wh.p.g(handler, "handler");
        this.a = handler;
    }

    public /* synthetic */ bj(Handler handler, int i, wh.i iVar) {
        this((i & 1) != 0 ? new Handler(IronSourceThreadManager.INSTANCE.getSharedManagersThread().getLooper()) : handler);
    }

    public static /* synthetic */ void a(bj bjVar, lr lrVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        bjVar.a(lrVar, j);
    }

    private final void c(Runnable runnable) {
        lr aVar = runnable instanceof lr ? (lr) runnable : new a(runnable);
        if (Thread.currentThread().getId() == this.a.getLooper().getThread().getId()) {
            aVar.run();
        } else {
            a(this, aVar, 0L, 2, null);
        }
    }

    public final Handler a() {
        return this.a;
    }

    public final void a(lr lrVar) {
        wh.p.g(lrVar, "task");
        this.a.removeCallbacks(lrVar);
    }

    public final void a(lr lrVar, long j) {
        wh.p.g(lrVar, "task");
        this.a.postDelayed(lrVar, j);
    }

    public final void a(Runnable runnable) {
        wh.p.g(runnable, "callback");
        c(runnable);
    }

    public final void b(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        c(runnable);
    }
}
