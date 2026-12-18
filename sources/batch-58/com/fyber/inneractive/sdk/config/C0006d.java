package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v0;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0006d implements v0 {
    public final /* synthetic */ C0007e a;

    public C0006d(C0007e c0007e) {
        this.a = c0007e;
    }

    public final void a() {
        IAlog.a("onVisibleTimeReached: %s", new Object[]{Long.valueOf(System.currentTimeMillis())});
        this.a.b = true;
    }
}
