package io.bidmachine.util.network;

import wh.p;

/* JADX INFO: compiled from: NetworkError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class NetworkError {
    private final Throwable throwable;

    public NetworkError(Throwable th) {
        p.g(th, "throwable");
        this.throwable = th;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public String toString() {
        return this.throwable.toString();
    }
}
