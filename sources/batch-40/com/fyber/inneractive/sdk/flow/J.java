package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.u0;
import com.fyber.inneractive.sdk.util.w0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class J implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ N b;

    public J(N n, long j) {
        this.b = n;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.G()) {
            N n = this.b;
            n.n = new I(this);
            long jA = n.a(this.a);
            N n2 = this.b;
            n2.getClass();
            w0 w0Var = new w0(TimeUnit.MILLISECONDS, jA);
            n2.o = w0Var;
            w0Var.e = new M(n2);
            u0 u0Var = new u0(w0Var);
            w0Var.c = u0Var;
            w0Var.d = false;
            u0Var.sendEmptyMessage(1932593528);
            N n3 = this.b;
            n3.getClass();
            IAlog.a("%sad contains custom close. Will show transparent x in %d", new Object[]{IAlog.a(n3), Long.valueOf(jA)});
            this.b.l = null;
        } else {
            N n4 = this.b;
            n4.getClass();
            IAlog.a("%sad does not contain custom close. Showing close button", new Object[]{IAlog.a(n4)});
            this.b.d(false);
        }
        Runnable runnable = this.b.l;
        if (runnable != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable);
            this.b.l = null;
        }
    }
}
