package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import com.mbridge.msdk.out.MBBannerView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.ImpressionLog;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.MintegralCreativeInfo;
import com.safedk.android.analytics.brandsafety.n;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.k;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h extends d {
    private static Map<String, CreativeInfo> B = null;
    private static Map<String, CreativeInfo> C = null;
    private static Map<String, CreativeInfo> D = null;
    private static final String F = "com.applovin.mediation.adapters.MintegralMediationAdapter";
    private static final String G = "status";
    private static final int H = 1;
    private static final String I = "data";
    private static final String J = "ads";
    private static final String K = "id";
    private static final String L = "video_url";
    private static final String M = "image_url";
    private static final String N = "end_screen_url";
    private static final String O = "unit_id";
    private static final String P = "package_name";
    private static final String Q = "click_url";
    private static final String R = "cam_html";
    private static final String S = "http";
    private static final String T = "req_ext_data";
    private static final String U = "parent_id";
    private static final String V = "ad_tracking";
    private static final String W = "impression";
    private static final String X = "impression_url";
    private static final String Y = "only_impression_url";
    private static final String Z = "ad_type";
    private static final int aa = -1;
    private static final int ab = 287;
    private static final int ac = 94;
    private static final int ad = 296;
    private static final int ae = 295;
    private static final String af = "mof_template_url";
    private static final String ag = "mbridge_same_choice_one_layout";
    private static final String ah = "choose_from_two";
    private static final String ai = "multi_ad_mintegral_dsp";
    private static final String aj = "mof_data";
    private static final String ak = "crt_rid";
    private static final String al = "rks";
    private static final String am = "aks";
    private static final String an = "k";
    private static final String ao = "sdkId";
    private static final String ap = "webviewAddress";
    private static final String aq = "direction";
    private static final String ar = "recommendation-images";
    private static final String as = "recommendations";
    private static final String at = "url";
    private static final String au = "responseText";
    public static final String d = "{";
    public static final String e = "}";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f11f = "mbridge_order_layout_list";
    public static final String g = "a";
    public static final String h = "b";
    public static final String i = "c";
    public static final String j = "q";
    public static final String k = "r";
    public static final String l = "al";
    public static final String w = "csp";
    private static final String x = "MintegralDiscovery";
    private final Map<String, String> av;
    public static final String b = ".rayjump.com/openapi/ad";
    private static final String y = ".rayjump.com/load";
    private static final String z = "mtgglobals.com/load";
    public static final String c = "mtgglobals.com/openapi/ad/v3";
    private static final List<String> A = Arrays.asList(b, y, z, c, ".rayjump.com/openapi/moreoffer", "mtgglobals.com/openapi/moreoffer");
    private static final Set<String> E = new HashSet();

    static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        a() {
        }

        public String toString() {
            return (this.a != null ? this.a + " " : "") + (this.b != null ? this.b + " " : "") + (this.c != null ? this.c + " " : "") + (this.d != null ? this.d + " " : "") + (this.e != null ? this.e + " " : "");
        }
    }

    static class b {
        public String a;
        public HashSet<String> b = new HashSet<>();

        b() {
        }
    }

    private void j() {
        this.p.b(AdNetworkConfiguration.a, true);
        this.p.b(AdNetworkConfiguration.m, true);
        this.p.b(AdNetworkConfiguration.t, true);
        this.p.b(AdNetworkConfiguration.v, true);
        this.p.b(AdNetworkConfiguration.W, false);
        this.p.b(AdNetworkConfiguration.X, true);
        this.p.b(AdNetworkConfiguration.Y, true);
        this.p.b(AdNetworkConfiguration.ai, true);
        this.p.b(AdNetworkConfiguration.n, true);
        this.p.b(AdNetworkConfiguration.T, true);
        this.p.b(AdNetworkConfiguration.an, true);
    }

    private void l() {
        this.av.put("+", "X");
        this.av.put("/", "u");
        this.av.put("0", "i");
        this.av.put("1", "6");
        this.av.put("2", "1");
        this.av.put("3", an);
        this.av.put("4", "e");
        this.av.put("5", "V");
        this.av.put("6", "f");
        this.av.put("7", "G");
        this.av.put("8", k);
        this.av.put("9", "4");
        this.av.put("A", "z");
        this.av.put("B", "y");
        this.av.put("C", "/");
        this.av.put("D", "Y");
        this.av.put("E", "o");
        this.av.put("F", "2");
        this.av.put("G", "O");
        this.av.put("H", "Z");
        this.av.put("I", "8");
        this.av.put("J", "d");
        this.av.put("K", "9");
        this.av.put("L", g);
        this.av.put("M", "w");
        this.av.put("N", "Q");
        this.av.put("O", "7");
        this.av.put("P", "5");
        this.av.put("Q", "l");
        this.av.put("R", "I");
        this.av.put("S", "B");
        this.av.put("T", "0");
        this.av.put("U", "j");
        this.av.put("V", "U");
        this.av.put("W", "L");
        this.av.put("X", "v");
        this.av.put("Y", h);
        this.av.put("Z", "S");
        this.av.put(g, "D");
        this.av.put(h, "3");
        this.av.put(i, "F");
        this.av.put("d", "H");
        this.av.put("e", "x");
        this.av.put("f", "N");
        this.av.put("g", c.f6f);
        this.av.put("h", i);
        this.av.put("i", "M");
        this.av.put("j", "E");
        this.av.put(an, "W");
        this.av.put("l", "g");
        this.av.put("m", "+");
        this.av.put(c.f6f, "T");
        this.av.put("o", "C");
        this.av.put("p", "K");
        this.av.put(j, j);
        this.av.put(k, "m");
        this.av.put("s", "s");
        this.av.put("t", "h");
        this.av.put("u", "p");
        this.av.put("v", "A");
        this.av.put("w", "t");
        this.av.put("x", "R");
        this.av.put("y", "P");
        this.av.put("z", "J");
        this.av.put("=", "=");
    }

    private void m() {
        try {
            if (CreativeInfoManager.q) {
                B = new ConcurrentHashMap();
                C = new ConcurrentHashMap();
                D = new ConcurrentHashMap();
            } else {
                B = new PersistentConcurrentHashMap("MintegralDiscovery_kToCInfo");
                Logger.d(x, "generate collections - k to Ci info loaded, keyset=" + B.keySet());
                C = new PersistentConcurrentHashMap("MintegralDiscovery_adIdToCInfo");
                Logger.d(x, "generate collections - ad ID to Ci info loaded, keyset=" + C.keySet());
                D = new PersistentConcurrentHashMap("MintegralDiscovery_bannerRequestIdToCiMap");
                Logger.d(x, "generate collections - banner request ID to Co info loaded, keyset=" + D.keySet());
            }
        } catch (InvalidParameterException e2) {
            Logger.e(x, "generate collections - error initializing caching will not be available", e2);
        }
    }

    public h() {
        super("com.mintegral.msdk", x, false);
        this.av = new HashMap();
        j();
        l();
        m();
    }

    protected List<CreativeInfo> b(String str, String str2, Map<String, List<String>> map, c.a aVar) throws JSONException {
        JSONObject jSONObject;
        k.b(x, "generate info - started, url: " + str + ", buffer = " + str2 + ", maxParams = " + aVar);
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e2) {
            Logger.d(x, "generate info - not a valid JSON string: " + e2.getMessage());
            jSONObject = null;
        } catch (Throwable th) {
            Logger.d(x, "generate info - not a valid JSON string: " + th.getMessage(), th);
            jSONObject = null;
        }
        if (jSONObject == null) {
            Logger.d(x, "generate info - obj is null, skipping.");
            return null;
        }
        int i2 = jSONObject.getInt("status");
        if (i2 != 1) {
            Logger.d(x, "generate info - status is not okay, skipping. status= " + i2);
            return null;
        }
        if (!jSONObject.has("data")) {
            Logger.d(x, "generate info - JSON object does not contain a 'data' key. this is not s prefetch");
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        if (!e(jSONObject2)) {
            Logger.d(x, "generate info - invalid ad type= " + d(jSONObject2));
            return null;
        }
        if (c(jSONObject2)) {
            Logger.d(x, "generate info - data object is complementary prefetch");
            a(str, jSONObject2);
            return null;
        }
        List<CreativeInfo> listA = a(jSONObject2, (CreativeInfo) null);
        a(listA, jSONObject2);
        return listA;
    }

    private static void a(List<CreativeInfo> list, JSONObject jSONObject) {
        for (CreativeInfo creativeInfo : list) {
            if (creativeInfo instanceof MintegralCreativeInfo) {
                MintegralCreativeInfo mintegralCreativeInfo = (MintegralCreativeInfo) creativeInfo;
                String strI = mintegralCreativeInfo.I();
                if (strI != null && strI.equals(BrandSafetyEvent.AdFormatType.c.toString())) {
                    String strB = b(jSONObject);
                    boolean z2 = false;
                    if (strB != null) {
                        mintegralCreativeInfo.a(strB);
                        D.put(strB, mintegralCreativeInfo);
                        Logger.d(x, "save creative info - banner/MREC CI saved to bannerRequestIdToCiMap using request ID= " + strB + ", new map size= " + D.size());
                        z2 = true;
                    }
                    String strA = a(jSONObject);
                    if (strA != null) {
                        mintegralCreativeInfo.H(strA);
                        D.put(strA, creativeInfo);
                        Logger.d(x, "save creative info - banner/MREC CI saved to bannerRequestIdToCiMap using onlyImpressionUrlIdentifier= " + strA + ", new map size= " + D.size());
                        z2 = true;
                    }
                    if (!z2) {
                        Logger.d(x, "save creative info - banner/MREC could NOT be saved! ci id= " + mintegralCreativeInfo.L());
                    }
                } else {
                    Logger.d(x, "save creative info - adding interstitial CI, ID: " + creativeInfo.L() + ", new map size= " + D.size());
                    C.put(creativeInfo.L(), creativeInfo);
                }
                B.put(mintegralCreativeInfo.aj(), creativeInfo);
                Logger.d(x, "save creative info - adding CI to k map, key: " + mintegralCreativeInfo.aj() + ", new map size: " + B.size());
            }
        }
    }

    private static String a(JSONObject jSONObject) {
        String strC = null;
        if (jSONObject.has(Y)) {
            try {
                strC = k.c(jSONObject.getString(Y), an);
            } catch (JSONException e2) {
                Logger.d(x, "get onlyImpressionUrl identifier from prefetch - exception= " + e2);
            }
        }
        Logger.d(x, "get onlyImpressionUrl identifier from prefetch - only impression url identifier= " + strC);
        return strC;
    }

    private static String b(JSONObject jSONObject) {
        String strOptString = null;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(T);
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString(U);
        }
        Logger.d(x, "get requestId from prefetch - request id= " + strOptString);
        return strOptString;
    }

    private List<CreativeInfo> a(JSONObject jSONObject, CreativeInfo creativeInfo) {
        String strI;
        BrandSafetyUtils.AdType adTypeK;
        Logger.d(x, "generate CI - started");
        ArrayList arrayList = new ArrayList();
        Map<String, String> mapI = i(jSONObject);
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(J);
            Logger.d(x, "generate CI - ads size= " + jSONArray.length());
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                Logger.d(x, "generate CI - Looping over ad index= " + i2);
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                Map<String, String> mapH = h(jSONObject2.optJSONObject(am));
                a aVarB = b(jSONObject2, mapI, mapH);
                String strA = a(aVarB);
                Logger.d(x, "generate CI - adId= " + strA);
                if (creativeInfo == null) {
                    Pair<String, BrandSafetyUtils.AdType> pairF = f(jSONObject);
                    String str = (String) pairF.first;
                    adTypeK = (BrandSafetyUtils.AdType) pairF.second;
                    strI = str;
                } else {
                    strI = creativeInfo.I();
                    adTypeK = creativeInfo.K();
                }
                Logger.d(x, "generate CI - adFormat= " + strI + " BrandSafety adType= " + adTypeK);
                String string = jSONObject2.getString(K);
                Logger.d(x, "generate CI - creativeId= " + string);
                String strA2 = a(jSONObject2, mapI, mapH);
                Logger.d(x, "generate CI - clickUrl= " + strA2);
                String strS = s(jSONObject2.getString(L));
                Logger.d(x, "generate CI - videoUrl= " + strS);
                String string2 = jSONObject2.getString(M);
                Logger.d(x, "generate CI - imageUrl= " + string2);
                String string3 = jSONObject.getString(N);
                Logger.d(x, "generate CI - endScreenUrl= " + string3);
                String strC = k.c(string3, O);
                Logger.d(x, "generate CI - placementId= " + strC);
                String strA3 = a(jSONObject, jSONArray, adTypeK);
                Logger.d(x, "generate CI - downstreamStruct= " + strA3);
                String string4 = jSONObject2.getString(P);
                Logger.d(x, "generate CI - packageName= " + string4);
                MintegralCreativeInfo mintegralCreativeInfo = new MintegralCreativeInfo(strA, adTypeK, string, strA2, strS, string2, strI, strC, this.t, strA3, false, string4);
                Logger.d(x, "generate CI - creativeInfo created= " + mintegralCreativeInfo);
                mintegralCreativeInfo.I(aVarB.a);
                Logger.d(x, "generate CI - setting creativeInfo k field= " + aVarB.a);
                if (creativeInfo != null) {
                    mintegralCreativeInfo.s(creativeInfo.Q());
                }
                a(mintegralCreativeInfo, jSONObject2, string2);
                arrayList.add(mintegralCreativeInfo);
                a(mintegralCreativeInfo, adTypeK, jSONObject, jSONArray);
                a(mintegralCreativeInfo, jSONObject, i2);
                a(mintegralCreativeInfo, jSONObject2);
            }
        } catch (JSONException e2) {
            Logger.d(x, "generate CI - could not extract ads array, exception= " + e2);
        }
        return arrayList;
    }

    private void a(CreativeInfo creativeInfo, JSONObject jSONObject) {
        try {
            if (jSONObject.has(V)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(V);
                if (jSONObject2.has(W)) {
                    JSONArray jSONArray = jSONObject2.getJSONArray(W);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        creativeInfo.x(jSONArray.getString(i2));
                    }
                }
            }
        } catch (JSONException e2) {
            Logger.d(x, "add impression tracking URLs - could not extract impression urls, exception= " + e2);
        }
    }

    private void a(String str, JSONObject jSONObject) {
        Throwable th;
        CreativeInfo creativeInfoRemove;
        if (E.contains(str)) {
            Logger.d(x, "handle complementary prefetch - url already handled= " + str);
            return;
        }
        Logger.d(x, "handle complementary prefetch - started, url= " + str);
        CreativeInfo creativeInfoD = null;
        try {
            String strC = k.c(str, aj);
            Logger.d(x, "handle complementary prefetch - " + strC);
            if (strC != null) {
                String string = new JSONObject(strC).getString(ak);
                Logger.d(x, "handle complementary prefetch - recommendation request ID= " + string);
                if (!TextUtils.isEmpty(string) && (creativeInfoRemove = B.remove(string)) != null) {
                    try {
                        Logger.d(x, "handle complementary prefetch - ci found by request ID= " + creativeInfoRemove);
                        if (g(jSONObject)) {
                            Logger.d(x, "handle complementary prefetch - ads data is recommendation, calling handleRecommendationsPrefetch");
                            creativeInfoD = c(creativeInfoRemove, jSONObject);
                        } else if (creativeInfoRemove.K() == BrandSafetyUtils.AdType.a) {
                            Logger.d(x, "handle complementary prefetch - ads data is two or less, ad type is fullscreen, calling handleRecommendationsPrefetch");
                            creativeInfoD = d(creativeInfoRemove, jSONObject);
                        } else {
                            Logger.d(x, "handle complementary prefetch - ads data is second (multi) ad, calling handleSecondMultiAd");
                            b(creativeInfoRemove, jSONObject);
                            creativeInfoD = creativeInfoRemove;
                        }
                        E.add(str);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        creativeInfoD = creativeInfoRemove;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        Logger.d(x, "handle complementary prefetch - exception= " + th.getMessage(), th);
        if (creativeInfoD != null) {
            creativeInfoD.u("rec_ex(" + k.e() + "):" + th.getMessage() + "|");
        }
    }

    private static void c(CreativeInfo creativeInfo) {
        String strH = creativeInfo.h();
        if (strH != null) {
            creativeInfo.c(strH.replace("/multiple_ads", ""));
        }
    }

    private List<CreativeInfo> g(String str, String str2) {
        Iterator it = SafeDK.getInstance().x().values().iterator();
        while (it.hasNext()) {
            List<CreativeInfo> listA = ((com.safedk.android.analytics.brandsafety.a) it.next()).a(str, str2);
            if (listA != null && !listA.isEmpty()) {
                return listA;
            }
        }
        return new ArrayList();
    }

    private void b(JSONObject jSONObject, String str, String str2) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(as);
            Logger.d(x, "handle dsp fullScreen recommendations - jsonArray= " + jSONArrayOptJSONArray);
            if (jSONArrayOptJSONArray != null) {
                List<CreativeInfo> listG = g(str, str2);
                Logger.d(x, "handle dsp fullScreen recommendations - found CIs= " + listG);
                for (CreativeInfo creativeInfo : listG) {
                    int i2 = 0;
                    while (true) {
                        int i3 = i2;
                        if (i3 < jSONArrayOptJSONArray.length()) {
                            String str3 = (String) jSONArrayOptJSONArray.get(i3);
                            Logger.d(x, "handle dsp fullScreen recommendations - removing image from webView resources: " + str3);
                            creativeInfo.G(str3);
                            i2 = i3 + 1;
                        }
                    }
                }
            }
        } catch (JSONException e2) {
            Logger.d(x, "handle dsp fullScreen recommendations - exception= " + e2);
        }
    }

    public void l(String str) {
        Logger.d(x, "handle dsp complementary prefetch - started. message= " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            Logger.d(x, "handle dsp complementary prefetch - jsonObject= " + jSONObject);
            String strOptString = jSONObject.optString(ao);
            Logger.d(x, "handle dsp complementary prefetch - sdk= " + strOptString);
            String strOptString2 = jSONObject.optString(ap);
            Logger.d(x, "handle dsp complementary prefetch - webViewAddress= " + strOptString2);
            if (!TextUtils.isEmpty(strOptString) && !strOptString.equals("com.mintegral.msdk") && !TextUtils.isEmpty(strOptString2)) {
                String string = jSONObject.getString(aq);
                Logger.d(x, "handle dsp complementary prefetch - direction= " + string);
                if (!TextUtils.isEmpty(string) && string.equals(ar)) {
                    Logger.d(x, "handle dsp complementary prefetch - full screen recommendations, calling handleDspFullScreenRecommendations");
                    b(jSONObject, strOptString, strOptString2);
                } else {
                    Logger.d(x, "handle dsp complementary prefetch - banner complementary, calling handleDspBannerComplementaryPrefetch");
                    a(jSONObject, strOptString, strOptString2);
                }
            }
        } catch (JSONException e2) {
            Logger.d(x, "handle dsp complementary prefetch - message is not a valid JSON. exception= " + e2);
        } catch (Exception e3) {
            Logger.d(x, "handle dsp complementary prefetch - encountered exception= " + e3);
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) {
        try {
            String strOptString = jSONObject.optString("url");
            Logger.d(x, "handle dsp banner complementary prefetch - url is dsp complementary url= " + strOptString);
            if (!TextUtils.isEmpty(strOptString) && (strOptString.contains(".rayjump.com/openapi/moreoffer") || strOptString.contains("mtgglobals.com/openapi/moreoffer"))) {
                String strOptString2 = jSONObject.optString(au);
                if (!TextUtils.isEmpty(strOptString2)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString2);
                    Logger.d(x, "handle dsp banner complementary prefetch - responsePrefetch= " + jSONObject2);
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                    Logger.d(x, "handle dsp banner complementary prefetch - adsData= " + jSONObjectOptJSONObject);
                    if (jSONObjectOptJSONObject != null) {
                        for (CreativeInfo creativeInfoC : g(str, str2)) {
                            if (g(jSONObjectOptJSONObject)) {
                                Logger.d(x, "handle dsp banner complementary prefetch - ads data is recommendation, calling handleRecommendationsPrefetch");
                                creativeInfoC = c(creativeInfoC, jSONObjectOptJSONObject);
                            } else {
                                Logger.d(x, "handle dsp banner complementary prefetch - ads data is second (multi) ad, calling handleSecondMultiAd");
                                b(creativeInfoC, jSONObjectOptJSONObject);
                            }
                            c(creativeInfoC);
                        }
                        return;
                    }
                    return;
                }
                Logger.d(x, "handle dsp banner complementary prefetch - adsData field is null or empty, returning. adsDataString= " + strOptString2);
                return;
            }
            Logger.d(x, "handle dsp banner complementary prefetch - sdk field is empty or is Mintegral sdk, returning. sdk= " + str);
        } catch (JSONException e2) {
            Logger.d(x, "handle dsp banner complementary prefetch - message is not a valid JSON. exception= " + e2);
        } catch (Exception e3) {
            Logger.d(x, "handle dsp banner complementary prefetch - encountered exception= " + e3);
        }
    }

    private void b(CreativeInfo creativeInfo, JSONObject jSONObject) {
        Logger.d(x, "handle second multi ad - started, firstCI= " + creativeInfo);
        Logger.d(x, "handle second multi ad - calling generateCI");
        List<CreativeInfo> listA = a(jSONObject, creativeInfo);
        if (!listA.isEmpty()) {
            Logger.d(x, "handle second multi ad - CIs generated= " + listA);
            creativeInfo.a("pr2", new ImpressionLog.a[0]);
            creativeInfo.ai();
            String str = ((creativeInfo.h() != null ? creativeInfo.h() : "") + (creativeInfo.Q().equals("com.mintegral.msdk") ? "/multi_ad" : ai)) + "/ad_count_" + (listA.size() + 1);
            creativeInfo.c(str);
            c(creativeInfo);
            Logger.d(x, "handle second multi ad - updating downstream struct of first CI to= " + str);
            BannerFinder bannerFinderZ = SafeDK.getInstance().z();
            Logger.d(x, "handle second multi ad - calling setMintegralMultiAdUuid");
            bannerFinderZ.a(creativeInfo);
            for (CreativeInfo creativeInfo2 : listA) {
                creativeInfo2.f(creativeInfo.m());
                creativeInfo2.b(new ArrayList(creativeInfo.q()));
                creativeInfo2.ai();
                creativeInfo2.c(creativeInfo.h());
                creativeInfo2.h(creativeInfo.F());
                creativeInfo2.b(creativeInfo.af(), creativeInfo.ae());
                creativeInfo2.s(creativeInfo.Q());
                k.b(x, "handle second multi ad - finished updating second CI, calling setCreativeInAdFinder. second CI= " + creativeInfo2);
                CreativeInfoManager.a(creativeInfo2, creativeInfo.V(), creativeInfo.U());
            }
            return;
        }
        Logger.d(x, "handle second multi ad - could not generate second CI");
    }

    private static CreativeInfo c(CreativeInfo creativeInfo, JSONObject jSONObject) {
        Logger.d(x, "handle recommendations prefetch - started");
        if (creativeInfo.Q().equals("com.mintegral.msdk")) {
            creativeInfo = d(creativeInfo);
        }
        ArrayList<b> arrayListJ = j(jSONObject);
        for (b bVar : arrayListJ) {
            creativeInfo.a(bVar.a, bVar.b);
            k.b(x, "handle recommendations prefetch - added recommendation= " + bVar.a + ", resource list= " + bVar.b);
        }
        creativeInfo.ay = true;
        creativeInfo.u("added_recs (" + k.e() + "):" + arrayListJ.size());
        return creativeInfo;
    }

    private static CreativeInfo d(CreativeInfo creativeInfo, JSONObject jSONObject) {
        Logger.d(x, "handle inter second prefetch - started");
        if (creativeInfo.Q().equals("com.mintegral.msdk")) {
            creativeInfo = d(creativeInfo);
        }
        for (b bVar : j(jSONObject)) {
            creativeInfo.a(bVar.a, new HashSet());
            k.b(x, "handle inter second prefetch - added recommendation= " + bVar.a);
        }
        creativeInfo.ay = true;
        String strH = creativeInfo.h() != null ? creativeInfo.h() : "";
        if (!strH.contains("/multiple_ads")) {
            creativeInfo.c(strH + "/multiple_ads");
        }
        return creativeInfo;
    }

    private static CreativeInfo d(CreativeInfo creativeInfo) {
        CreativeInfo creativeInfoI;
        n nVarK = SafeDK.getInstance().y().k(creativeInfo.Q());
        if (nVarK != null && (creativeInfoI = nVarK.i()) != null && creativeInfo != creativeInfoI && creativeInfo.L().equals(creativeInfoI.L())) {
            Logger.d(x, "get current displaying Ci - found currently displayed instance= " + creativeInfo);
            return creativeInfoI;
        }
        return creativeInfo;
    }

    private static void a(MintegralCreativeInfo mintegralCreativeInfo, JSONObject jSONObject, int i2) {
        ArrayList<b> arrayListJ;
        String strOptString = jSONObject.optString(af, null);
        if (!TextUtils.isEmpty(strOptString) && strOptString.contains(ag) && (arrayListJ = j(jSONObject)) != null && arrayListJ.size() == 2) {
            b bVar = arrayListJ.get(1 - i2);
            mintegralCreativeInfo.b(bVar.a, bVar.b);
            Logger.d(x, "add choose ad recommendations - updating creative info recommendations= " + bVar);
        }
    }

    private static void a(CreativeInfo creativeInfo, BrandSafetyUtils.AdType adType, JSONObject jSONObject, JSONArray jSONArray) {
        if (adType.equals(BrandSafetyUtils.AdType.a) && jSONArray.length() > 1) {
            String strOptString = jSONObject.optString(af);
            if (!TextUtils.isEmpty(strOptString)) {
                Logger.d(x, "set mof template url - adding mofTemplateYrl to debug info= " + strOptString);
                creativeInfo.u("mofTemplateUrl:" + strOptString);
            }
        }
    }

    private static boolean c(JSONObject jSONObject) {
        boolean z2 = d(jSONObject) == ae;
        Logger.d(x, "is complementary prefetch - returning= " + z2);
        return z2;
    }

    private static void a(CreativeInfo creativeInfo, JSONObject jSONObject, String str) {
        Logger.d(x, "extract and classify urls - started");
        ArrayList arrayListG = k.g(jSONObject.toString().replace("\\/", "/"));
        arrayListG.remove(q(str));
        Logger.d(x, "extract and classify urls - prefetchResourcesList= " + arrayListG);
        creativeInfo.b(arrayListG);
    }

    private String a(JSONObject jSONObject, Map<String, String> map, Map<String, String> map2) {
        Logger.d(x, "get click url - started");
        String strA = null;
        try {
            String string = jSONObject.getString(Q);
            Logger.d(x, "get click url - click url from ad object= " + string);
            if (string.isEmpty() && jSONObject.has(R)) {
                String strN = n(jSONObject.getString(R));
                if (strN != null) {
                    string = strN;
                }
                Logger.d(x, "get click url - click url from dsp ad= " + string);
            }
            if (string.contains(d) && string.contains(e)) {
                strA = a(map2, a(map, string));
                Logger.d(x, "get click url - click url after replacing place holders= " + strA);
                return strA;
            }
            return string;
        } catch (JSONException e2) {
            Logger.d(x, "get click url - exception while extracting click url. exception= " + e2);
            return strA;
        }
    }

    private static int d(JSONObject jSONObject) {
        return jSONObject.optInt(Z, aa);
    }

    private static boolean e(JSONObject jSONObject) {
        int iD = d(jSONObject);
        boolean z2 = iD == ab || iD == 94 || iD == ad || iD == ae;
        Logger.d(x, "is supported ad type - returning= " + z2);
        return z2;
    }

    private static String a(JSONObject jSONObject, JSONArray jSONArray, BrandSafetyUtils.AdType adType) {
        Logger.d(x, "generate downstream struct - started");
        String str = "";
        String strOptString = jSONObject.optString(af, null);
        if (!TextUtils.isEmpty(strOptString) && strOptString.contains(ag)) {
            str = "" + ah;
            Logger.d(x, "generate downstream struct - downstreamStruct added= choose_from_two");
        }
        if (b(jSONObject, jSONArray, adType)) {
            str = str + "/multiple_ads";
            Logger.d(x, "generate downstream struct - downstreamStruct added= /multiple_ads");
        }
        String str2 = str.isEmpty() ? null : "";
        Logger.d(x, "generate downstream struct - final downstreamStruct= " + str2);
        return str2;
    }

    private static boolean b(JSONObject jSONObject, JSONArray jSONArray, BrandSafetyUtils.AdType adType) {
        boolean z2 = false;
        if (adType != null) {
            try {
                if (adType.equals(BrandSafetyUtils.AdType.a) && jSONArray.length() > 1 && jSONObject.has(af) && jSONObject.getString(af).contains(f11f)) {
                    z2 = true;
                }
                Logger.d(x, "is inter multi - returning= " + z2);
            } catch (JSONException e2) {
                Logger.d(x, "is inter multi - exception while checking if ad is multi. exception= " + e2);
            }
        }
        return z2;
    }

    private static Pair<String, BrandSafetyUtils.AdType> f(JSONObject jSONObject) {
        BrandSafetyUtils.AdType adType;
        String string;
        Logger.d(x, "generate brandSafety ad type and format - started");
        int iD = d(jSONObject);
        if (iD == ab) {
            string = BrandSafetyEvent.AdFormatType.a.toString();
            adType = BrandSafetyUtils.AdType.a;
        } else {
            adType = null;
            string = null;
        }
        if (iD == 94) {
            string = BrandSafetyEvent.AdFormatType.b.toString();
            adType = BrandSafetyUtils.AdType.a;
        }
        if (iD == ad) {
            string = BrandSafetyEvent.AdFormatType.c.toString();
            adType = BrandSafetyUtils.AdType.c;
        }
        return new Pair<>(string, adType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo] */
    public CreativeInfo a(Object obj) {
        Throwable th;
        ?? ContainsKey;
        String str = null;
        Logger.d(x, "match info - started. ad instance= " + obj);
        if (obj == null) {
            Logger.d(x, "match info - ad instance is null, returning.");
            return null;
        }
        try {
            String str2 = (String) obj;
            k.b(x, "match info - ad instance: " + obj + ", banner CI to ID map: " + D.keySet() + ", k to C info: " + B.keySet());
            ContainsKey = D.containsKey(str2);
            try {
                if (ContainsKey != 0) {
                    CreativeInfo creativeInfoRemove = D.remove(str2);
                    str = x;
                    Logger.d(x, "match info -  CI MATCH FOUND! by request ID: " + str2 + ", CI: " + creativeInfoRemove.toString());
                    ContainsKey = creativeInfoRemove;
                } else if (B.containsKey(str2)) {
                    CreativeInfo creativeInfo = B.get(str2);
                    str = x;
                    Logger.d(x, "match info - CI MATCH FOUND! by AKS key " + str2 + ", CI: " + creativeInfo.toString());
                    ContainsKey = creativeInfo;
                } else {
                    Logger.d(x, "match info - cannot find CI for ad id= " + str2);
                    ContainsKey = 0;
                }
            } catch (Throwable th2) {
                th = th2;
                Logger.d(x, "match info - exception: ", th);
            }
        } catch (Throwable th3) {
            th = th3;
            ContainsKey = str;
        }
        return ContainsKey;
    }

    private static boolean g(JSONObject jSONObject) {
        boolean z2 = false;
        if (jSONObject != null) {
            try {
                if (jSONObject.getJSONArray(J).length() > 2) {
                    z2 = true;
                }
            } catch (JSONException e2) {
            }
        }
        Logger.d(x, "is recommendations prefetch - returning= " + z2);
        return z2;
    }

    private String s(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < str.length(); i2++) {
            stringBuffer.append(this.av.get(str.substring(i2, i2 + 1)));
        }
        return new String(Base64.decode(stringBuffer.toString(), 0));
    }

    private static String a(a aVar) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(aVar.a)) {
            sb.append(aVar.a);
        }
        sb.append("|");
        if (!TextUtils.isEmpty(aVar.c)) {
            sb.append(aVar.c);
        }
        sb.append("|");
        if (!TextUtils.isEmpty(aVar.b)) {
            sb.append(aVar.b);
        }
        sb.append("|");
        if (!TextUtils.isEmpty(aVar.d)) {
            sb.append(aVar.d);
        }
        sb.append("|");
        if (!TextUtils.isEmpty(aVar.e)) {
            sb.append(aVar.e);
        }
        Logger.d(x, "generate ad id AKS - generated ad id = " + ((Object) sb));
        return sb.toString();
    }

    public static String r(String str) {
        a aVarT = t(str);
        String strA = null;
        if (aVarT != null) {
            strA = a(aVarT);
        }
        Logger.d(x, "generate ad id String - generated ad id= " + strA);
        return strA;
    }

    private static a b(JSONObject jSONObject, Map<String, String> map, Map<String, String> map2) {
        JSONException e2;
        a aVar;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(am);
            String string = jSONObject.has(X) ? jSONObject.getString(X) : null;
            Logger.d(x, "generate AKS from ad prefetch - impression url template: " + string);
            if (jSONObjectOptJSONObject != null) {
                aVar = new a();
                try {
                    if (jSONObjectOptJSONObject.has(an)) {
                        aVar.a = jSONObjectOptJSONObject.getString(an);
                    }
                    if (jSONObjectOptJSONObject.has(j)) {
                        aVar.c = jSONObjectOptJSONObject.getString(j);
                    }
                    if (jSONObjectOptJSONObject.has(k)) {
                        aVar.b = jSONObjectOptJSONObject.getString(k);
                    }
                    if (jSONObjectOptJSONObject.has(l)) {
                        aVar.d = jSONObjectOptJSONObject.getString(l);
                    }
                    if (jSONObjectOptJSONObject.has(w)) {
                        aVar.e = jSONObjectOptJSONObject.getString(w);
                        return aVar;
                    }
                    return aVar;
                } catch (JSONException e3) {
                    e2 = e3;
                    Logger.d(x, "generate AKS from ad prefetch - exception while generating AKS from ad data. exception= " + e2);
                    return aVar;
                }
            }
            if (string.contains(d) && string.contains(e)) {
                string = a(map2, a(map, string));
            }
            return t(string);
        } catch (JSONException e4) {
            e2 = e4;
            aVar = null;
        }
    }

    private static Map<String, String> h(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            try {
                if (jSONObject.has(an)) {
                    map.put(an, jSONObject.getString(an));
                }
                if (jSONObject.has(j)) {
                    map.put(j, jSONObject.getString(j));
                }
                if (jSONObject.has(k)) {
                    map.put(k, jSONObject.getString(k));
                }
                if (jSONObject.has(l)) {
                    map.put(l, jSONObject.getString(l));
                }
                if (jSONObject.has(w)) {
                    map.put(w, jSONObject.getString(w));
                }
            } catch (JSONException e2) {
                Logger.d(x, "generate ad level place holders map - exception while generating adLevelPlaceHoldersMap. exception= " + e2);
            }
        }
        return map;
    }

    private static Map<String, String> i(JSONObject jSONObject) {
        Map<String, String> map = new HashMap<>();
        try {
            if (jSONObject.has(al)) {
                map = com.safedk.android.utils.d.a(jSONObject.getJSONObject(al));
                if (jSONObject.has(g)) {
                    map.put(g, jSONObject.getString(g));
                }
                if (jSONObject.has(h)) {
                    map.put(h, jSONObject.getString(h));
                }
                if (jSONObject.has(i)) {
                    map.put(i, jSONObject.getString(i));
                }
            }
        } catch (JSONException e2) {
            Logger.d(x, "generate prefetch level place holders map - exception while generating prefetchLevelPlaceHoldersMap. exception= " + e2);
        }
        return map;
    }

    private static a t(String str) {
        try {
            a aVar = new a();
            Map mapB = k.b(str, false);
            aVar.a = (String) mapB.get(an);
            aVar.c = (String) mapB.get(j);
            aVar.b = (String) mapB.get(k);
            aVar.d = (String) mapB.get(l);
            aVar.e = (String) mapB.get(w);
            Logger.d(x, "generate AKS from impression url - generated AKS data= " + aVar);
            return aVar;
        } catch (Throwable th) {
            Logger.d(x, "generate AKS from impression url - exception while generating AKS from url " + str + ",  exception= " + th.getMessage());
            return null;
        }
    }

    private static String a(Map<String, String> map, String str) {
        for (String str2 : map.keySet()) {
            str = str.replace(d + str2 + e, map.get(str2));
        }
        return str;
    }

    private static ArrayList<b> j(JSONObject jSONObject) {
        ArrayList<b> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(J);
            Logger.d(x, "generate recommendations - number of recommendations= " + jSONArray.length());
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                b bVar = new b();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                bVar.a = jSONObject2.getString(P);
                bVar.b.addAll(k.g(jSONObject2.toString().replace("\\/", "/")));
                Logger.d(x, "generate recommendations - generating recommendation num " + i2 + ". packageName= " + bVar.a + ", resources= " + bVar.b);
                arrayList.add(bVar);
            }
        } catch (JSONException e2) {
            Logger.d(x, "generate recommendations - exception while generating recommendations. exception= " + e2);
        }
        return arrayList;
    }

    public static void a(CreativeInfo creativeInfo, String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        Logger.d(x, "handle dsp recommendations prefetch - started, url= " + str);
        Logger.d(x, "handle dsp recommendations prefetch - bufferValue= " + str2);
        if (creativeInfo != null && str != null && str2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject != null) {
                    if (jSONObject.getInt("status") == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && c(jSONObjectOptJSONObject)) {
                        Logger.d(x, "handle dsp recommendations prefetch - buffer is recommendations prefetch, calling handleRecommendationsPrefetch");
                        c(creativeInfo, jSONObjectOptJSONObject);
                    }
                } else {
                    Logger.d(x, "handle dsp recommendations prefetch - not a valid JSON string");
                }
            } catch (JSONException e2) {
                Logger.d(x, "handle dsp recommendations prefetch - not a valid JSON string, exception= ", e2);
            } catch (Throwable th) {
                Logger.d(x, "handle dsp recommendations prefetch - encountered exception, ", th);
            }
        }
    }

    public String b(Object obj) {
        int iIdentityHashCode = System.identityHashCode(obj);
        Logger.d(x, "get creative info after media player start call - player id= " + iIdentityHashCode);
        return c((String) null, String.valueOf(iIdentityHashCode));
    }

    public String c(String str, String str2) {
        Logger.d(x, "get ad id from resource - started, value: " + str + ", ad ID:" + str2);
        if (str2 != null && !str2.startsWith(S)) {
            CreativeInfo creativeInfoRemove = C.remove(str2);
            if (creativeInfoRemove != null) {
                k.b(x, "get ad id from resource - found ad ID: " + str2 + " CI: " + creativeInfoRemove);
                return creativeInfoRemove.L();
            }
            Logger.d(x, "get ad id from resource - missing ID: " + str2);
        }
        return null;
    }

    public String c(View view) {
        Logger.d(x, "get ad id from view - view class= " + view.getClass().getName());
        try {
            if (view instanceof MBBannerView) {
                MBBannerView mBBannerView = (MBBannerView) view;
                Logger.d(x, "get ad id from view - mbBannerView request ID is " + mBBannerView.getRequestId());
                return mBBannerView.getRequestId();
            }
            Logger.d(x, "get ad id from view - v is not of the expected type (actual is " + view.getClass().getName() + ")");
            return null;
        } catch (Throwable th) {
            Logger.d(x, "get ad id from view - exception= " + th.getMessage(), th);
        }
    }

    protected String a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    private static boolean u(String str) {
        boolean z2;
        Iterator<String> it = A.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                z2 = true;
                Logger.d(x, "should follow url - returning= " + z2 + ", url= " + str);
                return z2;
            }
        }
        z2 = false;
        Logger.d(x, "should follow url - returning= " + z2 + ", url= " + str);
        return z2;
    }

    protected boolean k(String str) {
        boolean zU = u(str);
        Logger.d(x, "should follow get url impl - returning= " + zU + ", url= " + str);
        return zU;
    }

    protected boolean b(String str, Bundle bundle) {
        boolean zU = u(str);
        Logger.d(x, "should follow input stream Iimpl - returning= " + zU + ", url= " + str);
        return zU;
    }

    public Set<String> c() {
        return new HashSet();
    }

    public String f() {
        return F;
    }

    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        Logger.d(x, "get webView resource matching method - returning= " + AdNetworkDiscovery.WebViewResourceMatchingMethod.c);
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.c;
    }

    public boolean e(String str) {
        Logger.d(x, "should ignore redirect url - ignoring redirect url: " + str);
        return false;
    }
}
