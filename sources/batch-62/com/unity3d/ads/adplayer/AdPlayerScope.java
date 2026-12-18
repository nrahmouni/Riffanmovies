package com.unity3d.ads.adplayer;

import hi.i0;
import hi.j0;
import kotlin.coroutines.d;
import kotlinx.coroutines.CoroutineDispatcher;
import wh.p;

/* JADX INFO: compiled from: AdPlayerScope.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class AdPlayerScope implements i0 {
    private final /* synthetic */ i0 $$delegate_0;
    private final CoroutineDispatcher defaultDispatcher;

    public d getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public AdPlayerScope(CoroutineDispatcher coroutineDispatcher) {
        p.g(coroutineDispatcher, "defaultDispatcher");
        this.defaultDispatcher = coroutineDispatcher;
        this.$$delegate_0 = j0.a(coroutineDispatcher);
    }
}
