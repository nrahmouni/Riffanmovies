package com.inmobi.media;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p5 implements ThreadFactory {
    public final boolean a;
    public final String b;

    public p5(String str, boolean z) {
        wh.p.g(str, "name");
        this.a = z;
        this.b = g0.a("TIM-", str);
    }

    public final boolean a() {
        return this.a;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        wh.p.g(runnable, "r");
        try {
            Thread thread = new Thread(runnable, this.b);
            thread.setDaemon(this.a);
            return thread;
        } catch (InternalError e) {
            e.toString();
            return null;
        }
    }

    public /* synthetic */ p5(String str, boolean z, int i, wh.i iVar) {
        this(str, (i & 2) != 0 ? false : z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p5(String str) {
        this(str, false);
        wh.p.g(str, "name");
    }
}
