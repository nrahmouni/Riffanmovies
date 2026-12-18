package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrors;
import com.mbridge.msdk.out.MBNativeHandler;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.ScreenshotHelper;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.LinkedHashSetWithItemLimit;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.SdksMapping;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class BannerFinder extends com.safedk.android.analytics.brandsafety.b {
    protected static final int F = 5;
    protected static final long G = 1000;
    protected static final long H = 500;
    protected static final long K = 10;
    protected LinkedHashSetWithItemLimit<String> L;
    private final Set<String> R;
    protected static final Map<d, e> I = new ConcurrentHashMap();
    protected static final Map<String, List<o>> J = new ConcurrentHashMap();
    private static h N = null;
    private static final Map<String, List<WeakReference<MaxAdView>>> O = new ConcurrentHashMap();
    private static final Map<String, BrandSafetyUtils.AdType> P = new ConcurrentHashMap();
    private static final Map<String, d> Q = new ConcurrentHashMap();
    protected static Map<String, RedirectData> M = null;

    public static Map<String, BrandSafetyUtils.AdType> d() {
        return P;
    }

    public Set<String> e() {
        return this.R;
    }

    public BannerFinder(int maxAttemptsToCaptureImage) {
        super(BrandSafetyUtils.AdType.c, Arrays.asList("BANNER", "LEADER"), "BannerFinder", maxAttemptsToCaptureImage);
        this.R = new HashSet();
        this.L = new LinkedHashSetWithItemLimit<>(K);
        f();
    }

    protected BannerFinder(BrandSafetyUtils.AdType adType, List<String> supportedAdFormats, String logTag, int maxAttemptsToCaptureImage) {
        super(adType, supportedAdFormats, logTag, maxAttemptsToCaptureImage);
        this.R = new HashSet();
        this.L = new LinkedHashSetWithItemLimit<>(K);
    }

    private static void f() {
        e eVar;
        M = new PersistentConcurrentHashMap("SafeDKRedirects." + com.safedk.android.utils.k.a(SafeDK.getInstance().l()));
        Logger.d("BannerFinder", "handle saved redirects from previous session, found " + M.size() + " redirects, isOnUiThread = " + com.safedk.android.utils.k.c());
        ArrayList arrayList = new ArrayList();
        for (String str : M.keySet()) {
            RedirectData redirectData = M.get(str);
            if (redirectData != null && (redirectData.a || redirectData.b)) {
                redirectData.a("UnmatchedRedirectWebview=" + str);
                if (redirectData.k == BrandSafetyEvent.AdFormatType.e) {
                    eVar = new r(redirectData.i, redirectData.j);
                } else {
                    if (redirectData.k == null) {
                        redirectData.k = BrandSafetyEvent.AdFormatType.c;
                        redirectData.a("UnmatchedRedirectFallback=BANNER");
                    }
                    eVar = new e(redirectData.i, redirectData.j);
                }
                eVar.a((ImpressionLog) E.get(str));
                BrandSafetyEvent brandSafetyEventA = a(eVar, new l(redirectData), true, false, 0L, (String) null);
                brandSafetyEventA.c(true);
                brandSafetyEventA.a(SafeDK.getInstance().e());
                arrayList.add(brandSafetyEventA);
            }
        }
        if (StatsCollector.c() != null) {
            StatsCollector.c().a(arrayList);
            M.clear();
        } else {
            Logger.w("BannerFinder", "handle saved redirects from previous session, cannot report brand safety event");
        }
    }

    protected c a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        return new e(str, str2, str3, screenShotOrientation, str4, str5);
    }

    protected e a(Activity activity, String str, int i, String str2, Bundle bundle, String str3) {
        e eVar = new e(a(com.safedk.android.internal.b.getInstance().getForegroundActivity()), str, i, str2, bundle, str3);
        eVar.af = new WeakReference(activity);
        return eVar;
    }

    public void onMessageReceived(AppLovinCommunicatorMessage message) {
        String string;
        if (SafeDK.getInstance() != null && SafeDK.getInstance().o() && SafeDK.getInstance() != null && SafeDK.getInstance().p()) {
            Bundle messageData = message.getMessageData();
            if (messageData.containsKey("revenue_event") && messageData.containsKey("ad_format") && this.b.contains(messageData.getString("ad_format"))) {
                Logger.d(this.a, "Revenue event detected : " + messageData);
                string = "revenue_event";
            } else {
                string = messageData.getString("type");
            }
            String string2 = messageData.getString("ad_format");
            String string3 = messageData.getString("third_party_ad_placement_id");
            String string4 = messageData.getString("max_ad_unit_id");
            String string5 = messageData.getString(MBNativeHandler.TEMPLATE_ID, null);
            if (string5 == null) {
                Logger.d(this.a, "No eventId in data bundle, cannot match");
            }
            String string6 = messageData.getString("network_name");
            String strB = CreativeInfoManager.b(string6);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jB = com.safedk.android.utils.k.b(jCurrentTimeMillis);
            String string7 = null;
            if (messageData.containsKey("creative_id")) {
                string7 = messageData.getString("creative_id");
            }
            if (this.b.contains(string2)) {
                Logger.d(this.a, "Max message received, package: " + strB + ", ts (seconds): " + jB + ", message received: " + message.getMessageData() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                d dVar = new d(string4, string3, string5, strB, string6, string2.equals("BANNER") ? BrandSafetyUtils.AdType.c : BrandSafetyUtils.AdType.b);
                if ("WILL_DISPLAY".equals(string)) {
                    if (strB != null && g(string6, strB)) {
                        Logger.d(this.a, "WILL_DISPLAY event for package=" + strB + " banner key=" + dVar + ", slot count=" + this.d);
                        CreativeInfoManager.a(strB, string3, string7, string5, string2);
                        a(string5, "mwd", new ImpressionLog.a[]{new ImpressionLog.a("vad", BrandSafetyUtils.l(messageData.getString("ad_view")))});
                    }
                    a(string6, strB, string7, dVar, messageData, jCurrentTimeMillis);
                    return;
                }
                if ("revenue_event".equals(string)) {
                    if (strB != null && g(string6, strB)) {
                        Logger.d(this.a, "REVENUE_EVENT event for package=" + strB + " banner key=" + dVar + ", slot count=" + this.d);
                        a(string5, "mrv", new ImpressionLog.a[]{new ImpressionLog.a("typ", messageData.getString("revenue_event"))});
                    }
                    a(string6, strB, string7, dVar, messageData);
                    return;
                }
                if ("DID_CLICKED".equals(string)) {
                    if (g(string6, strB)) {
                        e eVar = I.get(dVar);
                        Logger.d(this.a, "DID_CLICKED event currentActivityBanner = " + eVar);
                        a(string5, "mck", new ImpressionLog.a[0]);
                        if (eVar != null) {
                            String str = this.a;
                            StringBuilder sbAppend = new StringBuilder().append("DID_CLICKED event for package=");
                            if (strB != null) {
                                string6 = strB;
                            }
                            Logger.d(str, sbAppend.append(string6).append(", slot count=").append(this.d).toString());
                            d(dVar);
                            return;
                        }
                        Logger.d(this.a, "DID_CLICKED event cannot find banner key " + dVar);
                        return;
                    }
                    return;
                }
                if ("WILL_LOAD".equals(string)) {
                    if (strB != null && g(string6, strB)) {
                        Logger.d(this.a, "WILL_LOAD event for package=" + strB + " banner key=" + dVar + ", slot count=" + this.d);
                        a(string5, "mwl", new ImpressionLog.a[]{new ImpressionLog.a("ntw", string6)});
                        com.safedk.android.analytics.brandsafety.creatives.e.b(strB, string3);
                        return;
                    }
                    return;
                }
                if ("DID_HIDE".equals(string)) {
                    if (strB != null && g(string6, strB)) {
                        Logger.d(this.a, "DID_HIDE event for package=" + strB + " banner key=" + dVar + ", slot count=" + this.d);
                        a(string5, "mdh", new ImpressionLog.a[0]);
                        c(dVar);
                        return;
                    }
                    return;
                }
                if ("DID_LOAD".equals(string)) {
                    if (strB != null && g(string6, strB)) {
                        Logger.d(this.a, "DID_LOAD event for package=" + strB + " banner key=" + dVar + ", slot count=" + this.d);
                        a(string5, "mdl", new ImpressionLog.a[]{new ImpressionLog.a("ntw", string6)});
                        return;
                    }
                    return;
                }
                if ("DID_DISPLAY".equals(string)) {
                    if (strB != null && g(string6, strB)) {
                        Logger.d(this.a, "DID_DISPLAY event for package=" + strB + " banner key=" + dVar + ", slot count=" + this.d);
                        a(string5, "mdd", new ImpressionLog.a[0]);
                        a(strB, dVar, string7, messageData, jCurrentTimeMillis);
                        return;
                    }
                    return;
                }
                if ("DID_FAIL_DISPLAY".equals(string) && strB != null && g(string6, strB)) {
                    Logger.d(this.a, "DID_FAIL_DISPLAY event for package=" + strB + " banner key=" + dVar + ", slot count=" + this.d);
                    a(string5, "mfd", new ImpressionLog.a[0]);
                    a(dVar);
                }
            }
        }
    }

    private void a(d dVar) {
        e eVar = I.get(dVar);
        if (eVar != null) {
            eVar.N = true;
        }
    }

    public boolean i(String str) {
        if (str != null) {
            synchronized (BannerFinder.class) {
                Iterator<e> it = I.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        e next = it.next();
                        Logger.d(this.a, "is banner web view address: banner view: " + next.K + " given address: " + str + " view hierarchy: " + next.m);
                        if ((next.K != null && str.equals(next.K)) || (next.m != null && next.m.contains(str))) {
                            break;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    private class b implements Runnable {
        String a;
        String b;
        String c;
        d d;
        Bundle e;
        int f = 0;
        ScheduledFuture<?> g;

        public b(String str, String str2, String str3, d dVar, Bundle bundle) {
            Logger.d(BannerFinder.this.a, "web view scanner created, networkName = " + str + ", packageName = " + str2 + ", maxCreativeId = " + str3 + ", adInfoKey = " + dVar + ", applovinData = " + bundle + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = dVar;
            this.e = bundle;
        }

        /* JADX WARN: Code duplicated, block: B:106:0x03e3 */
        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            boolean zA = CreativeInfoManager.a(this.b, AdNetworkConfiguration.au, false);
            boolean z2 = (SafeDK.getInstance() == null || SafeDK.getInstance().y() == null || !SafeDK.getInstance().y().d()) ? false : true;
            if (zA && z2) {
                Logger.d(BannerFinder.this.a, "web view scanner - fullscreen ad is displaying, postpone scanning. sdk= " + this.b);
                return;
            }
            String string = this.e.getString("ad_view");
            e eVar = BannerFinder.I.get(this.d);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            BannerFinder.this.a(this.b, this.c, this.d, string, arrayList, arrayList2);
            Logger.d(BannerFinder.this.a, "web view scanner - is views empty? " + arrayList.isEmpty() + " info=" + eVar + " info address=" + (eVar == null ? "___" : eVar.K));
            if (arrayList.isEmpty() && (eVar == null || eVar.K == null)) {
                this.f++;
                Logger.d(BannerFinder.this.a, "web view scanner - failed to find view, scan counter: " + this.f);
            } else if (!arrayList.isEmpty()) {
                this.f++;
                Logger.d(BannerFinder.this.a, "web view scanner - found view, scan counter: " + this.f + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                WeakReference weakReferenceD = BannerFinder.this.d(arrayList);
                String strA = com.safedk.android.utils.k.a(weakReferenceD) ? BrandSafetyUtils.a(weakReferenceD.get()) : null;
                Logger.d(BannerFinder.this.a, "web view scanner - adInfoKey.webviewAddress: " + this.d.g + ", adInfoKey.isWebviewReplaced: " + this.d.i);
                if ((this.d.g == null || this.d.i) && com.safedk.android.utils.k.a(weakReferenceD)) {
                    this.d.g = BrandSafetyUtils.a(weakReferenceD.get());
                    Logger.d(BannerFinder.this.a, "web view scanner - info: " + eVar);
                    if (eVar != null && eVar.K == null) {
                        com.safedk.android.analytics.brandsafety.b.a(this.d.g, "add", new ImpressionLog.a[]{new ImpressionLog.a("vad", strA)});
                        eVar.K = strA;
                    }
                    BannerFinder.this.a((c) eVar);
                    AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(eVar.v);
                    com.safedk.android.analytics.brandsafety.creatives.a aVarI = CreativeInfoManager.i(this.b);
                    if ((weakReferenceD.get() instanceof WebView) && adNetworkDiscoveryH != null && aVarI != null && aVarI.b(AdNetworkConfiguration.as)) {
                        WebView webView = (WebView) weakReferenceD.get();
                        BrandSafetyUtils.AdType adTypeA = com.safedk.android.analytics.brandsafety.b.a(this.b, webView);
                        CreativeInfo creativeInfoA = adNetworkDiscoveryH.a(eVar.h().f);
                        if (creativeInfoA != null) {
                            if (adTypeA == BrandSafetyUtils.AdType.c) {
                                creativeInfoA.p("BANNER");
                                creativeInfoA.a(BrandSafetyUtils.AdType.c);
                                if (creativeInfoA.h() != null && creativeInfoA.h().contains("mraid")) {
                                    creativeInfoA.t(null);
                                }
                            }
                            CreativeInfoManager.a(webView, this.b, creativeInfoA.L());
                            synchronized (eVar.h().f) {
                                Iterator it = eVar.h().f.iterator();
                                while (it.hasNext()) {
                                    com.safedk.android.analytics.brandsafety.creatives.e.a(this.b, webView, (String) it.next(), creativeInfoA.F(), null);
                                }
                            }
                        }
                    }
                }
                boolean zG = BannerFinder.this.g(this.a, this.b);
                if (this.b == null || !zG || eVar == null) {
                    z = false;
                } else {
                    eVar.a(arrayList2);
                    eVar.b(BannerFinder.this.b(arrayList));
                    if (com.safedk.android.utils.k.a(weakReferenceD)) {
                        boolean zA2 = CreativeInfoManager.a(this.b, AdNetworkConfiguration.R, false);
                        boolean zE = eVar.E();
                        Logger.d(BannerFinder.this.a, "web view scanner - should detect multiple ads by web view change ? " + zA2 + ", isNativeAd = " + zE);
                        String strA2 = BrandSafetyUtils.a(weakReferenceD.get());
                        if (zE || !zA2 || eVar.K == null || eVar.K.equals(strA2)) {
                            z = false;
                        } else {
                            Logger.d(BannerFinder.this.a, "web view scanner - webview change starts for maxCreativeId: " + this.c);
                            com.safedk.android.analytics.brandsafety.b.a(strA2, "add", new ImpressionLog.a[]{new ImpressionLog.a("vad", strA)});
                            BannerFinder.this.a(eVar, strA2);
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!z) {
                    Logger.d(BannerFinder.this.a, "web view scanner - calling reportCompletedBanners");
                    BannerFinder.this.a(arrayList, this.d, eVar != null ? eVar.ai : Long.MAX_VALUE);
                } else {
                    Logger.d(BannerFinder.this.a, "web view scanner - not calling reportCompletedBanners");
                }
                if (this.b != null && zG) {
                    if (eVar != null) {
                        Logger.d(BannerFinder.this.a, "web view scanner - setting taskFuture for maxCreativeId: " + this.c);
                        eVar.ae = this.g;
                        if (com.safedk.android.utils.k.a(weakReferenceD)) {
                            BannerFinder.this.a(eVar, (WeakReference<View>) weakReferenceD);
                            BannerFinder.this.a(this.b, this.c, this.d, (WeakReference<View>) weakReferenceD);
                            if (CreativeInfoManager.a(this.b, AdNetworkConfiguration.v, false) && eVar.i() == null) {
                                Logger.d(BannerFinder.this.a, "web view scanner - keep scanning until we have a match. scan counter: " + this.f + ", activity banner key: " + this.d);
                            }
                        }
                    }
                } else if (this.g != null) {
                    this.g.cancel(false);
                }
            }
            Logger.d(BannerFinder.this.a, "web view scanner - scan counter=" + this.f + " task future=" + this.g);
            if (this.f >= 5 && this.g != null) {
                Logger.d(BannerFinder.this.a, "web view scanner - failed to find webview, scan counter: " + this.f);
                BannerFinder.this.a(eVar, false, "WebviewScannerTask");
                this.g.cancel(false);
            }
        }
    }

    public void a(CreativeInfo creativeInfo) {
        synchronized (BannerFinder.class) {
            for (d dVar : I.keySet()) {
                e eVar = I.get(new d(dVar.a, creativeInfo.F(), creativeInfo.m(), creativeInfo.Q(), dVar.e, creativeInfo.K()));
                if (eVar != null) {
                    if (eVar.l() != null && eVar.l().b != null) {
                        BrandSafetyUtils.d(eVar.l().b);
                        eVar.h().d();
                    }
                    if (eVar.D == null) {
                        eVar.D = UUID.randomUUID().toString();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, WeakReference<View> weakReference) {
        String strA = BrandSafetyUtils.a(weakReference.get());
        RedirectData redirectData = M.get(strA);
        Logger.d(this.a, "web view scanner - check for pending redirect: " + redirectData + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (redirectData != null) {
            redirectData.a("LateMatchedRedirectWebview=" + strA);
            if (redirectData.k == null) {
                redirectData.k = BrandSafetyUtils.a(this.c);
            }
            if (redirectData.b) {
                eVar.an = true;
            }
            l lVarH = eVar.h();
            if (lVarH != null) {
                lVarH.a(redirectData);
                M.remove(strA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, String str) {
        Logger.d(this.a, "handle web view change - web view change detected from: " + eVar.K + ", to: " + str + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        l lVarH = eVar.h();
        if (lVarH != null && lVarH.c() != null && !lVarH.c().ah()) {
            lVarH.c().ai();
            String strH = lVarH.c().h();
            if (strH != null) {
                lVarH.c().c(strH + "/multi_ad");
            }
        }
        eVar.K = str;
        eVar.g().add(new l(UUID.randomUUID().toString()));
        if (eVar.D == null) {
            eVar.D = UUID.randomUUID().toString();
        }
        eVar.ac = false;
    }

    private void a(String str, String str2, String str3, d dVar, Bundle bundle, long j) {
        e eVarA;
        Q.put(dVar.a, dVar);
        this.R.add(dVar.c);
        Logger.d(this.a, "handle WILL_DISPLAY - eventIds added " + dVar.c);
        if (this.L.contains(dVar.c)) {
            Logger.d(this.a, "handle WILL_DISPLAY - impression with id " + dVar.c + " has already been reported, ignoring. ");
            return;
        }
        Activity activityA = a(bundle);
        Logger.d(this.a, "handle WILL_DISPLAY - adActivity = " + activityA);
        Logger.d(this.a, "handle WILL_DISPLAY - image count for " + this.c.name() + " is " + BrandSafetyUtils.b(this.c) + ", # impressions to report(" + this.B.keySet().size());
        if (g(str, str2)) {
            synchronized (BannerFinder.class) {
                eVarA = I.get(dVar);
                if (eVarA == null) {
                    eVarA = a(activityA, str2, dVar.c, bundle);
                    I.put(dVar, eVarA);
                    Logger.d(this.a, "handle WILL_DISPLAY New activity banner created for " + str2 + ", banner key is " + dVar + ", current activity banners size is " + I.size());
                } else {
                    if (eVarA.A == null) {
                        eVarA.A = bundle;
                    }
                    if (eVarA.B == null || eVarA.C == null) {
                        eVarA.a(a(activityA));
                    }
                }
            }
            eVarA.aa = true;
            eVarA.ag = true;
            eVarA.ai = j;
            a(eVarA, false, "handleWillDisplay");
        } else {
            this.d++;
        }
        b bVar = new b(str, str2, str3, dVar, bundle);
        bVar.g = this.D.scheduleAtFixedRate(bVar, 0L, G, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WeakReference<View> d(List<WeakReference<View>> list) {
        WeakReference<View> weakReference = null;
        for (WeakReference<View> weakReference2 : list) {
            Logger.d(this.a, "select monitor view: iterating view is " + weakReference2.get());
            if (weakReference == null) {
                Logger.d(this.a, "select monitor view: setting view " + weakReference2.get());
            } else if (weakReference2.get() instanceof WebView) {
                Logger.d(this.a, "select monitor view: re-setting view " + weakReference2.get());
                weakReference.clear();
            } else {
                Logger.d(this.a, "select monitor view: clearing view " + weakReference2.get());
                weakReference2.clear();
                weakReference2 = weakReference;
            }
            weakReference = weakReference2;
        }
        return weakReference;
    }

    private void a(String str, d dVar, String str2, Bundle bundle, long j) {
        e eVarA;
        this.R.add(dVar.c);
        Logger.d(this.a, "handle DID_DISPLAY - eventIds added " + dVar.c);
        if (this.L.contains(dVar.c)) {
            Logger.d(this.a, "handle DID_DISPLAY - impression with id " + dVar.c + " has already been reported, ignoring. ");
            return;
        }
        Logger.d(this.a, "handle DID_DISPLAY package=" + str + " banner key=" + dVar);
        Activity activityA = a(bundle);
        synchronized (BannerFinder.class) {
            eVarA = I.get(dVar);
            if (eVarA != null) {
                Logger.d(this.a, "Banner info already exists, package=" + str + " activity banner=" + eVarA);
                eVarA.z = this.d;
                if (eVarA.B == null || eVarA.C == null) {
                    eVarA.a(a(activityA));
                }
            } else {
                b(dVar);
                eVarA = a(activityA, str, dVar.c, bundle);
                I.put(dVar, eVarA);
                Logger.d(this.a, "New activity banner created for " + str + ", banner key is " + dVar + ", current activity banners size is " + I.size());
            }
        }
        eVarA.M = str2;
        eVarA.aj = j;
        a(eVarA, false, "handleDidDisplay");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, d dVar, WeakReference<View> weakReference) {
        e eVar;
        Logger.d(this.a, "monitor impression started for " + str + ", adInfoKey = " + dVar + ", creativeId = " + str2 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (com.safedk.android.utils.k.a(weakReference) && (eVar = I.get(dVar)) != null) {
            a(str, dVar);
            eVar.M = str2;
            eVar.ah = true;
            eVar.ak = 0.0f;
            if (weakReference.get().getWidth() > 0 && weakReference.get().getHeight() > 0) {
                eVar.ak = weakReference.get().getWidth() / weakReference.get().getHeight();
            }
            a(weakReference, eVar);
        }
    }

    private void a(WeakReference<View> weakReference, e eVar) {
        a aVar = new a(eVar, weakReference, this.e);
        eVar.am = aVar;
        CreativeInfo creativeInfoI = eVar.i();
        if (creativeInfoI != null && creativeInfoI.v() && j(eVar.c())) {
            Logger.d(this.a, "set Impression Handler Task If Needed : task set but not started since the ad is a video ad and the video hasn't finished yet. " + eVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            return;
        }
        int iW = SafeDK.getInstance().W() * AdapterErrors.ADAPTER_ERROR_INTERNAL;
        Logger.d(this.a, "start taking screenshots for view: " + weakReference.get().toString() + ", samplingInterval = " + iW + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        aVar.d = this.D.scheduleAtFixedRate(aVar, H, iW, TimeUnit.MILLISECONDS);
        Logger.d(this.a, "set Impression Handler Task If Needed : task created and started : " + eVar);
    }

    protected boolean j(String str) {
        return false;
    }

    private boolean m(String str) {
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                if (eVar.m != null && eVar.m.contains(str) && eVar.i() != null) {
                    return true;
                }
            }
            return false;
        }
    }

    public void k(String str) {
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                if (eVar.K != null && eVar.K.equals(str) && eVar.i() == null) {
                    Logger.d(this.a, "handle multiple impressions - reset webview data in: " + eVar);
                    eVar.K = null;
                    eVar.ah = false;
                }
            }
        }
    }

    private void b(d dVar) {
        synchronized (BannerFinder.class) {
            Iterator<Map.Entry<d, e>> it = I.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<d, e> next = it.next();
                d key = next.getKey();
                e value = next.getValue();
                if (key.a.equals(dVar.a) && key.b.equals(dVar.b) && !key.c.equals(dVar.c) && !value.ag) {
                    Logger.d(this.a, "report undetected banner started for AdInfoKey=" + key);
                    a(value, true, "reportUndetectedBannerIfNeeded");
                    it.remove();
                    b(value);
                }
            }
        }
    }

    protected boolean g(String str, String str2) {
        boolean zA = CreativeInfoManager.a(str2, AdNetworkConfiguration.m, false);
        String strA = CreativeInfoManager.a(str2, AdNetworkConfiguration.L, null);
        Logger.d(this.a, "sdk " + str2 + ": config item SUPPORTS_BANNER_IMPRESSION_TRACKING is " + zA + ", config item AD_NETWORK_TO_IGNORE is " + strA);
        if (zA && !str.equals(strA)) {
            return true;
        }
        Logger.d(this.a, "Banners tracking is not supported for this ad network (" + str + ")");
        return false;
    }

    private e a(Activity activity, String str, String str2, Bundle bundle) {
        String lowerCase = BrandSafetyUtils.c().name().toLowerCase();
        this.d++;
        Logger.d(this.a, "slot number incremented to " + this.d + ", eventId is " + str2 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        return a(activity, str, this.d, lowerCase, bundle, str2);
    }

    private void a(String str, d dVar) {
        CreativeInfo creativeInfoA;
        Logger.d(this.a, "pending ci check started, sdkPackageName = " + str + ", adInfoKey = " + dVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (dVar == null) {
            Logger.d(this.a, "pending ci check - no activity key");
            return;
        }
        e eVar = I.get(dVar);
        if (eVar == null) {
            Logger.d(this.a, "pending ci check - no banner info");
            return;
        }
        CreativeInfo creativeInfoI = eVar.i();
        if (creativeInfoI != null && !creativeInfoI.ah()) {
            Logger.d(this.a, "pending ci check - CI already exist");
            return;
        }
        if (dVar.c != null) {
            Logger.d(this.a, "pending ci check - activity key : " + dVar);
            AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(str);
            if (adNetworkDiscoveryH != null && !CreativeInfoManager.a(str, AdNetworkConfiguration.v, false) && (creativeInfoA = adNetworkDiscoveryH.a(dVar.b + "_" + dVar.c + "_" + str)) != null) {
                Logger.d(this.a, "pending ci check - discovery class returned a ci: " + creativeInfoA);
                if (creativeInfoA.I() == null) {
                    String strName = BrandSafetyUtils.a(eVar.A).name();
                    Logger.d(this.a, "pending ci check - set ad format: " + strName);
                    creativeInfoA.p(strName);
                }
                if (creativeInfoA.m() == null) {
                    creativeInfoA.f(dVar.c);
                }
                Logger.d(this.a, "pending ci check - CI event ID set");
            }
        }
        synchronized (BannerFinder.class) {
            List<o> list = J.get(str);
            if (list != null) {
                Logger.d(this.a, "pending ci check - sdk: " + str + ", no. of pending candidates: " + list.size());
                for (o oVar : list) {
                    Logger.d(this.a, "pending ci check - pending candidate: " + oVar);
                    CreativeInfo creativeInfo = oVar.a;
                    if (a(creativeInfo, eVar)) {
                        Logger.d(this.a, "pending ci check - creative info found by WebView/eventID, CI: " + creativeInfo);
                        b(creativeInfo, eVar);
                        if (creativeInfo.m() == null) {
                            creativeInfo.f(dVar.c);
                            creativeInfo.f(true);
                        }
                        if (a(dVar.a, dVar.e, oVar)) {
                            list.remove(oVar);
                        } else if (creativeInfo.B()) {
                            Logger.d(this.a, "pending ci check - unreal match and event id set happened, setting ci event id back to null");
                            creativeInfo.f(null);
                            creativeInfo.f(false);
                        }
                        return;
                    }
                }
            } else {
                Logger.d(this.a, "pending ci check - there are no pending candidates");
            }
        }
    }

    private void c(d dVar) {
        e eVar = I.get(dVar);
        if (eVar != null) {
            Logger.d(this.a, "handle DID_HIDE, placementId=" + dVar.b);
            eVar.ac = true;
        }
    }

    private void d(d dVar) {
        e eVar = I.get(dVar);
        if (eVar == null) {
            Logger.d(this.a, "handle DID_CLICKED current activity banner is null");
            return;
        }
        if (eVar.D != null && CreativeInfoManager.a(eVar.c(), AdNetworkConfiguration.ai, false)) {
            Logger.d(this.a, "handle DID_CLICKED current activity banner multi ad");
            return;
        }
        eVar.a(true);
        if (eVar.e() != null) {
            Logger.d(this.a, "handle DID_CLICKED current activity banner already have click url");
        } else if (N == null) {
            Logger.d(this.a, "handle DID_CLICKED current click url candidate is null");
        } else if (N.a == 0) {
            Logger.d(this.a, "handle DID_CLICKED current click url candidate has zero timestamp");
        } else if (!a(eVar, N.b, N.c)) {
            Logger.d(this.a, "handle DID_CLICKED ad click url is not valid");
        } else if (System.currentTimeMillis() - N.a < 5000) {
            Logger.d(this.a, "handle DID_CLICKED setting click URL to " + N.b);
            eVar.c(N.b);
            N = null;
        } else {
            Logger.d(this.a, "handle DID_CLICKED click url candidate's timestamp is not within the time range");
        }
        a(eVar, false, "handleDidClicked");
    }

    public String getCommunicatorId() {
        return AppLovinBridge.a;
    }

    public void a(String str) {
        synchronized (BannerFinder.class) {
            Iterator<e> it = I.values().iterator();
            while (it.hasNext()) {
                it.next().ac = true;
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e a(String str, RedirectDetails redirectDetails, m mVar, boolean z, boolean z2) {
        Logger.d(this.a, "handle " + redirectDetails.e.name().toLowerCase() + " for " + str + " " + this.c.name() + ", view address: " + redirectDetails.f + ", requested URL: " + redirectDetails.g + ", redirect URL: " + mVar.d + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        RedirectData redirectData = new RedirectData(str, BrandSafetyUtils.a(redirectDetails.d));
        if (redirectDetails.e == RedirectDetails.RedirectType.a) {
            String str2 = mVar.f;
            if (TextUtils.isEmpty(str2)) {
                str2 = z ? "external" : "internal";
            }
            redirectData.a(redirectDetails.g, mVar.d, str2);
        } else if (redirectDetails.e == RedirectDetails.RedirectType.b) {
            redirectData.b(redirectDetails.g, mVar.d, mVar.e);
            redirectData.a("expandedWebviewAddress=" + mVar.e);
        }
        if (redirectData.a || redirectData.b) {
            if (redirectDetails.i != null) {
                redirectData.a("prev " + redirectDetails.i);
            }
            if (mVar.g != null) {
                redirectData.a("prev " + mVar.g);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int iF = SafeDK.getInstance().f();
            synchronized (BannerFinder.class) {
                for (e eVar : I.values()) {
                    Logger.d(this.a, "current banner info view address is: " + eVar.K + " and view hierarchy: " + eVar.m + " and sdk: " + eVar.v + " vs redirect sdk: " + redirectDetails.c + " and view address: " + redirectDetails.f);
                    if (eVar.m != null && eVar.m.contains(redirectDetails.f) && eVar.v != null && eVar.v.equals(str) && eVar.aa) {
                        boolean z3 = false;
                        for (int size = eVar.m.size() - 1; size >= 0; size--) {
                            String str3 = (String) eVar.m.get(size);
                            u uVarA = DetectTouchUtils.a(str, str3);
                            long jLongValue = uVarA == null ? 0L : uVarA.a.longValue();
                            Logger.d(this.a, "handle " + redirectDetails.e.name().toLowerCase() + ", view: " + str3 + ", last touch event time: " + jLongValue + ", diff: " + (jElapsedRealtime - jLongValue) + ", threshold: " + iF);
                            z3 = jLongValue != 0 && jElapsedRealtime - jLongValue <= ((long) iF);
                            if (z3) {
                                break;
                            }
                        }
                        redirectData.c = !z3;
                        Logger.d(this.a, "handle " + (redirectData.c ? "auto " : "") + redirectDetails.e.name().toLowerCase() + " for " + str + " " + this.c.name() + ", view address: " + redirectDetails.f + ", requested URL: " + redirectDetails.g + ", redirect URL: " + mVar.d);
                        if (z2) {
                            if (redirectData.b || (redirectData.a && redirectData.c)) {
                                if (redirectData.k == null) {
                                    redirectData.k = BrandSafetyUtils.a(this.c);
                                }
                                if (redirectData.b) {
                                    eVar.an = true;
                                }
                                l lVarH = eVar.h();
                                if (lVarH != null) {
                                    if (redirectData.b) {
                                        ImpressionLog.a[] aVarArr = new ImpressionLog.a[1];
                                        aVarArr[0] = new ImpressionLog.a("typ", redirectData.c ? "auto" : "regular");
                                        eVar.a("exp", aVarArr);
                                    } else {
                                        ImpressionLog.a[] aVarArr2 = new ImpressionLog.a[1];
                                        aVarArr2[0] = new ImpressionLog.a("mth", z ? "external" : "internal");
                                        eVar.a("rid", aVarArr2);
                                    }
                                    lVarH.a(redirectData);
                                    a(eVar, false, "handleRedirect");
                                    return eVar;
                                }
                            } else {
                                Logger.d(this.a, "skip reporting " + redirectDetails.e.name().toLowerCase() + " for " + str + " " + this.c.name() + ", view address: " + redirectDetails.f + ", requested URL: " + redirectDetails.g + ", redirect URL: " + mVar.d);
                                return null;
                            }
                        } else {
                            a(redirectDetails, mVar, eVar);
                            return eVar;
                        }
                    }
                }
                if (z2) {
                    u uVarA2 = DetectTouchUtils.a(str, redirectDetails.f);
                    long jLongValue2 = uVarA2 == null ? 0L : uVarA2.a.longValue();
                    Logger.d(this.a, "handle " + redirectDetails.e.name().toLowerCase() + ", last touch event time: " + jLongValue2 + ", diff: " + (jElapsedRealtime - jLongValue2) + ", threshold: " + iF);
                    redirectData.c = jLongValue2 == 0 || jElapsedRealtime - jLongValue2 > ((long) iF);
                    if (redirectData.b || (redirectData.a && redirectData.c)) {
                        Logger.d(this.a, "handle " + (redirectData.c ? "auto " : "") + redirectDetails.e.name().toLowerCase() + " for " + str + " " + this.c.name() + ", no banner info found, add to pending, webview: " + redirectDetails.f);
                        M.put(redirectDetails.f, redirectData);
                    } else {
                        Logger.d(this.a, "handle " + (redirectData.c ? "auto " : "") + redirectDetails.e.name().toLowerCase() + " for " + str + " " + this.c.name() + ", no banner info found, don't add to pending, webview: " + redirectDetails.f);
                    }
                } else {
                    a(redirectDetails, mVar, (e) null);
                }
            }
        }
        return null;
    }

    private void a(RedirectDetails redirectDetails, m mVar, e eVar) {
        if (eVar != null) {
            Logger.d(this.a, "add redirect log events to ad info, " + redirectDetails + ", " + mVar);
            if (redirectDetails.h.equals("shouldOverrideUrlLoading")) {
                eVar.a(redirectDetails.a, redirectDetails.b, "wnr", new ImpressionLog.a[]{new ImpressionLog.a("api", "so"), new ImpressionLog.a("url", redirectDetails.g), new ImpressionLog.a("dec", "cancel")});
            } else {
                Long l = redirectDetails.a;
                Long l2 = redirectDetails.b;
                ImpressionLog.a[] aVarArr = new ImpressionLog.a[2];
                aVarArr[0] = new ImpressionLog.a("typ", redirectDetails.e == RedirectDetails.RedirectType.a ? "redirect" : "expand");
                aVarArr[1] = new ImpressionLog.a("url", redirectDetails.g);
                eVar.a(l, l2, "jsm", aVarArr);
            }
            Long l3 = mVar.a;
            Long l4 = mVar.b;
            ImpressionLog.a[] aVarArr2 = new ImpressionLog.a[2];
            aVarArr2[0] = new ImpressionLog.a("typ", mVar.f != null ? mVar.f : "normal");
            aVarArr2[1] = new ImpressionLog.a("url", mVar.d);
            eVar.a(l3, l4, "int", aVarArr2);
            return;
        }
        Logger.d(this.a, "add redirect log events to view address, " + redirectDetails + ", " + mVar);
        if (redirectDetails.h.equals("shouldOverrideUrlLoading")) {
            a(redirectDetails.f, redirectDetails.a, redirectDetails.b, "wnr", new ImpressionLog.a[]{new ImpressionLog.a("api", "so"), new ImpressionLog.a("url", redirectDetails.g), new ImpressionLog.a("dec", "cancel")});
        } else {
            String str = redirectDetails.f;
            Long l5 = redirectDetails.a;
            Long l6 = redirectDetails.b;
            ImpressionLog.a[] aVarArr3 = new ImpressionLog.a[2];
            aVarArr3[0] = new ImpressionLog.a("typ", redirectDetails.e == RedirectDetails.RedirectType.a ? "redirect" : "expand");
            aVarArr3[1] = new ImpressionLog.a("url", redirectDetails.g);
            a(str, l5, l6, "jsm", aVarArr3);
        }
        String str2 = redirectDetails.f;
        Long l7 = mVar.a;
        Long l8 = mVar.b;
        ImpressionLog.a[] aVarArr4 = new ImpressionLog.a[2];
        aVarArr4[0] = new ImpressionLog.a("typ", mVar.f != null ? mVar.f : "normal");
        aVarArr4[1] = new ImpressionLog.a("url", mVar.d);
        a(str2, l7, l8, "int", aVarArr4);
    }

    public List<CreativeInfo> a(String str, String str2) {
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                if (eVar.K != null && eVar.K.equals(str2) && eVar.v != null && eVar.v.equals(str) && eVar.aa) {
                    return eVar.k();
                }
            }
            List<o> list = J.get(str);
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (o oVar : list) {
                    if (oVar.a != null && oVar.a.af() != null && oVar.a.af().equals(str2)) {
                        arrayList.add(oVar.a);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Logger.d(this.a, "get current CIs for webview address: " + str2 + ", found " + arrayList.size() + " pending CIs");
            }
            return arrayList;
        }
    }

    public List<CreativeInfo> b(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                if (eVar.ao != null && eVar.ao.equals(str2) && eVar.v != null && eVar.v.equals(str) && eVar.aa) {
                    arrayList.add(eVar.i());
                }
            }
        }
        return arrayList;
    }

    public List<CreativeInfo> c(String str, String str2) {
        List<CreativeInfo> listJ;
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                if (eVar != null && (listJ = eVar.j()) != null && !listJ.isEmpty() && listJ.get(0) != null && listJ.get(0).L().equals(str2)) {
                    return listJ;
                }
            }
            List<o> list = J.get(str);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (o oVar : list) {
                    if (oVar.a != null && oVar.a.L().equals(str2)) {
                        arrayList.add(oVar.a);
                    }
                }
                return arrayList;
            }
            return new ArrayList();
        }
    }

    public c b(String str) {
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                if (eVar.m != null && eVar.m.contains(str) && eVar.aa) {
                    return eVar;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(e eVar) {
        try {
            Logger.d(this.a, "clean started, currentActivityBanners size is " + I.size() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            if (eVar != null) {
                Logger.d(this.a, "clean, adding to reported impressions map. id =  " + eVar.L);
                synchronized (BannerFinder.class) {
                    this.L.add(eVar.L);
                }
                eVar.ac = true;
                if (eVar.ae != null) {
                    eVar.ae.cancel(false);
                }
                for (l lVar : eVar.g()) {
                    if (lVar.b != null && lVar.b.b != null) {
                        lVar.c = lVar.b.b;
                        Logger.d(this.a, "clean, set last impression screenshot filename to " + lVar.b.b);
                    }
                }
                if (eVar.j().isEmpty()) {
                    com.safedk.android.analytics.brandsafety.creatives.e.a(eVar.n);
                    SafeDKWebAppInterface.a(eVar.K);
                } else {
                    for (CreativeInfo creativeInfo : eVar.j()) {
                        if (creativeInfo != null) {
                            String strAf = creativeInfo.af();
                            com.safedk.android.analytics.brandsafety.creatives.e.a(strAf, creativeInfo);
                            com.safedk.android.analytics.brandsafety.creatives.e.a(eVar.n);
                            SafeDKWebAppInterface.a(strAf);
                        }
                    }
                }
                b((c) eVar);
            }
        } catch (Throwable th) {
            Logger.e(this.a, "Error in clean " + th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, boolean z, String str) {
        boolean z2 = !eVar.E;
        Logger.d(this.a, "reporting event started, root=" + str + ", info.isClickReported=" + eVar.F + ", info.isClicked()=" + eVar.d() + ", shouldReportImpression=" + z2 + ", eventId=" + eVar.L + ", isMature=" + z + ", isOnUiThread=" + com.safedk.android.utils.k.c());
        boolean z3 = !eVar.F && eVar.d();
        long j = 0;
        if (eVar.ai > 0 && eVar.aj > 0) {
            j = eVar.ai - eVar.aj;
        }
        ArrayList arrayList = new ArrayList();
        if (eVar.j().isEmpty()) {
            Logger.d(this.a, "reporting event, root=" + str + ", isMature=" + z + ", info=" + eVar);
            arrayList.add(a(eVar, eVar.h(), z, eVar.F || z3, j, (String) null));
            a((c) eVar);
        } else {
            for (l lVar : eVar.g()) {
                if (lVar.c() != null && lVar.c().V() == null) {
                    Logger.d(this.a, "reporting event - don't report CI as it was matched only by eventId and not by webview resources");
                    lVar.a(null);
                }
                String str2 = null;
                if (z && lVar.b != null && lVar.b.a != null) {
                    str2 = lVar.b.a + "_" + lVar.a;
                    Logger.d(this.a, "reporting event - imageFileIsValid filename = " + BrandSafetyUtils.a(eVar.p, lVar.b.a, eVar.c(), lVar.a, lVar.b.f));
                }
                Logger.d(this.a, "reporting event, root=" + str + ", isMature=" + z + ", info=" + eVar + ", uniformity=" + (lVar.b != null ? lVar.b.a(500) : 0.0f));
                arrayList.add(a(eVar, lVar, z, eVar.F || z3, j, str2));
                if (z && lVar.c() != null && lVar.b != null) {
                    if (this.B.size() <= SafeDK.getInstance().J()) {
                        Logger.d(this.a, "reporting event waiting to report file " + lVar.b.b);
                        a(eVar, lVar);
                    } else {
                        Logger.d(this.a, "reporting event no open slot for " + this.c + ", " + lVar.b.a);
                        BrandSafetyUtils.d(lVar.b.b);
                    }
                }
            }
        }
        if (StatsCollector.c() != null) {
            StatsCollector.c().a(arrayList);
        } else {
            Logger.d(this.a, "reporting event - stats collector instance is null, cannot report brand safety event");
        }
        if (z2) {
            eVar.b(true);
        }
        if (z3) {
            eVar.c(true);
            Logger.d(this.a, "reporting event - setIsClickReported set to true");
        }
    }

    private static BrandSafetyEvent a(e eVar, l lVar, boolean z, boolean z2, long j, String str) {
        return new BrandSafetyEvent(eVar.c(), eVar.q(), str, z2, eVar.d() ? eVar.e() : null, lVar.c(), eVar.a(), eVar.p(), lVar.a != null ? lVar.a : "", eVar.D, z, eVar.r(), lVar.b != null ? lVar.b.f : null, lVar.b != null ? lVar.b.c : 0L, lVar.b != null ? lVar.b.a(500) : 0.0f, lVar.b != null ? lVar.b.e : 0, eVar.ag, eVar.ah, j, eVar.ak, eVar.al, eVar.T, SafeDK.getInstance().e(), eVar.w(), eVar.M, eVar.N, eVar.P, eVar.Q, b(eVar, lVar).toString(), lVar.d, lVar.e, lVar.f, lVar.g);
    }

    protected void a(CreativeInfo creativeInfo, o oVar) {
        List<o> list;
        String strQ = creativeInfo.Q();
        Logger.d(this.a, "set CI details - adding as pending, sdk: " + strQ + " matching info: " + oVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        synchronized (BannerFinder.class) {
            List<o> list2 = J.get(strQ);
            if (list2 == null) {
                ArrayList arrayList = new ArrayList();
                J.put(strQ, arrayList);
                list = arrayList;
            } else {
                list = list2;
            }
            if (!CreativeInfoManager.a(strQ, AdNetworkConfiguration.ap, false)) {
                for (o oVar2 : list) {
                    if (oVar2.a != null && oVar2.a.equals(creativeInfo)) {
                        Logger.d(this.a, "set CI details - CI already exists in pending list, sdk: " + strQ + " matching info: " + oVar);
                        return;
                    }
                }
                list.add(oVar);
            } else {
                Logger.d(this.a, "set CI details - NOT adding as pending (config based), sdk: " + strQ + " matching info: " + oVar);
            }
        }
    }

    public boolean a(o oVar) {
        try {
            com.safedk.android.utils.k.b(this.a, "set CI details started. matchingInfo = " + oVar.toString() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            CreativeInfo creativeInfo = oVar.a;
            if (creativeInfo != null) {
                Logger.d(this.a, "set CI details - CI exists in matchingInfo, sdk = " + creativeInfo.Q());
                creativeInfo.g(BrandSafetyUtils.ScreenShotOrientation.b.equals(BrandSafetyUtils.c()));
                synchronized (BannerFinder.class) {
                    Logger.d(this.a, "set CI details - starting to iterate over current activity banners: " + I.keySet());
                    for (d dVar : I.keySet()) {
                        e eVar = I.get(dVar);
                        if (a(creativeInfo, eVar)) {
                            Logger.d(this.a, "set CI details - matched by webView/eventID, CI: " + creativeInfo);
                            if (creativeInfo.m() == null) {
                                Logger.d(this.a, "set CI details - updated creative info eventId to " + dVar.c + ", banner key = " + dVar);
                                creativeInfo.f(dVar.c);
                                creativeInfo.f(true);
                            }
                            if (creativeInfo.I() == null) {
                                String strName = BrandSafetyUtils.a(eVar.A).name();
                                Logger.d(this.a, "set CI details - set ad format: " + strName);
                                creativeInfo.p(strName);
                            }
                            if (CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.B, false)) {
                                Logger.d(this.a, "set CI details - SDK_USES_PLACEMENT_ID_ARRAY config item is true");
                                if (!creativeInfo.F().equals(dVar.b)) {
                                    Logger.d(this.a, "set CI details - updated creative info placementId to " + dVar.b + ", banner key = " + dVar);
                                    creativeInfo.h(dVar.b);
                                }
                            }
                            if (a(dVar.a, dVar.e, oVar)) {
                                return true;
                            }
                            if (creativeInfo.B()) {
                                Logger.d(this.a, "set CI details - unreal match and event id set happened, setting ci event id back to null");
                                creativeInfo.f(false);
                                creativeInfo.f(null);
                            }
                        }
                    }
                    a(creativeInfo, oVar);
                    return true;
                }
            }
        } catch (Throwable th) {
            Logger.e(this.a, "set CI details exception: " + th.getMessage(), th);
        }
        return false;
    }

    private boolean a(CreativeInfo creativeInfo, e eVar) {
        if (eVar == null) {
            Logger.d(this.a, "verify matching - banner info is null");
            return false;
        }
        if (eVar.v == null) {
            Logger.d(this.a, "verify matching - banner info maxSdk is null");
            return false;
        }
        if (creativeInfo == null) {
            Logger.d(this.a, "verify matching - creative info is null");
            return false;
        }
        String strQ = creativeInfo.Q();
        if (!eVar.v.equals(strQ)) {
            Logger.d(this.a, "verify matching  - sdks does not match, ci sdk is: " + strQ + " and banner sdk is: " + eVar.v);
            return false;
        }
        Logger.d(this.a, "verify matching - ci sdk is: " + strQ + ", banner info: " + eVar);
        if (eVar.L != null && creativeInfo.m() != null && !eVar.L.equals(creativeInfo.m())) {
            Logger.d(this.a, "verify matching - incompatible event ID, ci: " + creativeInfo.m() + ", info: " + eVar.L);
            if (!CreativeInfoManager.a(eVar.v, AdNetworkConfiguration.av, false)) {
                return false;
            }
            creativeInfo.u("CiMatchingWithIncompatibleEventId:" + creativeInfo.m());
        }
        return a(creativeInfo.ae(), creativeInfo.af(), eVar);
    }

    private boolean a(String str, String str2, e eVar) {
        if (str2 == null || MediaPlayer.class.getCanonicalName().equals(str)) {
            Logger.d(this.a, "verify matching object skipped, event ID: " + eVar.L + ", object address: " + str2 + ", object type: " + str);
            return true;
        }
        if (eVar.x() != null && eVar.x().contains(str2)) {
            Logger.d(this.a, "verify matching object done, event ID: " + eVar.L + ", object address: " + str2 + ", views hierarchy: " + eVar.x());
            return true;
        }
        if (CreativeInfoManager.a(str2, eVar)) {
            Logger.d(this.a, "verify matching object done, multiple webviews detected for banner. event ID: " + eVar.L + ", object address: " + str2 + ", views hierarchy: " + eVar.x());
            return true;
        }
        Logger.d(this.a, "verify matching object failed, event ID: " + eVar.L + ", object address: " + str2 + ", views hierarchy: " + eVar.x());
        return false;
    }

    private boolean a(String str, String str2, o oVar) {
        e eVar;
        com.safedk.android.utils.k.b(this.a, "set CI started, adUnitId=" + str + " matchingInfo=" + oVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (oVar == null) {
            Logger.d(this.a, "set CI - no matching info");
            return false;
        }
        CreativeInfo creativeInfo = oVar.a;
        if (creativeInfo != null) {
            d dVar = new d(creativeInfo.i() != null ? creativeInfo.i() : str, creativeInfo.F(), creativeInfo.m(), creativeInfo.Q(), str2, creativeInfo.K());
            Logger.d(this.a, "set CI - activity key: " + dVar);
            synchronized (BannerFinder.class) {
                Iterator<d> it = I.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        eVar = null;
                        break;
                    }
                    d next = it.next();
                    if (dVar.a(next, creativeInfo)) {
                        eVar = I.get(next);
                        break;
                    }
                }
            }
            com.safedk.android.utils.k.b(this.a, "set CI - current activity banner: " + eVar + ", current activity banners: " + I);
            if (eVar != null) {
                if (!eVar.ad && StatsReporter.b().a(creativeInfo, eVar)) {
                    eVar.ad = true;
                }
                CreativeInfo creativeInfoI = eVar.i();
                if (creativeInfoI != null) {
                    Logger.d(this.a, "set CI - previous CI id: " + creativeInfoI.L());
                    if (creativeInfoI.L() != null && creativeInfoI.L().equals(creativeInfo.L())) {
                        CreativeInfoManager.b(creativeInfoI);
                        com.safedk.android.utils.k.b(this.a, "set CI - already matched, same ad ID. current match: " + creativeInfo.X() + ", previous match: " + creativeInfoI.X());
                    }
                }
                boolean z = creativeInfo.V() != null;
                creativeInfo.a(oVar.b, oVar.c);
                Logger.d(this.a, "set CI - current banner webview address: " + eVar.K + " is CI set earlier: " + z);
                Logger.d(this.a, "set CI - current banner: " + eVar);
                Logger.d(this.a, "set CI - current debug info: " + creativeInfo.U());
                eVar.a(creativeInfo);
                if (!z) {
                    a(eVar.h());
                    eVar.h().d();
                }
                Logger.d(this.a, "set CI - CI is set for activity banner " + dVar + ". CI : " + creativeInfo);
                if (j(eVar.c()) && creativeInfo.v() && eVar.am != null && !eVar.H && eVar.am.d != null) {
                    eVar.am.d.cancel(false);
                    eVar.am = null;
                    Logger.d(this.a, "set CI - canceling running impressionHandlerTask (ad is a video ad) " + eVar);
                }
                k(creativeInfo.af());
                if (eVar.K != null && (eVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.c || eVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.b)) {
                    com.safedk.android.utils.k.b(this.a, "set CI - attach resources to CI, webview address: " + eVar.K + " , ci: " + creativeInfo);
                    com.safedk.android.analytics.brandsafety.creatives.e.a(eVar.K, creativeInfo);
                }
                if (creativeInfoI != null && creativeInfoI.L() != null && creativeInfoI.L().equals(creativeInfo.L())) {
                    for (String str3 : creativeInfoI.q()) {
                        if (!creativeInfo.q().contains(str3)) {
                            Logger.d(this.a, "set CI - added resource URL " + str3 + " to CI");
                            creativeInfo.q().add(str3);
                        }
                    }
                    for (String str4 : creativeInfoI.p()) {
                        if (!creativeInfo.p().contains(str4)) {
                            Logger.d(this.a, "set CI - added DSP URL " + str4 + " to CI");
                            creativeInfo.p().add(str4);
                        }
                    }
                }
                b(eVar, creativeInfo);
                a(eVar, false, "setCreativeInfo");
                return true;
            }
            com.safedk.android.utils.k.b(this.a, "set CI - no activity banner, cannot set CI. current activity banners: " + I);
            CreativeInfoManager.b(creativeInfo);
            return false;
        }
        Logger.d(this.a, "set CI - no CI");
        return false;
    }

    private boolean a(c cVar, String str, String str2) {
        if (cVar != null) {
            String strC = com.safedk.android.utils.k.c(str, "clcode");
            Logger.d(this.a, "check ad click URL validity - clcode: " + strC + ", view address: " + str2 + ", views hierarchy: " + cVar.x());
            CreativeInfo creativeInfoI = cVar.i();
            if ((strC != null && creativeInfoI != null && !creativeInfoI.L().equals(strC)) || cVar.x() == null || str2 == null || !cVar.x().contains(str2)) {
                Logger.d(this.a, "check ad click URL validity - ad ID or view address does not match. clcode: " + strC + ", view address: " + str2 + ", views hierarchy: " + cVar.x());
                return false;
            }
        }
        return true;
    }

    public boolean a(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        Logger.d(this.a, "set ad click URL started, sdkPackageName: " + str2 + ", url: " + str + ", view address: " + str3 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        List<CreativeInfo> listA = a(str2, str3);
        if (listA != null) {
            Iterator<CreativeInfo> it = listA.iterator();
            while (true) {
                z = z3;
                if (!it.hasNext()) {
                    break;
                }
                CreativeInfo next = it.next();
                if (!next.af().equals(str3) || next.ah()) {
                    z3 = z;
                } else {
                    Logger.d(this.a, "check ad click URL validity - view address: " + str3 + ", updating click_url in pending CIs list. url = " + str + ", adId = " + next.L());
                    next.t(str);
                    z3 = true;
                }
            }
        } else {
            z = false;
        }
        if (str != null) {
            synchronized (BannerFinder.class) {
                for (e eVar : I.values()) {
                    if (eVar == null || eVar.c() == null || !SdksMapping.isSameSdkByPackages(eVar.c(), str2) || !a(eVar, str, str3)) {
                        z2 = z;
                    } else {
                        if (!eVar.d()) {
                            Logger.d(this.a, "set ad click URL - current activity banner is not marked as clicked, setting candidate: " + str);
                            h(str, str3);
                        } else if (eVar.e() == null) {
                            com.safedk.android.utils.k.b(this.a, "set ad click URL - no click URL yet, setting click URL: " + str + ", CI: " + eVar.i());
                            if (eVar.c(str)) {
                                a(eVar, false, "setCurrentAdClickURL");
                            }
                        } else {
                            com.safedk.android.utils.k.b(this.a, "set ad click URL - click URL already set: " + eVar.e() + ", CI: " + eVar.i());
                        }
                        z2 = true;
                    }
                    z = z2;
                }
            }
        }
        return z;
    }

    public void b(String str, String str2, String str3) {
    }

    public void l(String str) {
        Logger.d(this.a, "stop taking screenshots started, address = " + str + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                Logger.d(this.a, "stop taking screenshots - checking banner info address = " + eVar.K);
                if (eVar.K != null && eVar.K.equals(str)) {
                    Logger.d(this.a, "stop taking screenshots - address found. setting requestNoSamplingReceived. banner info address = " + eVar.K);
                    eVar.O = true;
                    for (l lVar : eVar.g()) {
                        if (lVar.c() != null && str != null && str.equals(lVar.c().af())) {
                            a(lVar);
                            if (lVar.b != null && lVar.b.b != null) {
                                Logger.d(this.a, "stop taking screenshots - removing hash and file " + lVar.b.b);
                                BrandSafetyUtils.d(lVar.b.b);
                                lVar.b.a = null;
                            }
                        }
                    }
                    a(eVar, false, "stopTakingScreenshotsForImpression");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i) {
        boolean zB = BrandSafetyUtils.b(i);
        Logger.d(this.a, "should stop sampling, max uniformed pixels count=" + i + ", return value=" + zB);
        return zB;
    }

    public void g() {
        Logger.d(this.a, "on background started");
        if (I != null) {
            for (e eVar : I.values()) {
                if (eVar.aa && eVar.p == this.c) {
                    eVar.a("bgr", new ImpressionLog.a[0]);
                    a(eVar, false, "onBackground");
                }
            }
        }
        BrandSafetyUtils.g();
    }

    public void h() {
        Logger.d(this.a, "on foreground started");
        if (I != null) {
            for (e eVar : I.values()) {
                if (eVar.aa && eVar.p == this.c) {
                    eVar.a("fgr", new ImpressionLog.a[0]);
                    a(eVar, false, "onForeground");
                }
            }
        }
    }

    private void h(String str, String str2) {
        N = new h(System.currentTimeMillis(), str, str2);
    }

    public static synchronized void a(String str, MaxAdView maxAdView, BrandSafetyUtils.AdType adType) {
        if (str != null && maxAdView != null) {
            P.put(BrandSafetyUtils.a(maxAdView), adType);
            List<WeakReference<MaxAdView>> arrayList = O.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                O.put(str, arrayList);
                Logger.d("BannerFinder", "add Max ad view: added adUnitId: " + str + " to maxAdViews map, isOnUiThread = " + com.safedk.android.utils.k.c());
            } else if (arrayList.get(0).get() != maxAdView) {
            }
            arrayList.add(0, new WeakReference<>(maxAdView));
            Logger.d("BannerFinder", "add Max ad view: " + maxAdView + ", address: " + BrandSafetyUtils.a(maxAdView) + ", list size: " + arrayList.size());
        }
    }

    public static synchronized void a(MaxAdView maxAdView) {
        P.remove(BrandSafetyUtils.a(maxAdView));
        Iterator<String> it = O.keySet().iterator();
        while (it.hasNext() && !a(it.next(), maxAdView)) {
        }
    }

    public static synchronized boolean a(String str, MaxAdView maxAdView) {
        boolean z;
        List<WeakReference<MaxAdView>> list = O.get(str);
        if (maxAdView == null || list == null) {
            z = false;
        } else {
            for (WeakReference<MaxAdView> weakReference : list) {
                if (weakReference != null && maxAdView == weakReference.get()) {
                    weakReference.clear();
                    list.remove(weakReference);
                    Logger.d("BannerFinder", "remove Max ad view: " + maxAdView + ", address: " + BrandSafetyUtils.a(maxAdView) + ", list size: " + list.size() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                    if (list.isEmpty()) {
                        O.remove(str);
                        Logger.d("BannerFinder", "remove Max ad view: removing adUnitId: " + str + " from maxAdViews");
                    }
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public void b(l lVar) {
        a(lVar);
    }

    public void a(l lVar) {
        Logger.d(this.a, "remove impression screenshots started with impression: " + lVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        Logger.d(this.a, "remove impression screenshots started report impression size is: " + (this.C != null ? Integer.valueOf(this.C.size()) : "null"));
        if (lVar != null) {
            String str = lVar.c;
            if (str == null && lVar.b != null) {
                str = lVar.b.b;
            }
            if (str != null) {
                Logger.d(this.a, "Calling remove ad files, filename = " + str);
                BrandSafetyUtils.d(str);
                lVar.c = null;
            } else {
                Logger.d(this.a, "lastActivityImpressionScreenshotFilename is null and image is: " + lVar.b);
            }
        }
        if (this.C != null) {
            this.C.clear();
        }
    }

    public class a implements Runnable {
        e a;
        WeakReference<View> b;
        int c = 0;
        ScheduledFuture<?> d;
        int e;

        public a(e eVar, WeakReference<View> weakReference, int i) {
            this.b = weakReference;
            this.a = eVar;
            this.e = i;
            String strA = BrandSafetyUtils.a(weakReference.get());
            if (eVar != null) {
                eVar.K = strA;
                l lVarH = eVar.h();
                Logger.d(BannerFinder.this.a, "Impression handler task: webviewAddress: " + strA + ", impression is: " + lVarH + " CI is: " + (lVarH != null ? lVarH.c() : null) + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                if (lVarH != null && lVarH.c() != null) {
                    com.safedk.android.analytics.brandsafety.creatives.e.a(strA, lVarH.c());
                    return;
                }
                return;
            }
            Logger.d(BannerFinder.this.a, "Impression handler task: currentActivityBanner is null with webview address: " + strA);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                this.c++;
                if (com.safedk.android.utils.k.a(this.a.af)) {
                    if (this.c >= this.e || this.a.ac) {
                        Logger.d(BannerFinder.this.a, "Going to report banner, eventId=" + this.a.L + ", stopTimerAndReport=" + this.a.ac + ", image counter=" + this.c + ", max attempts=" + this.e + ", isImpressionReported=" + this.a.E);
                        if (!this.a.E) {
                            BannerFinder.this.a(this.a, false, "ImpressionHandlerTask");
                        }
                        this.b.clear();
                        this.d.cancel(false);
                        return;
                    }
                    if (!this.a.O) {
                        if (BannerFinder.this.a(this.a) && com.safedk.android.utils.k.a(this.b)) {
                            a(this.a, this.b.get());
                            if ((this.b.get() instanceof ViewGroup) && CreativeInfoManager.a(this.a.c(), AdNetworkConfiguration.ac, false)) {
                                BannerFinder.this.a((ViewGroup) this.b.get(), this.a);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Logger.d(BannerFinder.this.a, "no creative info yet or request no sampling received, current activity banner = " + this.a);
                    return;
                }
                Logger.d(BannerFinder.this.a, "timer task cannot be started: banner activity=" + (!com.safedk.android.utils.k.a(this.a.af) ? "" : ((Activity) this.a.af.get()).getClass().getName()) + ", current activity banner=" + this.a);
            }
        }

        private void a(final e eVar, final View view) {
            if (eVar != null && view != null) {
                try {
                    Logger.d(BannerFinder.this.a, "Taking screenshot, view=" + view + ", event id=" + eVar.L + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                    eVar.c();
                    WeakReference weakReference = eVar.af;
                    if (com.safedk.android.utils.k.a(weakReference)) {
                        ((Activity) weakReference.get()).runOnUiThread(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                final Bitmap bitmapA = ScreenshotHelper.a(view, SafeDK.getInstance().X());
                                BannerFinder.this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.a.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        a.this.a(eVar, bitmapA, a.this.c);
                                    }
                                });
                            }
                        });
                    }
                } catch (Throwable th) {
                    Logger.e(BannerFinder.this.a, "Error while taking screenshot", th);
                    Logger.printStackTrace();
                    new CrashReporter().caughtException(th);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(e eVar, Bitmap bitmap, int i) {
            if (bitmap != null) {
                String strC = eVar.c();
                BrandSafetyUtils.a aVarB = BrandSafetyUtils.b(strC, bitmap);
                int iA = aVarB.a();
                BrandSafetyUtils.ScreenshotValidity screenshotValidityB = BrandSafetyUtils.b(strC, aVarB);
                if (screenshotValidityB == BrandSafetyUtils.ScreenshotValidity.a) {
                    String strA = BrandSafetyUtils.a(bitmap);
                    BrandSafetyUtils.ScreenShotOrientation screenShotOrientationB = BrandSafetyUtils.b(bitmap);
                    l lVarH = eVar.h();
                    String strA2 = BrandSafetyUtils.a(bitmap, BannerFinder.this.c, strA, strC, lVarH.a, screenShotOrientationB);
                    if (!BannerFinder.this.e(strA2, strC, strA)) {
                        Logger.d(BannerFinder.this.a, "process screenshot - image is not valid : " + strA2);
                    }
                    Logger.d(BannerFinder.this.a, "process screenshot - screenshot file created, counter = " + i + " filename = " + strA2 + ", hash = " + strA);
                    long jC = BrandSafetyUtils.c(strA2);
                    Logger.d(BannerFinder.this.a, "process screenshot - hash " + strA + ", stored file size is " + jC + " bytes, counter is " + i + ", uniform pixel count is " + iA + " (" + ((iA / 500.0f) * 100.0f) + "%)");
                    int size = BannerFinder.this.B.size();
                    if (!BannerFinder.this.e(strA, lVarH.a)) {
                        if (size <= SafeDK.getInstance().J()) {
                            if (lVarH.b != null && lVarH.b.a != null && !lVarH.b.a.equals(strA)) {
                                Logger.d(BannerFinder.this.a, "process screenshot - removing ad file " + lVarH.b.b);
                                BrandSafetyUtils.d(lVarH.b.b);
                            }
                            lVarH.b("img", new ImpressionLog.a[]{new ImpressionLog.a("typ", "can")});
                            Logger.d(BannerFinder.this.a, "process screenshot - setting data hash = " + strA + ", file name = " + strA2 + ", file size = " + jC + ", max uniformed pixel count = " + iA + ", image counter = " + i);
                            lVarH.b = new j(strA, strA2, jC, iA, i, screenShotOrientationB, false);
                            BannerFinder.this.a(eVar, false, "processScreenshot");
                        } else if (!BannerFinder.this.d(strA, lVarH.a)) {
                            Logger.d(BannerFinder.this.a, "process screenshot - No open slot for " + strA + "_" + lVarH.a);
                            BrandSafetyUtils.d(strA2);
                        } else {
                            Logger.d(BannerFinder.this.a, "process screenshot - Image " + strA + "_" + lVarH.a + " is already scheduled for upload");
                        }
                    } else {
                        Logger.d(BannerFinder.this.a, "process screenshot - Not saving file for " + strA + "_" + lVarH.a);
                        BrandSafetyUtils.d(strA2);
                    }
                    if (BannerFinder.this.a(iA)) {
                        if (!TextUtils.isEmpty(strA)) {
                            eVar.d(true);
                            eVar.ac = true;
                        }
                        lVarH.a("img", new ImpressionLog.a[]{new ImpressionLog.a("typ", "fin")});
                        return;
                    }
                    return;
                }
                Logger.d(BannerFinder.this.a, "process screenshot - screenshot is not valid: " + screenshotValidityB.name() + ", pixel count: " + iA + ", counter = " + i + ", try again...");
            }
        }
    }

    protected boolean a(e eVar) {
        if (eVar != null) {
            if (!SafeDK.getInstance().I()) {
                CreativeInfo creativeInfoI = eVar.i();
                if (creativeInfoI == null) {
                    Logger.d(this.a, "don't take screenshot, no creative info yet");
                } else {
                    boolean zA = CreativeInfoManager.a(eVar.v, AdNetworkConfiguration.R, false);
                    if (creativeInfoI.ah() && !zA) {
                        Logger.d(this.a, "don't take screenshot, multi ad, sdk: " + eVar.v);
                    } else {
                        Logger.d(this.a, "take screenshot, banner ad");
                        return true;
                    }
                }
            } else {
                Logger.d(this.a, "take screenshot, SafeDK Config item 'AlwaysTakeScreenshot' is true");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(d dVar, Bundle bundle, String str) {
        e eVar = I.get(dVar);
        if (eVar == null || dVar.g == null) {
            return false;
        }
        d dVar2 = Q.get(dVar.a);
        if (dVar2 != null && !dVar2.equals(dVar)) {
            Logger.d(this.a, "clear CI from banner info - a new banner has loaded instead, not deleting it");
            return false;
        }
        Logger.d(this.a, "clear CI from banner info started with maxCreativeId: " + str + " and webview address: " + dVar.g + " and adInfoKey: " + dVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        Logger.d(this.a, "clear CI from banner info started with impressions size: " + eVar.g().size() + " banner info: " + eVar);
        List<l> listG = eVar.g();
        for (l lVar : listG) {
            a(lVar);
            if (StatsCollector.c() != null) {
                StatsCollector.c().a(lVar.a);
            }
        }
        listG.clear();
        long j = eVar.ai;
        long j2 = eVar.aj;
        e eVarA = a((Activity) eVar.af.get(), eVar.v, dVar.c, bundle);
        eVarA.aa = true;
        eVarA.ag = true;
        eVarA.ai = j;
        eVarA.aj = j2;
        eVarA.ah = true;
        I.put(dVar, eVarA);
        Logger.d(this.a, "handle WILL_DISPLAY New activity banner created for " + eVarA.v + ", banner key is " + dVar + ", current activity banners size is " + I.size());
        dVar.h = null;
        return true;
    }

    private boolean a(String str, WeakReference<MaxAdView> weakReference, d dVar) {
        if (!CreativeInfoManager.a(str, AdNetworkConfiguration.am, false) || dVar.g == null) {
            return false;
        }
        List listA = a((ViewGroup) weakReference.get());
        List listC = c(listA);
        List listB = b(listA);
        Logger.d(this.a, "find banner impression - webview is: " + dVar.g + " there are " + listB.size() + " webViews and the views addresses list is: " + listC + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (listC.contains(dVar.g) || listB.size() <= 0) {
            return false;
        }
        Logger.d(this.a, "web view scanner - did not find webview address " + dVar.g + " inside the views list, first webview address is: " + BrandSafetyUtils.a(((WeakReference) listB.get(0)).get()));
        return true;
    }

    protected void a(String str, String str2, d dVar, String str3, List<WeakReference<View>> list, List<String> list2) {
        try {
            List<WeakReference<MaxAdView>> list3 = O.get(dVar.a);
            synchronized (BannerFinder.class) {
                if (list3 != null) {
                    for (WeakReference<MaxAdView> weakReference : list3) {
                        if (weakReference.get() != null) {
                            Logger.d(this.a, "find banner impression - sdk: " + str + ", ad unit id: " + dVar.a + ", max ad view: " + weakReference.get().toString() + ", address: " + BrandSafetyUtils.a(weakReference.get()) + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            list2.add(BrandSafetyUtils.a(weakReference.get()));
                            arrayList2.add("h1c1:" + weakReference.get().toString());
                            String strL = BrandSafetyUtils.l(str3);
                            dVar.i = a(str, weakReference, dVar);
                            a(weakReference.get(), str, strL, str2, dVar, list, arrayList, list2, arrayList2, 1, false, false);
                            Logger.d(this.a, "scan for banner views - viewHierarchy is: " + list2);
                            if (!list.isEmpty()) {
                                Logger.d(this.a, "find banner impression - found views: " + arrayList);
                                com.safedk.android.utils.k.b(this.a, "find banner impression - views hierarchy: " + arrayList2);
                                return;
                            }
                            Logger.d(this.a, "find banner impression - no new views found for top view: " + weakReference.get().toString());
                        } else {
                            Logger.d(this.a, "find banner impression - sdk: " + str + ", ad unit id: " + dVar.a + ", no max ad view found");
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e(this.a, "Failed while scanning the screen for banners", th);
            new CrashReporter().caughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x019f */
    public void a(List<WeakReference<View>> list, d dVar, long j) {
        boolean z;
        Logger.d(this.a, "report completed banners started, views = " + list + ", adInfoKey = " + dVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        final ArrayList arrayList = new ArrayList();
        synchronized (BannerFinder.class) {
            for (Map.Entry<d, e> entry : I.entrySet()) {
                if (entry.getKey().equals(dVar)) {
                    Logger.d(this.a, "report completed banners Skipping banner info of new impression, key=" + entry.getKey());
                } else if (!entry.getKey().a.equals(dVar.a)) {
                    Logger.d(this.a, "report completed banners Skipping banner info of another adUnitId, key=" + entry.getKey());
                } else if (j <= entry.getValue().ai) {
                    Logger.d(this.a, "report completed banners Skipping banner info of later impression, key=" + entry.getKey());
                } else {
                    Logger.d(this.a, "report completed banners Check to report banner info, adInfoKey=" + entry.getKey());
                    entry.getKey();
                    e value = entry.getValue();
                    if (value.K == null) {
                        z = false;
                        break;
                    }
                    Logger.d(this.a, "report completed banners Looking for completed banners to report, WebView=" + value.K);
                    if (list == null) {
                        z = false;
                        break;
                    }
                    Iterator<WeakReference<View>> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        String strA = BrandSafetyUtils.a(it.next().get());
                        if (value.K.equals(strA)) {
                            Logger.d(this.a, "report completed banners WebView address still active, WebView=" + strA);
                            z = true;
                            break;
                        }
                    }
                    if (!z && value.aa) {
                        Logger.d(this.a, "report completed banners executing postponed banner reporting for eventId " + value.L);
                        value.a("adr", new ImpressionLog.a[0]);
                        value.aa = false;
                        value.U = true;
                        arrayList.add(entry);
                    }
                }
            }
        }
        if (arrayList != null && arrayList.size() > 0) {
            this.D.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.1
                @Override // java.lang.Runnable
                public void run() {
                    for (Map.Entry entry2 : arrayList) {
                        Logger.d(BannerFinder.this.a, "report completed banners starting reporting for eventId " + ((e) entry2.getValue()).L);
                        if (!BannerFinder.this.L.contains(((d) entry2.getKey()).c)) {
                            BannerFinder.this.a((e) entry2.getValue(), true, "reportCompletedBanners");
                            synchronized (BannerFinder.class) {
                                BannerFinder.I.remove(entry2.getKey());
                            }
                            BannerFinder.this.b((e) entry2.getValue());
                        }
                    }
                }
            }, 3L, TimeUnit.SECONDS);
        }
    }

    protected void a(ViewGroup viewGroup, String str, String str2, String str3, d dVar, List<WeakReference<View>> list, List<v> list2, List<String> list3, List<String> list4, int i, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (viewGroup != null) {
            int i2 = i + 1;
            int i3 = 0;
            while (i3 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i3);
                String strA = BrandSafetyUtils.a(childAt);
                list3.add(strA);
                list4.add("h" + i2 + "c" + (i3 + 1) + ":" + childAt);
                e eVar = I.get(dVar);
                if (!((eVar != null && eVar.i() == null && eVar.m != null && eVar.m.size() > 0) || !CreativeInfoManager.a(str, AdNetworkConfiguration.w, false)) || !a(childAt, str, str3, dVar)) {
                    if (TextUtils.isEmpty(str2)) {
                        z3 = true;
                    } else if (str2.equals(strA)) {
                        Logger.d(this.a, "scan for banner views - verified by ad network view address received from Max: " + str2 + ", view: " + childAt + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (z3) {
                        a(viewGroup, str, dVar);
                    }
                    if (z3 && (childAt instanceof WebView)) {
                        a(childAt, str, list, list2, dVar);
                        return;
                    }
                    if (z3 && a(str, childAt)) {
                        a(childAt, str, list, list2, dVar);
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if ((childAt instanceof TextView) && z4) {
                        if (eVar != null && eVar.i() != null && !eVar.E()) {
                            TextView textView = (TextView) childAt;
                            eVar.i().y("text:" + textView.getText().toString());
                            Logger.d(this.a, "scan for banner views - added text " + textView.getText().toString());
                        }
                    } else if (childAt instanceof ViewGroup) {
                        a((ViewGroup) childAt, str, str2, str3, dVar, list, list2, list3, list4, i2, z3, z4);
                    }
                    i3++;
                    z2 = z4;
                    z = z3;
                } else {
                    return;
                }
            }
        }
    }

    protected void b(ViewGroup viewGroup, List<v> list, List<String> list2, int i) {
        if (viewGroup != null) {
            int i2 = i + 1;
            int i3 = 0;
            while (true) {
                int i4 = i3;
                if (i4 < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(i4);
                    list2.add("h" + i2 + "c" + (i4 + 1) + ":" + childAt);
                    if (childAt instanceof WebView) {
                        list.add(new v(BrandSafetyUtils.a(childAt), childAt.getClass().getName(), childAt.getWidth(), childAt.getHeight()));
                        Logger.d(this.a, "found expanded view: " + childAt + ": width: " + childAt.getWidth() + " height: " + childAt.getHeight() + " sdk: " + childAt.getClass().getName());
                    } else if (childAt instanceof ViewGroup) {
                        b((ViewGroup) childAt, list, list2, i2);
                    }
                    i3 = i4 + 1;
                } else {
                    return;
                }
            }
        }
    }

    protected void a(ViewGroup viewGroup, e eVar) {
        Logger.d(this.a, "collect banner text started. view : " + viewGroup + ", bannerInfo : " + eVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (viewGroup != null) {
            if (eVar.E()) {
                Logger.d(this.a, "collect banner text - ad is a native ad: " + viewGroup + ", child count is: " + viewGroup.getChildCount());
                return;
            }
            Logger.d(this.a, "collect banner text - view is: " + viewGroup + ", child count is: " + viewGroup.getChildCount());
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(i2);
                    Logger.d(this.a, "collect banner text - child view " + i2 + " is: " + childAt);
                    if (childAt instanceof TextView) {
                        Logger.d(this.a, "collect banner text - text box found. view " + childAt);
                        if (eVar != null && eVar.i() != null) {
                            TextView textView = (TextView) childAt;
                            eVar.i().y("text:" + textView.getText().toString());
                            Logger.d(this.a, "collect banner text - added text " + textView.getText().toString());
                        }
                    } else if (childAt instanceof ViewGroup) {
                        a((ViewGroup) childAt, eVar);
                    }
                    i = i2 + 1;
                } else {
                    return;
                }
            }
        }
    }

    protected boolean a(View view, String str, List<WeakReference<View>> list, List<v> list2, d dVar) {
        String strA = BrandSafetyUtils.a(view);
        Logger.d(this.a, "handle ad view - view is an instance of " + view.getClass().getName() + " : " + strA + ", class : " + view.getClass().getCanonicalName() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        String sdkPackageByClass = SdksMapping.getSdkPackageByClass(view.getClass().getName());
        Logger.d(this.a, "handle ad view - sdk of view: " + sdkPackageByClass + ", sdk: " + str + " and event id: " + dVar.c);
        if ((c(view) || sdkPackageByClass == null || sdkPackageByClass.equals(str)) && !m(strA)) {
            list2.add(new v(strA, view.getClass().getName(), view.getWidth(), view.getHeight()));
            list.add(new WeakReference<>(view));
            Logger.d(this.a, "found view: " + view + ": width: " + view.getWidth() + " height: " + view.getHeight() + " sdk: " + view.getClass().getName());
            if (view instanceof WebView) {
                return true;
            }
        }
        Logger.d(this.a, "view is not a valid instance of web view, or web view already matched, view: " + view);
        return false;
    }

    public static boolean c(View view) {
        return view != null && view.getClass().getName().equals("com.applovin.mediation.nativeAds.MaxNativeAdView");
    }

    private boolean a(final View view, String str, final String str2, final d dVar) {
        String strC;
        final AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(str);
        if (adNetworkDiscoveryH == null) {
            Logger.d(this.a, "extract ad ID from view - no discovery object for: " + str);
            return false;
        }
        boolean zA = CreativeInfoManager.a(str, AdNetworkConfiguration.v, false);
        boolean zA2 = CreativeInfoManager.a(str, AdNetworkConfiguration.O, false);
        boolean zA3 = CreativeInfoManager.a(str, AdNetworkConfiguration.N, false);
        boolean zA4 = CreativeInfoManager.a(str, AdNetworkConfiguration.ab, false);
        e eVar = I.get(dVar);
        if (zA) {
            if (eVar != null && eVar.i() == null && eVar.m != null && (strC = adNetworkDiscoveryH.c(view)) != null && eVar.i() == null) {
                Logger.d(this.a, "extract ad ID from view - ad ID extracted from view: " + strC + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                if (zA2 && str2 != null && !str2.equals(strC)) {
                    Logger.d(this.a, "extract ad ID from view - value extracted (" + strC + ") from widget is not equal to creative ID (" + str2 + ")");
                    return true;
                }
                Logger.d(this.a, "extract ad ID from view - attempting to locate ci by ad ID value " + strC + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                CreativeInfo creativeInfoA = adNetworkDiscoveryH.a(strC);
                if (creativeInfoA != null) {
                    Logger.d(this.a, "extract ad ID from view - CI found, ad ID = " + strC + ", view : " + view.toString() + ", ci : " + creativeInfoA);
                    creativeInfoA.a(view);
                    creativeInfoA.f(dVar.c);
                    creativeInfoA.h(dVar.b);
                    b(creativeInfoA, eVar);
                    Logger.d(this.a, "extract ad ID from view - ci placementId set to " + dVar.b + ", event ID : " + dVar.c + " , ad type  = " + creativeInfoA.K());
                    a(new o(creativeInfoA, "exact_ad_object", strC));
                } else {
                    Logger.d(this.a, "extract ad ID from view - CI not found, adId = " + strC);
                }
            }
        } else if (zA3) {
            final e eVar2 = I.get(dVar);
            final boolean zA5 = CreativeInfoManager.a(str, AdNetworkConfiguration.am, false);
            final String strA = BrandSafetyUtils.a(view);
            d dVar2 = Q.get(dVar.a);
            final boolean z = dVar.i && !dVar.g.equals(strA) && (dVar2 == null || dVar2.equals(dVar));
            if (eVar2 != null && (eVar2.j().isEmpty() || z)) {
                this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!zA5 || eVar2.j().isEmpty() || (z && (view instanceof WebView))) {
                                List<CreativeInfo> listA = adNetworkDiscoveryH.a(new WeakReference(view), str2, false);
                                if (listA == null || listA.size() == 0) {
                                    Logger.d(BannerFinder.this.a, "extract ad ID from view - reflect CI not found for max creative Id: " + str2 + " and creative info size is: " + eVar2.j().size());
                                    return;
                                }
                                Logger.d(BannerFinder.this.a, "extract ad ID from view - ad info's webview is: " + dVar.g + " and view address is: " + strA + " and max creative id: " + str2 + " and banner info CI list size is: " + eVar2.j().size() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                                Logger.d(BannerFinder.this.a, "extract ad ID from view - is the view webView? " + (view instanceof WebView) + " and event id is: " + dVar.c);
                                for (CreativeInfo creativeInfo : listA) {
                                    creativeInfo.a(view);
                                    creativeInfo.a(BannerFinder.this.c);
                                    creativeInfo.f(dVar.c);
                                    String strF = creativeInfo.F();
                                    creativeInfo.h(dVar.b);
                                    if (creativeInfo.L() == null) {
                                        creativeInfo.r(creativeInfo.N());
                                    }
                                    Logger.d(BannerFinder.this.a, "extract ad ID from view - reflect CI found, view : " + view + " did webview replaced? " + z + ", ci : " + creativeInfo.X());
                                    Logger.d(BannerFinder.this.a, "extract ad ID from view - current adInfoKey's MatchedCIId is: " + dVar.h);
                                    String strO = creativeInfo.M() != null ? com.safedk.android.utils.k.o(creativeInfo.M()) : null;
                                    Logger.d(BannerFinder.this.a, "extract ad ID from view - click url is: " + strO);
                                    if (dVar.h != null && creativeInfo.L() != null) {
                                        if (!((!dVar.i || dVar.h.contains(new StringBuilder().append(creativeInfo.L()).append("##").toString()) || (strF != null && dVar.h.contains(new StringBuilder().append("##").append(strF).toString())) || (strO != null && dVar.h.contains(new StringBuilder().append("**").append(strO).toString()))) ? false : BannerFinder.this.a(dVar, eVar2.A, str2)) && dVar.h != null && (dVar.h.contains(creativeInfo.L() + "##") || dVar.h.contains("##" + strF) || dVar.h.contains("**" + strO))) {
                                            Logger.d(BannerFinder.this.a, "extract ad ID from view - redundant CI, exiting with event id - " + dVar.c);
                                            return;
                                        }
                                    }
                                    dVar.g = strA;
                                    String str3 = creativeInfo.L() + "##" + strF + "**" + strO;
                                    if (dVar.h == null || !dVar.h.contains(str3)) {
                                        d dVar3 = dVar;
                                        if (dVar.h != null) {
                                            str3 = dVar.h + "||" + str3;
                                        }
                                        dVar3.h = str3;
                                    }
                                    BannerFinder.this.a(new o(creativeInfo, "exact_ad_object", null));
                                }
                            }
                        } catch (Throwable th) {
                            Logger.e(BannerFinder.this.a, "extract ad ID from view - exception occurred: " + th.getMessage(), th);
                        }
                    }
                });
            }
        } else if (zA4 && eVar != null && eVar.j().isEmpty() && a(str, view) && eVar.E()) {
            com.safedk.android.utils.k.b(this.a, "extract ad ID from view - info :" + eVar + ", ci : " + eVar.j());
            Logger.d(this.a, "extract ad ID from view - attempting to find CI by adInfoKey " + dVar);
            this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.3
                @Override // java.lang.Runnable
                public void run() {
                    CreativeInfo creativeInfoA2 = adNetworkDiscoveryH.a(dVar.b + "_" + dVar.c + "_" + dVar.d);
                    if (creativeInfoA2 != null) {
                        Logger.d(BannerFinder.this.a, "extract ad ID from view -  find CI by key found, adInfoKey : " + dVar + ", creativeInfo : " + creativeInfoA2 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                        creativeInfoA2.a(view);
                        creativeInfoA2.a(BannerFinder.this.c);
                        creativeInfoA2.f(dVar.c);
                        creativeInfoA2.h(dVar.b);
                        if (creativeInfoA2.L() == null) {
                            creativeInfoA2.r(creativeInfoA2.N());
                        }
                        Logger.d(BannerFinder.this.a, "extract ad ID from view - reflect ci placement ID set to " + dVar.b + ", event ID : " + dVar.c);
                        BannerFinder.this.a(new o(creativeInfoA2, "exact_ad_object", null));
                        return;
                    }
                    Logger.d(BannerFinder.this.a, "extract ad ID from view - reflect CI not found");
                }
            });
        }
        return false;
    }

    private void b(CreativeInfo creativeInfo, e eVar) {
        BrandSafetyUtils.AdType adType;
        Logger.d(this.a, "update ad format : started, sdk = " + creativeInfo.Q() + ", initial ad type = " + creativeInfo.I() + " , bannerInfo = " + eVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.an, false)) {
            Logger.d(this.a, "update ad type. bannerInfo.isMrecAd : " + eVar.F());
            if (eVar.F()) {
                Logger.d(this.a, "update ad type. Mrec identified");
                adType = BrandSafetyUtils.AdType.b;
            } else {
                Logger.d(this.a, "update ad type. Banner identified");
                adType = BrandSafetyUtils.AdType.c;
            }
            creativeInfo.p(adType.name());
            Logger.d(this.a, "update ad type. ad type set to " + adType.name());
        }
    }

    private void a(ViewGroup viewGroup, String str, d dVar) {
        String strA = BrandSafetyUtils.a(viewGroup.getClass());
        if (!TextUtils.isEmpty(strA) && !strA.equals(str) && strA.equals("com.google.ads")) {
            Logger.d(this.a, "scar-admob ad identified");
            e eVar = I.get(dVar);
            if (eVar != null) {
                eVar.T = true;
            }
        }
    }

    private String a(View view, String str) {
        String strA = BrandSafetyUtils.a(view.getClass());
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        if (TextUtils.isEmpty(str)) {
            return view.getClass().getName();
        }
        return str;
    }

    public void c(final Activity activity) {
        if (com.safedk.android.utils.k.c()) {
            this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.4
                @Override // java.lang.Runnable
                public void run() {
                    BannerFinder.this.d(activity);
                }
            });
        } else {
            d(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Activity activity) {
        Logger.d(this.a, "start monitoring of redirect/expand, activity: " + activity + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        e eVarA = BrandSafetyUtils.a(activity);
        if (eVarA != null) {
            eVarA.ap = activity.toString();
            l lVarH = eVarA.h();
            if (lVarH != null && lVarH.d != null) {
                lVarH.d.a("redirectActivityName=" + eVarA.ap);
            }
        }
    }

    public void c(String str) {
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                if (eVar.an && eVar.ap != null && eVar.ap.equals(str)) {
                    a(eVar, false, "onActivityDestroyed");
                    return;
                }
            }
        }
    }

    public void a(String str, String str2, String str3, d dVar, Bundle bundle) {
        e eVarA;
        Activity activityA = a(bundle);
        if (this.L.contains(dVar.c)) {
            Logger.d(this.a, "handle REVENUE_EVENT - impression with id " + dVar.c + " has already been reported, ignoring. ");
            return;
        }
        if (g(str, str2)) {
            synchronized (BannerFinder.class) {
                eVarA = I.get(dVar);
                if (eVarA == null) {
                    eVarA = a(activityA, str2, dVar.c, bundle);
                    I.put(dVar, eVarA);
                    Logger.d(this.a, "New activity banner created for " + str2 + ", banner key is " + dVar + ", current activity banners size is " + I.size() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                } else {
                    if (eVarA.A == null) {
                        eVarA.A = bundle;
                    }
                    if (eVarA.B == null || eVarA.C == null) {
                        eVarA.a(a(activityA));
                    }
                }
            }
            if (eVarA != null) {
                if (bundle.getString("revenue_event") != null) {
                    eVarA.P = bundle.getString("revenue_event");
                } else {
                    eVarA.P = "unknown";
                }
                eVarA.M = str3;
                a(eVarA, false, "handleRevenueEvent");
                Logger.d(this.a, "Revenue event set to " + bundle.getString("revenue_event") + " for eventId " + dVar.c);
                eVarA.aa = true;
                return;
            }
            return;
        }
        this.d++;
    }

    public boolean c(String str, String str2, String str3) {
        l lVarH;
        String strD = BrandSafetyUtils.d();
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                if (str2 != null && str2.equals(eVar.K) && (lVarH = eVar.h()) != null && lVarH.d != null && str3 != null && (str3.equals(lVarH.d.d) || str3.equals(strD))) {
                    Logger.d(this.a, "redirect url was loaded to the ad web view: " + str2 + " url: " + str3 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                    lVarH.c().a(true);
                    return true;
                }
            }
            return false;
        }
    }

    public void a(String str, String str2, boolean z) {
    }

    public static String a(MaxNativeAdView maxNativeAdView) {
        String strA = BrandSafetyUtils.a(maxNativeAdView);
        synchronized (BannerFinder.class) {
            for (e eVar : I.values()) {
                if (eVar.m != null && eVar.m.contains(strA)) {
                    return eVar.v;
                }
            }
            return null;
        }
    }
}
