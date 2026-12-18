package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.VungleCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.k;
import io.bidmachine.ads.networks.gam_dynamic.BuildConfig;
import java.io.File;
import java.lang.ref.WeakReference;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m extends d {
    private static final String A = "creative_id";
    private static final String B = "callToActionDest";
    private static final String C = "callToActionUrl";
    private static final String D = "info";
    private static final String E = "impression auctioned but unsold";
    private static final String F = "request is rejected by filter";
    private static final String G = "url";
    private static final String H = "ORIGINAL_VIDEO_URL";
    private static final String I = "showCloseIncentivized";
    private static final int J = 9999;
    private static final String K = "placement_reference_id";
    private static final String L = "cacheable_replacements";
    private static final String M = "MAIN_VIDEO";
    private static final String N = "postBundle";
    private static final String O = "templateURL";
    private static final String P = "template_type";
    private static final String Q = "expiry";
    private static final String R = "com.applovin.mediation.adapters.VungleMediationAdapter";
    private static final String S = "adType";
    private static final String T = "ad_type";
    private static final String U = "banner";
    private static final String V = "mrec";
    private static final String W = "native";
    private static final String X = "fullscreen";
    private static final String Y = "placements";
    private static final String Z = "reference_id";
    private static final long aA = 259200000;
    private static final String aa = "is_incentivized";
    private static final String ab = "tpat";
    private static final String ac = "templateSettings";
    private static final String ad = "template_settings";
    private static final String ae = "normal_replacements";
    private static final String af = "clickUrl";
    private static final String ag = "ad_market_id";
    private static final String ah = "APP_STORE_ID";
    private static final String ai = "CTA_BUTTON_URL";
    private static final String aj = "EC_CTA_URL";
    private static final String ak = "https://privacy.vungle.com/";
    private static final String al = "vungle.com";
    private static final String am = "adunit";
    private static final String an = "AD_SOURCE";
    private static final String ao = "ADVERTISER_DOMAIN";
    private static final String ap = "ads";
    private static final String aq = "APP_NAME";
    private static final String ar = "APP_DESCRIPTION";
    private static final String as = "CTA_BUTTON_TEXT";
    private static final String at = "MAIN_IMAGE";
    private static final String au = "APP_ICON";
    private static PersistentConcurrentHashMap<String, VungleCreativeInfo> av = null;
    private static PersistentConcurrentHashMap<Integer, VungleCreativeInfo> aw = null;
    private static PersistentConcurrentHashMap<String, VungleCreativeInfo> ax = null;
    private static PersistentConcurrentHashMap<String, Boolean> ay = null;
    private static final Map<String, WeakReference<Object>> az = new HashMap();
    public static final String b = "MAIN_VIDEO.mp4";
    public static final String c = "ad_markup";
    public static final String d = "com.vungle.warren.BuildConfig";
    public static final String e = "VERSION_NAME";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f14f = "ADM_HTML";
    public static final String g = "adx.ads.vungle.com/api/v";
    public static final String h = "api.vungle.com/api/v";
    public static final String i = "adx-stage.ads.vungle.com/api/v";
    public static final String j = "api.vungle.com/config";
    public static final String k = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{console.log(\"log Vungle privacy policy sdkId : \"+sdkId+\",address = \"+address+\", msg : \"+message);if(typeof window.webkit.messageHandlers.safedkDebug.postMessage===\"function\"){window.webkit.messageHandlers.safedkDebug.postMessage(\"Vungle-Liftoff detect privacy ,address \"+message)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkDebug object missing\")}}catch(error){console.log(\"log : \"+error)}};log(\"script started sdkId = \"+sdkId+\", address = \"+address);var addPrivacyObservers=function(){try{log(\"trying with DIALOGBOX\");var dialogboxElement=document.getElementById(\"DIALOGBOX\");if(!dialogboxElement){log(\"trying again with privacy-dialog\");dialogboxElement=document.getElementById(\"privacy-dialog\")}if(!dialogboxElement){log(\"trying again with privacy-popup\");dialogboxElement=document.getElementById(\"privacy-popup\")}if(!dialogboxElement){log(\"trying again with privacy-page\");dialogboxElement=document.getElementById(\"privacy-page\")}if(!dialogboxElement){log(\"trying again with privacy-popup by class \");var elements=document.querySelectorAll(\"div#privacy-popup\");if(elements&&elements.length>0){log(\"found by class : \"+JSON.stringify(elements[0]));dialogboxElement=elements[0]}}log(\"dialogboxElement = \"+dialogboxElement);try{log(\"dialogboxElement = \"+JSON.stringify(dialogboxElement))}catch(error){log(\"dialogboxElement error \"+error)}if(dialogboxElement.hasAttribute(\"id\")){log(\"dialogboxElement.id ? \"+dialogboxElement.id)}if(dialogboxElement.hasAttribute(\"aria-hidden\")){log(\"dialogboxElement.aria-hidden ? \"+dialogboxElement.getAttribute(\"aria-hidden\"))}if(dialogboxElement&&(dialogboxElement.style&&dialogboxElement.style.visibility||dialogboxElement.hasAttribute(\"id\")&&dialogboxElement.id==\"privacy-popup\")){log(\"found element \"+JSON.stringify(dialogboxElement));var element_style_visibility=dialogboxElement.style&&dialogboxElement.style.visibility||dialogboxElement.ha" +
        "sAttribute(\"id\")&&dialogboxElement.id==\"privacy-popup\"&&dialogboxElement.classList.contains(\"ytoTpW_show\");if(element_style_visibility){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}log(\"element is visible\")}else{log(\"element is not visible\");{dialogboxElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":log(\"Attribute name \"+mutation.attributeName+\" changed to \"+getComputedStyle(mutation.target).visibility+\" (was \"+mutation.oldValue+\")\");if(getComputedStyle(mutation.target).visibility==\"visible\"||mutation.target.classList.contains(\"ytoTpW_show\")){log(\"privacy dialog is visible \");if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true};observer.observe(dialogboxElement,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}}}}}else{var privacyPageElement=document.getElementById(\"privacy-page\");if(privacyPageElement){var privacyPageParentElement=privacyPageElement.parentElement;if(privacyPageParentElement){var computedStyle=getComputedStyle(privacyPageParentElement);if(computedStyle){var displayState=computedStyle.d" +
        "isplay;if(displayState!=\"none\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}else{{privacyPageParentElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":if(mutation.target.style.display!=\"none\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true,childList:true,subtree:true};observer.observe(privacyPageParentElement,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp object missing\")}}}}}}}}}catch(error){log(\"caught exception with error = \"+error+\", stack : \"+error.stack);if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}}};var addAdClosureObservers=function(){try{log(\"trying with incentivized-dialog\");var dialogboxElement=document.getElementById(\"incentivized-dialog\");if(dialogboxElement&&dialogboxElement.style&&dialogboxElement.style.visibility){log(\"found element \");var element_style_visibility=dialogboxElem" +
        "ent.style.visibility;if(element_style_visibility==\"visible\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp object missing\")}log(\"element is visible\")}else{log(\"element is not visible\");if(dialogboxElement.safedkPrivacyDialogObserver!=true){dialogboxElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":if(getComputedStyle(mutation.target).visibility==\"visible\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}log(\"Attribute name \"+mutation.attributeName+\" changed to \"+getComputedStyle(mutation.target).visibility+\" (was \"+mutation.oldValue+\")\");break}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"style\"]};observer.observe(dialogboxElement,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}log(\"Error : \"+\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}}}}}catch(error){log(\"caught exception with error = \"+error);if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vung" +
        "le pp safedkNoSamplingExc object missing\")}}};var monitorNotifications=function(){try{var divIds=[\"ad-notification-modal\",\"gdpr-notification-view\"];for(var divId of divIds){var element=document.getElementById(divId);if(element){var className=element.className;if(element.className.endsWith(\"show\")){log(\"element.className = \"+element.className);if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}else{if(element.safedkVisibilityObserver!=true){element.safedkVisibilityObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){if(mutation.type==\"attributes\"){if(mutation.target.className.endsWith(\"show\")){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"class\"]};observer.observe(element,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}}}}}}catch(error){log(\"caught exception with error = \"+error);if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missin" +
        "g\")}}};addPrivacyObservers();addAdClosureObservers();monitorNotifications();try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){for(const mutation of mutations){if(mutation.type===\"childList\"){log(\"A child node has been added or removed.\")}else if(mutation.type===\"attributes\"){log(mutation.attributeName+\" attribute was modified to \"+mutation.target.getAttribute(mutation.attributeName))}}mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];log(\"node iteration \"+i+\" : \"+JSON.stringify(node));if(node&&node.nodeName!=\"#text\"){addPrivacyObservers();addAdClosureObservers();monitorNotifications()}}})});var config={attributes:true,childList:true,subtree:true};observer.observe(document,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}})();\n";
    public static final String l = "mraid://";
    public static final String w = "url";
    private static final String x = "VungleDiscovery";
    private static final String y = "id";
    private static final String z = "campaign";

    public m() {
        super("com.vungle", x, true);
        try {
            av = new PersistentConcurrentHashMap<>("VungleDiscoverycreativeToIdMap");
            Logger.d(x, "CI to ID map loaded, key set: " + av.keySet());
            aw = new PersistentConcurrentHashMap<>("VungleDiscoverymediaPlayerIdToCreativeInfo");
            Logger.d(x, "media player to CI loaded, key set: " + aw.keySet());
            ax = new PersistentConcurrentHashMap<>("VungleDiscoveryadToIdMap");
            Logger.d(x, "ad to ID map loaded, key set: " + ax.keySet());
            ay = new PersistentConcurrentHashMap<>("VungleDiscoveryplacementData");
            Logger.d(x, "placement data loaded, key set: " + ay.keySet());
        } catch (InvalidParameterException e2) {
            Logger.e(x, "Error initializing VungleDiscovery, caching will not be available", e2);
        }
        this.p.b(AdNetworkConfiguration.e, true);
        this.p.b(AdNetworkConfiguration.p, true);
        this.p.b(AdNetworkConfiguration.q, k);
        this.p.a(AdNetworkConfiguration.J, aA);
        this.p.b(AdNetworkConfiguration.m, true);
        this.p.b(AdNetworkConfiguration.n, true);
        this.p.b(AdNetworkConfiguration.e, true);
        this.p.b(AdNetworkConfiguration.a, true);
        this.p.b(AdNetworkConfiguration.T, true);
        this.p.b(AdNetworkConfiguration.D, true);
        this.p.b(AdNetworkConfiguration.X, true);
        this.p.b(AdNetworkConfiguration.Y, true);
        this.p.b(AdNetworkConfiguration.C, true);
        this.p.b(AdNetworkConfiguration.au, true);
        this.p.b(AdNetworkConfiguration.o, true);
    }

    protected List<CreativeInfo> b(String str, String str2, Map<String, List<String>> map, c.a aVar) throws JSONException {
        CreativeInfo creativeInfoA;
        k.b(x, "generate info started, url: " + str + ", buffer: " + str2 + ", maxParams: " + aVar);
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (str.contains(j)) {
                k.b(x, "Config request intercepted: " + str2);
                l(str2);
                return null;
            }
            if (CreativeInfoManager.g(str) || str.equals(j.b)) {
                Logger.d(x, "Url is a mediation url");
                if (jSONObject.has(am)) {
                    Logger.d(x, "content contains an AdUnit field");
                    String strA = com.safedk.android.utils.c.a(Base64.decode(jSONObject.getString(am), 0));
                    k.b(x, "decodedAdUnitContent = " + strA);
                    if (k.v(strA)) {
                        JSONObject jSONObject2 = new JSONObject(strA);
                        Logger.d(x, "decodedAdUnitContent new JSONObject created");
                        jSONObject = jSONObject2;
                    }
                }
            }
            boolean z2 = aVar != null && aVar.b == BrandSafetyEvent.AdFormatType.g;
            if (jSONObject.has(y)) {
                CreativeInfo creativeInfoA2 = a(jSONObject, (String) null, z2);
                if (creativeInfoA2 != null) {
                    if (!creativeInfoA2.K().equals(BrandSafetyUtils.AdType.d)) {
                        arrayList.add(creativeInfoA2);
                        av.put(creativeInfoA2.N(), (VungleCreativeInfo) creativeInfoA2);
                        Logger.d(x, "ci to ID map key added " + creativeInfoA2.N() + ", key set: " + av.keySet());
                        creativeInfoA2.f(aVar.a);
                    } else {
                        Logger.d(x, "ci is a native ad, skipping: " + creativeInfoA2);
                    }
                    arrayList.add(creativeInfoA2);
                    av.put(creativeInfoA2.N(), (VungleCreativeInfo) creativeInfoA2);
                    Logger.d(x, "ci to ID map key added " + creativeInfoA2.N() + ", key set: " + av.keySet().toString());
                }
            } else if (jSONObject.has(ap)) {
                JSONArray jSONArray = jSONObject.getJSONArray(ap);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(c);
                    String string = jSONObject3.getString(K);
                    if (b(jSONObject3) && (creativeInfoA = a(jSONObject4, string, z2)) != null) {
                        arrayList.add(creativeInfoA);
                        av.put(creativeInfoA.N(), (VungleCreativeInfo) creativeInfoA);
                        Logger.d(x, "ci to ID map key added " + creativeInfoA.N() + ", key set: " + av.keySet());
                        if (z2) {
                            creativeInfoA.f(aVar.a);
                        }
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            Logger.d(x, "Exception parsing prefetch : " + th.getMessage(), th);
        }
    }

    private void l(String str) throws JSONException {
        k.b(x, "process placements started, buffer = " + str);
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has(Y)) {
            JSONArray jSONArray = jSONObject.getJSONArray(Y);
            for (int i2 = 0; i2 < jSONArray.length() - 1; i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (jSONObject2.has(Z) && jSONObject2.has(aa)) {
                    ay.put(jSONObject2.getString(Z), Boolean.valueOf(jSONObject2.getBoolean(aa)));
                    Logger.d(x, "process placements added " + jSONObject2.getString(Z) + " : " + jSONObject2.getBoolean(aa));
                } else {
                    Logger.d(x, "process placements placement does not contains ref_id/is_incentivized data : " + jSONObject2);
                }
            }
            return;
        }
        Logger.d(x, "process placements no placements array");
    }

    public CreativeInfo a(Object obj) {
        Logger.d(x, "match info - started. ad instance= " + obj);
        Logger.d(x, "match info - creative id to ci keys: " + av.keySet());
        if (obj instanceof String) {
            String strA = (String) obj;
            if (k.v(strA)) {
                try {
                    strA = a(new JSONObject(strA));
                } catch (JSONException e2) {
                    Logger.d(x, "match info - exception: " + e2);
                }
            }
            Logger.d(x, "match info - started. ad id found= " + strA);
            if (!TextUtils.isEmpty(strA)) {
                CreativeInfo creativeInfo = (CreativeInfo) ax.get(strA);
                Logger.d(x, "match info - FOUND by ad id= " + obj + ",    ci= " + creativeInfo);
                return creativeInfo;
            }
        }
        return null;
    }

    public boolean h(String str) {
        CreativeInfo creativeInfo = (CreativeInfo) ax.get(str);
        WeakReference<Object> weakReferenceRemove = az.remove(str);
        Logger.d(x, "try reverse matching - value= " + str + ",   matching ref= " + weakReferenceRemove + ",    ci= " + creativeInfo);
        if (creativeInfo != null && creativeInfo.K() == BrandSafetyUtils.AdType.d && weakReferenceRemove != null) {
            CreativeInfoManager.b("com.vungle", str, weakReferenceRemove.get());
            return false;
        }
        return false;
    }

    private String a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        try {
            if (jSONObject.has(am)) {
                String strA = com.safedk.android.utils.c.a(Base64.decode(jSONObject.getString(am), 0));
                if (k.v(strA) && (jSONArrayOptJSONArray = new JSONObject(strA).optJSONArray(ap)) != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.getJSONObject(0).optJSONObject(c)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(y);
                    Logger.d(x, "get ad id from prefetch - ad id found= " + strOptString);
                    return strOptString;
                }
            }
        } catch (JSONException e2) {
            Logger.d(x, "get ad id from prefetch - exception: " + e2);
        }
        Logger.d(x, "get ad id from prefetch - could not find ad id");
        return null;
    }

    public void a(Object obj, Object obj2) {
        Logger.d(x, "save matching object for reverse matching - matching object= " + obj2);
        if (obj instanceof String) {
            String str = (String) obj;
            if (k.v(str)) {
                try {
                    String strA = a(new JSONObject(str));
                    if (!TextUtils.isEmpty(strA) && obj2 != null) {
                        az.put(strA, new WeakReference<>(obj2));
                        Logger.d(x, "save matching object for reverse matching - saving ad id= " + strA + ",     matching object= " + obj2);
                    }
                } catch (JSONException e2) {
                    Logger.d(x, "match info - exception: " + e2);
                }
            }
        }
    }

    public String c(String str, String str2) {
        String strR = r(str2);
        if (strR == null) {
            strR = r(str);
        }
        if (strR == null) {
            return null;
        }
        Logger.d(x, "get ad ID from resource returned ad ID: " + strR);
        return strR;
    }

    public int c(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void b(Object obj, Object obj2) {
        try {
            Logger.d(x, "handle media player set data source call, media player: " + obj + ", video file: " + obj2);
            Uri uri = (Uri) obj2;
            Logger.d(x, "handle media player set data source call, uri: " + uri.toString());
            VungleCreativeInfo vungleCreativeInfoA = a(new File(uri.getPath()));
            if (vungleCreativeInfoA != null && !aw.containsKey(Integer.valueOf(System.identityHashCode(obj)))) {
                Logger.d(x, "handle media player set data source call, adding CI to map");
                aw.put(Integer.valueOf(System.identityHashCode(obj)), vungleCreativeInfoA);
            }
        } catch (Exception e2) {
            Logger.e(x, "exception when trying to add mediaPlayer id and VungleCreativeInfo " + e2.getMessage());
        }
    }

    public String b(Object obj) {
        try {
            Logger.d(x, "get CI after media player start call, media player: " + obj);
            VungleCreativeInfo vungleCreativeInfo = (VungleCreativeInfo) aw.remove(Integer.valueOf(System.identityHashCode(obj)));
            if (vungleCreativeInfo != null) {
                if (((VungleCreativeInfo) av.remove(vungleCreativeInfo.N())) == null) {
                    Logger.d(x, "Cannot find " + vungleCreativeInfo.N() + " in creative to ID map");
                } else {
                    Logger.d(x, "creative to ID map key '" + vungleCreativeInfo.N() + "'removed, key set: " + av.keySet().toString());
                }
                Logger.d(x, "get CI after media player start call - returning " + vungleCreativeInfo.L() + " as ad ID");
                return vungleCreativeInfo.L();
            }
            Logger.d(x, "get CI after media player start call - cannot find creative in media player ID to CI map");
            return null;
        } catch (Exception e2) {
            Logger.e(x, "exception when trying to remove from media player ID to CI map" + e2.getMessage());
            return null;
        }
    }

    protected String a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    protected boolean k(String str) {
        Logger.d(x, "should follow get url: " + str);
        if (str.toLowerCase().endsWith(b.toLowerCase())) {
            Logger.d(x, "should follow get url - returning true for url: " + str);
            return true;
        }
        if (str.equals(ak)) {
            Logger.d(x, "Vungle privacy policy url invoked");
            CreativeInfoManager.d("com.vungle", null);
        }
        String strR = r(str);
        if (strR != null && strR.length() > 0) {
            if (ax.containsKey(strR)) {
                Logger.d(x, "ad to ID map contains creative ID: " + strR + ", returning true");
                return true;
            }
            Logger.d(x, "ad to ID map does not contain creative ID: " + strR + " , key set : " + ax.keySet());
        }
        return false;
    }

    protected boolean b(String str, Bundle bundle) {
        boolean z2 = str.contains(g) || str.contains(h) || str.contains(i) || str.contains(j);
        if (z2) {
            Logger.d(x, "should follow input stream, url: " + str);
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:248:0x07ec */
    private CreativeInfo a(JSONObject jSONObject, String str, boolean z2) throws JSONException {
        JSONObject jSONObject2;
        ArrayList arrayList;
        String str2;
        String str3;
        JSONObject jSONObject3;
        try {
            k.b(x, "get CI from Json object started : " + jSONObject);
            String string = jSONObject.getString(y);
            Logger.d(x, "get CI from Json ad ID: " + string);
            if (string.equals("") && jSONObject.has(D) && (jSONObject.getString(D).equals(E) || jSONObject.getString(D).equals(F))) {
                Logger.d(x, "get CI from Json No fill, exiting");
                return null;
            }
            String strOptString = null;
            ArrayList arrayList2 = new ArrayList();
            JSONObject jSONObject4 = null;
            if (jSONObject.has(ac)) {
                jSONObject4 = jSONObject.getJSONObject(ac);
            } else if (jSONObject.has(ad)) {
                jSONObject4 = jSONObject.getJSONObject(ad);
            }
            if (jSONObject4 == null || !jSONObject4.has(ae)) {
                jSONObject2 = null;
                arrayList = arrayList2;
                str2 = null;
                str3 = null;
            } else {
                JSONObject jSONObject5 = jSONObject4.getJSONObject(ae);
                String string2 = jSONObject5.has(an) ? jSONObject5.getString(an) : null;
                String string3 = jSONObject5.has(ao) ? jSONObject5.getString(ao) : null;
                if (jSONObject5.has(f14f)) {
                    String string4 = jSONObject5.getString(f14f);
                    if (TextUtils.isEmpty(string4)) {
                        jSONObject2 = jSONObject5;
                        arrayList = arrayList2;
                        str2 = string3;
                        str3 = string2;
                    } else {
                        String str4 = new String(Base64.decode(string4, 0));
                        ArrayList arrayListG = k.g(str4);
                        strOptString = n(str4);
                        k.b(x, "get CI from Json ADM_HTML clickUrl : " + strOptString);
                        jSONObject2 = jSONObject5;
                        arrayList = arrayListG;
                        str2 = string3;
                        str3 = string2;
                    }
                } else {
                    jSONObject2 = jSONObject5;
                    arrayList = arrayList2;
                    str2 = string3;
                    str3 = string2;
                }
            }
            if (!jSONObject.has(ab)) {
                jSONObject3 = null;
            } else {
                jSONObject3 = jSONObject.getJSONObject(ab);
            }
            if (strOptString == null && jSONObject2 != null && jSONObject2.has(ai)) {
                strOptString = jSONObject2.optString(ai, null);
            }
            if (strOptString == null && jSONObject2 != null && jSONObject2.has(aj)) {
                strOptString = jSONObject2.optString(aj, null);
            }
            if (strOptString == null && jSONObject.has(C)) {
                strOptString = jSONObject.getString(C);
            }
            if (strOptString == null && jSONObject3 != null && jSONObject3.has(af)) {
                strOptString = jSONObject3.optString(af, null);
            }
            Logger.d(x, "get CI from Json clickUrl processing " + strOptString);
            if (!TextUtils.isEmpty(strOptString) && k.v(strOptString)) {
                try {
                    JSONArray jSONArray = new JSONArray(strOptString);
                    strOptString = jSONArray.length() > 0 ? (String) jSONArray.get(0) : strOptString;
                } catch (Throwable th) {
                    Logger.d(x, "get CI from Json clickUrl processing exception :" + th.getMessage(), th);
                }
                Logger.d(x, "get CI from Json clickUrl processing unescaped = " + strOptString);
            }
            String str5 = strOptString;
            HashMap<String, String> mapA = a(jSONObject, string);
            if (str5 == null && mapA.containsKey("clickUrl_0")) {
                String str6 = mapA.get("clickUrl_0");
                mapA.remove("clickUrl_0");
                str5 = str6;
            }
            String string5 = null;
            if (jSONObject.has(z)) {
                String string6 = jSONObject.getString(z);
                if (string6 == null || (string6 != null && string6.equals(BuildConfig.ADAPTER_SDK_VERSION_NAME))) {
                    Logger.d(x, "get CI from Json Campaign is null, exiting");
                    return null;
                }
                string5 = string6.split("\\|")[1];
            } else if (jSONObject.has(A)) {
                string5 = jSONObject.getString(A);
            }
            Logger.d(x, "get CI from Json creativeId is " + string5);
            String string7 = null;
            String string8 = null;
            if (jSONObject.has("url")) {
                string7 = jSONObject.getString("url");
            } else if (jSONObject2.has(H)) {
                string7 = jSONObject2.getString(H);
            }
            if (jSONObject.has(N)) {
                string8 = jSONObject.getString(N);
                Logger.d(x, "get CI from Json zip files bundle identified " + string8 + " in " + N);
            } else if (jSONObject.has(O)) {
                string8 = jSONObject.getString(O);
                Logger.d(x, "get CI from Json zip files bundle identified " + string8 + " in " + O);
            } else {
                Logger.d(x, "get CI from Json zip files bundle not present in prefetch data.");
            }
            if (TextUtils.isEmpty(string7)) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ac);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject(ad);
                }
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObject6 = jSONObjectOptJSONObject.getJSONObject(L);
                    if (jSONObject6.has(M)) {
                        string7 = jSONObject6.getJSONObject(M).getString("url");
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis() + this.p.e(AdNetworkConfiguration.J);
            Logger.d(x, "get CI from Json expiration initial value (now + 1 week) =  " + jCurrentTimeMillis);
            if (jSONObject.has(Q)) {
                jCurrentTimeMillis = jSONObject.getLong(Q) * 1000;
                Logger.d(x, "get CI from Json expiration override ,  new values is " + jCurrentTimeMillis);
            }
            BrandSafetyUtils.AdType adType = BrandSafetyUtils.AdType.a;
            String strOptString2 = jSONObject.optString(P, null);
            Logger.d(x, "get CI from Json templateType is " + strOptString2);
            if (strOptString2 != null && strOptString2.equals(U)) {
                adType = BrandSafetyUtils.AdType.c;
            } else if (strOptString2 != null && strOptString2.equals(V)) {
                adType = BrandSafetyUtils.AdType.b;
            } else if (strOptString2 != null && strOptString2.equals(W)) {
                adType = BrandSafetyUtils.AdType.d;
            } else if (strOptString2 != null && strOptString2.equals(X)) {
                adType = BrandSafetyUtils.AdType.a;
            }
            String string9 = null;
            if (adType == BrandSafetyUtils.AdType.a) {
                if (str != null && ay.containsKey(str)) {
                    if (((Boolean) ay.get(str)).booleanValue()) {
                        string9 = BrandSafetyEvent.AdFormatType.b.toString();
                    } else {
                        string9 = BrandSafetyEvent.AdFormatType.a.toString();
                    }
                    Logger.d(x, "get CI from Json process placements placement " + str + " is " + string9);
                } else {
                    Logger.d(x, "get CI from Json process placements data does not contain the placement " + str + ", will try to determine based on REWARDED_VALUE");
                    string9 = jSONObject.optInt(I) == J ? BrandSafetyEvent.AdFormatType.b.toString() : BrandSafetyEvent.AdFormatType.a.toString();
                }
            } else if (adType.equals(BrandSafetyUtils.AdType.c)) {
                string9 = BrandSafetyEvent.AdFormatType.c.toString();
            } else if (adType.equals(BrandSafetyUtils.AdType.b)) {
                string9 = BrandSafetyEvent.AdFormatType.e.toString();
            }
            ArrayList arrayListG2 = k.g(jSONObject.toString());
            if (!TextUtils.isEmpty(str5) && !str5.contains(al)) {
                k.b(x, "get CI from Json clickUrl : " + str5);
            } else {
                str5 = null;
                k.b(x, "get CI from Json clickUrl discarded : " + ((String) null));
            }
            String string10 = null;
            if (jSONObject.has(S)) {
                string10 = jSONObject.getString(S);
            } else if (jSONObject.has(T)) {
                string10 = jSONObject.getString(T);
            }
            if (string10 != null && z2 && !TextUtils.isEmpty(strOptString2)) {
                string10 = string10 + "/" + strOptString2;
            }
            Logger.d(x, "get CI from Json struct : " + string10);
            Logger.d(x, "get CI from Json adtype = " + (adType != null ? adType.name() : BuildConfig.ADAPTER_SDK_VERSION_NAME) + ", id: " + string + ", click url: " + str5 + ", creative id: " + string5 + ", video url: " + string7 + "postBundle = " + (string8 != null ? string8 : ""));
            VungleCreativeInfo vungleCreativeInfo = new VungleCreativeInfo(adType, string, string5, str5, string7, string9, str, this.t, jCurrentTimeMillis, string10);
            if (!z2) {
                vungleCreativeInfo.b(arrayListG2);
                vungleCreativeInfo.b(arrayList);
            } else {
                a((CreativeInfo) vungleCreativeInfo, jSONObject);
            }
            if (str3 != null) {
                vungleCreativeInfo.k(str3);
            }
            if (str2 != null) {
                vungleCreativeInfo.g(str2);
            }
            Logger.d(x, "get CI from Json - buyer id is: " + str3 + " and ad domain is: " + str2);
            ax.put(string, vungleCreativeInfo);
            if (string7 != null && !z2) {
                vungleCreativeInfo.b(Arrays.asList(string7));
            }
            if (string8 != null && !z2) {
                Logger.d(x, "get CI from Json adding zip files bundle " + string8 + " to prefetch resources");
                vungleCreativeInfo.c(Arrays.asList(string8));
            }
            if (mapA.size() > 0) {
                for (String str7 : mapA.values()) {
                    if (vungleCreativeInfo.v(str7)) {
                        Logger.d(x, "get CI from Json adding url to CI dsp domains: " + str7);
                        vungleCreativeInfo.x(str7);
                    }
                }
            }
            if (vungleCreativeInfo.o() == null && jSONObject.has(B)) {
                a(jSONObject.getString(B), vungleCreativeInfo, B);
            }
            if (vungleCreativeInfo.o() == null && jSONObject.has(C)) {
                a(jSONObject.getString(C), vungleCreativeInfo, C);
            }
            if (vungleCreativeInfo.o() == null && jSONObject.has(ag)) {
                vungleCreativeInfo.q(jSONObject.getString(ag));
                Logger.d(x, "app package name will be updated from ad_market_id to " + jSONObject.getString(ag));
            }
            if (vungleCreativeInfo.o() == null && jSONObject2 != null && jSONObject2.has(ah)) {
                a(jSONObject2.getString(ah), vungleCreativeInfo, ah);
            }
            if (vungleCreativeInfo.o() == null && jSONObject2 != null && jSONObject2.has(ai)) {
                a(jSONObject2.getString(ai), vungleCreativeInfo, ai);
            }
            if (vungleCreativeInfo.o() == null && jSONObject2 != null && jSONObject2.has(aj)) {
                a(jSONObject2.getString(aj), vungleCreativeInfo, aj);
            }
            if (vungleCreativeInfo.o() == null && jSONObject3 != null && jSONObject3.has(af)) {
                Object obj = jSONObject3.get(af);
                if (obj instanceof String) {
                    a(jSONObject3.getString(af), vungleCreativeInfo, af);
                    return vungleCreativeInfo;
                }
                if (obj instanceof JSONArray) {
                    JSONArray jSONArray2 = jSONObject3.getJSONArray(af);
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        if (vungleCreativeInfo.o() == null) {
                            a(jSONArray2.getString(i2), vungleCreativeInfo, "clickUrl_" + i2);
                        }
                    }
                    return vungleCreativeInfo;
                }
                return vungleCreativeInfo;
            }
            return vungleCreativeInfo;
        } catch (Throwable th2) {
            Logger.e(x, "get CI from Json object exception: " + th2.getMessage(), th2);
            return null;
        }
    }

    private static void a(CreativeInfo creativeInfo, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ac);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject(ad);
        }
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ae);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString(aq);
                if (!TextUtils.isEmpty(strOptString)) {
                    creativeInfo.B("title:" + strOptString);
                }
                String strOptString2 = jSONObjectOptJSONObject2.optString(ar);
                if (!TextUtils.isEmpty(strOptString2)) {
                    creativeInfo.B("body:" + strOptString2);
                }
                String strOptString3 = jSONObjectOptJSONObject2.optString(as);
                if (!TextUtils.isEmpty(strOptString3)) {
                    creativeInfo.B("cta:" + strOptString3);
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(L);
            if (jSONObjectOptJSONObject3 != null) {
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(at);
                if (jSONObjectOptJSONObject4 != null) {
                    String strOptString4 = jSONObjectOptJSONObject4.optString("url");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        creativeInfo.B("mainImg:" + strOptString4);
                    }
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject(au);
                if (jSONObjectOptJSONObject5 != null) {
                    String strOptString5 = jSONObjectOptJSONObject5.optString("url");
                    if (!TextUtils.isEmpty(strOptString5)) {
                        creativeInfo.B("icon:" + strOptString5);
                    }
                }
            }
        }
    }

    private void a(String str, VungleCreativeInfo vungleCreativeInfo, String str2) {
        if (str != null) {
            vungleCreativeInfo.q(str);
            Logger.d(x, "app package name will be updated from " + str2 + " to " + str);
        } else {
            Logger.d(x, "app package name from " + str2 + " not valid, skipping value " + str);
        }
    }

    private HashMap<String, String> a(JSONObject jSONObject, String str) {
        HashMap<String, String> map = new HashMap<>();
        try {
            if (jSONObject.has(ab)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(ab);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String string = itKeys.next().toString();
                    if (jSONObject2.get(string) instanceof JSONArray) {
                        JSONArray jSONArray = jSONObject2.getJSONArray(string);
                        Logger.d(x, "iterating over key '" + string + "' , content: " + jSONArray.toString());
                        if (jSONArray.length() > 0) {
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                if (!map.values().contains(jSONArray.getString(i2))) {
                                    map.put(string + "_" + i2, jSONArray.getString(i2));
                                    Logger.d(x, "collecting additional url: " + jSONArray.getString(i2));
                                } else {
                                    Logger.d(x, "url already in map. skipping: " + jSONArray.getString(i2));
                                }
                            }
                        }
                    } else {
                        Logger.d(x, "key '" + string + "' is not a JSONArray, skipping");
                    }
                }
            } else {
                Logger.d(x, "tpat key does not exist, exiting");
            }
        } catch (JSONException e2) {
            Logger.e(x, "Error collecting urls under tpat key", e2);
        }
        return map;
    }

    private VungleCreativeInfo a(File file) {
        if (file == null) {
            Logger.d(x, "get ad ID by video file - file is null");
            return null;
        }
        String strR = r(file.getAbsolutePath());
        Logger.d(x, "get ad ID by video file - creative to ID map iteration, looking for '" + strR + "', key set: " + av.keySet().toString());
        if (av != null && strR != null) {
            VungleCreativeInfo vungleCreativeInfo = (VungleCreativeInfo) av.remove(strR);
            if (vungleCreativeInfo != null) {
                Logger.d(x, "get ad ID by video file - CI MATCH! creative found: " + strR);
                return vungleCreativeInfo;
            }
            Iterator it = av.keySet().iterator();
            while (it.hasNext()) {
                VungleCreativeInfo vungleCreativeInfo2 = (VungleCreativeInfo) av.get((String) it.next());
                if (vungleCreativeInfo2.N().equals(strR)) {
                    Logger.d(x, "get ad ID by video file - CI MATCH! creative found: " + strR);
                    return vungleCreativeInfo2;
                }
            }
        }
        Logger.d(x, "get ad ID by video file - creative not found");
        return null;
    }

    private String r(String str) {
        if (str != null && str.split("/").length > 1) {
            String str2 = str.split("/")[str.split("/").length - 2];
            Logger.d(x, "ad ID to be searched: " + str2);
            return str2;
        }
        Logger.d(x, "file path is not according to the expected pattern: " + str + ", cannot extract CreativeId");
        return null;
    }

    private boolean b(JSONObject jSONObject) throws JSONException {
        if (!((JSONObject) jSONObject.get(c)).has(P)) {
        }
        return true;
    }

    public Set<String> c() {
        return new HashSet();
    }

    public String f() {
        return R;
    }

    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.c;
    }

    public void i() {
        super.i();
        com.safedk.android.utils.e.a(av, "VungleDiscovery:creativeToIdMap", false);
        com.safedk.android.utils.e.a(aw, "VungleDiscovery:mediaPlayerIdToCreativeInfo", false);
        com.safedk.android.utils.e.a(ax, "VungleDiscovery:adToIdMap", false);
    }

    public RedirectDetails.RedirectType f(String str) {
        if (str != null && str.startsWith(l)) {
            if (str.contains("open")) {
                return RedirectDetails.RedirectType.a;
            }
            return null;
        }
        return RedirectDetails.RedirectType.a;
    }

    public String g(String str) {
        if (str != null && str.contains(l)) {
            return k.c(str, "url");
        }
        return str;
    }
}
