package com.fyber.inneractive.sdk.config;

import java.util.Iterator;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class RunnableC0019q implements Runnable {
    public final /* synthetic */ C0020s a;

    public RunnableC0019q(C0020s c0020s) {
        this.a = c0020s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0020s c0020s = this.a;
        Iterator it = c0020s.c.iterator();
        while (it.hasNext()) {
            ((r) it.next()).onGlobalConfigChanged(c0020s, c0020s.b);
        }
    }
}
