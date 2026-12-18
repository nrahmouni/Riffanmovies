package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.bidder.adm.AdmParametersOuterClass;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.network.k0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class B {
    public final /* synthetic */ com.fyber.inneractive.sdk.bidder.adm.y a;
    public final /* synthetic */ com.fyber.inneractive.sdk.config.global.r b;
    public final /* synthetic */ String c;
    public final /* synthetic */ F d;

    public final void a() {
        com.fyber.inneractive.sdk.config.global.q qVar;
        com.fyber.inneractive.sdk.config.global.b bVar;
        com.fyber.inneractive.sdk.config.global.k kVar;
        com.fyber.inneractive.sdk.config.global.l lVar;
        com.fyber.inneractive.sdk.config.global.q qVar2;
        F f = this.d;
        f.getClass();
        IAlog.a("%s : InneractiveAdSpotImpl markup data available", new Object[]{IAlog.a(f)});
        AdmParametersOuterClass.AdmParameters admParameters = this.a.a;
        if (admParameters != null) {
            com.fyber.inneractive.sdk.config.global.r rVar = this.b;
            List<AdmParametersOuterClass.AdmParameters.Experiment> abExperimentsList = admParameters.getAbExperimentsList();
            rVar.getClass();
            com.fyber.inneractive.sdk.config.global.a aVar = IAConfigManager.O.z;
            aVar.getClass();
            for (com.fyber.inneractive.sdk.config.global.features.h hVar : rVar.b.values()) {
                if (hVar != null && (lVar = aVar.a) != null && (qVar2 = (com.fyber.inneractive.sdk.config.global.q) lVar.a.get(hVar.b)) != null) {
                    ((com.fyber.inneractive.sdk.config.global.p) hVar).a = ((com.fyber.inneractive.sdk.config.global.p) qVar2).a;
                }
            }
            if (abExperimentsList == null || abExperimentsList.size() <= 0) {
                return;
            }
            com.fyber.inneractive.sdk.config.global.a aVar2 = IAConfigManager.O.z;
            aVar2.b = rVar;
            for (com.fyber.inneractive.sdk.config.global.features.h hVar2 : rVar.b.values()) {
                for (AdmParametersOuterClass.AdmParameters.Experiment experiment : abExperimentsList) {
                    String identifier = experiment.getIdentifier();
                    String variant = experiment.getVariant();
                    com.fyber.inneractive.sdk.config.global.l lVar2 = aVar2.a;
                    if (lVar2 != null && (qVar = (com.fyber.inneractive.sdk.config.global.q) lVar2.a.get(hVar2.b)) != null && (bVar = (com.fyber.inneractive.sdk.config.global.b) qVar.c.get(identifier)) != null) {
                        Iterator it = bVar.c.iterator();
                        do {
                            if (!it.hasNext()) {
                                kVar = null;
                                break;
                            }
                            kVar = (com.fyber.inneractive.sdk.config.global.k) it.next();
                        } while (!kVar.b.equals(variant));
                        hVar2.c.put(bVar.a, bVar);
                        if (kVar != null) {
                            hVar2.d.put(bVar.a, kVar);
                        }
                    }
                }
            }
        }
    }

    public B(F f, com.fyber.inneractive.sdk.bidder.adm.y yVar, com.fyber.inneractive.sdk.config.global.r rVar, String str) {
        this.d = f;
        this.a = yVar;
        this.b = rVar;
        this.c = str;
    }

    public final void a(Exception exc, InneractiveErrorCode inneractiveErrorCode, com.fyber.inneractive.sdk.response.e... eVarArr) {
        com.fyber.inneractive.sdk.network.t tVar;
        F f = this.d;
        f.getClass();
        IAlog.a("%s : InneractiveAdSpotImpl data error", new Object[]{IAlog.a(f)});
        com.fyber.inneractive.sdk.response.e eVar = eVarArr.length > 0 ? eVarArr[0] : null;
        InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(inneractiveErrorCode, EnumC0033i.ADM_FETCH_FAILED);
        D d = this.d.d;
        if (d != null) {
            d.a(null, eVar, inneractiveInfrastructureError);
        }
        C0040p c0040p = this.d.l;
        if (c0040p != null) {
            IAlog.e("%sgot handleFailedLoading! with: %s", new Object[]{c0040p.d(), inneractiveInfrastructureError});
            InterfaceC0038n interfaceC0038n = c0040p.b;
            if (interfaceC0038n != null) {
                ((D) interfaceC0038n).a(null, eVar, inneractiveInfrastructureError);
            }
            c0040p.a(null, eVar);
        }
        F f2 = this.d;
        String str = this.c;
        com.fyber.inneractive.sdk.config.global.r rVar = this.b;
        f2.getClass();
        if (!inneractiveErrorCode.equals(InneractiveErrorCode.CONNECTION_ERROR) && !inneractiveErrorCode.equals(InneractiveErrorCode.NO_FILL)) {
            tVar = com.fyber.inneractive.sdk.network.t.FATAL_ADM_PARSING_ERROR;
        } else {
            tVar = com.fyber.inneractive.sdk.network.t.FATAL_ADM_MARKUP_FETCHING_ERROR;
        }
        if (eVar != null) {
            eVar.D = false;
        }
        String name = exc.getClass().getName();
        if (exc instanceof k0) {
            name = "NetworkStackException";
        }
        JSONArray jSONArrayB = rVar.b();
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
        wVar.b = tVar;
        wVar.a = null;
        wVar.d = jSONArrayB;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("exception", name);
        } catch (Exception unused) {
            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"exception", name});
        }
        String localizedMessage = exc.getLocalizedMessage();
        Exception localizedMessage2 = exc;
        if (localizedMessage != null) {
            localizedMessage2 = exc.getLocalizedMessage();
        }
        try {
            jSONObject.put("message", localizedMessage2);
        } catch (Exception unused2) {
            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"message", localizedMessage2});
        }
        try {
            jSONObject.put("admPayload", str);
        } catch (Exception unused3) {
            IAlog.f("Got exception adding param to json object: %s, %s", new Object[]{"admPayload", str});
        }
        wVar.f.put(jSONObject);
        wVar.a(null);
    }
}
