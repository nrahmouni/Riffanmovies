package com.unity3d.ads.core.data.model.exception;

import wh.p;

/* JADX INFO: compiled from: TransactionException.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class TransactionException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionException(String str) {
        super(str);
        p.g(str, "message");
    }
}
