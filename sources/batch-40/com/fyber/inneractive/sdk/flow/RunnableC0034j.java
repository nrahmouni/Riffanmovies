package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.flow.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class RunnableC0034j implements Runnable {
    public final /* synthetic */ AbstractC0035k a;

    public RunnableC0034j(AbstractC0035k abstractC0035k) {
        this.a = abstractC0035k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0035k abstractC0035k = this.a;
        abstractC0035k.getClass();
        IAlog.a("%s : IAAdContentLoaderImpl : retry load ad task started execution", new Object[]{IAlog.a(abstractC0035k)});
        this.a.b();
    }
}
