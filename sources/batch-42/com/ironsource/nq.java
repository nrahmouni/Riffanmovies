package com.ironsource;

import com.unity3d.ironsourceads.rewarded.RewardedAd;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class nq implements b1<RewardedAd> {
    private final o3 a;
    private final Executor b;

    public nq(o3 o3Var, Executor executor) {
        wh.p.g(o3Var, "analytics");
        wh.p.g(executor, "callbackExecutor");
        this.a = o3Var;
        this.b = executor;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public RewardedAd a(vj vjVar, u4 u4Var) {
        wh.p.g(vjVar, "adInstance");
        wh.p.g(u4Var, "auctionDataReporter");
        return new RewardedAd(new qq(vjVar, new a1(new go()), u4Var, this.a, null, null, null, null, oq.a, 240, null));
    }
}
