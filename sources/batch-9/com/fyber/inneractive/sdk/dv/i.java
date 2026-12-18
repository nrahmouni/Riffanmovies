package com.fyber.inneractive.sdk.dv;

import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends com.fyber.inneractive.sdk.response.e {
    public String N;

    public final InneractiveErrorCode b() {
        return a(null, null);
    }

    public final InneractiveErrorCode a(InneractiveAdRequest inneractiveAdRequest, r rVar) {
        if (this.N == null) {
            return InneractiveErrorCode.SERVER_INVALID_RESPONSE;
        }
        return null;
    }
}
