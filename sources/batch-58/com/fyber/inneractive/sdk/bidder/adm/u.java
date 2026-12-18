package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.flow.B;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class u implements Runnable {
    public final /* synthetic */ B a;
    public final /* synthetic */ Exception b;

    public u(B b, Exception exc) {
        this.a = b;
        this.b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B b = this.a;
        if (b != null) {
            b.a(this.b, InneractiveErrorCode.INVALID_INPUT, new com.fyber.inneractive.sdk.response.e[0]);
        }
    }
}
