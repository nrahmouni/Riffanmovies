package com.fyber.inneractive.sdk.network;

import okhttp3.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class o0 extends l {
    public final Response g;

    public o0(l lVar, Response response) {
        this.g = response;
        ((l) this).d = lVar.d;
        ((l) this).c = lVar.c;
        ((l) this).e = lVar.e;
        ((l) this).a = lVar.a;
    }

    public final void a() {
        super.a();
        Response response = this.g;
        if (response != null) {
            response.close();
        }
    }
}
