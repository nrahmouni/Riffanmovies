package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.rewarded.RewardedAdRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class vb implements fm {
    private final RewardedAdRequest a;
    private final uq b;
    private final o3 c;
    private final IronSourceError d;

    public vb(RewardedAdRequest rewardedAdRequest, uq uqVar, o3 o3Var, IronSourceError ironSourceError) {
        wh.p.g(rewardedAdRequest, "adRequest");
        wh.p.g(uqVar, "adLoadTaskListener");
        wh.p.g(o3Var, "analytics");
        wh.p.g(ironSourceError, "error");
        this.a = rewardedAdRequest;
        this.b = uqVar;
        this.c = o3Var;
        this.d = ironSourceError;
    }

    public final IronSourceError a() {
        return this.d;
    }

    @Override // com.ironsource.fm
    public void start() {
        qb qbVar = new qb(this.c, this.a.getAdId$mediationsdk_release(), this.a.getProviderName$mediationsdk_release());
        qbVar.a();
        qbVar.a(this.d);
        this.b.onAdLoadFailed(this.d);
    }
}
