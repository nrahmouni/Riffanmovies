package com.fyber.inneractive.sdk.factories;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f {
    public final HashMap a = new HashMap();

    public final void a(com.fyber.inneractive.sdk.response.a aVar, e eVar) {
        if (this.a.containsKey(aVar)) {
            IAlog.f("Handler already exists for ad type %s! : %s", new Object[]{aVar, this.a.get(aVar)});
        } else {
            this.a.put(aVar, eVar);
        }
    }
}
