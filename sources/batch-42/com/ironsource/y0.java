package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y0 implements x0 {
    private final zn a;

    public static final class a {
        public static final a a = new a();
        public static final int b = 1000;

        private a() {
        }
    }

    public y0(zn znVar) {
        wh.p.g(znVar, "networkLoadApi");
        this.a = znVar;
    }

    @Override // com.ironsource.x0
    public String a() {
        return this.a.a();
    }

    @Override // com.ironsource.x0
    public void a(vj vjVar, Map<String, String> map) {
        wh.p.g(vjVar, "adInstance");
        wh.p.g(map, "loadParams");
        try {
            this.a.a(vjVar, new bo(null, false, 3, null));
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.ADAPTER_API.verbose("load ad with identifier: " + vjVar.e() + " failed. error: " + e.getMessage());
            StringBuilder sb = new StringBuilder();
            sb.append("1000: loadAd failed: ");
            sb.append(e.getMessage());
            String string = sb.toString();
            mo moVarB = vjVar.b();
            if (moVarB instanceof xc) {
                mo moVarB2 = vjVar.b();
                wh.p.e(moVarB2, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.FullScreenAdInstanceListenerWrapper");
                ((xc) moVarB2).onInterstitialLoadFailed(string);
            } else if (moVarB instanceof oo) {
                mo moVarB3 = vjVar.b();
                wh.p.e(moVarB3, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.OnBannerListenerWrapper");
                ((oo) moVarB3).onBannerLoadFail(string);
            }
        }
    }
}
