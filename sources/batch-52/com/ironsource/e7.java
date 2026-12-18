package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e7 implements im {
    private final BannerAdRequest a;
    private final BannerAdLoaderListener b;
    private final c3 c;
    private final n3 d;

    public e7(BannerAdRequest bannerAdRequest, BannerAdLoaderListener bannerAdLoaderListener, c3 c3Var, n3 n3Var) {
        wh.p.g(bannerAdRequest, "adRequest");
        wh.p.g(bannerAdLoaderListener, "publisherListener");
        wh.p.g(c3Var, "adapterConfigProvider");
        wh.p.g(n3Var, "analyticsFactory");
        this.a = bannerAdRequest;
        this.b = bannerAdLoaderListener;
        this.c = c3Var;
        this.d = n3Var;
    }

    public /* synthetic */ e7(BannerAdRequest bannerAdRequest, BannerAdLoaderListener bannerAdLoaderListener, c3 c3Var, n3 n3Var, int i, wh.i iVar) {
        this(bannerAdRequest, bannerAdLoaderListener, c3Var, (i & 8) != 0 ? new m3(IronSource.AD_UNIT.BANNER) : n3Var);
    }

    public fm a() throws Exception {
        IronSourceError ironSourceErrorA;
        String instanceId = this.a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        wh.p.f(sDKVersion, "getSDKVersion()");
        o3 o3VarA = this.d.a(new i3(sDKVersion, instanceId, ad_unit, false, false, false, 56, null));
        try {
            gm gmVarB = new hm(this.a.getAdm(), this.a.getProviderName$mediationsdk_release(), this.c, on.e.a().c().get()).b();
            new c7(gmVarB, this.a.getSize()).a();
            ao aoVar = new ao();
            j5 j5Var = new j5(this.a.getAdm(), this.a.getProviderName$mediationsdk_release());
            BannerAdRequest bannerAdRequest = this.a;
            AdSize size = bannerAdRequest.getSize();
            wh.p.d(gmVarB);
            lg lgVar = lg.a;
            return new b7(bannerAdRequest, size, j5Var, gmVarB, aoVar, o3VarA, new d7(lgVar, this.b), new d6(o3VarA, lgVar.c()), null, null, 768, null);
        } catch (Exception e) {
            n9.d().a(e);
            if (e instanceof sr) {
                ironSourceErrorA = ((sr) e).a();
            } else {
                tb tbVar = tb.a;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                ironSourceErrorA = tbVar.a(message);
            }
            return new sb(ironSourceErrorA, new d7(lg.a, this.b), o3VarA);
        }
    }
}
