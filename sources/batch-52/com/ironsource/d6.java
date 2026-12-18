package com.ironsource;

import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d6 implements c6 {
    private final o3 a;
    private final Executor b;

    public d6(o3 o3Var, Executor executor) {
        wh.p.g(o3Var, "analytics");
        wh.p.g(executor, "callbackExecutor");
        this.a = o3Var;
        this.b = executor;
    }

    @Override // com.ironsource.c6
    public BannerAdView a(vj vjVar, zg zgVar, u4 u4Var) {
        wh.p.g(vjVar, "adInstance");
        wh.p.g(zgVar, "adContainer");
        wh.p.g(u4Var, "auctionDataReporter");
        return new BannerAdView(new o6(vjVar, zgVar, u4Var, this.a, null, null, null, null, 240, null));
    }
}
