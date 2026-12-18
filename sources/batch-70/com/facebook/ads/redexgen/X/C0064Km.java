package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Km, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0064Km {
    public final int A00;
    public final long A01;

    public C0064Km(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public static C0064Km A00(lN lNVar, 4J r4) throws IOException {
        lNVar.AG9(r4.A0l(), 0, 8);
        r4.A0f(0);
        int iA0C = r4.A0C();
        long size = r4.A0O();
        return new C0064Km(iA0C, size);
    }
}
