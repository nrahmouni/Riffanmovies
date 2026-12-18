package io.bidmachine.util;

import wh.p;

/* JADX INFO: compiled from: Error.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class Error {
    private final String message;

    public Error(String str) {
        p.g(str, "message");
        this.message = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Error(Throwable th) {
        p.g(th, "throwable");
        String message = th.getMessage();
        this(message == null ? "Empty throwable" : message);
    }

    public final String getMessage() {
        return this.message;
    }

    public String toString() {
        return this.message;
    }
}
