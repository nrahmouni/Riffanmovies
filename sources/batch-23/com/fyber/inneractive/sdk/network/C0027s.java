package com.fyber.inneractive.sdk.network;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.network.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class C0027s extends m {
    public final InneractiveAdRequest e;
    public final Q f;

    @Override // com.fyber.inneractive.sdk.network.m
    public final void a() {
        this.b = true;
        this.a = null;
        this.f.a = true;
    }

    @Override // com.fyber.inneractive.sdk.network.m
    public final String b() {
        return this.f.p();
    }

    public C0027s(InneractiveAdRequest inneractiveAdRequest, String str, com.fyber.inneractive.sdk.config.global.r rVar, com.fyber.inneractive.sdk.flow.o oVar) {
        super(rVar, str, oVar);
        this.e = inneractiveAdRequest;
        Q q = new Q(new C0026q(this), inneractiveAdRequest, rVar);
        this.f = q;
        q.d = new r(this);
    }
}
