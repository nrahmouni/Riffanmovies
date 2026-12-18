package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ErrorKt {
    public static final Error toError(Throwable th) {
        p.g(th, "<this>");
        return Error.Companion.create(th);
    }
}
