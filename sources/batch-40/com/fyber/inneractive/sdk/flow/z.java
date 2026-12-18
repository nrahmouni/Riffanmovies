package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class z implements Runnable {
    public final /* synthetic */ A a;

    public z(A a) {
        this.a = a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A a = this.a;
        a.getClass();
        IAlog.a("%sRe-enabling clicks, grace period has passed", new Object[]{IAlog.a(a)});
        A a2 = this.a;
        a2.f = true;
        a2.g = null;
    }
}
