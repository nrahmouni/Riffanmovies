package com.unity3d.services.core.extensions;

import wh.p;

/* JADX INFO: compiled from: TaskExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AbortRetryException extends Exception {
    private final String reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbortRetryException(String str) {
        super(str);
        p.g(str, "reason");
        this.reason = str;
    }
}
