package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinAdSize;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.VastAdTagUri;
import com.safedk.android.analytics.brandsafety.creatives.infos.AppLovinCreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c extends d {
    private static final String A = "REWARD";
    private static final String B = "ad_type";
    private static final String C = "REGULAR";
    private static final String D = "VIDEOA";
    private static final String E = "zone_id";
    private static final String F = "event_id";
    private static final String G = "clcodes";
    private static final String H = "dsp_name";
    private static final String I = "is_js_tag_ad";
    private static final String J = "html";
    private static final String K = "html_template";
    private static final String L = "status";
    private static final String M = "ads";
    private static final String N = "click_url";
    private static final String O = "&listing=";
    private static final String P = "video";
    private static final String Q = "ad_id";
    private static final String R = "clcode";
    private static final String S = "bid_response";
    private static final String T = "creative_id";
    private static final String U = "adomain";
    private static final String V = "third_party_ad_placement_id";
    private static final String W = "xml";
    private static final String X = "stream_url";
    private static final String Y = "network_name";
    private static final String Z = "HOSTED_HTML_UNIVERSAL_VIDEO";
    private static final String aA = "ad_info";
    private static final String aB = "ad_unit_id";
    private static final String aC = "com.applovin.mediation.adapters.AppLovinMediationAdapter";
    private static final String aD = "name";
    private static final int aE = 200;
    private static String aG = null;
    private static final int aH = 15;
    private static final String aO = "&current_retry_attempt=";
    private static final String aP = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(message)}else{console.log(\"SafeDKWebApInterface log object missing\")}}catch(error){}};var addObservers=function(){try{var isContainerExpanded=false;var privacyElement=document.getElementById(\"al_bigAdInfo\");if(!privacyElement){privacyElement=document.getElementById(\"al_optout_container_expanded\");isContainerExpanded=true}if(!privacyElement&&document.getElementsByClassName(\"_background_3lacm_11\").length>0){privacyElement=document.getElementsByClassName(\"_background_3lacm_11\")[0]}if(privacyElement&&privacyElement.style){var displayState=privacyElement.style.display;var visibility=getComputedStyle(privacyElement).visibility;var isVisible=visibility==\"visible\";if(isContainerExpanded&&isVisible){isVisible=privacyElement.offsetWidth!=0&&privacyElement.offsetHeight!=0}if(displayState!=\"none\"&&displayState!=\"\"||isVisible){if(typeof window.SafeDKWebAppInterface.requestNoSampling===\"function\"){window.SafeDKWebAppInterface.requestNoSampling(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}else{if(privacyElement.safedkPrivacyDialogObserver!=true){privacyElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":var isVisible=getComputedStyle(mutation.target).visibility==\"visible\";if(mutation.target.id==\"al_optout_container_expanded\"){isVisible=mutation.target.offsetWidth!=0&&mutation.target.offsetHeight!=0}if(isVisible||getComputedStyle(mutation.target).display!=\"none\"&&displayState!=\"\"||getComputedStyle(mutation.target).display==\"block\"){if(typeof window.SafeDKWebAppInterface.requestNoSampling===\"function\"){window.SafeDKWebAppInterface.requestNoSampling(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"style\",\"class\"]};observer.observe(privacyElement,config)}catch(error){if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface SafeDKWebAppInterface object missing\")}}}}}}catch(error){if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface SafeDKWebAppInterface object missing\")}}};addObservers();try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];if(node&&node.nodeName!=\"#text\"){addObservers()}}})});var config={childList:true,subtree:true};observer.observe(document,config)}catch(error){if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface SafeDKWebAppInterface object missing\")}}})();\n";
    private static final String aQ = "{PLACEMENT}";
    private static final String aR = "(\\/)([A-Za-z0-9]{8}_)([^'\"\\?]*?['\"\\?])";
    private static final String aS = "(ad[-_A-Za-z_\\/]+[0-9]*[_\\/])(index\\.js)";
    private static final String aT = "(?:file|http[s]?):\\/{2,3}.*?([^\\/'\\\"\\?]*)(['\\\"\\?])";
    private static final String aU = "[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}";
    private static final String aV = "(<head>\\s*)(<script.*?</script>)";
    private static MessageDigest aY = null;
    private static final String aa = "HOSTED_HTML_UNIVERSAL_REWARD";
    private static final String ab = "HOSTED_HTML_UNIVERSAL";
    private static final String ac = "server_parameters";
    private static final String ad = "ortb_response";
    private static final String ae = "version";
    private static final String af = "value";
    private static final String ag = "native";
    private static final String ah = "link";
    private static final String ai = "assets";
    private static final String aj = "title";
    private static final String ak = "text";
    private static final String al = "img";
    private static final String am = "id";
    private static final String an = "type";
    private static final String ao = "url";
    private static final String ap = "w";
    private static final String aq = "h";
    private static final String ar = "video";
    private static final String as = "vasttag";
    private static final String at = "data";
    private static final String au = "fallback";
    private static final String av = "clicktrackers";
    private static final String aw = "imptrackers";
    private static final String ax = "eventtrackers";
    private static final String ay = "click_tracking_urls";
    private static final String az = "manual";
    public static final String b = "video";
    public static final String c = "playable";
    public static final String d = "template";
    public static final String e = "prod-a4.applovin.com/redirect";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f6f = "n";
    public static final String g = "applovin://com.applovin.sdk/adservice/expand_ad";
    public static final String i = "com.applovin.mediation.adapters.AppLovinMediationAdapter";
    public static final String j = "APPLOVIN_EXCHANGE";
    public static final String k = "APPLOVIN_NETWORK";
    private static final String y = "ad_size";
    private static final String z = "ad_format";
    private final ConcurrentHashMap<String, CreativeInfo> aK;
    private final ConcurrentHashMap<String, CreativeInfo> aL;
    private final Map<String, a> aM;
    private final LimitedConcurrentHashMap<String, String> aN;
    private static String w = "AppLovinDiscovery";
    private static String x = "json_v3!";
    public static final String[] h = {"applovin://com.applovin.sdk/webview_event"};
    private static final LimitedConcurrentHashMap<String, WeakReference<WebView>> aI = new LimitedConcurrentHashMap<>(15);
    private static final LimitedConcurrentHashMap<String, String> aJ = new LimitedConcurrentHashMap<>(15);
    private static final List<String> aW = Arrays.asList("a.applovin.com/4.0/ad", "a.applvn.com/4.0/ad", "a4.applovin.com/4.0/ad", "a4.applvn.com/4.0/ad");
    private static boolean aX = false;
    private static final String aF = "BANNER_NATIVE";
    public static List<String> l = Arrays.asList("BANNER_GRAPHIC_BLANK_UNIFIED", "BANNER_STOREKIT", aF, "BANNER_STOREASSETS");

    static {
        try {
            aY = MessageDigest.getInstance("SHA-256");
        } catch (Throwable th) {
        }
    }

    private static class b {
        private static final int a = 1;
        private static final int b = 2;
        private static final int c = 3;
        private static final int d = 4;
        private static final int e = 5;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f8f = 6;
        private static final int g = 7;
        private static final int h = 8;
        private static final int i = 1;
        private static final int j = 3;
        private static final int k = 1;
        private static final int l = 2;
        private static final int m = 12;
        private static final int n = -1;

        private b() {
        }
    }

    public static void j() {
        aX = true;
    }

    public c() {
        super("com.applovin", w, false);
        this.aK = new ConcurrentHashMap<>();
        this.aL = new ConcurrentHashMap<>();
        this.aM = new HashMap();
        this.aN = new LimitedConcurrentHashMap<>(15);
        aG = k.a();
        this.p.b(AdNetworkConfiguration.m, true);
        this.p.b(AdNetworkConfiguration.n, true);
        this.p.b(AdNetworkConfiguration.o, true);
        this.p.b(AdNetworkConfiguration.p, true);
        this.p.b(AdNetworkConfiguration.V, true);
        this.p.b(AdNetworkConfiguration.U, true);
        this.p.b(AdNetworkConfiguration.q, aP);
        this.p.b(AdNetworkConfiguration.e, true);
        this.p.b(AdNetworkConfiguration.a, true);
        this.p.b(AdNetworkConfiguration.T, true);
        this.p.b(AdNetworkConfiguration.X, true);
        this.p.b(AdNetworkConfiguration.Y, true);
        this.p.b(AdNetworkConfiguration.ae, true);
        this.p.b(AdNetworkConfiguration.af, j);
        this.p.b(AdNetworkConfiguration.ak, k);
        this.p.a(AdNetworkConfiguration.ag, 4800000L);
        this.p.a(AdNetworkConfiguration.ah, 4800000L);
        AsyncTask.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.discoveries.c.1
            @Override // java.lang.Runnable
            public void run() {
                com.safedk.android.analytics.brandsafety.creatives.f.b("<vast><ad id=\"stam\"></ad></vast>", false, "");
            }
        });
    }

    public List<CreativeInfo> a(String str, String str2, Map<String, List<String>> map, a aVar) {
        int iIndexOf = str.indexOf(aO);
        if (iIndexOf > -1) {
            str = str.substring(0, iIndexOf);
        }
        return super.a(str, str2, map, aVar);
    }

    public List<CreativeInfo> b(String str, String str2, Map<String, List<String>> map, a aVar) throws JSONException {
        String string;
        String str3;
        a aVar2;
        Logger.d(w, "generate info, url: " + str);
        ArrayList arrayList = new ArrayList();
        try {
            if (!k.t(str2)) {
                return new ArrayList();
            }
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject == null || !jSONObject.has(M)) {
                return new ArrayList();
            }
            JSONArray jSONArray = jSONObject.getJSONArray(M);
            if (jSONArray.length() != 0 && jSONObject.getInt("status") == 200) {
                String strOptString = jSONObject.optString(R);
                Logger.d(w, "adId = " + strOptString);
                if (TextUtils.isEmpty(strOptString) && !aX) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(G);
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        strOptString = jSONArrayOptJSONArray.getString(0);
                    } else {
                        String strOptString2 = jSONObject.optString(z, null);
                        String strOptString3 = jSONObject.optString(F);
                        if (strOptString2 != null) {
                            try {
                                aVar2 = new a(this, strOptString3, BrandSafetyEvent.AdFormatType.valueOf(strOptString2));
                            } catch (IllegalArgumentException e2) {
                                Logger.d(w, "generate info, Max prefetch parameters: unsupported ad format=" + strOptString2);
                                return null;
                            }
                        } else {
                            aVar2 = new a(strOptString3);
                        }
                        Logger.d(w, "generate info, Max prefetch parameters: eventId=" + aVar2.a + ", adFormat=" + aVar2.b);
                        a(str, map, jSONArray, aVar2);
                        return null;
                    }
                }
                BrandSafetyUtils.AdType adType = null;
                String strName = null;
                if (jSONObject.has(y)) {
                    String string2 = jSONObject.getString(y);
                    Logger.d(w, "generate info, json ad_size is " + string2);
                    if ("BANNER".equals(string2) || "LEADER".equals(string2)) {
                        strName = BrandSafetyEvent.AdFormatType.c.name();
                        adType = BrandSafetyUtils.AdType.c;
                    } else if ("MREC".equals(string2)) {
                        strName = BrandSafetyEvent.AdFormatType.e.name();
                        adType = BrandSafetyUtils.AdType.b;
                    } else if ("NATIVE".equals(string2)) {
                        strName = BrandSafetyEvent.AdFormatType.g.name();
                        adType = BrandSafetyUtils.AdType.d;
                    } else {
                        adType = BrandSafetyUtils.AdType.a;
                    }
                    Logger.d(w, "generate info, json ad_size : ad format = " + strName + ", ad type = " + adType.name() + ", ad_format = " + (jSONObject.has(z) ? jSONObject.get(z) : "NA"));
                } else {
                    if (jSONObject.has(z)) {
                        String string3 = jSONObject.getString(z);
                        Logger.d(w, "generate info, json ad_format is " + string3);
                        if (string3.equals("BANNER") || string3.equals("LEADER")) {
                            strName = BrandSafetyEvent.AdFormatType.c.name();
                            adType = BrandSafetyUtils.AdType.c;
                        } else if (string3.equals("MREC")) {
                            strName = BrandSafetyEvent.AdFormatType.e.name();
                            adType = BrandSafetyUtils.AdType.b;
                        } else if (string3.equals("NATIVE")) {
                            strName = BrandSafetyEvent.AdFormatType.g.name();
                            adType = BrandSafetyUtils.AdType.d;
                        } else if (string3.equals("INTER")) {
                            strName = BrandSafetyEvent.AdFormatType.a.name();
                            adType = BrandSafetyUtils.AdType.a;
                        } else if (string3.equals(A)) {
                            strName = BrandSafetyEvent.AdFormatType.b.name();
                            adType = BrandSafetyUtils.AdType.a;
                        } else if (string3.equals("APPOPEN")) {
                            strName = BrandSafetyEvent.AdFormatType.f.name();
                            adType = BrandSafetyUtils.AdType.a;
                        }
                        Logger.d(w, "generate info, prefetch parameters adFormat: " + strName);
                    } else {
                        Logger.d(w, "generate info, json ad_format has no value, setting ad type to default : INTERSTITIAL ");
                        adType = BrandSafetyUtils.AdType.a;
                    }
                    Logger.d(w, "generate info, json ad_format result : ad format = " + strName + " , ad type = " + adType.name());
                }
                if (!jSONObject.has(B)) {
                    string = null;
                } else {
                    string = jSONObject.getString(B);
                }
                String strA = a(jSONObject);
                Logger.d(w, "generate info, placementId = " + strA);
                String strOptString4 = jSONObject.optString(F, null);
                Logger.d(w, "generate info, eventId = " + strOptString4);
                if (aVar != null) {
                    Logger.d(w, "generate info, got MAX prefetch parameters: " + aVar);
                    strName = aVar.b.name();
                    str3 = aVar.a;
                } else {
                    a aVarRemove = this.aM.remove(strOptString);
                    if (aVarRemove != null) {
                        Logger.d(w, "generate info, find MAX prefetch parameters: " + aVarRemove);
                        str3 = aVarRemove.a;
                        if (strA == null || strA.isEmpty()) {
                            strA = aVarRemove.c;
                        }
                        if (aVarRemove.b != null) {
                            if (aVarRemove.b.name().equals("BANNER") || aVarRemove.b.name().equals("LEADER")) {
                                strName = BrandSafetyEvent.AdFormatType.c.name();
                                adType = BrandSafetyUtils.AdType.c;
                            } else if (aVarRemove.b.name().equals("MREC")) {
                                strName = BrandSafetyEvent.AdFormatType.e.name();
                                adType = BrandSafetyUtils.AdType.b;
                            } else if (aVarRemove.b.name().equals("NATIVE")) {
                                strName = BrandSafetyEvent.AdFormatType.g.name();
                                adType = BrandSafetyUtils.AdType.d;
                            } else if (aVarRemove.b.name().equals("INTER")) {
                                strName = BrandSafetyEvent.AdFormatType.a.name();
                                adType = BrandSafetyUtils.AdType.a;
                            } else if (aVarRemove.b.name().equals(A)) {
                                strName = BrandSafetyEvent.AdFormatType.b.name();
                                adType = BrandSafetyUtils.AdType.a;
                            } else if (aVarRemove.b.name().equals("APPOPEN")) {
                                strName = BrandSafetyEvent.AdFormatType.f.name();
                                adType = BrandSafetyUtils.AdType.a;
                            }
                        }
                        Logger.d(w, "generate info, MAX prefetch parameters adFormat: " + strName);
                    } else {
                        Logger.d(w, "generate info, no MAX prefetch parameters found for adId: " + strOptString + ", eventId: " + strOptString4);
                        return arrayList;
                    }
                }
                Logger.d(w, "generate info, adTypeJson = " + string);
                if (strName == null && string != null && string.equals(D)) {
                    strName = BrandSafetyEvent.AdFormatType.b.name();
                }
                Logger.d(w, "generate info, ad format = " + strName);
                String strOptString5 = jSONObject.optString(H);
                Logger.d(w, "generate info, dsp name = " + strOptString5);
                Logger.d(w, "generate info, network name = " + jSONObject.optString(Y));
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    k.b(w, "generate info, json object is " + jSONObject2.toString());
                    CreativeInfo creativeInfoA = null;
                    if (jSONObject2.has(J) || jSONObject2.has(K)) {
                        creativeInfoA = a(strOptString, adType, strName, strA, str3, strOptString5, jSONObject2, str);
                    } else if (jSONObject2.has(ad)) {
                        creativeInfoA = a(strOptString, adType, strName, strA, strOptString5, str3, jSONObject2);
                    }
                    if (creativeInfoA != null) {
                        if (aVar != null) {
                            if (aVar.e != null) {
                                creativeInfoA.g(aVar.e);
                                Logger.d(w, "generate info, setting adDomain : " + aVar.e);
                            }
                            if (aVar.f7f != null && creativeInfoA.K() == BrandSafetyUtils.AdType.d) {
                                String strH = creativeInfoA.h();
                                if (TextUtils.isEmpty(strH)) {
                                    creativeInfoA.c(aVar.f7f);
                                } else {
                                    creativeInfoA.c(strH + "/" + aVar.f7f);
                                }
                                Logger.d(w, "generate info, setting native template: " + aVar.f7f);
                            }
                        }
                        arrayList.add(creativeInfoA);
                        k.b(w, "generate info, added CI: " + creativeInfoA);
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            Logger.d(w, "generate info, exception parsing prefetch: " + th.getMessage(), th);
        }
        return arrayList;
    }

    private CreativeInfo a(String str, BrandSafetyUtils.AdType adType, String str2, String str3, String str4, String str5, JSONObject jSONObject, String str6) throws JSONException {
        String str7;
        String str8;
        String strOptString = jSONObject.optString(J);
        if (adType != BrandSafetyUtils.AdType.c && adType != BrandSafetyUtils.AdType.b) {
            str7 = null;
            str8 = null;
        } else {
            String strL = l(strOptString);
            String strA = a(com.safedk.android.utils.f.ar(), strOptString);
            k.b(w, "parse ad, prefetch bannerType = " + strA + ", html hash = " + strL + ", content = " + strOptString);
            str7 = strA;
            str8 = strL;
        }
        String strOptString2 = TextUtils.isEmpty(strOptString) ? jSONObject.optString(K) : strOptString;
        String strOptString3 = jSONObject.optString(N, null);
        if (strOptString3 != null && strOptString3.startsWith(O)) {
            Logger.d(w, "parse ad, clickUrl extraction from json is invalid, will be set to null. clickUrl= " + strOptString3);
            strOptString3 = null;
        }
        if (strOptString3 == null && !TextUtils.isEmpty(strOptString2)) {
            strOptString3 = n(strOptString2);
            if (strOptString3 == null) {
                strOptString3 = a(com.safedk.android.utils.f.at(), strOptString2);
            }
            if (strOptString3 == null) {
                strOptString3 = a(com.safedk.android.utils.f.as(), strOptString2);
            }
            if (strOptString3 == null) {
                strOptString3 = a(com.safedk.android.utils.f.al(), strOptString2);
            }
            if (strOptString3 == null) {
                strOptString3 = a(com.safedk.android.utils.f.ak(), strOptString2);
            }
            if (strOptString3 == null && str7 != null && l.contains(str7.trim().split(" ")[0])) {
                strOptString3 = a(com.safedk.android.utils.f.am(), strOptString2);
                Logger.d(w, "parse ad, clickUrl ad, " + str7 + " = " + strOptString3);
            }
            if (strOptString3 != null) {
                Logger.d(w, "parse ad, clickUrl extraction for DSP : " + strOptString3);
            }
        }
        if (strOptString3 == null && !TextUtils.isEmpty(strOptString2)) {
            Logger.d(w, "parse ad, click_url attempting extracting Mraid click url on html " + strOptString2);
            Matcher matcher = com.safedk.android.utils.f.aK().matcher(strOptString2);
            if (matcher.find() && matcher.group(2) != null) {
                try {
                    strOptString3 = matcher.group(2).replace("\\/", "/");
                    Logger.d(w, "parse ad, click_url extracting via Mraid click url regex : " + strOptString3);
                    if (strOptString3 != null) {
                        Logger.d(w, "parse ad, clickUrl extracting via Mraid click url regex returned : " + strOptString3);
                    }
                } catch (Throwable th) {
                    Logger.d(w, "Exception extracting Mraid click url : " + th.getMessage(), th);
                }
            }
        }
        String strO = o(strOptString2);
        String strOptString4 = jSONObject.optString(X);
        String strOptString5 = jSONObject.optString(b);
        if (strOptString5.isEmpty()) {
            strOptString5 = a(com.safedk.android.utils.f.an(), strOptString2);
        }
        boolean zHas = false;
        String strA2 = a(com.safedk.android.utils.f.ao(), strOptString2);
        if (strA2 != null && k.H(strA2)) {
            JSONObject jSONObject2 = new JSONObject(strA2);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(b);
            if (jSONObjectOptJSONObject != null && TextUtils.isEmpty(strOptString5)) {
                strOptString5 = jSONObjectOptJSONObject.optString("url");
            }
            zHas = jSONObject2.has(c);
            Logger.d(w, "parse ad, new template, video: " + strOptString5 + ", is playable? false");
        }
        String str9 = strOptString5;
        boolean z2 = (TextUtils.isEmpty(str9) && TextUtils.isEmpty(strOptString4)) ? false : true;
        String strA3 = a(com.safedk.android.utils.f.ar(), strOptString2);
        if (strA3 != null) {
            strA3 = strA3.trim() + "/";
        } else if (zHas) {
            strA3 = "playable/";
        }
        String strOptString6 = jSONObject.optString(Q);
        boolean zOptBoolean = false;
        if (jSONObject.has(Y) && jSONObject.getString(Y).equals("CUSTOM_NETWORK") && jSONObject.has(I)) {
            zOptBoolean = jSONObject.optBoolean(I);
            Logger.d(w, "parse ad, field is_js_tag_ad value is " + zOptBoolean);
        }
        AppLovinCreativeInfo appLovinCreativeInfo = new AppLovinCreativeInfo(adType, str, strOptString6, strOptString3, str9, str2, str3, aG, strA3, str5, str4, strO, z2, false, zOptBoolean);
        if (this.aN.containsKey(str6)) {
            String str10 = (String) this.aN.remove(str6);
            Logger.d(w, "parse ad - found ad unit id: " + str10 + ", urlToAdUnitId contains the key url: " + str6);
            appLovinCreativeInfo.e(str10);
        } else {
            k.b(w, "parse ad - urlToAdUnitId contains the key url: " + str6 + " the keys are: " + this.aN.keySet());
        }
        Logger.d(w, "parse ad, adding CI id: " + str + ", CI: " + appLovinCreativeInfo);
        if (adType.equals(BrandSafetyUtils.AdType.c) || adType.equals(BrandSafetyUtils.AdType.b)) {
            this.aK.put(str3 + "_" + str4 + "_com.applovin", appLovinCreativeInfo);
            if (str8 != null) {
                aJ.put(str, str8);
                this.aK.put(str8, appLovinCreativeInfo);
            }
        }
        String strOptString7 = jSONObject.optString(W);
        if (!TextUtils.isEmpty(strOptString7)) {
            a((CreativeInfo) appLovinCreativeInfo, str6, strOptString7, true);
        }
        appLovinCreativeInfo.b(k.g(strOptString2));
        if (!TextUtils.isEmpty(strOptString2)) {
            appLovinCreativeInfo.a(str.hashCode());
        }
        ArrayList<String> arrayListR = null;
        if (k.a(str6, aW) || (str7 != null && str7.contains(aF))) {
            arrayListR = r(strOptString2);
        }
        if (arrayListR != null && arrayListR.size() > 0) {
            for (String str11 : arrayListR) {
                Logger.d(w, "parse ad, json object text " + str11);
                appLovinCreativeInfo.A(str11);
            }
        }
        return appLovinCreativeInfo;
    }

    private String a(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(E)) {
            return "";
        }
        String string = jSONObject.getString(E);
        Logger.d(w, "generate info - found placement id in zone id - " + string);
        return string;
    }

    private CreativeInfo a(String str, BrandSafetyUtils.AdType adType, String str2, String str3, String str4, String str5, JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2 = jSONObject.optString(Q);
        JSONObject jSONObject2 = jSONObject.getJSONObject(ad);
        String strOptString3 = jSONObject2.optString("version");
        JSONObject jSONObject3 = jSONObject2.getJSONObject(af);
        Logger.d(w, "parse native ad, rendering native ad for oRTB version: " + strOptString3);
        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject(ag);
        if (jSONObjectOptJSONObject == null) {
            Logger.d(w, "parse native ad, no native object, continue...");
        } else {
            jSONObject3 = jSONObjectOptJSONObject;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(ah);
        JSONArray jSONArray = jSONObject3.getJSONArray(ai);
        ArrayList arrayList = new ArrayList();
        String str6 = null;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 >= jSONArray.length()) {
                break;
            }
            JSONObject jSONObject4 = jSONArray.getJSONObject(i3);
            if (jSONObject4.has(aj)) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject4.optJSONObject(aj);
                if (jSONObjectOptJSONObject3 != null) {
                    String strOptString4 = jSONObjectOptJSONObject3.optString(ak);
                    if (!strOptString4.isEmpty()) {
                        arrayList.add("title:" + strOptString4);
                        Logger.d(w, "parse native ad, processed title: " + strOptString4);
                    }
                }
            } else if (jSONObject4.has(ah)) {
                jSONObjectOptJSONObject2 = jSONObject4.optJSONObject(ah);
            } else if (jSONObject4.has(al)) {
                int iOptInt = jSONObject4.optInt(am, -1);
                JSONObject jSONObjectOptJSONObject4 = jSONObject4.optJSONObject(al);
                if (jSONObjectOptJSONObject4 != null) {
                    int iOptInt2 = jSONObjectOptJSONObject4.optInt(an, -1);
                    String strOptString5 = jSONObjectOptJSONObject4.optString("url");
                    if (!strOptString5.isEmpty()) {
                        if (3 == iOptInt || iOptInt2 == 1) {
                            arrayList.add("icon:" + strOptString5);
                            Logger.d(w, "parse native ad, processed icon URL: " + strOptString5);
                        } else if (2 == iOptInt || iOptInt2 == 3) {
                            arrayList.add("mainImg:" + strOptString5);
                            Logger.d(w, "parse native ad, processed main image URL: " + strOptString5);
                        } else {
                            Logger.d(w, "parse native ad, unrecognized image: " + jSONObject4);
                            int iOptInt3 = jSONObjectOptJSONObject4.optInt(ap, -1);
                            int iOptInt4 = jSONObjectOptJSONObject4.optInt(aq, -1);
                            if (iOptInt3 <= 0 || iOptInt4 <= 0) {
                                Logger.d(w, "parse native ad, skipping...");
                            } else if (iOptInt3 / iOptInt4 > 1.0d) {
                                Logger.d(w, "parse native ad, inferring main image from " + iOptInt3 + "x" + iOptInt4 + ", processed main image URL: " + strOptString5);
                                arrayList.add("mainImg:" + strOptString5);
                            } else {
                                Logger.d(w, "parse native ad, inferring icon image from " + iOptInt3 + "x" + iOptInt4 + ", processed icon URL: " + strOptString5);
                                arrayList.add("icon:" + strOptString5);
                            }
                        }
                    }
                }
            } else if (jSONObject4.has(b)) {
                JSONObject jSONObjectOptJSONObject5 = jSONObject4.optJSONObject(b);
                if (jSONObjectOptJSONObject5 != null) {
                    strOptString = jSONObjectOptJSONObject5.optString(as);
                    Logger.d(w, "parse native ad, processed VAST video: " + strOptString);
                } else {
                    strOptString = str6;
                }
                str6 = strOptString;
            } else if (jSONObject4.has("data")) {
                int iOptInt5 = jSONObject4.optInt(am, -1);
                JSONObject jSONObjectOptJSONObject6 = jSONObject4.optJSONObject("data");
                if (jSONObjectOptJSONObject6 != null) {
                    int iOptInt6 = jSONObjectOptJSONObject6.optInt(an, -1);
                    String strOptString6 = jSONObjectOptJSONObject6.optString(af);
                    if (!strOptString6.isEmpty()) {
                        if (iOptInt5 == 8 || iOptInt6 == 1) {
                            arrayList.add("advertiser:" + strOptString6);
                            Logger.d(w, "parse native ad, processed advertiser: " + strOptString6);
                        } else if (iOptInt5 == 4 || iOptInt6 == 2) {
                            arrayList.add("body:" + strOptString6);
                            Logger.d(w, "parse native ad, processed body: " + strOptString6);
                        } else if (iOptInt5 == 5 || iOptInt6 == 12) {
                            arrayList.add("cta:" + strOptString6);
                            Logger.d(w, "parse native ad, processed cta: " + strOptString6);
                        } else if (iOptInt5 == 6 || iOptInt6 == -1) {
                            arrayList.add("star:" + strOptString6);
                            Logger.d(w, "parse native ad, processed star rating: " + strOptString6);
                        } else {
                            Logger.d(w, "parse native ad, skipping unsupported data: " + jSONObject4);
                        }
                    }
                }
            } else {
                Logger.d(w, "parse native ad, unsupported asset object: " + jSONObject4);
            }
            i2 = i3 + 1;
        }
        String strOptString7 = null;
        ArrayList arrayList2 = new ArrayList();
        if (jSONObjectOptJSONObject2 != null) {
            strOptString7 = jSONObjectOptJSONObject2.optString("url");
            Logger.d(w, "parse native ad, processed click destination URL: " + strOptString7);
            Logger.d(w, "parse native ad, processed click destination backup URL: " + jSONObjectOptJSONObject2.optString(au));
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(av);
            if (jSONArrayOptJSONArray != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    arrayList2.add(jSONArrayOptJSONArray.optString(i4));
                }
                Logger.d(w, "parse native ad, processed click trackers: " + arrayList2);
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject3.optJSONArray(aw);
        if (jSONArrayOptJSONArray2 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i5));
            }
            Logger.d(w, "parse native ad, processed imp trackers: " + arrayList2);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject3.optJSONArray(ax);
        if (jSONArrayOptJSONArray3 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray3.length(); i6++) {
                if (jSONArrayOptJSONArray3.get(i6) instanceof JSONObject) {
                    JSONObject jSONObject5 = jSONArrayOptJSONArray3.getJSONObject(i6);
                    if (jSONObject5.has("url")) {
                        arrayList2.add(jSONObject5.getString("url"));
                    }
                } else {
                    arrayList2.add(jSONArrayOptJSONArray3.getString(i6));
                }
            }
            Logger.d(w, "parse native ad, processed event trackers: " + arrayList2);
        }
        if (jSONObject.has(ay)) {
            arrayList2.add(jSONObject.getString(ay));
            Logger.d(w, "parse native ad, processed click tracking URLs: " + arrayList2);
        }
        AppLovinCreativeInfo appLovinCreativeInfo = new AppLovinCreativeInfo(adType, str, strOptString2, strOptString7, null, str2, str3, aG, null, str4, str5, null, false, false, false);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            appLovinCreativeInfo.B((String) it.next());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            appLovinCreativeInfo.x((String) it2.next());
        }
        if (!TextUtils.isEmpty(str6)) {
            a((CreativeInfo) appLovinCreativeInfo, (String) null, str6, false);
            appLovinCreativeInfo.c("vast");
        }
        Logger.d(w, "parse native ad, new CI detected, ad ID: " + appLovinCreativeInfo.L() + ", event ID: " + appLovinCreativeInfo.m() + ", CI: " + appLovinCreativeInfo);
        this.aL.put(str, appLovinCreativeInfo);
        return appLovinCreativeInfo;
    }

    private String l(String str) {
        return k.a(aY.digest(k.a(str, com.safedk.android.utils.f.aj(), 2, "").replace(aQ, "").replaceAll(aR, "$1$3").replaceAll(aS, "$2").replaceAll(aT, "$1$2").replaceAll(aU, "").replaceAll(aV, "$1").getBytes(Charset.defaultCharset())));
    }

    private ArrayList<String> r(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        String strA = a(com.safedk.android.utils.f.aq(), str);
        String strA2 = a(com.safedk.android.utils.f.ap(), str);
        Logger.d(w, "found ad text: title=" + strA + ", description=" + strA2);
        arrayList.add(strA);
        arrayList.add(strA2);
        return arrayList;
    }

    private void a(String str, Map<String, List<String>> map, JSONArray jSONArray, a aVar) throws JSONException {
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 < jSONArray.length()) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                String strOptString = jSONObject.optString(aD);
                String strOptString2 = jSONObject.optString(S, null);
                String strOptString3 = jSONObject.optString(T, null);
                String strOptString4 = jSONObject.optString(V);
                String strOptString5 = jSONObject.optString(U, null);
                String strOptString6 = az;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ac);
                if (jSONObjectOptJSONObject != null) {
                    strOptString6 = jSONObjectOptJSONObject.optString(d);
                    if (TextUtils.isEmpty(strOptString6)) {
                        strOptString6 = az;
                    }
                }
                Logger.d(w, "parse Max prefetch response started url=" + str + " ,max params = " + aVar.toString());
                a aVar2 = new a(aVar.a, aVar.b, strOptString4, strOptString3, strOptString5, strOptString6);
                if (CreativeInfoManager.c().contains(strOptString)) {
                    String strS = s(strOptString2);
                    if (strS != null) {
                        Logger.d(w, "parse Max prefetch response " + strOptString + " " + aVar2.b + " base64 bid response is " + strOptString2);
                        CreativeInfoManager.a(strOptString, str, strS, map, aVar2);
                    } else {
                        Logger.d(w, "parse Max prefetch response " + strOptString + " bidder " + aVar2.b + ", bid response is clcode " + strOptString2);
                        this.aM.put(strOptString2, aVar2);
                    }
                } else if (strOptString2 != null) {
                    Logger.d(w, "parse Max prefetch response " + strOptString + " " + aVar2.b + " bid response is " + strOptString2);
                    CreativeInfoManager.a(strOptString, str, strOptString2, map, aVar2);
                } else {
                    Logger.d(w, "parse Max prefetch response " + strOptString + " " + aVar2.b + " bid response empty.");
                }
                i2 = i3 + 1;
            } else {
                return;
            }
        }
    }

    private static String s(String str) {
        if (str != null) {
            String[] strArrSplit = str.split("!");
            if (strArrSplit.length == 2) {
                return new String(Base64.decode(strArrSplit[1], 0));
            }
        }
        return null;
    }

    protected String a(String str, CreativeInfo creativeInfo) {
        return str;
    }

    protected boolean k(String str) {
        Logger.d(w, "should follow get url: " + str);
        return str.contains("4.0/ad");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d */
    protected boolean b(String str, Bundle bundle) {
        boolean z2;
        int iIndexOf = str.indexOf(aO);
        if (iIndexOf > -1) {
            str = q(str.substring(0, iIndexOf));
            if (this.q.containsKey(new VastAdTagUri(str))) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        boolean z3 = z2 || str.contains("4.0/ad") || CreativeInfoManager.g(str);
        if (z3) {
            Logger.d(w, "should follow input stream: " + str);
        }
        return z3;
    }

    public String c(String str, String str2) {
        return a(str, str2, null);
    }

    public String a(String str, String str2, WeakReference<WebView> weakReference) {
        k.b(w, "get ad ID from resource started, url: " + str2 + ", value: " + str);
        if (str2 != null) {
            try {
                String[] strArrSplit = str2.split("clcode=");
                if (strArrSplit.length > 1) {
                    String[] strArrSplit2 = strArrSplit[1].split("\"|\\&|&");
                    if (strArrSplit2.length > 0) {
                        String str3 = strArrSplit2[0];
                        Logger.d(w, "get ad ID from resource: CI MATCH, adId = " + str3);
                        return str3;
                    }
                } else {
                    Logger.d(w, "get ad ID from resource: cant split string by clcode, url: " + str2);
                }
            } catch (Exception e2) {
                Logger.d(w, "get ad ID from resource: cant extract ad id from: " + str2, e2);
            }
        }
        if (k.s(str)) {
            String strL = l(str);
            Logger.d(w, "get ad ID from resource: the banner hash is: " + strL);
            if (aI.containsKey(strL)) {
                Logger.d(w, "get ad ID from resource: bannerHtmlHash already in sourceToWebviewRef map - bannerHtmlHash=" + strL);
            }
            if (k.a(weakReference)) {
                aI.put(strL, weakReference);
            } else {
                Logger.d(w, "get ad id from resource - webview is null, not storing bannerHtmlHash in sourceToWebviewRef");
            }
            if (this.aK.containsKey(strL)) {
                CreativeInfo creativeInfo = this.aK.get(strL);
                if (creativeInfo != null) {
                    String strL2 = creativeInfo.L();
                    Logger.d(w, "get ad ID from resource: CI MATCH! : id = " + strL2 + ", ci : " + creativeInfo);
                    if (aJ.containsKey(strL2)) {
                        Logger.d(w, "get ad ID from resource: ad id already in adIdToSource map - adId=" + strL2);
                    }
                    aJ.put(strL2, strL);
                    return strL2;
                }
                Logger.d(w, "get ad ID from resource: failed to mach by html hash. will try to extract ad id...");
                String strA = a(com.safedk.android.utils.f.aQ(), str);
                if (strA == null) {
                    Logger.d(w, "get ad ID from resource: NO MATCH, can't extract clcode from html");
                } else {
                    return strA;
                }
            } else {
                Logger.d(w, "get ad ID from resource: NO MATCH, putting the banner hash into the sourceToWebviewRef");
            }
        } else {
            Logger.d(w, "get ad ID from resource: NO MATCH, putting the value into sourceToWebviewRef");
            if (k.a(weakReference)) {
                aI.put(str, weakReference);
            } else {
                Logger.d(w, "get ad id from resource - webview is null, not storing value in sourceToWebviewRef");
            }
        }
        return null;
    }

    public int c(String str) {
        String strC = c(str, str);
        if (strC == null) {
            return 0;
        }
        Logger.d(w, String.format("ad id %s, hash code: %s, from webview html: %s, ", strC, Integer.valueOf(strC.hashCode()), str));
        return strC.hashCode();
    }

    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.c;
    }

    public Set<String> c() {
        return new HashSet();
    }

    public class a {
        public String a;
        public BrandSafetyEvent.AdFormatType b;
        public String c;
        public String d;
        public String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f7f;

        public a(String str, BrandSafetyEvent.AdFormatType adFormatType, String str2, String str3, String str4, String str5) {
            this.a = str;
            this.b = adFormatType;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f7f = str5;
        }

        public a(c cVar, String str, BrandSafetyEvent.AdFormatType adFormatType, String str2) {
            this(str, adFormatType, str2, null, null, null);
        }

        public a(c cVar, String str, BrandSafetyEvent.AdFormatType adFormatType) {
            this(str, adFormatType, null, null, null, null);
        }

        public a(String str) {
            this.a = str;
        }

        public String toString() {
            return "{eventId=" + this.a + ", adFormat=" + this.b + ", placementId=" + this.c + ", creativeId=" + this.d + ", adDomain=" + this.e + '}';
        }
    }

    public CreativeInfo a(Object obj) {
        CreativeInfo value;
        CreativeInfo creativeInfo;
        if (obj instanceof String) {
            if (((String) obj).startsWith(x)) {
                String strS = s((String) obj);
                if (strS != null) {
                    try {
                        String strOptString = new JSONObject(strS).optString(R);
                        if (!TextUtils.isEmpty(strOptString)) {
                            creativeInfo = this.aL.get(strOptString);
                            try {
                                Logger.d(w, "match info found, native CI: " + creativeInfo);
                                return creativeInfo;
                            } catch (JSONException e2) {
                                Logger.d(w, "match info: failed to parse bid response");
                                return creativeInfo;
                            }
                        }
                    } catch (JSONException e3) {
                        creativeInfo = null;
                    }
                } else {
                    Logger.d(w, "match info: failed to decode bid response");
                }
            } else {
                String str = (String) obj;
                if (this.aK.containsKey(str)) {
                    Logger.d(w, "match info started, complex key = " + str + " , banner CIs key set = " + this.aK.keySet());
                    CreativeInfo creativeInfo2 = this.aK.get(str);
                    Logger.d(w, "match info found, banner CI: " + creativeInfo2);
                    return creativeInfo2;
                }
                Iterator<Map.Entry<String, CreativeInfo>> it = this.aL.entrySet().iterator();
                CreativeInfo creativeInfo3 = null;
                while (it.hasNext()) {
                    Map.Entry<String, CreativeInfo> next = it.next();
                    if (str.equals(next.getValue().m())) {
                        value = next.getValue();
                        Logger.d(w, "match info found, native CI: " + value);
                        it.remove();
                    } else {
                        value = creativeInfo3;
                    }
                    creativeInfo3 = value;
                }
                return creativeInfo3;
            }
        }
        return null;
    }

    public String f() {
        return "com.applovin.mediation.adapters.AppLovinMediationAdapter";
    }

    public void i() {
        super.i();
        com.safedk.android.utils.e.a(this.aK, w + ":bannerCreativeInfos", false);
        com.safedk.android.utils.e.a(this.aL, w + ":nativeCreativeInfos", false);
    }

    public boolean a(View view) {
        return i(view);
    }

    public boolean b(View view) {
        return j(view);
    }

    public RedirectDetails.RedirectType f(String str) {
        if (str != null) {
            if (str.contains(e)) {
                return RedirectDetails.RedirectType.a;
            }
            if (str.contains(g)) {
                return RedirectDetails.RedirectType.b;
            }
            for (String str2 : h) {
                if (str.startsWith(str2)) {
                    return null;
                }
            }
        }
        return RedirectDetails.RedirectType.a;
    }

    public String g(String str) {
        if (str != null && str.contains(e)) {
            return k.c(str, f6f);
        }
        if (str.contains(g)) {
            return null;
        }
        return str;
    }

    public BrandSafetyUtils.AdType g(View view) {
        if (view instanceof AppLovinAdView) {
            AppLovinAdSize size = ((AppLovinAdView) view).getSize();
            if (size.equals(AppLovinAdSize.BANNER) || size.equals(AppLovinAdSize.LEADER)) {
                return BrandSafetyUtils.AdType.c;
            }
            if (size.equals(AppLovinAdSize.MREC)) {
                return BrandSafetyUtils.AdType.b;
            }
            if (size.equals(AppLovinAdSize.INTERSTITIAL)) {
                return BrandSafetyUtils.AdType.a;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0185 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static Bundle a(MaxAd maxAd) throws JSONException {
        Class<? super Object> superclass;
        Throwable th;
        String string;
        String strB;
        String string2;
        IllegalAccessException e2;
        Class<?> cls = maxAd.getClass();
        ArrayList<Field> arrayList = new ArrayList();
        while (true) {
            arrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
            superclass = cls.getSuperclass();
            if (superclass == null || !superclass.getName().startsWith("com.applovin")) {
                break;
            }
            cls = superclass;
        }
        String str = null;
        String str2 = null;
        String str3 = null;
        for (Field field : arrayList) {
            field.setAccessible(true);
            try {
                Object obj = field.get(maxAd);
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    k.b(w, "extract data from Max ad, field class: " + superclass + ", type: " + obj.getClass() + ", name: " + field.getName() + ", value: " + obj);
                    string2 = jSONObject.has(F) ? jSONObject.getString(F) : str3;
                    try {
                        if (jSONObject.has(S)) {
                            String strB2 = CreativeInfoManager.b(jSONObject.getString(aD));
                            try {
                                string = jSONObject.getString(S);
                                strB = strB2;
                            } catch (IllegalAccessException e3) {
                                e2 = e3;
                                string = str;
                                strB = strB2;
                                Logger.e(w, "extract data from Max ad exception: " + e2.getMessage(), e2);
                                str = string;
                                str2 = strB;
                                str3 = string2;
                            } catch (Throwable th2) {
                                th = th2;
                                string = str;
                                strB = strB2;
                                Logger.e(w, "extract data from Max ad exception: " + th.getMessage(), th);
                                str = string;
                                str2 = strB;
                                str3 = string2;
                            }
                        } else if (jSONObject.has(aD)) {
                            String strOptString = jSONObject.optString(aD);
                            if (TextUtils.isEmpty(strOptString)) {
                                string = str;
                                strB = str2;
                            } else {
                                strB = CreativeInfoManager.b(strOptString);
                                if (CreativeInfoManager.a(strB, AdNetworkConfiguration.N, false)) {
                                    string = "";
                                } else {
                                    string = str;
                                    strB = str2;
                                }
                            }
                        } else {
                            string = str;
                            strB = str2;
                        }
                    } catch (IllegalAccessException e4) {
                        e2 = e4;
                        string = str;
                        strB = str2;
                    } catch (Throwable th3) {
                        th = th3;
                        string = str;
                        strB = str2;
                    }
                } else {
                    string = str;
                    strB = str2;
                    string2 = str3;
                }
                if (string2 == null || strB == null || string == null) {
                    str = string;
                    str2 = strB;
                    str3 = string2;
                } else {
                    try {
                        Logger.d(w, "extract data from Max ad, event ID: " + string2 + ", sdk: " + strB + ", bid response: " + string);
                        Bundle bundle = new Bundle();
                        bundle.putString("eventId", string2);
                        bundle.putString("sdk", strB);
                        bundle.putString("bidResponse", string);
                        return bundle;
                    } catch (IllegalAccessException e5) {
                        e2 = e5;
                        Logger.e(w, "extract data from Max ad exception: " + e2.getMessage(), e2);
                        str = string;
                        str2 = strB;
                        str3 = string2;
                    } catch (Throwable th4) {
                        th = th4;
                        Logger.e(w, "extract data from Max ad exception: " + th.getMessage(), th);
                        str = string;
                        str2 = strB;
                        str3 = string2;
                    }
                }
            } catch (IllegalAccessException e6) {
                e2 = e6;
                string = str;
                strB = str2;
                string2 = str3;
            } catch (Throwable th5) {
                th = th5;
                string = str;
                strB = str2;
                string2 = str3;
            }
        }
        return null;
    }

    public boolean b(String str) {
        Iterator it = CreativeInfoManager.l.iterator();
        while (it.hasNext()) {
            if (str.contains((String) it.next())) {
                Logger.d(w, "should follow output stream returned TRUE for url " + str);
                return true;
            }
        }
        Logger.d(w, "should follow output stream returned FALSE for url " + str);
        return false;
    }

    public String e(String str, String str2) {
        if (b(str)) {
            if (TextUtils.isEmpty(str2)) {
                Logger.d(w, "handle on request sent - content is empty");
            } else {
                try {
                    if (k.H(str2)) {
                        JSONObject jSONObject = new JSONObject(str2);
                        k.b(w, "handle on request sent - parsing json. url: " + str + ", content: " + str2);
                        if (jSONObject.has(aA)) {
                            Logger.d(w, "handle on request sent - applovin request json has ad info");
                            JSONObject jSONObject2 = jSONObject.getJSONObject(aA);
                            if (jSONObject2.has("ad_unit_id")) {
                                String string = jSONObject2.getString("ad_unit_id");
                                Logger.d(w, "handle on request sent - found ad unit id " + string + " inside the request");
                                this.aN.put(str, string);
                            }
                        }
                    } else {
                        Logger.d(w, "handle on request sent - content is not json. content = " + str2);
                    }
                } catch (Throwable th) {
                    k.b(w, "handle on request sent - exception occurred: " + th.getMessage());
                }
            }
        }
        return null;
    }

    public boolean h(String str) {
        if (aJ.containsKey(str)) {
            return a((String) aJ.get(str), "com.applovin", aI, this.aK, "onDataLoadedToWebView");
        }
        Logger.d(w, "tryReverseMatching with ad id - ad id " + str + " is not in the adIdToSource keys: " + aJ.keySet());
        return false;
    }

    public void i(String str) {
        String str2 = (String) aJ.remove(str);
        Logger.d(w, "clean resources started with ad id: " + str + ", and source is: " + str2);
        if (str2 != null) {
            aI.remove(str2);
        }
    }
}
