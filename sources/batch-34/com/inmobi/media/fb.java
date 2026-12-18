package com.inmobi.media;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class fb {
    public final bb a;
    public long b;
    public int c;
    public int d;
    public final AtomicInteger e;
    public final AtomicBoolean f;

    public fb(bb bbVar) {
        wh.p.g(bbVar, "renderViewMetaData");
        this.a = bbVar;
        this.e = new AtomicInteger(bbVar.j.a);
        this.f = new AtomicBoolean(false);
    }

    public final Map a() {
        Map mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("plType", String.valueOf(this.a.a.m())), ih.i.a("plId", String.valueOf(this.a.a.l())), ih.i.a("adType", String.valueOf(this.a.a.b())), ih.i.a("markupType", this.a.b), ih.i.a("networkType", E3.q()), ih.i.a("retryCount", String.valueOf(this.a.d)), ih.i.a("creativeType", this.a.e), ih.i.a("adPosition", String.valueOf(this.a.h)), ih.i.a("isRewarded", String.valueOf(this.a.g))});
        if (this.a.c.length() > 0) {
            mapM.put("metadataBlob", this.a.c);
        }
        return mapM;
    }

    public final void b() {
        this.b = SystemClock.elapsedRealtime();
        Map mapA = a();
        long j = this.a.i.a.c;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        mapA.put("creativeId", this.a.f);
        ic icVar = ic.a;
        ic.b("WebViewLoadCalled", mapA, mc.a);
    }
}
