package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ub implements fm {
    private final InterstitialAdRequest a;
    private final jj b;
    private final o3 c;
    private final IronSourceError d;

    public ub(InterstitialAdRequest interstitialAdRequest, jj jjVar, o3 o3Var, IronSourceError ironSourceError) {
        wh.p.g(interstitialAdRequest, "adRequest");
        wh.p.g(jjVar, "adLoadTaskListener");
        wh.p.g(o3Var, "analytics");
        wh.p.g(ironSourceError, "error");
        this.a = interstitialAdRequest;
        this.b = jjVar;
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
