package com.unity3d.ads.core.domain;

import com.unity3d.services.core.log.DeviceLog;
import hi.g0;
import kotlin.coroutines.d;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 extends kotlin.coroutines.a implements g0 {
    public void handleException(d dVar, Throwable th) {
        DeviceLog.debug("CleanUpExpiredOpportunity: " + th.getMessage());
    }

    public CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1(g0.b bVar) {
        super(bVar);
    }
}
