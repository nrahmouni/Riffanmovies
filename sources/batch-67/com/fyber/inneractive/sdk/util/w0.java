package com.fyber.inneractive.sdk.util;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeUnit f241a;
    public final long b;
    public u0 c;
    public boolean d;
    public v0 e;
    public long f;

    public w0(TimeUnit timeUnit, long j) {
        this.d = false;
        this.f = 0L;
        this.b = j;
        this.f241a = timeUnit;
        IAlog.a("Visible time counter init - time %d", new Object[]{Long.valueOf(j)});
    }

    public final void a(long j) {
        long jUptimeMillis = (SystemClock.uptimeMillis() - j) + 50 + this.f;
        this.f = jUptimeMillis;
        if (this.e != null && jUptimeMillis > this.f241a.toMillis(this.b)) {
            this.e.a();
            return;
        }
        u0 u0Var = this.c;
        if (u0Var == null || this.e == null) {
            return;
        }
        u0Var.removeMessages(1932593528);
        this.c.sendEmptyMessageDelayed(1932593528, 50L);
    }

    public w0(TimeUnit timeUnit, long j, long j2) {
        this.d = false;
        this.b = j;
        this.f241a = timeUnit;
        this.f = j2;
        IAlog.a("Visible time counter init - time %d", new Object[]{Long.valueOf(j)});
    }
}
