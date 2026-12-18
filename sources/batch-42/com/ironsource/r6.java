package com.ironsource;

import com.ironsource.mediationsdk.ISBannerSize;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r6 extends p1 {
    private final ISBannerSize b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(e1 e1Var, ISBannerSize iSBannerSize) {
        super(e1Var);
        wh.p.g(e1Var, "adProperties");
        this.b = iSBannerSize;
    }

    @Override // com.ironsource.p1
    public void a(com.ironsource.mediationsdk.i iVar) {
        wh.p.g(iVar, "auctionRequestParams");
        super.a(iVar);
        iVar.a(this.b);
    }
}
