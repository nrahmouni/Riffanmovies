package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.jb;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.n9;
import com.ironsource.qa;
import com.ironsource.qg;
import com.ironsource.qj;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class f implements i.b {
    private final qa a;
    private final ConcurrentHashMap<String, g> b;
    private final qg<ISDemandOnlyInterstitialListener> c;

    public f(List<NetworkSettings> list, qj qjVar, com.ironsource.mediationsdk.c cVar, qg<ISDemandOnlyInterstitialListener> qgVar, String str, String str2, qa qaVar) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean zJ = qjVar.j();
        com.ironsource.mediationsdk.f fVar = new com.ironsource.mediationsdk.f(qjVar.g(), sessionId);
        this.b = new ConcurrentHashMap<>();
        this.a = qaVar;
        this.c = qgVar;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter abstractAdapterA = cVar.a(networkSettings, networkSettings.getInterstitialSettings(), true);
                if (abstractAdapterA != null) {
                    g gVar = new g(str, str2, networkSettings, (ISDemandOnlyInterstitialListener) this.c.a(networkSettings.getSubProviderId()), qjVar.e(), abstractAdapterA, new com.ironsource.mediationsdk.e(fVar));
                    gVar.a(zJ);
                    this.b.put(networkSettings.getSubProviderId(), gVar);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    public ConcurrentHashMap<String, g> a() {
        return this.b;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.b
    public void a(h.d dVar) {
        String strC = dVar.c();
        String strB = dVar.b();
        try {
            g gVar = this.b.get(strC);
            if (gVar == null) {
                this.a.a(e.b.q, strC);
                IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
                IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
                ((ISDemandOnlyInterstitialListener) this.c.a(strC)).onInterstitialAdLoadFailed(strC, ironSourceErrorBuildNonExistentInstanceError);
                return;
            }
            if (TextUtils.isEmpty(strB)) {
                gVar.c();
            } else {
                gVar.a(new o.a(IronSourceAES.decode(jb.b().c(), strB)));
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitial exception " + e.getMessage());
            IronLog.API.error(ironSourceErrorBuildLoadFailedError.getErrorMessage());
            ((ISDemandOnlyInterstitialListener) this.c.a(strC)).onInterstitialAdLoadFailed(strC, ironSourceErrorBuildLoadFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.b
    public void a(String str) {
        try {
            g gVar = this.b.get(str);
            if (gVar != null) {
                gVar.b();
                return;
            }
            this.a.a(e.b.r, str);
            IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
            IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
            ((ISDemandOnlyInterstitialListener) this.c.a(str)).onInterstitialAdShowFailed(str, ironSourceErrorBuildNonExistentInstanceError);
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceError ironSourceErrorBuildShowFailedError = ErrorBuilder.buildShowFailedError("Interstitial", "showInterstitial exception " + e.getMessage());
            IronLog.API.error(ironSourceErrorBuildShowFailedError.getErrorMessage());
            ((ISDemandOnlyInterstitialListener) this.c.a(str)).onInterstitialAdShowFailed(str, ironSourceErrorBuildShowFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.b
    public boolean b(String str) {
        g gVar = this.b.get(str);
        if (gVar != null) {
            return gVar.a();
        }
        this.a.a(e.b.p, str);
        return false;
    }
}
