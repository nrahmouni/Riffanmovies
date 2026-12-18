package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.I;
import com.fyber.inneractive.sdk.web.k0;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w extends AbstractC0008f {
    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0008f
    public final boolean b() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0008f
    public final void a() {
        boolean zEquals = InneractiveMediationDefs.SHOW_HOUSE_AD_YES.equals(this.b.get("shouldUseCustomClose"));
        if (InneractiveAdManager.isCurrentUserAChild()) {
            zEquals = false;
        }
        I i = this.c;
        i.X = zEquals;
        k0 k0Var = ((com.fyber.inneractive.sdk.web.i) i).g;
        if (k0Var != null) {
            ((com.fyber.inneractive.sdk.web.B) k0Var).b(zEquals);
        }
    }

    public w(LinkedHashMap linkedHashMap, I i, g0 g0Var) {
        super(linkedHashMap, i, g0Var);
    }
}
