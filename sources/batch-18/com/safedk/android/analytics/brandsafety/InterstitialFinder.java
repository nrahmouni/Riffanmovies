package com.safedk.android.analytics.brandsafety;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.ScreenshotHelper;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.events.MaxEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.media3.common.TrackSelectionParameters;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class InterstitialFinder extends com.safedk.android.analytics.brandsafety.b {
    private static final String J = "InterstitialFinder";
    private static final long K = 500;
    private static final long L = 1000;
    private static final int M = 2;
    private static final int N = 3;
    public final InterstitialInfoCollection F;
    FullScreenActivitiesCollection G;
    boolean H;
    protected String I;
    private long O;
    private final Map<String, List<o>> P;
    private String Q;
    private final Set<String> R;

    public boolean i(String str) {
        List listA = this.F.a(str);
        com.safedk.android.utils.k.b(J, "activeImpressionExists current impressions are " + this.F.toString());
        return listA != null && listA.size() > 0;
    }

    public InterstitialFinder() {
        super(BrandSafetyUtils.AdType.a, Arrays.asList("INTER", "REWARDED", "APPOPEN"), J, 120);
        this.F = new InterstitialInfoCollection();
        this.O = 0L;
        this.P = new HashMap();
        this.G = new FullScreenActivitiesCollection();
        this.H = false;
        this.I = "";
        this.R = new HashSet(Arrays.asList(CreativeInfo.j, CreativeInfo.i));
    }

    protected c a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        return new n(str, str2, str3, screenShotOrientation, str4, str5);
    }

    public void a(final String str, final Object obj) {
        if (com.safedk.android.utils.k.c()) {
            this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.1
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.b(str, obj);
                }
            });
        } else {
            b(str, obj);
        }
    }

    public void j(String str) {
        for (n nVar : this.F.a(str)) {
            CreativeInfo creativeInfoI = nVar.i();
            if (creativeInfoI != null && creativeInfoI.w()) {
                Logger.d(J, "set on endcard displayed - setting ci endcard detected. ci= " + creativeInfoI);
                creativeInfoI.bb = true;
            } else if (creativeInfoI != null && creativeInfoI.v()) {
                Logger.d(J, "set on endcard displayed - ci is video ad, setting video complete. ci= " + creativeInfoI);
                c(nVar, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, Object obj) {
        Logger.d(J, "on video completed - sdk = " + str + ", source = " + obj);
        n nVarA = null;
        if (obj != null) {
            nVarA = this.F.a(BrandSafetyUtils.a(obj), false);
            Logger.d(J, "on video completed - sdk = " + str + ", found interstitialInfo : " + nVarA);
        }
        if (nVarA != null) {
            c(nVarA, str);
            return;
        }
        synchronized (this) {
            Iterator it = this.F.values().iterator();
            while (it.hasNext()) {
                c((n) it.next(), str);
            }
        }
    }

    private void c(n nVar, String str) {
        if (nVar != null) {
            Logger.d(J, "on video completed - started, sdkPackageName = " + str + ", eventId = " + nVar.L);
            if (nVar.v.equals(str) && !nVar.H) {
                a((c) nVar, true);
                nVar.H = true;
                nVar.a("vie", new ImpressionLog.a[0]);
                Logger.d(J, "on video completed - set to true, sdkPackageName = " + str + ", eventId = " + nVar.L);
            }
        }
    }

    public void a(String str, String str2, boolean z) {
        n nVarA;
        if (str2 != null && (nVarA = this.F.a(str2, false)) != null) {
            Logger.d(J, "on video completed triggered - for view address  : " + str2 + ", sdkPackageName : " + str + ", video completed: " + z);
            a(nVarA, z);
            return;
        }
        for (n nVar : this.F.a(str)) {
            Logger.d(J, "on video completed triggered - sdkPackageName : " + str + ", view address: " + str2 + ", video completed: " + z);
            a(nVar, z);
        }
    }

    private void a(n nVar, boolean z) {
        Logger.d(J, "set on video completed started, eventId  : " + nVar.L);
        if (!nVar.H && z) {
            a((c) nVar, z);
            CreativeInfo creativeInfoI = nVar.i();
            if (creativeInfoI != null && !creativeInfoI.v()) {
                creativeInfoI.d(true);
            }
            nVar.H = true;
            nVar.a("vie", new ImpressionLog.a[0]);
            return;
        }
        if (!z) {
            nVar.H = false;
            nVar.aa = false;
            nVar.a("vib", new ImpressionLog.a[]{new ImpressionLog.a("org", "webview")});
        }
    }

    public void b(String str, String str2, boolean z) {
        if (str2 != null && this.F.a(str2, false) != null) {
            b(this.F.a(str2, false), z);
        }
        List listA = this.F.a(str);
        if (listA != null) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                b((n) it.next(), z);
            }
        }
    }

    private void b(n nVar, boolean z) {
        Logger.d(J, "stop taking screenshots for impression. starting. address = " + nVar.K);
        if (nVar == null) {
            Logger.d(J, "stop taking screenshots for impression. info is null.");
            return;
        }
        if (z || this.H) {
            nVar.ae = true;
            a(nVar.h());
            Logger.d(J, "stop taking screenshots for impression. attempting to clear image hash and files");
            j jVarL = nVar.l();
            if (jVarL != null && jVarL.b != null) {
                a(nVar, jVarL);
            } else {
                Logger.d(J, "stop taking screenshots for impression. no active ci or no image taken.");
            }
            e(nVar, "stopTakingScreenshotsForImpression");
            return;
        }
        Logger.d(J, "stop taking screenshots for impression. Request to stop taking screenshots received when no max ad is active. ignoring");
    }

    private void a(n nVar, j jVar) {
        Logger.d(J, "remove file and report event, file: " + jVar.b);
        BrandSafetyUtils.d(jVar.b);
        jVar.a = null;
        jVar.b = null;
        BrandSafetyUtils.d(nVar.b());
        nVar.s = null;
        e(nVar, "removeFileAndReportEvent");
    }

    private void a(n nVar, String str, ViewGroup viewGroup, List<WeakReference<WebView>> list, List<String> list2, List<String> list3, int i) {
        int i2 = i + 1;
        int i3 = 0;
        while (true) {
            int i6 = i3;
            if (i6 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i6);
                list2.add(BrandSafetyUtils.a(childAt));
                list3.add("h" + i2 + "c" + (i6 + 1) + ":" + childAt);
                if (childAt instanceof WebView) {
                    list.add(new WeakReference<>((WebView) childAt));
                    Logger.d(J, "find WebViews in view group - found view: " + childAt + " , parent: " + childAt.getParent().toString());
                } else if (childAt instanceof ViewGroup) {
                    a(nVar, str, (ViewGroup) childAt, list, list2, list3, i2);
                }
                AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(str);
                if (adNetworkDiscoveryH != null) {
                    if (a(str, childAt) && nVar.m != null && nVar.i() == null) {
                        Logger.d(J, "find WebViews in view group - found ad view: " + childAt + " , parent: " + childAt.getParent().toString());
                        String strC = adNetworkDiscoveryH.c(childAt);
                        if (strC != null) {
                            Logger.d(J, "find WebViews in view group - found adId: " + strC);
                            CreativeInfo creativeInfoA = adNetworkDiscoveryH.a(strC);
                            if (creativeInfoA != null) {
                                Logger.d(J, "find WebViews in view group - found CI for adId " + strC + " : " + creativeInfoA);
                                creativeInfoA.a((Object) childAt);
                                if (nVar.A != null) {
                                    String strName = BrandSafetyUtils.a(nVar.A).name();
                                    Logger.d(J, "find WebViews in view group - setting ad format type to " + strName);
                                    creativeInfoA.p(strName);
                                    nVar.e("ad_type_upd(fndWVUndrVGroup):" + strName);
                                }
                                a(new o(creativeInfoA, CreativeInfo.n, BrandSafetyUtils.a(childAt)));
                            }
                        }
                    }
                    if (!nVar.V && adNetworkDiscoveryH.a(childAt)) {
                        Logger.d(J, "find WebViews in view group - native player identified");
                        nVar.a("vib", new ImpressionLog.a[]{new ImpressionLog.a("org", CreativeInfo.aF)});
                    }
                    nVar.V = nVar.V || adNetworkDiscoveryH.a(childAt);
                }
                i3 = i6 + 1;
            } else {
                return;
            }
        }
    }

    public void onMessageReceived(AppLovinCommunicatorMessage message) {
        String string;
        n nVarD;
        if (SafeDK.getInstance() != null && SafeDK.getInstance().o()) {
            Bundle messageData = message.getMessageData();
            if (messageData.containsKey("revenue_event") && messageData.containsKey("ad_format") && this.b.contains(messageData.getString("ad_format"))) {
                Logger.d(J, "Revenue event detected : " + messageData);
                string = "revenue_event";
            } else {
                string = messageData.getString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
            }
            String string2 = messageData.getString("ad_format");
            String string3 = messageData.getString("third_party_ad_placement_id");
            String string4 = messageData.getString("network_name");
            String string5 = messageData.getString("dsp_name");
            String strB = CreativeInfoManager.b(string4);
            long jB = com.safedk.android.utils.k.b(System.currentTimeMillis());
            String string6 = null;
            if (messageData.containsKey(CreativeInfo.d)) {
                string6 = messageData.getString(CreativeInfo.d);
            }
            MaxEvent maxEvent = new MaxEvent(string, jB, string2, string4, string6, string5);
            p.a().a(maxEvent);
            boolean zContains = this.b.contains(string2);
            String strA = CreativeInfoManager.a(strB, AdNetworkConfiguration.L, null);
            if (zContains && string4 != null && string4.equals(strA)) {
                Logger.d(J, "full screen type but ad network not supported (" + strA + ")");
                return;
            }
            String string7 = messageData.getString("id", null);
            if (string7 == null) {
                Logger.d(J, "No eventId in data bundle.");
            }
            if (zContains) {
                Logger.d(J, "Max message received, package: " + strB + ", ts (seconds): " + jB + ", message received: " + message.getMessageData() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                if ("WILL_DISPLAY".equals(string)) {
                    com.safedk.android.utils.k.b(J, "adInfoCollectionForUpload count: " + this.B.size());
                    e();
                    this.d++;
                    if (strB != null) {
                        p.a().b(maxEvent);
                        this.H = true;
                        a(string7, "mwd", new ImpressionLog.a[0]);
                        BrandSafetyUtils.m(strB);
                        a(strB, new AtomicReference<>(messageData));
                        CreativeInfoManager.a(strB, string3, string6, null, string2);
                        a aVar = new a(string3, string7);
                        Logger.d(J, "WILL_DISPLAY event for package: " + strB + " placement: " + string3 + " ad type: " + string2 + ", event id: " + string7);
                        a(strB, aVar, string7);
                        return;
                    }
                    return;
                }
                if ("revenue_event".equals(string)) {
                    Logger.d(J, "REVENUE_EVENT event for package: " + strB + " placement: " + string3 + " ad type: " + string2 + ", event id: " + string7);
                    a(string7, "mrv", new ImpressionLog.a[]{new ImpressionLog.a("typ", messageData.getString("revenue_event"))});
                    a(string7, messageData);
                    return;
                }
                if ("DID_CLICKED".equals(string)) {
                    n nVarD2 = this.F.d(string7);
                    if (nVarD2 != null) {
                        StringBuilder sbAppend = new StringBuilder().append("DID_CLICKED event for package: ");
                        if (strB != null) {
                            string4 = strB;
                        }
                        Logger.d(J, sbAppend.append(string4).toString());
                        a(string7, "mck", new ImpressionLog.a[0]);
                        b(nVarD2);
                        if (!TextUtils.isEmpty(nVarD2.e())) {
                            e(nVarD2, "onMessageReceived");
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ("WILL_LOAD".equals(string)) {
                    if (strB != null) {
                        Logger.d(J, "WILL_LOAD event for package: " + strB + " placement: " + string3);
                        a(string7, "mwl", new ImpressionLog.a[]{new ImpressionLog.a("ntw", string4)});
                        com.safedk.android.analytics.brandsafety.creatives.e.b(strB, string3);
                        CreativeInfoManager.a(strB, string3, string6, null, string2);
                        return;
                    }
                    return;
                }
                if ("DID_HIDE".equals(string)) {
                    if (strB != null) {
                        BrandSafetyUtils.n(strB);
                        Logger.d(J, "DID_HIDE event for package: " + strB + " placement: " + string3 + ", event id: " + string7);
                        n nVarD3 = this.F.d(string7);
                        if (nVarD3 != null) {
                            a(string7, "mdh", new ImpressionLog.a[0]);
                            a(nVarD3, (String) null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ("DID_LOAD".equals(string)) {
                    if (strB != null) {
                        Logger.d(J, "DID_LOAD event for package: " + strB + " placement: " + string3);
                        a(string7, "mdl", new ImpressionLog.a[]{new ImpressionLog.a("ntw", string4)});
                        return;
                    }
                    return;
                }
                if ("DID_DISPLAY".equals(string)) {
                    if (strB != null) {
                        Logger.d(J, "DID_DISPLAY event for package: " + strB + " placement: " + string3);
                        a(string7, "mdd", new ImpressionLog.a[0]);
                        if (string6 != null && (nVarD = this.F.d(string7)) != null) {
                            if (nVarD.A != null && nVarD.A.containsKey("id") && nVarD.A.getString("id") != null && nVarD.A.getString("id").equals(string7)) {
                                Logger.d(J, "setting Max creative id to: " + string6 + " for event id: " + string7);
                                nVarD.M = string6;
                                return;
                            } else {
                                Logger.d(J, "cannot update Max creative id. event id check failed.");
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                if ("DID_FAIL_DISPLAY".equals(string)) {
                    Logger.d(J, "DID_FAIL_DISPLAY event for package: " + strB + " placement: " + string3);
                    a(string7, "mfd", new ImpressionLog.a[0]);
                    n nVarD4 = this.F.d(string7);
                    if (nVarD4 != null) {
                        nVarD4.N = true;
                    }
                }
            }
        }
    }

    private synchronized void e() {
        ArrayList<String> arrayList = new ArrayList();
        for (n nVar : this.F.values()) {
            if (nVar.N && nVar.B == null) {
                arrayList.add(nVar.L);
                e(nVar, "reportPreviousFailedImpressions");
                b((c) nVar);
            }
        }
        for (String str : arrayList) {
            Logger.d(J, "report previous failed impression, event ID: " + str);
            a(str);
            p(str);
        }
    }

    private void a(String str, a aVar, String str2) {
        Logger.d(J, "match CI started, sdk = " + str + ", interstitial key = " + aVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (aVar.b != null) {
            Logger.d(J, "match CI - interstitial key: " + aVar);
            AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(str);
            if (adNetworkDiscoveryH != null && adNetworkDiscoveryH.d() != null && adNetworkDiscoveryH.d().a(AdNetworkConfiguration.t, false)) {
                Logger.d(J, "match CI - discovery configuration: " + adNetworkDiscoveryH.d());
                String str3 = aVar.a + "_" + aVar.b + "_" + str;
                CreativeInfo creativeInfoA = adNetworkDiscoveryH.a(str3);
                if (creativeInfoA != null) {
                    Logger.d(J, "match CI - discovery class returned a ci: " + creativeInfoA);
                    if (creativeInfoA.m() == null) {
                        creativeInfoA.f(aVar.b);
                    }
                    creativeInfoA.p(BrandSafetyEvent.AdFormatType.a.name());
                    creativeInfoA.u("ad_type_upd(matchCI):" + BrandSafetyEvent.AdFormatType.a.name());
                    a(new o(creativeInfoA, CreativeInfo.n, str3));
                    return;
                }
                Logger.d(J, "match CI - ci not found");
                return;
            }
            Logger.d(J, "match CI - sdk not configured to allow max events based matching");
        }
    }

    public void a(String str, AtomicReference<Bundle> atomicReference) {
        if (atomicReference != null && atomicReference.get() != null) {
            Logger.d(J, "start ad monitoring - slot = " + this.d + ", max package name = " + str + ", AppLovin data bundle is " + atomicReference.get() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            if (CreativeInfoManager.h(str) != null) {
                n nVar = new n(str, this.d, atomicReference.get());
                nVar.L = atomicReference.get().getString("id");
                synchronized (this) {
                    this.F.put(nVar.L, nVar);
                }
                Logger.d(J, "start ad monitoring - new interstitial info created : " + nVar);
                f(null);
                return;
            }
            Logger.d(J, "start ad monitoring - slot = " + this.d + ", max package name = " + str + ", ad network is not supported");
        }
    }

    public void c(final Activity activity) {
        this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.3
            @Override // java.lang.Runnable
            public void run() {
                Logger.d(InterstitialFinder.J, "start ad monitoring - activity : " + activity + ", current interstitial infos :" + InterstitialFinder.this.F.toString());
                if (activity != null) {
                    if (!InterstitialFinder.this.F.c(activity.toString())) {
                        synchronized (InterstitialFinder.this.G) {
                            InterstitialFinder.this.G.a(activity.toString(), new WeakReference(activity));
                        }
                        if (!InterstitialFinder.this.H) {
                            InterstitialFinder.this.H = true;
                        }
                        Logger.d(InterstitialFinder.J, "start ad monitoring - activity added : " + activity.toString());
                    } else {
                        Logger.d(InterstitialFinder.J, "start ad monitoring - activity null or already registered.");
                    }
                    if (InterstitialFinder.this.m(activity.toString())) {
                        Logger.d(InterstitialFinder.J, "start ad monitoring - sdk: " + InterstitialFinder.this.F.b() + ", activity " + activity + " started but this is not the start of impression. not starting ad monitoring");
                    } else {
                        Logger.d(InterstitialFinder.J, "start ad monitoring calling 'start', activity is " + activity);
                        InterstitialFinder.this.f(activity);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m(String str) {
        n nVarB = this.F.b(str);
        if (str == null || nVarB == null || nVarB.c() == null) {
            return false;
        }
        Logger.d(J, "instances of same activity - current activity class name = " + nVarB.p() + ",  current activity address = " + nVarB.o());
        AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(nVarB.c());
        if (adNetworkDiscoveryH == null || adNetworkDiscoveryH.d() == null || !adNetworkDiscoveryH.d().a(AdNetworkConfiguration.I, false)) {
            return false;
        }
        Logger.d(J, "instances of same activity - discovery configuration = " + adNetworkDiscoveryH.d());
        String str2 = nVarB.p() + "@" + nVarB.o();
        Logger.d(J, "instances of same activity - current activity = " + str2);
        if (str.equals(str2)) {
            return false;
        }
        Logger.d(J, "instances of same activity - activityClass " + str2 + " is a different instance of the same activity");
        return true;
    }

    private void b(n nVar) {
        Logger.d(J, "handle DID_CLICKED started , isOnUiThread = " + com.safedk.android.utils.k.c());
        if (nVar == null) {
            Logger.d(J, "current activity interstitial is null");
            return;
        }
        nVar.a(true);
        if (nVar.e() != null) {
            Logger.d(J, "current activity interstitial already have click url");
            return;
        }
        if (nVar.ai == null) {
            Logger.d(J, "current activity interstitial doesn't have click url candidate");
            return;
        }
        if (nVar.ai.a == 0) {
            Logger.d(J, "current click url candidate has zero timestamp");
            return;
        }
        Logger.d(J, "handle DID_CLICKED checking click url candidate");
        if (System.currentTimeMillis() - nVar.ai.a < 20000) {
            Logger.d(J, "handle DID_CLICKED setting click url");
            nVar.c(nVar.ai.b);
        } else {
            Logger.d(J, "click url candidate's timestamp is not within the time range");
        }
    }

    public String getCommunicatorId() {
        return "SafeDK";
    }

    public n d(Activity activity) {
        if (activity != null) {
            return this.F.b(activity.toString());
        }
        Logger.d(J, "get activity interstitial by activity, activity is null");
        return null;
    }

    public n k(String str) {
        if (str == null) {
            Logger.d(J, "get activity interstitial by package, package is null");
            return null;
        }
        List listA = this.F.a(str);
        if (listA.size() == 1) {
            Logger.d(J, "get activity interstitial by package, ci found : " + listA.get(0));
            return (n) listA.get(0);
        }
        Logger.d(J, "there are " + listA.size() + " interstitial infos, exisitng");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Activity activity) {
        String strB;
        String strA;
        String strA2;
        n nVarB;
        Set set;
        n nVar;
        n nVar2;
        WeakReference weakReferenceB;
        if (activity != null) {
            strA2 = BrandSafetyUtils.a(activity.toString(), true);
            strA = BrandSafetyUtils.a(activity.toString(), false);
            strB = BrandSafetyUtils.b(activity.getClass());
        } else {
            strB = null;
            strA = null;
            strA2 = null;
        }
        Logger.d(J, "interstitial finder start - activity name = " + activity + ", sdk = " + strB + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (activity != null) {
            nVarB = this.F.b(BrandSafetyUtils.a(activity));
            Logger.d(J, "interstitial finder start - attempt to find by activity address, currentActivityInterstitial = " + nVarB);
        } else {
            nVarB = this.F.a(true) == 1 ? (n) this.F.get(this.F.keySet().toArray()[0]) : null;
        }
        if (nVarB != null && strA2 != null && strA2.equals(nVarB.B)) {
            boolean zA = CreativeInfoManager.a(strB, AdNetworkConfiguration.R, false);
            j jVarL = nVarB.l();
            if (!zA && jVarL != null && !TextUtils.isEmpty(jVarL.a) && a(jVarL.d, jVarL.c)) {
                Logger.d(J, "interstitial finder start - Not starting timer on activity " + nVarB.ac + " -- impression already logged");
                return;
            } else {
                Logger.d(J, "interstitial finder start - Starting counter from previous value " + nVarB.s());
                nVarB.I();
                nVar = nVarB;
            }
        } else {
            Logger.d(J, "interstitial finder start - current activity interstitial = " + nVarB);
            if (nVarB == null) {
                set = null;
            } else if (strA != null && nVarB.C.equals(strA)) {
                Logger.d(J, "interstitial finder start - current activity interstitial class name = " + nVarB.C + ", activity class name = " + strA);
                set = null;
            } else {
                Set set2 = nVarB.W;
                if (set2.contains(strA2)) {
                    Logger.d(J, "interstitial finder start - Ignoring restart of suspected mediation " + nVarB.ac);
                    return;
                } else {
                    if (nVarB.B != null) {
                        set2.add(nVarB.B);
                    }
                    set = set2;
                }
            }
            List<o> arrayList = new ArrayList<>();
            Logger.d(J, "interstitial finder start - start current activity interstitial is " + nVarB);
            if (nVarB != null && !nVarB.E && !nVarB.j().isEmpty()) {
                Logger.d(J, "interstitial finder start - current activity interstitial != null : " + nVarB);
                List<CreativeInfo> listJ = nVarB.j();
                if (!listJ.isEmpty()) {
                    for (CreativeInfo creativeInfo : listJ) {
                        if (creativeInfo != null) {
                            Logger.d(J, "interstitial finder start - setting current activity interstitials CI: " + creativeInfo);
                            arrayList.add(new o(creativeInfo, creativeInfo.V(), creativeInfo.U()));
                        } else {
                            Logger.d(J, "interstitial finder start - current CI matching method not equal, current CI: " + creativeInfo);
                        }
                    }
                } else {
                    Logger.d(J, "interstitial finder start - current CI is null");
                }
                Logger.d(J, "interstitial finder start - current activity interstitial impression reported? " + nVarB.E);
                b(nVarB, true);
            }
            Logger.d(J, "interstitial finder start - activity : " + activity + ", activities : " + this.G.a());
            if (this.F.a(true) > 0 && this.G.size() > 0) {
                for (n nVar3 : this.F.c()) {
                    if (activity == null && (weakReferenceB = this.G.b(nVar3.v)) != null && weakReferenceB.get() != null) {
                        Activity activity2 = (Activity) weakReferenceB.get();
                        Logger.d(J, "interstitial finder start - activity set to " + activity2);
                        activity = activity2;
                    }
                    if (activity != null) {
                        String strB2 = BrandSafetyUtils.b(activity.getClass());
                        Logger.d(J, "interstitial finder start - activity : " + activity + ", activitySdk : " + strB2 + ", InterstitialInfo sdk : " + nVar3.v);
                        nVar3.ad = SystemClock.elapsedRealtime();
                        if (nVar3.v != null && strB2 != null && strB2.equals(nVar3.v)) {
                            a(activity, nVar3);
                            nVar2 = nVar3;
                        } else if ("com.google.ads".equals(strB2) && A.contains(nVar3.v)) {
                            Logger.d(J, "interstitial finder start - maybe scar-admob");
                            nVar2 = nVarB;
                        } else {
                            Logger.d(J, "interstitial finder start - activity SDK is not compatible with interstitial SDK");
                        }
                    } else {
                        nVar2 = nVarB;
                    }
                    a(nVar3, activity);
                    nVarB = nVar2;
                }
            }
            synchronized (this) {
                Logger.d(J, "interstitial finder start - scanning " + this.F.a(false) + " inter infos");
                for (n nVar4 : this.F.values()) {
                    if (nVar4.U) {
                        Logger.d(J, "interstitial finder start - skipping on iterating ad that finished, interstitial info: " + nVar4);
                    } else {
                        Logger.d(J, "interstitial finder start - setting the current activity interstitial to: " + nVar4);
                        if (nVar4.v != null) {
                            Logger.d(J, "interstitial finder start - current Max package name: " + nVar4.v);
                            boolean zA2 = CreativeInfoManager.a(nVar4.v, AdNetworkConfiguration.z, false);
                            if (activity != null && !BrandSafetyUtils.d(activity.getClass()) && !zA2) {
                                Logger.d(J, "interstitial finder start - current foreground activity is not a supported ad activity");
                                return;
                            }
                            if (!zA2 && activity != null) {
                                Logger.d(J, "interstitial finder start - checking pending ci for no activity sdk " + nVar4.v);
                                arrayList = a(nVar4.v, nVar4);
                                for (o oVar : arrayList) {
                                    Logger.d(J, "interstitial finder start - found pending ci(s) for no activity sdk, mi : " + oVar);
                                    b(oVar, nVar4);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(this.I)) {
                            nVar4.e(this.I);
                            Logger.d(J, "interstitial finder start - ci_debug_info set to " + this.I);
                        } else {
                            nVar4.L();
                            Logger.d(J, "interstitial finder start - no CI so adding the noCIDebug to CIDebugInfo");
                        }
                        if (nVar4.am != null) {
                            e(nVar4);
                            if (arrayList.isEmpty()) {
                                arrayList = a(strB, nVar4);
                            }
                            nVar4.Z = 0L;
                        }
                        if (CreativeInfoManager.a(nVar4.c(), AdNetworkConfiguration.z, false)) {
                            nVar4.ad = SystemClock.elapsedRealtime();
                            Logger.d(J, "interstitial finder inter runs on app activity, checking for pending CIs. sdk = " + nVar4.c());
                            arrayList = a(nVar4.c(), nVar4);
                            Logger.d(J, "interstitial finder inter runs on app activity, checking for pending CIs. found " + arrayList.size() + " items");
                        }
                        for (o oVar2 : arrayList) {
                            if (oVar2 != null && oVar2.a != null) {
                                b(oVar2, nVar4);
                            }
                        }
                        if (set != null) {
                            nVar4.W = set;
                        }
                        nVarB = nVar4;
                    }
                }
                nVar = nVarB;
            }
        }
        Logger.d(J, "interstitial finder start - before timer, time interstitial info event id is: " + (nVar != null ? nVar.L : null));
        if (c(nVar)) {
            Logger.d(J, "interstitial finder start - starting timer for InterstitialInfo with eventId " + nVar.w());
            nVar.ak = this.D.scheduleAtFixedRate(new b(nVar.L), 500L, 1000L, TimeUnit.MILLISECONDS);
        }
    }

    private boolean c(n nVar) {
        ScheduledFuture scheduledFuture = nVar != null ? nVar.ak : null;
        Logger.d(J, "shouldStartTimer started, taskFuture = " + scheduledFuture + ", isisCancelled = " + (scheduledFuture != null ? Boolean.valueOf(scheduledFuture.isCancelled()) : null));
        if (nVar != null) {
            Logger.d(J, "shouldStartTimer - inter activity is: " + nVar.am);
            Logger.d(J, "shouldStartTimer - inter activity CI is: " + nVar.i());
        }
        boolean z = nVar != null && (scheduledFuture == null || scheduledFuture.isCancelled()) && !(nVar.am == null && (nVar.i() == null || nVar.i().f() == null));
        Logger.d(J, "shouldStartTimer returned: " + z);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, n nVar) {
        if (activity != null) {
            String[] strArr = {BrandSafetyUtils.a(activity.toString(), false), BrandSafetyUtils.a(activity.toString(), true)};
            String string = activity.toString();
            nVar.ac = string;
            nVar.am = activity;
            nVar.a(strArr);
            synchronized (this.G) {
                this.G.a(activity.toString());
            }
            Logger.d(J, "interstitial info activity details set : " + activity.getClass() + ", sdk = " + nVar.v + ", activity name = " + string + ", activities = " + this.G.a() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            return;
        }
        Logger.d(J, "cannot set interstitial info activity details, activity is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<o> a(String str, n nVar) {
        ArrayList arrayList = new ArrayList();
        List<o> list = this.P.get(str);
        com.safedk.android.utils.k.b(J, "pending ci check, number of pending CIs: " + (list != null ? list.size() : 0) + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        Logger.d(J, "pending ci check, pending object addresses are: " + a(list));
        if (list != null) {
            synchronized (this) {
                Iterator<o> it = list.iterator();
                while (it.hasNext()) {
                    o next = it.next();
                    Logger.d(J, "pending ci check, matching method: " + next.b + ", ci: " + next.a.X());
                    if (a(next.a, nVar) && next.a != null) {
                        nVar.e("pcim|ts=" + System.currentTimeMillis() + "|ls=" + list.size() + "|i=" + next.c + ";" + next.b + "|o=" + next.a.ae() + ";" + next.a.af());
                        it.remove();
                        Logger.d(J, "pending ci check, creative info is the pending creative info: " + next);
                        arrayList.add(next);
                    }
                }
            }
            AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(str);
            if (adNetworkDiscoveryH != null && adNetworkDiscoveryH.b() == AdNetworkDiscovery.WebViewResourceMatchingMethod.b) {
                list.clear();
            }
        }
        return arrayList;
    }

    private boolean a(CreativeInfo creativeInfo, n nVar) {
        if (creativeInfo == null || nVar == null) {
            return false;
        }
        Logger.d(J, "verify matching - current activity interstitial: " + nVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (nVar.L != null && creativeInfo.m() != null && !nVar.L.equals(creativeInfo.m())) {
            Logger.d(J, "verify matching - incompatible event ID, ci: " + creativeInfo.m() + ", info: " + nVar.L);
            if (!CreativeInfoManager.a(nVar.v, AdNetworkConfiguration.av, false)) {
                return false;
            }
            creativeInfo.u("CiMatchingWithIncompatibleEventId=" + creativeInfo.m());
        }
        AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(creativeInfo.R() == null ? creativeInfo.Q() : creativeInfo.R());
        if (adNetworkDiscoveryH != null) {
            if (adNetworkDiscoveryH.b() == AdNetworkDiscovery.WebViewResourceMatchingMethod.b) {
                if (nVar.r() != null) {
                    String string = nVar.r().getString("third_party_ad_placement_id");
                    String string2 = nVar.r().getString("ad_format");
                    if (creativeInfo.F() == null || (string != null && string.equals(creativeInfo.F()))) {
                        Logger.d(J, "verify matching DIRECT_CREATIVE_INFO, CI placement: " + creativeInfo.F() + ", CI format: " + creativeInfo.I());
                        return true;
                    }
                    Logger.d(J, "verify matching DIRECT_CREATIVE_INFO, verification failed for CI placement: " + creativeInfo.F() + ", CI format: " + creativeInfo.I());
                    nVar.e("verifyMatchingFailed|placement=(" + string + "," + creativeInfo.F() + ")|format=(" + string2 + "," + creativeInfo.F() + ")");
                    return false;
                }
            } else {
                return a(creativeInfo.ae(), creativeInfo.af(), nVar);
            }
        }
        Logger.d(J, "verify matching, no InterstitialInfo or no discovery for " + creativeInfo.Q());
        return false;
    }

    private boolean a(String str, String str2, n nVar) {
        if (nVar == null) {
            return false;
        }
        Logger.d(J, "verify matching object started, event ID: " + nVar.L + ", object address: " + str2 + ", webview address: " + nVar.K + ", object type: " + str + ", currentActivityInterstitial = " + nVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        boolean zA = CreativeInfoManager.a(nVar.v, AdNetworkConfiguration.z, false);
        if (str2 == null || MediaPlayer.class.getCanonicalName().equals(str) || zA) {
            Logger.d(J, "verify matching object skipped, event ID: " + nVar.L + ", object address: " + str2 + ", object type: " + str + ", sdkInterstitialsRunOnAppActivity: " + zA);
            return true;
        }
        if (nVar.x() != null && nVar.x().contains(str2)) {
            Logger.d(J, "verify matching object done, event ID: " + nVar.L + ", object address: " + str2 + ", views hierarchy: " + nVar.x());
            return true;
        }
        Logger.d(J, "verify matching object failed, event ID: " + nVar.L + ", object address: " + str2 + ", views hierarchy: " + nVar.x());
        return false;
    }

    public void a(final String str) {
        if (com.safedk.android.utils.k.c()) {
            this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.4
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.n(str);
                }
            });
        } else {
            n(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
        Logger.d(J, "stop timers - canceling timer for interstitials, eventId = " + str + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        n nVarD = this.F.d(str);
        if (nVarD != null) {
            if (nVarD.s() == 0) {
                nVarD.ab = null;
            }
            if (this.F.size() < 1 || this.F.a()) {
                this.O = 0L;
            }
            if (nVarD.ak != null) {
                Logger.d(J, "stop timers - calling timer cancel.");
                if (!nVarD.ak.cancel(true)) {
                    Logger.d(J, "stop timers - failed to call timer cancel.");
                }
            }
        }
    }

    public List<CreativeInfo> a(String str, String str2) {
        for (n nVar : this.F.values()) {
            Logger.d(J, "get CI by webView address, hierarchy:" + nVar.m + ", webViewAddress: " + str2);
            if (nVar != null) {
                boolean z = nVar.K != null && nVar.K.equals(str2);
                boolean z2 = nVar.m != null && nVar.m.contains(str2);
                if (z || z2) {
                    return nVar.k();
                }
            }
        }
        return null;
    }

    public List<CreativeInfo> c(String str, String str2) {
        List<CreativeInfo> listJ;
        synchronized (this) {
            for (n nVar : this.F.values()) {
                if (nVar != null && (listJ = nVar.j()) != null && !listJ.isEmpty() && listJ.get(0) != null && listJ.get(0).L() != null && listJ.get(0).L().equals(str2)) {
                    return listJ;
                }
            }
            List<o> list = this.P.get(str);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (o oVar : list) {
                    if (oVar.a != null && oVar.a.L() != null && oVar.a.L().equals(str2)) {
                        arrayList.add(oVar.a);
                    }
                }
                return arrayList;
            }
            return new ArrayList();
        }
    }

    public c b(String str) {
        for (n nVar : this.F.values()) {
            if (nVar != null && nVar.m != null && nVar.m.contains(str)) {
                return nVar;
            }
        }
        return null;
    }

    public void e(final Activity activity) {
        if (com.safedk.android.utils.k.c()) {
            this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.5
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.g(activity);
                }
            });
        } else {
            g(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Activity activity) {
        try {
            Logger.d(J, "interstitial finder stop, activity = " + activity.toString() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            n nVarB = this.F.b(activity.toString());
            if (nVarB != null) {
                if (nVarB.ac == null || activity.toString().equals(nVarB.ac)) {
                    Logger.d(J, "Stopping interstitial finder for activity " + nVarB.ac);
                    a(nVarB.L);
                    Logger.d(J, "interstitial finder, viewing time (ms) = " + nVarB.Z);
                }
            }
        } catch (Throwable th) {
            Logger.e(J, th.getMessage(), th);
            new CrashReporter().caughtException(th);
        }
    }

    public void c(final String str) {
        if (com.safedk.android.utils.k.c()) {
            this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.6
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.o(str);
                }
            });
        } else {
            o(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str) {
        if (str != null) {
            synchronized (this.G) {
                Logger.d(J, "Activity destroyed activity class: " + str + ", activities: " + this.G.toString() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                this.G.a(str);
            }
            String sdkPackageByClass = SdksMapping.getSdkPackageByClass(str);
            n nVarB = this.F.b(str);
            if (nVarB != null) {
                if (sdkPackageByClass != null && nVarB.v != null && !sdkPackageByClass.equals(nVarB.v)) {
                    Logger.d(J, "Activity destroyed, activity SDK does not fit the WILL_DISPLAY msg: " + sdkPackageByClass);
                    return;
                }
                if (nVarB.ac != null && !nVarB.ac.equals(str)) {
                    Logger.d(J, "Activity destroyed, activity address (" + str + " ) does not match the address of the ad's activity (" + nVarB.ac + ")");
                    return;
                }
                Logger.d(J, "Activity destroyed, calling onAdHidden");
                nVarB.a("adr", new ImpressionLog.a[0]);
                a(nVarB, str);
            }
        }
    }

    public void a(String str, Bundle bundle) {
        n nVar;
        if (this.F.containsKey(str) && (nVar = (n) this.F.get(str)) != null) {
            if (bundle.getString("revenue_event") != null) {
                nVar.P = bundle.getString("revenue_event");
            } else {
                nVar.P = "unknown";
            }
            e(nVar, "handleRevenueEvent");
            Logger.d(J, "Revenue event set to " + bundle.getString("revenue_event") + " for eventId: " + str);
            return;
        }
        Logger.d(J, "Revenue event - no interstitial info found for event " + str + ", isOnUiThread = " + com.safedk.android.utils.k.c());
    }

    public void a(final n nVar, final String str) {
        Logger.d(J, "Ad hidden started, activityClass=" + (str == null ? "null" : str) + ", interstitial infos=" + this.F.toString() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (nVar != null) {
            if (m(str)) {
                Logger.d(J, "Ad hidden " + nVar.c() + " activity " + str + " unloaded but this is not the end of impression. not calling cleanAndReport");
            } else {
                nVar.U = true;
                this.D.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.7
                    @Override // java.lang.Runnable
                    public void run() {
                        InterstitialFinder.this.d(nVar, str);
                    }
                }, 3L, TimeUnit.SECONDS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(n nVar, String str) {
        if (nVar == null) {
            Logger.d(J, "clean and report - current interstitial info is NULL, SKIPPING");
            return;
        }
        synchronized (this.F) {
            if (nVar.E()) {
                Logger.d(J, "clean and report - already run, SKIPPING");
            } else {
                nVar.f(true);
                try {
                    try {
                        Logger.d(J, "clean and report started, activity class=" + str + ", eventId = " + nVar.L + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                        if (str == null) {
                            str = nVar.ac;
                            Logger.d(J, "clean and report - activity class set to (curr intractname) " + nVar.ac);
                        }
                        String sdkPackageByClass = SdksMapping.getSdkPackageByClass(str);
                        for (l lVar : nVar.g()) {
                            if (lVar.c() != null) {
                                Logger.d(J, "clean and report - activity SDK = " + sdkPackageByClass + ", CI SDK = " + lVar.c().Q() + ", interstitial activity name=" + nVar.ac);
                                Logger.d(J, "clean and report - currentMaxPackageName = " + nVar.v + ", activitySdk = " + sdkPackageByClass);
                                if (nVar.v != null && !nVar.v.equals(sdkPackageByClass) && !nVar.v.equals(lVar.c().Q()) && !nVar.aj) {
                                    Logger.d(J, "clean and report - skip reporting as no related WILL_DISPLAY message received, current Max package name: " + nVar.v + ", activity SDK: " + sdkPackageByClass + ", CI SDK: " + lVar.c().Q());
                                    lVar.a(null);
                                }
                            }
                            if (lVar.b != null && lVar.b.b != null) {
                                lVar.c = lVar.b.b;
                            } else if (nVar.b() != null) {
                                lVar.c = nVar.b();
                            }
                            Logger.d(J, "clean and report - last impression screenshot filename set to " + lVar.c);
                        }
                        if ((nVar.B == null || !nVar.B.equals(BrandSafetyUtils.a(str, true))) && !CreativeInfoManager.a(nVar.c(), AdNetworkConfiguration.z, false)) {
                            Logger.d(J, "clean and report - DID NOT enter unload logic, current interstitial info=" + nVar);
                        } else {
                            for (l lVar2 : nVar.g()) {
                                if (lVar2 != null && lVar2.b != null && lVar2.b.b != null && nVar.b() != null) {
                                    if (this.B.size() < SafeDK.getInstance().J()) {
                                        Logger.d(J, "clean and report - image files: " + lVar2.b.b + ", " + nVar.t);
                                        Logger.d(J, "clean and report - waiting to report file: " + nVar.t + ", impression ID: " + lVar2.a);
                                        a(nVar, lVar2);
                                        com.safedk.android.utils.k.b(J, "adInfoCollectionForUpload addAdInfoCollectionForUpload count = " + this.B.size() + " : " + this.B);
                                    } else if (!d(nVar.s, lVar2.a)) {
                                        BrandSafetyUtils.d(nVar.t);
                                        nVar.ab = null;
                                        nVar.t = null;
                                    }
                                    Logger.d(J, "clean and report - hash value: " + lVar2.b.a + " orientation: " + lVar2.b.f);
                                    if (lVar2.b.a == null && !nVar.ae) {
                                        Logger.d(J, "clean and report - assigning last captured hash to interstitial: " + nVar.ab);
                                        lVar2.b.a = nVar.ab;
                                        lVar2.b.f = nVar.u;
                                    }
                                    this.Q = lVar2.b.a;
                                }
                            }
                            nVar.af = SystemClock.elapsedRealtime();
                            nVar.Z += nVar.af - nVar.ad;
                            Logger.d(J, "clean and report - Viewing time (ms) = " + nVar.Z);
                            AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(nVar.v);
                            if (adNetworkDiscoveryH == null) {
                                a(nVar.L);
                                p(nVar.L);
                            } else {
                                AdNetworkDiscovery.WebViewResourceMatchingMethod webViewResourceMatchingMethodB = adNetworkDiscoveryH.b();
                                for (CreativeInfo creativeInfo : nVar.j()) {
                                    if (nVar.K != null) {
                                        String strL = nVar.K;
                                        if (webViewResourceMatchingMethodB == AdNetworkDiscovery.WebViewResourceMatchingMethod.b) {
                                            strL = creativeInfo.L();
                                            com.safedk.android.analytics.brandsafety.creatives.e.a(adNetworkDiscoveryH, strL);
                                        }
                                        Logger.d(J, "clean and report - attach resources to CI for webview/adId: " + strL);
                                        com.safedk.android.analytics.brandsafety.creatives.e.a(strL, creativeInfo);
                                        com.safedk.android.analytics.brandsafety.creatives.e.a(nVar.n);
                                    }
                                    com.safedk.android.analytics.brandsafety.creatives.e.a(creativeInfo);
                                }
                                Logger.d(J, "clean and report - number of CIs to report: " + nVar.j().size());
                                e(nVar, "onAdHidden");
                            }
                        }
                        if (str != null) {
                            Logger.d(J, "clean and report - removing from activities : " + str);
                            synchronized (this.G) {
                                this.G.a(str);
                            }
                        }
                        b((c) nVar);
                        a(nVar.L);
                        p(nVar.L);
                    } catch (Throwable th) {
                        Logger.e(J, "Exception in clean and report : " + th.getMessage(), th);
                        a(nVar.L);
                        p(nVar.L);
                    }
                } catch (Throwable th2) {
                    a(nVar.L);
                    p(nVar.L);
                    throw th2;
                }
            }
        }
    }

    private void p(String str) {
        Logger.d(J, "clearing AppLovin bundle, eventId = " + str);
        this.H = this.F.size() != 0;
        Logger.d(J, "clear variables, maxAdIsActive set to " + this.H);
        if (str != null) {
            synchronized (this) {
                this.F.remove(str);
            }
            Logger.d(J, "clear variables, removing " + str + " from currentInterstitialInfos");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(n nVar, String str) {
        com.safedk.android.utils.k.b(J, "reporting event started, root= " + str + ", info=" + nVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (nVar == null || !nVar.Y) {
            Logger.d(J, "reporting event - info is not interstitial, don't report info");
            return;
        }
        boolean z = !nVar.E;
        boolean z2 = !nVar.F && nVar.d();
        String string = null;
        if (nVar.A != null && nVar.A.containsKey("id")) {
            string = nVar.A.getString("id");
            Logger.d(J, "reporting event - event ID: " + string);
        } else {
            Logger.d(J, "reporting event - no event ID");
        }
        ArrayList arrayList = new ArrayList();
        if (nVar.j().isEmpty()) {
            arrayList.add(a(nVar, nVar.h(), z2, string, (String) null));
            a((c) nVar);
        } else {
            Logger.d(J, "reporting event - number of CIs: " + nVar.j().size());
            synchronized (this) {
                for (l lVar : nVar.g()) {
                    if (lVar.c() != null && !nVar.c().equals(lVar.c().Q())) {
                        Logger.d(J, "reporting event without CI - sdk: " + nVar.c() + ", CI sdk: " + lVar.c().Q() + ", CI actual sdk: " + lVar.c().R());
                        lVar.a(null);
                    }
                    Logger.d(J, "reporting event (Check) root = " + str + ", debug info = " + nVar.B());
                    List listAsList = Arrays.asList("com.inmobi", "com.jirbo.adcolony", "com.unity3d.ads");
                    if (!TextUtils.isEmpty(nVar.B()) && str.equals("onAdHidden") && lVar.c() != null && listAsList.contains(lVar.c().Q()) && nVar.A != null && nVar.A.containsKey("ad_format") && nVar.A.getString("ad_format") != null && nVar.A.getString("ad_format").equals("APPOPEN")) {
                        lVar.c().u(nVar.B());
                        String string2 = p.a().c().toString();
                        com.safedk.android.utils.k.b(J, "reporting event Invalid AppOpen impression detected ciDebugInfo = " + nVar.B() + " , lastMaxEvents = " + string2);
                        lVar.c().u(string2);
                    }
                    String str2 = null;
                    if (lVar.b != null) {
                        Logger.d(J, "reporting event - image uniformity: " + lVar.b.a(TrackSelectionParameters.FIELD_CUSTOM_ID_BASE));
                        if (lVar.b.a != null && !nVar.ae) {
                            str2 = lVar.b.a + "_" + lVar.a;
                        }
                        f(nVar, str2);
                    }
                    arrayList.add(a(nVar, lVar, z2, string, str2));
                }
            }
        }
        Logger.d(J, "reporting event " + string + ", viewingTime = " + nVar.Z);
        if (StatsCollector.c() != null) {
            StatsCollector.c().a(arrayList);
        } else {
            Logger.w(J, "reporting event - stats collector instance is null, cannot report brand safety event");
        }
        if (z) {
            nVar.b(true);
        }
        if (z2) {
            nVar.c(true);
        }
    }

    private BrandSafetyEvent a(n nVar, l lVar, boolean z, String str, String str2) {
        return new BrandSafetyEvent(nVar.c(), nVar.z, str2, z, nVar.d() ? nVar.e() : null, lVar.c(), nVar.a(), nVar.C, lVar.a != null ? lVar.a : "", nVar.D, nVar.Z, nVar.Z > 0, nVar.A, lVar.b != null ? lVar.b.f : null, lVar.b != null ? lVar.b.g : false, lVar.b != null ? lVar.b.c : 0L, lVar.b != null ? lVar.b.a(TrackSelectionParameters.FIELD_CUSTOM_ID_BASE) : 0.0f, nVar.y, SafeDK.getInstance().e(), str, nVar.M, nVar.N, nVar.P, nVar.Q, b(nVar, lVar).toString(), lVar.f, lVar.g, nVar.T);
    }

    private void f(n nVar, String str) {
        Logger.d(J, "add CI debug info started, hashValue " + str + ", info=" + nVar.toString() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        for (l lVar : nVar.g()) {
            if (lVar.c() != null && lVar.b != null && str != null && lVar.b.a != null && lVar.b.f != null && nVar.n() != null) {
                String strA = BrandSafetyUtils.a(BrandSafetyUtils.AdType.a, lVar.b.a, nVar.c(), nVar.n(), lVar.b.f);
                if (new File(strA).exists()) {
                    if (lVar.c().U() == null || !lVar.c().U().contains("screenshot_datetime")) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        lVar.c().u("screenshot_datetime=" + jCurrentTimeMillis);
                        Logger.d(J, "add CI debug info: " + jCurrentTimeMillis);
                    } else {
                        Logger.d(J, "add CI debug info - stats repo is null or already contains this event");
                    }
                } else {
                    Logger.d(J, "add CI debug info - screenshot file path doesn't exist: " + strA);
                }
            } else {
                Logger.d(J, "add CI debug info - no creative info or hash is null");
            }
            if (lVar != null && lVar.c() != null && this.B.size() > 2) {
                synchronized (this.B) {
                    Logger.d(J, "add CI debug info - adding pending images info to ci_debug_info : image_id_pending : " + this.B.keySet());
                    lVar.c().u("image_id_pending : " + this.B.keySet());
                }
            }
        }
    }

    public void a(n nVar) {
        if (nVar != null) {
            Logger.d(J, "take screenshot started - currentActivityInterstitial = " + nVar + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            Activity activity = nVar.am;
            if (nVar.J()) {
                Logger.d(J, "take screenshot - sdk Interstitials Run On App Activity = " + nVar.aj);
                if (nVar.am != null && !BrandSafetyUtils.d(activity.getClass()) && !nVar.aj) {
                    Logger.d(J, "take screenshot - The activity is not supported : " + activity.getClass());
                    return;
                }
                String str = nVar.v;
                Activity activityD = d(nVar);
                Logger.d(J, "take screenshot - activity = " + activityD);
                try {
                    Logger.d(J, "take screenshot - Run on UI thread in " + nVar.ac);
                    View viewK = nVar.K();
                    Logger.d(J, "take screenshot - screenshot view: " + viewK);
                    int iF = nVar.F();
                    if (iF > 0 && (viewK instanceof ViewGroup)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new WeakReference(viewK));
                        a((ViewGroup) viewK, arrayList);
                        Logger.d(J, "take screenshot - views hierarchy size: " + arrayList.size());
                        if (iF < arrayList.size()) {
                            View view = (View) ((WeakReference) arrayList.get(iF)).get();
                            Logger.d(J, "take screenshot - get screenshot view, index: " + iF + ", view: " + view);
                            viewK = view;
                        } else {
                            nVar.H();
                            Logger.d(J, "take screenshot - reset screenshot view: " + viewK);
                        }
                    }
                    CreativeInfo creativeInfoI = nVar.i();
                    String strC = (creativeInfoI == null || creativeInfoI.R() == null) ? nVar.c() : creativeInfoI.R();
                    Logger.d(J, "take screenshot - AdMob sdk package name is " + strC);
                    boolean zEquals = "com.google.ads".equals(strC);
                    boolean zEquals2 = "com.supersonicads".equals(nVar.c());
                    if (creativeInfoI != null && "vungle_mraid".equals(creativeInfoI.h())) {
                        Logger.d(J, "take screenshot - This ad is a VUNGLE_MRAID_AD");
                    }
                    if (creativeInfoI != null) {
                        Logger.d(J, "take screenshot - is video ad? " + creativeInfoI.v() + ", is vast video ad? " + creativeInfoI.y() + ", is multi ad? " + creativeInfoI.ah());
                    }
                    boolean zA = CreativeInfoManager.a(str, AdNetworkConfiguration.R, false);
                    if (!SafeDK.getInstance().I() && !zEquals && !zEquals2) {
                        if (creativeInfoI == null) {
                            Logger.d(J, "don't take screenshot - no creative info yet");
                            return;
                        }
                        if (creativeInfoI.w()) {
                            if (!creativeInfoI.bb) {
                                Logger.d(J, "don't take screenshot - ad is playable. no endcard displaying");
                                return;
                            } else {
                                Logger.d(J, "take screenshot - playable ad finished. endcard is displaying");
                                a(nVar, viewK, activityD);
                                return;
                            }
                        }
                        if (creativeInfoI.ah() && !zA) {
                            Logger.d(J, "don't take screenshot - multi ad, sdk: " + str);
                            return;
                        }
                        if (!creativeInfoI.v()) {
                            Logger.d(J, "take screenshot - ad is not a video/playable ad");
                            a(nVar, viewK, activityD);
                            return;
                        } else if (nVar.H || CreativeInfoManager.a(creativeInfoI.Q(), AdNetworkConfiguration.G, false)) {
                            Logger.d(J, "take screenshot - video ad finished playing or sdk configured to take screenshots throughout the impression");
                            a(nVar, viewK, activityD);
                            return;
                        } else if (a(nVar, viewK)) {
                            Logger.d(J, "take screenshot - native video player completed");
                            a(nVar, viewK, activityD);
                            return;
                        } else {
                            Logger.d(J, "don't take screenshot - video hasn't finished playing yet, waiting for video completed event");
                            return;
                        }
                    }
                    if (SafeDK.getInstance().I()) {
                        Logger.d(J, "take screenshot - SafeDK Config item 'AlwaysTakeScreenshot' is true");
                        a(nVar, viewK, activityD);
                    } else if (creativeInfoI == null) {
                        Logger.d(J, "don't take screenshot - Admob/IronSource SDK but no ci yet");
                    } else if (creativeInfoI.ah() && !zA) {
                        Logger.d(J, "don't take screenshot - multi ad, sdk: " + str);
                    } else {
                        Logger.d(J, "take screenshot - Admob/IronSource SDK");
                        a(nVar, viewK, activityD);
                    }
                } catch (Throwable th) {
                    Logger.e(J, "Failed while taking screenshot", th);
                    new CrashReporter().caughtException(th);
                }
            }
        }
    }

    private boolean a(n nVar, View view) {
        AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(nVar.c());
        if (adNetworkDiscoveryH == null || !nVar.V || !adNetworkDiscoveryH.b(view)) {
            return false;
        }
        if (nVar.H) {
            return true;
        }
        Logger.d(J, "is native video player completed - native video end, info:" + nVar);
        nVar.a("vie", new ImpressionLog.a[0]);
        nVar.H = true;
        return true;
    }

    private Activity d(n nVar) {
        if (nVar.aj) {
            return com.safedk.android.internal.b.getInstance().getForegroundActivity();
        }
        return nVar.am;
    }

    public boolean a(o oVar) {
        Logger.d(J, "set CI details started, matchingInfo = " + oVar.toString() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        CreativeInfo creativeInfo = oVar.a;
        if (creativeInfo == null) {
            return false;
        }
        creativeInfo.g(BrandSafetyUtils.ScreenShotOrientation.b.equals(BrandSafetyUtils.c()));
        n nVar = null;
        if (creativeInfo.m() != null) {
            n nVarD = this.F.d(creativeInfo.m());
            Logger.d(J, "set CI details, attempt to locate interstitial info by eventId " + creativeInfo.m() + ", success? " + (nVarD != null));
            nVar = nVarD;
        }
        if (nVar == null && creativeInfo.af() != null) {
            n nVarA = this.F.a(creativeInfo.af(), true);
            Logger.d(J, "set CI details, attempt to locate interstitial info by matching object address " + creativeInfo.af() + ", success ? " + (nVarA != null));
            nVar = nVarA;
        }
        if (nVar != null) {
            return a(oVar, nVar);
        }
        List listA = this.F.a(creativeInfo.Q());
        if (listA.size() > 0) {
            Logger.d(J, "set CI details, attempt to locate interstitial info, list size: " + listA.size());
            Iterator it = this.F.a(creativeInfo.Q()).iterator();
            while (it.hasNext()) {
                if (a(oVar, (n) it.next())) {
                    List<o> list = this.P.get(creativeInfo.Q());
                    if (list != null) {
                        list.remove(oVar);
                    }
                    return true;
                }
            }
            return false;
        }
        Logger.d(J, "set CI details, failed to locate interstitial info");
        a(oVar, creativeInfo.Q());
        return false;
    }

    private boolean a(o oVar, n nVar) {
        BrandSafetyEvent.AdFormatType adFormatTypeA;
        if (nVar == null) {
            return false;
        }
        CreativeInfo creativeInfo = oVar.a;
        Logger.d(J, "set CI details - ad info sdk: " + nVar.c() + ", CI sdk: " + creativeInfo.Q() + " ad info webview address: " + nVar.K + ", ci matching object address: " + creativeInfo.af());
        if (nVar.A != null) {
            Logger.d(J, "set CI details - CI ad format: " + creativeInfo.I() + ", max ad type: " + nVar.A.getString("ad_format"));
            BrandSafetyEvent.AdFormatType adFormatTypeA2 = BrandSafetyUtils.a(nVar.A);
            if ((creativeInfo.I() == null || !creativeInfo.I().equals(adFormatTypeA2.name())) && adFormatTypeA2 != null) {
                Logger.d(J, "set CI details - updating ad format value to " + adFormatTypeA2.name());
                creativeInfo.p(adFormatTypeA2.name());
                nVar.e("ad_type_upd(sCrInfoDtls):" + adFormatTypeA2.name());
            }
        }
        if (nVar.v != null && (nVar.v.equals(creativeInfo.Q()) || nVar.v.equals(creativeInfo.R()))) {
            if (nVar.U) {
                Logger.d(J, "set CI details - ad is already finished, cannot set creative info");
                return false;
            }
            Logger.d(J, "set CI details - currentMaxPackageName: " + nVar.v);
            if (a(creativeInfo, nVar)) {
                Logger.d(J, "set CI details - setting as current CI for SDK: " + creativeInfo.Q());
                if (nVar.i() != null) {
                    Logger.d(J, "set CI details - replacing CI " + nVar.i());
                }
                if (creativeInfo.I() == null && (adFormatTypeA = BrandSafetyUtils.a(nVar.A)) != null) {
                    Logger.d(J, "set CI details - Start monitoring ad check, updating ad format value to " + adFormatTypeA.name());
                    creativeInfo.p(adFormatTypeA.name());
                    nVar.e("ad_type_upd(shldStrtMntrngAd):" + adFormatTypeA.name());
                }
                b(creativeInfo, nVar);
                if (CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.B, false) && creativeInfo.F() != null && nVar.y() != null && creativeInfo.F().contains(nVar.y())) {
                    Logger.d(J, "set CI details - replacing ci placement " + creativeInfo.F() + " with Max placement " + nVar.y());
                    creativeInfo.h(nVar.y());
                }
                try {
                    boolean zA = CreativeInfoManager.a(nVar.c(), AdNetworkConfiguration.R, false);
                    com.safedk.android.utils.k.b(J, "set CI details - Multi ad detectMultipleAdsByWebview =  " + zA + ", currentActivityInterstitial.isMultiAd() = " + nVar.f() + ", currentActivityInterstitial.getImpression() != null ?" + (nVar.h() != null) + ", currentActivityInterstitial.getImpression().getCreativeInfo() != null ? " + (nVar.h().c() != null) + ", getImpressionList = " + nVar.g());
                    if (zA && nVar.f() && nVar.h() != null && nVar.h().c() != null) {
                        Logger.d(J, "set CI details - Multi ad, current impression already has a CI. not calling setCreativeInfo.");
                        return false;
                    }
                } catch (Throwable th) {
                    Logger.d(J, "Exception in set CI details - Multi ad : " + th.getMessage(), th);
                }
                return b(oVar, nVar);
            }
        }
        a(oVar, creativeInfo.Q());
        creativeInfo.u("apci|ts=" + System.currentTimeMillis() + "|i=" + oVar.c + ";" + oVar.b + "|o=" + oVar.a.ae() + ";" + oVar.a.af());
        b(creativeInfo, nVar);
        return false;
    }

    private void b(CreativeInfo creativeInfo, n nVar) {
        if (nVar != null) {
            if (nVar.ak == null || nVar.ak.isCancelled()) {
                Logger.d(J, "Set CI details - task future is: " + nVar.ak + ", is scanning? " + nVar.al + " is ad finished? " + nVar.U);
                if (!nVar.al) {
                    Logger.d(J, "set CI details - starting timer for InterstitialInfo with event id: " + nVar.w());
                    e(nVar);
                    nVar.Z = 0L;
                    nVar.ak = this.D.scheduleAtFixedRate(new b(nVar.L), 500L, 1000L, TimeUnit.MILLISECONDS);
                    return;
                }
                Logger.d(J, "set CI details - avoid recursive call to web view scanning");
                creativeInfo.u("avoidRecWebScan");
            }
        }
    }

    private synchronized void a(o oVar, String str) {
        if (oVar != null) {
            if (oVar.a != null) {
                List<o> arrayList = this.P.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.P.put(str, arrayList);
                }
                if (!CreativeInfoManager.a(str, AdNetworkConfiguration.ap, false)) {
                    Logger.d(J, "adding as pending for SDK: " + oVar.a.Q() + " matching info: " + oVar);
                    arrayList.add(oVar);
                } else {
                    Logger.d(J, "NOT adding as pending (config based), sdk: " + str + " matching info: " + oVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean b(o oVar, n nVar) {
        AdNetworkDiscovery adNetworkDiscoveryH;
        boolean z = false;
        synchronized (this) {
            Logger.d(J, "set CI started, matching info=" + (oVar == null ? "null" : oVar.toString()) + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            if (oVar == null) {
                Logger.d(J, "set CI, matching info is null");
            } else {
                CreativeInfo creativeInfo = oVar.a;
                if (creativeInfo != null) {
                    Logger.d(J, "set CI, matching info is " + oVar);
                    if (nVar != null) {
                        if (nVar.i() != null && !nVar.i().ah()) {
                            CreativeInfoManager.b(creativeInfo);
                            com.safedk.android.utils.k.b(J, "set CI, already matched! ignore matching attempt CI: " + creativeInfo);
                        } else {
                            creativeInfo.a(oVar.b, oVar.c);
                            Logger.d(J, "set CI: " + creativeInfo);
                            nVar.a(creativeInfo);
                            if (CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.aq, false) && (adNetworkDiscoveryH = CreativeInfoManager.h(creativeInfo.Q())) != null) {
                                adNetworkDiscoveryH.b(creativeInfo);
                            }
                            if (nVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.c && nVar.K != null) {
                                com.safedk.android.analytics.brandsafety.creatives.e.a(nVar.K, creativeInfo);
                            } else {
                                com.safedk.android.analytics.brandsafety.creatives.e.a(creativeInfo, null);
                            }
                            if (oVar.b.startsWith(CreativeInfo.h)) {
                                nVar.u();
                            }
                            b(nVar, creativeInfo);
                            e(nVar, "setCreativeInfo");
                            if (creativeInfo.v()) {
                                nVar.H = false;
                            }
                            if (!nVar.ah && StatsReporter.b().a(creativeInfo, nVar)) {
                                nVar.ah = true;
                            }
                            z = true;
                        }
                    }
                }
            }
        }
        return z;
    }

    public boolean a(String str, String str2, String str3) {
        Logger.d(J, "set ad click URL started, sdk: " + str2 + ", url: " + str + ", view address: " + str3 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str2);
        n nVarA = this.F.a(str3, false);
        if (nVarA == null && this.F.a(mainSdkPackage).size() == 1) {
            Logger.d(J, "InterstitialInfo not found by address, trying by SdkPackageName " + mainSdkPackage);
            nVarA = (n) this.F.a(mainSdkPackage).get(0);
        }
        if (nVarA != null && nVarA.c() != null && SdksMapping.isSameSdkByPackages(nVarA.c(), mainSdkPackage)) {
            Logger.d(J, "set ad click URL - applying clickUrl candidate logic. url: " + str);
            if (!nVarA.d()) {
                Logger.d(J, "set ad click URL - current Activity Interstitial is not marked as clicked, setting click URL: " + str);
                b(nVarA, str);
            } else if (nVarA.e() == null) {
                Logger.d(J, "set ad click URL - no click URL yet, setting clickUrl: " + str);
                nVarA.c(str);
            } else {
                Logger.d(J, "set ad click URL - click URL already set: " + nVarA.e());
            }
            return true;
        }
        Logger.d(J, "set ad click URL skipped, SDK: " + (nVarA != null ? nVarA.c() : "null"));
        return false;
    }

    public void b(String str, String str2, String str3) {
        n nVarA = this.F.a(str3, false);
        if (nVarA != null && nVarA.d() && str2 != null && str2.equals(nVarA.c()) && nVarA.am != null) {
            String string = nVarA.am.toString();
            Logger.d(J, "set previous activity click url, click activity: " + string + ", ad activity: " + nVarA.ac);
            String strA = BrandSafetyUtils.a(string, true);
            if (strA != null && !strA.equals(nVarA.B)) {
                Logger.d(J, "set previous activity click url - detected URL for click in previous activity (not yet destroyed), url: " + str);
                if (nVarA.c(str)) {
                    e(nVarA, "setPreviousActivityClickUrl");
                }
            }
        }
    }

    private void a(final n nVar, final View view, final Activity activity) {
        try {
            if (nVar == null || activity == null) {
                Logger.d(J, "currentActivityInterstitial or activity are null");
            } else {
                final String strC = nVar.c();
                Logger.d(J, "taking screenshot on UIThread, view=" + view);
                activity.runOnUiThread(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.8
                    @Override // java.lang.Runnable
                    public void run() {
                        if (CreativeInfoManager.a(strC, AdNetworkConfiguration.ay, false)) {
                            Logger.d(InterstitialFinder.J, "Taking screenshot - network supports copying bitmap using PixelCopy");
                            ScreenshotHelper.a(activity, nVar, view, SafeDK.getInstance().F());
                            return;
                        }
                        final Bitmap bitmapA = ScreenshotHelper.a(view, SafeDK.getInstance().F());
                        if (bitmapA == null) {
                            nVar.G();
                            Logger.d(InterstitialFinder.J, "taking screenshot, black screenshot detected index = " + nVar.F());
                        } else {
                            InterstitialFinder.this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.8.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    InterstitialFinder.this.a(nVar, strC, bitmapA);
                                }
                            });
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.e(J, "taking screenshot taking screenshot exception:", th);
        }
    }

    /* JADX INFO: renamed from: com.safedk.android.analytics.brandsafety.InterstitialFinder$9, reason: invalid class name */
    class AnonymousClass9 implements Runnable {
        final String a;
        final /* synthetic */ n b;
        final /* synthetic */ Bitmap c;

        AnonymousClass9(n nVar, Bitmap bitmap) {
            this.b = nVar;
            this.c = bitmap;
            this.a = this.b.c();
        }

        @Override // java.lang.Runnable
        public void run() {
            InterstitialFinder.this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.9.1
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.a(AnonymousClass9.this.b, AnonymousClass9.this.a, AnonymousClass9.this.c);
                }
            });
        }
    }

    public void a(Bitmap bitmap, n nVar, Activity activity) {
        activity.runOnUiThread(new AnonymousClass9(nVar, bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(n nVar, String str, Bitmap bitmap) {
        if (bitmap != null) {
            BrandSafetyUtils.a aVarA = BrandSafetyUtils.a(str, bitmap);
            int iA = aVarA.a();
            BrandSafetyUtils.ScreenshotValidity screenshotValidityA = BrandSafetyUtils.a(str, aVarA);
            if (screenshotValidityA == BrandSafetyUtils.ScreenshotValidity.b || screenshotValidityA == BrandSafetyUtils.ScreenshotValidity.c) {
                nVar.G();
                Logger.d(J, "process screenshot, black/uniform screenshot detected index = " + nVar.F());
                return;
            }
            if (screenshotValidityA == BrandSafetyUtils.ScreenshotValidity.a) {
                String strA = BrandSafetyUtils.a(bitmap);
                Logger.d(J, "process screenshot found interstitial, hash = " + strA);
                AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(str);
                if (adNetworkDiscoveryH != null && !adNetworkDiscoveryH.a(strA, this.Q)) {
                    Logger.d(J, "process screenshot skipping file, not valid for " + str);
                    nVar.e("SkippedImageHash=" + strA);
                    return;
                }
                nVar.ag = BrandSafetyUtils.b(bitmap);
                String strN = nVar.n();
                Logger.d(J, "process screenshot impressionId is " + strN);
                String strA2 = BrandSafetyUtils.a(bitmap, BrandSafetyUtils.AdType.a, strA, str, strN, nVar.ag);
                Logger.d(J, "process screenshot screenshot file created, filename = " + strA2);
                long jC = BrandSafetyUtils.c(strA2);
                float f = (iA / 1000.0f) * 100.0f;
                if (adNetworkDiscoveryH != null && jC < adNetworkDiscoveryH.a(nVar.i())) {
                    Logger.d(J, "process screenshot file size too small " + jC + " (bytes). This image will not be used");
                    BrandSafetyUtils.d(strA2);
                    return;
                }
                Logger.d(J, "process screenshot stored file size is " + jC + " bytes, counter is " + nVar.y + ", uniform pixel count is " + iA + " (" + f + "%)");
                int size = this.B.size();
                if (!e(strA, strN)) {
                    boolean z = false;
                    if (size < SafeDK.getInstance().J()) {
                        Logger.d(J, "process screenshot impressions to report size=" + size + ", max images to store=" + SafeDK.getInstance().J());
                        if (nVar.ab == null) {
                            z = true;
                        } else if (!nVar.ab.equals(strA)) {
                            Logger.d(J, "process screenshot removing previous file : " + nVar.t);
                            BrandSafetyUtils.d(nVar.t);
                            z = true;
                        }
                        if (z) {
                            Logger.d(J, "process screenshot keeping file of interstitial " + strA + ". file size is " + jC + " (bytes), orientation: " + nVar.ag);
                            BrandSafetyUtils.a(nVar.t(), BrandSafetyUtils.AdType.a, strA, str, strN, nVar.ag);
                        }
                    } else if (!d(strA, strN)) {
                        Logger.d(J, "process screenshot no open slot for interstitial " + strA);
                        BrandSafetyUtils.d(strA2);
                        strA = null;
                    } else {
                        Logger.d(J, "process screenshot image " + strA + "_" + strN + " is already scheduled for upload");
                    }
                } else {
                    Logger.d(J, "process screenshot not saving file for interstitial " + strA + "_" + strN);
                    BrandSafetyUtils.d(strA2);
                    if (e(strA, strN)) {
                        Logger.d(J, "process screenshot interstitial " + strA + "_" + strN + " was already reported");
                    } else {
                        Logger.d(J, "process screenshot waiting to report stored interstitial " + nVar.ab);
                    }
                    if (nVar.ab != null) {
                        if (d(nVar.ab, nVar.n())) {
                            BrandSafetyUtils.d(nVar.t);
                        } else {
                            Logger.d(J, "process screenshot not deleting not best image " + nVar.t);
                        }
                    }
                }
                boolean z2 = false;
                if (strA != null) {
                    Logger.d(J, "process screenshot setting interstitial info data (previous hash = " + nVar.ab + ", current hash = " + strA + ")");
                    z2 = (nVar.ab == null || strA.equals(nVar.ab)) ? false : true;
                }
                if (nVar.ag.equals(BrandSafetyUtils.ScreenShotOrientation.a)) {
                    nVar.ag = BrandSafetyUtils.b(bitmap);
                }
                l lVarH = nVar.h();
                if (lVarH != null) {
                    lVarH.b("img", new ImpressionLog.a[]{new ImpressionLog.a("typ", "can")});
                    Logger.d(J, "process screenshot setting image details: " + lVarH.b);
                    lVarH.b = new j(strA, strA2, jC, iA, nVar.y, nVar.ag, z2);
                    e(nVar, "processScreenshot");
                }
                if (nVar.ab == null) {
                    Logger.d(J, "process screenshot no previous hash to detect animation, keep sampling");
                    nVar.ab = strA;
                    nVar.t = strA2;
                    nVar.u = nVar.ag;
                    return;
                }
                boolean z3 = true;
                CreativeInfo creativeInfoI = nVar.i();
                if (creativeInfoI != null && creativeInfoI.D()) {
                    if (z2) {
                        Logger.d(J, "process screenshot, shopping collage didn't finished loading");
                        z3 = false;
                    } else {
                        Logger.d(J, "process screenshot, shopping collage finished loading");
                    }
                }
                if (a(iA, jC) && z3) {
                    if (lVarH != null) {
                        lVarH.a("img", new ImpressionLog.a[]{new ImpressionLog.a("typ", "fin")});
                    }
                    j jVarL = nVar.l();
                    if (jVarL != null) {
                        jVarL.g = z2;
                        Logger.d(J, "process screenshot setting interstitial is_animated field to " + z2);
                    }
                    if (!TextUtils.isEmpty(strA)) {
                        if (nVar.ag.equals(BrandSafetyUtils.ScreenShotOrientation.a) && jVarL != null) {
                            jVarL.f = BrandSafetyUtils.b(bitmap);
                        }
                        Logger.d(J, "process screenshot - before reporting, debug info is: " + nVar.B());
                        e(nVar, "processScreenshot");
                        nVar.d(true);
                    }
                    a(nVar.L);
                    return;
                }
                nVar.ab = strA;
                nVar.t = strA2;
                nVar.u = nVar.ag;
                return;
            }
            Logger.d(J, "process screenshot is not valid: " + screenshotValidityA.name() + ", pixel count: " + iA + ", try again...");
            if (nVar.aa && nVar.H) {
                Logger.d(J, "process screenshot back from background - reset video completed indication to false");
                nVar.aa = false;
                nVar.H = false;
            }
        }
    }

    private String c(View view) {
        return BrandSafetyUtils.b(view.getClass());
    }

    protected String b(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= viewGroup.getChildCount()) {
                return null;
            }
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof WebView) {
                int width = childAt.getWidth();
                int height = childAt.getHeight();
                Logger.d(J, "View = " + childAt + ": width = " + width + " height = " + height);
                if (childAt.getVisibility() == 0 && a(width, height)) {
                    String strC = c(childAt);
                    Logger.d(J, "Found full screen webview of SDK = " + strC);
                    return strC;
                }
            } else if (childAt instanceof ViewGroup) {
                return b((ViewGroup) childAt);
            }
            i = i2 + 1;
        }
    }

    private boolean a(int i, int i2) {
        return i == BrandSafetyUtils.a() && i2 == BrandSafetyUtils.b();
    }

    private boolean a(int i, long j) {
        Logger.d(J, "should stop sampling started, maxUniformedPixelsCount=" + i + ", fileSize=" + j + " (bytes), stopSamplingFileSize=" + SafeDK.getInstance().K());
        boolean z = BrandSafetyUtils.a(i) && j > SafeDK.getInstance().K();
        Logger.d(J, "should stop sampling returned " + z);
        return z;
    }

    public void g() {
        if (this.F != null) {
            for (n nVar : this.F.values()) {
                if (nVar != null && nVar.Y) {
                    nVar.a("bgr", new ImpressionLog.a[0]);
                    e(nVar, "onBackground");
                }
            }
        }
    }

    public synchronized void h() {
        if (this.F != null) {
            for (n nVar : this.F.values()) {
                if (nVar != null) {
                    nVar.a("fgr", new ImpressionLog.a[0]);
                    e(nVar, "onForeground");
                    if (nVar.H) {
                        continue;
                    } else {
                        nVar.aa = true;
                    }
                }
            }
        }
    }

    private void a(List<WeakReference<WebView>> list, n nVar) {
        Iterator<WeakReference<WebView>> it = list.iterator();
        while (it.hasNext()) {
            WebView webView = it.next().get();
            if (webView != null) {
                String strA = BrandSafetyUtils.a(webView.getClass());
                if (!TextUtils.isEmpty(strA) && !strA.equals(nVar.c()) && strA.equals("com.google.ads")) {
                    Logger.d(J, "identify scar-admob - webView is Admob: " + webView + ", current interstitial info: " + nVar);
                    nVar.T = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(final n nVar) {
        if (nVar == null || nVar.al) {
            return;
        }
        Activity activity = nVar.am;
        Logger.d(J, "scan for webViews started, activity: " + (activity == null ? "null" : activity.toString()) + ", currentActivityInterstitial.resourceMatching: " + nVar.J + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (activity == null || !BrandSafetyUtils.h(activity.getClass().getName())) {
            try {
                if (nVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.a) {
                    Logger.d(J, "scan for webViews : resourceMatching DEFAULT");
                    if (nVar.i() != null) {
                        View viewF = nVar.i().f();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList2.add(BrandSafetyUtils.a(viewF));
                        arrayList3.add("h1c1:" + viewF);
                        String strC = nVar.c() != null ? nVar.c() : "";
                        a(nVar, strC, (ViewGroup) viewF, arrayList, arrayList2, arrayList3, 1);
                        Logger.d(J, "scan for webViews resourceMatching DEFAULT found viewHierarchy " + arrayList3);
                        if (nVar.x() != null) {
                            Logger.d(J, "scan for webViews resourceMatching DEFAULT previous ViewsHierarchy size :  " + nVar.x().size() + " , current : " + arrayList2.size());
                            long jA = CreativeInfoManager.a(strC, AdNetworkConfiguration.ad, 0L);
                            if (jA > 0 && nVar.x().size() >= jA + ((long) arrayList2.size())) {
                                Logger.d(J, "scan for webViews resourceMatching DEFAULT End of video detected");
                                a(strC, viewF);
                            }
                        } else {
                            nVar.a("add", new ImpressionLog.a[]{new ImpressionLog.a("vad", "none")});
                        }
                        nVar.a(arrayList2);
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                Logger.e(J, "scan for webViews resourceMatching DEFAULT exception : ", th);
                return;
            } finally {
                Logger.d(J, "scan for webViews resourceMatching DEFAULT exit scanning");
                nVar.al = false;
            }
        }
        try {
            try {
                nVar.al = true;
                View viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
                final AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(nVar.c());
                String strC2 = nVar.c() != null ? nVar.c() : "";
                if (adNetworkDiscoveryH == null) {
                    Logger.d(J, "scan for webViews - exit scanning");
                    nVar.al = false;
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (viewFindViewById != null) {
                    arrayList5.add(BrandSafetyUtils.a(viewFindViewById));
                    arrayList6.add("h1c1:" + viewFindViewById);
                    a(nVar, strC2, (ViewGroup) viewFindViewById, arrayList4, arrayList5, arrayList6, 1);
                    a(arrayList4, nVar);
                    com.safedk.android.utils.k.b(J, "scan for webViews found views hierarchy : " + arrayList6);
                }
                if (nVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.c) {
                    final WeakReference weakReferenceA = adNetworkDiscoveryH.a(arrayList4, nVar.i() != null ? nVar.i().L() : null);
                    if (weakReferenceA == null || weakReferenceA.get() == null) {
                        Logger.d(J, "scan for webViews - WebView not found");
                        if (nVar.m == null) {
                            nVar.a("add", new ImpressionLog.a[]{new ImpressionLog.a("vad", "none")});
                        }
                        nVar.a(arrayList5);
                    } else {
                        nVar.a(arrayList5);
                        nVar.b(arrayList4);
                        final String strA = BrandSafetyUtils.a(weakReferenceA.get());
                        if (nVar.K == null) {
                            a(strA, "add", new ImpressionLog.a[]{new ImpressionLog.a("vad", strA)});
                        }
                        SafeDKWebAppInterface.a(strA);
                        com.safedk.android.analytics.brandsafety.creatives.e.a(strA);
                        a((c) nVar);
                        if (nVar.K != null && nVar.K.equals(strA)) {
                            Logger.d(J, "scan for webViews - exit scanning");
                            nVar.al = false;
                            return;
                        }
                        Logger.d(J, "scan for webViews found " + weakReferenceA.get());
                        boolean zA = CreativeInfoManager.a(nVar.c(), AdNetworkConfiguration.R, false);
                        Logger.d(J, "scan for webViews, should detect multiple ads by web view change? " + zA);
                        if (zA && nVar.K != null && !nVar.K.equals(strA)) {
                            g(nVar, strA);
                        }
                        nVar.K = strA;
                        Logger.d(J, "scan for webViews address set to " + strA);
                        Iterator it = nVar.g().iterator();
                        while (it.hasNext()) {
                            CreativeInfo creativeInfoC = ((l) it.next()).c();
                            Logger.d(J, "scan for webViews - current ci is: " + creativeInfoC);
                            if (creativeInfoC == null) {
                                Logger.d(J, "scan for webViews will check for pending CIs for package " + nVar.c());
                                Iterator<o> it2 = a(nVar.c(), nVar).iterator();
                                while (it2.hasNext()) {
                                    b(it2.next(), nVar);
                                }
                            } else if (creativeInfoC.af() == null || arrayList5.contains(creativeInfoC.af())) {
                                Logger.d(J, "scan for webViews attempting to collect resources for " + strA + ", CI: " + creativeInfoC);
                                com.safedk.android.analytics.brandsafety.creatives.e.a(strA, creativeInfoC);
                            } else {
                                Logger.d(J, "scan for webViews skip resources collection for address: " + strA + ", CI: " + creativeInfoC);
                            }
                        }
                        if (adNetworkDiscoveryH.d() != null && adNetworkDiscoveryH.d().a(AdNetworkConfiguration.Q, false) && nVar.A != null && nVar.A.containsKey("ad_format") && nVar.A.getString("ad_format").equals("APPOPEN")) {
                            this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.10
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (weakReferenceA != null && weakReferenceA.get() != null) {
                                        List<CreativeInfo> listA = adNetworkDiscoveryH.a(new WeakReference((View) weakReferenceA.get()), null, false);
                                        if (listA != null) {
                                            for (CreativeInfo creativeInfo : listA) {
                                                com.safedk.android.utils.k.b(InterstitialFinder.J, "scan for webViews ci returned : " + creativeInfo);
                                                if (creativeInfo.m() == null) {
                                                    creativeInfo.f(nVar.L);
                                                }
                                                if (nVar.A != null && nVar.A.containsKey("ad_format")) {
                                                    String strName = BrandSafetyUtils.a(nVar.A).name();
                                                    creativeInfo.p(strName);
                                                    nVar.e("ad_type_upd(scnFrWVs):" + strName);
                                                    Logger.d(InterstitialFinder.J, "scan for webViews ad_format set to  : " + strName);
                                                }
                                                InterstitialFinder.this.a(new o(creativeInfo, CreativeInfo.n, strA));
                                            }
                                            return;
                                        }
                                        Logger.d(InterstitialFinder.J, "scan for webViews ci not found by View");
                                    }
                                }
                            });
                        }
                    }
                } else if (viewFindViewById != null && nVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.b) {
                    WeakReference weakReferenceA2 = adNetworkDiscoveryH.a(arrayList4, null);
                    if (weakReferenceA2 == null || weakReferenceA2.get() == null) {
                        Logger.d(J, "scan for webViews (DIRECT_CREATIVE_INFO) - WebView not found");
                    } else {
                        String strA2 = BrandSafetyUtils.a(weakReferenceA2.get());
                        if (nVar.K == null) {
                            a(strA2, "add", new ImpressionLog.a[]{new ImpressionLog.a("vad", strA2)});
                        }
                        Logger.d(J, "scan for webViews found (DIRECT_CREATIVE_INFO) " + strA2);
                        nVar.K = strA2;
                        a((c) nVar);
                        CreativeInfo creativeInfoC2 = nVar.h().c();
                        if (creativeInfoC2 != null) {
                            Logger.d(J, "scan for webViews (DIRECT_CREATIVE_INFO) attempting to collect resources for " + strA2 + ", CI: " + creativeInfoC2);
                            com.safedk.android.analytics.brandsafety.creatives.e.a(strA2, creativeInfoC2);
                        }
                    }
                } else if (nVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.a) {
                    if (nVar.m == null) {
                        nVar.a("add", new ImpressionLog.a[]{new ImpressionLog.a("vad", "none")});
                    }
                    nVar.a(arrayList5);
                }
                Logger.d(J, "scan for webViews - exit scanning");
                nVar.al = false;
            } catch (Throwable th2) {
                Logger.d(J, "scan for webViews - exit scanning");
                nVar.al = false;
                throw th2;
            }
        } catch (Throwable th3) {
            Logger.e(J, "scan for webViews execution: ", th3);
            Logger.d(J, "scan for webViews - exit scanning");
            nVar.al = false;
        }
    }

    private void g(n nVar, String str) {
        Logger.d(J, "handle web view change, web view change detected from: " + nVar.K + ", to: " + str + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        l lVarH = nVar.h();
        if (lVarH != null && lVarH.c() != null && !lVarH.c().ah()) {
            lVarH.c().ai();
            String strH = lVarH.c().h();
            if (strH != null) {
                lVarH.c().c(strH + CreativeInfo.aJ);
            }
        }
        nVar.g().add(new l(UUID.randomUUID().toString()));
        Logger.d(J, "handle WebView Change - new Impression info object created. number of impressions in ad : " + nVar.g().size());
        if (nVar.D == null) {
            nVar.D = UUID.randomUUID().toString();
        }
        nVar.ae = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final n nVar, final Activity activity) {
        this.D.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.2
            @Override // java.lang.Runnable
            public void run() {
                BrandSafetyUtils.AdType adTypeB;
                BrandSafetyUtils.AdType adTypeA;
                ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
                String strB = BrandSafetyUtils.b(activity.getClass());
                try {
                    if (nVar != null && nVar.j().isEmpty() && CreativeInfoManager.a(strB) == AdNetworkDiscovery.WebViewResourceMatchingMethod.c && nVar.A != null && nVar.A.containsKey("ad_format") && nVar.A.get("ad_format") != null && CreativeInfoManager.a(strB, AdNetworkConfiguration.K, false)) {
                        String strY = nVar.y();
                        BrandSafetyEvent.AdFormatType adFormatTypeA = BrandSafetyUtils.a(nVar.A);
                        Logger.d(InterstitialFinder.J, "try to find CI, ad format = " + adFormatTypeA + ", placement = " + strY + ", activity sdk = " + strB);
                        List<CreativeInfo> listB = InterstitialFinder.this.b(viewGroup, strB);
                        if (listB != null) {
                            Logger.d(InterstitialFinder.J, "try to find CI, updating ad format value to " + adFormatTypeA);
                            InterstitialFinder.this.a(activity, nVar);
                            for (CreativeInfo creativeInfo : listB) {
                                if (creativeInfo.I() != null && adFormatTypeA != null && (adTypeB = BrandSafetyUtils.b(creativeInfo.I())) != (adTypeA = BrandSafetyUtils.a(adFormatTypeA))) {
                                    Logger.d(InterstitialFinder.J, "try to find CI, skipping CI due to incompatible ad type - CI:" + adTypeB + ", max: " + adTypeA);
                                } else {
                                    creativeInfo.p(adFormatTypeA != null ? adFormatTypeA.name() : null);
                                    nVar.e("ad_type_upd(tryTFndCI):" + adFormatTypeA);
                                    creativeInfo.f(nVar.A.getString("id"));
                                    creativeInfo.h(nVar.A.getString("third_party_ad_placement_id"));
                                    Logger.d(InterstitialFinder.J, "try to find CI - ci event id : " + creativeInfo.m() + ", placement id : " + creativeInfo.F());
                                    InterstitialFinder.this.a(new o(creativeInfo, CreativeInfo.n, ""));
                                }
                            }
                            return;
                        }
                        Logger.d(InterstitialFinder.J, "try to find CI - did not find CIs for event id: " + nVar.L);
                    }
                } catch (Throwable th) {
                    Logger.d(InterstitialFinder.J, "Exception while attempting to find CI : " + th.getMessage(), th);
                }
            }
        });
    }

    public void b(n nVar, String str) {
        nVar.ai = new h(System.currentTimeMillis(), str);
    }

    public void g(String str, String str2) {
        Logger.d(J, "setCurrentInterstitialDownstreamStruct started");
        List listA = this.F.a(str);
        if (listA.size() == 1) {
            n nVar = (n) listA.get(0);
            if (nVar != null) {
                List<CreativeInfo> listJ = nVar.j();
                if (!listJ.isEmpty() && str2 != null) {
                    for (CreativeInfo creativeInfo : listJ) {
                        creativeInfo.c(creativeInfo.h() + "/" + str2);
                    }
                    return;
                }
                return;
            }
            return;
        }
        Logger.d(J, "setCurrentInterstitialDownstreamStruct number of Infos for " + str + " is " + listA.size() + ", cannot set downstream struct");
    }

    public void l(String str) {
        List<CreativeInfo> listJ;
        Logger.d(J, "setStopCollectingResources started");
        List listA = this.F.a(str);
        if (listA.size() == 1) {
            n nVar = (n) listA.get(0);
            if (nVar != null && (listJ = nVar.j()) != null && !listJ.isEmpty()) {
                for (CreativeInfo creativeInfo : listJ) {
                    String strH = creativeInfo.h();
                    if (strH != null && strH.contains("non-app")) {
                        creativeInfo.a(true);
                    }
                }
                return;
            }
            return;
        }
        Logger.d(J, "setStopCollectingResources number of Infos for " + str + " is " + listA.size() + ", cannot stop collecting resources");
    }

    private class b implements Runnable {
        private String b;

        private b() {
            this.b = null;
        }

        public b(String str) {
            this.b = null;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.b != null) {
                n nVar = (n) InterstitialFinder.this.F.get(this.b);
                if (nVar != null) {
                    Logger.d(InterstitialFinder.J, "interstitial finder task timer for info " + nVar.L + ", isCancelled = " + (nVar.ak != null ? Boolean.valueOf(nVar.ak.isCancelled()) : "?") + ", isDone = " + (nVar.ak != null ? Boolean.valueOf(nVar.ak.isDone()) : "?") + ", isOnUiThread = " + com.safedk.android.utils.k.c());
                    if (nVar.i() == null && nVar.am != null && CreativeInfoManager.a(BrandSafetyUtils.b(nVar.am.getClass()), AdNetworkConfiguration.K, false)) {
                        Logger.d(InterstitialFinder.J, "interstitial finder task timer for info " + nVar.L + " calling tryToFindCI");
                        InterstitialFinder.this.a(nVar, nVar.am);
                    }
                    if (nVar.am != null) {
                        Logger.d(InterstitialFinder.J, "interstitial finder task activity sdk is " + BrandSafetyUtils.b(nVar.am.getClass()));
                    }
                    if (!nVar.E && nVar.y == 2) {
                        InterstitialFinder.this.e(nVar, "timer task run");
                    }
                    if (InterstitialFinder.this.O == 0 || jCurrentTimeMillis - InterstitialFinder.this.O >= 900.0d) {
                        InterstitialFinder.this.O = jCurrentTimeMillis;
                        if (!nVar.ae) {
                            InterstitialFinder.this.a(nVar);
                        } else {
                            Logger.d(InterstitialFinder.J, "request to stop taking screenshots has been received, skipping.");
                        }
                        int i = nVar.y + 1;
                        nVar.y = i;
                        if (i != 120) {
                            InterstitialFinder.this.e(nVar);
                            if (nVar.j().isEmpty()) {
                                Logger.d(InterstitialFinder.J, "interstitial finder task checking for pending CIs");
                                for (o oVar : InterstitialFinder.this.a(nVar.v, nVar)) {
                                    if (oVar != null && oVar.a != null) {
                                        Logger.d(InterstitialFinder.J, "interstitial finder task calling set CI");
                                        InterstitialFinder.this.b(oVar, nVar);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        Logger.d(InterstitialFinder.J, "max number of screenshots threshold reached, no need to start timers");
                        InterstitialFinder.this.a(this.b);
                        return;
                    }
                    return;
                }
                return;
            }
            Logger.d(InterstitialFinder.J, "interstitial finder task event id is null, skipping.");
        }
    }

    private class a {
        String a;
        String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            a aVar = (a) o;
            boolean zEquals = this.a.equals(aVar.a);
            if (this.b != null) {
                return zEquals && this.b.equals(aVar.b);
            }
            return zEquals;
        }

        public int hashCode() {
            return this.b != null ? this.a.hashCode() * this.b.hashCode() : this.a.hashCode();
        }

        public String toString() {
            return "{placementId=" + this.a + ", eventId=" + this.b + "}";
        }

        public String a() {
            return (this.a != null ? this.a : "") + "_" + (this.b != null ? this.b : "");
        }
    }

    private static View a(ViewGroup viewGroup, String str) {
        Logger.d(J, "find views " + viewGroup.toString());
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Logger.d(J, "find views child " + childAt.toString());
            if (str != null && childAt.getClass().getName().equals(str)) {
                Logger.d(J, "find views found " + str + " : " + childAt.toString());
                return childAt;
            }
            if (childAt instanceof ViewGroup) {
                return a((ViewGroup) childAt, str);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<CreativeInfo> b(ViewGroup viewGroup, String str) {
        List<CreativeInfo> listA;
        Logger.d(J, "get creative info from ad view started : " + viewGroup.toString() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Logger.d(J, "get creative info from ad view - child " + childAt.toString());
            AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(str);
            if (adNetworkDiscoveryH != null && (listA = adNetworkDiscoveryH.a(new WeakReference(childAt), null, false)) != null) {
                for (CreativeInfo creativeInfo : listA) {
                    creativeInfo.a((Object) childAt);
                    creativeInfo.u("ci_source_sdk_class=" + childAt.getClass().getName());
                    Logger.d(J, "get creative info from ad view - ci found, object : " + childAt.toString());
                }
                return listA;
            }
            if (childAt instanceof ViewGroup) {
                return b((ViewGroup) childAt, str);
            }
        }
        return null;
    }

    public static void a(View view, int i) {
        Logger.d(J, "find views view : " + new String(new char[i * 2]).replace("\u0000", "-") + view.getClass().toString() + new StringBuilder().toString());
    }

    public void b(l lVar) {
        a(lVar);
        synchronized (this.B) {
            com.safedk.android.utils.k.b(J, "adInfoCollectionForUpload count = " + this.B.size() + " : " + this.B);
        }
    }

    public void a(l lVar) {
        Logger.d(J, "remove impression screenshots started");
        if (lVar != null && lVar.c != null) {
            Logger.d(J, "Calling remove ad files, filename = " + lVar.c);
            BrandSafetyUtils.d(lVar.c);
            lVar.c = null;
        } else {
            Logger.d(J, "no last activity impression screenshot filename");
        }
        this.C.clear();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n a(String str, RedirectDetails redirectDetails, m mVar, boolean z, boolean z2) {
        return null;
    }

    public boolean c(String str, String str2, String str3) {
        return false;
    }

    public void d(String str, String str2, String str3) {
        n nVarA = this.F.a(str, false);
        if (nVarA != null) {
            if ("no_CI_report".equals(str3)) {
                nVarA.a(str2, true);
            } else {
                nVarA.e(str2);
            }
            Logger.d(J, "pass message to ad info - message: " + str2 + " has passed to info: " + nVarA);
            return;
        }
        Logger.d(J, "pass message to ad info - info is null");
    }

    public boolean d() {
        Iterator it = this.F.values().iterator();
        while (it.hasNext()) {
            if (!((n) it.next()).U) {
                return true;
            }
        }
        return false;
    }
}
