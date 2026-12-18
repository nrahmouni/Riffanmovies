package com.fyber.inneractive.sdk.flow;

import android.content.Context;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class V {
    public final Context a;
    public final S b;
    public final InneractiveAdRequest c;
    public final com.fyber.inneractive.sdk.response.g d;
    public final com.fyber.inneractive.sdk.model.vast.b e;
    public final JSONArray f;
    public final com.fyber.inneractive.sdk.config.global.features.w g;
    public final com.fyber.inneractive.sdk.config.global.features.i h;

    public V(Context context, S s) {
        JSONArray jSONArrayB;
        com.fyber.inneractive.sdk.config.global.features.i iVar;
        com.fyber.inneractive.sdk.config.global.r rVar = s.c;
        InneractiveAdRequest inneractiveAdRequest = s.a;
        com.fyber.inneractive.sdk.response.g gVar = (com.fyber.inneractive.sdk.response.g) s.b;
        com.fyber.inneractive.sdk.model.vast.b bVar = gVar.O;
        com.fyber.inneractive.sdk.config.global.features.w wVar = null;
        if (rVar != null) {
            wVar = (com.fyber.inneractive.sdk.config.global.features.w) rVar.a(com.fyber.inneractive.sdk.config.global.features.w.class);
            iVar = (com.fyber.inneractive.sdk.config.global.features.i) rVar.a(com.fyber.inneractive.sdk.config.global.features.i.class);
            jSONArrayB = rVar.b();
        } else {
            jSONArrayB = null;
            iVar = null;
        }
        this.a = context;
        this.b = s;
        this.c = inneractiveAdRequest;
        this.d = gVar;
        this.e = bVar;
        this.g = wVar;
        this.h = iVar;
        this.f = jSONArrayB;
    }
}
