package com.applovin.impl;

import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapterError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class j5 extends w4 {
    private final String g;
    private final MaxAdFormat h;
    private final Map i;
    private final Map j;
    private final Map k;
    private final JSONArray l;
    private final Context m;
    private final com.applovin.impl.mediation.ads.a.a n;

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, JSONObject jSONObject, int i) {
            if (i == 200) {
                JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", ((z5) this).l.a());
                JsonUtils.putLong(jSONObject, "ad_fetch_response_size", ((z5) this).l.b());
                HashMap map = new HashMap(6);
                CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
                CollectionUtils.putStringIfValid("code", String.valueOf(i), map);
                CollectionUtils.putStringIfValid("ad_unit_id", j5.this.g, map);
                CollectionUtils.putStringIfValid("ad_format", j5.this.h.getLabel(), map);
                CollectionUtils.putStringIfValid("latency_ms", String.valueOf(((z5) this).l.a()), map);
                CollectionUtils.putStringIfValid("response_size", String.valueOf(((z5) this).l.b()), map);
                ((w4) this).a.P().d(y1.T, map);
                j5.this.b(jSONObject);
                return;
            }
            j5.this.a(str, i, null);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            j5.this.a(str, i, str2);
            ((w4) this).a.E().a("fetchMediatedAd", str, i, str2);
        }
    }

    private String e() {
        return b3.a(((w4) this).a);
    }

    private String f() {
        return b3.b(((w4) this).a);
    }

    private JSONObject g() throws JSONException {
        Map mapA = ((w4) this).a.B().a(null, false, true);
        mapA.putAll(this.k);
        JSONObject jSONObject = new JSONObject(mapA);
        e(jSONObject);
        h(jSONObject);
        f(jSONObject);
        c(jSONObject);
        g(jSONObject);
        d(jSONObject);
        return jSONObject;
    }

    private Map h() {
        HashMap map = new HashMap(2);
        map.put("AppLovin-Ad-Unit-Id", this.g);
        map.put("AppLovin-Ad-Format", this.h.getLabel());
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Attempt", this.j.get("retry_attempt"), map);
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Delay-Sec", this.j.get("retry_delay_sec"), map);
        return map;
    }

    public j5(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, JSONArray jSONArray, Context context, com.applovin.impl.sdk.k kVar, com.applovin.impl.mediation.ads.a.a aVar) {
        super("TaskFetchMediatedAd", kVar, str);
        this.g = str;
        this.h = maxAdFormat;
        this.i = map;
        this.j = map2;
        this.k = map3;
        this.l = jSONArray;
        this.m = context;
        this.n = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        try {
            n0.c(jSONObject, ((w4) this).a);
            n0.b(jSONObject, ((w4) this).a);
            n0.a(jSONObject, ((w4) this).a);
            b3.f(jSONObject, ((w4) this).a);
            b3.d(jSONObject, ((w4) this).a);
            b3.e(jSONObject, ((w4) this).a);
            b3.g(jSONObject, ((w4) this).a);
            ((w4) this).a.m().a();
            MaxAdFormat fromString = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "ad_format", null));
            if (this.h == fromString) {
                a(jSONObject);
                return;
            }
            if (fromString == null) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) this).c.b(((w4) this).b, "Mediated ad response is missing the ad format field for ad unit " + this.g);
                }
                if (jSONObject.has("ads")) {
                    HashMap map = new HashMap(3);
                    CollectionUtils.putStringIfValid("details", "Missing ad format field", map);
                    CollectionUtils.putStringIfValid("ad_unit_id", this.g, map);
                    CollectionUtils.putStringIfValid("mcode", JsonUtils.getString(jSONObject, "mcode", ""), map);
                    ((w4) this).a.E().a(y1.E0, ((w4) this).b, map);
                }
                this.n.onAdLoadFailed(this.g, MaxAdapterError.NO_FILL);
                return;
            }
            String label = fromString.getLabel();
            String label2 = this.h.getLabel();
            String str = "Incorrect format (" + label + ") loaded for (" + label2 + ") ad. Please verify if the ad unit ID (" + this.g + ") is assigned to the correct ad format.";
            if (a7.a(this.h, fromString)) {
                com.applovin.impl.sdk.o.j(((w4) this).b, str);
                a(jSONObject);
                return;
            }
            g1.a(str, new Object[0]);
            com.applovin.impl.sdk.o.h(((w4) this).b, str);
            this.n.onAdLoadFailed(this.g, new MaxAdapterError(MaxAdapterError.INVALID_CONFIGURATION, 0, str));
            HashMap mapHashMap = CollectionUtils.hashMap("ad_unit_id", this.g);
            CollectionUtils.putStringIfValid("name", label2, mapHashMap);
            CollectionUtils.putStringIfValid("details", label, mapHashMap);
            ((w4) this).a.E().a(y1.w0, "incompatible_ad_format", mapHashMap);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Unable to process mediated ad response for ad unit " + this.g, th);
            }
            throw new RuntimeException("Unable to process ad: " + th);
        }
    }

    private void c(JSONObject jSONObject) {
        JSONObject andResetCustomPostBodyData = ((w4) this).a.X().getAndResetCustomPostBodyData();
        if (andResetCustomPostBodyData == null || !a7.f(com.applovin.impl.sdk.k.o())) {
            return;
        }
        JsonUtils.putAll(jSONObject, andResetCustomPostBodyData);
    }

    private void d(JSONObject jSONObject) {
        if (((Boolean) ((w4) this).a.a(l4.n4)).booleanValue()) {
            j3 j3VarY = ((w4) this).a.Y();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            h3 h3Var = h3.c;
            JsonUtils.putAll(jSONObject3, j3VarY.a(h3Var, i3.a.AD_UNIT_ID));
            JsonUtils.putJSONObject(jSONObject2, "arpau", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            JsonUtils.putAll(jSONObject4, j3VarY.a(h3Var, i3.a.AD_FORMAT));
            JsonUtils.putJSONObject(jSONObject2, "arpaf", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            JsonUtils.putAll(jSONObject5, j3VarY.a(h3.d, i3.a.AD));
            JsonUtils.putJSONObject(jSONObject2, "ttdasipa_ms", jSONObject5);
            JsonUtils.putJSONObject(jSONObject, "mediation_stats", jSONObject2);
        }
    }

    private void e(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_unit_id", this.g);
        jSONObject2.put("ad_format", this.h.getLabel());
        Map map = CollectionUtils.map(this.j);
        com.applovin.impl.sdk.p pVarA0 = ((w4) this).a.a0();
        CollectionUtils.putStringIfValid("previous_request_id", pVarA0.b(this.g), map);
        CollectionUtils.putStringIfValid("previous_loaded_request_id", pVarA0.a(this.g), map);
        com.applovin.impl.sdk.p.a aVarC = pVarA0.c(this.g);
        if (aVarC != null) {
            if (Boolean.parseBoolean((String) ((w4) this).a.n0().getExtraParameters().get("esc"))) {
                map.put("previous_winning_network", "APPLOVIN_NETWORK");
                map.put("previous_winning_network_name", "AppLovin");
            } else {
                map.put("previous_winning_network", aVarC.a());
                map.put("previous_winning_network_name", aVarC.c());
            }
            if (((w4) this).a.R() != null) {
                Queue<q2> queueC = ((w4) this).a.R().c(this.g);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (q2 q2Var : queueC) {
                    arrayList.add(q2Var.c());
                    arrayList2.add(q2Var.getNetworkName());
                }
                CollectionUtils.putStringIfValid("queued_ad_networks", k8.a(",", arrayList), map);
                CollectionUtils.putStringIfValid("queued_ad_network_names", k8.a(",", arrayList2), map);
            }
        }
        jSONObject2.put("extra_parameters", CollectionUtils.toJson(map));
        jSONObject.put("ad_info", jSONObject2);
    }

    private void f(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("disabled", new JSONArray(((w4) this).a.T().a()));
            jSONObject2.put("installed", l3.b(((w4) this).a));
            jSONObject2.put("initialized", ((w4) this).a.S().b());
            jSONObject2.put("initialized_classnames", new JSONArray((Collection) ((w4) this).a.S().a()));
            jSONObject2.put("loaded_classnames", new JSONArray(((w4) this).a.T().c()));
            jSONObject2.put("failed_classnames", new JSONArray(((w4) this).a.T().b()));
            jSONObject.put("adapters_info", jSONObject2);
        } catch (Exception e) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Failed to populate adapter classNames", e);
            }
            throw new RuntimeException("Failed to populate classNames: " + e);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Fetching next ad for " + this.h.getLabel() + " ad unit " + this.g);
        }
        e2.a();
        if (((Boolean) ((w4) this).a.a(l4.J3)).booleanValue() && a7.j() && com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "User is connected to a VPN");
        }
        ((w4) this).a.P().a(y1.S, this.h, this.g, null);
        if (((Boolean) ((w4) this).a.a(l4.n4)).booleanValue()) {
            j3 j3VarY = ((w4) this).a.Y();
            h3 h3Var = h3.c;
            j3VarY.a(h3Var, i3.a(this.g));
            j3VarY.a(h3Var, i3.a(this.h));
        }
        a7.a(((w4) this).a, ((w4) this).b);
        try {
            JSONObject jSONObjectG = g();
            HashMap map = new HashMap();
            if (!((Boolean) ((w4) this).a.a(l4.b5)).booleanValue() && !((Boolean) ((w4) this).a.a(l4.Z4)).booleanValue()) {
                map.put("rid", UUID.randomUUID().toString());
            }
            if (!((Boolean) ((w4) this).a.a(l4.L4)).booleanValue()) {
                map.put("sdk_key", ((w4) this).a.i0());
            }
            if (((w4) this).a.s0().c()) {
                map.put("test_mode", "1");
            }
            List listB = ((w4) this).a.s0().b();
            String str = (String) ((w4) this).a.n0().getExtraParameters().get("fan");
            if (listB != null && !listB.isEmpty()) {
                String strA = k8.a(",", listB);
                map.put("filter_ad_network", strA);
                if (!((w4) this).a.s0().c()) {
                    map.put("fhkZsVqYC7", "1");
                }
                if (((w4) this).a.s0().d()) {
                    map.put("force_ad_network", strA);
                }
            } else if (StringUtils.isValidString(str)) {
                map.put("filter_ad_network", str);
            }
            a aVar = new a(com.applovin.impl.sdk.network.a.a(((w4) this).a).c("POST").a(h()).b(f()).a(e()).b(map).a(jSONObjectG).b(((Boolean) ((w4) this).a.a(g3.R7)).booleanValue()).a(new JSONObject()).c(((Long) ((w4) this).a.a(g3.P6)).intValue()).a(((Integer) ((w4) this).a.a(l4.O2)).intValue()).b(((Long) ((w4) this).a.a(g3.O6)).intValue()).a(i4.a.a(((Integer) ((w4) this).a.a(l4.R4)).intValue())).f(true).a(), ((w4) this).a);
            aVar.c(g3.M6);
            aVar.b(g3.N6);
            ((w4) this).a.q0().a(aVar);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Unable to fetch ad for Ad Unit ID: " + this.g, th);
            }
            a("", 0, th.getMessage());
        }
    }

    private void a(JSONObject jSONObject) {
        t5 t5Var = new t5(this.g, this.h, this.i, jSONObject, this.m, ((w4) this).a, this.n);
        long j = JsonUtils.getLong(jSONObject, "process_waterfall_delay_ms", -1L);
        if (j > 0) {
            ((w4) this).a.q0().a(t5Var, r5.b.c, j, true);
        } else {
            ((w4) this).a.q0().a(t5Var);
        }
    }

    private void h(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = this.l;
        if (jSONArray != null) {
            jSONObject.put("signal_data", jSONArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i, String str2) {
        MaxErrorImpl maxErrorImpl;
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.b(((w4) this).b, "Unable to fetch ad for ad unit " + this.g + ": server returned " + i);
        }
        if (i == -1009) {
            maxErrorImpl = new MaxErrorImpl(-1009, str2);
        } else if (i == -1001) {
            maxErrorImpl = new MaxErrorImpl(-1001, str2);
        } else if (StringUtils.isValidString(str2)) {
            maxErrorImpl = new MaxErrorImpl(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, str2);
        } else {
            maxErrorImpl = new MaxErrorImpl(-1);
        }
        HashMap map = new HashMap(5);
        CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
        CollectionUtils.putStringIfValid("code", String.valueOf(i), map);
        CollectionUtils.putStringIfValid("error_message", str2, map);
        CollectionUtils.putStringIfValid("ad_unit_id", this.g, map);
        CollectionUtils.putStringIfValid("ad_format", this.h.getLabel(), map);
        ((w4) this).a.P().d(y1.U, map);
        l2.a(this.n, this.g, maxErrorImpl);
    }

    private void g(JSONObject jSONObject) {
        JsonUtils.putObject(jSONObject, "sdk_extra_parameters", new JSONObject(((w4) this).a.n0().getExtraParameters()));
    }
}
