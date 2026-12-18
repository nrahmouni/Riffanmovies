package com.safedk.android.analytics.brandsafety.creatives;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.ImpressionLog;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.analytics.brandsafety.NativeFinder;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.FyberDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.g;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.h;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.j;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.k;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.l;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.m;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.o;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.SafeDKSource;
import com.safedk.android.internal.SafeDKSourceMintegral;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.annotations.AdNetworkDependency;
import com.safedk.android.utils.annotations.SDKDependancy;
import com.unity3d.services.core.webview.bridge.WebViewBridgeInterface;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLConnection;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.BufferedSource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CreativeInfoManager {
    private static final String A = "contentHashCodeToCreatives";
    private static Map<Integer, CreativeInfo> B = null;
    private static final String C = "webviewAddressToCreatives";
    private static Map<String, CreativeInfo> D = null;
    private static final String G = "IRONSOURCE_NETWORK";
    private static final String H = "IRONSOURCE_BIDDING";
    private static final String I = "VUNGLE_NETWORK";
    private static final String J = "VUNGLE_BIDDING";
    private static final String K = "UNITY_NETWORK";
    private static final String L = "UNITY_BIDDING";
    private static final String M = "ADMOB_NETWORK";
    private static final String N = "ADMOB_BIDDING";
    private static final String O = "ADMOB_NATIVE_NETWORK";
    private static final String P = "MINTEGRAL_NETWORK";
    private static final String Q = "MINTEGRAL_BIDDING";
    private static final String R = "FYBER_NETWORK";
    private static final String S = "FYBER_BIDDING";
    private static final String T = "INNERACTIVE_BIDDING";
    private static final String U = "ADCOLONY_NETWORK";
    private static final String V = "ADCOLONY_BIDDING";
    private static final String W = "AMAZON_NETWORK";
    private static final String X = "AMAZON_BIDDING";
    private static final String Y = "CHARTBOOST_NETWORK";
    private static final String Z = "CHARTBOOST_BIDDING";
    public static final String a = "mime-type";
    private static final String aA = "YANDEX_BIDDING";
    private static final String aB = "LINE_NETWORK";
    private static final String aC = "VERVE_NETWORK";
    private static final String aD = "VERVE_BIDDING";
    private static final String aE = "BIDMACHINE_BIDDING";
    private static final String aF = "MOLOCO_BIDDING";
    private static boolean aI = false;
    private static final String aa = "GOOGLE_AD_MANAGER_NETWORK";
    private static final String ab = "GOOGLE_AD_MANAGER_BIDDING";
    private static final String ac = "GOOGLE_AD_MANAGER_NATIVE_NETWORK";
    private static final String ad = "INMOBI_NETWORK";
    private static final String ae = "INMOBI_BIDDING";
    private static final String af = "INMOBI_NATIVE_BIDDING";
    private static final String ag = "MAIO_NETWORK";
    private static final String ah = "MAIO_BIDDING";
    private static final String ai = "MYTARGET_NETWORK";
    private static final String aj = "MYTARGET_BIDDING";
    private static final String ak = "NEND_NETWORK";
    private static final String al = "NEND_BIDDING";
    private static final String am = "OGURY_NETWORK";
    private static final String an = "OGURY_BIDDING";
    private static final String ao = "OGURY_PRESAGE";
    private static final String ap = "TIKTOK_NETWORK";
    private static final String aq = "TIKTOK_BIDDING";
    private static final String ar = "SMAATO_NETWORK";
    private static final String as = "SMAATO_BIDDING";
    private static final String at = "SNAP_NETWORK";
    private static final String au = "SNAP_BIDDING";
    private static final String av = "TAPJOY_NETWORK";
    private static final String aw = "TAPJOY_BIDDING";
    private static final String ax = "VERIZON_NETWORK";
    private static final String ay = "VERIZON_BIDDING";
    private static final String az = "YANDEX_NETWORK";
    public static final String b = "encoding";
    public static final String c = "mraid://tpat?event";
    public static final String d = "checkpoint.0";
    public static final String e = "video.close";
    public static final String f = "privacyButtonClick";
    public static final String g = "APPLOVIN_NETWORK";
    public static final String h = "APPLOVIN_EXCHANGE";
    public static final String i = "APPLOVIN_DIRECTSOLD";
    public static final String j = "CUSTOM_NETWORK";
    public static final String k = "/mediate";
    public static final String m = "@!1:ad_fetch@!";
    public static final String n = ".rayjump.com/openapi/moreoffer";
    public static final String o = "mtgglobals.com/openapi/moreoffer";
    public static final String p = "/multiple_ads";
    private static final String r = "CreativeInfoManager";
    private static final String s = "timestamp";
    private static final String t = "urls";
    private static final String v = "adIdToCreatives";
    private static final String w = "multiAdCreatives";
    private static Map<String, CreativeInfo> x;
    private static Map<String, List<CreativeInfo>> z;
    private static final List<String> u = new ArrayList();
    private static TreeMap<String, AdNetworkDiscovery> adNetworkDiscoveries = new TreeMap<>();
    private static final Map<String, Set<String>> y = new HashMap();
    private static final Map<String, String> E = new HashMap();
    private static final HashSet<String> F = new HashSet<>();
    public static final List<String> l = Arrays.asList("ms.applovin.com", "ms.applvn.com", "ms4.applovin.com", "ms4.applvn.com");
    private static AtomicBoolean aG = new AtomicBoolean(false);
    private static final ExecutorService aH = Executors.newFixedThreadPool(2);
    public static boolean q = false;

    private static void init() {
        FyberDiscovery fyberDiscovery = new FyberDiscovery();
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        adNetworkDiscoveries.put("com.inneractive", fyberDiscovery);
        com.safedk.android.analytics.brandsafety.creatives.discoveries.b bVar = new com.safedk.android.analytics.brandsafety.creatives.discoveries.b();
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        adNetworkDiscoveries.put("com.google.ads", bVar);
        com.safedk.android.analytics.brandsafety.creatives.discoveries.c cVar = new com.safedk.android.analytics.brandsafety.creatives.discoveries.c();
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        adNetworkDiscoveries.put("com.applovin", cVar);
        com.safedk.android.analytics.brandsafety.creatives.discoveries.e eVar = new com.safedk.android.analytics.brandsafety.creatives.discoveries.e();
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        adNetworkDiscoveries.put("com.inmobi", eVar);
        com.safedk.android.analytics.brandsafety.creatives.discoveries.f fVar = new com.safedk.android.analytics.brandsafety.creatives.discoveries.f();
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        adNetworkDiscoveries.put("com.supersonicads", fVar);
        h hVar = new h();
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        adNetworkDiscoveries.put("com.mintegral.msdk", hVar);
        j jVar = new j();
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        adNetworkDiscoveries.put("com.bytedance.sdk", jVar);
        l lVar = new l();
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        adNetworkDiscoveries.put("com.unity3d.services.core", lVar);
        adNetworkDiscoveries.put("com.unity3d.ads", lVar);
        m mVar = new m();
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
        adNetworkDiscoveries.put("com.vungle", mVar);
    }

    public static int a() {
        return x.size();
    }

    public static void b() {
        Logger.d(r, "getAdNetworkVersions started, adNetworkDiscoveries size is " + adNetworkDiscoveries.size());
        SdksMapping.init();
        Iterator<AdNetworkDiscovery> it = adNetworkDiscoveries.values().iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public static HashSet<String> c() {
        return F;
    }

    public static void a(String str, WebView webView, String str2) {
        if (str2 != null && str2.startsWith(c)) {
            String strA = BrandSafetyUtils.a(webView);
            if (str2.endsWith(d)) {
                a(str, strA, false);
                return;
            }
            if (str2.endsWith(e)) {
                a(str, strA, true);
            } else if (str2.endsWith(f)) {
                com.safedk.android.analytics.brandsafety.b.a(strA, "ppl", new ImpressionLog.a[0]);
                a(str, strA);
            }
        }
    }

    public static void a(String str, String str2) {
        List listA = SafeDK.getInstance().y().a(str, str2);
        List listA2 = SafeDK.getInstance().z().a(str, str2);
        List listA3 = SafeDK.getInstance().A().a(str, str2);
        if (listA != null && listA.size() > 0) {
            Logger.d(r, "requestNoSamplingUnity calling interstitial requestNoSampling, : address = " + str2);
            d(str, str2);
            return;
        }
        if (listA2 != null && listA2.size() > 0) {
            Logger.d(r, "requestNoSamplingUnity calling banner requestNoSampling, : address = " + str2);
            a(BrandSafetyUtils.AdType.BANNER, str2);
        } else if (listA3 != null && listA3.size() > 0) {
            Logger.d(r, "requestNoSamplingUnity calling MREC requestNoSampling, : address = " + str2);
            a(BrandSafetyUtils.AdType.MREC, str2);
        } else {
            Logger.d(r, "requestNoSamplingUnity WebView is not a banner nor an MREC nor an interstitial, : address = " + str2);
        }
    }

    private static class a {
        ArrayList<CreativeInfo> a = new ArrayList<>();
        CreativeInfo b;

        private a() {
        }
    }

    public static void a(String str, String str2, String str3, Map<String, List<String>> map, com.safedk.android.analytics.brandsafety.creatives.discoveries.c.a aVar) {
        if (aI && aG.get()) {
            Logger.d(r, "handle prefetch started, networkName=" + str + ", url=" + str2);
            String strB = b(str);
            if (strB == null) {
                Logger.d(r, "handle prefetch sdkPackage is null, skipping");
                return;
            }
            Logger.d(r, "handle prefetch sdkPackage is " + strB);
            if (!g(str2) && !str2.equals(m)) {
                Logger.d(r, "handle prefetch Url is not a mediation url, skipping");
                return;
            }
            com.safedk.android.analytics.brandsafety.creatives.a aVarI = i(strB);
            if (aVarI != null) {
                Logger.d(r, "handle prefetch sdk " + strB + " config item SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN is " + aVarI.b(AdNetworkConfiguration.a));
                if (aVarI.b(AdNetworkConfiguration.a)) {
                    Logger.d(r, "handle prefetch calling onAdFetchedImpl sdkPackage=" + strB + ", url=" + str2 + ", prefetch=" + str3);
                    b(strB, str2, str3, map, aVar, null);
                    return;
                }
                return;
            }
            Logger.d(r, "handle prefetch sdkPackage does not exist");
        }
    }

    private static class b {
        ArrayList<String> a = new ArrayList<>();
        long b;

        private b() {
        }
    }

    public static synchronized void d() {
        try {
            if (SafeDK.getInstance() != null && SafeDK.getInstance().o()) {
                if (!aG.get()) {
                    Logger.d(r, "initCreativeInfoManager started");
                    f();
                    n();
                    boolean zIsEmpty = adNetworkDiscoveries.isEmpty();
                    init();
                    if (zIsEmpty) {
                        b();
                    }
                    aG.set(true);
                } else {
                    Logger.d(r, "initCreativeInfoManager already executed, skipping");
                }
            }
        } catch (Throwable th) {
            Logger.e(r, "Error initializing CreativeInfoManager ", th);
        }
    }

    private static void n() {
        try {
            x = new PersistentConcurrentHashMap(v);
            z = new PersistentConcurrentHashMap(w);
            B = new PersistentConcurrentHashMap(A);
            D = new PersistentConcurrentHashMap(C);
        } catch (InvalidParameterException e2) {
            Logger.e(r, "Error initializing CreativeInfoManager class, ads caching will not be available", e2);
        }
    }

    public static void e() {
        f();
        adNetworkDiscoveries.put("com.vungle", new m());
        adNetworkDiscoveries.put("com.applovin", new com.safedk.android.analytics.brandsafety.creatives.discoveries.c());
        adNetworkDiscoveries.put("com.supersonicads", new com.safedk.android.analytics.brandsafety.creatives.discoveries.f());
        adNetworkDiscoveries.put("com.inneractive", new FyberDiscovery());
        adNetworkDiscoveries.put("com.inmobi", new com.safedk.android.analytics.brandsafety.creatives.discoveries.e());
        adNetworkDiscoveries.put("com.jirbo.adcolony", new com.safedk.android.analytics.brandsafety.creatives.discoveries.a());
        adNetworkDiscoveries.put("com.unity3d.ads", new l());
        adNetworkDiscoveries.put("com.bytedance.sdk", new j());
        adNetworkDiscoveries.put("com.five_corp.ad", new g());
        adNetworkDiscoveries.put("com.smaato", new k());
        adNetworkDiscoveries.put("com.google.ads", new com.safedk.android.analytics.brandsafety.creatives.discoveries.b());
        x = new ConcurrentHashMap();
    }

    public static void f() {
        if (SafeDK.getInstance() != null && SafeDK.getInstance().o()) {
            F.add(g);
            F.add(h);
            F.add(i);
            F.add(j);
            E.put(g, "com.applovin");
            E.put(h, "com.applovin");
            E.put(i, "com.applovin");
            E.put(G, "com.supersonicads");
            E.put(H, "com.supersonicads");
            E.put(I, "com.vungle");
            E.put(J, "com.vungle");
            E.put(K, "com.unity3d.ads");
            E.put(L, "com.unity3d.ads");
            E.put(M, "com.google.ads");
            E.put(N, "com.google.ads");
            E.put(O, "com.google.ads");
            E.put(P, "com.mintegral.msdk");
            E.put(Q, "com.mintegral.msdk");
            E.put(R, "com.inneractive");
            E.put(S, "com.inneractive");
            E.put(T, "com.inneractive");
            E.put(U, "com.jirbo.adcolony");
            E.put(V, "com.jirbo.adcolony");
            E.put(Y, "com.chartboost");
            E.put(Z, "com.chartboost");
            E.put(aa, "com.google.ads");
            E.put(ab, "com.google.ads");
            E.put(ac, "com.google.ads");
            E.put(ad, "com.inmobi");
            E.put(ae, "com.inmobi");
            E.put(af, "com.inmobi");
            E.put(ag, "jp.maio.sdk.android");
            E.put(ah, "jp.maio.sdk.android");
            E.put(ai, "com.my.target");
            E.put(aj, "com.my.target");
            E.put(ak, "net.nend.android");
            E.put(al, "net.nend.android");
            E.put(am, "com.ogury");
            E.put(an, "com.ogury");
            E.put(ao, "com.ogury");
            E.put(ap, "com.bytedance.sdk");
            E.put(aq, "com.bytedance.sdk");
            E.put(ar, "com.smaato");
            E.put(as, "com.smaato");
            E.put(at, "com.snap.ads");
            E.put(au, "com.snap.ads");
            E.put(av, "com.tapjoy");
            E.put(aw, "com.tapjoy");
            E.put(ax, "com.verizon.ads");
            E.put(ay, "com.verizon.ads");
            E.put(az, "com.yandex.mobile.ads");
            E.put(aA, "com.yandex.mobile.ads");
            E.put(aB, "com.five_corp.ad");
            E.put(W, "com.amazon");
            E.put(X, "com.amazon");
            E.put(ax, "com.verve");
            E.put(ay, "com.verve");
            E.put(aE, "io.bidmachine");
            E.put(aF, "com.moloco");
        }
    }

    public static AdNetworkDiscovery.WebViewResourceMatchingMethod a(String str) {
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery == null) {
            return null;
        }
        return adNetworkDiscovery.b();
    }

    public static String b(String str) {
        String str2 = E.get(str);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2;
    }

    public static void a(boolean z2) {
        aI = z2;
        Logger.d(r, "setting active mode to " + z2);
    }

    public static WebResourceResponse onWebViewResponse(String sdkPackageName, WebView webView, String url, WebResourceResponse response) {
        Logger.d(r, "on webView response " + sdkPackageName + ", webview " + webView + ", url " + url);
        if (aI && aG.get()) {
            Logger.d(r, "on webView response " + sdkPackageName + " url " + url + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            return a(sdkPackageName, url, response);
        }
        return response;
    }

    public static WebResourceResponse onWebViewResponseWithHeaders(String sdkPackageName, WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse response) {
        String strA;
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                if (!aI || !aG.get()) {
                    Logger.d(r, "on webView response SafeDK not initialized");
                } else {
                    String string = webResourceRequest.getUrl().toString();
                    AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(sdkPackageName);
                    Logger.d(r, "on webView response with headers " + sdkPackageName + ", webview " + webView + ", url " + string + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                    if (webResourceRequest != null && webResourceRequest.getRequestHeaders() != null) {
                        if (webResourceRequest != null && webResourceRequest.getRequestHeaders() != null && webResourceRequest.getRequestHeaders().size() > 0 && webResourceRequest.getRequestHeaders().containsKey("Accept")) {
                            Logger.d(r, "web resource request accept header value is " + webResourceRequest.getRequestHeaders().get("Accept"));
                            if (!a(adNetworkDiscoveries.get(sdkPackageName), sdkPackageName, webView, string, webResourceRequest.getRequestHeaders())) {
                                e.a(sdkPackageName, webView, string, null, webResourceRequest.getRequestHeaders());
                            }
                            if (adNetworkDiscovery != null) {
                                AdNetworkDiscovery.WebViewResourceMatchingMethod webViewResourceMatchingMethodB = adNetworkDiscovery.b();
                                Logger.d(r, "on webView response with headers - webView resource matching method for " + sdkPackageName + " is " + webViewResourceMatchingMethodB.name());
                                if (webViewResourceMatchingMethodB == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO && (strA = adNetworkDiscovery.a(string, string, new WeakReference<>(webView))) != null) {
                                    a(webView, sdkPackageName, strA);
                                }
                            }
                            if (adNetworkDiscovery != null && adNetworkDiscovery.d().b(AdNetworkConfiguration.u)) {
                                String str = webResourceRequest.getRequestHeaders().get("Accept");
                                if (com.safedk.android.utils.k.z(string) || (str != null && str.contains("video"))) {
                                    Logger.d(r, "set active ad as video ad");
                                    e(sdkPackageName, BrandSafetyUtils.a(webView));
                                }
                            }
                        }
                    } else {
                        Logger.d(r, "web resource request is null");
                    }
                }
            } else {
                Logger.d(r, "Android SDK version too low.");
            }
        } catch (Throwable th) {
            try {
                new CrashReporter().caughtException(th);
                Logger.e(r, "Exception in on webView response with headers : ", th);
            } catch (Throwable th2) {
            }
        }
        return response;
    }

    private static void a(WebResourceResponse webResourceResponse, Map<String, List<String>> map) {
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            List<String> list = map.get(str);
            if (list != null && !list.isEmpty()) {
                map2.put(str, list.get(0));
            }
        }
        if (Build.VERSION.SDK_INT >= 21) {
            webResourceResponse.setResponseHeaders(map2);
        }
    }

    private static WebResourceResponse a(String str, String str2, WebResourceResponse webResourceResponse) {
        Throwable th;
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "follow webview response if needed SafeDK not initialized");
            } else {
                Logger.d(r, "follow webview response if needed for " + str + ", url " + str2);
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                Bundle bundle = new Bundle();
                if (adNetworkDiscovery != null && adNetworkDiscovery.a(str2, bundle)) {
                    if (webResourceResponse == null) {
                        URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
                        WebResourceResponse webResourceResponse2 = new WebResourceResponse(bundle.getString(a, "text/javascript"), bundle.getString(b, "UTF-8"), new com.safedk.android.internal.f(str, str2, uRLConnectionOpenConnection.getInputStream(), null, false));
                        try {
                            a(webResourceResponse2, uRLConnectionOpenConnection.getHeaderFields());
                            webResourceResponse = webResourceResponse2;
                        } catch (Throwable th2) {
                            th = th2;
                            webResourceResponse = webResourceResponse2;
                            Logger.d(r, "following webView response failed: " + th.getMessage(), th);
                        }
                    } else if (!(webResourceResponse.getData() instanceof com.safedk.android.internal.f)) {
                        webResourceResponse.setData(new com.safedk.android.internal.f(str, str2, webResourceResponse.getData(), null, false));
                    }
                    Logger.d(r, "following webView response " + str2 + " wrapping input stream in response: " + webResourceResponse + ", mime type: " + webResourceResponse.getMimeType() + ", encoding: " + webResourceResponse.getEncoding());
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return webResourceResponse;
    }

    public static InputStream a(String str, String str2, InputStream inputStream, Map<String, List<String>> map) {
        boolean z2 = false;
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "should follow input stream SafeDK not initialized");
                return inputStream;
            }
            Logger.d(r, "follow input stream if needed for " + str + ", url " + str2 + " ad network discoveries=" + adNetworkDiscoveries.keySet());
            if (a(str, AdNetworkConfiguration.P, false)) {
                onResourceLoaded(str, null, str2);
            }
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
            boolean z3 = adNetworkDiscovery != null && adNetworkDiscovery.a(str2);
            Logger.d(r, "should follow input stream? " + (adNetworkDiscovery != null ? Boolean.valueOf(z3) : "null"));
            if (adNetworkDiscovery != null) {
                boolean zD = adNetworkDiscovery.d(str2);
                boolean zA = a(str, AdNetworkConfiguration.k, false);
                Logger.d(r, "enforce close VIV value for sdk " + str + " is " + zA + ", is VIV returned " + zD + " for url " + str2);
                boolean zA2 = a(str, AdNetworkConfiguration.l, false);
                Logger.d(r, "enforce close value for sdk " + str + " is " + zA2 + " for url " + str2);
                if (z3) {
                    Logger.d(r, "following input stream for url " + str2);
                    if (zA2 || (zA && zD)) {
                        z2 = true;
                    }
                    return new com.safedk.android.internal.f(str, str2, inputStream, map, z2);
                }
                return inputStream;
            }
            Logger.d(r, "no discovery class for " + str + " or discovery class does not follow this url.");
            return inputStream;
        } catch (Throwable th) {
            try {
                Logger.e(r, th.getMessage(), th);
                new CrashReporter().caughtException(th);
                return inputStream;
            } catch (Throwable th2) {
                return inputStream;
            }
        }
    }

    @SDKDependancy(packageName = "okio")
    public static BufferedSource a(String str, String str2, BufferedSource bufferedSource, int i2) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "following source stream SafeDK not initialized");
            } else {
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.a(str2)) {
                    Logger.d(r, "following source stream for url " + str2);
                    bufferedSource = SafeDKSource.create(bufferedSource, i2);
                }
            }
        } catch (Throwable th) {
            Logger.e(r, th.getMessage(), th);
            new CrashReporter().caughtException(th);
        }
        return bufferedSource;
    }

    @AdNetworkDependency(className = "com.mintegral.msdk.thrid.okio.BufferedSource")
    public static com.mintegral.msdk.thrid.okio.BufferedSource a(String str, String str2, com.mintegral.msdk.thrid.okio.BufferedSource bufferedSource, int i2) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "following source stream SafeDK not initialized");
            } else {
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.a(str2)) {
                    Logger.d(r, "following source stream for url " + str2);
                    bufferedSource = SafeDKSourceMintegral.create(bufferedSource, i2);
                }
            }
        } catch (Throwable th) {
            Logger.e(r, th.getMessage(), th);
            new CrashReporter().caughtException(th);
        }
        return bufferedSource;
    }

    public static OutputStream a(String str, String str2, OutputStream outputStream) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "following output stream SafeDK not initialized");
            } else {
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.b(str2)) {
                    Logger.d(r, "following output stream for url " + str2);
                    outputStream = new com.safedk.android.internal.g(str, str2, outputStream);
                }
            }
        } catch (Throwable th) {
            try {
                Logger.e(r, th.getMessage(), th);
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
        return outputStream;
    }

    public static FileOutputStream a(String str, String str2, FileOutputStream fileOutputStream) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "following output stream for file SafeDK not initialized");
            } else {
                Logger.d(r, "follow output file stream if needed sdk = " + str + ", path = " + str2 + ", stream " + fileOutputStream);
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.b(str2)) {
                    Logger.d(r, "following output stream for file path " + str2);
                    fileOutputStream = new com.safedk.android.internal.e(str, str2, fileOutputStream);
                }
            }
        } catch (Throwable th) {
            try {
                Logger.e(r, th.getMessage(), th);
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
        return fileOutputStream;
    }

    public static boolean c(String str) {
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery == null) {
            return false;
        }
        return adNetworkDiscovery.a();
    }

    public static void onResourceLoaded(final String sdkPackageName, final WebView webView, final String resource) {
        try {
            if ((aI && aG.get()) || q) {
                if (q) {
                    c(sdkPackageName, webView, resource);
                } else {
                    aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.safedk.android.utils.k.b(CreativeInfoManager.r, "on resource loaded executor started " + sdkPackageName + " url: " + resource);
                            CreativeInfoManager.c(sdkPackageName, webView, resource);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
            Logger.e(r, th.getMessage(), th);
        }
    }

    public static void b(String str, String str2) {
        Set<String> hashSet = y.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            y.put(str, hashSet);
        }
        hashSet.add(str2);
    }

    public static List<CreativeInfo> a(WebView webView, String str, String str2) {
        if (!q && (!aI || !aG.get())) {
            return new ArrayList();
        }
        Logger.d(r, "adIdFoundOnResource started with ad id " + str2);
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery == null) {
            Logger.d(r, "adIdFoundOnResource - packageName: " + str + " does not corresponds to any ad network");
            return new ArrayList();
        }
        String strA = BrandSafetyUtils.a(webView);
        List<CreativeInfo> listA = a(adNetworkDiscovery, str2);
        Logger.d(r, "adIdFoundOnResource - ad id: " + str2 + " ci: " + listA);
        if (adNetworkDiscovery.d().b(AdNetworkConfiguration.E)) {
            b(str2, strA);
        }
        if (listA.size() == 0) {
            Logger.d(r, "adIdFoundOnResource - ci list is empty, exiting");
            return listA;
        }
        for (CreativeInfo creativeInfo : listA) {
            com.safedk.android.utils.k.b(r, "Ad identified, ci : " + creativeInfo);
            BrandSafetyUtils.AdType adTypeK = creativeInfo.K();
            creativeInfo.a(webView);
            if (adTypeK == BrandSafetyUtils.AdType.INTERSTITIAL || adTypeK == BrandSafetyUtils.AdType.BANNER || adTypeK == BrandSafetyUtils.AdType.MREC) {
                com.safedk.android.utils.k.b(r, "Ad identified, setting creative in ad finder, adType=" + adTypeK + ", click url=" + creativeInfo.M());
                a(creativeInfo, "exact_resource", str2);
                creativeInfo.b(B);
            } else if (strA != null) {
                Logger.d(r, "Linking ad id " + str2 + " to web view " + strA);
                D.put(strA, creativeInfo);
            }
        }
        adNetworkDiscovery.i(str2);
        return listA;
    }

    public static boolean a(String str, com.safedk.android.analytics.brandsafety.e eVar) {
        if (!aI || !aG.get()) {
            return false;
        }
        if (eVar.x() == null) {
            return false;
        }
        Iterator<String> it = y.keySet().iterator();
        while (it.hasNext()) {
            Set<String> set = y.get(it.next());
            if (set != null && set.contains(str)) {
                Iterator it2 = eVar.x().iterator();
                while (it2.hasNext()) {
                    if (set.contains((String) it2.next())) {
                        Logger.d(r, "shouldVerifyMatchingMultipleWebViews: found multiple webview addresses for one banner. webViewAddresses= " + set + ", views hierarchy: " + eVar.x());
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Set<String> d(String str) {
        if (!aI || !aG.get()) {
            return new HashSet();
        }
        if (str == null) {
            return new HashSet();
        }
        Iterator<String> it = y.keySet().iterator();
        while (it.hasNext()) {
            Set<String> set = y.get(it.next());
            if (set != null && set.contains(str)) {
                Logger.d(r, "getAllWebViewsForBanner: found multiple webviews. webviewAddress= " + str + ", addresses= " + set);
                return set;
            }
        }
        return new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str, WebView webView, String str2) {
        String str3;
        String strA;
        String strF = null;
        try {
            if (q || (aI && aG.get())) {
                String strE = com.safedk.android.utils.k.E(str2);
                if (webView != null) {
                    String strA2 = BrandSafetyUtils.a(webView);
                    Logger.d(r, "Resource loaded. sdk: " + str + ", webView: " + webView + " resource: " + strE);
                    a(str, strA2, str2);
                    str3 = strA2;
                } else {
                    Logger.d(r, "Resource loaded. sdk: " + str + ", webView: null , resource: " + strE);
                    str3 = null;
                }
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.b(strE, str3) && (strA = adNetworkDiscovery.a(strE, strE, new WeakReference<>(webView))) != null) {
                    Logger.d(r, "Resource loaded adId = " + strA + ", activity = " + com.safedk.android.utils.l.a(webView));
                    List<CreativeInfo> listA = a(webView, str, strA);
                    if (listA.size() > 0) {
                        strF = listA.get(0).F();
                    }
                }
                if (!a(adNetworkDiscovery, str, webView, str2, (Map<String, String>) null)) {
                    Logger.d(r, "calling resource url filter to handle loaded url");
                    e.a(str, webView, strE, strF, null);
                } else {
                    Logger.d(r, "should handle resource attachment returned true, don't call resource url filter to handle loaded url. sdk=" + str + ", resource=" + str2);
                }
            }
        } catch (Throwable th) {
            new CrashReporter().caughtException(th);
            Logger.d(r, "resource loaded failed", th);
        }
    }

    public static void a(String str, String str2, String str3) {
        if (aI && aG.get() && !str.equals("com.mintegral.msdk")) {
            if (str3.contains(n) || str3.contains(o)) {
                Logger.d(r, "addMintegralDspMultipleAdsDownstreamStruct - started, sdkPackageName= " + str + ", webViewAddress= " + str2 + ", url= " + str3);
                BannerFinder bannerFinderZ = SafeDK.getInstance().z();
                if (bannerFinderZ != null) {
                    List<CreativeInfo> listA = bannerFinderZ.a(str, str2);
                    if (listA != null && listA.size() > 0) {
                        Logger.d(r, "addMintegralDspMultipleAdsDownstreamStruct - found CIs by webView= " + listA);
                        for (CreativeInfo creativeInfo : listA) {
                            if (creativeInfo.ah()) {
                                Logger.d(r, "addMintegralDspMultipleAdsDownstreamStruct - CI is already multi, not adding /multiple_ads to CI= " + creativeInfo);
                            } else if (creativeInfo.h() != null && creativeInfo.h().contains(p)) {
                                Logger.d(r, "addMintegralDspMultipleAdsDownstreamStruct - already added /multiple_ads to CI= " + creativeInfo);
                            } else {
                                Logger.d(r, "addMintegralDspMultipleAdsDownstreamStruct - adding /multiple_ads to CI= " + creativeInfo);
                                creativeInfo.d(p);
                            }
                        }
                        return;
                    }
                    Logger.d(r, "addMintegralDspMultipleAdsDownstreamStruct - CI list is null or empty. sdkPackageName = " + str + ", webViewAddress = " + str2);
                }
            }
        }
    }

    private static void e(String str, String str2) {
        if (aI && aG.get()) {
            Logger.d(r, "set active ad in ad finder as video ad started, sdkPackageName = " + str + ", webViewAddress = " + str2);
            Iterator it = SafeDK.getInstance().x().values().iterator();
            while (it.hasNext()) {
                List<CreativeInfo> listA = ((com.safedk.android.analytics.brandsafety.a) it.next()).a(str, str2);
                if (listA != null && listA.size() > 0) {
                    for (CreativeInfo creativeInfo : listA) {
                        Logger.d(r, "set active ad in ad finder as video ad, ci: " + creativeInfo);
                        creativeInfo.d(true);
                    }
                } else {
                    Logger.d(r, "set active ad in ad finder as video ad, ci list is null or empty. sdkPackageName = " + str + ", webViewAddress = " + str2);
                }
            }
        }
    }

    public static void onWebViewPageFinished(String sdkPackage, WebView webView, String url) {
        Logger.d(r, "WebView page finished, WebView : " + webView.toString() + ", url " + url);
    }

    public static void onMaxAdViewCreated(MaxAdView maxAdView, MaxAdFormat adFormat, String adUnitId) {
        Logger.d(r, "Max ad view created: " + maxAdView + " ad format: " + adFormat + " ad unit id: " + adUnitId);
        if (maxAdView != null && adFormat != null) {
            if (adFormat == MaxAdFormat.BANNER || adFormat == MaxAdFormat.LEADER || adFormat == MaxAdFormat.MREC) {
                BannerFinder.a(adUnitId, maxAdView, adFormat == MaxAdFormat.MREC ? BrandSafetyUtils.AdType.MREC : BrandSafetyUtils.AdType.BANNER);
            }
        }
    }

    public static void a(MaxAdView maxAdView) {
        if (maxAdView != null) {
            String strE = com.safedk.android.utils.k.e(com.safedk.android.utils.f.L(), maxAdView.toString());
            if (strE != null) {
                Logger.d(r, "Max ad view destroyed: " + maxAdView + " ad unit id: " + strE + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                BannerFinder.a(strE, maxAdView);
            } else {
                Logger.d(r, "Max ad view destroyed: " + maxAdView);
                BannerFinder.a(maxAdView);
            }
        }
    }

    public static void onMaxNativeAdLoaded(final MaxNativeAdView maxAdView, final MaxAd ad2) {
        if (com.safedk.android.utils.k.c()) {
            aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.12
                @Override // java.lang.Runnable
                public void run() {
                    CreativeInfoManager.b(maxAdView, ad2);
                }
            });
        } else {
            b(maxAdView, ad2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        if (aI && aG.get() && maxAd != null) {
            String adUnitId = maxAd.getAdUnitId();
            Bundle bundleA = com.safedk.android.analytics.brandsafety.creatives.discoveries.c.a(maxAd);
            if (bundleA != null) {
                String string = bundleA.getString("eventId");
                String string2 = bundleA.getString("sdk");
                String string3 = bundleA.getString("bidResponse");
                Logger.d(r, "Max native ad loaded: " + maxNativeAdView + " ad unit id: " + adUnitId + ", network: " + maxAd.getNetworkName() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                NativeFinder nativeFinderB = SafeDK.getInstance().B();
                if (nativeFinderB != null && maxNativeAdView != null) {
                    nativeFinderB.a(string, string2, maxNativeAdView);
                }
                b(string2, string3, maxNativeAdView);
            }
        }
    }

    public static void onMaxNativeAdCreated(MaxNativeAdView maxAdView) {
        NativeFinder nativeFinderB;
        if (aI && aG.get()) {
            Logger.d(r, "Max native ad created: " + maxAdView);
            if (maxAdView != null && (nativeFinderB = SafeDK.getInstance().B()) != null) {
                nativeFinderB.a(maxAdView);
            }
        }
    }

    private static boolean a(AdNetworkDiscovery adNetworkDiscovery, String str, WebView webView, String str2, Map<String, String> map) {
        boolean z2 = false;
        if (!aI || !aG.get()) {
            return false;
        }
        String strA = BrandSafetyUtils.a(webView);
        BannerFinder bannerFinderZ = SafeDK.getInstance() != null ? SafeDK.getInstance().z() : null;
        boolean z3 = webView != null && (com.safedk.android.utils.k.a((float) webView.getWidth(), (float) webView.getHeight()) || (bannerFinderZ != null && bannerFinderZ.i(strA)));
        Logger.d(r, "should handle resource attachment started sdk=" + str + ", webview= " + webView + ", resource=" + str2 + ", headers=" + map + " is banner=" + z3);
        if (adNetworkDiscovery != null) {
            AdNetworkDiscovery.WebViewResourceMatchingMethod webViewResourceMatchingMethodB = adNetworkDiscovery.b();
            Logger.d(r, "should handle resource attachment, matching method for " + str + " is " + webViewResourceMatchingMethodB.name());
            if (webViewResourceMatchingMethodB == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO) {
                String strA2 = adNetworkDiscovery.a(str2, new WeakReference<>(webView));
                if (strA2 != null) {
                    Logger.d(r, "should handle resource attachment, get Ad Id For Resource returned ad id: " + strA2);
                    List<CreativeInfo> arrayList = new ArrayList<>();
                    CreativeInfo creativeInfo = x.get(strA2);
                    if (creativeInfo != null) {
                        arrayList.add(creativeInfo);
                        if (creativeInfo.ah()) {
                            arrayList = z.get(strA2);
                        }
                    } else {
                        Logger.d(r, "should handle resource attachment, resource matching: no CI for " + strA2);
                        if (SafeDK.getInstance() != null) {
                            Iterator it = SafeDK.getInstance().x().values().iterator();
                            while (true) {
                                List<CreativeInfo> list = arrayList;
                                if (!it.hasNext()) {
                                    arrayList = list;
                                    break;
                                }
                                com.safedk.android.analytics.brandsafety.a aVar = (com.safedk.android.analytics.brandsafety.a) it.next();
                                arrayList = aVar.c(str, strA2);
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    Logger.d(r, "should handle resource attachment, found CI in " + aVar.a() + " finder for ad ID: " + strA2);
                                    break;
                                }
                                arrayList = aVar.a(str, strA);
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    Logger.d(r, "should handle resource attachment, found CI in " + aVar.a() + " finder for webview: " + strA);
                                    break;
                                }
                            }
                        }
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        return false;
                    }
                    Logger.d(r, "attaching resource for ad id " + strA2);
                    if (e.a(str, str2, map)) {
                        if (com.safedk.android.utils.k.b(str2, map)) {
                            if (!str2.startsWith("video:")) {
                                str2 = "video:" + str2;
                            }
                            Logger.d(r, "video resource found : " + str2);
                        }
                        Logger.d(r, "should handle resource attachment ci ids are: " + CreativeInfo.a(arrayList, "adID"));
                        for (CreativeInfo creativeInfo2 : arrayList) {
                            if (strA2.equals(creativeInfo2.L())) {
                                String strA3 = BrandSafetyUtils.a(webView);
                                com.safedk.android.analytics.brandsafety.c cVarB = SafeDK.getInstance().a(creativeInfo2.K()).b(strA);
                                if (cVarB != null && cVarB.x() != null && cVarB.x().contains(strA3)) {
                                    Logger.d(r, "adding for ad id " + strA2 + " webview address: " + strA3 + " resource: " + str2);
                                    creativeInfo2.y(str2);
                                    z2 = true;
                                } else {
                                    Logger.d(r, "not adding for ad id " + strA2 + " due to webview address difference. webview address: " + strA3 + ", ci matching object address : " + creativeInfo2.af() + ", resource: " + str2);
                                }
                            }
                        }
                        if (!z2) {
                            if (z3) {
                                e.a(str, webView, str2, map);
                            } else {
                                e.a(str, webView, str2, map, strA2);
                            }
                        }
                    } else if (e.a(str, str2)) {
                        if (z3) {
                            e.a(str, webView, str2, map);
                        } else {
                            e.a(str, webView, str2, map, strA2);
                        }
                    }
                } else if (z3) {
                    e.a(str, webView, str2, map);
                }
            } else if (webViewResourceMatchingMethodB == AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP && webView != null) {
                e.a(str, webView, str2, map);
            } else {
                Logger.d(r, "should handle resource attachment returns false");
                return false;
            }
            return true;
        }
        Logger.d(r, "should handle resource attachment returns false");
        return false;
    }

    public static void a(String str, String str2, String str3, Map<String, List<String>> map) {
        a(str, str2, str3, map, (String) null);
    }

    public static void a(final String str, final String str2, final String str3, final Map<String, List<String>> map, final String str4) {
        try {
            if ((aI && aG.get()) || q) {
                Logger.d(r, "ad fetched package: " + str + " url: " + str2 + " , content size=" + str3.length());
                if (a(str, AdNetworkConfiguration.S, false)) {
                    Logger.d(r, "ad fetched package: " + str + " searching for VastAdTagUri");
                    f.b(str3);
                }
                if (q) {
                    Logger.d(r, "ad fetched executor service started " + str + " url: " + str2);
                    b(str, str2, str3, map, null, str4);
                } else {
                    aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.13
                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.d(CreativeInfoManager.r, "ad fetched executor service started " + str + " url: " + str2);
                            CreativeInfoManager.b(str, str2, str3, map, null, str4);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            Logger.e(r, th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2, String str3, Map<String, List<String>> map, com.safedk.android.analytics.brandsafety.creatives.discoveries.c.a aVar, String str4) {
        try {
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
            if (adNetworkDiscovery != null) {
                if (str3.length() > 204800 || str2.endsWith(".gif") || str2.endsWith(".mp4") || str2.endsWith(".jpg") || str2.endsWith(".jpeg")) {
                    Logger.d(r, "ad fetched Impl sdk: " + str + " url: " + str2 + " , content size=" + str3.length());
                } else {
                    com.safedk.android.utils.k.b(r, "ad fetched Impl sdk: " + str + ", originalUrl: " + str2 + " eventId: " + (aVar == null ? "" : aVar.a) + ", value: " + str3);
                }
                long jNanoTime = System.nanoTime();
                List<CreativeInfo> listA = adNetworkDiscovery.a(str2, str3, map, aVar);
                int size = listA != null ? listA.size() : 0;
                Logger.d(r, "ad network discovery generate info sdk " + str + " took " + ((System.nanoTime() - jNanoTime) / 1000000) + " ms, number of CIs: " + size);
                if (size > 0) {
                    for (CreativeInfo creativeInfo : listA) {
                        if (creativeInfo.J()) {
                            Logger.d(r, "ci is empty");
                        } else {
                            if (str4 != null) {
                                creativeInfo.u("isci=(" + str4 + ")");
                            }
                            Logger.d(r, "ci saved id=" + creativeInfo.L() + ", is multi ad? " + creativeInfo.ah() + ", video url=" + creativeInfo.H());
                            if (b(creativeInfo)) {
                                adNetworkDiscovery.h(creativeInfo.L());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            Logger.d(r, "no discovery object found for SDK " + str);
        } catch (Throwable th) {
            try {
                new CrashReporter().caughtException(th);
                Logger.e(r, "Exception in ad fetch: " + th.getMessage(), th);
            } catch (Throwable th2) {
            }
        }
    }

    public static void a(CreativeInfo creativeInfo) {
        List<CreativeInfo> arrayList = z.get(creativeInfo.L());
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            z.put(creativeInfo.L(), arrayList);
        }
        Logger.d(r, "storing creative info to multi ad CI list: " + creativeInfo);
        arrayList.add(creativeInfo);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0038 */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:37:0x00da */
    public static boolean b(CreativeInfo creativeInfo) {
        boolean z2 = false;
        if (q || (aI && aG.get())) {
            if (creativeInfo != null && creativeInfo.L() != null) {
                synchronized (x) {
                    if (creativeInfo.ah()) {
                        a(creativeInfo);
                        if (!x.containsKey(creativeInfo.L())) {
                            boolean zA = a(creativeInfo.Q(), AdNetworkConfiguration.H, true);
                            if (!x.containsKey(creativeInfo.L()) && !zA && creativeInfo.ad()) {
                                Logger.d(r, "store Creative Info CI already exists, do not overwrite it. ID: " + creativeInfo.L());
                            } else {
                                x.put(creativeInfo.L(), creativeInfo);
                                Logger.d(r, "store Creative Info CI stored, sdkPackageName = " + creativeInfo.Q() + ", ID: " + creativeInfo.L());
                                if (creativeInfo.a(B)) {
                                    Logger.d(r, "store Creative Info storing creative info with hashcode: " + creativeInfo.S() + ", CI: " + creativeInfo);
                                } else {
                                    Logger.d(r, "store Creative Info creative info content hashcode is null, cannot store it.");
                                }
                                z2 = true;
                            }
                        }
                    } else {
                        boolean zA2 = a(creativeInfo.Q(), AdNetworkConfiguration.H, true);
                        if (!x.containsKey(creativeInfo.L())) {
                            x.put(creativeInfo.L(), creativeInfo);
                            Logger.d(r, "store Creative Info CI stored, sdkPackageName = " + creativeInfo.Q() + ", ID: " + creativeInfo.L());
                            if (creativeInfo.a(B)) {
                                Logger.d(r, "store Creative Info storing creative info with hashcode: " + creativeInfo.S() + ", CI: " + creativeInfo);
                            } else {
                                Logger.d(r, "store Creative Info creative info content hashcode is null, cannot store it.");
                            }
                            z2 = true;
                        } else {
                            x.put(creativeInfo.L(), creativeInfo);
                            Logger.d(r, "store Creative Info CI stored, sdkPackageName = " + creativeInfo.Q() + ", ID: " + creativeInfo.L());
                            if (creativeInfo.a(B)) {
                                Logger.d(r, "store Creative Info storing creative info with hashcode: " + creativeInfo.S() + ", CI: " + creativeInfo);
                            } else {
                                Logger.d(r, "store Creative Info creative info content hashcode is null, cannot store it.");
                            }
                            z2 = true;
                        }
                    }
                }
            } else {
                Logger.d(r, "store Creative Info creative info is null or CIs ID is null, cannot store it.");
            }
        }
        return z2;
    }

    public static boolean b(WebView webView, String str, String str2) {
        if (!aI || !aG.get()) {
            return false;
        }
        Logger.d(r, "adIdFoundOnDataLoaded started with ad id " + str2);
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery == null) {
            Logger.d(r, "adIdFoundOnDataLoaded - packageName: " + str + " does not corresponds to any ad network");
            return false;
        }
        String strA = BrandSafetyUtils.a(webView);
        List<CreativeInfo> listA = a(adNetworkDiscovery, str2);
        Logger.d(r, "adIdFoundOnDataLoaded - data loaded to webView ad id: " + str2 + " ci: " + listA);
        if (listA.size() == 0) {
            Logger.d(r, "adIdFoundOnDataLoaded - ci list is empty, exiting");
            return false;
        }
        for (CreativeInfo creativeInfo : listA) {
            if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.K() == BrandSafetyUtils.AdType.MREC) {
                creativeInfo.b(B);
                creativeInfo.a(webView);
                a(creativeInfo, "exact_resource", str2);
                if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                    SafeDKWebAppInterface.a(strA);
                    e.a(strA);
                }
            }
        }
        return true;
    }

    public static void a(final String str, final String str2, final WebView webView, final String str3) {
        try {
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str3);
            if (adNetworkDiscovery != null) {
                adNetworkDiscovery.a(webView);
            }
            if (!aI || !aG.get()) {
                Logger.d(r, "data loaded to webView SafeDK not initialized for package: " + str3 + " and webview: " + webView);
                return;
            }
            if (str2 == null) {
                Logger.d(r, "data loaded to webView is null for package: " + str3 + " and webview: " + webView);
                return;
            }
            final String strG = com.safedk.android.utils.k.G(str2);
            Logger.d(r, "data loaded to webView " + webView + ", package: " + str3 + ", baseUrl: " + str + ", content size is " + strG.length());
            com.safedk.android.utils.k.b(r, "data loaded to webView: " + webView + ", package: " + str3 + ", value: " + strG);
            aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.14
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AdNetworkDiscovery adNetworkDiscovery2 = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str3);
                        if (adNetworkDiscovery2 != null) {
                            String strA = adNetworkDiscovery2.a(strG, str, new WeakReference<>(webView));
                            Logger.d(CreativeInfoManager.r, "data loaded to webView ad id " + strA);
                            String strA2 = BrandSafetyUtils.a(webView);
                            if (strA != null) {
                                if (CreativeInfoManager.b(webView, str3, strA)) {
                                    adNetworkDiscovery2.i(strA);
                                    return;
                                }
                                return;
                            }
                            int iC = adNetworkDiscovery2.c(str2);
                            Logger.d(CreativeInfoManager.r, String.format("Trying to match by hashcode: %s .contentHashCodeToCreatives size: %s", Integer.valueOf(iC), Integer.valueOf(CreativeInfoManager.B.size())));
                            if (iC == 0) {
                                Logger.d(CreativeInfoManager.r, "hashcode 0, with value: " + str2);
                            }
                            for (CreativeInfo creativeInfo : CreativeInfoManager.b(iC)) {
                                Logger.d(CreativeInfoManager.r, "getting Base64 resources");
                                ArrayList arrayListI = com.safedk.android.utils.k.i(str2);
                                if (arrayListI != null && arrayListI.size() > 0) {
                                    creativeInfo.b(arrayListI);
                                }
                                creativeInfo.a(webView);
                                if (!adNetworkDiscovery2.d().b(AdNetworkConfiguration.D)) {
                                    synchronized (CreativeInfoManager.x) {
                                        CreativeInfoManager.x.remove(creativeInfo.L());
                                    }
                                }
                                if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                                    SafeDKWebAppInterface.a(strA2);
                                    e.a(strA2);
                                }
                                if (TextUtils.isEmpty(strA2)) {
                                    Logger.d(CreativeInfoManager.r, "webView address is empty - can't link creative info to webview");
                                }
                                Logger.d(CreativeInfoManager.r, "linking " + creativeInfo.S() + " to web view " + strA2);
                                CreativeInfoManager.D.put(strA2, creativeInfo);
                                if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.K() == BrandSafetyUtils.AdType.MREC) {
                                    CreativeInfoManager.b(creativeInfo, "exact_markup", creativeInfo.S());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        new CrashReporter().caughtException(th);
                        Logger.d(CreativeInfoManager.r, "Exception in data loaded to webView : ", th);
                    }
                }
            });
        } catch (Throwable th) {
            try {
                Logger.d(r, "Exception in data loaded to webView : ", th);
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    public static List<CreativeInfo> a(AdNetworkDiscovery adNetworkDiscovery, String str) {
        CreativeInfo creativeInfoRemove;
        if (!q && (!aI || !aG.get())) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (x) {
            if (adNetworkDiscovery.d().b(AdNetworkConfiguration.D)) {
                creativeInfoRemove = x.get(str);
                if (creativeInfoRemove != null) {
                    Logger.d(r, "get CIs by ad id, reset expiration time as network support prefetch reuse. ci id = " + creativeInfoRemove.L());
                    creativeInfoRemove.ac();
                }
            } else {
                creativeInfoRemove = x.remove(str);
            }
        }
        if (creativeInfoRemove != null) {
            com.safedk.android.utils.k.b(r, "get CIs by ad id, ci: " + creativeInfoRemove);
            if (!creativeInfoRemove.ah()) {
                arrayList.add(creativeInfoRemove);
            } else {
                List<CreativeInfo> listRemove = z.remove(str);
                if (listRemove != null) {
                    arrayList.addAll(listRemove);
                }
            }
        }
        Logger.d(r, "get CIs by ad id, number of CIs: " + arrayList.size() + ", ad id: " + str);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<CreativeInfo> b(int i2) {
        List<CreativeInfo> listRemove;
        ArrayList arrayList = new ArrayList();
        CreativeInfo creativeInfoRemove = B.remove(Integer.valueOf(i2));
        if (creativeInfoRemove != null) {
            arrayList.add(creativeInfoRemove);
            if (creativeInfoRemove.ah() && (listRemove = z.remove(creativeInfoRemove.L())) != null) {
                arrayList.addAll(listRemove);
            }
        }
        Logger.d(r, "get CIs by hash code, number of CIs: " + arrayList.size() + ", hash code: " + i2);
        return arrayList;
    }

    public static List<CreativeInfo> e(String str) {
        return z.remove(str);
    }

    public static void b(final String str, final String str2, final String str3) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "File output stream completed SafeDK not initialized");
            } else {
                Logger.d(r, "File output stream completed " + str + " , " + str2);
                aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.15
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                if (adNetworkDiscovery.d().b(AdNetworkConfiguration.x)) {
                                    CreativeInfoManager.b(str, str2, str3, null, null, null);
                                } else {
                                    adNetworkDiscovery.d(str2, str3);
                                }
                            } else {
                                Logger.d(CreativeInfoManager.r, "no discovery object for SDK " + str);
                            }
                        } catch (Throwable th) {
                            new CrashReporter().caughtException(th);
                            Logger.e(CreativeInfoManager.r, th.getMessage(), th);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            try {
                Logger.e(r, th.getMessage(), th);
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    public static void c(final String str, final String str2, final String str3) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "handling output stream SafeDK not initialized");
            } else {
                aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.16
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                String strE = adNetworkDiscovery.e(str2, str3);
                                if (strE != null) {
                                    for (CreativeInfo creativeInfo : CreativeInfoManager.a(adNetworkDiscovery, strE)) {
                                        if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.K() == BrandSafetyUtils.AdType.MREC) {
                                            CreativeInfoManager.a(creativeInfo, "exact_ad_id", strE);
                                            Logger.d(CreativeInfoManager.r, "set CI in ad finder: " + creativeInfo);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            Logger.d(CreativeInfoManager.r, "no discovery object for SDK " + str);
                        } catch (Throwable th) {
                            new CrashReporter().caughtException(th);
                            Logger.e(CreativeInfoManager.r, th.getMessage(), th);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.e(r, "Exception handling output stream : " + th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    public static CreativeInfo c(String str, String str2) {
        try {
            if (!aI || !aG.get()) {
                return null;
            }
            CreativeInfo creativeInfoRemove = D.remove(str2);
            if (creativeInfoRemove != null) {
                if (creativeInfoRemove.L() != null && !adNetworkDiscoveries.get(str).d().b(AdNetworkConfiguration.D)) {
                    synchronized (x) {
                        x.remove(creativeInfoRemove.L());
                    }
                }
                creativeInfoRemove.b(B);
                return creativeInfoRemove;
            }
            return creativeInfoRemove;
        } catch (Throwable th) {
            Logger.e(r, th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
            return null;
        }
    }

    private static void d(final String str, final String str2, final String str3) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "handle shown ad SafeDK not initialized");
            } else {
                aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.17
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                String strC = adNetworkDiscovery.c(str3, str2);
                                if (strC != null) {
                                    Logger.d(CreativeInfoManager.r, "handle shown ad - adId = " + strC);
                                    for (CreativeInfo creativeInfo : CreativeInfoManager.a(adNetworkDiscovery, strC)) {
                                        Logger.d(CreativeInfoManager.r, "clickUrl = " + creativeInfo.M());
                                        if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.K() == BrandSafetyUtils.AdType.MREC) {
                                            CreativeInfoManager.a(creativeInfo, "exact_resource", strC);
                                            creativeInfo.b(CreativeInfoManager.B);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            Logger.d(CreativeInfoManager.r, "no discovery object for SDK " + str);
                        } catch (Throwable th) {
                            new CrashReporter().caughtException(th);
                            Logger.d(CreativeInfoManager.r, "Exception when handling shown ad : " + th.getMessage(), th);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.d(r, "handling shown ad failed", th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    public static void a(final String str, final String str2, final BrandSafetyEvent.AdFormatType adFormatType, final Object obj) {
        try {
            if (aI && aG.get()) {
                aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.18
                    @Override // java.lang.Runnable
                    public void run() {
                        String strC;
                        try {
                            Logger.d(CreativeInfoManager.r, "handling shown ad by api, sdk: " + str + ", message: " + str2 + ", ad format type: " + adFormatType + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null && (strC = adNetworkDiscovery.c(str2, str2)) != null) {
                                com.safedk.android.utils.k.b(CreativeInfoManager.r, "ad id: " + strC);
                                for (CreativeInfo creativeInfo : CreativeInfoManager.a(adNetworkDiscovery, strC)) {
                                    if (adFormatType == BrandSafetyEvent.AdFormatType.a || adFormatType == BrandSafetyEvent.AdFormatType.g) {
                                        creativeInfo.a(obj);
                                        CreativeInfoManager.a(creativeInfo, "exact_ad_id", strC);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            new CrashReporter().caughtException(th);
                            Logger.d(CreativeInfoManager.r, "handling shown ad by api failed", th);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.d(r, "Exception handling shown ad by api :" + th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    public static List<CreativeInfo> a(String str, Set<String> set) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "SafeDK not initialized");
                return null;
            }
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
            if (adNetworkDiscovery != null) {
                Pair<String, List<String>> pairA = adNetworkDiscovery.a(set);
                if (pairA != null) {
                    String str2 = (String) pairA.first;
                    List list = (List) pairA.second;
                    Collections.sort(list);
                    Logger.d(r, "adId = " + str2);
                    List<CreativeInfo> listA = a(adNetworkDiscovery, str2);
                    for (CreativeInfo creativeInfo : listA) {
                        creativeInfo.a(list);
                        Logger.d(r, "clickUrl = " + creativeInfo.M());
                        if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.K() == BrandSafetyUtils.AdType.MREC) {
                            creativeInfo.b(B);
                        }
                    }
                    return listA;
                }
            } else {
                Logger.d(r, "no discovery object for SDK " + str);
            }
            return null;
        } catch (Throwable th) {
            new CrashReporter().caughtException(th);
            Logger.e(r, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(CreativeInfo creativeInfo, String str, int i2) {
        a(creativeInfo, str, i2 + "");
    }

    public static void a(CreativeInfo creativeInfo, String str, String str2) {
        boolean zA;
        if (aI && aG.get()) {
            if (creativeInfo.V() != null) {
                Logger.d(r, "setting creative in ad finder - ci already have matching method. ci: " + creativeInfo);
                return;
            }
            com.safedk.android.utils.k.b(r, "setting creative in ad finder, ci id =" + creativeInfo.L());
            com.safedk.android.analytics.brandsafety.a aVarA = SafeDK.getInstance().a(creativeInfo.K());
            if (aVarA != null) {
                if (a(creativeInfo.Q(), AdNetworkConfiguration.W, true)) {
                    zA = aVarA.a(new o(creativeInfo, str, str2));
                } else {
                    zA = aVarA.a(new o(creativeInfo, str, null));
                }
                Logger.d(r, "setting creative in ad finder updating ci " + zA + ", matching method=" + str + ", ad id=" + creativeInfo.L() + ", ad type=" + creativeInfo.K());
                return;
            }
            Logger.d(r, "setting creative in ad finder - cannot update ad finder");
        }
    }

    public static void d(String str, String str2) {
        if (aI && aG.get()) {
            Logger.d(r, "request to stop take screenshots from current interstitial impression received for package " + str);
            InterstitialFinder interstitialFinderY = SafeDK.getInstance().y();
            if (interstitialFinderY == null) {
                Logger.d(r, "interstitial finder is null, exiting");
            } else {
                interstitialFinderY.b(str, str2, false);
            }
        }
    }

    public static void a(BrandSafetyUtils.AdType adType, String str) {
        if (aI && aG.get()) {
            Logger.d(r, "request to stop take screenshots from current " + adType.name() + " impression received");
            BannerFinder bannerFinder = (BannerFinder) SafeDK.getInstance().a(adType);
            if (bannerFinder == null) {
                Logger.d(r, adType.name() + " finder is null, exiting");
            } else {
                bannerFinder.l(str);
            }
        }
    }

    private static void f(String str, String str2) {
        CreativeInfo creativeInfoRemove;
        if (adNetworkDiscoveries.get(str).d().b(AdNetworkConfiguration.D)) {
            synchronized (x) {
                creativeInfoRemove = x.remove(str2);
            }
            if (creativeInfoRemove != null) {
                creativeInfoRemove.b(B);
                creativeInfoRemove.c(D);
            }
        }
    }

    public static void a(final String str, final Object obj, final Object obj2) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "Media player set data source event SafeDK not initialized");
            } else {
                aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.19
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Logger.d(CreativeInfoManager.r, "Media player set data source event received " + obj + ", video file " + obj2);
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                adNetworkDiscovery.b(obj, obj2);
                            } else {
                                Logger.d(CreativeInfoManager.r, "no discovery object found for SDK " + str);
                            }
                        } catch (Throwable th) {
                            try {
                                new CrashReporter().caughtException(th);
                                Logger.e(CreativeInfoManager.r, th.getMessage());
                            } catch (Throwable th2) {
                            }
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.e(r, th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    public static void a(final String str, final Object obj) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "media player start SafeDK not initialized");
            } else {
                aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Logger.d(CreativeInfoManager.r, "media player start event " + obj);
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                String strB = adNetworkDiscovery.b(obj);
                                if (strB != null) {
                                    for (CreativeInfo creativeInfo : CreativeInfoManager.a(adNetworkDiscovery, strB)) {
                                        creativeInfo.a(obj);
                                        Logger.d(CreativeInfoManager.r, "calling set creative in ad finder after media player start called. video url: " + creativeInfo.H());
                                        CreativeInfoManager.a(creativeInfo, "exact_video", strB);
                                    }
                                    return;
                                }
                                return;
                            }
                            Logger.d(CreativeInfoManager.r, "no discovery object found for SDK " + str);
                        } catch (Throwable th) {
                            try {
                                new CrashReporter().caughtException(th);
                                Logger.d(CreativeInfoManager.r, "Media player start event error ", th);
                            } catch (Throwable th2) {
                            }
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.d(r, "Media player start event error ", th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    public static void b(final String str, final Object obj, final Object obj2) {
        try {
            Logger.d(r, "Ad Object ready");
            if (!aI || !aG.get()) {
                Logger.d(r, "Ad Object ready SafeDK not initialized");
                Logger.printStackTrace(r);
            } else {
                aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.d(CreativeInfoManager.r, "Executor started " + str + " ad instance: " + obj + ", matching object: " + obj2 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                        CreativeInfoManager.d(str, obj, obj2);
                    }
                });
            }
        } catch (Throwable th) {
            Logger.e(r, th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(String str, Object obj, Object obj2) {
        try {
            Logger.d(r, "ad object ready impl " + obj);
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
            if (adNetworkDiscovery != null) {
                CreativeInfo creativeInfoA = adNetworkDiscovery.a(obj);
                if (creativeInfoA != null) {
                    creativeInfoA.a(obj2);
                    if (BrandSafetyUtils.AdType.INTERSTITIAL.equals(creativeInfoA.K()) || BrandSafetyUtils.AdType.NATIVE.equals(creativeInfoA.K()) || BrandSafetyUtils.AdType.BANNER.equals(creativeInfoA.K()) || BrandSafetyUtils.AdType.MREC.equals(creativeInfoA.K())) {
                        Logger.d(r, "calling set creative in ad finder with " + creativeInfoA);
                        a(creativeInfoA, "exact_ad_object", "");
                    }
                    f(str, creativeInfoA.L());
                    return;
                }
                Logger.d(r, "no CI returned.");
                adNetworkDiscovery.a(obj, obj2);
                return;
            }
            Logger.d(r, "ad object ready impl no discovery object for SDK " + str);
        } catch (Throwable th) {
            new CrashReporter().caughtException(th);
            Logger.d(r, "ad object ready impl error ", th);
        }
    }

    public static void onVideoCompleted(final String sdkPackageName, final Object source) {
        if (com.safedk.android.utils.k.c()) {
            aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.4
                @Override // java.lang.Runnable
                public void run() {
                    CreativeInfoManager.c(sdkPackageName, source);
                }
            });
        } else {
            c(sdkPackageName, source);
        }
    }

    public static void f(String str) {
        SafeDK safeDK = SafeDK.getInstance();
        if (safeDK != null && safeDK.y() != null) {
            safeDK.y().j(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str, Object obj) {
        if (aI && aG.get()) {
            Logger.d(r, "Video completed event sdk=" + str + ", source " + obj + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            SafeDK safeDK = SafeDK.getInstance();
            if (safeDK != null && safeDK.y() != null) {
                safeDK.y().a(str, obj);
            }
        }
    }

    public static void a(final String str, final String str2, final boolean z2) {
        if (com.safedk.android.utils.k.c()) {
            aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.5
                @Override // java.lang.Runnable
                public void run() {
                    CreativeInfoManager.c(str, str2, z2);
                }
            });
        } else {
            c(str, str2, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str, String str2, boolean z2) {
        if (aI && aG.get()) {
            Logger.d(r, "Video completed event sdk=" + str + ", view address=" + str2 + ", completed? " + z2);
            SafeDK safeDK = SafeDK.getInstance();
            if (safeDK != null) {
                Iterator it = safeDK.x().values().iterator();
                while (it.hasNext()) {
                    ((com.safedk.android.analytics.brandsafety.a) it.next()).a(str, str2, z2);
                }
            }
        }
    }

    public static void onViewClicked(final String sdkPackageName, final View view) {
        Logger.d(r, "View clicked event sdk=" + sdkPackageName + ", view id = " + Integer.toString(view.getId(), 16));
        if (com.safedk.android.utils.k.c()) {
            aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.6
                @Override // java.lang.Runnable
                public void run() {
                    CreativeInfoManager.b(sdkPackageName, view);
                }
            });
        } else {
            c(sdkPackageName, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, View view) {
        try {
            Logger.d(r, "View clicked event sdk=" + str + ", view id = " + Integer.toString(view.getId(), 16) + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            if (aI && aG.get()) {
                if (view == null) {
                    Logger.d(r, "View clicked event sdk=" + str + ", view=null, exiting.");
                } else {
                    AdNetworkDiscovery adNetworkDiscoveryH = h(str);
                    if (adNetworkDiscoveryH != null) {
                        adNetworkDiscoveryH.d(view);
                    } else {
                        Logger.d(r, "clicked from unsupported SDK: " + str);
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e(r, "View clicked event exception", th);
        }
    }

    public static boolean onViewTouched(final String sdkPackageName, final View view, final MotionEvent motionEvent) {
        Logger.d(r, "View touched event sdk=" + sdkPackageName + ", view id = " + Integer.toString(view.getId(), 16) + ", motion event=" + motionEvent.toString());
        if (!aI || !aG.get()) {
            return false;
        }
        if (view == null) {
            Logger.d(r, "View touched event sdk=" + sdkPackageName + ", view=null, exiting.");
            return false;
        }
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 11) {
            Logger.d(r, "View touched event sdk=" + sdkPackageName + ", motion event=" + motionEvent.getAction() + ". exiting.");
            return false;
        }
        if (com.safedk.android.utils.k.c()) {
            aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.7
                @Override // java.lang.Runnable
                public void run() {
                    CreativeInfoManager.b(sdkPackageName, view, motionEvent);
                }
            });
        } else {
            b(sdkPackageName, view, motionEvent);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, View view, MotionEvent motionEvent) {
        try {
            Logger.d(r, "onViewTouchedImpl started, sdkPackageName = " + str + ", view = " + view + ", motionEvent = " + motionEvent + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            AdNetworkDiscovery adNetworkDiscoveryH = h(str);
            if (adNetworkDiscoveryH != null) {
                adNetworkDiscoveryH.e(view);
            } else {
                Logger.d(r, "View touched event clicked from unsupported SDK: " + str);
            }
        } catch (Throwable th) {
            Logger.e(r, "View touched event exception", th);
        }
    }

    public static boolean g(String str) {
        return com.safedk.android.utils.k.a(str, l) && str.contains(k);
    }

    /* JADX INFO: Removed unreachable split cross block B:27:0x0016 */
    public static synchronized void a(final String str, final String str2, final String str3, final String str4, final String str5) {
        try {
            if (!aI || !aG.get()) {
                Logger.d(r, "updating creative info details SafeDK not initialized");
            } else {
                aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.8
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.d(CreativeInfoManager.r, "updating creative info details from Max, sdk=" + str + ", placement id=" + str2 + ", creative id=" + str3 + ", ad format=" + str5);
                        AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                        if (adNetworkDiscovery != null) {
                            adNetworkDiscovery.a(str2, str3, str4, str5);
                        } else {
                            Logger.d(CreativeInfoManager.r, "no discovery object for SDK " + str);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.e(r, th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    public static AdNetworkDiscovery h(String str) {
        if (!aI || !aG.get()) {
            return null;
        }
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery == null) {
            return null;
        }
        return adNetworkDiscovery;
    }

    public static com.safedk.android.analytics.brandsafety.creatives.a i(String str) {
        if (!aI || !aG.get()) {
            return null;
        }
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery != null) {
            return adNetworkDiscovery.d();
        }
        return null;
    }

    public static boolean a(String str, AdNetworkConfiguration adNetworkConfiguration, boolean z2) {
        AdNetworkDiscovery adNetworkDiscovery;
        if (aI && aG.get() && str != null && (adNetworkDiscovery = adNetworkDiscoveries.get(str)) != null && adNetworkDiscovery.d() != null && adNetworkDiscovery.d().a(adNetworkConfiguration)) {
            return adNetworkDiscovery.d().b(adNetworkConfiguration);
        }
        return z2;
    }

    public static long a(String str, AdNetworkConfiguration adNetworkConfiguration, long j2) {
        AdNetworkDiscovery adNetworkDiscovery;
        if (aI && aG.get() && str != null && (adNetworkDiscovery = adNetworkDiscoveries.get(str)) != null && adNetworkDiscovery.d() != null && adNetworkDiscovery.d().a(adNetworkConfiguration)) {
            return adNetworkDiscovery.d().e(adNetworkConfiguration);
        }
        return j2;
    }

    public static String a(String str, AdNetworkConfiguration adNetworkConfiguration, String str2) {
        AdNetworkDiscovery adNetworkDiscovery;
        if (aI && aG.get() && (adNetworkDiscovery = adNetworkDiscoveries.get(str)) != null && adNetworkDiscovery.d() != null && adNetworkDiscovery.d().a(adNetworkConfiguration)) {
            return adNetworkDiscovery.d().c(adNetworkConfiguration);
        }
        return str2;
    }

    public static float a(String str, AdNetworkConfiguration adNetworkConfiguration, float f2) {
        AdNetworkDiscovery adNetworkDiscovery;
        if (aI && aG.get() && (adNetworkDiscovery = adNetworkDiscoveries.get(str)) != null && adNetworkDiscovery.d() != null && adNetworkDiscovery.d().a(adNetworkConfiguration)) {
            return adNetworkDiscovery.d().d(adNetworkConfiguration);
        }
        return f2;
    }

    public static void a(AdNetworkConfiguration adNetworkConfiguration, float f2) {
        if (aI && aG.get()) {
            for (AdNetworkDiscovery adNetworkDiscovery : adNetworkDiscoveries.values()) {
                if (adNetworkDiscovery.d() != null) {
                    adNetworkDiscovery.d().a(adNetworkConfiguration, f2);
                    Logger.d(r, "Config bundle for sdk " + adNetworkDiscovery + " updated config item " + adNetworkDiscovery.h() + " to " + f2);
                }
            }
        }
    }

    public static void a(AdNetworkConfiguration adNetworkConfiguration, long j2) {
        if (aI && aG.get()) {
            for (AdNetworkDiscovery adNetworkDiscovery : adNetworkDiscoveries.values()) {
                if (adNetworkDiscovery.d() != null) {
                    adNetworkDiscovery.d().a(adNetworkConfiguration, j2);
                    Logger.d(r, "Config bundle for sdk " + adNetworkDiscovery + " updated config item " + adNetworkDiscovery.h() + " to " + j2);
                }
            }
        }
    }

    public static void g() {
        if (aI && aG.get()) {
            for (AdNetworkDiscovery adNetworkDiscovery : adNetworkDiscoveries.values()) {
                if (adNetworkDiscovery.d() != null) {
                    Logger.d(r, "Config item SDK " + adNetworkDiscovery.h() + " min image uniformity threshold is " + adNetworkDiscovery.d().d(AdNetworkConfiguration.F));
                }
            }
        }
    }

    public static void h() {
        if (aI && aG.get()) {
            Logger.d(r, "clear old CIs from ad networks started");
            synchronized (x) {
                com.safedk.android.utils.e.a(x, "CreativeInfoManager:adIdToCreatives", true);
            }
            com.safedk.android.utils.e.a(z, "CreativeInfoManager:multiAdCreatives", true);
            com.safedk.android.utils.e.a(B, "CreativeInfoManager:contentHashCodeToCreatives", true);
            com.safedk.android.utils.e.a(D, "CreativeInfoManager:webviewAddressToCreatives", true);
        }
    }

    public static void onHandleInvocation(String packageName, WebViewBridgeInterface target, String data) {
        if (aI && aG.get()) {
            com.safedk.android.utils.k.b(r, "onHandleInvocation packageName = " + packageName + ", isOnUiThread = " + com.safedk.android.utils.k.c() + " data is: " + data);
            String strA = BrandSafetyUtils.a(target);
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(packageName);
            if (adNetworkDiscovery == null) {
                Logger.d(r, "onHandleInvocation: couldn't find discovery for package: " + packageName);
            } else {
                adNetworkDiscovery.f(data, strA);
            }
        }
    }

    public static void onWebviewInterfaceConstruction(final String packageName, final WebViewBridgeInterface bridge) {
        if (com.safedk.android.utils.k.c()) {
            aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.9
                @Override // java.lang.Runnable
                public void run() {
                    CreativeInfoManager.b(packageName, bridge);
                }
            });
        } else {
            b(packageName, bridge);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, WebViewBridgeInterface webViewBridgeInterface) {
        if (aI && aG.get()) {
            String strA = BrandSafetyUtils.a(webViewBridgeInterface);
            com.safedk.android.utils.k.b(r, "onWebviewInterfaceConstruction: packageName is: " + str + ", isOnUiThread = " + com.safedk.android.utils.k.c() + ", bridge address is: " + strA);
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
            if (adNetworkDiscovery == null) {
                Logger.d(r, "onWebviewInterfaceConstruction: couldn't find discovery for package: " + str);
            } else {
                adNetworkDiscovery.a(strA, (WebView) null);
            }
        }
    }

    public static Set<String> i() {
        return adNetworkDiscoveries.keySet();
    }

    public static boolean j(String str) {
        SafeDK safeDK;
        return (!aI || !aG.get() || (safeDK = SafeDK.getInstance()) == null || safeDK.y() == null || safeDK.y().F.a(str, false) == null) ? false : true;
    }

    public static boolean k(String str) {
        SafeDK safeDK;
        return (!aI || !aG.get() || (safeDK = SafeDK.getInstance()) == null || safeDK.y() == null || safeDK.y().F.e(str) == null) ? false : true;
    }

    public static void a(String str, String str2, BrandSafetyUtils.AdType adType, String str3) {
        if (aI && aG.get()) {
            SafeDK safeDK = SafeDK.getInstance();
            if (safeDK != null && safeDK.a(adType) != null) {
                Logger.d(r, "sendMessageToAdInfo: sending message: " + str2 + " to address: " + str);
                safeDK.a(adType).d(str, str2, str3);
            } else {
                Logger.d(r, "sendMessageToAdInfo: NOT sending message: " + str2 + " to address: " + str + "because ad finder not available");
            }
        }
    }

    public static void a(final String str, final int i2) {
        aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.10
            @Override // java.lang.Runnable
            public void run() {
                Logger.d(CreativeInfoManager.r, "ad markup hash code is: " + i2);
                CreativeInfoManager.a("com.supersonicads", "gw-ext.mediation.unity3d.com/auction/videoBridge", com.safedk.android.analytics.brandsafety.creatives.discoveries.f.l(str), (Map<String, List<String>>) null);
            }
        });
    }

    public static void onReceiveMessageFromExternal(final String sdkPackage, final Object object, final String data) {
        aH.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.11
            @Override // java.lang.Runnable
            public void run() {
                AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(sdkPackage);
                if (adNetworkDiscoveryH != null) {
                    adNetworkDiscoveryH.a(object, data);
                }
            }
        });
    }
}
