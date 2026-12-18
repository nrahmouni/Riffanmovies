package com.ironsource;

import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class dj implements b1<InterstitialAd> {
    private final o3 a;
    private final Executor b;

    public dj(o3 o3Var, Executor executor) {
        wh.p.g(o3Var, "analytics");
        wh.p.g(executor, "callbackExecutor");
        this.a = o3Var;
        this.b = executor;
    }

    @Override // com.ironsource.b1
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public InterstitialAd a(vj vjVar, u4 u4Var) {
        wh.p.g(vjVar, "adInstance");
        wh.p.g(u4Var, "auctionDataReporter");
        return new InterstitialAd(new fj(vjVar, new a1(new go()), u4Var, this.a, null, null, null, null, ej.a, 240, null));
    }
}
