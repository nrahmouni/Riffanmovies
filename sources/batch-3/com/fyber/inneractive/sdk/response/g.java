package com.fyber.inneractive.sdk.response;

import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g extends e {
    public long N;
    public com.fyber.inneractive.sdk.model.vast.b O;
    public final ArrayList R = new ArrayList();
    public final LinkedHashMap P = new LinkedHashMap();
    public final ArrayList Q = new ArrayList();
    public final LinkedHashMap S = new LinkedHashMap();

    @Override // com.fyber.inneractive.sdk.response.e
    public final InneractiveErrorCode b() {
        return com.fyber.inneractive.sdk.flow.vast.j.a(null, this, null);
    }

    @Override // com.fyber.inneractive.sdk.response.e
    public final InneractiveErrorCode a(InneractiveAdRequest inneractiveAdRequest, r rVar) {
        return com.fyber.inneractive.sdk.flow.vast.j.a(inneractiveAdRequest, this, rVar);
    }
}
