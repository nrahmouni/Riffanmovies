package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.rewarded.RewardedAdLoaderListener;
import com.unity3d.ironsourceads.rewarded.RewardedAdRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class vq implements im {
    private final RewardedAdRequest a;
    private final RewardedAdLoaderListener b;
    private final c3 c;
    private final n3 d;

    public vq(RewardedAdRequest rewardedAdRequest, RewardedAdLoaderListener rewardedAdLoaderListener, c3 c3Var, n3 n3Var) {
        wh.p.g(rewardedAdRequest, "adRequest");
        wh.p.g(rewardedAdLoaderListener, "publisherListener");
        wh.p.g(c3Var, "adapterConfigProvider");
        wh.p.g(n3Var, "analyticsFactory");
        this.a = rewardedAdRequest;
        this.b = rewardedAdLoaderListener;
        this.c = c3Var;
        this.d = n3Var;
    }

    public /* synthetic */ vq(RewardedAdRequest rewardedAdRequest, RewardedAdLoaderListener rewardedAdLoaderListener, c3 c3Var, n3 n3Var, int i, wh.i iVar) {
        this(rewardedAdRequest, rewardedAdLoaderListener, c3Var, (i & 8) != 0 ? new m3(IronSource.AD_UNIT.REWARDED_VIDEO) : n3Var);
    }

    @Override // com.ironsource.im
    public fm a() throws Exception {
        IronSourceError ironSourceErrorD;
        String instanceId = this.a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        wh.p.f(sDKVersion, "getSDKVersion()");
        o3 o3VarA = this.d.a(new i3(sDKVersion, instanceId, ad_unit, false, false, false, 56, null));
        try {
            gm gmVarA = new hm(this.a.getAdm(), this.a.getProviderName$mediationsdk_release(), this.c, on.e.a().c().get()).a();
            new tq(gmVarA).a();
            ao aoVar = new ao();
            j5 j5Var = new j5(this.a.getAdm(), this.a.getProviderName$mediationsdk_release());
            RewardedAdRequest rewardedAdRequest = this.a;
            wh.p.d(gmVarA);
            lg lgVar = lg.a;
            return new sq(rewardedAdRequest, gmVarA, new uq(lgVar, this.b), j5Var, aoVar, o3VarA, new nq(o3VarA, lgVar.c()), null, null, 384, null);
        } catch (Exception e) {
            n9.d().a(e);
            if (e instanceof sr) {
                ironSourceErrorD = ((sr) e).a();
            } else {
                tb tbVar = tb.a;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                ironSourceErrorD = tbVar.d(message);
            }
            return new vb(this.a, new uq(lg.a, this.b), o3VarA, ironSourceErrorD);
        }
    }
}
