package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p extends t {
    public final String i;
    public String j;
    public boolean k;

    @Override // com.fyber.inneractive.sdk.flow.endcard.t
    public final boolean f() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.t
    public final q c() {
        b bVar = this.b;
        return new q(bVar.c.e, (o) bVar);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.t
    public final void e() {
        if (TextUtils.isEmpty(this.j)) {
            throw new com.fyber.inneractive.sdk.flow.vast.h("No icon", "FMP End-Card icon not loaded");
        }
        super.e();
    }

    public p(o oVar) {
        String str;
        super(oVar);
        com.fyber.inneractive.sdk.model.vast.o oVar2 = oVar.c.e.f;
        if (oVar2 != null) {
            str = oVar2.a;
        } else {
            str = null;
        }
        this.i = str;
    }
}
