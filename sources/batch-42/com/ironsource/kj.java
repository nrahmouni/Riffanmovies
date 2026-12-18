package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class kj implements im {
    private final InterstitialAdRequest a;
    private final InterstitialAdLoaderListener b;
    private final c3 c;
    private final n3 d;

    public kj(InterstitialAdRequest interstitialAdRequest, InterstitialAdLoaderListener interstitialAdLoaderListener, c3 c3Var, n3 n3Var) {
        wh.p.g(interstitialAdRequest, "adRequest");
        wh.p.g(interstitialAdLoaderListener, "publisherListener");
        wh.p.g(c3Var, "adapterConfigProvider");
        wh.p.g(n3Var, "analyticsFactory");
        this.a = interstitialAdRequest;
        this.b = interstitialAdLoaderListener;
        this.c = c3Var;
        this.d = n3Var;
    }

    public /* synthetic */ kj(InterstitialAdRequest interstitialAdRequest, InterstitialAdLoaderListener interstitialAdLoaderListener, c3 c3Var, n3 n3Var, int i, wh.i iVar) {
        this(interstitialAdRequest, interstitialAdLoaderListener, c3Var, (i & 8) != 0 ? new m3(IronSource.AD_UNIT.INTERSTITIAL) : n3Var);
    }

    @Override // com.ironsource.im
    public fm a() throws Exception {
        IronSourceError ironSourceErrorB;
        String instanceId = this.a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        wh.p.f(sDKVersion, "getSDKVersion()");
        o3 o3VarA = this.d.a(new i3(sDKVersion, instanceId, ad_unit, false, false, false, 56, null));
        try {
            gm gmVarA = new hm(this.a.getAdm(), this.a.getProviderName$mediationsdk_release(), this.c, on.e.a().c().get()).a();
            new ij(gmVarA).a();
            ao aoVar = new ao();
            j5 j5Var = new j5(this.a.getAdm(), this.a.getProviderName$mediationsdk_release());
            InterstitialAdRequest interstitialAdRequest = this.a;
            wh.p.d(gmVarA);
            lg lgVar = lg.a;
            return new hj(interstitialAdRequest, gmVarA, new jj(lgVar, this.b), j5Var, aoVar, o3VarA, new dj(o3VarA, lgVar.c()), null, null, 384, null);
        } catch (Exception e) {
            n9.d().a(e);
            if (e instanceof sr) {
                ironSourceErrorB = ((sr) e).a();
            } else {
                tb tbVar = tb.a;
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                ironSourceErrorB = tbVar.b(message);
            }
            return new ub(this.a, new jj(lg.a, this.b), o3VarA, ironSourceErrorB);
        }
    }
}
