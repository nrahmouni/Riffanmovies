package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface tv {
    void a() throws sr;

    default void a(boolean z, vh.a<? extends IronSourceError> aVar) {
        wh.p.g(aVar, "lazyError");
        if (!z) {
            throw new sr((IronSourceError) aVar.invoke());
        }
    }
}
