package com.mbridge.msdk.thrid.okhttp.internal.connection;

import java.io.IOException;

/* JADX INFO: compiled from: RouteException.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e extends RuntimeException {
    private IOException a;
    private IOException b;

    public IOException a() {
        return this.a;
    }

    public void a(IOException iOException) {
        com.mbridge.msdk.thrid.okhttp.internal.c.a(this.a, iOException);
        this.b = iOException;
    }

    public IOException b() {
        return this.b;
    }

    public e(IOException iOException) {
        super(iOException);
        this.a = iOException;
        this.b = iOException;
    }
}
