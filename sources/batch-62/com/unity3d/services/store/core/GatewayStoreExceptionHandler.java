package com.unity3d.services.store.core;

import com.unity3d.services.store.StoreEvent;
import wh.p;

/* JADX INFO: compiled from: GatewayStoreExceptionHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class GatewayStoreExceptionHandler implements StoreExceptionHandler {
    public void handleStoreException(StoreEvent storeEvent, int i2, Exception exc) throws Exception {
        p.g(storeEvent, "storeEvent");
        p.g(exc, "exception");
        throw exc;
    }
}
