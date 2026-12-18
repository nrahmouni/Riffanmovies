package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ic implements O9, Fa, J2 {
    public static final ic a;
    public static final String b;
    public static final List c;
    public static final AtomicBoolean d;
    public static volatile TelemetryConfig e;
    public static g4 f;
    public static volatile uc g;
    public static final hc h;
    public static qc i;

    public static final void b(String str, Map map, mc mcVar) {
        wh.p.g(str, "eventType");
        wh.p.g(map, "keyValueMap");
        wh.p.g(mcVar, "telemetryEventType");
        Kb.a(new z6.m5(str, map, mcVar));
    }

    public static final void c() {
        if (d.getAndSet(true)) {
            return;
        }
        ic icVar = a;
        if (R1.a(Db.e()) > 0) {
            icVar.b();
        }
        Kb.f().a(new int[]{2, 1, 150, 152, 151}, h);
        i = new qc(e);
    }

    public final void a(Config config) {
        wh.p.g(config, "config");
        if (config instanceof TelemetryConfig) {
            TelemetryConfig telemetryConfig = (TelemetryConfig) config;
            e = telemetryConfig;
            g = new uc(new lc(telemetryConfig.getEnabled(), telemetryConfig.getAssetConfig().isImageEnabled(), telemetryConfig.getAssetConfig().isGifEnabled(), telemetryConfig.getAssetConfig().isVideoEnabled(), telemetryConfig.isGeneralEventsDisabled(), telemetryConfig.getPriorityEventsList(), telemetryConfig.getSamplingFactor()), jh.b0.B0(c));
            qc qcVar = i;
            if (qcVar != null) {
                wh.p.g(telemetryConfig, "telemetryConfig");
                qcVar.a = telemetryConfig;
            }
        }
    }

    static {
        ic icVar = new ic();
        a = icVar;
        String simpleName = ic.class.getSimpleName();
        wh.p.f(simpleName, "getSimpleName(...)");
        b = simpleName;
        List listM = jh.s.m(new String[]{"AdLoadCalled", "AdLoadDroppedAtSDK", "AdLoadSuccessful", "AdLoadFailed", "ServerFill", "ServerNoFill", "ServerError", "AssetDownloaded", "AdShowCalled", "AdShowSuccessful", "AdShowFailed", "AdGetSignalsCalled", "AdGetSignalsSucceeded", "AdGetSignalsFailed", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "ParseSuccess", "PageStarted", "WebViewLoadFinished", "FireAdReady", "WebViewLoadCalled", "FireAdFailed", "ResourceCacheMiss", "ResourceCacheHit", "ResourceDiskCacheFileMissing", "ResourceDiskCacheFileEvicted", "LowAvailableSpaceForCache", "WebViewRenderProcessGoneEvent", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "browserOpenFailed", "landingsPageStarted", "landingsCompleteSuccess", "landingsCompleteFailed", "ImmersiveNotSupported", "AdNotReady", "IAPFetchFailed", "BillingClientConnectionError", "BillingClientNotCompatible"});
        c = listM;
        d = new AtomicBoolean(false);
        LinkedHashMap linkedHashMap = K2.a;
        Config configA = I2.a("telemetry", Kb.b(), icVar);
        wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig");
        e = (TelemetryConfig) configA;
        TelemetryConfig telemetryConfig = e;
        g = new uc(new lc(telemetryConfig.getEnabled(), telemetryConfig.getAssetConfig().isImageEnabled(), telemetryConfig.getAssetConfig().isGifEnabled(), telemetryConfig.getAssetConfig().isVideoEnabled(), telemetryConfig.isGeneralEventsDisabled(), telemetryConfig.getPriorityEventsList(), telemetryConfig.getSamplingFactor()), jh.b0.B0(listM));
        h = hc.a;
    }

    public final void b() {
        if (d.get()) {
            d4 eventConfig = e.getEventConfig();
            eventConfig.k = e.getTelemetryUrl();
            g4 g4Var = f;
            if (g4Var == null) {
                f = new g4(Db.e(), this, eventConfig, this);
            } else {
                wh.p.g(eventConfig, "eventConfig");
                g4Var.i = eventConfig;
            }
            g4 g4Var2 = f;
            if (g4Var2 != null) {
                d4 d4Var = g4Var2.i;
                if (g4Var2.f.get() || d4Var == null) {
                    return;
                }
                g4Var2.a(d4Var.c, true);
            }
        }
    }

    public static final void c(String str, Map map, mc mcVar) {
        String str2;
        wh.p.g(str, "$eventType");
        wh.p.g(map, "$keyValueMap");
        wh.p.g(mcVar, "$telemetryEventType");
        Objects.toString(map);
        try {
            if (g == null) {
                return;
            }
            ic icVar = a;
            if (a(str, map, mcVar)) {
                return;
            }
            uc ucVar = g;
            if (ucVar == null) {
                wh.p.y("mTelemetryValidator");
                ucVar = null;
            }
            int iA = ucVar.a(mcVar, str);
            if (iA == 0) {
                map.put("samplingRate", Integer.valueOf(yh.b.a((((double) 1) - e.getSamplingFactor()) * ((double) 100))));
            } else if (iA != 1) {
                return;
            } else {
                map.put("samplingRate", 100);
            }
            int iOrdinal = mcVar.ordinal();
            if (iOrdinal == 0) {
                str2 = "sdk";
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                str2 = "template";
            }
            pc pcVar = new pc(str, null, str2);
            map.put("eventType", ((S1) pcVar).a);
            String string = UUID.randomUUID().toString();
            wh.p.f(string, "toString(...)");
            map.put("eventId", string);
            map.put("isTemplateEvent", Boolean.valueOf(mcVar == mc.TEMPLATE));
            String string2 = new JSONObject(map).toString();
            wh.p.f(string2, "toString(...)");
            wh.p.g(string2, "payload");
            ((S1) pcVar).d = string2;
            int iA2 = (R1.a(Db.e()) + 1) - e.getMaxEventsToPersist();
            if (iA2 > 0) {
                Db.e().a(iA2);
                int iA3 = nc.a() + iA2;
                if (iA3 != -1) {
                    nc.b = iA3;
                    e6 e6Var = nc.a;
                    if (e6Var != null) {
                        e6.a(e6Var, "count", iA3, false, 4, (Object) null);
                    }
                }
            }
            Db.e().a(pcVar);
            icVar.b();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009d */
    public static boolean a(String str, Map map, mc mcVar) {
        boolean z;
        uc ucVar = g;
        if (ucVar == null) {
            wh.p.y("mTelemetryValidator");
            ucVar = null;
        }
        ucVar.getClass();
        wh.p.g(mcVar, "telemetryEventType");
        wh.p.g(map, "keyValueMap");
        wh.p.g(str, "eventType");
        if (ucVar.a.a) {
            int iOrdinal = mcVar.ordinal();
            if (iOrdinal == 0) {
                Eb eb = ucVar.b;
                eb.getClass();
                wh.p.g(map, "keyValueMap");
                wh.p.g(str, "eventType");
                lc lcVar = eb.a;
                if ((lcVar.e && !lcVar.f.contains(str)) || (!map.isEmpty() && wh.p.b(str, "AssetDownloaded") && map.containsKey("assetType") && ((wh.p.b("image", map.get("assetType")) && !eb.a.b) || ((wh.p.b("gif", map.get("assetType")) && !eb.a.c) || (wh.p.b("video", map.get("assetType")) && !eb.a.d))))) {
                    z = false;
                }
            } else if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final f4 a() {
        int iA;
        String string;
        if (E3.a.p() == 1) {
            iA = e.getWifiConfig().a();
        } else {
            iA = e.getMobileConfig().a();
        }
        List<pc> listD0 = jh.b0.D0(Db.e().b(iA));
        if (!a("DatabaseMaxLimitReachedV2", kotlin.collections.a.h(), mc.SDK) && listD0.size() < iA && nc.a() > 0) {
            int iA2 = nc.a();
            pc pcVar = new pc("DatabaseMaxLimitReachedV2", null, "sdk");
            String string2 = UUID.randomUUID().toString();
            wh.p.f(string2, "toString(...)");
            HashMap mapJ = kotlin.collections.a.j(new Pair[]{ih.i.a("eventId", string2), ih.i.a("eventType", "DatabaseMaxLimitReachedV2"), ih.i.a("samplingRate", 100), ih.i.a("isTemplateEvent", Boolean.FALSE), ih.i.a("eventLostCount", Integer.valueOf(iA2))});
            wh.p.e(mapJ, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            String string3 = new JSONObject(mapJ).toString();
            wh.p.f(string3, "toString(...)");
            wh.p.g(string3, "payload");
            ((S1) pcVar).d = string3;
            nc.c = Integer.valueOf(((S1) pcVar).c);
            listD0.add(pcVar);
        }
        if (!listD0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((S1) ((pc) it.next())).c));
            }
            try {
                String strB = Kb.b();
                if (strB == null) {
                    strB = "";
                }
                Map mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("im-accid", strB), ih.i.a("version", "4.0.0"), ih.i.a("mk-version", Lb.a()), ih.i.a("u-appbid", c1.a), ih.i.a("tp", Lb.d())});
                String strF = Lb.f();
                if (strF != null) {
                    mapM.put("tp-v", strF);
                }
                wh.p.e(mapM, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                JSONObject jSONObject = new JSONObject(mapM);
                JSONArray jSONArray = new JSONArray();
                for (pc pcVar2 : listD0) {
                    if (fi.b0.e1(pcVar2.a()).toString().length() > 0) {
                        jSONArray.put(new JSONObject(pcVar2.a()));
                    }
                }
                jSONObject.put("payload", jSONArray);
                string = jSONObject.toString();
            } catch (JSONException unused) {
                string = null;
            }
            if (string != null) {
                return new f4(arrayList, string);
            }
        }
        return null;
    }
}
