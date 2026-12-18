package com.inmobi.media;

import com.inmobi.commons.core.configs.RootConfig;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class S0 {
    public final Q0 a;
    public final sc b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public final R0 j;

    public S0(Q0 q0) {
        wh.p.g(q0, "adUnit");
        this.a = q0;
        this.b = new sc();
        this.j = new R0(this);
    }

    public final String a() {
        x0 x0VarY;
        LinkedList linkedListF;
        C0023h c0023h;
        String strW;
        Q0 q0 = this.a;
        return (q0 == null || (x0VarY = q0.y()) == null || (linkedListF = x0VarY.f()) == null || (c0023h = (C0023h) jh.b0.X(linkedListF)) == null || (strW = c0023h.w()) == null) ? RootConfig.DEFAULT_URL : strW;
    }
}
