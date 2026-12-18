package com.safedk.android.analytics.brandsafety.creatives;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.FyberDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.infos.AdMobCreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.l;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class e {
    public static final String a = "ResourceUrlFilter";
    public static final String b = "attribution.urls";
    public static final String c = "general_exclusion_list";
    public static final String d = "general_inclusion_list";
    public static final String e = "http";
    private static final float g = 1.1f;
    private static final float h = 1.3f;
    private static final String i = "BannerView";
    private static final float j = 6.0f;
    private static final float k = 8.0f;
    private static final int m = 10;
    private static final ConcurrentHashMap<String, String[]> f = b();
    private static final LinkedHashSet<String> l = new LinkedHashSet<>();
    private static String n = null;
    private static final ConcurrentHashMap<String, b> o = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, a> p = new ConcurrentHashMap<>();

    public static ConcurrentHashMap<String, String[]> a() {
        return f;
    }

    private static class b {
        ConcurrentHashMap<String, Pair<ArrayList<String>, ArrayList<String>>> a;
        CreativeInfo b;

        private b() {
            this.a = new ConcurrentHashMap<>();
        }
    }

    private static class a {
        Set<String> a = new HashSet();
        Set<String> b = new HashSet();

        a() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            synchronized (this.a) {
                sb.append("webviewResources=" + (this.a != null ? this.a.toString() : "null"));
            }
            synchronized (this.b) {
                sb.append(", dspDomains=" + (this.b != null ? this.b.toString() : "null"));
            }
            return sb.toString();
        }
    }

    private static ConcurrentHashMap<String, String[]> b() {
        ConcurrentHashMap<String, String[]> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put("com.applovin", new String[]{".applovin.com", ".applvn.com"});
        concurrentHashMap.put("com.supersonicads", new String[]{".supersonicads.com", ".supersonic.com", "streamrail.com", "streamrail.net", "simharif.com", "atom-data.io", "supersonicads-a.akamaihd.net", ".ssacdn.com", ".isprog.com", "unity3d.com", "ironsrc.mobi"});
        concurrentHashMap.put("com.vungle", new String[]{".vungle.com", ".liftoff.com", ".liftoff.io", ".chinaliftoff.io"});
        concurrentHashMap.put("com.unity3d.ads", new String[]{".unity3d.com"});
        concurrentHashMap.put("com.facebook.ads", new String[]{".facebook.com"});
        concurrentHashMap.put("com.google.ads", new String[]{".doubleclick.net", ".google.com", ".googlesyndication.com", ".googleadservices.com", ".googleapis.com", ".youtube.com", ".googleusercontent.com", ".gstatic.com", ".googlevideo.com"});
        concurrentHashMap.put("com.mintegral.msdk", new String[]{"rayjump.com", "mobvista.com", "mintegral.com", "mindworks-creative.com", "mtgglobals.com"});
        concurrentHashMap.put("com.jirbo.adcolony", new String[]{"adcolony.com", "adccache.cn", "adtilt.com", "admarvel.com"});
        concurrentHashMap.put(b, new String[]{"play.google.com", ".appsflyer.com", ".adjust.com", ".singular.net", ".tenjin.io", ".kochava.com", ".tune.com", ".partytrack.it", ".tapstream.com", ".apsalar.com", ".adj.st", ".singular.com", ".sng.link", ".tenjin.com", ".doubleverify.com", ".onelink.me", ".moatads.com", ".moatpixel.com", ".adsafeprotected.com"});
        concurrentHashMap.put("com.inneractive", new String[]{".inner-active.mobi", ".inner-active.com", "w3.org"});
        concurrentHashMap.put("com.inmobi", new String[]{"inmobicdn.net", "inmobi.com"});
        concurrentHashMap.put("com.bytedance.sdk", new String[]{"pangle.io", "byteoversea.com", "tiktokcdn.com", "ipstatp.com", "pglstatp.com", "snssdk.com", "pangolin-sdk-toutiao.com", "toutiao.com", "ibytedtos.com"});
        concurrentHashMap.put("com.five_corp.ad", new String[]{"fivecdm.io", "fivecdm.com", "line.me"});
        concurrentHashMap.put("com.smaato", new String[]{"smaato.net"});
        concurrentHashMap.put("com.moloco", new String[]{"adsmoloco.com"});
        concurrentHashMap.put(c, new String[]{"outcome-cdn.supersonicads.com/", "click-haproxy.supersonicads.com/", "supersonicads.com/pixel", "supersonicads.com/endcardclick", "supersonicads.com/videoimpression", "supersonicads.com/isendcardclick", "supersonicads.com/isvideoimpression", "k.isprog.com", "events.isprog.com", ".simharif.com", "csi.gstatic.com/csi", "googleads.g.doubleclick.net/pagead/conversion", ".applovin.com/imp", ".applovin.com/click", ".applovin.com/interact", ".applovin.com/redirect", ".applvn.com/imp", ".applvn.com/click", ".applvn.com/interact", ".applvn.com/redirect", "event.inner-active.mobi", "events.inner-active.mobi"});
        concurrentHashMap.put(d, new String[]{"gstatic.com", "googleusercontent.com", "tpc.googlesyndication.com", "/simgad/", "pglstatp.com", "ipstatp.com", "pglstatp-toutiao.com", "pstatp.com", "googleadsserving.cn", "ggpht.com", "ibyteimg.com"});
        return concurrentHashMap;
    }

    public static boolean a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (!a(SdksMapping.getMainSdkPackage(str2), str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(String str, String str2) {
        boolean z;
        String[] strArr;
        if (!str2.startsWith(e)) {
            return false;
        }
        String strO = k.o(str2);
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
        if (TextUtils.isEmpty(mainSdkPackage) || (strArr = f.get(mainSdkPackage)) == null) {
            z = false;
            break;
        }
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            if (strO.contains(strArr[i2])) {
                z = true;
                break;
            }
            i2++;
        }
        String[] strArr2 = f.get(b);
        if (strArr2 != null) {
            for (String str3 : strArr2) {
                if (strO.contains(str3)) {
                    z = true;
                    break;
                }
            }
        }
        return z ? false : true;
    }

    public static void a(String str, WebView webView, String str2, Map<String, String> map) {
        a(str, webView, str2, map, BrandSafetyUtils.a(webView));
    }

    public static void a(String str, WebView webView, String str2, Map<String, String> map, String str3) {
        List<CreativeInfo> listA;
        BrandSafetyUtils.AdType adTypeK = null;
        if (webView != null && SafeDK.Y()) {
            String strA = BrandSafetyUtils.a(webView);
            String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
            boolean zA = CreativeInfoManager.a(str, AdNetworkConfiguration.n, false);
            Logger.d(a, "handle resource url " + mainSdkPackage + " on webview " + strA + ", resource " + str2 + ", headers = " + map + " map key is: " + str3 + ", supportsMrecMonitoring = " + zA + ", webview = " + webView + ", getMaxAdViewFromChildView : " + k.b(webView) + ", isMrecWebView = " + k.a(webView));
            if (!zA && (k.b(webView.getWidth(), webView.getHeight()) || k.a(webView))) {
                Logger.d(a, "handle resource url - ignoring url " + str2 + ",  supportsMrecMonitoring = " + zA + ", webview = " + webView + ", isMrecWebView =  " + k.a(webView) + " , isMrecRatio = " + k.b(webView.getWidth(), webView.getHeight()));
                a((List<String>) Arrays.asList(strA));
                return;
            }
            Iterator<com.safedk.android.analytics.brandsafety.b> it = SafeDK.getInstance().x().values().iterator();
            List<CreativeInfo> list = null;
            while (true) {
                if (!it.hasNext()) {
                    listA = list;
                    break;
                }
                com.safedk.android.analytics.brandsafety.b next = it.next();
                if (next.c(mainSdkPackage, strA, str2)) {
                    Logger.d(a, "handle resource url - skip redirect URL and stop collecting resources: " + str2 + " for " + strA);
                    return;
                }
                listA = next.a(mainSdkPackage, strA);
                if (listA != null && !listA.isEmpty()) {
                    Logger.d(a, "handle resource url found " + listA.size() + " " + next.a() + " CIs for webview " + strA);
                    break;
                }
                listA = next.b(mainSdkPackage, strA);
                if (listA != null && !listA.isEmpty()) {
                    Logger.d(a, "handle resource url found " + listA.size() + " CIs for extended " + next.a() + " for webview " + strA);
                    break;
                }
                list = listA;
            }
            if (str2.startsWith("text:") && !com.safedk.android.utils.a.a(mainSdkPackage)) {
                Logger.d(a, "Sdk " + mainSdkPackage + " does not support banner monitoring, skipping text resources");
                return;
            }
            boolean zIsInterstitialActivity = com.safedk.android.internal.b.getInstance().isInterstitialActivity(webView.getContext());
            if (listA != null && !listA.isEmpty() && listA.get(0) != null) {
                adTypeK = listA.get(0).K();
            }
            if (str2.startsWith("text:") && (BrandSafetyUtils.AdType.a.equals(adTypeK) || zIsInterstitialActivity)) {
                Logger.d(a, "skipping text resource for interstitial " + mainSdkPackage + " on webview " + strA + ", resource " + str2 + ", interstitial activity = " + zIsInterstitialActivity);
                return;
            }
            if (listA != null && !listA.isEmpty()) {
                if (a(mainSdkPackage, str2, map)) {
                    if (k.b(str2, map)) {
                        if (!str2.startsWith("video:")) {
                            str2 = "video:" + str2;
                        }
                        Logger.d(a, "handle resource url - video resource found : " + str2);
                    }
                    for (CreativeInfo creativeInfo : listA) {
                        if (creativeInfo != null) {
                            if (creativeInfo.l()) {
                                Logger.d(a, "handle resource url - skip resource " + str2 + " for " + strA);
                            } else {
                                creativeInfo.y(str2);
                                Logger.d(a, "handle resource url - added resource " + str2 + " to ci for " + strA + " and ad type: " + adTypeK);
                            }
                        }
                    }
                    return;
                }
                if (a(mainSdkPackage, str2)) {
                    Logger.d(a, "WebView resource discarded (should not be added to dsp domains). resource = " + str2);
                    return;
                }
                return;
            }
            if (a(mainSdkPackage, str2, map)) {
                a aVar = p.get(str3);
                synchronized (p) {
                    if (aVar == null) {
                        aVar = new a();
                        p.put(str3, aVar);
                    }
                }
                if (k.b(str2, map)) {
                    if (!str2.startsWith("video:")) {
                        str2 = "video:" + str2;
                    }
                    Logger.d(a, "handle resource url - video resource found : " + str2);
                }
                synchronized (aVar.a) {
                    aVar.a.add(str2);
                }
                Logger.d(a, "handle resource url - added resource " + str2 + " info " + str3 + " and ad type: " + adTypeK);
                return;
            }
            if (a(mainSdkPackage, str2)) {
                Logger.d(a, "WebView resource discarded (should not be added to dsp domains). resource = " + str2);
            }
        }
    }

    public static void a(List<String> list) {
        a aVarRemove;
        if (list != null) {
            synchronized (list) {
                for (String str : list) {
                    if (str != null && (aVarRemove = p.remove(str)) != null) {
                        Logger.d(a, "clearing for " + str + " succeeded, " + aVarRemove.a.size() + " resources removed, " + aVarRemove.b.size() + " dsp domains removed");
                    }
                }
            }
        }
    }

    public static void a(String str, CreativeInfo creativeInfo, String str2) {
        k.b(a, "attaching resource info to creative info. webview address=" + str + " map key is: " + str2 + ", ci = " + creativeInfo);
        a aVar = str2 != null ? p.get(str2) : null;
        if (aVar == null) {
            Logger.d(a, "no data for " + str2);
            return;
        }
        synchronized (aVar.a) {
            for (String str3 : aVar.a) {
                if (str3.startsWith("text:") && creativeInfo.K() == BrandSafetyUtils.AdType.a) {
                    Logger.d(a, "skipping text resource for interstitial " + creativeInfo.Q() + " on webview " + str + ", resource " + str3);
                } else {
                    Logger.d(a, "attaching resource info to creative info. resource url = " + str3);
                    creativeInfo.y(str3);
                }
            }
        }
        synchronized (aVar.b) {
            for (String str4 : aVar.b) {
                Logger.d(a, "attaching resource info to creative info. dsp resource url = " + str4);
                creativeInfo.x(str4);
            }
        }
        if (creativeInfo.Q().equals("com.mintegral.msdk")) {
            creativeInfo.u("attached_webview_rec_to_ci(" + k.e() + ")");
        }
        AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(creativeInfo.Q());
        AdNetworkDiscovery.WebViewResourceMatchingMethod webViewResourceMatchingMethodB = adNetworkDiscoveryH != null ? adNetworkDiscoveryH.b() : null;
        if (!creativeInfo.ah() && webViewResourceMatchingMethodB != null && webViewResourceMatchingMethodB != AdNetworkDiscovery.WebViewResourceMatchingMethod.b) {
            Logger.d(a, "attaching resource info to creative info. clearing resource info. webview address=" + str);
            p.remove(str);
        }
    }

    public static void a(String str, CreativeInfo creativeInfo) {
        Set<String> setD = CreativeInfoManager.d(str);
        setD.add(str);
        Logger.d(a, "attachResourceInfosToCreativeInfo: allAddresses=" + setD);
        for (String str2 : setD) {
            a(str2, creativeInfo, str2);
        }
    }

    public static void a(String str) {
        k.b(a, "clearing text resources for webview address=" + str);
        a aVar = p.get(str);
        if (aVar == null || aVar.a == null) {
            Logger.d(a, "clearing text resources: no data for " + str);
            return;
        }
        Logger.d(a, "number of items before clearing text resources is  " + aVar.a.size());
        synchronized (aVar.a) {
            Iterator<String> it = aVar.a.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next.startsWith("text:")) {
                    Logger.d(a, "clearing text resource " + next);
                    it.remove();
                }
            }
        }
        Logger.d(a, "number of items after clearing text resources is  " + aVar.a.size());
    }

    public static void a(String str, WebView webView, String str2, String str3, Map<String, String> map) {
        if (webView == null) {
            Logger.d(a, "handle resource url - webView is null");
            return;
        }
        String strA = BrandSafetyUtils.a(webView);
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
        boolean zA = CreativeInfoManager.a(str, AdNetworkConfiguration.n, false);
        Logger.d(a, "handle resource url " + mainSdkPackage + " on webview " + strA + ", context: " + webView.getContext() + " resource: " + str2 + " size: " + webView.getWidth() + "," + webView.getHeight() + ", webView id: " + Integer.toHexString(webView.getId()) + ", headers: " + map + ", supportsMrecMonitoring = " + zA + ", webview = " + webView + ", getMaxAdViewFromChildView : " + k.b(webView) + ", isMrecWebView = " + k.a(webView));
        if (!zA && (k.b(webView.getWidth(), webView.getHeight()) || k.a(webView))) {
            Logger.d(a, "handle resource url - ignoring url " + str2 + ",  supportsMrecMonitoring = " + zA + ", webview = " + webView + ", isMrecWebView =  " + k.a(webView) + " , isMrecRatio = " + k.b(webView.getWidth(), webView.getHeight()));
            a((List<String>) Arrays.asList(strA));
            return;
        }
        if (map != null) {
            Logger.d(a, "handle resource url - headers: " + map);
        }
        boolean zIsInterstitialActivity = com.safedk.android.internal.b.getInstance().isInterstitialActivity(webView.getContext());
        BrandSafetyUtils.AdType adTypeA = com.safedk.android.analytics.brandsafety.b.a(str, webView);
        Logger.d(a, "handle resource url - interstitial activity: " + zIsInterstitialActivity + " adType: " + adTypeA);
        if (!zIsInterstitialActivity && (adTypeA == BrandSafetyUtils.AdType.b || adTypeA == BrandSafetyUtils.AdType.c)) {
            if (!com.safedk.android.utils.a.a(mainSdkPackage)) {
                Logger.d(a, "Sdk " + mainSdkPackage + " does not support banner monitoring, skipping");
                return;
            }
            if (!"com.unity3d.ads".equals(mainSdkPackage) || !webView.getContext().toString().contains("UnityPlayerActivity")) {
                if (!"com.inneractive".equals(mainSdkPackage) || FyberDiscovery.j().containsKey(Integer.valueOf(webView.getId()))) {
                    Logger.d(a, strA + " will be added to Webview address list");
                    l.add(strA);
                    boolean zA2 = a(webView);
                    Logger.d(a, "webview context: " + webView.getContext() + " size: " + webView.getWidth() + "," + webView.getHeight() + ", interstitial: " + zA2);
                    if (!zA2) {
                        Logger.d(a, "handle resource url - no interstitial, skipping");
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        b bVar = o.get(mainSdkPackage);
        Logger.d(a, "handle resource url - sdk info is: " + bVar + " and sdkToWebViewInfo keys are: " + o.keySet());
        if (bVar != null) {
            boolean zA3 = a(mainSdkPackage, str2, map);
            Logger.d(a, "handle resource url - is resource url? " + zA3 + " sdkInfo ci is: " + bVar.b);
            if (bVar.b == null || "com.inneractive".equals(mainSdkPackage)) {
                if ("com.supersonicads".equals(mainSdkPackage) && com.safedk.android.analytics.brandsafety.b.a("com.supersonicads", webView) == BrandSafetyUtils.AdType.a) {
                    if (str3 == null) {
                        str3 = n;
                    }
                    Logger.d(a, "handle resource url - using placement id as key " + str3);
                } else {
                    str3 = strA;
                }
                if (str3 != null) {
                    Pair<ArrayList<String>, ArrayList<String>> pair = bVar.a.get(str3);
                    if (pair == null) {
                        pair = new Pair<>(new ArrayList(), new ArrayList());
                        bVar.a.put(str3, pair);
                    }
                    if (zA3) {
                        Logger.d(a, "handle resource url - storing resource for webview " + str3 + " resource = " + str2);
                        ((ArrayList) pair.second).add(str2);
                        return;
                    } else {
                        if (a(mainSdkPackage, str2)) {
                            Logger.d(a, "handle resource url - WebView resource discarded (should not be added to dsp domains). resource = " + str2);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (zA3) {
                if (bVar.b != null && CreativeInfoManager.a(bVar.b.Q(), AdNetworkConfiguration.at, false)) {
                    Logger.d(a, "handle resource url - VERIFY_MATCHING_OBJECT_ADDRESS_IN_RESOURCE_URL_FILTER is true");
                    if (bVar.b.af() != null) {
                        if (bVar.b.af().equals(strA)) {
                            Logger.d(a, "handle resource url - matching object address verification passed, adding resource url = " + str2);
                            bVar.b.y(str2);
                            return;
                        } else {
                            Logger.d(a, "handle resource url - matching object address verification failed, not adding resource url = " + str2);
                            return;
                        }
                    }
                    Logger.d(a, "handle resource url - no matching object address, adding. cannot verify for resource = " + str2);
                    bVar.b.y(str2);
                    return;
                }
                Logger.d(a, "handle resource url - adding resource url = " + str2);
                bVar.b.y(str2);
                return;
            }
            if (a(mainSdkPackage, str2)) {
                Logger.d(a, "handle resource url - WebView resource discarded (should not be added to dsp domains). resource = " + str2);
            }
        }
    }

    public static boolean a(String str, String str2, Map<String, String> map) {
        return k.a(str2, map) || c(str, str2);
    }

    private static boolean c(String str, String str2) {
        if (!SdksMapping.getMainSdkPackage(str).equals("com.unity3d.ads")) {
            return false;
        }
        boolean zA = AdMobCreativeInfo.a(str2);
        if (zA) {
            Logger.d(a, "admob known domain url = " + str2);
            return zA;
        }
        return zA;
    }

    public static void b(String str, String str2) {
        Logger.d(a, "set new url Info data for package " + str);
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
        if ("com.supersonicads".equals(mainSdkPackage)) {
            if (!o.contains(mainSdkPackage)) {
                o.put(mainSdkPackage, new b());
            }
            n = str2;
            Logger.d(a, "updating placement Id to " + str2);
            return;
        }
        o.put(mainSdkPackage, new b());
    }

    public static synchronized void a(CreativeInfo creativeInfo, String str) {
        String mainSdkPackage = SdksMapping.getMainSdkPackage(creativeInfo.Q());
        b bVar = o.get(mainSdkPackage);
        if (bVar != null) {
            bVar.b = creativeInfo;
            Logger.d(a, "handle creative info selected sdk: " + mainSdkPackage + ", info data: " + creativeInfo);
            if ("com.supersonicads".equals(mainSdkPackage) && creativeInfo.K() == BrandSafetyUtils.AdType.a) {
                if (bVar != null && bVar.a != null) {
                    if (creativeInfo.F() != null) {
                        Pair<ArrayList<String>, ArrayList<String>> pair = bVar.a.get(creativeInfo.F());
                        if (pair != null) {
                            a(creativeInfo, creativeInfo.F(), pair);
                        } else {
                            Logger.d(a, "webView resources is null, cannot attach resource url to CI, placement id = " + creativeInfo.F());
                        }
                    } else {
                        Logger.d(a, "IronSource CI without placement. Cannot execute logic to determine if we need to attach resource urls to the CI. CI=" + creativeInfo);
                    }
                } else {
                    Logger.d(a, "webView to url info list is null for package " + mainSdkPackage + " , cannot add resources to CI. WebView address is " + str + ", ci = " + (creativeInfo == null ? "null" : creativeInfo.toString()));
                }
            } else if ("com.inneractive".equals(mainSdkPackage)) {
                if (str != null) {
                    Logger.d(a, "handle creative info selected, main sdk package=" + mainSdkPackage + ", webView=" + str + ", ci=" + creativeInfo);
                    a(creativeInfo, str, bVar.a.get(str));
                } else {
                    Logger.d(a, "handle creative info selecte,d WebView instance is null");
                }
            } else if (str != null) {
                Logger.d(a, "handle creative info selected - webView=" + str + " webview key set is: " + bVar.a.keySet());
                for (String str2 : bVar.a.keySet()) {
                    Pair<ArrayList<String>, ArrayList<String>> pair2 = bVar.a.get(str2);
                    Logger.d(a, "handle creative info selected - current webview: " + str2 + " webview resources are: " + pair2);
                    a(creativeInfo, str2, pair2);
                }
            }
        }
    }

    private static synchronized void a(CreativeInfo creativeInfo, String str, Pair<ArrayList<String>, ArrayList<String>> pair) {
        k.b(a, "attach resource urls to CI from key " + str + " resource url db " + pair);
        if (pair != null) {
            Logger.d(a, "attach resource urls to CI - first webView resource: " + pair.first);
            for (String str2 : (ArrayList) pair.first) {
                Logger.d(a, "attach resource urls to CI - adding stored dsp resource: " + str2 + " for address: " + str);
                creativeInfo.x(str2);
            }
            Logger.d(a, "attach resource urls to CI - second webView resource: " + pair.second);
            for (String str3 : (ArrayList) pair.second) {
                Logger.d(a, "attach resource urls to CI - adding stored resource url: " + str3 + " for address: " + str);
                creativeInfo.y(str3);
            }
        }
    }

    public static void a(l lVar, String str, boolean z) {
        a aVarRemove;
        k.b(a, "attach resource urls to impression webview_resource_urls from key " + str);
        try {
            if (lVar != null && lVar.c() == null && str != null) {
                synchronized (p) {
                    Logger.d(a, "attach resource urls to impression and clearing resource info. webview address=" + str);
                    aVarRemove = p.remove(str);
                }
                if (aVarRemove != null) {
                    Logger.d(a, "attach resource urls to impression webview_resource_urls for webview " + str + ", webview resources : " + (aVarRemove.a != null ? Integer.valueOf(aVarRemove.a.size()) : "0") + ", dsp urls : " + (aVarRemove.b != null ? Integer.valueOf(aVarRemove.b.size()) : "0"));
                    if (aVarRemove.a.size() > lVar.f.size()) {
                        synchronized (aVarRemove.a) {
                            for (String str2 : aVarRemove.a) {
                                if (!lVar.f.contains(str2) && (!str2.startsWith("text:") || (str2.startsWith("text:") && z))) {
                                    synchronized (lVar.f) {
                                        lVar.f.add(str2);
                                    }
                                    Logger.d(a, "attach resource urls to impression. webview_resource_urls webview " + str + ", url " + str2);
                                }
                            }
                        }
                    }
                    if (aVarRemove.b.size() > lVar.g.size()) {
                        synchronized (aVarRemove.b) {
                            for (String str3 : aVarRemove.b) {
                                if (!lVar.g.contains(str3) && (!str3.startsWith("text:") || (str3.startsWith("text:") && z))) {
                                    lVar.g.add(str3);
                                    Logger.d(a, "attach dsp urls to impression. webview_resource_urls webview " + str + ", url " + str3);
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            Logger.d(a, "attach resource urls to impression - impression is empty or webview address is null");
        } catch (Throwable th) {
            Logger.e(a, "Exception in attach resource urls to impression : " + th.getMessage(), th);
        }
    }

    public static synchronized void a(CreativeInfo creativeInfo) {
        Logger.d(a, "handle creative info destroyed - info data to ci " + creativeInfo);
        if (creativeInfo != null && creativeInfo.Q() != null) {
            String mainSdkPackage = SdksMapping.getMainSdkPackage(creativeInfo.Q());
            if ("com.supersonicads".equals(mainSdkPackage) && creativeInfo.K() == BrandSafetyUtils.AdType.a) {
                b bVar = o.get(mainSdkPackage);
                if (creativeInfo.F() != null) {
                    bVar.a.remove(creativeInfo.F());
                }
                bVar.b = null;
                n = null;
                Logger.d(a, "removed ci & Info data for placement id: " + creativeInfo.F());
            } else if ("com.inneractive".equals(mainSdkPackage)) {
                c();
            } else {
                Logger.d(a, "removed Info data: " + o.remove(mainSdkPackage));
            }
        }
    }

    private static synchronized void c() {
        Logger.d(a, "remove WebView urls if needed - WebView address list size=" + l.size() + " , list=" + l);
        while (l.size() > 10) {
            try {
                Iterator<String> it = l.iterator();
                if (it.hasNext()) {
                    String next = it.next();
                    Logger.d(a, "remove WebView urls if needed - " + next + " will be removed");
                    o.get("com.inneractive").a.remove(next);
                    l.remove(next);
                    Logger.d(a, "remove WebView urls if needed - " + next + " removed, size is " + l.size());
                } else {
                    Logger.d(a, "Unable to get WebView address for removal, exiting");
                }
            } catch (Throwable th) {
                Logger.e(a, "remove WebView urls if needed exception", th);
            }
        }
        if (l.size() == 0) {
            o.remove("com.inneractive");
        }
    }

    public static boolean a(WebView webView) {
        try {
            float width = webView.getWidth();
            float height = webView.getHeight();
            if (height <= 0.0f) {
                return true;
            }
            float f2 = width / height;
            Logger.d(a, "interstitial webView proportions : " + f2);
            return (((f2 > g ? 1 : (f2 == g ? 0 : -1)) >= 0 && (f2 > h ? 1 : (f2 == h ? 0 : -1)) <= 0) || ((f2 > j ? 1 : (f2 == j ? 0 : -1)) >= 0 && (f2 > k ? 1 : (f2 == k ? 0 : -1)) <= 0)) ? false : true;
        } catch (Throwable th) {
            Logger.d(a, "Exception in interstitial webView proportions : " + th.getMessage(), th);
            return true;
        }
    }

    public static void a(AdNetworkDiscovery adNetworkDiscovery, String str) {
        List<String> listJ = adNetworkDiscovery.j(str);
        if (listJ != null && !listJ.isEmpty()) {
            Logger.d(a, "log resources from same webview - found resources from the webview which will not be added");
            for (String str2 : listJ) {
                a aVar = p.get(str2);
                if (!str2.equals(str) && aVar != null && aVar.a != null && !aVar.a.isEmpty()) {
                    Iterator<String> it = aVar.a.iterator();
                    while (it.hasNext()) {
                        Logger.d(a, "for ad id: " + str2 + "not adding resource: " + it.next());
                    }
                }
            }
        }
    }
}
