package com.fyber.inneractive.sdk.network;

import android.os.Build;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveUserConfig;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Q extends U implements InterfaceC0024o {
    public final InneractiveAdRequest p;
    public HashMap q;
    public StringBuffer r;
    public final com.fyber.inneractive.sdk.serverapi.d s;
    public com.fyber.inneractive.sdk.dv.j t;
    public boolean u;
    public final com.fyber.inneractive.sdk.network.timeouts.request.a v;

    @Override // com.fyber.inneractive.sdk.network.InterfaceC0024o
    public final StringBuffer a() {
        return this.r;
    }

    @Override // com.fyber.inneractive.sdk.network.InterfaceC0024o
    public final Map b() {
        return this.q;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final void c() {
        super.c();
        IAlog.a("%s : NetworkRequestAd cancel by timeout - resolve request with no fill", new Object[]{IAlog.a(this)});
        this.a = true;
        a((Object) null, (Exception) new k0("no fill", 204), false);
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final byte[] d() {
        JSONArray jSONArrayA;
        byte[] bytes = new byte[0];
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            com.fyber.inneractive.sdk.config.global.r rVar = ((com.fyber.inneractive.sdk.serverapi.c) this.s).a;
            if (rVar != null) {
                jSONArrayA = com.fyber.inneractive.sdk.config.global.g.a(rVar.b, true);
                IAlog.a("%s: active experiments json set = %s", new Object[]{"SupportedFeaturesProvider", jSONArrayA});
            } else {
                jSONArrayA = null;
            }
            if (jSONArrayA != null && jSONArrayA.length() > 0) {
                jSONObject2.put("experiments", jSONArrayA);
                jSONObject.put("sdk_experiments", jSONObject2);
            }
            UnitDisplayType unitDisplayTypeA = com.fyber.inneractive.sdk.serverapi.b.a(this.p.getSpotId());
            IAConfigManager iAConfigManager = IAConfigManager.O;
            JSONArray jSONArrayA2 = iAConfigManager.x.a(unitDisplayTypeA);
            if (jSONArrayA2 != null && jSONArrayA2.length() > 0) {
                jSONObject.put("user_sessions", jSONArrayA2);
            }
            int iA = iAConfigManager.u.b.a("dv_enabled_v3", 0, 0);
            if (unitDisplayTypeA != null && iA == 1) {
                com.fyber.inneractive.sdk.dv.j jVarA = iAConfigManager.G.a(unitDisplayTypeA);
                this.t = jVarA;
                if (jVarA != null) {
                    jSONObject.put("gdem_signal", jVarA.a.getQuery());
                }
            }
            com.fyber.inneractive.sdk.topics.b bVar = iAConfigManager.F;
            if (bVar != null && IAConfigManager.f()) {
                Object objB = bVar.b();
                if (objB != null) {
                    jSONObject.put("topics", objB);
                }
                Object objA = bVar.a();
                if (objA != null) {
                    jSONObject.put("encrypted_topics", objA);
                }
            }
            bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            IAlog.a("request json body - %s", new Object[]{jSONObject.toString()});
            return bytes;
        } catch (Exception unused) {
            IAlog.a("Failed building body for ad request!", new Object[0]);
            return bytes;
        }
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final int e() {
        return 0;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final boolean s() {
        return false;
    }

    public Q(C0026q c0026q, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.config.global.r rVar) {
        com.fyber.inneractive.sdk.serverapi.c cVar = new com.fyber.inneractive.sdk.serverapi.c(rVar);
        super(c0026q, G.c.a(), rVar);
        this.t = null;
        this.u = false;
        this.o = true;
        this.p = inneractiveAdRequest;
        this.s = cVar;
        if (inneractiveAdRequest != null) {
            String strA = com.fyber.inneractive.sdk.util.n0.a(inneractiveAdRequest.getSpotId());
            String mediationName = inneractiveAdRequest.getMediationName();
            com.fyber.inneractive.sdk.config.global.features.k kVar = (com.fyber.inneractive.sdk.config.global.features.k) rVar.a(com.fyber.inneractive.sdk.config.global.features.k.class);
            this.v = TextUtils.isEmpty(mediationName) ? new com.fyber.inneractive.sdk.network.timeouts.request.b(kVar, strA) : new com.fyber.inneractive.sdk.network.timeouts.request.d(strA, kVar, mediationName);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0099 */
    @Override // com.fyber.inneractive.sdk.network.U
    public final O a(l lVar, Map map, int i) throws N {
        StringBuffer stringBufferA;
        String str;
        List list;
        if (map != null) {
            HashMap map2 = new HashMap();
            for (String str2 : map.keySet()) {
                if (str2 != null && (list = (List) map.get(str2)) != null && list.size() > 0) {
                    map2.put(str2.toLowerCase(Locale.US), (String) list.get(0));
                }
            }
            this.q = map2;
        }
        InputStream inputStream = lVar == null ? null : lVar.c;
        super.d(System.currentTimeMillis());
        IAlog.a("%s : NetworkRequestAd : set start read timestamp", new Object[]{IAlog.a(this)});
        if (inputStream != null) {
            try {
                stringBufferA = com.fyber.inneractive.sdk.util.t.a(inputStream);
            } catch (Exception e) {
                IAlog.a("failed create response builder in network request ad", e, new Object[0]);
                stringBufferA = null;
            }
            this.r = stringBufferA;
        }
        b(System.currentTimeMillis());
        O o = new O();
        try {
            HashMap map3 = this.q;
            if (map3 != null) {
                str = (String) map3.get(n.RETURNED_AD_TYPE.key.toLowerCase(Locale.US));
                if (TextUtils.isEmpty(str) || !TextUtils.isDigitsOnly(str)) {
                    str = null;
                }
            } else {
                str = null;
            }
            o.a = a(str != null ? Integer.parseInt(str) : 6, this, null, this.t);
            return o;
        } catch (Exception e2) {
            b(System.currentTimeMillis());
            IAlog.a("failed parse ad network request", e2, new Object[0]);
            throw new N(e2);
        }
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final void b(long j) {
        super.b(j);
        IAlog.a("%s : NetworkRequestAd : set end read timestamp, total execution time: %d", new Object[]{IAlog.a(this), Integer.valueOf(o())});
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final Map j() {
        int i = com.fyber.inneractive.sdk.config.k.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.response");
        if (TextUtils.isEmpty(property)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("mockadnetworkresponseid", property);
        IAlog.a("NetworkRequestAd: Adding mock response header - %s", new Object[]{property});
        return map;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final M k() {
        return M.POST;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final g0 m() {
        return g0.HIGH;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final l0 n() {
        com.fyber.inneractive.sdk.network.timeouts.request.a aVar = this.v;
        return new l0(aVar.i, aVar.h);
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final String p() {
        String str;
        String str2;
        String str3;
        int i = com.fyber.inneractive.sdk.config.k.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.name");
        if (TextUtils.isEmpty(property)) {
            str = "https://" + IAConfigManager.O.i.e;
        } else if (Pattern.compile("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$").matcher(property).matches()) {
            str = "https://" + property + "/simpleM2M/clientRequestEnhancedXmlAd";
        } else {
            str = "https://" + property + ".inner-active.mobi/simpleM2M/clientRequestEnhancedXmlAd";
        }
        InneractiveAdRequest inneractiveAdRequest = this.p;
        com.fyber.inneractive.sdk.serverapi.d dVar = this.s;
        S s = new S(inneractiveAdRequest, dVar);
        s.a = new HashMap();
        s.a("fromSDK", Boolean.toString(true));
        s.a("po", System.getProperty("ia.testEnvironmentConfiguration.number"));
        s.a("secure", (com.fyber.inneractive.sdk.util.s.a() ^ true) || IAConfigManager.O.q ? "1" : "0");
        s.a("spotid", inneractiveAdRequest.getSpotId());
        String property2 = System.getProperty("ia.testEnvironmentConfiguration.chosenUnitId");
        if (property2 == null) {
            property2 = inneractiveAdRequest.getSelectedUnitConfig() == null ? null : ((com.fyber.inneractive.sdk.config.S) inneractiveAdRequest.getSelectedUnitConfig()).a;
        }
        s.a("uid", property2);
        IAConfigManager iAConfigManager = IAConfigManager.O;
        if (TextUtils.isEmpty(iAConfigManager.n)) {
            s.a("med", iAConfigManager.l);
        } else {
            s.a("med", iAConfigManager.l + "_" + iAConfigManager.n);
        }
        dVar.getClass();
        s.a("f", Integer.toString(372));
        com.fyber.inneractive.sdk.serverapi.c cVar = (com.fyber.inneractive.sdk.serverapi.c) dVar;
        List list = com.fyber.inneractive.sdk.serverapi.c.d;
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf((Integer) it.next()));
            }
            s.a("protocols", com.fyber.inneractive.sdk.util.o.a(arrayList));
        }
        List list2 = com.fyber.inneractive.sdk.serverapi.c.c;
        if (!list2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(String.valueOf((Integer) it2.next()));
            }
            s.a("api", com.fyber.inneractive.sdk.util.o.a(arrayList2));
        }
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            s.a("zip", iAConfigManager.j.getZipCode());
        }
        s.a("a", Integer.toString(iAConfigManager.j.getAge()));
        InneractiveUserConfig.Gender gender = iAConfigManager.j.getGender();
        if (InneractiveUserConfig.Gender.MALE.equals(gender)) {
            s.a("g", "m");
        } else if (InneractiveUserConfig.Gender.FEMALE.equals(gender)) {
            s.a("g", "f");
        }
        s.a("t", Long.toString(System.currentTimeMillis()));
        StringBuilder sb = new StringBuilder("2.2.0-Android-8.3.7");
        if (!TextUtils.isEmpty(InneractiveAdManager.getDevPlatform())) {
            sb.append('-');
            sb.append(InneractiveAdManager.getDevPlatform());
        }
        s.a("v", sb.toString());
        Boolean boolD = iAConfigManager.D.d();
        if (boolD != null) {
            s.a("gdpr_privacy_consent", boolD.booleanValue() ? "1" : "0");
        }
        com.fyber.inneractive.sdk.config.g gVar = iAConfigManager.D;
        if (gVar != null) {
            Boolean bool = com.fyber.inneractive.sdk.util.o.a == null ? null : gVar.i;
            if (bool != null) {
                s.a("lgpd_consent", bool.booleanValue() ? "1" : "0");
            }
            Boolean bool2 = iAConfigManager.D.j;
            if (bool2 != null && bool2.booleanValue()) {
                s.a("coppaApplies", "1");
            }
        }
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            String property3 = System.getProperty("ia.testEnvironmentConfiguration.device");
            com.fyber.inneractive.sdk.config.w wVar = com.fyber.inneractive.sdk.config.u.a;
            com.fyber.inneractive.sdk.config.v vVar = wVar.b;
            String str4 = vVar != null ? vVar.c : false ? "amazonId" : "aaid";
            if (TextUtils.isEmpty(property3)) {
                com.fyber.inneractive.sdk.config.v vVar2 = wVar.b;
                property3 = vVar2 != null ? vVar2.a : null;
            }
            s.a(str4, property3);
        }
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            com.fyber.inneractive.sdk.config.v vVar3 = com.fyber.inneractive.sdk.config.u.a.b;
            s.a("dnt", Boolean.toString(vVar3 != null ? vVar3.b : false));
        }
        s.a("dml", com.fyber.inneractive.sdk.util.k.k());
        int iB = com.fyber.inneractive.sdk.util.o.b(com.fyber.inneractive.sdk.util.o.f());
        int iB2 = com.fyber.inneractive.sdk.util.o.b(com.fyber.inneractive.sdk.util.o.e());
        if (iB > 0 && iB2 > 0) {
            s.a("w", Integer.toString(iB));
            s.a("h", Integer.toString(iB2));
        }
        int iD = com.fyber.inneractive.sdk.util.o.d();
        s.a("o", iD == 1 ? "p" : iD == 2 ? "l" : "u");
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            s.a("ciso", com.fyber.inneractive.sdk.util.k.j());
            String str5 = cVar.b;
            s.a("mcc", str5 == null ? "" : str5.substring(0, Math.min(3, str5.length())));
            String str6 = cVar.b;
            s.a("mnc", str6 == null ? "" : str6.substring(Math.min(3, str6.length())));
            com.fyber.inneractive.sdk.util.Z zA = com.fyber.inneractive.sdk.util.Z.a();
            IAlog.a("ExchangeRequestParamsProvider: getNetwork : type: %s value: %s", new Object[]{zA, zA.b()});
            s.a("nt", zA.b());
            s.a("crn", cVar.a());
        }
        s.a("os", "Android");
        s.a("lng", iAConfigManager.o);
        ArrayList arrayList3 = iAConfigManager.p;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            s.a("in_lng", com.fyber.inneractive.sdk.util.o.a(arrayList3));
        }
        s.a("bid", com.fyber.inneractive.sdk.util.o.a.getPackageName());
        s.a("appv", com.fyber.inneractive.sdk.util.k.m());
        com.fyber.inneractive.sdk.config.g gVar2 = iAConfigManager.D;
        if (gVar2.d == null) {
            gVar2.e = gVar2.h();
        }
        if (com.fyber.inneractive.sdk.util.o.a == null) {
            str2 = null;
        } else {
            str2 = gVar2.d;
            if (str2 == null) {
                str2 = gVar2.e;
            }
        }
        s.a("gdpr_consent_data", str2);
        com.fyber.inneractive.sdk.config.g gVar3 = iAConfigManager.D;
        if (com.fyber.inneractive.sdk.util.o.a == null) {
            gVar3.getClass();
            str3 = null;
        } else {
            str3 = gVar3.h;
        }
        s.a("us_privacy", str3);
        s.a("mute_video", Boolean.toString(iAConfigManager.k));
        s.a("osv", Build.VERSION.RELEASE);
        com.fyber.inneractive.sdk.ignite.l lVar = iAConfigManager.E.p;
        s.a("ignitep", lVar != null ? ((h0.a) lVar).a.d() : null);
        com.fyber.inneractive.sdk.ignite.l lVar2 = iAConfigManager.E.p;
        s.a("ignitev", lVar2 != null ? ((h0.a) lVar2).a.i() : null);
        HashMap map = new HashMap();
        cVar.a(inneractiveAdRequest.getSpotId(), map);
        for (Map.Entry entry : map.entrySet()) {
            s.a((String) entry.getKey(), (String) entry.getValue());
        }
        if (InneractiveAdManager.isCurrentUserAChild()) {
            s.a("childMode", "1");
        }
        com.fyber.inneractive.sdk.ignite.l lVar3 = IAConfigManager.O.E.p;
        s.a("odt", lVar3 != null ? lVar3.getOdt() : "");
        String strA = com.fyber.inneractive.sdk.util.f0.a(str, s.a);
        if (!this.u) {
            IAlog.d("%s %s", new Object[]{"AD_REQUEST", strA});
            this.u = true;
        }
        return strA;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final int q() {
        return this.v.f;
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final int h() {
        return o();
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final void c(long j) {
        super.c(j);
        IAlog.a("%s : NetworkRequestAd : set start connection timestamp", new Object[]{IAlog.a(this)});
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final l a(String str) {
        IAlog.a("%s: NetworkRequestAd Ad request execution started, timeouts(connection: %d read: %d)", new Object[]{IAlog.a(this), Integer.valueOf(n().a), Integer.valueOf(n().b)});
        return super.a(str);
    }

    @Override // com.fyber.inneractive.sdk.network.U
    public final void a(long j) {
        super.a(j);
        IAlog.a("%s : NetworkRequestAd : set end connection timestamp, total execution time: %d", new Object[]{IAlog.a(this), Integer.valueOf(o())});
    }
}
