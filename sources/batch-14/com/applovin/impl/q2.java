package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class q2 extends a3 implements MaxAd {
    private final AtomicBoolean k;
    private final AtomicBoolean l;
    public com.applovin.impl.mediation.h m;
    private final String n;
    private MaxAdWaterfallInfo o;
    private long p;
    private String q;
    private String r;
    private Bundle s;

    public static q2 a(Map map, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        String string = JsonUtils.getString(jSONObject2, "ad_format", null);
        MaxAdFormat fromString = MaxAdFormat.formatFromString(string);
        Objects.requireNonNull(fromString, "Invalid ad format for string: " + string);
        if (fromString.isAdViewAd()) {
            return new s2(map, jSONObject, jSONObject2, kVar);
        }
        if (fromString == MaxAdFormat.NATIVE) {
            return new u2(map, jSONObject, jSONObject2, kVar);
        }
        if (fromString.isFullscreenAd()) {
            return new t2(map, jSONObject, jSONObject2, kVar);
        }
        throw new IllegalArgumentException("Unsupported ad format: " + string);
    }

    public abstract q2 a(com.applovin.impl.mediation.h hVar);

    public String getAdValue(String str) {
        return getAdValue(str, null);
    }

    public void t() {
        this.m = null;
        this.o = null;
    }

    public AtomicBoolean u() {
        return this.k;
    }

    public String v() {
        return a("adomain", null);
    }

    public AtomicBoolean w() {
        return this.l;
    }

    public JSONObject x() {
        v4 v4Var = ((a3) this).h;
        return v4Var != null ? (JSONObject) v4Var.a(new mc()) : a("ad_values", new JSONObject());
    }

    public View y() {
        com.applovin.impl.mediation.h hVar;
        if (!U() || (hVar = this.m) == null) {
            return null;
        }
        return hVar.d();
    }

    private long I() {
        return a("load_started_time_ms", 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONObject b(v4 v4Var) {
        return JsonUtils.deepCopy(v4Var.a("ad_values", new JSONObject()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle c(v4 v4Var) {
        JSONObject jSONObjectA;
        if (v4Var.a("credentials")) {
            jSONObjectA = v4Var.a("credentials", new JSONObject());
        } else {
            jSONObjectA = v4Var.a("server_parameters", new JSONObject());
            JsonUtils.putString(jSONObjectA, "placement_id", P());
        }
        return JsonUtils.toBundle(jSONObjectA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONObject d(v4 v4Var) {
        return JsonUtils.deepCopy(v4Var.a("publisher_extra_info", new JSONObject()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double e(v4 v4Var) {
        return Double.valueOf(JsonUtils.getDouble(v4Var.a("revenue_parameters", null), "revenue", -1.0d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONObject f(v4 v4Var) {
        return JsonUtils.deepCopy(v4Var.a("revenue_parameters", new JSONObject()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String g(v4 v4Var) {
        return JsonUtils.getString(v4Var.a("revenue_parameters", null), "precision", "");
    }

    public com.applovin.impl.mediation.h A() {
        return this.m;
    }

    public Bundle B() {
        return this.s;
    }

    public String C() {
        return a("bcode", "");
    }

    public String E() {
        return a("bid_response", null);
    }

    public Bundle F() {
        JSONObject jSONObjectA;
        v4 v4Var = ((a3) this).h;
        if (v4Var != null) {
            return (Bundle) v4Var.a(new ic(this));
        }
        if (c("credentials")) {
            jSONObjectA = a("credentials", new JSONObject());
        } else {
            jSONObjectA = a("server_parameters", new JSONObject());
            JsonUtils.putString(jSONObjectA, "placement_id", P());
        }
        return JsonUtils.toBundle(jSONObjectA);
    }

    public long H() {
        return a("load_completed_time_ms", 0L);
    }

    public String J() {
        return this.q;
    }

    public int K() {
        return a("mspc", ((Integer) ((a3) this).a.a(g3.D7)).intValue());
    }

    public JSONObject L() {
        v4 v4Var = ((a3) this).h;
        return v4Var != null ? (JSONObject) v4Var.a(new hc()) : a("publisher_extra_info", new JSONObject());
    }

    public JSONObject N() {
        v4 v4Var = ((a3) this).h;
        return v4Var != null ? (JSONObject) v4Var.a(new lc()) : a("revenue_parameters", new JSONObject());
    }

    public String O() {
        return b("event_id", "");
    }

    public String P() {
        return a("third_party_ad_placement_id", null);
    }

    public List Q() {
        return b("mwf_info_urls");
    }

    public boolean U() {
        com.applovin.impl.mediation.h hVar = this.m;
        return hVar != null && hVar.k() && this.m.j();
    }

    public boolean V() {
        return a("only_load_when_initialized", Boolean.FALSE).booleanValue();
    }

    public boolean W() {
        return a("prefer_load_when_initialized", Boolean.TRUE).booleanValue();
    }

    public Boolean Z() {
        return a("destroy_on_ui_thread", null);
    }

    public Boolean a0() {
        return a("load_on_ui_thread", null);
    }

    public Boolean b0() {
        return a("show_on_ui_thread", null);
    }

    public String getAdReviewCreativeId() {
        return this.r;
    }

    public String getAdValue(String str, String str2) {
        JSONObject jSONObjectX = x();
        if (jSONObjectX.has(str)) {
            return JsonUtils.getString(jSONObjectX, str, str2);
        }
        Bundle bundleL = l();
        if (bundleL.containsKey(str)) {
            return bundleL.getString(str);
        }
        JSONObject jSONObjectL = L();
        return jSONObjectL.has(str) ? JsonUtils.getString(jSONObjectL, str, str2) : a(str, str2);
    }

    public String getCreativeId() {
        return a("creative_id", null);
    }

    public String getDspId() {
        return a("dsp_id", null);
    }

    public String getDspName() {
        return a("dsp_name", null);
    }

    public MaxAdFormat getFormat() {
        return MaxAdFormat.formatFromString(a("ad_format", b("ad_format", null)));
    }

    public MaxNativeAd getNativeAd() {
        com.applovin.impl.mediation.h hVar = this.m;
        if (hVar != null) {
            return hVar.e();
        }
        return null;
    }

    public String getNetworkName() {
        return a("network_name", "");
    }

    public long getRequestLatencyMillis() {
        return this.p;
    }

    public double getRevenue() {
        if (!((Boolean) ((a3) this).a.a(g3.I7)).booleanValue() || !getFormat().isFullscreenAd() || u().get()) {
            v4 v4Var = ((a3) this).h;
            return v4Var != null ? ((Double) v4Var.a(new jc())).doubleValue() : JsonUtils.getDouble(a("revenue_parameters", null), "revenue", -1.0d);
        }
        ((a3) this).a.O();
        if (!com.applovin.impl.sdk.o.a()) {
            return 0.0d;
        }
        ((a3) this).a.O().b("MediatedAd", "Attempting to retrieve revenue when not available yet");
        return 0.0d;
    }

    public String getRevenuePrecision() {
        v4 v4Var = ((a3) this).h;
        return v4Var != null ? (String) v4Var.a(new kc()) : JsonUtils.getString(a("revenue_parameters", null), "precision", "");
    }

    public AppLovinSdkUtils.Size getSize() {
        int iA = a("ad_width", -3);
        int iA2 = a("ad_height", -3);
        return (iA == -3 || iA2 == -3) ? getFormat().getSize() : new AppLovinSdkUtils.Size(iA, iA2);
    }

    public MaxAdWaterfallInfo getWaterfall() {
        return this.o;
    }

    public void h(String str) {
        this.r = str;
    }

    public void i(String str) {
        this.q = str;
    }

    public String toString() {
        return "MediatedAd{thirdPartyAdPlacementId=" + P() + ", adUnitId=" + getAdUnitId() + ", format=" + getFormat().getLabel() + ", networkName='" + getNetworkName() + "'}";
    }

    public String z() {
        return this.n;
    }

    public q2(Map map, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.mediation.h hVar, com.applovin.impl.sdk.k kVar) {
        String strB;
        super(map, jSONObject, jSONObject2, kVar);
        this.k = new AtomicBoolean();
        this.l = new AtomicBoolean();
        this.m = hVar;
        if (hVar != null) {
            strB = hVar.b();
        } else {
            strB = null;
        }
        this.n = strB;
    }

    public long D() {
        return a("bid_expiration_ms", BundleUtils.getLong("bid_expiration_ms", -1L, l()));
    }

    public long G() {
        if (I() > 0) {
            return H() - I();
        }
        return -1L;
    }

    public String M() {
        return JsonUtils.getString(N(), "revenue_event", "");
    }

    public String R() {
        return b("waterfall_name", "");
    }

    public String S() {
        return b("waterfall_test_name", "");
    }

    public boolean T() {
        return StringUtils.isValidString(E());
    }

    public void X() {
        c("load_completed_time_ms", SystemClock.elapsedRealtime());
    }

    public void Y() {
        c("load_started_time_ms", SystemClock.elapsedRealtime());
    }

    public String getNetworkPlacement() {
        return StringUtils.emptyIfNull(P());
    }

    public void a(MaxAdWaterfallInfo maxAdWaterfallInfo) {
        this.o = maxAdWaterfallInfo;
    }

    public void a(long j) {
        this.p = j;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject jSONObjectL = L();
        JsonUtils.putAll(jSONObjectL, jSONObject);
        a("publisher_extra_info", jSONObjectL);
    }

    public void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("creative_id") && !c("creative_id")) {
            c("creative_id", BundleUtils.getString("creative_id", bundle));
        }
        if (bundle.containsKey("ad_width") && !c("ad_width") && bundle.containsKey("ad_height") && !c("ad_height")) {
            int i = BundleUtils.getInt("ad_width", bundle);
            int i2 = BundleUtils.getInt("ad_height", bundle);
            c("ad_width", i);
            c("ad_height", i2);
        }
        if (bundle.containsKey("publisher_extra_info")) {
            a(BundleUtils.toJSONObject(bundle.getBundle("publisher_extra_info")));
        }
        if (bundle.containsKey("array_parameters")) {
            this.s = bundle.getBundle("array_parameters");
        }
    }
}
