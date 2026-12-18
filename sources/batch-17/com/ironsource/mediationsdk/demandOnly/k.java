package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.cr;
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
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class k implements i.c {
    private final qa a;
    private final ConcurrentHashMap<String, l> b;
    private final qg<ISDemandOnlyRewardedVideoListener> c;

    public k(List<NetworkSettings> list, cr crVar, com.ironsource.mediationsdk.c cVar, qg<ISDemandOnlyRewardedVideoListener> qgVar, String str, String str2, qa qaVar) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean zD = crVar.d();
        com.ironsource.mediationsdk.f fVar = new com.ironsource.mediationsdk.f(crVar.k(), sessionId);
        this.b = new ConcurrentHashMap<>();
        this.a = qaVar;
        this.c = qgVar;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter abstractAdapterA = cVar.a(networkSettings, networkSettings.getRewardedVideoSettings(), true);
                if (abstractAdapterA != null) {
                    l lVar = new l(str, str2, networkSettings, (ISDemandOnlyRewardedVideoListener) this.c.a(networkSettings.getSubProviderId()), crVar.i(), abstractAdapterA, new com.ironsource.mediationsdk.e(fVar));
                    lVar.a(zD);
                    this.b.put(networkSettings.getSubProviderId(), lVar);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    public ConcurrentHashMap<String, l> a() {
        return this.b;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.c
    public void a(h.d dVar) {
        String strC = dVar.c();
        try {
            l lVar = this.b.get(strC);
            if (lVar == null) {
                this.a.a(j.b.p, strC);
                IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Rewarded Video");
                IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
                ((ISDemandOnlyRewardedVideoListener) this.c.a(strC)).onRewardedVideoAdLoadFailed(strC, ironSourceErrorBuildNonExistentInstanceError);
                return;
            }
            if (dVar.d()) {
                lVar.b(new o.a(IronSourceAES.decode(jb.b().c(), dVar.b())));
            } else {
                lVar.d();
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideo exception " + e.getMessage());
            IronLog.API.error(ironSourceErrorBuildLoadFailedError.getErrorMessage());
            ((ISDemandOnlyRewardedVideoListener) this.c.a(strC)).onRewardedVideoAdLoadFailed(strC, ironSourceErrorBuildLoadFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.c
    public boolean a(String str) {
        l lVar = this.b.get(str);
        if (lVar != null) {
            return lVar.a();
        }
        this.a.a(j.b.o, str);
        return false;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.i.c
    public void b(String str) {
        try {
            l lVar = this.b.get(str);
            if (lVar != null) {
                lVar.e();
                return;
            }
            this.a.a(j.b.q, str);
            IronSourceError ironSourceErrorBuildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Rewarded Video");
            IronLog.API.error(ironSourceErrorBuildNonExistentInstanceError.getErrorMessage());
            ((ISDemandOnlyRewardedVideoListener) this.c.a(str)).onRewardedVideoAdShowFailed(str, ironSourceErrorBuildNonExistentInstanceError);
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceError ironSourceErrorBuildShowFailedError = ErrorBuilder.buildShowFailedError("Rewarded Video", "showRewardedVideo exception " + e.getMessage());
            IronLog.API.error(ironSourceErrorBuildShowFailedError.getErrorMessage());
            ((ISDemandOnlyRewardedVideoListener) this.c.a(str)).onRewardedVideoAdShowFailed(str, ironSourceErrorBuildShowFailedError);
        }
    }
}
