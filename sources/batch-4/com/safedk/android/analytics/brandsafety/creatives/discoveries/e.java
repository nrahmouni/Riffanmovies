package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.a;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.VastAdTagUri;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.InMobiCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import io.bidmachine.ads.networks.gam_dynamic.BuildConfig;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e extends d {
    private static final String A = "landingPageUrl";
    private static final String B = "markupType";
    private static final String C = "inmobiJson";
    private static final String D = "requestId";
    private static final String E = ".w.inmobi.com/c.asm/";
    private static final String F = "banner";
    private static final String G = "mrec";
    private static final String H = "com.applovin.mediation.adapters.InMobiMediationAdapter";
    private static final String I = "ads.inmobi.com/sdk";
    private static final String J = "client-request-id";
    private static final String K = "mk-ad-slot";
    private static final String L = "im-plid";
    private static final String M = "adtype";
    private static final String N = "creativeType";
    private static final String O = "metaInfo";
    private static final String P = "omsdkInfo";
    private static final String Q = "macros";
    private static final String R = "$PLACEMENT_DIMENSION";
    private static final String S = "content";
    private static final String T = "trackers";
    private static final String U = "title";
    private static final String V = "screenshots";
    private static final String W = "url";
    private static final String X = "icon";
    private static final String Y = "iconUrl";
    private static final String Z = "description";
    private static final String aa = "cta";
    private static final String ab = "ctaText";
    private static final String ac = "rating";
    private static final String ad = "star";
    private static final String ae = "impressionTrackers";
    private static final String af = "com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL";
    private static final String ag = "com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX";
    private static final float ah = 0.3f;
    private static final Map<String, VastAdTagUri> ai = new HashMap();
    private static final Map<String, CreativeInfo> aj = new ConcurrentHashMap();
    private static final Map<String, CreativeInfo> ak = new ConcurrentHashMap();
    private static final Map<String, CreativeInfo> al = new ConcurrentHashMap();
    private static final Map<String, CreativeInfo> am = new ConcurrentHashMap();
    private static final Map<String, String> an = new ConcurrentHashMap();
    public static final String b = "contextData";
    public static final String c = "advertisedContent";
    private static final String d = "InMobiDiscovery";
    private static final String e = "rootContainer";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f9f = "assetValue";
    private static final String g = "placementId";
    private static final String h = "ads";
    private static final String i = "adSets";
    private static final String j = "creativeId";
    private static final String k = "impressionId";
    private static final String l = "bidBundle";
    private static final String w = "pubContent";
    private static final String x = "passThroughJson";
    private static final String y = "adContent";
    private static final String z = "landingUrl";

    public e() {
        super("com.inmobi", d, false);
        this.p.b(AdNetworkConfiguration.a, true);
        this.p.b(AdNetworkConfiguration.c, false);
        this.p.b(AdNetworkConfiguration.d, true);
        this.p.b(AdNetworkConfiguration.e, true);
        this.p.b(AdNetworkConfiguration.n, true);
        this.p.b(AdNetworkConfiguration.T, true);
        this.p.b(AdNetworkConfiguration.X, true);
        this.p.b(AdNetworkConfiguration.Y, true);
        this.p.b(AdNetworkConfiguration.D, true);
        this.p.a(AdNetworkConfiguration.i, ah);
        this.p.b(AdNetworkConfiguration.j, true);
        this.p.b(AdNetworkConfiguration.k, true);
        this.p.b(AdNetworkConfiguration.m, true);
        this.p.b(AdNetworkConfiguration.t, true);
        this.p.b(AdNetworkConfiguration.s, true);
        this.p.b(AdNetworkConfiguration.I, true);
        this.p.b(AdNetworkConfiguration.R, true);
        this.p.b(AdNetworkConfiguration.S, true);
        this.p.b(AdNetworkConfiguration.ab, true);
        this.p.b(AdNetworkConfiguration.o, true);
    }

    protected List<CreativeInfo> b(String str, String str2, Map<String, List<String>> map, c.a aVar) {
        k.b(d, "generate info started, url: " + str + ", event id: " + (aVar == null ? "" : aVar.a) + ", buffer: " + str2);
        if (k.v(str2)) {
            if (s(str2)) {
                Logger.d(d, "generate info - InMobi prefetch");
                return c(str, str2, map, aVar);
            }
            return g(str, str2);
        }
        Logger.d(d, "generate info - InMobi pubContent, url: " + str);
        InMobiCreativeInfo inMobiCreativeInfo = (InMobiCreativeInfo) aj.remove(str);
        if (inMobiCreativeInfo != null) {
            return a(str, str2, inMobiCreativeInfo, "");
        }
        Logger.d(d, "generate info - not a valid JSON string");
        return new ArrayList();
    }

    private List<CreativeInfo> c(String str, String str2, Map<String, List<String>> map, c.a aVar) {
        String str3;
        JSONArray jSONArray;
        BrandSafetyUtils.AdType adTypeC;
        BrandSafetyUtils.AdType adTypeC2;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (!jSONObject.has(D) || (!jSONObject.has(i) && !jSONObject.has(h))) {
                Logger.d(d, "generate info - not a JSON prefetch");
                return arrayList;
            }
            if (jSONObject.getJSONArray(i).length() == 0) {
                Logger.d(d, "generate info - ad sets array is empty, skipping");
                return arrayList;
            }
            if (!jSONObject.has(D)) {
                str3 = null;
            } else {
                String string = jSONObject.getString(D);
                Logger.d(d, "generate info - request id: " + string);
                str3 = string;
            }
            String string2 = null;
            if (jSONObject.has(g)) {
                string2 = jSONObject.getString(g);
                Logger.d(d, "generate info - placement id: " + string2);
            }
            k.b(d, "generate info - url: " + str + " , Headers: " + (map != null ? map.toString() : BuildConfig.ADAPTER_SDK_VERSION_NAME) + ", buffer size: " + (str2 == null ? "0" : Integer.valueOf(str2.length())) + " , buffer: " + str2);
            JSONObject jSONObject2 = null;
            if (jSONObject.has(i)) {
                JSONArray jSONArray2 = jSONObject.getJSONArray(i);
                Logger.d(d, "generate info - ad sets : " + jSONArray2.length() + " items");
                if (jSONArray2.length() > 0) {
                    jSONObject2 = jSONArray2.getJSONObject(0);
                } else {
                    Logger.d(d, "generate info - ad sets element has no items");
                    return arrayList;
                }
            }
            if (jSONObject2 != null) {
                jSONArray = jSONObject2.getJSONArray(h);
            } else if (jSONObject.has(h) && (jSONObject.get(h) instanceof JSONArray)) {
                jSONArray = jSONObject.getJSONArray(h);
            } else {
                Logger.d(d, "generate info - ads element has no items or is not an array");
                return arrayList;
            }
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                String string3 = jSONObject3.getString(j);
                String string4 = jSONObject3.getString(k);
                Logger.d(d, "generate info - impression id: " + string4 + ", creative id: " + string3);
                String strOptString = null;
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject(b);
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString(c);
                }
                if (str3 != null && an.containsKey(string2)) {
                    String str4 = an.get(string2);
                    Logger.d(d, "generate info - placement id to ad type list contains ad type " + str4 + " for placement id " + string2);
                    if (str4.equals(F)) {
                        adTypeC2 = c(jSONObject3);
                        if (adTypeC2 == null) {
                            adTypeC2 = BrandSafetyUtils.AdType.c;
                        }
                    } else if (str4.equals(G)) {
                        adTypeC2 = BrandSafetyUtils.AdType.b;
                    } else {
                        adTypeC2 = BrandSafetyUtils.AdType.a;
                    }
                    adTypeC = adTypeC2;
                } else if (aVar != null && (aVar.b == BrandSafetyEvent.AdFormatType.c || aVar.b == BrandSafetyEvent.AdFormatType.d)) {
                    adTypeC = BrandSafetyUtils.AdType.c;
                } else if (aVar != null && aVar.b == BrandSafetyEvent.AdFormatType.e) {
                    adTypeC = BrandSafetyUtils.AdType.b;
                } else if (aVar != null && aVar.b == BrandSafetyEvent.AdFormatType.g) {
                    adTypeC = BrandSafetyUtils.AdType.d;
                } else {
                    adTypeC = c(jSONObject3);
                    if (adTypeC == null) {
                        adTypeC = BrandSafetyUtils.AdType.a;
                    }
                }
                Logger.d(d, "generate info - ad type: " + (adTypeC != null ? adTypeC.name() : BuildConfig.ADAPTER_SDK_VERSION_NAME));
                InMobiCreativeInfo inMobiCreativeInfo = new InMobiCreativeInfo(string4, string3, string2, this.t, adTypeC, jSONArray.length(), aVar == null ? null : aVar.b, aVar == null ? null : aVar.a, strOptString);
                boolean zA = a(jSONObject3);
                String string5 = jSONObject3.getString(w);
                String strL = l(string5);
                List<CreativeInfo> arrayList2 = new ArrayList<>();
                if (k.a(string5)) {
                    inMobiCreativeInfo.u("pubContentUrl=" + string5);
                    Logger.d(d, "generate info - adding pubContent URL to follow: " + string5);
                    aj.put(string5, inMobiCreativeInfo);
                    arrayList2.add(inMobiCreativeInfo);
                } else if (adTypeC == BrandSafetyUtils.AdType.d) {
                    String strA = a(inMobiCreativeInfo, jSONObject3, true);
                    if (strL != null) {
                        arrayList2 = a(str, strL, inMobiCreativeInfo, strA);
                    } else {
                        inMobiCreativeInfo.t(b(jSONObject3));
                    }
                    a(inMobiCreativeInfo, jSONObject3);
                    a(new JSONObject(string5), inMobiCreativeInfo);
                    String str5 = string3 + "_" + string4;
                    Logger.d(d, "generate info - adding native ci with creative id as key: " + str5);
                    ak.put(str5, inMobiCreativeInfo);
                } else if (zA && strL != null) {
                    k.b(d, "generate info - found native vast inside pubContent");
                    arrayList2 = a(str, strL, inMobiCreativeInfo, a(inMobiCreativeInfo, jSONObject3, false));
                } else if (zA) {
                    arrayList2 = a(str, string5, inMobiCreativeInfo, a(inMobiCreativeInfo, jSONObject3, false));
                    inMobiCreativeInfo.t(b(jSONObject3));
                    b(inMobiCreativeInfo, jSONObject3);
                    c(inMobiCreativeInfo, jSONObject3);
                } else if (strL != null) {
                    arrayList2 = a(str, strL, inMobiCreativeInfo, "");
                } else {
                    arrayList2 = a(str, string5, inMobiCreativeInfo, "");
                }
                if (adTypeC == BrandSafetyUtils.AdType.a) {
                    if (aVar == null) {
                        Logger.d(d, "generate info - adding interstitial ci with creative id as key (" + string3 + ")");
                        ak.put(string3, inMobiCreativeInfo);
                        k.b(d, "generate info - added interstitial CI. # of cis is " + ak.size() + ", impression id: " + string4 + ", creative id: " + string3 + ", CI: " + inMobiCreativeInfo.toString());
                    } else if (aVar.a != null && string2 != null) {
                        String str6 = string2 + "_" + aVar.a + "_com.inmobi";
                        Logger.d(d, "generate info - adding interstitial ci with complex key (" + str6 + ")");
                        ak.put(str6, inMobiCreativeInfo);
                        inMobiCreativeInfo.f(aVar.a);
                        k.b(d, "added interstitial CI. # of cis is " + ak.size() + ", impression id: " + string4 + ", complex key: " + str6 + ", CI: " + inMobiCreativeInfo.toString());
                    } else {
                        Logger.d(d, "generate info - placementId and/or eventId are missing, cannot process ci");
                    }
                } else if ((adTypeC == BrandSafetyUtils.AdType.c || adTypeC == BrandSafetyUtils.AdType.b) && string2 != null && aVar != null && aVar.a != null && inMobiCreativeInfo.b() == 1) {
                    String str7 = string2 + "_" + aVar.a + "_com.inmobi";
                    Logger.d(d, "adding banner ci with complex key (" + str7 + ")");
                    al.put(str7, inMobiCreativeInfo);
                    k.b(d, "added banner CI. # of cis is " + al.size() + ", impression id: " + string4 + ", adType = " + adTypeC + ", complex key: " + str7 + ", CI: " + inMobiCreativeInfo.toString());
                }
                Logger.d(d, "recent creative IDs array item added. Key = " + string3);
                if (arrayList2 != null && arrayList2.size() > 0) {
                    arrayList.addAll(arrayList2);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            Logger.e(d, "error: " + th.getMessage(), th);
        }
    }

    private static void a(JSONObject jSONObject, CreativeInfo creativeInfo) {
        String strOptString;
        String strOptString2;
        String str;
        String str2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(x);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(y);
        if (jSONObjectOptJSONObject != null) {
            strOptString3 = jSONObjectOptJSONObject.optString(U);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(V);
            String strOptString6 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("url") : null;
            String strOptString7 = jSONObjectOptJSONObject.optJSONObject(X) != null ? jSONObjectOptJSONObject.optString("url") : null;
            strOptString2 = jSONObjectOptJSONObject.optString(Z);
            strOptString = jSONObjectOptJSONObject.optString(aa);
            str = strOptString7;
            str2 = strOptString6;
        } else {
            strOptString = null;
            strOptString2 = null;
            str = null;
            str2 = null;
            strOptString3 = null;
        }
        if (jSONObjectOptJSONObject2 != null) {
            strOptString5 = TextUtils.isEmpty(strOptString3) ? jSONObjectOptJSONObject2.optString(U) : strOptString3;
            strOptString4 = TextUtils.isEmpty(str) ? jSONObjectOptJSONObject2.optString(Y) : str;
            String strOptString8 = TextUtils.isEmpty(strOptString2) ? jSONObjectOptJSONObject2.optString(Z) : strOptString2;
            strOptString = TextUtils.isEmpty(strOptString) ? jSONObjectOptJSONObject2.optString(ab) : strOptString;
            strOptString2 = strOptString8;
        } else {
            strOptString4 = str;
            strOptString5 = strOptString3;
        }
        if (!TextUtils.isEmpty(strOptString5)) {
            creativeInfo.B("title:" + strOptString5);
        }
        if (!TextUtils.isEmpty(str2)) {
            creativeInfo.B("mainImg:" + str2);
        }
        if (!TextUtils.isEmpty(strOptString4)) {
            creativeInfo.B("icon:" + strOptString4);
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            creativeInfo.B("body:" + strOptString2);
        }
        if (!TextUtils.isEmpty(strOptString)) {
            creativeInfo.B("cta:" + strOptString);
        }
    }

    private String l(String str) {
        String string = null;
        try {
            if (!k.v(str)) {
                Logger.d(d, "check vast format prefetch - pubContent is not a JSON");
            } else {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(e)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(e);
                    if (jSONObject2.has(f9f)) {
                        JSONArray jSONArray = jSONObject2.getJSONArray(f9f);
                        loop0: for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                            if (jSONObject3.has(f9f)) {
                                JSONArray jSONArray2 = jSONObject3.getJSONArray(f9f);
                                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                                    if ((jSONArray2.get(i3) instanceof String) && com.safedk.android.analytics.brandsafety.creatives.f.a(jSONArray2.getString(i3))) {
                                        Logger.d(d, "check vast format prefetch - found vast value inside");
                                        string = jSONArray2.getString(i3);
                                        break loop0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (JSONException e2) {
            Logger.d(d, "check vast format prefetch - exception occurred: " + e2.getMessage());
        }
        return string;
    }

    private void a(List<String> list, JSONArray jSONArray, boolean z2) {
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    if (z2) {
                        list.add(jSONArray.getJSONObject(i2).optString("url"));
                    } else {
                        list.add(jSONArray.getString(i2));
                    }
                } catch (JSONException e2) {
                }
            }
        }
    }

    private void a(InMobiCreativeInfo inMobiCreativeInfo, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(w);
        if (jSONObjectOptJSONObject != null) {
            a((List<String>) arrayList, jSONObjectOptJSONObject.optJSONArray(T), true);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(x);
            if (jSONObjectOptJSONObject2 != null) {
                a((List<String>) arrayList, jSONObjectOptJSONObject2.optJSONArray(ae), false);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(e);
            if (jSONObjectOptJSONObject3 != null) {
                a((List<String>) arrayList, jSONObjectOptJSONObject3.optJSONArray(T), true);
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(f9f);
                if (jSONObjectOptJSONObject4 != null) {
                    a((List<String>) arrayList, jSONObjectOptJSONObject4.optJSONArray(T), true);
                }
            }
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            inMobiCreativeInfo.w(it.next());
        }
    }

    private void b(InMobiCreativeInfo inMobiCreativeInfo, JSONObject jSONObject) {
        if (!jSONObject.has(w)) {
            Logger.d(d, "addDSPDomainURLs did not find pub_content");
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(w);
            if (!jSONObject2.has(T)) {
                Logger.d(d, "addDSPDomainURLs did not find trackers array");
                return;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject2.getJSONArray(T);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (jSONArray.getJSONObject(i2).has("url")) {
                    arrayList.add(jSONArray.getJSONObject(i2).getString("url"));
                }
            }
            inMobiCreativeInfo.b(arrayList);
        } catch (JSONException e2) {
            Logger.d(d, "addDSPDomainURLs not a native ad (" + e2.getMessage() + ")");
        }
    }

    private String a(InMobiCreativeInfo inMobiCreativeInfo, JSONObject jSONObject, boolean z2) {
        String str = z2 ? "" : "native_banner";
        try {
            String str2 = str + "/" + jSONObject.getString(B);
            if (!jSONObject.has(O)) {
                Logger.d(d, "set downstreamStruct failed because there is no metaInfo in ad object");
                return str2;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(O);
            if (!jSONObject2.has(N)) {
                Logger.d(d, "set downstreamStruct failed because there is no creativeType in metaInfo");
                return str2;
            }
            String str3 = str2 + "/" + jSONObject2.getString(N);
            inMobiCreativeInfo.c(str3);
            return str3;
        } catch (JSONException e2) {
            Logger.d(d, "set downstreamStruct - failed because of jsonException " + e2.getMessage());
            return str;
        }
    }

    private boolean a(JSONObject jSONObject, String str, CreativeInfo creativeInfo, String str2, boolean z2, boolean z3) {
        try {
            if (jSONObject.has(str2)) {
                if (z3) {
                    creativeInfo.A(jSONObject.getString(str2));
                } else {
                    creativeInfo.z(jSONObject.getString(str2));
                }
                return true;
            }
        } catch (JSONException e2) {
            Logger.d(d, "findInJSONAndAddText - exception happened during trying to retrieve key " + str2 + " form json element " + str);
        }
        if (z2) {
            Logger.d(d, "findInJSONAndAddText - did not find the key: " + str2 + " inside the json element: " + str);
        }
        return false;
    }

    private void c(InMobiCreativeInfo inMobiCreativeInfo, JSONObject jSONObject) {
        boolean zA;
        boolean zA2;
        boolean zA3;
        boolean z2 = false;
        boolean zA4 = false;
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(w);
            if (!jSONObject2.has(x)) {
                zA = false;
                zA2 = false;
                zA3 = false;
            } else {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(x);
                if (jSONObject3.has(V)) {
                    a(jSONObject3.getJSONObject(V), V, inMobiCreativeInfo, "url", true, false);
                }
                zA4 = jSONObject3.has(X) ? a(jSONObject3.getJSONObject(X), "icons", inMobiCreativeInfo, "url", false, false) : false;
                boolean zA5 = a(jSONObject3, x, inMobiCreativeInfo, U, false, true);
                zA3 = a(jSONObject3, x, inMobiCreativeInfo, Z, false, true);
                zA2 = a(jSONObject3, x, inMobiCreativeInfo, aa, false, true);
                zA = a(jSONObject3, x, inMobiCreativeInfo, ac, false, true);
                z2 = zA5;
            }
            if (jSONObject2.has(y)) {
                JSONObject jSONObject4 = jSONObject2.getJSONObject(y);
                a(jSONObject4, y, inMobiCreativeInfo, U, !z2, true);
                a(jSONObject4, y, inMobiCreativeInfo, Y, !zA4, false);
                a(jSONObject4, y, inMobiCreativeInfo, Z, !zA3, true);
                a(jSONObject4, y, inMobiCreativeInfo, ab, !zA2, true);
                a(jSONObject4, y, inMobiCreativeInfo, ac, !zA, true);
            }
        } catch (JSONException e2) {
            Logger.d(d, "extract native ad content - failed because of jsonException " + e2.getMessage());
        }
    }

    private boolean a(JSONObject jSONObject) {
        try {
            boolean z2 = jSONObject.has(B) && jSONObject.getString(B).equals(C);
            boolean z3 = jSONObject.has(w) && k.v(jSONObject.getString(w));
            boolean z4 = jSONObject.getJSONObject(w).has(y) && jSONObject.getJSONObject(w).getJSONObject(y).length() > 0;
            if (z2 && z3 && z4) {
                Logger.d(d, "is native ad - adObj is indeed an inmobi native ad");
                return true;
            }
        } catch (JSONException e2) {
            Logger.d(d, "isNativeAd not a native ad (" + e2.getMessage() + ")");
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004d */
    private String b(JSONObject jSONObject) {
        String str = null;
        if (!jSONObject.has(w)) {
            Logger.d(d, "getNativeAdClickUrl did not find pub_content");
        } else {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(w);
                if (jSONObject2.has(x)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(x);
                    if (jSONObject3.has(z)) {
                        String string = jSONObject3.getString(z);
                        Logger.d(d, "getNativeAdClickUrl returned " + string);
                        str = string;
                    } else {
                        String string2 = jSONObject2.getJSONObject(y).getString(A);
                        Logger.d(d, "getNativeAdClickUrl returned " + string2);
                        str = string2;
                    }
                } else {
                    String string3 = jSONObject2.getJSONObject(y).getString(A);
                    Logger.d(d, "getNativeAdClickUrl returned " + string3);
                    str = string3;
                }
            } catch (JSONException e2) {
                Logger.d(d, "getNativeAdClickUrl not a native ad (" + e2.getMessage() + ")");
            }
        }
        return str;
    }

    private BrandSafetyUtils.AdType c(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(O) || !jSONObject.getJSONObject(O).has(P)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(O).getJSONObject(P);
        if (!jSONObject2.has(Q)) {
            return null;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject(Q);
        if (!jSONObject3.has(R)) {
            return null;
        }
        String string = jSONObject3.getString(R);
        Logger.d(d, "generate info - placementDimension = " + string);
        if (!string.contains("X")) {
            return null;
        }
        String[] strArrSplit = string.split("X");
        int i2 = Integer.parseInt(strArrSplit[0]);
        int i3 = Integer.parseInt(strArrSplit[1]);
        if (i2 != 0 && i3 != 0 && k.a(i2, i3)) {
            BrandSafetyUtils.AdType adType = BrandSafetyUtils.AdType.c;
            Logger.d(d, "generate info - adtype set to BANNER : placementDimension is " + string);
            return adType;
        }
        if (i2 == 0 || i3 == 0 || !k.b(i2, i3)) {
            return null;
        }
        BrandSafetyUtils.AdType adType2 = BrandSafetyUtils.AdType.b;
        Logger.d(d, "generate info - adtype set to MREC : placementDimension is " + string);
        return adType2;
    }

    private List<CreativeInfo> a(String str, String str2, InMobiCreativeInfo inMobiCreativeInfo, String str3) {
        ArrayList<com.safedk.android.analytics.brandsafety.creatives.f.a> arrayListA;
        String strO;
        String strN;
        ArrayList arrayList = new ArrayList();
        if (str2 == null) {
            arrayList.add(inMobiCreativeInfo);
            return arrayList;
        }
        BrandSafetyUtils.AdType adTypeK = inMobiCreativeInfo.K();
        String strK = k.k(str2);
        if (!com.safedk.android.analytics.brandsafety.creatives.f.a(strK)) {
            arrayListA = null;
        } else {
            arrayListA = com.safedk.android.analytics.brandsafety.creatives.f.a(strK, true, "com.inmobi");
            k.b(d, "vast ad infos: " + (arrayListA != null ? arrayListA.toString() : BuildConfig.ADAPTER_SDK_VERSION_NAME));
        }
        if (arrayListA != null && arrayListA.size() > 0 && !str3.startsWith("vast")) {
            if (TextUtils.isEmpty(str3)) {
                str3 = "vast";
            } else {
                str3 = "vast/" + str3;
            }
        }
        Logger.d(d, "is prefetch multi ad? " + (inMobiCreativeInfo.b() > 1 || u(strK)));
        if (arrayListA == null || arrayListA.size() == 0) {
            Logger.d(d, "no vast info detected in prefetch");
            if (TextUtils.isEmpty(str3)) {
                str3 = "mraid";
                if (inMobiCreativeInfo.b() > 1) {
                    str3 = "mraid/ad_count_" + inMobiCreativeInfo.b();
                }
            }
            if (inMobiCreativeInfo.M() == null && (strN = n(strK)) != null) {
                inMobiCreativeInfo.t(strN);
            }
            if (inMobiCreativeInfo.o() == null && (strO = o(strK)) != null) {
                inMobiCreativeInfo.q(strO);
            }
            arrayList.add(inMobiCreativeInfo);
        } else if (arrayListA.size() == 1) {
            Logger.d(d, "prefetch has vast info");
            a(inMobiCreativeInfo, (com.safedk.android.analytics.brandsafety.creatives.f.a) arrayListA.get(0), str);
            if (inMobiCreativeInfo.b() > 1) {
                str3 = str3 + "/ad_count_" + inMobiCreativeInfo.b();
            }
            Logger.d(d, "downstream struct set to " + str3);
            inMobiCreativeInfo.c(true);
            arrayList.add(inMobiCreativeInfo);
        } else {
            Logger.d(d, "prefetch has multiple vast infos");
            str3 = str3 + "/ad_count_" + arrayListA.size() + "/multiple_ads";
            for (com.safedk.android.analytics.brandsafety.creatives.f.a aVar : arrayListA) {
                InMobiCreativeInfo inMobiCreativeInfoAj = inMobiCreativeInfo.aj();
                inMobiCreativeInfoAj.ai();
                a(inMobiCreativeInfoAj, aVar, str);
                inMobiCreativeInfo.c(true);
                arrayList.add(inMobiCreativeInfoAj);
            }
        }
        if (str3.endsWith("/")) {
            str3 = str3.substring(0, str3.length() - 1);
        }
        Logger.d(d, "downstream struct set to " + str3);
        if (inMobiCreativeInfo.h() == null || str3.contains(inMobiCreativeInfo.h())) {
            inMobiCreativeInfo.c(str3);
        }
        ArrayList<String> arrayListG = k.g(strK);
        try {
            arrayListG.addAll(k.g(str2));
        } catch (Exception e2) {
            Logger.d(d, "handlePubContent - could not extract urls from encoded pubContent: " + e2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((CreativeInfo) it.next()).b(arrayListG);
        }
        if (inMobiCreativeInfo.K() != BrandSafetyUtils.AdType.d && arrayListG.size() > 0) {
            for (String str4 : arrayListG) {
                if (str4.contains(E)) {
                    Logger.d(d, "adding " + adTypeK.name().toLowerCase() + " ci with url as key (" + str4 + ")");
                    am.put(str4, inMobiCreativeInfo);
                    k.b(d, "added " + adTypeK.name().toLowerCase() + " CI. # of cis is " + am.size() + ", impressionId: " + inMobiCreativeInfo.L() + ", prefetchResource: " + str4 + ", ci = " + inMobiCreativeInfo);
                }
            }
        }
        return arrayList;
    }

    private static List<String> a(CreativeInfo creativeInfo, String str) {
        Logger.d(d, "extracting urls");
        new ArrayList();
        ArrayList arrayListG = k.g(str);
        Logger.d(d, "prefetch resources list after impression beacons urls removal : " + arrayListG);
        creativeInfo.b(arrayListG);
        return arrayListG;
    }

    private List<CreativeInfo> g(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str2)) {
                Logger.d(d, "generate info - InMobi vast proxy prefetch. vast ad tag proxy urls to follow: " + ai.toString());
                CreativeInfo creativeInfo = null;
                if (ai.containsKey(str)) {
                    Logger.d(d, "vasts proxy redirect url found: " + str);
                    creativeInfo = (CreativeInfo) this.q.remove(ai.remove(str));
                }
                String strQ = q(str);
                Logger.d(d, "decodedUrl : " + strQ);
                if (creativeInfo == null && ai.containsKey(strQ)) {
                    Logger.d(d, "vasts proxy redirect url found: " + str);
                    creativeInfo = (CreativeInfo) this.q.remove(ai.remove(strQ));
                }
                if (creativeInfo != null) {
                    k.b(d, "found vast proxy url: " + str + ", ci: " + creativeInfo + ", content: " + str2);
                    a(creativeInfo, str, str2, true);
                    Logger.d(d, "vast processing was done in BaseDiscovery.");
                    arrayList.add(creativeInfo);
                    return arrayList;
                }
            } else {
                Logger.d(d, "generate info - buffer value cannot be empty, skipping.");
            }
        } catch (Throwable th) {
            Logger.e(d, "generate info exception: " + th.getMessage(), th);
        }
        return arrayList;
    }

    protected void a(String str, VastAdTagUri vastAdTagUri) {
        if (str != null) {
            String[] strArrSplit = str.split("://");
            if (strArrSplit.length == 2) {
                ai.put("http://vastproxy.brand.inmobi.com/g/" + strArrSplit[1], vastAdTagUri);
            }
        }
    }

    protected synchronized void a(VastAdTagUri vastAdTagUri) {
        if (vastAdTagUri != null) {
            Iterator<Map.Entry<String, VastAdTagUri>> it = ai.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, VastAdTagUri> next = it.next();
                if (next.getValue().equals(vastAdTagUri)) {
                    Logger.d(d, "remove vast ad tag proxy uri from url to follow list: " + next.getValue());
                    it.remove();
                }
            }
        }
    }

    public Set<String> c() {
        Set<String> setC = super.c();
        setC.add("$TS");
        return setC;
    }

    private static String r(String str) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONArray jSONArrayOptJSONArray2 = new JSONObject(str).optJSONArray(i);
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0 && (jSONArrayOptJSONArray = jSONArrayOptJSONArray2.getJSONObject(0).optJSONArray(h)) != null && jSONArrayOptJSONArray.length() > 0) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(0);
                String strOptString = jSONObject.optString(j);
                String strOptString2 = jSONObject.optString(k);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    String str2 = strOptString + "_" + strOptString2;
                    Logger.d(d, "get creative id json - found creative id= " + str2);
                    return str2;
                }
            }
        } catch (JSONException e2) {
            Logger.d(d, "get creative id json - exception: " + e2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x011f */
    public CreativeInfo a(Object obj) {
        String strR;
        try {
            Logger.d(d, "match info ad instance: " + obj);
            if (obj == null) {
                Logger.d(d, "match info ad instance is null");
                return null;
            }
            if (obj instanceof String) {
                String str = (String) obj;
                if (k.v(str)) {
                    strR = r(str);
                    if (TextUtils.isEmpty(strR)) {
                        strR = str;
                    } else {
                        Logger.d(d, "match info ad instance - updated ad instance key to= " + strR);
                    }
                } else {
                    strR = str;
                }
                k.b(d, "match info ad instance " + obj + ", interstitial CIs map=" + ak.toString());
                if (ak.containsKey(strR)) {
                    CreativeInfo creativeInfo = ak.get(strR);
                    Logger.d(d, "match info ad instance - CI MATCH FOUND! by key " + strR + ", ci = " + creativeInfo);
                    return creativeInfo;
                }
                k.b(d, "match info ad instance " + obj + ", banner CIs map: " + al.keySet());
                if (al.containsKey(strR)) {
                    CreativeInfo creativeInfo2 = al.get(strR);
                    Logger.d(d, "match info ad instance - CI MATCH FOUND! by key: " + strR + ", CI: " + creativeInfo2);
                    return creativeInfo2;
                }
                Logger.d(d, "match info ad instance - cannot find CI");
            }
            return null;
        } catch (Throwable th) {
            Logger.d(d, "exception in match info ad instance", th);
        }
    }

    private boolean s(String str) {
        return str.contains(D) && str.contains(g) && str.contains(i) && str.contains(j);
    }

    public boolean b(String str, Bundle bundle) {
        String strE = k.E(str);
        boolean zContainsKey = aj.containsKey(strE);
        if (zContainsKey && bundle != null) {
            bundle.putString("mime-type", "text/html");
            bundle.putString("encoding", "UTF-8");
        }
        VastAdTagUri vastAdTagUri = new VastAdTagUri(strE);
        boolean z2 = this.q.containsKey(vastAdTagUri) || com.safedk.android.analytics.brandsafety.creatives.f.c.contains(vastAdTagUri) || ai.containsKey(strE);
        if (strE.contains("action=skip-btn-clicked")) {
            Logger.d(d, "video skipped event identified: " + strE);
            CreativeInfoManager.onVideoCompleted("com.inmobi", null);
        }
        if (!strE.contains(I) && !zContainsKey && !z2) {
            return false;
        }
        Logger.d(d, "should follow input stream returned true for: " + strE);
        return true;
    }

    public String c(String str, String str2) {
        String strO = k.o(str2);
        Logger.d(d, "get ad id from resource started, resource: " + str2 + ", resource key: " + strO);
        if (!am.containsKey(strO)) {
            return null;
        }
        CreativeInfo creativeInfo = am.get(strO);
        k.b(d, "get ad id from resource - CI identified, # of CIs: " + am.size() + ", CI: " + creativeInfo.toString());
        return creativeInfo.L();
    }

    public boolean e(String str) {
        if (!str.contains(E)) {
            return false;
        }
        Logger.d(d, "should ignore redirect url - tracking url detected");
        return true;
    }

    public int c(String str) {
        return 0;
    }

    public void d(String str, String str2) {
    }

    public void a(FileInputStream fileInputStream, String str) {
    }

    public boolean a() {
        return false;
    }

    public void b(Object obj, Object obj2) {
    }

    public String b(Object obj) {
        return null;
    }

    public void a(FileInputStream fileInputStream, FileDescriptor fileDescriptor) {
    }

    protected String a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    protected boolean k(String str) {
        String strO = k.o(str);
        if (!(str.contains(I) || am.containsKey(strO))) {
            return false;
        }
        Logger.d(d, "should follow get url key: " + strO);
        return true;
    }

    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.c;
    }

    private String t(String str) {
        Map mapB;
        str = null;
        if (str != null && (mapB = k.b(str, false)) != null && mapB.size() > 0) {
            for (String str2 : mapB.values()) {
            }
        }
        return str2;
    }

    public void a(String str, String str2, String str3, String str4) {
        BrandSafetyEvent.AdFormatType adFormatType;
        CreativeInfo creativeInfo;
        if (str4.equals(BrandSafetyEvent.AdFormatType.f.name())) {
            Logger.d(d, "ignoring creative info details from Max, adFormat = " + str4 + ", creativeId = " + str2 + ", placementId = " + str);
            return;
        }
        if (str2 != null && str3 != null) {
            if (str4.equals("INTER")) {
                CreativeInfo creativeInfo2 = ak.get(str2);
                adFormatType = BrandSafetyEvent.AdFormatType.a;
                creativeInfo = creativeInfo2;
            } else if (str4.equals("REWARDED")) {
                CreativeInfo creativeInfo3 = ak.get(str2);
                adFormatType = BrandSafetyEvent.AdFormatType.b;
                creativeInfo = creativeInfo3;
            } else if (str4.equals("BANNER") || str4.equals("LEADER")) {
                CreativeInfo creativeInfo4 = al.get(str + "_" + str3 + "_com.inmobi");
                adFormatType = BrandSafetyEvent.AdFormatType.c;
                creativeInfo = creativeInfo4;
            } else if (str4.equals("MREC")) {
                CreativeInfo creativeInfo5 = al.get(str + "_" + str3 + "_com.inmobi");
                adFormatType = BrandSafetyEvent.AdFormatType.e;
                creativeInfo = creativeInfo5;
            } else {
                adFormatType = null;
                creativeInfo = null;
            }
            if (adFormatType != null && creativeInfo != null) {
                creativeInfo.p(adFormatType.name());
                Logger.d(d, "update CI details from Max, creative id: " + str2 + ", ID: " + creativeInfo.L() + ", placement id: " + creativeInfo.F() + ", ad format type: " + adFormatType);
            } else {
                Logger.d(d, "failed to update CI details from Max, creative id: " + str2 + ", ad format: " + str4 + ", ad format type: " + adFormatType + ", CI: " + creativeInfo);
            }
        }
    }

    public String f() {
        return H;
    }

    public boolean b(String str) {
        if (!str.contains(I)) {
            return false;
        }
        Logger.d(d, "should follow output stream returned true for url " + str);
        return true;
    }

    public String e(String str, String str2) {
        String strC;
        String strC2;
        Logger.d(d, "handle on request sent url: " + str + ", content: " + str2);
        String strC3 = k.c(str + "?" + str2, L);
        if (strC3 != null && (strC = k.c(str + "?" + str2, M)) != null) {
            if (strC.equals(F) && (strC2 = k.c(str + "?" + str2, K)) != null && strC2.contains("x")) {
                String[] strArrSplit = strC2.split("x");
                int i2 = Integer.parseInt(strArrSplit[0]);
                int i3 = Integer.parseInt(strArrSplit[1]);
                if (i2 != 0 && i3 != 0 && k.b(i2, i3)) {
                    strC = G;
                    Logger.d(d, "handle on request sent - adtype is MREC : mkAdSlot is " + strC2);
                }
            }
            Logger.d(d, "adding to placement id to ad type list - size: " + an.size() + ", placement id: " + strC3 + ", ad type: " + strC);
            an.put(strC3, strC);
            return null;
        }
        return null;
    }

    private boolean u(String str) {
        List listA = k.a(com.safedk.android.utils.f.J(), str);
        List listA2 = k.a(com.safedk.android.utils.f.I(), str);
        if (listA == null || listA.size() <= 1) {
            return listA2 != null && listA2.size() > 1;
        }
        return true;
    }

    private void b(CreativeInfo creativeInfo, String str) {
        List<String> listA = k.a(com.safedk.android.utils.f.H(), str);
        if (listA != null && listA.size() > 1) {
            for (String str2 : listA) {
                Logger.d(d, "adding vast clause " + str2 + " to ci debug info");
                creativeInfo.u(str2);
            }
        }
    }

    public List<String> g() {
        List<String> listG = super.g();
        listG.add(af);
        return listG;
    }

    public String a(Bundle bundle) {
        int i2;
        if (bundle == null || (i2 = bundle.getInt(ag)) <= 0) {
            return null;
        }
        String hexString = Integer.toHexString(i2);
        Logger.d(d, "found expanded ad webview address in intent extra: " + hexString);
        return hexString;
    }

    public void d(View view) {
        a(view, "onClick");
    }

    public void e(View view) {
        a(view, "onSource");
    }

    public static void a(View view, String str) {
        List listA;
        Logger.d(d, "redirect potential source: " + view);
        a aVarA = null;
        if (k.a(view.getWidth(), view.getHeight())) {
            aVarA = SafeDK.getInstance().a(BrandSafetyUtils.AdType.c);
        } else if (k.b(view.getWidth(), view.getHeight())) {
            aVarA = SafeDK.getInstance().a(BrandSafetyUtils.AdType.b);
        }
        if (aVarA != null && (listA = aVarA.a("com.inmobi", BrandSafetyUtils.a(view))) != null) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                ((CreativeInfo) it.next()).u("redirectPotentialSource=" + str + ",view=" + view);
            }
        }
    }

    public void i() {
        super.i();
        com.safedk.android.utils.e.a(ak, "InMobiDiscovery:creativeToIdMap", false);
        com.safedk.android.utils.e.a(al, "InMobiDiscovery:bannerCreativeToIdMap", false);
        com.safedk.android.utils.e.a(am, "InMobiDiscovery:creativeToUrlMap", false);
        com.safedk.android.utils.e.a(aj, "InMobiDiscovery:pubContentUrlsToFollow", false);
    }
}
