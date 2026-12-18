package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.I;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class i extends AbstractC0007e {
    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0008f
    public final void a() {
        int iA = a("w");
        int iA2 = a("h");
        this.c.a((String) this.b.get("url"), iA <= 0 ? -1 : iA, iA2 <= 0 ? -1 : iA2, InneractiveMediationDefs.SHOW_HOUSE_AD_YES.equals(this.b.get("shouldUseCustomClose")), InneractiveMediationDefs.SHOW_HOUSE_AD_YES.equals(this.b.get("lockOrientation")));
    }

    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0007e
    public final String c() {
        return (String) this.b.get("url");
    }

    public i(LinkedHashMap linkedHashMap, I i, g0 g0Var) {
        super(linkedHashMap, i, g0Var);
    }
}
