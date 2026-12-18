package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class bs {
    private final qr a;
    private final xr b;

    public bs(qr qrVar) {
        wh.p.g(qrVar, "error");
        this.a = qrVar;
        this.b = null;
    }

    public bs(xr xrVar) {
        wh.p.g(xrVar, "sdkInitResponse");
        this.b = xrVar;
        this.a = null;
    }

    public final qr a() {
        return this.a;
    }

    public final xr b() {
        return this.b;
    }

    public final boolean c() {
        xr xrVar;
        if (this.a == null && (xrVar = this.b) != null) {
            return xrVar.c().p();
        }
        return false;
    }
}
