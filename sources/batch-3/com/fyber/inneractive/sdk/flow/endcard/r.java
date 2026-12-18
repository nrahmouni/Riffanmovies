package com.fyber.inneractive.sdk.flow.endcard;

import com.fyber.inneractive.sdk.flow.V;
import com.fyber.inneractive.sdk.network.F;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r extends c {
    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(JSONArray jSONArray) {
        this.b = jSONArray;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(F f) {
        boolean zContainsKey;
        String str = this.g.f;
        int i = com.fyber.inneractive.sdk.util.u.a[com.fyber.inneractive.sdk.util.w.Mraid.ordinal()];
        if (i == 1) {
            zContainsKey = com.fyber.inneractive.sdk.factories.d.a.a.containsKey(com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_HTML);
        } else if (i != 2) {
            zContainsKey = false;
        } else {
            zContainsKey = com.fyber.inneractive.sdk.factories.d.a.a.containsKey(com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_VAST);
        }
        if (!zContainsKey) {
            IAlog.f("%s MRAID required", new Object[]{this.a});
            return;
        }
        m();
        t tVar = (t) f();
        tVar.e = str;
        tVar.e();
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final l c() {
        return new t(this);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final boolean j() {
        JSONArray jSONArray = this.b;
        return jSONArray != null && jSONArray.length() > 0;
    }

    public r(V v, com.fyber.inneractive.sdk.model.vast.c cVar, int i) {
        super(v, cVar, i);
    }
}
