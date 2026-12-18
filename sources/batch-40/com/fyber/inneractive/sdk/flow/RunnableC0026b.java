package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.flow.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class RunnableC0026b implements Runnable {
    public final /* synthetic */ C0028d a;

    public RunnableC0026b(C0028d c0028d) {
        this.a = c0028d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAlog.a("%s : ContentLoadTimeoutHandler Executing timeout task", new Object[]{IAlog.a(this.a)});
        this.a.b.a();
    }
}
