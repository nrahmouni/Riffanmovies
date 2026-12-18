package com.fyber.inneractive.sdk.config;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class z implements Runnable {
    public final /* synthetic */ A a;

    public z(A a) {
        this.a = a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.K = new com.fyber.inneractive.sdk.measurement.e();
        A a = this.a;
        com.fyber.inneractive.sdk.measurement.e eVar = a.a.K;
        Context context = a.b;
        if (eVar.a) {
            return;
        }
        eVar.a = true;
        com.fyber.inneractive.sdk.util.r.b.post(new com.fyber.inneractive.sdk.measurement.d(eVar, context));
    }
}
