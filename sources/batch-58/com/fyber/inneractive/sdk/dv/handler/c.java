package com.fyber.inneractive.sdk.dv.handler;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c implements Runnable {
    public final /* synthetic */ AdFormat a;
    public final /* synthetic */ e b;

    public c(e eVar, AdFormat adFormat) {
        this.b = eVar;
        this.a = adFormat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            QueryInfo.generate(o.a, this.a, e.a(this.b), new b(this));
        } catch (Throwable th) {
            IAlog.a("Error in resolveDVTokens", th, new Object[0]);
        }
    }
}
