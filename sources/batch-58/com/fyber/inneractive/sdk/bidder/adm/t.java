package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.flow.B;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class t implements Runnable {
    public final /* synthetic */ B a;
    public final /* synthetic */ com.fyber.inneractive.sdk.config.global.r b;
    public final /* synthetic */ y c;

    public t(y yVar, B b, com.fyber.inneractive.sdk.config.global.r rVar) {
        this.c = yVar;
        this.a = b;
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.a, this.b);
    }
}
