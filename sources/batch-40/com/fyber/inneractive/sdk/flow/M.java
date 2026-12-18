package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.v0;
import com.fyber.inneractive.sdk.util.w0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class M implements v0 {
    public final /* synthetic */ N a;

    public M(N n) {
        this.a = n;
    }

    public final void a() {
        Runnable runnable = this.a.n;
        if (runnable != null) {
            com.fyber.inneractive.sdk.util.r.b.post(runnable);
        }
        N n = this.a;
        w0 w0Var = n.o;
        if (w0Var != null) {
            w0Var.e = null;
            n.o = null;
        }
    }
}
