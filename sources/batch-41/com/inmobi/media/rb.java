package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class rb extends l9 {
    public final AtomicBoolean A;
    public final int y;
    public final int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(String str, Kc kc, String str2, int i, int i2) {
        super("POST", str, kc, t4.a(t4.a, false, 1, null), (f5) null, "application/x-www-form-urlencoded", 64);
        wh.p.g("POST", "requestType");
        wh.p.g(str, "url");
        wh.p.g("application/x-www-form-urlencoded", "requestContentType");
        this.y = i;
        this.z = i2;
        this.m = str2;
        this.A = new AtomicBoolean(false);
    }
}
