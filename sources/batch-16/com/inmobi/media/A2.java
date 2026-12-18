package com.inmobi.media;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class A2 extends FutureTask implements Comparable {
    public volatile V9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A2(Runnable runnable, V9 v9) {
        super(runnable, null);
        wh.p.g(v9, "priority");
        this.a = v9;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        A2 a2 = (A2) obj;
        wh.p.g(a2, "other");
        return wh.p.i(this.a.a, a2.a.a);
    }
}
