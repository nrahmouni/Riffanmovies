package com.fyber.inneractive.sdk.flow;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.flow.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class C0037m extends AbstractC0039o {
    public C0036l g;

    public static void a(boolean z, com.fyber.inneractive.sdk.response.e eVar, InneractiveAdRequest inneractiveAdRequest) {
        String str;
        String spotId = inneractiveAdRequest.getSpotId();
        IAConfigManager iAConfigManager = IAConfigManager.O;
        String str2 = (String) iAConfigManager.x.c.get("KEY_MISSMATCH_STATS_SPOTS");
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        if (str2.contains("-" + spotId + "-")) {
            return;
        }
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(com.fyber.inneractive.sdk.network.t.MISSMATCH_SPOTID, inneractiveAdRequest, eVar);
        if (z) {
            str = "There is no " + spotId + " spot ID in current app config";
        } else {
            str = "spot ID " + spotId + " is not active in current app config";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reason", str);
        } catch (Exception unused) {
            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"reason", str});
        }
        wVar.f.put(jSONObject);
        wVar.a(null);
        iAConfigManager.x.c.put("KEY_MISSMATCH_STATS_SPOTS", str2 + " -" + spotId + "-");
    }

    public C0037m(String str) {
        super(str);
    }

    public final void b() {
        IAlog.a("%s onRetry()", new Object[]{IAlog.a(this)});
    }

    public final void c(InneractiveAdRequest inneractiveAdRequest) {
        com.fyber.inneractive.sdk.config.Q q;
        AbstractC0039o abstractC0039o;
        com.fyber.inneractive.sdk.config.U u;
        UnitDisplayType unitDisplayType;
        InterfaceC0038n interfaceC0038n;
        if (!InneractiveAdManager.wasInitialized() && (interfaceC0038n = this.b) != null) {
            ((D) interfaceC0038n).a(inneractiveAdRequest, c(), new InneractiveInfrastructureError(InneractiveErrorCode.SDK_NOT_INITIALIZED, EnumC0033i.NO_APP_CONFIG_AVAILABLE));
        }
        String spotId = inneractiveAdRequest.getSpotId();
        IAConfigManager iAConfigManager = IAConfigManager.O;
        HashMap map = iAConfigManager.a;
        if (map != null && map.containsKey(spotId)) {
            q = (com.fyber.inneractive.sdk.config.Q) iAConfigManager.a.get(spotId);
        } else {
            q = null;
        }
        com.fyber.inneractive.sdk.response.e eVarC = c();
        if (q != null && !q.b) {
            a(false, eVarC, inneractiveAdRequest);
            ((D) this.b).a(inneractiveAdRequest, c(), new InneractiveInfrastructureError(InneractiveErrorCode.SPOT_DISABLED, EnumC0033i.NO_APP_CONFIG_AVAILABLE));
            return;
        }
        if (q != null && q.a.iterator().hasNext()) {
            com.fyber.inneractive.sdk.config.S s = (com.fyber.inneractive.sdk.config.S) q.a.get(0);
            if (s.c != null || ((u = s.f) != null && ((unitDisplayType = u.j) == UnitDisplayType.INTERSTITIAL || unitDisplayType == UnitDisplayType.REWARDED))) {
                com.fyber.inneractive.sdk.config.global.r rVarA = com.fyber.inneractive.sdk.config.global.r.a();
                this.c = rVarA;
                rVarA.a(false, inneractiveAdRequest.getSpotId());
                com.fyber.inneractive.sdk.network.s sVar = new com.fyber.inneractive.sdk.network.s(inneractiveAdRequest, inneractiveAdRequest.b, this.c, this);
                this.d = sVar;
                ((com.fyber.inneractive.sdk.network.m) sVar).b = false;
                IAlog.a("IARemoteAdFetcher: requestAd called", new Object[0]);
                if (TextUtils.isEmpty(inneractiveAdRequest.getSpotId())) {
                    IAlog.b("appID is null or empty. Please provide a valid appID and re-try.", new Object[0]);
                } else if (!com.fyber.inneractive.sdk.util.o.a("android.permission.INTERNET")) {
                    IAlog.b("INTERNET permission is missing. Please add it to the Manifest and re-try, otherwise ads will not be requested and displayed! ", new Object[0]);
                } else {
                    if (!com.fyber.inneractive.sdk.util.o.a("android.permission.ACCESS_NETWORK_STATE")) {
                        IAlog.b("It is recommended to add ACCESS_NETWORK_STATE permission to the Manifest for better targetting", new Object[0]);
                    }
                    if (!com.fyber.inneractive.sdk.util.o.a("android.permission.READ_PHONE_STATE")) {
                        IAlog.f("It is recomended to add the READ_PHONE_STATE permission to the manifest for better targetting", new Object[0]);
                    }
                    iAConfigManager.s.b(sVar.f);
                    return;
                }
                InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.INVALID_INPUT, EnumC0033i.VALIDATE_PARAMS_FAILED, new Exception("appID is null or empty or INTERNET permission is missing"));
                if (!((com.fyber.inneractive.sdk.network.m) sVar).b && (abstractC0039o = ((com.fyber.inneractive.sdk.network.m) sVar).a) != null) {
                    abstractC0039o.a(inneractiveAdRequest, null, inneractiveInfrastructureError);
                    return;
                }
                return;
            }
            ((D) this.b).a(inneractiveAdRequest, c(), new InneractiveInfrastructureError(InneractiveErrorCode.UNSUPPORTED_SPOT, EnumC0033i.NO_APP_CONFIG_AVAILABLE));
            return;
        }
        if (q == null) {
            a(true, eVarC, inneractiveAdRequest);
            IAConfigManager.a();
        }
        IAlog.f("************************************************************************************************************************", new Object[0]);
        IAlog.f("*** Requested spot id '%s' doesn't exist within this application config - application Id: '%s'", new Object[]{inneractiveAdRequest.getSpotId(), iAConfigManager.c});
        IAlog.f("*** Are you sure that you are using the correct application and spot ids, as defined for this application in the Inneractive console?", new Object[0]);
        IAlog.f("************************************************************************************************************************", new Object[0]);
        ((D) this.b).a(inneractiveAdRequest, eVarC, new InneractiveInfrastructureError(InneractiveErrorCode.ERROR_CONFIGURATION_NO_SUCH_SPOT, EnumC0033i.NO_APP_CONFIG_AVAILABLE));
    }

    @Override // com.fyber.inneractive.sdk.flow.AbstractC0039o
    public final String d() {
        return IAlog.a(this);
    }

    public final void a() {
        IAlog.a("%s onTimeout()", new Object[]{IAlog.a(this)});
    }
}
