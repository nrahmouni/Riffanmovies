package com.facebook.appevents;

/* JADX INFO: compiled from: FlushStatistics.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class w {
    public int a;
    public FlushResult b = FlushResult.SUCCESS;

    public final int a() {
        return this.a;
    }

    public final FlushResult b() {
        return this.b;
    }

    public final void c(int i) {
        this.a = i;
    }

    public final void setResult(FlushResult flushResult) {
        wh.p.g(flushResult, "<set-?>");
        this.b = flushResult;
    }
}
