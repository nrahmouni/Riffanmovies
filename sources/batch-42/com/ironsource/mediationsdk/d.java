package com.ironsource.mediationsdk;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.ironsource.a5;
import com.ironsource.dk;
import com.ironsource.dr;
import com.ironsource.e5;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.er;
import com.ironsource.je;
import com.ironsource.l5;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mn;
import com.ironsource.n9;
import com.ironsource.pk;
import com.ironsource.qm;
import com.ironsource.rf;
import com.ironsource.t4;
import com.ironsource.v2;
import com.ironsource.wb;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d {
    public static final boolean A = false;
    private static d B = new d();
    public static final String c = "auctionId";
    public static final String d = "armData";
    public static final String e = "larmData";
    public static final String f = "isAdUnitCapped";
    public static final String g = "settings";
    public static final String h = "waterfall";
    public static final String i = "genericParams";
    public static final String j = "configurations";
    public static final String k = "instances";
    public static final String l = "${AUCTION_LOSS}";
    public static final String m = "${AUCTION_MBR}";
    public static final String n = "${AUCTION_PRICE}";
    public static final String o = "${DYNAMIC_DEMAND_SOURCE}";
    public static final String p = "${INSTANCE}";
    public static final String q = "${INSTANCE_TYPE}";
    public static final String r = "${PLACEMENT_NAME}";
    private static final String s = "adMarkup";
    private static final String t = "dynamicDemandSource";
    private static final String u = "params";
    public static final String v = "dlpl";
    public static final String w = "adUnit";
    public static final String x = "parallelLoad";
    public static final String y = "bidderExclusive";
    public static final String z = "showPriorityEnabled";
    private final AtomicBoolean a = new AtomicBoolean(false);
    private final rf b = qm.S().f();

    public static class a {
        private String a;
        private List<l5> b;
        private l5 c;
        private JSONObject d;
        private JSONObject e;
        private int f;
        private String g;
        private t4 h;

        public a(String str) {
            this.a = str;
        }

        public com.ironsource.mediationsdk.demandOnly.p a(String str) {
            t4 t4Var = this.h;
            return t4Var != null ? t4Var.a(str) : new com.ironsource.mediationsdk.demandOnly.p.b();
        }

        public String a() {
            return this.a;
        }

        public JSONObject b() {
            return this.e;
        }

        public int c() {
            return this.f;
        }

        public String d() {
            return this.g;
        }

        public l5 e() {
            return this.c;
        }

        public JSONObject f() {
            return this.d;
        }

        public t4 g() {
            return this.h;
        }

        public List<l5> h() {
            return this.b;
        }
    }

    public static class b implements Runnable {
        private static final int d = 15000;
        private String a;
        private String b;
        private String c;

        public b(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.a + ";" + this.b + ";" + this.c;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.c).openConnection();
                httpURLConnection.setRequestMethod(mn.a);
                httpURLConnection.setReadTimeout(d);
                httpURLConnection.setConnectTimeout(d);
                httpURLConnection.connect();
                int iHttpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                String responseMessage = httpURLConnection.getResponseMessage();
                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                er.i().a(new wb(iHttpUrlConnectionGetResponseCode == 200 || iHttpUrlConnectionGetResponseCode == 204 ? 81325 : 81320, IronSourceVideoBridge.jsonObjectInit().put("provider", "Mediation").put("programmatic", 1).put("ext1", str).put("errorCode", iHttpUrlConnectionGetResponseCode).put(com.ironsource.sdk.controller.f.b.f, responseMessage)));
            } catch (Exception e) {
                n9.d().a(e);
                IronLog.INTERNAL.error("Send auction url failed with params - " + str + ";" + e.getMessage());
            }
        }
    }

    public enum c {
        NOT_SECURE,
        SECURE
    }

    private c a() {
        c cVar = c.SECURE;
        if (Build.VERSION.SDK_INT < 28) {
            if (!((ContextProvider.getInstance().getApplicationContext().getApplicationInfo().flags & 134217728) != 0)) {
                return cVar;
            }
        } else if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
            return cVar;
        }
        return c.NOT_SECURE;
    }

    private String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return VersionInfo.MAVEN_GROUP;
        }
        double d2 = Double.parseDouble(str);
        double d3 = Double.parseDouble(str2);
        return d3 == 0.0d ? VersionInfo.MAVEN_GROUP : String.valueOf(Math.round((d2 / d3) * 1000.0d) / 1000.0d);
    }

    public static d b() {
        return B;
    }

    public a a(JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString(c);
        if (TextUtils.isEmpty(strOptString)) {
            throw new JSONException("Invalid auction response - auction id is missing");
        }
        a aVar = new a(strOptString);
        JSONObject jSONObjectOptJSONObject = null;
        if (jSONObject.has(g)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(g);
            aVar.c = new l5(jSONObject2);
            jSONObjectOptJSONObject = jSONObject2.has(d) ? jSONObject2.optJSONObject(d) : null;
            if (jSONObject2.has(i)) {
                aVar.d = jSONObject2.optJSONObject(i);
            }
            if (jSONObject2.has(j)) {
                aVar.e = jSONObject2.optJSONObject(j);
            }
            if (jSONObject2.has(k)) {
                aVar.h = new t4.a(jSONObject2.optJSONObject(k));
            }
        }
        aVar.b = new ArrayList();
        if (jSONObject.has(h)) {
            JSONArray jSONArray = jSONObject.getJSONArray(h);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                l5 l5Var = new l5(jSONArray.getJSONObject(i2), i2, jSONObjectOptJSONObject);
                if (!l5Var.m()) {
                    aVar.f = dr.c.c;
                    aVar.g = "waterfall " + i2;
                    IronLog.INTERNAL.verbose("AuctionResponseItem " + i2 + " not valid - parsing error");
                    throw new JSONException("invalid response");
                }
                aVar.b.add(l5Var);
            }
        }
        return aVar;
    }

    public String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
            return jSONObjectJsonObjectInit.has("adMarkup") ? jSONObjectJsonObjectInit.getString("adMarkup") : str;
        } catch (JSONException e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error("exception " + e2.getMessage());
            return str;
        }
    }

    public String a(String str, int i2, l5 l5Var, String str2, String str3, String str4) {
        String strI = l5Var.i();
        return a(str, l5Var.c(), i2, b().c(l5Var.k()), strI, b().a(strI, str2), str3, str4);
    }

    public String a(String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7) {
        return str.replace(n, str4).replace(l, str6).replace(m, str5).replace(p, str2).replace(q, Integer.toString(i2)).replace(o, str3).replace(r, str7);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0200 */
    public JSONObject a(i iVar) throws JSONException {
        boolean z2;
        boolean z3;
        ISBannerSize iSBannerSize;
        Object objRemove;
        IronSource.AD_UNIT ad_unitC = iVar.c();
        boolean zT = iVar.t();
        Map mapH = iVar.h();
        List<String> listL = iVar.l();
        h hVarE = iVar.e();
        int iO = iVar.o();
        ISBannerSize iSBannerSizeF = iVar.f();
        IronSourceSegment ironSourceSegmentN = iVar.n();
        boolean zP = iVar.p();
        boolean zQ = iVar.q();
        ArrayList<e5> arrayListK = iVar.k();
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        JSONObject jSONObjectJsonObjectInit2 = IronSourceVideoBridge.jsonObjectInit();
        Iterator it = mapH.keySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            z2 = zP;
            z3 = zT;
            String strA = VersionInfo.MAVEN_GROUP;
            iSBannerSize = iSBannerSizeF;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            Iterator it2 = it;
            JSONObject jSONObjectJsonObjectInit3 = IronSourceVideoBridge.jsonObjectInit();
            IronSourceSegment ironSourceSegment = ironSourceSegmentN;
            jSONObjectJsonObjectInit3.put(je.w0, 2);
            jSONObjectJsonObjectInit3.put(je.n0, new JSONObject((Map) mapH.get(str)));
            if (hVarE != null) {
                strA = hVarE.a(str);
            }
            jSONObjectJsonObjectInit3.put(je.z0, strA);
            jSONObjectJsonObjectInit3.put(je.q1, zQ ? 1 : 0);
            jSONObjectJsonObjectInit2.put(str, jSONObjectJsonObjectInit3);
            zP = z2;
            zT = z3 ? 1 : 0;
            iSBannerSizeF = iSBannerSize;
            it = it2;
            ironSourceSegmentN = ironSourceSegment;
        }
        IronSourceSegment ironSourceSegment2 = ironSourceSegmentN;
        int i2 = 2;
        for (String str2 : listL) {
            JSONObject jSONObjectJsonObjectInit4 = IronSourceVideoBridge.jsonObjectInit();
            jSONObjectJsonObjectInit4.put(je.w0, 1);
            jSONObjectJsonObjectInit4.put(je.z0, hVarE != null ? hVarE.a(str2) : VersionInfo.MAVEN_GROUP);
            jSONObjectJsonObjectInit2.put(str2, jSONObjectJsonObjectInit4);
        }
        for (e5 e5Var : arrayListK) {
            JSONObject jSONObjectJsonObjectInit5 = IronSourceVideoBridge.jsonObjectInit();
            jSONObjectJsonObjectInit5.put(je.w0, e5Var.e() ? i2 : 1);
            Map mapF = e5Var.f();
            if (!mapF.isEmpty()) {
                jSONObjectJsonObjectInit5.put(je.n0, new JSONObject(mapF));
            }
            jSONObjectJsonObjectInit5.put(je.z0, hVarE != null ? hVarE.a(e5Var.g()) : VersionInfo.MAVEN_GROUP);
            jSONObjectJsonObjectInit5.put(je.q1, zQ ? 1 : 0);
            if (!e5Var.h().isEmpty()) {
                jSONObjectJsonObjectInit5.put(v, e5Var.h());
            }
            jSONObjectJsonObjectInit2.put(e5Var.g(), jSONObjectJsonObjectInit5);
            i2 = 2;
        }
        jSONObjectJsonObjectInit.put(je.v0, jSONObjectJsonObjectInit2);
        if (iVar.v()) {
            jSONObjectJsonObjectInit.put(je.v1, 1);
        }
        if (iVar.s()) {
            jSONObjectJsonObjectInit.put(je.u1, 1);
        }
        new dk().b(ContextProvider.getInstance().getApplicationContext());
        JSONObject jSONObjectA = new a5(v2.a(ad_unitC)).a();
        a(jSONObjectA, false);
        jSONObjectA.put(je.x0, iO);
        jSONObjectA.put(je.y0, a().ordinal());
        if (ironSourceSegment2 != null) {
            jSONObjectA.put(je.h1, ironSourceSegment2.toJson());
        }
        jSONObjectJsonObjectInit.put(je.s0, jSONObjectA);
        if (iSBannerSize != null) {
            JSONObject jSONObjectJsonObjectInit6 = IronSourceVideoBridge.jsonObjectInit();
            jSONObjectJsonObjectInit6.put(je.p0, iSBannerSize.getDescription());
            jSONObjectJsonObjectInit6.put(je.r0, iSBannerSize.getWidth());
            jSONObjectJsonObjectInit6.put(je.q0, iSBannerSize.getHeight());
            jSONObjectJsonObjectInit.put(je.o0, jSONObjectJsonObjectInit6);
        }
        jSONObjectJsonObjectInit.put(je.j0, ad_unitC.toString());
        if (iVar.b() != null) {
            jSONObjectJsonObjectInit.put("adf", iVar.b());
        }
        if (iVar.d() != null) {
            jSONObjectJsonObjectInit.put("mediationAdUnitId", iVar.d());
        }
        if (iVar.u() != null) {
            jSONObjectJsonObjectInit.put(je.m0, iVar.u());
        }
        jSONObjectJsonObjectInit.put(je.t0, !z3 ? 1 : 0);
        if (iVar.g() == null) {
            objRemove = jSONObjectA.remove(je.r1);
            if (objRemove != null) {
            }
            if (z2) {
                jSONObjectJsonObjectInit.put(je.p1, 1);
            }
            return jSONObjectJsonObjectInit;
        }
        objRemove = IronSourceVideoBridge.jsonObjectInit().put(je.s1, iVar.g());
        jSONObjectJsonObjectInit.put(je.r1, objRemove);
        if (z2) {
            jSONObjectJsonObjectInit.put(je.p1, 1);
        }
        return jSONObjectJsonObjectInit;
    }

    public void a(String str, String str2, String str3) {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b(str, str2, str3));
    }

    public void a(JSONObject jSONObject, boolean z2) {
        if (jSONObject == null || jSONObject.length() <= 0 || TextUtils.isEmpty(jSONObject.optString(je.j1)) || !this.a.compareAndSet(false, true)) {
            return;
        }
        er.i().a(new wb(80001, IronSourceUtils.getMediationAdditionalData(z2, true, -1)));
    }

    public Map<String, String> b(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
            if (jSONObjectJsonObjectInit.has("params")) {
                JSONObject jSONObject = jSONObjectJsonObjectInit.getJSONObject("params");
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    if (obj instanceof String) {
                        map.put(next, (String) obj);
                    }
                }
            }
        } catch (JSONException e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error("exception " + e2.getMessage());
        }
        return map;
    }

    public String c(String str) {
        String string = VersionInfo.MAVEN_GROUP;
        try {
            if (TextUtils.isEmpty(str) || !pk.a(str)) {
                return VersionInfo.MAVEN_GROUP;
            }
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
            if (!jSONObjectJsonObjectInit.has("params")) {
                return VersionInfo.MAVEN_GROUP;
            }
            JSONObject jSONObject = jSONObjectJsonObjectInit.getJSONObject("params");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("parameters = " + jSONObject);
            if (!jSONObject.has("dynamicDemandSource")) {
                return VersionInfo.MAVEN_GROUP;
            }
            string = jSONObject.getString("dynamicDemandSource");
            ironLog.verbose("demand source = " + string);
            return string;
        } catch (JSONException e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error("exception " + e2.getMessage());
            return string;
        }
    }
}
